// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.plugins.cloudstream {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires org.slf4j;
    requires transitive spring.context;
    requires transitive spring.cloud.stream;
    requires transitive spring.boot.autoconfigure;
    requires transitive spring.core;

    exports io.github.springwolf.plugins.cloudstream.asyncapi.scanners.channels;
    exports io.github.springwolf.plugins.cloudstream.asyncapi.scanners.common;
    exports io.github.springwolf.plugins.cloudstream.asyncapi.scanners.operations;
    exports io.github.springwolf.plugins.cloudstream.configuration;
}
