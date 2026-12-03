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

package uk.gov.hmrc.ui.pages.notifier

import uk.gov.hmrc.ui.data.RandomValueGenerator
import uk.gov.hmrc.ui.pages.DraftPage

object AddYourDetailsPhoneNumber extends DraftPage {
  override val pageUrl: String = s"$baseUrl/contact-numbers"

  def verifyPageDisplayed(): Unit =
    logger.info(s"Verifying page: ${this.getClass.getSimpleName}")
    verifyStandardPageHeading(
      expectedHeading = "What are your contact numbers?"
    )

  def inputPhoneNumber(): Unit = {
    val number: String = RandomValueGenerator.generateRandomLandlineNumber
    logger.info(s"About to input a random phone number: $number")

    typeInsideElement(
      locator = Locators.phoneNumber,
      input = number
    )
    clickContinue()
  }

  def inputMobileNumber(): Unit = {
    val number: String = RandomValueGenerator.generateRandomLandlineNumber
    logger.info(s"About to input a random mobile number: $number")

    typeInsideElement(
      locator = Locators.mobileNumber,
      input = number
    )
    clickContinue()
  }
}
