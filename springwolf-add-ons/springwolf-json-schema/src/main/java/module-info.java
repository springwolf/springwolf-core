// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.addons.json.schema {
    requires static lombok;
    requires transitive io.github.springwolf.core;
    requires transitive io.github.springwolf.asyncapi;
    requires org.jspecify;
    requires transitive tools.jackson.core;
    requires tools.jackson.databind;
    requires org.slf4j;
    requires transitive spring.context;

    exports io.github.springwolf.addons.json_schema;
    exports io.github.springwolf.addons.json_schema.configuration;
}
