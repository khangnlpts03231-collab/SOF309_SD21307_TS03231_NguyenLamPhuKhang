package com.poly.sof309.ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.util.List;

public class CategoryPage extends BasePage {
    private final By form = By.cssSelector("#categoryFormBox form");
    private final By nameInput = By.id("tenDM");
    private final By descriptionInput = By.id("moTa");
    private final By statusInput = By.id("trangThai");
    private final By saveButton = By.cssSelector("#categoryFormBox button[value='save']");
    private final By tableRows = By.cssSelector("table.data-table tbody tr");
    private final By cells = By.tagName("td");
    private final By editLink = By.cssSelector("a[href*='?edit=']");
    private final By deleteButton = By.cssSelector("form:has(input[value='delete']) button");
    private final By statusButton =
            By.cssSelector(
                    "form:has(input[value='hide']) button, form:has(input[value='show']) button");

    public CategoryPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public void open() {
        driver.get(baseUrl + "/admin/categories");
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
    }

    public void save(String name, String description, boolean visible) {
        WebElement oldForm = driver.findElement(form);
        fill(nameInput, name);
        fill(descriptionInput, description);
        new Select(driver.findElement(statusInput)).selectByValue(visible ? "1" : "0");
        click(saveButton);
        wait.until(ExpectedConditions.stalenessOf(oldForm));
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
    }

    public void edit(String name) {
        WebElement oldForm = driver.findElement(form);
        waitForRow(name).findElement(editLink).click();
        wait.until(ExpectedConditions.stalenessOf(oldForm));
        wait.until(ExpectedConditions.attributeToBe(nameInput, "value", name));
    }

    public String statusOf(String name) {
        return waitForRow(name).findElements(cells).get(3).getText();
    }

    public void toggleStatus(String name) {
        WebElement row = waitForRow(name);
        row.findElement(statusButton).click();
        wait.until(ExpectedConditions.stalenessOf(row));
    }

    public void delete(String name) {
        WebElement row = waitForRow(name);
        row.findElement(deleteButton).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        wait.until(ExpectedConditions.stalenessOf(row));
        wait.until(webDriver -> findRow(name) == null);
    }

    public boolean hasCategory(String name) {
        return findRow(name) != null;
    }

    private WebElement waitForRow(String name) {
        return wait.until(webDriver -> findRow(name));
    }

    private WebElement findRow(String name) {
        try {
            for (WebElement row : driver.findElements(tableRows)) {
                List<WebElement> columns = row.findElements(cells);
                if (columns.size() >= 2 && columns.get(1).getText().equals(name)) {
                    return row;
                }
            }
        } catch (StaleElementReferenceException ignored) {
            return null;
        }
        return null;
    }
}
