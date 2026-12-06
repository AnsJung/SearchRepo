import XCTest

final class SearchTests: XCTestCase {
    func testSearchAndScroll() {
        let app = XCUIApplication()
        app.launch()
        let input = app.descendants(matching: .any)["repository-search"].firstMatch
        XCTAssertTrue(input.waitForExistence(timeout: 20))
        input.coordinate(withNormalizedOffset: CGVector(dx: 0.4, dy: 0.5)).tap()
        for digit in ["2", "0", "2", "4"] {
            app.typeKey(digit, modifierFlags: [])
        }
        app.typeKey(.return, modifierFlags: [])
        let firstProject = app.descendants(matching: .any).matching(NSPredicate(format: "identifier BEGINSWITH %@", "repository-item-")).firstMatch
        XCTAssertTrue(firstProject.waitForExistence(timeout: 45))
        var visible = Set<String>()
        for _ in 0..<20 {
            let projects = app.descendants(matching: .any).matching(
                NSPredicate(format: "identifier BEGINSWITH %@", "repository-item-")
            ).allElementsBoundByIndex
            visible.formUnion(projects.map(\.identifier))
            if visible.count > 20 { break }
            app.swipeUp()
        }
        XCTAssertGreaterThan(visible.count, 20)
    }
}
