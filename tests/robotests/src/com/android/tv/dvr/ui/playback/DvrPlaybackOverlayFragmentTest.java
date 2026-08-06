/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.tv.dvr.ui.playback;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import android.content.Intent;
import com.android.tv.dvr.ui.DvrUiHelper;
import com.android.tv.testing.TvRobolectricTestRunner;
import com.android.tv.util.Utils;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(TvRobolectricTestRunner.class)
public class DvrPlaybackOverlayFragmentTest {

    @Test
    public void testPinCheckNotTrustedFromExternalIntent() {
        Intent externalIntent = new Intent();
        externalIntent.putExtra(Utils.EXTRA_KEY_RECORDED_PROGRAM_PIN_CHECKED, true);
        externalIntent.putExtra(Utils.EXTRA_KEY_RECORDED_PROGRAM_ID, 123L);
        // Verify that boolean extra is present but program remains locked in DvrUiHelper
        boolean pinCheckedFromIntent =
                externalIntent.getBooleanExtra(
                        Utils.EXTRA_KEY_RECORDED_PROGRAM_PIN_CHECKED, false);
        assertTrue(pinCheckedFromIntent);


        long programId =
               externalIntent.getLongExtra(Utils.EXTRA_KEY_RECORDED_PROGRAM_ID, -1);
        boolean isUnlocked = DvrUiHelper.isProgramUnlocked(programId);
        assertFalse(isUnlocked);
    }
}
