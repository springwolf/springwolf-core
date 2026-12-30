// SPDX-License-Identifier: Apache-2.0
@SuppressWarnings("requires-transitive-automatic")
module io.github.springwolf.bindings {
    requires static lombok;
    requires transitive io.github.springwolf.asyncapi;
    requires transitive io.github.springwolf.core;
    requires transitive spring.context;
    requires transitive spring.core;
    requires transitive spring.boot.autoconfigure;
    requires org.slf4j;
    requires org.jspecify;

    exports io.github.springwolf.bindings.amqp.annotations;
    exports io.github.springwolf.bindings.amqp.configuration;
    exports io.github.springwolf.bindings.amqp.scanners.messages;
    exports io.github.springwolf.bindings.amqp.scanners.operations;
    exports io.github.springwolf.bindings.generic.annotations;
    exports io.github.springwolf.bindings.generic.configuration;
    exports io.github.springwolf.bindings.generic.scanners.operations;
    exports io.github.springwolf.bindings.googlepubsub.annotations;
    exports io.github.springwolf.bindings.googlepubsub.configuration;
    exports io.github.springwolf.bindings.googlepubsub.scanners.channels;
    exports io.github.springwolf.bindings.googlepubsub.scanners.messages;
    exports io.github.springwolf.bindings.jms.annotations;
    exports io.github.springwolf.bindings.jms.configuration;
    exports io.github.springwolf.bindings.jms.scanners.messages;
    exports io.github.springwolf.bindings.jms.scanners.operations;
    exports io.github.springwolf.bindings.kafka.annotations;
    exports io.github.springwolf.bindings.kafka.configuration;
    exports io.github.springwolf.bindings.kafka.scanners.channels;
    exports io.github.springwolf.bindings.kafka.scanners.messages;
    exports io.github.springwolf.bindings.kafka.scanners.operations;
    exports io.github.springwolf.bindings.sns.annotations;
    exports io.github.springwolf.bindings.sns.configuration;
    exports io.github.springwolf.bindings.sns.scanners.messages;
    exports io.github.springwolf.bindings.sns.scanners.operations;
    exports io.github.springwolf.bindings.sqs.annotations;
    exports io.github.springwolf.bindings.sqs.configuration;
    exports io.github.springwolf.bindings.sqs.scanners.messages;
    exports io.github.springwolf.bindings.sqs.scanners.operations;
    exports io.github.springwolf.bindings.stomp.annotations;
    exports io.github.springwolf.bindings.stomp.configuration;
    exports io.github.springwolf.bindings.stomp.scanners.messages;
    exports io.github.springwolf.bindings.stomp.scanners.operations;
}
