package org.rainzha.hexbook.domain

/** Business rules as pure functions (functional core). */
object SubscriptionRules:

  def requestCancellation(subscription: Subscription): Either[DomainError, Subscription] =
    subscription.status match {
      case SubscriptionStatus.PendingCancellation =>
        Left(DomainError.AlreadyPendingCancellation)

      case SubscriptionStatus.Active =>
        Right(subscription.copy(status = SubscriptionStatus.PendingCancellation))
    }

  def changePlan(subscription: Subscription, newPlanId: PlanId): Either[DomainError, Subscription] =
    subscription.status match {
      case SubscriptionStatus.PendingCancellation =>
        Left(DomainError.SubscriptionNotActive)

      case SubscriptionStatus.Active =>
        Right(subscription.copy(planId = newPlanId))
    }
