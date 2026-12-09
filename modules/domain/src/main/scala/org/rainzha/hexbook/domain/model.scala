package org.rainzha.hexbook.domain

import java.time.Instant

enum SubscriptionStatus:
  case Active, PendingCancellation

final case class Plan(
    id: PlanId,
    name: String,

    /** Monthly price in minor units (e.g. cents); billing book will expand this. */
    priceMinorUnits: Long
)

final case class Subscription(
    id: SubscriptionId,
    customerId: CustomerId,
    planId: PlanId,
    status: SubscriptionStatus,
    createdAt: Instant
)

object Subscription:
  def create(
      id: SubscriptionId,
      customerId: CustomerId,
      planId: PlanId,
      createdAt: Instant
  ): Subscription = Subscription(id, customerId, planId, SubscriptionStatus.Active, createdAt)
