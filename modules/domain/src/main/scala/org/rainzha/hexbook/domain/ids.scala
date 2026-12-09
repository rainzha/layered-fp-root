package org.rainzha.hexbook.domain

import java.util.UUID

/** Strongly-typed identifiers (opaque). No ZIO / no I/O in this module. */
opaque type CustomerId <: String     = String
opaque type SubscriptionId <: String = String
opaque type PlanId <: String         = String

object CustomerId:
  def fromString(s: String): Either[String, CustomerId] =
    val t = s.trim
    if t.nonEmpty then Right(t) else Left("customerId must be non-empty")

  def unsafe(s: String): CustomerId = s

object SubscriptionId:
  def fromUUID(uuid: UUID): SubscriptionId = uuid.toString

  def fromString(s: String): Either[String, SubscriptionId] =
    scala.util.Try(UUID.fromString(s.trim))
      .toEither
      .left
      .map(_.getMessage)
      .map(_.toString)

object PlanId:
  def fromString(s: String): Either[String, PlanId] =
    val t = s.trim
    if t.nonEmpty then Right(t) else Left("planId must be non-empty")

  def unsafe(s: String): PlanId = s
