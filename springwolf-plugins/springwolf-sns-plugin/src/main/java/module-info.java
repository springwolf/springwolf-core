// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.plugins.sns {
    requires static lombok;
    requires transitive io.github.springwolf.core;
    requires io.github.springwolf.bindings;
    requires static transitive io.github.springwolf.web;
    requires static org.jspecify;
    requires org.slf4j;
    requires transitive spring.cloud.aws.sns;
    requires transitive spring.context;
    requires spring.messaging;
    requires spring.boot;
    requires transitive spring.boot.autoconfigure;
    requires spring.web;

    exports io.github.springwolf.plugins.sns.configuration;
    exports io.github.springwolf.plugins.sns.configuration.properties;
    exports io.github.springwolf.plugins.sns.controller;
    exports io.github.springwolf.plugins.sns.publish;
}
