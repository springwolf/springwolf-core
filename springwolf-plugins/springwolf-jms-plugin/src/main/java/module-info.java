// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.plugins.jms {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires io.github.springwolf.bindings;
    requires static transitive io.github.springwolf.web;
    requires jakarta.messaging;
    requires org.slf4j;
    requires spring.boot;
    requires transitive spring.boot.autoconfigure;
    requires transitive spring.context;
    requires transitive spring.core;
    requires transitive spring.jms;
    requires spring.web;
    requires static org.jspecify;

    exports io.github.springwolf.plugins.jms.asyncapi.scanners.bindings;
    exports io.github.springwolf.plugins.jms.configuration;
    exports io.github.springwolf.plugins.jms.configuration.properties;
    exports io.github.springwolf.plugins.jms.controller;
    exports io.github.springwolf.plugins.jms.publish;
}
