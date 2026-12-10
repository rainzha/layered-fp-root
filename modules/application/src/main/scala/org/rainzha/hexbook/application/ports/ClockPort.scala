package org.rainzha.hexbook.application.ports

import zio.*

import java.time.Instant

/** Driving out time for testability (adapter can wrap [[zio.Clock]]). */
trait ClockPort:
  def instant: UIO[Instant]

object ClockPort:
  type Service = ClockPort
