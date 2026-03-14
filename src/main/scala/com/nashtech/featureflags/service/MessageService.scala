package com.nashtech.featureflags.service

import com.nashtech.featureflags.config.FeatureFlags
import com.nashtech.featureflags.util.Constants._

class MessageService {

  def getMessage: String = {

    if (!FeatureFlags.newFeatureEnabled) {
      return "Feature is currently disabled."
    }

    FeatureFlags.messageVariant match {
      case FRIENDLY => "Hey there! Welcome to our awesome feature."
      case FORMAL => "Hello. This feature is now available."
      case CASUAL => "The feature is live."
      case _ => "Default message, not matched with any pattern."
    }
  }

}
