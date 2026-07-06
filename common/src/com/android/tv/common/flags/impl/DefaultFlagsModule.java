/*
 * Copyright (C) 2019 The Android Open Source Project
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
package com.android.tv.common.flags.impl;

import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;

import com.android.tv.common.flags.BackendKnobsFlags;
import com.android.tv.common.flags.CloudEpgFlags;
import com.android.tv.common.flags.DvrFlags;
import com.android.tv.common.flags.LegacyFlags;
import com.android.tv.common.flags.StartupFlags;
import com.android.tv.common.flags.TunerFlags;
import com.android.tv.common.flags.UiFlags;

/** Provides default flags. */
@Module
public interface DefaultFlagsModule {

    @Binds
    @Reusable
    BackendKnobsFlags bindBackendKnobsFlags(DefaultBackendKnobsFlags impl);

    @Binds
    @Reusable
    CloudEpgFlags bindCloudEpgFlags(DefaultCloudEpgFlags impl);

    @Binds
    @Reusable
    DvrFlags bindDvrFlags(DefaultDvrFlags impl);

    @Provides
    @Reusable
    static LegacyFlags provideLegacyFlags() {
        return DefaultLegacyFlags.DEFAULT;
    }

    @Binds
    @Reusable
    StartupFlags bindStartupFlags(DefaultStartupFlags impl);

    @Binds
    @Reusable
    TunerFlags bindTunerFlags(DefaultTunerFlags impl);

    @Binds
    @Reusable
    UiFlags bindUiFlags(DefaultUiFlags impl);
}
