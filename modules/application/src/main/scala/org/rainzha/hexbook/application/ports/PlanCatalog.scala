package org.rainzha.hexbook.application.ports

import org.rainzha.hexbook.application.ApplicationError
import org.rainzha.hexbook.domain.{Plan, PlanId}
import zio.*

trait PlanCatalog:
  def get(planId: PlanId): IO[ApplicationError, Plan]
  def listAll: UIO[List[Plan]]

object PlanCatalog:
  type Service = PlanCatalog
