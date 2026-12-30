// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.addons.kotlinx.serialization.model.converter {
    requires transitive io.github.springwolf.core;
    requires transitive spring.context;
    requires spring.boot.autoconfigure;
    requires transitive io.swagger.v3.core;
    requires transitive io.swagger.v3.oas.models;
    requires org.jetbrains.annotations;
    requires kotlinx.serialization.core;
    requires kotlin.reflect;
    requires transitive kotlin.stdlib;

    exports io.github.springwolf.addons.kotlinx_serialization_model_converter.converter;
    exports io.github.springwolf.addons.kotlinx_serialization_model_converter.configuration;
}
