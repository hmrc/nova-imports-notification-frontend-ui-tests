package uk.gov.hmrc.ui.helpers

enum VehicleType:
  case Tractor, Car, Construction, HCV, LCV, Motorcycle, MotorCaravan

  def url: String = this match {
    case Tractor => "agricultural-tractor-details"
    case Car => "car-details"
    case Construction => "construction-plant-machinery-special-vehicle-details"
    case HCV => "heavy-commercial-vehicle-details"
    case LCV => "light-commercial-vehicle-details"
    case Motorcycle => "motorcycle-scooter-moped-details"
    case MotorCaravan => "motor-caravan-details"
  }

  def heading: String = this match {
    case Tractor => "Enter the agricultural tractor details"
    case Car => "Enter the car details"
    case Construction => "Enter the construction, plant and machinery or special purpose vehicle details"
    case HCV => "Enter the heavy commercial vehicle details"
    case LCV => "Enter the light commercial vehicle details"
    case Motorcycle => "Enter the motorcycle, scooter or moped details"
    case MotorCaravan => "Enter the motor caravan details"
  }