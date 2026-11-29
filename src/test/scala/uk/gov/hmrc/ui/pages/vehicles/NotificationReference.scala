package uk.gov.hmrc.ui.pages.vehicles

import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.BasePage

class NotificationReference(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/notification-reference"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "Notification reference"
    )
  }

  def inputNovaReferenceNumber(): Unit = {
    val ref = RandomValueGenerator.generateNovaReference
    logger.info(s"About to input a random nova reference number: $ref")
    typeInsideElement(Locators.inputField, ref)
    clickContinue()
  }
}
