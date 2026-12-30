// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.plugins.kafka {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires io.github.springwolf.bindings;
    requires static transitive io.github.springwolf.web;
    requires kafka.clients;
    requires org.slf4j;
    requires transitive spring.beans;
    requires transitive spring.context;
    requires transitive spring.core;
    requires transitive spring.kafka;
    requires spring.boot;
    requires transitive spring.boot.autoconfigure;
    requires transitive spring.boot.kafka;
    requires spring.web;
    requires static org.jspecify;

    exports io.github.springwolf.plugins.kafka.asyncapi.components.header;
    exports io.github.springwolf.plugins.kafka.asyncapi.scanners.bindings;
    exports io.github.springwolf.plugins.kafka.asyncapi.scanners.common;
    exports io.github.springwolf.plugins.kafka.asyncapi.scanners.common.header;
    exports io.github.springwolf.plugins.kafka.asyncapi.scanners.common.inferrer;
    exports io.github.springwolf.plugins.kafka.configuration;
    exports io.github.springwolf.plugins.kafka.configuration.properties;
    exports io.github.springwolf.plugins.kafka.controller;
    exports io.github.springwolf.plugins.kafka.producer;
    exports io.github.springwolf.plugins.kafka.publish;
}
