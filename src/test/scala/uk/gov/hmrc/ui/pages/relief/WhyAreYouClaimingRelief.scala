package uk.gov.hmrc.ui.pages.relief

import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.BasePage

// TODO: Come back and add reason / split for acquisition / import
class WhyAreYouClaimingRelief(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/vat-relief-reason"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyQuestionPageHeading(
      expectedHeading = "Why are you claiming relief from VAT for the vehicle?"
    )
  }
}