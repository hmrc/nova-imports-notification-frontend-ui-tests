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

package uk.gov.hmrc.ui.journeys

import uk.gov.hmrc.ui.helpers.Dates.SelectedDates
import uk.gov.hmrc.ui.helpers.{AddressPages, AffinityGroup, CYAPage, Dates, NotificationType, VehicleInfo}
import uk.gov.hmrc.ui.pages.addresses.{ChooseYourAddress, FindYourAddress, ReviewAndConfirmAddress}
import uk.gov.hmrc.ui.pages.common.{AreYouABusinessOrPrivateIndividual, AreYouNotifyingAsPurchaserOrOnBehalf, BeforeYouContinue, CheckYourAnswers, HasYourClientBroughtAVehicleIntoTheUkForBusinessUse, HaveYouBroughtAVehicleIntoTheUKForBusinessUse, LandingPage, NotificationTaskList, PurchaserOnBehalfOfABusinessOrIndividual, VehicleBroughtIntoNIFromEUPage}
import uk.gov.hmrc.ui.pages.notifier.{AddYourDetailsBusinessName, AddYourDetailsEmail, AddYourDetailsGuidancePage, AddYourDetailsName, AddYourDetailsPhoneNumber, IsYourAddressInTheUK}
import uk.gov.hmrc.ui.pages.purchaser.{AddPurchaserDetailsBusinessName, AddPurchaserDetailsName, IsPurchaserAddressInTheUK}
import uk.gov.hmrc.ui.pages.supplier.{CheckTheSupplierDetailsBeforeAddingVehicles, HowDoYouWantToAddVehicleDetails, UseYourPersonalDetailsAsTheSupplierDetails, VehicleBoughtFromSupplier}
import uk.gov.hmrc.ui.pages.AuthLoginPage
import uk.gov.hmrc.ui.pages.aquisition.WhichDatesDoYouHaveForTheVehicle
import uk.gov.hmrc.ui.pages.multipleVehicles.NumberOfVehicles
import uk.gov.hmrc.ui.pages.relief.{AreYouClaimingVATRelief, WhyAreYouClaimingRelief}
import uk.gov.hmrc.ui.pages.vehicles.{AddVehicleDetails, DateTheVehicleArrivedInTheUK, DoYouKnowTheCurrentVehicleRegistrationNumber, EnterTheCurrencyUsedToPayForTheVehicle, IsTheVehicleLeftOrRightHandDrive, SelectVehicleType, TotalAmountPaid, TotalValueOfOptions, VehicleIdentificationNumber, WhatIsTheCurrentVehicleRegistrationNumber, WhatIsTheMileageOfTheVehicle}

/** Base methods that are used to answer repetitive scenarios within journeys to make code more readable */
object CommonJourney {
  def loginAndStartANotification(
    affinityGroup: AffinityGroup,
    notificationType: NotificationType,
    clientSelected: Boolean = false
  ): Unit = {
    AuthLoginPage.login(affinityGroup)
    LandingPage.verifyPageDisplayed()
    LandingPage.createANewNotification()

    val vatUser = affinityGroup.userIsVATUser

    if (
      affinityGroup == AffinityGroup.OrganisationVAT ||
      affinityGroup == AffinityGroup.OrganisationVRN ||
      (affinityGroup == AffinityGroup.AgentVAT && clientSelected)
    ) {
      BeforeYouContinue.verifyMultipleVehiclesSectionPresent()
    } else {
      BeforeYouContinue.verifyMultipleVehiclesSectionNotPresent()
    }
    BeforeYouContinue.clickContinue()

    VehicleBroughtIntoNIFromEUPage(vatUser).verifyPageDisplayed()
    notificationType match {
      case NotificationType.Acquisition => VehicleBroughtIntoNIFromEUPage(vatUser).selectYesAndContinue()
      case NotificationType.Import      => VehicleBroughtIntoNIFromEUPage(vatUser).selectNoAndContinue()
    }
  }

  def selfNotifying(): Unit = {
    AreYouNotifyingAsPurchaserOrOnBehalf.verifyPageDisplayed()
    AreYouNotifyingAsPurchaserOrOnBehalf.selectOptionOneAndContinue()
  }

  def notifierIsABusiness(): Unit = {
    AreYouABusinessOrPrivateIndividual.verifyPageDisplayed()
    AreYouABusinessOrPrivateIndividual.selectOptionOneAndContinue()
  }

