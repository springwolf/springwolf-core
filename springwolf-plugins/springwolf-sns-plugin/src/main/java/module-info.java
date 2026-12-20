// SPDX-License-Identifier: Apache-2.0
module io.github.springwolf.plugins.sns {
    requires static lombok;
    requires transitive io.github.springwolf.core;
    requires io.github.springwolf.bindings;
    requires static transitive io.github.springwolf.web;
    requires static org.jspecify;
    requires org.slf4j;
    requires spring.cloud.aws.sns;
    requires spring.context;
    requires spring.messaging;
    requires spring.boot;
    requires spring.boot.autoconfigure;
    requires spring.web;

    exports io.github.springwolf.plugins.sns.configuration;
    exports io.github.springwolf.plugins.sns.configuration.properties;
    exports io.github.springwolf.plugins.sns.controller;
    exports io.github.springwolf.plugins.sns.publish;
}
