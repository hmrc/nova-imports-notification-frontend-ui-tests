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

package uk.gov.hmrc.ui.pages.vehicles

import uk.gov.hmrc.ui.helpers.{NotificationType, VehicleInfo}
import uk.gov.hmrc.ui.pages.DraftPage

class AddVehicleDetails(
  notificationType: NotificationType,
  notificationNumber: Int = 1,
  vehicleNumber: Int = 1,
  vehicleType: VehicleInfo.VehicleType
) extends DraftPage {
  override val pageUrl: String =
    s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/${vehicleType.url}"

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName} with the vehicle type: $vehicleType")
    verifyStandardPageHeading(expectedHeading = vehicleType.heading)
  }

  def enterVehicleDetails(): Unit = {
    VehicleInfo.allVehicleDetailsCombinations(vehicleType).foreach { details =>
      val vehicleDetails = VehicleInfo.generateVehicleData(details._1, details._2)
      val pageLocators   = VehicleInfo.selector(details._1)
      logger.info(s"Entering the random vehicle details: $vehicleDetails\n using the page locator: $pageLocators")
      typeInsideElement(pageLocators, vehicleDetails)
    }
    clickContinue()
  }
}
