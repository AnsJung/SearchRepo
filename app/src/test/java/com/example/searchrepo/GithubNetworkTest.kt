package com.example.searchrepo

import androidx.paging.PagingSource
import com.example.searchrepo.data.model.toOriginModel
import com.example.searchrepo.data.paging.GithubPagingSource
import com.example.searchrepo.di.NetworkModule
import kotlinx.coroutines.test.runTest
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GithubNetworkTest {
    @Test
    fun `검색 요청과 JSON 응답을 공통 코드에서 처리한다`() = runTest {
        val query = "C++ & language:Kotlin"
        val client = client { chain ->
            val request = chain.request()
            assertEquals("GET", request.method)
            assertEquals("/search/repositories", request.url.encodedPath)
            assertEquals(query, request.url.queryParameter("q"))
            assertEquals("2", request.url.queryParameter("page"))
            assertEquals("20", request.url.queryParameter("per_page"))
            response(request, 200, """
                {
                  "total_count": 21,
                  "incomplete_results": false,
                  "items": [{
                    "id": 42,
                    "name": "SearchRepo",
                    "description": null,
                    "html_url": "https://github.com/AnsJung/SearchRepo",
                    "stargazers_count": 10,
                    "forks_count": 3,
                    "owner": {"login": "AnsJung", "avatar_url": "https://example.org/avatar"},
                    "updated_at": "2026-04-06T00:00:00Z",
                    "watchers_count": 10,
                    "open_issues": 2,
                    "license": {"name": "MIT", "key": "mit"},
                    "default_branch": "master",
                    "created_at": "2026-04-05T00:00:00Z",
                    "private": false
                  }]
                }
            """.trimIndent())
        }

        val result = NetworkModule.provideGithubService(client).searchRepos(query, 2, 20)
        val item = result.items.single().toOriginModel()

        assertEquals(21, result.totalCount)
        assertFalse(result.incompleteResults)
        assertEquals(42, item.id)
        assertEquals("SearchRepo", item.projectName)
        assertEquals("AnsJung", item.userName)
        assertEquals("https://example.org/avatar", item.avatarUrl)
        assertEquals(10, item.stargazersCount)
        assertEquals(2, item.openIssuesCount)
        assertEquals("MIT", item.licenseName)
        assertNull(item.description)
        assertNull(item.language)
        assertTrue(item.topics.isEmpty())
    }

    @Test
    fun `HTTP 오류는 기존 Paging 오류로 전달된다`() = runTest {
        val client = client { chain ->
            response(chain.request(), 403, """{"message":"API rate limit exceeded"}""")
        }
        val source = GithubPagingSource(NetworkModule.provideGithubService(client), "SearchRepo")

        val result = source.load(PagingSource.LoadParams.Refresh(null, 20, false))

        assertTrue(result is PagingSource.LoadResult.Error)
        assertEquals("HTTP 403 Test response", (result as PagingSource.LoadResult.Error).throwable.message)
    }

    private fun client(interceptor: Interceptor): OkHttpClient {
        return OkHttpClient.Builder().addInterceptor(interceptor).build()
    }

    private fun response(request: Request, code: Int, body: String): Response {
        return Response.Builder()
            .request(request)
            .protocol(Protocol.HTTP_1_1)
            .code(code)
            .message("Test response")
            .body(body.toResponseBody("application/json".toMediaType()))
            .build()
    }
}
