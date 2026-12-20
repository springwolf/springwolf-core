// SPDX-License-Identifier: Apache-2.0
module io.github.springwolf.plugins.jms {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires io.github.springwolf.bindings;
    requires static transitive io.github.springwolf.web;
    requires jakarta.messaging;
    requires org.slf4j;
    requires spring.boot;
    requires spring.boot.autoconfigure;
    requires spring.context;
    requires spring.core;
    requires spring.jms;
    requires spring.web;
    requires static org.jspecify;

    exports io.github.springwolf.plugins.jms.asyncapi.scanners.bindings;
    exports io.github.springwolf.plugins.jms.configuration;
    exports io.github.springwolf.plugins.jms.configuration.properties;
    exports io.github.springwolf.plugins.jms.controller;
    exports io.github.springwolf.plugins.jms.publish;
}
