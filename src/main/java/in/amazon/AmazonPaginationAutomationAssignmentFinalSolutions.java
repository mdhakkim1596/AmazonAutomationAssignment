package in.amazon;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonPaginationAutomationAssignmentFinalSolutions {

	public static void main(String[] args) {

		ChromeOptions co = new ChromeOptions();
		co.addArguments("--start-maximized");

		WebDriver driver = new ChromeDriver(co);
		driver.get("https://www.amazon.in");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

		By searchBoxLocator = By.xpath("//input[contains(@placeholder,'Search')]");
		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBoxLocator));
		searchBox.click();

		String searchName = "Laptop";
		searchBox.sendKeys(searchName);

		By searchListLocator = By.xpath(
				"//div[@id='sac-autocomplete-results-container']//div[contains(@class,'s-suggestion-container')]");
		List<WebElement> searchList = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchListLocator));

		for (WebElement search : searchList) {
			String sName = search.getText();
			System.out.println("Search Suggestion Title: " + sName);
		}

		System.out.println("***==========================================================***");
		System.out.println("No of Search Title: " + searchList.size());

		System.out.println("***==========================================================***");
		String selectedTitle = searchList.get(0).getText();
		System.out.println("Selected Title Name: " + selectedTitle);
		searchList.get(0).click();

		System.out.println("***==========================================================***");

		By rowListLocator = By.xpath("//div[@data-asin and @data-component-type='s-search-result']//h2//span");
		By nextPageButton = By.xpath("//a[contains(@aria-label,'Go to next page, page')]");
		By pageNumberLocator = By.xpath("//ul[contains(@class,'a-unordered-list a-horizontal')]//li//span//span");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		while (true) {

			List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(rowListLocator));

			List<WebElement> nextPage = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(pageNumberLocator));

			js.executeScript("arguments[0].scrollIntoView({behavior : 'smooth'})", rowList.get(rowList.size() - 1));

			for (WebElement page : nextPage) {

				String pageNumberPrint = page.findElement(pageNumberLocator).getText();

				System.out.println("Page Number: " + pageNumberPrint);
			}

			List<WebElement> clickNextPage = driver.findElements(nextPageButton);

			if (!clickNextPage.isEmpty()) {
				WebElement clickNext = wait.until(ExpectedConditions.elementToBeClickable(nextPageButton));
				clickNext.click();
			} else {
				System.out.println("***==========================================================***");
				System.out.println("*****Reached Last Page*****");
				break;
			}
		}
		driver.quit();
	}

}
