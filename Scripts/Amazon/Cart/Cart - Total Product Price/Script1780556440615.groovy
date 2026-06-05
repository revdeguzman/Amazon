import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.WebElement
import java.util.Arrays

//Wait pfor the element to load
WebUI.waitForElementVisible(findTestObject('Amazon/Cart/Add to Cart - Total Price'), 3)

//Get all prices from the cart and store them in a list
List<WebElement> prices = WebUI.findWebElements(findTestObject('Amazon/Cart/Add to Cart - Total Price'), 3)

double total = 0
for (WebElement p : prices) {

    // Extract price using JavaScript
    String text = WebUI.executeJavaScript("return arguments[0].textContent;",Arrays.asList(p))

    // Remove PHP and symbols
    text = text.replaceAll("[^0-9.,]", "")
    
    // Remove commas
    text = text.replace(",", "")

    // Convert to number and add to total
    total += Double.parseDouble(text)
}

// Verify if subtotal is correct
WebUI.verifyTextPresent(String.format("%,.2f", total), false)

// Print to make sure
println("Total: " + String.format("%,.2f", total))