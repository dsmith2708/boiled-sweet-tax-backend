/*
 * Copyright 2025 HM Revenue & Customs
 *
 */

package Repository

import models.BusinessData
import org.mongodb.scala.bson.BsonDocument
import org.mongodb.scala.model.Filters
import org.mongodb.scala.{Document, FindObservable, SingleObservable, SingleObservableFuture}
import org.mongodb.scala.result.{DeleteResult, InsertOneResult}
import uk.gov.hmrc.mongo.MongoComponent
import uk.gov.hmrc.mongo.play.json.PlayMongoRepository

import javax.inject.Inject
import scala.collection.View.Filter
import scala.concurrent.{ExecutionContext, Future}
import scala.util.Try
import org.mongodb.scala.model.Filters.*


class mongoRepository @Inject()(
                                mongoComponent: MongoComponent
                              )(implicit ec: ExecutionContext
                              ) extends PlayMongoRepository[BusinessData](
  collectionName = "BST-registration-data",
  mongoComponent = mongoComponent,
  domainFormat   = BusinessData.format,
  indexes        = Seq.empty
  
) {
  // queries and updates can now be implemented with the available `collection: org.mongodb.scala.MongoCollection`
  
  def create(data: BusinessData): Future[Boolean] = {
      collection.insertOne(data).head().map(
        !_.getInsertedId.isNull
      )
  }
  
  def read(name: String): Future[BusinessData] = {
    collection.find(equal("businessName", name)).head()
  }
  
  def update(name: String, data: BusinessData): Future[Boolean] = {
    collection.replaceOne(equal("businessName", name), data).head().map(
      _.getMatchedCount > 0
    )
  }
  
  def delete(name: String): Future[Boolean] = {
    collection.deleteOne(equal("businessName", name)).head().map(
      _.getDeletedCount > 0
    )
  }

  def drop = {
    collection.drop().toFuture()
  }



}
