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

import org.openqa.selenium.By
import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.helpers.NotificationType
import uk.gov.hmrc.ui.pages.DraftPage

class WhatIsTheMileageOfTheVehicle(
  notificationType: NotificationType,
  notificationNumber: Int = 1,
  vehicleNumber: Int = 1
) extends DraftPage {
  override val pageUrl: String = s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/mileage"

  object PageLocators {
    val miles: By      = By.cssSelector("label[for='unit']")
    val kilometres: By = By.cssSelector("label[for='unit-2']")
  }

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "What is the mileage of the vehicle?"
    )
  }

  def selectMeasurementMiles(): Unit = {
    clickElement(PageLocators.miles)
    clickContinue()
  }

  def selectMeasurementKilometres(): Unit = {
    clickElement(PageLocators.kilometres)
    clickContinue()
  }

  def inputMileageAmount(): Unit = {
    val mileage: String = RandomValueGenerator.generateMileageAmount
    logger.info(s"Entering the mileage: $mileage")
    typeInsideElement(Locators.inputField, mileage)
    clickContinue()
  }
}
