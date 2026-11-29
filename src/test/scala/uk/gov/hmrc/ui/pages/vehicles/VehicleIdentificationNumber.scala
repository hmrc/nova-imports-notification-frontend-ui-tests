package uk.gov.hmrc.ui.pages.vehicles

import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.BasePage

class VehicleIdentificationNumber(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/vehicle-identification-number"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "Vehicle identification number"
    )
  }

  def inputVehicleIdentificationNumber(): Unit = {
    val vin = RandomValueGenerator.generateRandomVIN
    logger.info(s"About to input a random VIN number: $vin")
    typeInsideElement(Locators.inputField, vin)
    clickContinue()
  }
}
