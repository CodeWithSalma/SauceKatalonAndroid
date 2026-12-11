import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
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

WebUI.callTestCase(findTestCase('Cart/TC-CRT-001'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('android.widget.Button - Proceed To Checkout (2)'), 0)

Mobile.tap(findTestObject('FULL/android.widget.EditText (2)'), 0)

Mobile.sendKeys('bod@example.com')

Mobile.tap(findTestObject('FULL/android.widget.EditText (3)'), 0)

Mobile.sendKeys('10203040')

Mobile.tap(findTestObject('FULL/android.widget.Button - Login (2)'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Checkout'), 10)

Mobile.tap(findTestObject('FULL/android.widget.EditText - Rebecca Winter (2)'), 0)

Mobile.sendKeys('Dewi')

Mobile.tap(findTestObject('FULL/android.widget.EditText - Mandorley 112'), 0)

Mobile.sendKeys('Lestari')

Mobile.hideKeyboard()

Mobile.tap(findTestObject('FULL/android.widget.EditText - Truro (1)'), 0)

Mobile.sendKeys('Jakarta')

Mobile.hideKeyboard()

Mobile.tap(findTestObject('FULL/android.widget.EditText - United Kingdom (1)'), 0)

Mobile.sendKeys('Indonesia')

Mobile.hideKeyboard()

Mobile.tap(findTestObject('FULL/android.widget.EditText - 89750'), 0)

Mobile.sendKeys('12345')

Mobile.hideKeyboard()

Mobile.tap(findTestObject('FULL/android.widget.Button - To Payment (1)'), 10)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Checkout (1)'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Enter a payment method'), 0)

Mobile.tap(findTestObject('FULL/android.widget.EditText - Rebecca Winter (3)'), 0)

Mobile.sendKeys('Dewi Lestari')

Mobile.tap(findTestObject('FULL/android.widget.EditText - 3258 1256 7568 7891 (1)'), 0)

Mobile.sendKeys('111222333')

Mobile.hideKeyboard()

Mobile.tap(findTestObject('FULL/android.widget.EditText - 123'), 0)

Mobile.sendKeys('123')

Mobile.hideKeyboard()

Mobile.tap(findTestObject('FULL/android.widget.EditText - 0325'), 0)

Mobile.sendKeys('1226')

Mobile.hideKeyboard()

Mobile.tap(findTestObject('FULL/android.widget.Button - Review Order'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Review your order'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Sauce Labs Backpack (2)'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView -  29.99'), 0)

Mobile.scrollToText('DHL Standard Delivery', FailureHandling.OPTIONAL)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Dewi'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Lestari'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Jakarta,'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Indonesia, 12345'), 0)

//Mobile.getText(findTestObject('FULL/android.widget.TextView -  5.99'), 0)
Mobile.getText(findTestObject('FULL/android.widget.TextView - 1 Items'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView -  35.98'), 0)

Mobile.tap(findTestObject('FULL/android.widget.Button - Place Order'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Checkout Complete'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Thank you for your order'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Your new swag is on its way'), 0)

Mobile.getText(findTestObject('FULL/android.widget.TextView - Your order has been dispatched and will arrive as fast as the pony gallops'), 
    0)

Mobile.tap(findTestObject('FULL/android.widget.Button - Continue Shopping'), 0)

