package org.rainzha.hexbook.application.ports

import org.rainzha.hexbook.application.ApplicationError
import org.rainzha.hexbook.domain.{Subscription, SubscriptionId}
import zio.*

trait SubscriptionRepository:
  def find(id: SubscriptionId): IO[ApplicationError, Option[Subscription]]
  def save(subscription: Subscription): IO[ApplicationError, Unit]

object SubscriptionRepository:
  type Service = SubscriptionRepository
