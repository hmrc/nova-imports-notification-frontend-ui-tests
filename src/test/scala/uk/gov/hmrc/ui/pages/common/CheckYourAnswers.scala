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

package uk.gov.hmrc.ui.pages.common

import uk.gov.hmrc.ui.helpers.{AffinityGroup, CYAPage, NotificationType}
import uk.gov.hmrc.ui.pages.DraftPage

class CheckYourAnswers(whichCYAPage: CYAPage, additionalUrlInfo: Option[(NotificationType, Int, Int)] = None)
    extends DraftPage {
  override val pageUrl: String = additionalUrlInfo match {
    case Some((notificationType, supplierNumber, vehicleNumber)) =>
      s"$baseUrl/$notificationType/$supplierNumber/vehicle/$vehicleNumber/${whichCYAPage.getCYAPageUrl}"
    case None if whichCYAPage == CYAPage.InitialQuestions        => s"$frontendUrl/check-answers/${whichCYAPage.getCYAPageUrl}"
    case None                                                    => s"$baseUrl/check-answers/${whichCYAPage.getCYAPageUrl}"
  }

  def verifyPageDisplayed(): Unit = {
    logger.info(s"Verifying CYA page: ${whichCYAPage.getCYAPageUrl} with title ${whichCYAPage.getCYAPageTitle}")
    verifyStandardPageHeading(
      expectedHeading = whichCYAPage.getCYAPageTitle
    )
  }

  def checkContentIsCorrect(page: CYAPage, group: AffinityGroup, clientSelected: Boolean = false): Unit = {
    val expectedContent = CYAPage.getInitialQuestionsContent(group, clientSelected)
    val actualContent   = waitForVisibilityOfElement(Locators.cyaPageTextContent).getText
    assert(
      actualContent == expectedContent,
      s"Check Your Answers Page content mismatch! Expected Content: $expectedContent, Actual Content: $actualContent"
    )
  }
}
