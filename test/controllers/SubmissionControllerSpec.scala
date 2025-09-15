/*
 * Copyright 2023 HM Revenue & Customs
 *
 */

package controllers

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpecLike
import play.api.http.Status
import play.api.libs.json.Json
import play.api.test.FakeRequest
import play.api.test.Helpers.*
import utils.IdGenerator

class SubmissionControllerSpec extends AnyWordSpecLike with Matchers:

  val fakeRequest = FakeRequest("POST", "/submit")

  "POST /submit" should:
    "return 200" in:
      val fakeIdGenerator = new IdGenerator {
        override def generate: String = "1234567890"
      }
      val controller = new SubmissionController(fakeIdGenerator, stubControllerComponents())
      val result = controller.submit(fakeRequest)
      status(result) shouldBe Status.OK
      contentAsJson(result) shouldBe Json.obj("utr" -> "1234567890")

