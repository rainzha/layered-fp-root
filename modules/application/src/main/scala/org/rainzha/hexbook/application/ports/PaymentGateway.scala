package org.rainzha.hexbook.application.ports

import org.rainzha.hexbook.application.ApplicationError
import org.rainzha.hexbook.domain.{Plan, Subscription}
import zio.*

/** Outbound port for card vault / PSP (Stripe-like). HTTP implementation: `hexbook.adapters.http.HttpPaymentGateway`.
  */
trait PaymentGateway:
  def onSubscriptionCreated(subscription: Subscription, plan: Plan): IO[ApplicationError, Unit]

object PaymentGateway:
  type Service = PaymentGateway
