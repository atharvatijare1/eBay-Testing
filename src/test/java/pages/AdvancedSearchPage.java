package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdvancedSearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public AdvancedSearchPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait   = wait;
    }

    public void enterKeywords(String keywords) throws InterruptedException {
        By keywordsBox= By.id("_nkw");
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(keywordsBox));
        box.clear();
        box.sendKeys(keywords);
        Thread.sleep(1000);
    }

    public void selectKeywordType(String visibleText) throws InterruptedException {
        By kwDropdown = By.id("s0-1-20-4[0]-7[1]-_in_kw");
        WebElement kwDropdownElement = driver.findElement(kwDropdown);
        Select kwDropdownSelect  = new Select(kwDropdownElement);
        kwDropdownSelect.selectByVisibleText(visibleText);
        Thread.sleep(1000);
    }

    public void selectCategory(String visibleText) throws InterruptedException {
        By catDropdown = By.id("s0-1-20-4[0]-7[3]-_sacat");
        WebElement catDropdownElement = driver.findElement(catDropdown);
        Select catDropdownSelect  = new Select(catDropdownElement);
        catDropdownSelect.selectByVisibleText(visibleText);
        Thread.sleep(1000);
    }

    public void checkTitleAndDescription() throws InterruptedException {
        By titleDescCb = By.id("s0-1-20-5[1]-[0]-LH_TitleDesc");
        WebElement cb = driver.findElement(titleDescCb);
        if (!cb.isSelected()) cb.click();
        Thread.sleep(1000);
    }

    public void checkNewCondition() throws InterruptedException {
        By newCondCb = By.id("s0-1-20-6[4]-[0]-LH_ItemCondition");
        WebElement cb = driver.findElement(newCondCb);
        if (!cb.isSelected()) cb.click();
        Thread.sleep(1000);
    }

    public void checkReturnsOptions() throws InterruptedException {
        By freeReturnsCb = By.id("s0-1-20-5[5]-[0]-LH_FR");
        WebElement fr = driver.findElement(freeReturnsCb);
        if (!fr.isSelected()) fr.click();
        Thread.sleep(500);

        By returnsAcceptedCb = By.id("s0-1-20-5[5]-[1]-LH_RPA");
        WebElement ra = driver.findElement(returnsAcceptedCb);
        if (!ra.isSelected()) ra.click();
        Thread.sleep(1000);
    }

    public void selectWorldwideLocation() throws InterruptedException {
        By worldwideRadio    = By.id("s0-1-20-6[7]-[3]-LH_PrefLoc");
        WebElement radio = driver.findElement(worldwideRadio);
        if (!radio.isSelected()) radio.click();
        Thread.sleep(1000);
    }

    public void clickSearch() throws InterruptedException {
        By searchBtn= By.xpath("//div[@class='adv-form__actions']//button[@type='submit'][normalize-space()='Search']");
        driver.findElement(searchBtn).click();
        Thread.sleep(1000);
        wait.until(ExpectedConditions.titleContains("Toys & Hobbies"));
    }
}