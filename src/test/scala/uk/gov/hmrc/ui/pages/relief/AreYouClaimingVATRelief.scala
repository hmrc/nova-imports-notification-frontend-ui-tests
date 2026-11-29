package uk.gov.hmrc.ui.pages.relief

import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.BasePage

class AreYouClaimingVATRelief(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/vat-relief"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "VAT relief"
    )
  }
}
