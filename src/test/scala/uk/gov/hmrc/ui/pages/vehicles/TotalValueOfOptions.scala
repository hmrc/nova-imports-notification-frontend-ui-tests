package uk.gov.hmrc.ui.pages.vehicles

import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.pages.BasePage

class TotalValueOfOptions(notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/supplier/$notificationNumber/vehicle/$vehicleNumber/total-value-of-options"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "Total value of options"
    )
  }

  def inputTotalValueOfOptions(): Unit = {
    val totalAmount = 1
    logger.info(s"Entering the total value of options: $totalAmount")
    typeInsideElement(Locators.inputField, RandomValueGenerator.generateTotalAmountPaid)
    clickContinue()
  }
}
