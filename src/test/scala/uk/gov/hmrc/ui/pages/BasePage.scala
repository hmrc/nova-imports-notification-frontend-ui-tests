/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.{By, StaleElementReferenceException, WebDriver, WebElement}
import org.openqa.selenium.support.ui.{ExpectedConditions, FluentWait, Wait}
import org.scalatest.matchers.should.Matchers
import org.slf4j.{Logger, LoggerFactory}
import uk.gov.hmrc.configuration.TestEnvironment
import uk.gov.hmrc.selenium.component.PageObject
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.driver.BrowserDriver

import java.time.Duration
import java.time.format.DateTimeFormatter

trait BasePage extends PageObject with Matchers with BrowserDriver {
  val pageUrl: String
  val frontendUrl: String          = TestEnvironment.url("nova-imports-notification-frontend")
  val baseUrl: String              = frontendUrl
  val addressLookupBaseUrl: String = TestEnvironment.url("address-lookup-frontend")
  protected val logger: Logger     = LoggerFactory.getLogger(getClass)

  object Locators {
    val questionPageHeading: By    = By.className("govuk-fieldset__heading")
    val inputPageHeading: By       = By.className("govuk-label-wrapper")
    val pageHeading: By            = By.className("govuk-heading-l")
    val continueButton: By         = By.className("govuk-button")
    val backButton: By             = By.className("govuk-back-link")
    val yes: By                    = By.cssSelector("label[for='value']")
    val no: By                     = By.cssSelector("label[for='value-no']")
    val option1: By                = By.cssSelector("label[for='value']")
    val option2: By                = By.cssSelector("label[for='value-2']")
    val inputField: By             = By.className("govuk-input")
    val autocompleteInputField: By = By.id("value")
    val title: By                  = By.id("title")
    val firstName: By              = By.id("firstName")
    val lastName: By               = By.id("lastName")
    val phoneNumber: By            = By.id("phoneNumber")
    val mobileNumber: By           = By.id("mobileNumber")
    val cyaPageTextContent: By     = By.xpath("/html/body/div/main/div/div/dl/div[2]/dt")
    val dateDayField: By           = By.id("value.day")
    val dateMonthField: By         = By.id("value.month")
    val dateYearField: By          = By.id("value.year")
    val characterCountInput: By    = By.xpath("/html/body/div/main/div/div/form/div/textarea")
  }

  protected def fluentWait: Wait[WebDriver] = new FluentWait[WebDriver](Driver.instance)
    .withTimeout(Duration.ofSeconds(30))
    .pollingEvery(Duration.ofMillis(250))
    .ignoring(classOf[NoSuchElementException])
    .ignoring(classOf[StaleElementReferenceException])

  def waitForUrl(expectedUrl: String): Unit = fluentWait.until(ExpectedConditions.urlToBe(expectedUrl))

  def waitForVisibilityOfElement(locator: By): WebElement =
    fluentWait.until(ExpectedConditions.presenceOfElementLocated(locator))

  def goToPage(url: String): Unit = driver.navigate().to(url)

  def verifyPageUrl(): Unit = {
    waitForUrl(pageUrl)
    assert(
      driver.getCurrentUrl.contains(pageUrl),
      s"Page URL mismatch! Expected Url: $pageUrl, Actual Url: ${driver.getCurrentUrl}"
    )
  }

  def verifyEndOfUrl(expectedEndOfUrl: String): Unit =
    assert(
      driver.getCurrentUrl.endsWith(expectedEndOfUrl),
      s"End of URL mismatch! Expected Url: $expectedEndOfUrl, Actual Url: ${driver.getCurrentUrl}"
    )

  /** Based on if the page had radio buttons or not dictates which page locator we need to use to grab the heading */
  def verifyQuestionPageHeading(expectedHeading: String): Unit = {
    val actualHeading = getText(Locators.questionPageHeading)
    assert(
      actualHeading == expectedHeading,
      s"Page Heading mismatch! Expected Heading: $expectedHeading, Actual Heading: $actualHeading"
    )
  }

  /** Based on if the page has input field, i.e. text box which dictates which page locator we need to use */
  def verifyInputPageHeading(expectedHeading: String): Unit = {
    val actualHeading = getText(Locators.inputPageHeading)
    assert(
      actualHeading == expectedHeading,
      s"Page Heading mismatch! Expected Heading: $expectedHeading, Actual Heading: $actualHeading"
    )
  }

  /** Finally non-interactive pages have a different heading class */
  def verifyStandardPageHeading(expectedHeading: String): Unit = {
    val actualHeading = getText(Locators.pageHeading)
    assert(
      actualHeading == expectedHeading,
      s"Page Heading mismatch! Expected Heading: $expectedHeading, Actual Heading: $actualHeading"
    )
  }

