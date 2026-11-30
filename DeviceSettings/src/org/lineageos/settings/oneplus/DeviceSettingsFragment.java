/* SPDX-License-Identifier: Apache-2.0 */
package org.lineageos.settings.oneplus;

import android.os.Bundle;
import android.widget.Toast;

import androidx.preference.ListPreference;

import com.android.settingslib.widget.SettingsBasePreferenceFragment;

public class DeviceSettingsFragment extends SettingsBasePreferenceFragment {
    private ListPreference mHapticStyle;

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.device_settings, rootKey);

        if (HapticStyle.isSupported(requireContext())) {
            mHapticStyle = findPreference(HapticStyle.KEY);
            mHapticStyle.setSummaryProvider(ListPreference.SimpleSummaryProvider.getInstance());
            mHapticStyle.setOnPreferenceChangeListener((preference, newValue) -> {
                if (!HapticStyle.setCurrent(requireContext(), (String) newValue)) {
                    Toast.makeText(requireContext(), R.string.haptic_effect_style_error,
                            Toast.LENGTH_SHORT).show();
                    return false;
                }
                return true;
            });
        } else {
            getPreferenceScreen().removePreference(findPreference("haptics_category"));
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mHapticStyle != null) {
            mHapticStyle.setValue(HapticStyle.getCurrent(requireContext()));
        }
    }
}
