package com.nashtech.featureflags.config

import com.typesafe.config.ConfigFactory

object FeatureFlags {

  private val config = ConfigFactory.load()

  val newFeatureEnabled: Boolean =
    config.getBoolean("feature-flags.new-feature-enabled")

  val messageVariant: String =
    config.getString("feature-flags.message-variant")

}