  def notifierIsAPrivateIndividual(): Unit = {
    AreYouABusinessOrPrivateIndividual.verifyPageDisplayed()
    AreYouABusinessOrPrivateIndividual.selectOptionTwoAndContinue()
  }

  def notifyingForABusiness(): Unit = {
    AreYouNotifyingAsPurchaserOrOnBehalf.verifyPageDisplayed()
    AreYouNotifyingAsPurchaserOrOnBehalf.selectOptionTwoAndContinue()
    PurchaserOnBehalfOfABusinessOrIndividual.verifyPageDisplayed()
    PurchaserOnBehalfOfABusinessOrIndividual.selectOptionOneAndContinue()
  }

  def notifyingForAnIndividual(): Unit = {
    AreYouNotifyingAsPurchaserOrOnBehalf.verifyPageDisplayed()
    AreYouNotifyingAsPurchaserOrOnBehalf.selectOptionTwoAndContinue()
    PurchaserOnBehalfOfABusinessOrIndividual.verifyPageDisplayed()
    PurchaserOnBehalfOfABusinessOrIndividual.selectOptionTwoAndContinue()
  }

  def vehicleBroughtInForBusinessUse(affinityGroup: AffinityGroup): Unit =
    if (affinityGroup == AffinityGroup.OrganisationVAT || affinityGroup == AffinityGroup.OrganisationVRN) {
      HaveYouBroughtAVehicleIntoTheUKForBusinessUse.verifyPageDisplayed()
      HaveYouBroughtAVehicleIntoTheUKForBusinessUse.selectYesAndContinue()
    } else if (affinityGroup == AffinityGroup.AgentVAT) {
      HasYourClientBroughtAVehicleIntoTheUkForBusinessUse.verifyPageDisplayed()
      HasYourClientBroughtAVehicleIntoTheUkForBusinessUse.selectYesAndContinue()
    }

  def vehicleBroughtInForPersonalUse(affinityGroup: AffinityGroup): Unit =
    if (affinityGroup == AffinityGroup.OrganisationVAT || affinityGroup == AffinityGroup.OrganisationVRN) {
      HaveYouBroughtAVehicleIntoTheUKForBusinessUse.verifyPageDisplayed()
      HaveYouBroughtAVehicleIntoTheUKForBusinessUse.selectNoAndContinue()
    } else if (affinityGroup == AffinityGroup.AgentVAT) {
      HasYourClientBroughtAVehicleIntoTheUkForBusinessUse.verifyPageDisplayed()
      HasYourClientBroughtAVehicleIntoTheUkForBusinessUse.selectNoAndContinue()
    }

  // TODO: More details that vary based on user answers

  /** Helper method that will allow us to confirm which CYA page we are on and verify it's correct etc., */
  def validateCheckYourAnswers(page: CYAPage, userType: AffinityGroup): Unit = {
    CheckYourAnswers(page).verifyPageDisplayed()
    CheckYourAnswers(page).checkContentIsCorrect(page, userType)
    CheckYourAnswers(page).clickContinue()
  }

  def addYourDetails(): Unit = {
    NotificationTaskList.verifyPageDisplayed()
    NotificationTaskList.verifyAddYourDetailsStatus("Incomplete")
    NotificationTaskList.clickAddYourDetails()
  }

  def addYourAddress(): Unit = {
    NotificationTaskList.verifyPageDisplayed()
    NotificationTaskList.verifyAddYourAddressStatus("Incomplete")
    NotificationTaskList.clickAddYourAddress()
  }

  def addPurchaserDetails(): Unit = {
    NotificationTaskList.verifyPageDisplayed()
    NotificationTaskList.verifyAddPurchaserDetailsStatus("Incomplete")
    NotificationTaskList.clickAddPurchaserDetails()
  }

  def addPurchaserAddress(): Unit = {
    NotificationTaskList.verifyPageDisplayed()
    NotificationTaskList.verifyAddPurchaserAddressStatus("Incomplete")
    NotificationTaskList.clickAddPurchaserAddress()
  }

  def addVehicleDetails(): Unit = {
    NotificationTaskList.verifyPageDisplayed()
    NotificationTaskList.verifyAddVehicleDetailsStatus("Incomplete")
    NotificationTaskList.clickAddVehicleDetails()
  }

