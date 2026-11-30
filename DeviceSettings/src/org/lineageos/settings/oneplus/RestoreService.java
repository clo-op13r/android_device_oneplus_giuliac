/* SPDX-License-Identifier: Apache-2.0 */
package org.lineageos.settings.oneplus;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class RestoreService extends Service {
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        HapticStyle.restore(this);
        stopSelf();
        return START_NOT_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
