// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.web {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires transitive tools.jackson.core;
    requires transitive tools.jackson.databind;
    requires transitive spring.boot.autoconfigure;
    requires transitive spring.context;
    requires transitive spring.beans;
    requires spring.core;
    requires transitive spring.web;
    requires org.slf4j;
    requires org.jspecify;
    requires static spring.boot.actuator;
    requires static transitive spring.webmvc;

    exports io.github.springwolf.web.advice;
    exports io.github.springwolf.web.configuration;
    exports io.github.springwolf.web.controller;
    exports io.github.springwolf.web.controller.publish;
}
