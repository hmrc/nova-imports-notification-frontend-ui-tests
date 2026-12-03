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
import uk.gov.hmrc.ui.helpers.{CountryList, NotificationType}
import uk.gov.hmrc.ui.pages.DraftPage

class EnterTheCountryWhereTheVehicleWasFirstRegistered(
  notificationType: NotificationType,
  notificationNumber: Int = 1,
  vehicleNumber: Int = 1
) extends DraftPage {
  override val pageUrl: String =
    s"$baseUrl/${notificationType.url}/$notificationNumber/vehicle/$vehicleNumber/country-of-first-registration"

  object PageLocators {
    val input: By = By.id("value")
  }

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyInputPageHeading(
      expectedHeading = "Enter the country where the vehicle was first registered"
    )
  }

  def enterCountryOfRegistration(): Unit = {
    val country = RandomValueGenerator.generateCountryOfFirstRegistration
    val value   = if (country == CountryList.EuCountries.Czechia.toString) "Czech Republic" else country

    logger.info(s"About to enter $country as the country of first registration")
    typeInsideElement(PageLocators.input, value)
    clickContinue()
  }
}
