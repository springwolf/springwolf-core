// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.addons.common.model.converters {
    requires io.github.springwolf.core;
    requires transitive spring.context;
    requires com.fasterxml.jackson.annotation;
    requires tools.jackson.databind;
    requires io.swagger.v3.oas.annotations;
    requires transitive io.swagger.v3.core;
    requires transitive io.swagger.v3.oas.models;
    requires java.money;

    exports io.github.springwolf.addons.common_model_converters.configuration;
    exports io.github.springwolf.addons.common_model_converters.converters;
    exports io.github.springwolf.addons.common_model_converters.converters.enums;
    exports io.github.springwolf.addons.common_model_converters.converters.monetaryamount;
}
