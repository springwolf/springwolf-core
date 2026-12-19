// SPDX-License-Identifier: Apache-2.0
module io.github.springwolf.plugins.sqs {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires io.github.springwolf.bindings;
    requires static transitive io.github.springwolf.web;
    requires static org.jspecify;
    requires org.slf4j;
    requires spring.cloud.aws.sqs;
    requires spring.context;
    requires spring.messaging;
    requires spring.core;
    requires spring.boot;
    requires spring.boot.autoconfigure;
    requires spring.web;

    exports io.github.springwolf.plugins.sqs.asyncapi.scanners.bindings;
    exports io.github.springwolf.plugins.sqs.configuration;
    exports io.github.springwolf.plugins.sqs.configuration.properties;
    exports io.github.springwolf.plugins.sqs.controller;
    exports io.github.springwolf.plugins.sqs.publish;
}
