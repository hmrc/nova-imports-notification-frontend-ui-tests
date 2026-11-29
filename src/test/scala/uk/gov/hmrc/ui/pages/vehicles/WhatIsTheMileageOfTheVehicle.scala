package uk.gov.hmrc.ui.pages.vehicles

import org.openqa.selenium.By
import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.BasePage

class WhatIsTheMileageOfTheVehicle(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/mileage"

  object PageLocators {
    val miles: By = By.cssSelector("label[for='unit']")
    val kilometres: By = By.cssSelector("label[for='unit-2']")
  }

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "What is the mileage of the vehicle?"
    )
  }

  def selectMeasurementMiles(): Unit = {
    clickElement(PageLocators.miles)
    clickContinue()
  }

  def selectMeasurementKilometres(): Unit = {
    clickElement(PageLocators.kilometres)
    clickContinue()
  }

  def inputMileageAmount(): Unit = {
    val mileage: String = RandomValueGenerator.generateMileageAmount
    logger.info(s"Entering the mileage: $mileage")
    typeInsideElement(Locators.inputField, mileage)
    clickContinue()
  }
}