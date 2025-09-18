/*
 * Copyright 2025 HM Revenue & Customs
 *
 */

package models
import play.api.libs.json._
case class BusinessData(
                       businessName: String,
                       businessDate: BusinessDate,
                       businessAddress: BusinessAddress
                       )

case class BusinessDate(day: String, month: String, year: String)

case class BusinessAddress(houseNumber: String, street: String, city: String, county: String, postcode: String)


object BusinessData {
  implicit lazy val format: OFormat[BusinessData] = Json.format[BusinessData]
}

object BusinessDate {
  implicit lazy val format: OFormat[BusinessDate] = Json.format[BusinessDate]
}

object BusinessAddress {
  implicit lazy val format: OFormat[BusinessAddress] = Json.format[BusinessAddress]
}