/*
 * Copyright 2025 HM Revenue & Customs
 *
 */

package utils

import java.util.UUID
import javax.inject.{Inject, Singleton}


@Singleton
class IdGenerator @Inject():
  def generate: String = UUID.randomUUID().toString
