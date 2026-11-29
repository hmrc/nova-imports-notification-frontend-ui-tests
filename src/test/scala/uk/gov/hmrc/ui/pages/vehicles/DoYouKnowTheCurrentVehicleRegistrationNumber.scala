package uk.gov.hmrc.ui.pages.vehicles

import uk.gov.hmrc.ui.pages.BasePage

class DoYouKnowTheCurrentVehicleRegistrationNumber(notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/supplier/$notificationNumber/vehicle/$vehicleNumber/current-vehicle-registration-number-known"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyQuestionPageHeading(
      expectedHeading = "Do you know the current vehicle registration number?"
    )
  }
}
