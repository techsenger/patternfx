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

package com.techsenger.patternfx.core;

/**
 * The base of the params of a component. Every template has its own {@code ComponentParams} that extends it.
 *
 * @author Pavel Castornii
 */
public abstract class AbstractComponentParams {

    /**
     * Validates the params. Called before the params are used to construct a component. Subclasses adding their
     * own required fields should override this method to validate them.
     *
     * <p>Framework contract: This method is intended to be called exclusively by the component being constructed
     * from these params, which may live in a different module than this class. Direct invocation by user code
     * results in undefined behavior.
     */
    public void validate() { }

    /**
     * Guards a setter: subclasses call it before changing a value.
     *
     * @throws IllegalStateException if a component has already been constructed from these params.
     */
    protected abstract void checkNotValidated();
}
