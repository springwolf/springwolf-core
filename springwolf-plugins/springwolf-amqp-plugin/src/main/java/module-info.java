// SPDX-License-Identifier: Apache-2.0
module io.github.springwolf.plugins.amqp {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires io.github.springwolf.bindings;
    requires static transitive io.github.springwolf.web;
    requires org.slf4j;
    requires spring.context;
    requires spring.core;
    requires spring.boot;
    requires spring.boot.autoconfigure;
    requires spring.amqp;
    requires spring.rabbit;
    requires static spring.web;
    requires static org.jspecify;

    exports io.github.springwolf.plugins.amqp.asyncapi.scanners.bindings;
    exports io.github.springwolf.plugins.amqp.asyncapi.scanners.channels;
    exports io.github.springwolf.plugins.amqp.asyncapi.scanners.common.headers;
    exports io.github.springwolf.plugins.amqp.asyncapi.scanners.common.inferrer;
    exports io.github.springwolf.plugins.amqp.configuration;
    exports io.github.springwolf.plugins.amqp.configuration.properties;
    exports io.github.springwolf.plugins.amqp.controller;
    exports io.github.springwolf.plugins.amqp.publish;
}
