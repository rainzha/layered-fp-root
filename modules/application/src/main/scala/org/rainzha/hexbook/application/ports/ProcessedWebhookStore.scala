package org.rainzha.hexbook.application.ports

import org.rainzha.hexbook.application.ApplicationError
import zio.*

/** Deduplication boundary for PSP callbacks (idempotent webhook deliveries). */
trait ProcessedWebhookStore:
  /** @return `true` if this `eventId` was seen for the first time */
  def claimEvent(eventId: String): IO[ApplicationError, Boolean]

object ProcessedWebhookStore:
  type Service = ProcessedWebhookStore
