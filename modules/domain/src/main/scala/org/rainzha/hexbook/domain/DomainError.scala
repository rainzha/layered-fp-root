package org.rainzha.hexbook.domain

/** Pure domain failures—no stack traces, no effect types. */
enum DomainError:
  case AlreadyPendingCancellation
  case SubscriptionNotActive
