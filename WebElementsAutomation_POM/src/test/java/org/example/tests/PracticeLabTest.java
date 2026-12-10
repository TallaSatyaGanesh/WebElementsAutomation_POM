package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.PracticeLabPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PracticeLabTest extends BaseTest {

    private PracticeLabPage labPage;

    @BeforeClass(alwaysRun = true)
    public void initPageObjects() {
        labPage = new PracticeLabPage(getDriver());
    }

    @Test(priority = 1, description = "Verify text inputs, disabled/readonly states, file upload, and form submission")
    public void testTextInputsAndStates() throws IOException {
        Assert.assertFalse(labPage.isDisabledFieldEnabled(), "Disabled input should not be enabled");
        Assert.assertEquals(labPage.getReadonlyEmployeeId(), "EMP-90421", "Readonly employee ID mismatch");

        Path tempUploadFile = Files.createTempFile("Resume_Upload_", ".pdf");
        Files.writeString(tempUploadFile, "Sample QA Automation Resume Content");
        tempUploadFile.toFile().deleteOnExit();

        labPage.fillTextInputsAndSubmit(
            "Satya Ganesh",
            "satyaganesh.qa@example.com",
            "Secret@123",
            "Testing Page Object Model suite.",
            tempUploadFile.toAbsolutePath().toString()
        );
    }

    @Test(priority = 2, description = "Verify radio buttons and multiple checkboxes")
    public void testRadioAndCheckboxes() {
        labPage.selectMaleRadio();
        Assert.assertTrue(labPage.isMaleRadioSelected(), "Male radio button should be selected");

        labPage.selectAutomationTools();
        Assert.assertTrue(labPage.areAutomationToolsSelected(), "Selenium and Cypress checkboxes should be checked");
    }

    @Test(priority = 3, description = "Verify single-select, multi-select dropdowns, date picker, and slider")
    public void testDropdownsAndPickers() {
        String selectedCountry = labPage.selectCountryByText("India");
        Assert.assertEquals(selectedCountry, "India");

        int selectedCount = labPage.selectSkillsByValues("Java", "SQL");
        Assert.assertEquals(selectedCount, 2);

        labPage.setDobSliderAndVerify("1999-08-20", 35);
    }

    @Test(priority = 4, description = "Verify JavaScript simple, confirm, and prompt alerts")
    public void testJavaScriptAlerts() {
        labPage.handleAllJavaScriptAlerts("HCL QA Engineer");
    }

    @Test(priority = 5, description = "Verify child popup window switching with safe parent recovery")
    public void testChildWindows() {
        String heading = labPage.openChildWindowAndGetHeading();
        Assert.assertFalse(heading.isBlank(), "Child window heading should not be empty");
    }

    @Test(priority = 6, description = "Verify mouse hover, double click, right click, and drag-and-drop")
    public void testMouseActions() {
        labPage.performAllMouseActions();
    }

    @Test(priority = 7, description = "Verify dynamic web table row selection")
    public void testDynamicWebTable() {
        String result = labPage.selectEmployeeInTable("Sneha Reddy");
        Assert.assertTrue(result.contains("Sneha Reddy"), "Table result should contain Sneha Reddy");
    }

    @Test(priority = 8, description = "Verify IFrame interaction and safe context exit")
    public void testIFrame() {
        labPage.interactWithIFrame("Inside IFrame via POM");
    }

    @Test(priority = 9, description = "Verify explicit wait synchronization for delayed element")
    public void testExplicitWaits() {
        String delayedText = labPage.triggerAndWaitForDelayedElement();
        Assert.assertFalse(delayedText.isBlank(), "Delayed element text should be visible");
    }
}
