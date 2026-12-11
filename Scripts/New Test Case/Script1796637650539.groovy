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

Mobile.startApplication('E:\\NONFORMAL\\QA\\QAProject\\SauceKatalonAndroid\\androidapp\\mda-2.3.0-27.apk', true)

Mobile.tap(findTestObject('android.widget.ImageView'), 60)

Mobile.tap(findTestObject('android.widget.TextView - Log In'), 60)

Mobile.tap(findTestObject('android.widget.EditText - bodexample.com'), 60)

Mobile.tap(findTestObject('android.widget.EditText -'), 60)

Mobile.tap(findTestObject('android.widget.Button - Login'), 60)

Mobile.tap(findTestObject('android.widget.ImageView'), 60)

Mobile.tap(findTestObject('android.widget.TextView - Log Out'), 60)

Mobile.tap(findTestObject('android.widget.Button - LOGOUT'), 60)

Mobile.tap(findTestObject('android.widget.TextView - bodexample.com'), 60)

Mobile.tap(findTestObject('android.widget.Button - Login'), 60)

Mobile.tap(findTestObject('android.widget.ImageView'), 60)

Mobile.tap(findTestObject('android.widget.TextView - Reset App State'), 60)

Mobile.tap(findTestObject('android.widget.Button - RESET APP'), 60)

Mobile.tap(findTestObject('android.widget.Button - OK'), 60)

Mobile.tap(findTestObject('android.widget.TextView - Sauce Labs Backpack'), 60)

Mobile.tap(findTestObject('android.view.ViewGroup'), 60)

Mobile.tap(findTestObject('android.widget.LinearLayout'), 60)

Mobile.tap(findTestObject('android.widget.Button - Add to cart'), 60)

Mobile.tap(findTestObject('android.widget.ImageView (1)'), 60)

Mobile.tap(findTestObject('android.widget.Button - Proceed To Checkout'), 60)

Mobile.tap(findTestObject('android.widget.TextView - bodexample.com'), 60)

Mobile.tap(findTestObject('android.widget.Button - Login'), 60)

Mobile.tap(findTestObject('android.widget.EditText - Rebecca Winter'), 60)

Mobile.sendKeys('Dewi Lestari')

Mobile.tap(findTestObject('android.widget.EditText - Truro'), 60)

Mobile.sendKeys('Jakarta')

Mobile.tap(findTestObject('android.widget.LinearLayout (2)'), 60)

Mobile.sendKeys('123456')

Mobile.tap(findTestObject('android.widget.EditText - United Kingdom'), 60)

Mobile.sendKeys('US')

Mobile.tap(findTestObject('android.widget.Button - To Payment'), 60)

Mobile.tap(findTestObject('android.widget.EditText - Rebecca Winter (1)'), 60)

Mobile.sendKeys('Dewi Lestari')

Mobile.tap(findTestObject('android.widget.EditText - 3258 1256 7568 7891'), 60)

Mobile.sendKeys('0123 4567 8901')

Mobile.closeApplication()

