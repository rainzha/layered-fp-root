package org.rainzha.hexbook.domain

import munit.FunSuite

import java.time.Instant
import java.util.UUID

final class SubscriptionRulesSuite extends FunSuite:
  private val t0 = Instant.parse("2026-01-01T00:00:00Z")
  private val subActive = Subscription.create(
    SubscriptionId.fromUuid(UUID.randomUUID()),
    CustomerId.unsafe("cust-1"),
    PlanId.unsafe("plan-basic"),
    t0
  )

  test("requestCancellation moves Active to PendingCancellation"):
    val Right(updated) = SubscriptionRules.requestCancellation(subActive): @unchecked
    assertEquals(updated.status, SubscriptionStatus.PendingCancellation)

  test("requestCancellation is rejected when already pending"):
    val Right(pending) = SubscriptionRules.requestCancellation(subActive): @unchecked
    val Left(err)      = SubscriptionRules.requestCancellation(pending): @unchecked
    assertEquals(err, DomainError.AlreadyPendingCancellation)

  test("changePlan updates plan when Active"):
    val Right(changed) = SubscriptionRules.changePlan(subActive, PlanId.unsafe("plan-pro")): @unchecked
    assertEquals(changed.planId, PlanId.unsafe("plan-pro"))

  test("changePlan rejected when PendingCancellation"):
    val Right(pending) = SubscriptionRules.requestCancellation(subActive): @unchecked
    val Left(err)      = SubscriptionRules.changePlan(pending, PlanId.unsafe("plan-pro")): @unchecked
    assertEquals(err, DomainError.SubscriptionNotActive)

end SubscriptionRulesSuite
