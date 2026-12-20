// SPDX-License-Identifier: Apache-2.0
module io.github.springwolf.plugins.stomp {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires static org.jspecify;
    requires org.slf4j;
    requires spring.context;
    requires spring.boot;
    requires spring.boot.autoconfigure;
    requires spring.core;
    requires spring.messaging;

    exports io.github.springwolf.plugins.stomp.asyncapi.scanners.bindings;
    exports io.github.springwolf.plugins.stomp.asyncapi.scanners.common;
    exports io.github.springwolf.plugins.stomp.asyncapi.scanners.common.header;
    exports io.github.springwolf.plugins.stomp.asyncapi.scanners.operation.annotations;
    exports io.github.springwolf.plugins.stomp.configuration;
    exports io.github.springwolf.plugins.stomp.configuration.properties;
}