  def validateAddYourDetailsGuidancePage(): Unit = {
    AddYourDetailsGuidancePage.verifyPageDisplayed()
    AddYourDetailsGuidancePage.clickContinue()
  }

  def addUserDetailsNamePhoneNumberEmailAddress(): Unit = {
    AddYourDetailsName.verifyPageDisplayed()
    AddYourDetailsName.inputIndividualDetails()
    addPhoneAndEmailDetails()
  }

  def addUserDetailsBusinessNamePhoneNumberEmailAddress(): Unit = {
    AddYourDetailsBusinessName.verifyPageDisplayed()
    AddYourDetailsBusinessName.inputBusinessDetails()
    addPhoneAndEmailDetails()
  }

  def addPhoneAndEmailDetails(): Unit = {
    AddYourDetailsPhoneNumber.verifyPageDisplayed()
    AddYourDetailsPhoneNumber.inputMobileNumber()
    AddYourDetailsEmail.verifyPageDisplayed()
    AddYourDetailsEmail.inputEmailAddress()
  }

  def addPurchaserName(): Unit = {
    AddPurchaserDetailsName.verifyPageDisplayed()
    AddPurchaserDetailsName.inputIndividualDetails()
  }

  def addPurchaserBusinessName(): Unit = {
    AddPurchaserDetailsBusinessName.verifyPageDisplayed()
    AddPurchaserDetailsBusinessName.inputBusinessDetails()
  }

  /** Helper methods that will be used by journeys to supply different types of addresses i.e., a UK specific flow or
    * details from an International Flow etc., Notifier -> self submission Purchaser -> notifying on behalf of someone
    * else Supplier -> who we are purchasing the vehicle from
    */
  // TODO: this can become generic and then used for supplier + purchaser
  def notifierHasUkDetails(): Unit = {
    IsYourAddressInTheUK.verifyPageDisplayed()
    IsYourAddressInTheUK.selectYesAndContinue()
    FindYourAddress.verifyPageDisplayed(AddressPages.Notifier)
    FindYourAddress.inputUserAddressForSearch()
    ChooseYourAddress.verifyPageDisplayed(AddressPages.Notifier)
    ChooseYourAddress.selectAnAddress()
    ReviewAndConfirmAddress.verifyPageDisplayed(AddressPages.Notifier)
    ReviewAndConfirmAddress.clickContinue()
  }

  def notifierHasInternationalDetails(): Unit = {}

  def purchaserHasUkDetails(): Unit = {
    IsPurchaserAddressInTheUK.verifyPageDisplayed()
    IsPurchaserAddressInTheUK.selectOptionOneAndContinue()
    FindYourAddress.verifyPageDisplayed(AddressPages.Purchaser)
    FindYourAddress.inputUserAddressForSearch()
    ChooseYourAddress.verifyPageDisplayed(AddressPages.Purchaser)
    ChooseYourAddress.selectAnAddress()
    ReviewAndConfirmAddress.verifyPageDisplayed(AddressPages.Purchaser)
    ReviewAndConfirmAddress.clickContinue()
  }

  def purchaserHasInternationalDetails(): Unit = {}

  def supplierHasUkDetails(): Unit = {}

  def supplierHasInternationalDetails(): Unit = {}

  /** Helper methods for adding vehicles */
  def addingVehicleBySupplier(affinityGroup: AffinityGroup): Unit =
    if (affinityGroup.userIsVATUser) HowDoYouWantToAddVehicleDetails.addBySupplierAsAVatUser()
    else HowDoYouWantToAddVehicleDetails.addBySupplierNonVatUser()

  def addVehicleBySupplierSelfSupply(datesToAdd: Seq[SelectedDates], notificationType: NotificationType): Unit = {
    UseYourPersonalDetailsAsTheSupplierDetails().verifyPageDisplayed()
    UseYourPersonalDetailsAsTheSupplierDetails().usePersonalDetailsAsSupplierDetails()
    CheckTheSupplierDetailsBeforeAddingVehicles().verifyPageDisplayed()
    CheckTheSupplierDetailsBeforeAddingVehicles().clickContinue()
    VehicleBoughtFromSupplier().verifyPageDisplayed()
    VehicleBoughtFromSupplier().clickContinue()
    WhichDatesDoYouHaveForTheVehicle().verifyPageDisplayed()
    WhichDatesDoYouHaveForTheVehicle().selectDates(datesToAdd)
    handleDatesSelected(datesToAdd, notificationType)
  }

