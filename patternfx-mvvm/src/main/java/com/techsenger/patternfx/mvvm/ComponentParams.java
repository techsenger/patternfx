/*
 * Copyright 2024-2026 Pavel Castornii.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.techsenger.patternfx.mvvm;

import com.techsenger.patternfx.core.AbstractComponentParams;

/**
 * The params of a component. After a component has been constructed from them they can't be changed.
 *
 * @author Pavel Castornii
 */
public class ComponentParams extends AbstractComponentParams {

    private boolean validated;

    @Override
    protected final void checkNotValidated() {
        if (validated) {
            throw new IllegalStateException("Params can't be changed after they have been validated");
        }
    }

    void markValidated() {
        this.validated = true;
    }
}
