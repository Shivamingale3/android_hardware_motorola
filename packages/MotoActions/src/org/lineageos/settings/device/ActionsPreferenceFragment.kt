/*
 * SPDX-FileCopyrightText: 2015-2016 The CyanogenMod Project
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.device

import android.os.Bundle
import android.os.SystemProperties
import android.view.MenuItem
import androidx.preference.SwitchPreferenceCompat
import com.android.settingslib.widget.SettingsBasePreferenceFragment

class ActionsPreferenceFragment : SettingsBasePreferenceFragment() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.actions_panel, rootKey)
        // High touch polling rate: vendor init writes the Goodix interpolation node on this property
        findPreference<SwitchPreferenceCompat>(KEY_TOUCH_HIGH_POLLING)?.apply {
            isChecked = SystemProperties.getBoolean(PROP_TOUCH_HIGH_POLLING, false)
            setOnPreferenceChangeListener { _, value ->
                SystemProperties.set(PROP_TOUCH_HIGH_POLLING, if (value as Boolean) "1" else "0")
                true
            }
        }
        // Charge limit: vendor init programs the Motorola adaptive charge driver (stop at 80, resume at 75)
        findPreference<SwitchPreferenceCompat>(KEY_CHARGE_LIMIT)?.apply {
            isChecked = SystemProperties.getBoolean(PROP_CHARGE_LIMIT, false)
            setOnPreferenceChangeListener { _, value ->
                SystemProperties.set(PROP_CHARGE_LIMIT, if (value as Boolean) "1" else "0")
                true
            }
        }
    }

    companion object {
        private const val KEY_TOUCH_HIGH_POLLING = "touch_high_polling"
        private const val PROP_TOUCH_HIGH_POLLING = "persist.sys.touch.high_polling"
        private const val KEY_CHARGE_LIMIT = "charge_limit"
        private const val PROP_CHARGE_LIMIT = "persist.sys.charge_limit"
    }

    @Deprecated("Deprecated in Java")
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (item.itemId == android.R.id.home) {
            activity?.onBackPressedDispatcher?.onBackPressed()
            true
        } else {
            false
        }
    }
}
