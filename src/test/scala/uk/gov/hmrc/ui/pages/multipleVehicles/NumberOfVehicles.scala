package uk.gov.hmrc.ui.pages.multipleVehicles

import org.openqa.selenium.By
import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.BasePage


// TODO: AMV FLOW
class NumberOfVehicles(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1) extends BasePage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/number-of-vehicles"

  object PageLocators {
    val oneVehicle: By = By.cssSelector("label[for='oneMultiVehicle']")
    val multipleVehicles: By = By.cssSelector("label[for='oneMultiVehicle-2']")
    val numberOfVehicles: By = By.id("numberSameVehicles")
  }

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "Number of vehicles"
    )
  }

  def notifyForOneVehicle(): Unit = {
    clickElement(PageLocators.oneVehicle)
    clickContinue()
  }

  def numberOfVehiclesToMultiply(): Unit = {
    val amountToMultiply: String = RandomValueGenerator.generateNumberOfVehiclesToMultiply
    logger.info(s"Entering amount to multiple: $amountToMultiply")
    clickElement(PageLocators.multipleVehicles)
    typeInsideElement(PageLocators.multipleVehicles, amountToMultiply)
    clickContinue()
  }
}