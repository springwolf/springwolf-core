// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.plugins.stomp {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires static org.jspecify;
    requires org.slf4j;
    requires transitive spring.context;
    requires spring.boot;
    requires transitive spring.boot.autoconfigure;
    requires transitive spring.core;
    requires transitive spring.messaging;

    exports io.github.springwolf.plugins.stomp.asyncapi.scanners.bindings;
    exports io.github.springwolf.plugins.stomp.asyncapi.scanners.common;
    exports io.github.springwolf.plugins.stomp.asyncapi.scanners.common.header;
    exports io.github.springwolf.plugins.stomp.asyncapi.scanners.operation.annotations;
    exports io.github.springwolf.plugins.stomp.configuration;
    exports io.github.springwolf.plugins.stomp.configuration.properties;
}
