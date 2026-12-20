// SPDX-License-Identifier: Apache-2.0
module io.github.springwolf.plugins.cloudstream {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires org.slf4j;
    requires spring.context;
    requires spring.beans;
    requires spring.cloud.stream;
    requires spring.boot.autoconfigure;
    requires spring.core;

    exports io.github.springwolf.plugins.cloudstream.asyncapi.scanners.channels;
    exports io.github.springwolf.plugins.cloudstream.asyncapi.scanners.common;
    exports io.github.springwolf.plugins.cloudstream.asyncapi.scanners.operations;
    exports io.github.springwolf.plugins.cloudstream.configuration;
}
