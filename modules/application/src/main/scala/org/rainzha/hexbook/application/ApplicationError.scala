package org.rainzha.hexbook.application

import org.rainzha.hexbook.domain.{DomainError, PlanId}

/** Application-level failures (orchestration + ports), distinct from [[org.rainzha.hexbook.domain.DomainError]]. */
enum ApplicationError:
  case PlanNotFound(planId: PlanId)
  case DomainViolation(error: DomainError)
  case SubscriptionNotFound
  case StorageFailure(message: String)
  case PaymentProviderFailure(message: String)
