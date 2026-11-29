package uk.gov.hmrc.ui.pages.vehicles

import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.pages.BasePage

class WhatIsTheCurrentVehicleRegistrationNumber(notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/supplier/$notificationNumber/vehicle/$vehicleNumber/current-vehicle-registration-number"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyInputPageHeading(
      expectedHeading = "What is the current vehicle registration number?"
    )
  }

  def inputRegistrationNumber(): Unit = {
    val registrationNumber = RandomValueGenerator.generateRegistrationNumber
    logger.info(s"About to input a random registration number: $registrationNumber")
    typeInsideElement(Locators.inputField, registrationNumber)
    clickContinue()
  }
}
