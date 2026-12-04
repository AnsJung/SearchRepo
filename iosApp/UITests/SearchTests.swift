import XCTest

final class SearchTests: XCTestCase {
    func testSearchAndScroll() {
        let app = XCUIApplication()
        app.launch()
        let input = app.textFields.firstMatch
        XCTAssertTrue(input.waitForExistence(timeout: 20))
        input.tap()
        input.typeText("org:JetBrains\n")
        let owner = app.staticTexts["JetBrains"].firstMatch
        XCTAssertTrue(owner.waitForExistence(timeout: 45))
        var visible = Set<String>()
        for _ in 0..<20 {
            let projects = app.descendants(matching: .any).matching(
                NSPredicate(format: "identifier BEGINSWITH %@", "repository-")
            ).allElementsBoundByIndex
            visible.formUnion(projects.map(\.identifier))
            if visible.count > 20 { break }
            app.swipeUp()
        }
        XCTAssertGreaterThan(visible.count, 20)
    }
}
