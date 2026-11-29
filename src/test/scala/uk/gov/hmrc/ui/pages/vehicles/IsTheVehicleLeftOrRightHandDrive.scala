package uk.gov.hmrc.ui.pages.vehicles

import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.BasePage

class IsTheVehicleLeftOrRightHandDrive(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/left-or-right-hand-drive"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyQuestionPageHeading(
      expectedHeading = "Is the vehicle left-hand drive or right-hand drive?"
    )
  }

  // TODO: Should we add RHD TO THE VEHICLES THAT SHOULD BE IT BY DEFAULT?
}