package org.example.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.Set;

public class PracticeLabPage extends BasePage {

    // 1. Text Inputs & States Locators
    private final By fullNameInput      = By.id("full-name");
    private final By emailInput         = By.name("userEmail");
    private final By passwordInput      = By.cssSelector("input.pwd-field");
    private final By disabledInput      = By.id("disabled-input");
    private final By readonlyInput      = By.id("readonly-input");
    private final By commentsBox        = By.id("comments-box");
    private final By fileUploadInput    = By.cssSelector("input[type='file']");
    private final By submitInputsBtn    = By.id("submit-inputs-btn");

    // 2. Radio Buttons, Checkboxes, Dropdowns, Date & Slider Locators
    private final By maleRadio          = By.id("radio-male");
    private final By seleniumCheckbox   = By.id("chk-selenium");
    private final By cypressCheckbox    = By.id("chk-cypress");
    private final By countryDropdown    = By.id("country-select");
    private final By skillsMultiSelect  = By.id("skills-multi");
    private final By dobPicker          = By.id("dob-picker");
    private final By expSlider          = By.id("exp-slider");
    private final By verifySelectionBtn = By.id("verify-selection-btn");

    // 3. Alerts & Child Windows Locators
    private final By simpleAlertBtn     = By.id("alert-btn");
    private final By confirmAlertBtn    = By.id("confirm-btn");
    private final By promptAlertBtn     = By.id("prompt-btn");
    private final By openWindowBtn      = By.id("open-window-btn");
    private final By popupHeading       = By.id("popup-heading");

    // 4. Mouse Actions Locators
    private final By hoverTrigger       = By.id("hover-trigger");
    private final By hoverSubLink       = By.id("hover-sub-link");
    private final By doubleClickBtn     = By.id("dbl-click-btn");
    private final By rightClickBtn      = By.id("right-click-btn");
    private final By dragSource         = By.id("drag-source");
    private final By dropTarget         = By.id("drop-target");

    // 5. Dynamic Web Table, IFrame & Explicit Wait Locators
    private final By tableResultText    = By.id("table-result");
    private final By iframeInput        = By.id("iframe-input");
    private final By iframeSubmitBtn    = By.id("iframe-btn");
    private final By delayedBtn         = By.id("delayed-btn");
    private final By delayedElement     = By.id("delayed-element");

    public PracticeLabPage(WebDriver driver) {
        super(driver);
    }

    // --- Section 1: Text Inputs & States Actions ---
    public void fillTextInputsAndSubmit(String name, String email, String pwd, String comments, String filePath) {
        type(fullNameInput, name);
        type(emailInput, email);
        type(passwordInput, pwd);
        type(commentsBox, comments);
        type(fileUploadInput, filePath);
        click(submitInputsBtn);
    }

    public boolean isDisabledFieldEnabled() {
        return find(disabledInput).isEnabled();
    }

    public String getReadonlyEmployeeId() {
        return find(readonlyInput).getAttribute("value");
    }

    // --- Section 2: Radio, Checkboxes, Dropdowns, Date & Slider Actions ---
    public void selectMaleRadio() {
        WebElement radio = find(maleRadio);
        if (!radio.isSelected()) {
            radio.click();
        }
    }

    public boolean isMaleRadioSelected() {
        return find(maleRadio).isSelected();
    }

    public void selectAutomationTools() {
        WebElement selenium = find(seleniumCheckbox);
        WebElement cypress = find(cypressCheckbox);
        if (!selenium.isSelected()) {
            selenium.click();
        }
        if (!cypress.isSelected()) {
            cypress.click();
        }
    }

    public boolean areAutomationToolsSelected() {
        return find(seleniumCheckbox).isSelected() && find(cypressCheckbox).isSelected();
    }

    public String selectCountryByText(String countryName) {
        Select select = new Select(find(countryDropdown));
        select.selectByVisibleText(countryName);
        return select.getFirstSelectedOption().getText();
    }

    public int selectSkillsByValues(String... values) {
        Select multiSelect = new Select(find(skillsMultiSelect));
        if (multiSelect.isMultiple()) {
            for (String val : values) {
                multiSelect.selectByValue(val);
            }
        }
        return multiSelect.getAllSelectedOptions().size();
    }

    public void setDobSliderAndVerify(String dob, int xOffset) {
        type(dobPicker, dob);
        actions.dragAndDropBy(find(expSlider), xOffset, 0).perform();
        click(verifySelectionBtn);
    }

    // --- Section 3: Alerts & Child Windows Actions ---
    public void handleAllJavaScriptAlerts(String promptText) {
        click(simpleAlertBtn);
        wait.until(ExpectedConditions.alertIsPresent()).accept();

        click(confirmAlertBtn);
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();

        click(promptAlertBtn);
        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        prompt.sendKeys(promptText);
        prompt.accept();
    }

    public String openChildWindowAndGetHeading() {
        String parentWindow = driver.getWindowHandle();
        click(openWindowBtn);
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        String heading = "";
        try {
            Set<String> allWindows = driver.getWindowHandles();
            for (String win : allWindows) {
                if (!win.equals(parentWindow)) {
                    driver.switchTo().window(win);
                    heading = find(popupHeading).getText();
                    driver.close();
                }
            }
        } finally {
            driver.switchTo().window(parentWindow);
        }
        return heading;
    }

    // --- Section 4: Mouse Actions ---
    public void performAllMouseActions() {
        actions.moveToElement(find(hoverTrigger)).click(find(hoverSubLink)).perform();
        actions.doubleClick(find(doubleClickBtn)).perform();
        actions.contextClick(find(rightClickBtn)).perform();
        actions.dragAndDrop(find(dragSource), find(dropTarget)).perform();
    }

    // --- Section 5: Dynamic Web Table, IFrame & Explicit Wait Actions ---
    public String selectEmployeeInTable(String employeeName) {
        By rowButton = By.xpath("//table[@id='employee-table']//tr[td[text()='" + employeeName + "']]//button");
        click(rowButton);
        return find(tableResultText).getText();
    }

    public void interactWithIFrame(String text) {
        try {
            driver.switchTo().frame("practice-iframe");
            type(iframeInput, text);
            click(iframeSubmitBtn);
        } finally {
            driver.switchTo().defaultContent();
        }
    }

    public String triggerAndWaitForDelayedElement() {
        click(delayedBtn);
        return waitForVisible(delayedElement).getText();
    }
}
