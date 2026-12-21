/*
 * Copyright (C) 2025 AxionOS Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file
 * except in compliance with the License. You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the
 * License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */

package com.android.axion.widgets.utils

import android.content.Context
import android.graphics.drawable.Drawable
import com.android.axion.quicklook.client.R as QuickLookR

object WeatherUtils {

    fun getWeatherIcon(
        context: Context,
        @Suppress("UNUSED_PARAMETER") conditionCode: Int,
    ): Drawable? {
        // Yugen does not include OmniJawsClient in frameworks/base, so fall back to the
        // bundled QuickLook weather icon.
        return try {
            context.getDrawable(QuickLookR.drawable.ic_weather_default)
        } catch (_: Exception) {
            null
        }
    }
}
