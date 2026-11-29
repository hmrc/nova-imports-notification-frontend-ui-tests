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

package uk.gov.hmrc.ui.helpers

import org.openqa.selenium.By
import uk.gov.hmrc.ui.data.{RandomData, RandomValueGenerator}

object VehicleInfo {
  enum VehicleDetails:
    case Make, Model, Derivative, Trim, BodyType, HcvType, CabType, Version, MotorcycleType, MotorcycleStyle,
      MotorcycleVersion,
      Transmission, FuelType, EngineSize, MakeOfBaseVehicle, BrakeHorsepower

  // Combination of vehicle data that we can grab using the Type. It'll return all fields related to that vehicle and max length
  val allVehicleDetailsCombinations: Map[VehicleType, List[(VehicleDetails, Int)]] = Map(
    VehicleType.Tractor      -> List(
      (VehicleDetails.Make, 50),
      (VehicleDetails.Model, 50),
      (VehicleDetails.Derivative, 50),
      (VehicleDetails.BrakeHorsepower, 4)
    ),
    VehicleType.Car          -> List(
      (VehicleDetails.Make, 50),
      (VehicleDetails.Model, 50),
      (VehicleDetails.Derivative, 50),
      (VehicleDetails.Trim, 50),
      (VehicleDetails.BodyType, 20)
    ),
    VehicleType.Construction -> List(
      (VehicleDetails.Make, 50),
      (VehicleDetails.Model, 50),
      (VehicleDetails.Derivative, 50)
    ),
    VehicleType.HCV          -> List(
      (VehicleDetails.Make, 50),
      (VehicleDetails.Model, 50),
      (VehicleDetails.HcvType, 50),
      (VehicleDetails.CabType, 100)
    ),
    VehicleType.LCV          -> List(
      (VehicleDetails.Make, 50),
      (VehicleDetails.Model, 50),
      (VehicleDetails.Derivative, 50),
      (VehicleDetails.Trim, 50),
      (VehicleDetails.BodyType, 20)
    ),
    VehicleType.Motorcycle   -> List(
      (VehicleDetails.Make, 50),
      (VehicleDetails.Model, 50),
      (VehicleDetails.Derivative, 50),
      (VehicleDetails.MotorcycleVersion, 50),
      (VehicleDetails.MotorcycleType, 50),
      (VehicleDetails.MotorcycleStyle, 20),
      (VehicleDetails.Transmission, 30),
      (VehicleDetails.FuelType, 10),
      (VehicleDetails.EngineSize, 5)
    ),
    VehicleType.MotorCaravan -> List(
      (VehicleDetails.Make, 50),
      (VehicleDetails.BodyType, 30),
      (VehicleDetails.Model, 50),
      (VehicleDetails.Version, 50),
      (VehicleDetails.MakeOfBaseVehicle, 50),
      (VehicleDetails.Derivative, 50)
    )
  )

  def selector(vehicleDetails: VehicleDetails): By = vehicleDetails match {
    case VehicleDetails.Make              => By.id("make")
    case VehicleDetails.Model             => By.id("model")
    case VehicleDetails.Derivative        => By.id("derivative")
    case VehicleDetails.Trim              => By.id("trim")
    case VehicleDetails.BodyType          => By.id("bodyType")
    case VehicleDetails.HcvType           => By.id("hcvType")
    case VehicleDetails.CabType           => By.id("cabType")
    case VehicleDetails.Version           => By.id("version")
    case VehicleDetails.MotorcycleType    => By.id("motorcycleType")
    case VehicleDetails.MotorcycleStyle   => By.id("motorcycleStyle")
    case VehicleDetails.MotorcycleVersion => By.id("motorcycleVersion")
    case VehicleDetails.Transmission      => By.id("transmission")
    case VehicleDetails.FuelType          => By.id("fuelType")
    case VehicleDetails.EngineSize        => By.id("engineSize")
    case VehicleDetails.MakeOfBaseVehicle => By.id("makeOfBaseVehicle")
    case VehicleDetails.BrakeHorsepower   => By.id("brakeHorsepower")
  }

  def generateVehicleData(vehicleDetails: VehicleDetails, maxLength: Int): String =
    if (vehicleDetails.equals(VehicleDetails.EngineSize) || vehicleDetails.equals(VehicleDetails.BrakeHorsepower)) {
      RandomValueGenerator.generateVehicleDetailsInfoNumerical(maxLength)
    } else {
      RandomValueGenerator.generateVehicleDetailInfoString(maxLength)
    }

  enum VehicleType {
    case Tractor, Car, Construction, HCV, LCV, Motorcycle, MotorCaravan

    def url: String = this match {
      case Tractor      => "agricultural-tractor-details"
      case Car          => "car-details"
      case Construction => "construction-plant-machinery-special-vehicle-details"
      case HCV          => "heavy-commercial-vehicle-details"
      case LCV          => "light-commercial-vehicle-details"
      case Motorcycle   => "motorcycle-scooter-moped-details"
      case MotorCaravan => "motor-caravan-details"
    }

    def heading: String = this match {
      case Tractor      => "Enter the agricultural tractor details"
      case Car          => "Enter the car details"
      case Construction => "Enter the construction, plant and machinery or special purpose vehicle details"
      case HCV          => "Enter the heavy commercial vehicle details"
      case LCV          => "Enter the light commercial vehicle details"
      case Motorcycle   => "Enter the motorcycle, scooter or moped details"
      case MotorCaravan => "Enter the motor caravan details"
    }

    def selector: By = this match {
      case Tractor      => By.cssSelector("label[for='value']")
      case Car          => By.cssSelector("label[for='value-2']")
      case Construction => By.cssSelector("label[for='value-3']")
      case HCV          => By.cssSelector("label[for='value-4']")
      case LCV          => By.cssSelector("label[for='value-5']")
      case Motorcycle   => By.cssSelector("label[for='value-6']")
      case MotorCaravan => By.cssSelector("label[for='value-7']")
    }
  }
}