  // Some titles will be based on information provided in previous screens, for now we will partially check
  // the known information and ignore the supplier name for example
  def verifyPartialHeading(expectedStartOfHeading: String): Unit = {
    val actualHeading = getText(Locators.pageHeading)
    assert(
      actualHeading.contains(expectedStartOfHeading),
      s"Page Heading mismatch! Expected Heading: $expectedStartOfHeading, Actual Heading: $actualHeading"
    )
  }

  /** Two methods to dictate if we need to verify a question page heading or a standard page. So far in our service if
    * we have radio buttons the heading will be different CSS class as its inside a fieldset
    */
  def validateQuestionPage(expectedHeading: String): Unit = {
    verifyPageUrl()
    verifyQuestionPageHeading(expectedHeading)
  }

  def validateStandardPage(expectedHeading: String): Unit = {
    verifyPageUrl()
    verifyStandardPageHeading(expectedHeading)
  }

  /** Temp navigation work around until we have the actual flow mapped out */
  def navigateToPage(url: String): Unit = driver.navigate().to(url)

  def clickElement(locator: By): Unit = click(locator)

  def typeInsideElement(locator: By, input: String): Unit = sendKeys(locator, input)

  def selectYes(): Unit = clickElement(Locators.yes)

  def selectNo(): Unit = clickElement(Locators.no)

  def clickContinue(): Unit = clickElement(Locators.continueButton)

  def clickBack(): Unit = clickElement(Locators.backButton)

  def selectYesAndContinue(): Unit = {
    selectYes()
    clickContinue()
  }

  def selectNoAndContinue(): Unit = {
    selectNo()
    clickContinue()
  }

  def selectOptionOneAndContinue(): Unit = {
    clickElement(Locators.option1)
    clickContinue()
  }

  def selectOptionTwoAndContinue(): Unit = {
    clickElement(Locators.option2)
    clickContinue()
  }

  def inputIndividualDetails(): Unit = {
    val title: String = RandomValueGenerator.getRandomTitle
    val fName: String = RandomValueGenerator.generateRandomFirstName
    val lName: String = RandomValueGenerator.generateRandomLastName

    logger.info(s"About to enter individual details with the following random values: $title $fName $lName")

    typeInsideElement(Locators.title, title)
    typeInsideElement(Locators.firstName, fName)
    typeInsideElement(Locators.lastName, lName)
    clickContinue()
  }

  def inputBusinessDetails(): Unit = {
    val businessName: String = RandomValueGenerator.generateBusinessName

    logger.info(s"About to enter a random business name with the value: $businessName")

    typeInsideElement(Locators.inputField, businessName)
    clickContinue()
  }

  // TODO: Should separate date of arrival as date of availability and add Date Arrived in UK
  def inputDateOfRegistration(): Unit = inputDateInformation("registration")
  def inputDateOfArrival(): Unit      = inputDateInformation("arrival")
  def inputDateOfPurchase(): Unit     = inputDateInformation("purchase")

  private def inputDateInformation(dateType: String): Unit = {
    val date = dateType match {
      case "registration" => RandomValueGenerator.generateDateOfFirstRegistration
      case "arrival"      => RandomValueGenerator.generateDateOfArrival
      case "purchase"     => RandomValueGenerator.generatePurchaseInvoiceDate
    }

    val day: String   = date.format(DateTimeFormatter.ofPattern("dd"))
    val month: String = date.format(DateTimeFormatter.ofPattern("MM"))
    val year: String  = date.format(DateTimeFormatter.ofPattern("yyyy"))

    logger.info(s"About to enter a date value of: $day $month $year")
    typeInsideElement(Locators.dateDayField, day)
    typeInsideElement(Locators.dateMonthField, month)
    typeInsideElement(Locators.dateYearField, year)
    clickContinue()
  }

  def verifyElementDisplayed(locator: By): Unit = {
    val element = waitForVisibilityOfElement(locator)
    assert(
      element.isDisplayed,
      s"Expected element to be displayed, but it was not: $locator"
    )
  }

  def verifyElementNotPresent(locator: By): Unit = {
    val elements = driver.findElements(locator)
    assert(
      elements.isEmpty,
      s"Expected element not to be present, but it was found: $locator"
    )
  }
}

/** A page inside a notification. Its URL is `/notification/<draftId>/...`, and the draftId is only known at runtime, so
  * `baseUrl` carries a `{draftId}` placeholder and the URL check accepts any numeric draftId in its place.
  */
trait DraftPage extends BasePage {

  override val baseUrl: String = s"$frontendUrl/notification/{draftId}"

  private def pageUrlPattern: String =
    pageUrl
      .split(java.util.regex.Pattern.quote("{draftId}"), -1)
      .map(java.util.regex.Pattern.quote)
      .mkString("^", "[0-9]+", "(\\?.*)?$")

  override def verifyPageUrl(): Unit = {
    fluentWait.until(ExpectedConditions.urlMatches(pageUrlPattern))
    assert(
      driver.getCurrentUrl.matches(pageUrlPattern),
      s"Page URL mismatch! Expected Url: $pageUrl, Actual Url: ${driver.getCurrentUrl}"
    )
  }
}
