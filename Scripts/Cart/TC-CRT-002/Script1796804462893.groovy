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

WebUI.callTestCase(findTestCase('Login/TC-LOG-001'), [:], FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('android.widget.ImageView (2)'), 120)

Mobile.tap(findTestObject('android.widget.TextView - Reset App State (1)'), 60)

Mobile.tap(findTestObject('android.widget.Button - RESET APP (1)'), 60)

Mobile.tap(findTestObject('android.widget.Button - OK (1)'), 60)

Mobile.tap(findTestObject('android.widget.ImageView (3)'), 0)

Mobile.scrollToText('Add to cart', FailureHandling.OPTIONAL)

Mobile.tap(findTestObject('FULL/android.widget.Button - Add to cart'), 0)

//Mobile.tap(findTestObject('android.widget.RelativeLayout'), 10)

//Mobile.getText(findTestObject('FULL/android.widget.TextView - Remove Item'), 0)

//Mobile.getText(findTestObject('FULL/android.widget.TextView - 1'), 0)

