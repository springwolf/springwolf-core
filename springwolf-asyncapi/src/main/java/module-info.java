// SPDX-License-Identifier: Apache-2.0
module io.github.springwolf.asyncapi {
    requires static lombok;
    requires io.swagger.v3.core;
    requires transitive jakarta.validation;
    requires transitive com.fasterxml.jackson.annotation;
    requires transitive tools.jackson.core;
    requires transitive tools.jackson.databind;
    requires tools.jackson.dataformat.yaml;

    exports io.github.springwolf.asyncapi.v3.bindings;
    exports io.github.springwolf.asyncapi.v3.bindings.amqp;
    exports io.github.springwolf.asyncapi.v3.bindings.amqp1;
    exports io.github.springwolf.asyncapi.v3.bindings.googlepubsub;
    exports io.github.springwolf.asyncapi.v3.bindings.jms;
    exports io.github.springwolf.asyncapi.v3.bindings.kafka;
    exports io.github.springwolf.asyncapi.v3.bindings.mercure;
    exports io.github.springwolf.asyncapi.v3.bindings.mqtt;
    exports io.github.springwolf.asyncapi.v3.bindings.nats;
    exports io.github.springwolf.asyncapi.v3.bindings.pulsar;
    exports io.github.springwolf.asyncapi.v3.bindings.redis;
    exports io.github.springwolf.asyncapi.v3.bindings.sns;
    exports io.github.springwolf.asyncapi.v3.bindings.sqs;
    exports io.github.springwolf.asyncapi.v3.bindings.stomp;
    exports io.github.springwolf.asyncapi.v3.bindings.websockets;
    exports io.github.springwolf.asyncapi.v3.jackson;
    exports io.github.springwolf.asyncapi.v3.jackson.model.channel.message;
    exports io.github.springwolf.asyncapi.v3.model;
    exports io.github.springwolf.asyncapi.v3.model.channel;
    exports io.github.springwolf.asyncapi.v3.model.channel.message;
    exports io.github.springwolf.asyncapi.v3.model.components;
    exports io.github.springwolf.asyncapi.v3.model.info;
    exports io.github.springwolf.asyncapi.v3.model.operation;
    exports io.github.springwolf.asyncapi.v3.model.schema;
    exports io.github.springwolf.asyncapi.v3.model.security_scheme;
    exports io.github.springwolf.asyncapi.v3.model.security_scheme.oauth2;
    exports io.github.springwolf.asyncapi.v3.model.security_scheme.oauth2.flows;
    exports io.github.springwolf.asyncapi.v3.model.server;
}
