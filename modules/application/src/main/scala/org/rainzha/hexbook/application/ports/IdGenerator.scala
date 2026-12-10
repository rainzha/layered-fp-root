package org.rainzha.hexbook.application.ports

import org.rainzha.hexbook.domain.SubscriptionId
import zio.*

trait IdGenerator:
  def newSubscriptionId: UIO[SubscriptionId]

object IdGenerator:
  type Service = IdGenerator
