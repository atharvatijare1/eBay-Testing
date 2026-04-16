package test;

import base.BaseTest;
import org.apache.poi.xssf.usermodel.*;
import org.testng.annotations.Test;
import pages.AdvancedSearchPage;
import pages.EbayHomePage;
import pages.SearchResultsPage;
import utils.ExcelUtils;

public class OutdoorToysSearchTest extends BaseTest {

    String testDataPath = System.getProperty("user.dir")+"/excelfiles/Test_Data.xlsx";
    String resultsPath = System.getProperty("user.dir")+"/eBay_Toys_Results.xlsx";

    @Test
    public void searchOutdoorToys() throws Exception {

        XSSFWorkbook wb = ExcelUtils.loadWorkbook(testDataPath);
        XSSFSheet sheet = wb.getSheetAt(0);

        try {
            //  Open eBay
            final int ROW_LAUNCH = 1;
            EbayHomePage homePage = new EbayHomePage(driver, wait);
            homePage.openWebsite();
            ExcelUtils.updateStatus(ROW_LAUNCH, "eBay opened successfully", true, sheet);

            // Maximize
            final int ROW_MAXIMIZE = 2;
            ExcelUtils.updateStatus(ROW_MAXIMIZE, "Window maximized", true, sheet);

            // Click Advanced
            final int ROW_ADVANCED = 3;
            homePage.clickAdvanced();
            AdvancedSearchPage advPage = new AdvancedSearchPage(driver, wait);
            ExcelUtils.updateStatus(ROW_ADVANCED, "Clicked Advanced search", true, sheet);

            // Enter Keywords
            final int ROW_KEYWORDS = 4;
            advPage.enterKeywords("outdoor toys");
            advPage.selectKeywordType("Any words, any order");
            ExcelUtils.updateStatus(ROW_KEYWORDS,
                    "Entered 'outdoor toys', selected Any words", true, sheet);

            // select Category
            final int ROW_CATEGORY= 5;
            advPage.selectCategory("Toys & Hobbies");
            ExcelUtils.updateStatus(ROW_CATEGORY, "Selected Toys & Hobbies", true, sheet);

            // click Title & description
            final int ROW_TITLE_DESC= 6;
            advPage.checkTitleAndDescription();
            ExcelUtils.updateStatus(ROW_TITLE_DESC,"Title and description checked", true, sheet);

            // click New condition
            final int ROW_NEW= 7;
            advPage.checkNewCondition();
            ExcelUtils.updateStatus(ROW_NEW, "New condition checked", true, sheet);

            //Returns
            final int ROW_RETURNS = 8;
            advPage.checkReturnsOptions();
            ExcelUtils.updateStatus(ROW_RETURNS,"Free returns & Returns accepted checked", true, sheet);

            // Worldwide
            final int ROW_WORLDWIDE= 9;
            advPage.selectWorldwideLocation();
            ExcelUtils.updateStatus(ROW_WORLDWIDE,
                    "Worldwide location selected", true, sheet);

            // Search
            // clickSearch() returns void now — test class creates SearchResultsPage itself
            final int ROW_SEARCH= 10;
            advPage.clickSearch();
            SearchResultsPage resultsPage = new SearchResultsPage(driver, wait);
            ExcelUtils.updateStatus(ROW_SEARCH,"Search clicked. Title: " + resultsPage.getTitle(), true, sheet);

            //  Grab links
            final int ROW_GET_HREFS= 11;
            int totalLinks = resultsPage.getTotalLinkCount();
            ExcelUtils.updateStatus(ROW_GET_HREFS,
                    "Found " + totalLinks + " links on page", true, sheet);

            //Save toy items
            final int ROW_VERIFY_TOY= 12;
            int matchCount = resultsPage.saveToysToExcel(resultsPath);
            ExcelUtils.updateStatus(ROW_VERIFY_TOY,
                    matchCount + " items with 'toys' written to " + resultsPath,true, sheet);

        } catch (Exception e) {
            final int ROW_VERIFY_TOY= 12;
            System.out.println("Test stopped: " + e.getMessage());
            ExcelUtils.updateStatus(ROW_VERIFY_TOY,"Test failed: " + e.getMessage(), false, sheet);
            throw e;

        } finally {
            final int ROW_CLOSE = 13;
            ExcelUtils.updateStatus(ROW_CLOSE, "Browser closed", true, sheet);
            ExcelUtils.saveWorkbook(wb, testDataPath);
            wb.close();
            System.out.println("Saved: " + testDataPath);
        }
    }
}