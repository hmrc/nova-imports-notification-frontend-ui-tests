/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.pages.multipleVehicles

import org.openqa.selenium.By
import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.DraftPage

// TODO: AMV FLOW
class NumberOfVehicles(notificationType: NotificationType, notificationNumber: Int = 1, vehicleNumber: Int = 1)
    extends DraftPage {
  override val pageUrl: String =
    s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/number-of-vehicles"

  object PageLocators {
    val oneVehicle: By       = By.cssSelector("label[for='oneMultiVehicle']")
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
