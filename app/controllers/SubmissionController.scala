/*
 * Copyright 2023 HM Revenue & Customs
 *
 */

package controllers

import play.api.libs.json.{Json, __}
import play.api.mvc.{Action, AnyContent, ControllerComponents, Request, Result}
import uk.gov.hmrc.play.bootstrap.backend.controller.BackendController
import utils.IdGenerator
import Repository.mongoRepository
import models.BusinessData

import scala.util.{Success, Failure, Try}

import javax.inject.{Inject, Singleton}
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.Future

@Singleton()
class SubmissionController @Inject()(idGenerator: IdGenerator, cc: ControllerComponents, repo: mongoRepository) extends BackendController(cc):

  val submit: Action[AnyContent] = {
    Action:
      Ok(
        Json.obj(
          "utr" -> idGenerator.generate
        )
      )
  }

  def submitBusinessData: Action[AnyContent] = Action.async { implicit request =>
    val data = request.body.asJson.get.as[BusinessData]

    val businessNameExists = repo.read(data.businessName)

    businessNameExists.flatMap { value =>
      if (value != null) {
        Future.successful(BadRequest("A business with that name is already registered"))
      } else {
        repo.create(data).flatMap {
          case true => Future.successful(Ok)
          case false => Future.successful(InternalServerError)
        }
      }
    }
  }

  def readBusinessData: Action[AnyContent] = Action.async { request =>
    val name = request.body.asJson.get.as[String]

    repo.read(name).map { response =>
      if (response != null) {
        Ok(response.toString)
      } else {
        NotFound
      }
    }
  }

  def updateBusinessData(): Action[AnyContent] = Action.async { request =>
    val name = (request.body.asJson.get \ "businessName").as[String]
    val data = (request.body.asJson.get \ "newData").as[BusinessData]

    repo.update(name, data).map {
      case true => Ok
      case false => NotFound
    }
  }

  def deleteBusinessData(): Action[AnyContent] = Action.async { request =>
    val name = request.body.asJson.get.as[String]

    repo.delete(name).map {
      case true => Ok
      case false => NotFound
    }
  }

  def dropData: Action[AnyContent] = Action {
    repo.drop
    Ok("done")
  }