package uk.gov.hmrc.ui.pages.vehicles

import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.BasePage

class DateTheVehicleArrivedInTheUK(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/date-of-arrival"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "Date the vehicle arrived in the UK"
    )
  }

  // TODO: Make this its own date not just availability date?
  def inputDateVehicleArrivedInUK(): Unit = {
    inputDateOfArrival()
  }
}