  private def handleDatesSelected(pagesToVerify: Seq[SelectedDates], notificationType: NotificationType): Unit =
    Dates.verifyPagesDisplayed(pagesToVerify, notificationType)

  def addAmountPaidAndCurrencyUsed(notificationType: NotificationType): Unit = {
    TotalAmountPaid(notificationType).verifyPageDisplayed()
    TotalAmountPaid(notificationType).enterAmountPaidForVehicle()
    EnterTheCurrencyUsedToPayForTheVehicle(notificationType).verifyPageDisplayed()
    EnterTheCurrencyUsedToPayForTheVehicle(notificationType).inputCurrencyUsed()
    // TODO: TYPE OF VEHICLE & CYA (break into own section)
    // TODO: CHOOSE A RANDOM VEHICLE
    SelectVehicleType(notificationType).verifyPageDisplayed()
    SelectVehicleType(notificationType).chooseVehicleToNotifyAbout(VehicleInfo.VehicleType.Car)
    validateCheckYourAnswersForVehicleDetails(CYAPage.DetailsOfNotification, notificationType)
    AddVehicleDetails(notificationType, vehicleType = VehicleInfo.VehicleType.Car).verifyPageDisplayed()
    AddVehicleDetails(notificationType, vehicleType = VehicleInfo.VehicleType.Car).enterVehicleDetails()
    validateCheckYourAnswersForVehicleDetails(CYAPage.VehicleDetails, notificationType)
    // TODO: REST OF VEHICLE INFO
    // TODO: Add AMV flow / variations
    NumberOfVehicles(notificationType).verifyPageDisplayed()
    NumberOfVehicles(notificationType).notifyForOneVehicle()
    VehicleIdentificationNumber(notificationType).verifyPageDisplayed()
    VehicleIdentificationNumber(notificationType).inputVehicleIdentificationNumber()
    DoYouKnowTheCurrentVehicleRegistrationNumber().verifyPageDisplayed()
    DoYouKnowTheCurrentVehicleRegistrationNumber().selectOptionOneAndContinue()
    WhatIsTheCurrentVehicleRegistrationNumber().verifyPageDisplayed()
    WhatIsTheCurrentVehicleRegistrationNumber().inputRegistrationNumber()
    DateTheVehicleArrivedInTheUK(notificationType).verifyPageDisplayed()
    DateTheVehicleArrivedInTheUK(notificationType).inputDateVehicleArrivedInUK()
    WhatIsTheMileageOfTheVehicle(notificationType).verifyPageDisplayed()
    WhatIsTheMileageOfTheVehicle(notificationType).selectMeasurementKilometres()
    WhatIsTheMileageOfTheVehicle(notificationType).inputMileageAmount()
    IsTheVehicleLeftOrRightHandDrive(notificationType).verifyPageDisplayed()
    // TODO: Should randomize this value
    IsTheVehicleLeftOrRightHandDrive(notificationType).selectOptionOneAndContinue()
    TotalValueOfOptions().verifyPageDisplayed()
    TotalValueOfOptions().inputTotalValueOfOptions()
    AreYouClaimingVATRelief(notificationType).verifyPageDisplayed()
    // TODO: Make this a new flow / split
    AreYouClaimingVATRelief(notificationType).selectOptionOneAndContinue()
    WhyAreYouClaimingRelief(notificationType).verifyPageDisplayed()
    WhyAreYouClaimingRelief(notificationType).selectOptionOneAndContinue()
  }

  def addVehicleBySupplierAndProvideSupplyInformation(): Unit = {
    // TODO
  }

  def addVehicleDetailsUploadAVehicleSpreadsheet(): Unit = {
    HowDoYouWantToAddVehicleDetails.verifyPageDisplayed()
    HowDoYouWantToAddVehicleDetails.addBySpreadsheet()
  }

  def validateCheckYourAnswersForAddress(page: CYAPage): Unit = {
    CheckYourAnswers(page).verifyPageDisplayed()
    CheckYourAnswers(page).clickContinue()
  }

  def validateCheckYourAnswersForVehicleDetails(
    page: CYAPage,
    notificationType: NotificationType,
    supplierNumber: Int = 1,
    vehicleNumber: Int = 1
  ): Unit = {
    CheckYourAnswers(page, Some((notificationType, supplierNumber, vehicleNumber))).verifyPageDisplayed()
    CheckYourAnswers(page).clickContinue()
  }
}
