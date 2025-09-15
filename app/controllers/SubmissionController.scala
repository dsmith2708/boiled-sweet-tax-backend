/*
 * Copyright 2023 HM Revenue & Customs
 *
 */

package controllers

import play.api.libs.json.Json
import play.api.mvc.{Action, AnyContent, ControllerComponents}
import uk.gov.hmrc.play.bootstrap.backend.controller.BackendController
import utils.IdGenerator

import javax.inject.{Inject, Singleton}

@Singleton()
class SubmissionController @Inject()(idGenerator: IdGenerator, cc: ControllerComponents) extends BackendController(cc):

  val submit: Action[AnyContent] =
    Action:
      Ok(
        Json.obj(
          "utr" -> idGenerator.generate
        )
      )
