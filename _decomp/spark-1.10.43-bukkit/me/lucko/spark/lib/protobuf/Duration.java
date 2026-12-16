// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Duration extends GeneratedMessageLite<Duration, Builder> implements DurationOrBuilder
{
    public static final int SECONDS_FIELD_NUMBER = 1;
    private long seconds_;
    public static final int NANOS_FIELD_NUMBER = 2;
    private int nanos_;
    private static final Duration DEFAULT_INSTANCE;
    private static volatile Parser<Duration> PARSER;
    
    private Duration() {
    }
    
    @Override
    public long getSeconds() {
        return this.seconds_;
    }
    
    private void setSeconds(final long value) {
        this.seconds_ = value;
    }
    
    private void clearSeconds() {
        this.seconds_ = 0L;
    }
    
    @Override
    public int getNanos() {
        return this.nanos_;
    }
    
    private void setNanos(final int value) {
        this.nanos_ = value;
    }
    
    private void clearNanos() {
        this.nanos_ = 0;
    }
    
    public static Duration parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, data);
    }
    
    public static Duration parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Duration parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, data);
    }
    
    public static Duration parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Duration parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, data);
    }
    
    public static Duration parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Duration parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, input);
    }
    
    public static Duration parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Duration parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Duration.DEFAULT_INSTANCE, input);
    }
    
    public static Duration parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Duration.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Duration parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, input);
    }
    
    public static Duration parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Duration.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Duration.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Duration prototype) {
        return Duration.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Duration();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "seconds_", "nanos_" };
                final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004";
                return GeneratedMessageLite.newMessageInfo(Duration.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Duration.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Duration> parser = Duration.PARSER;
                if (parser == null) {
                    synchronized (Duration.class) {
                        parser = Duration.PARSER;
                        if (parser == null) {
                            parser = (Duration.PARSER = new DefaultInstanceBasedParser<Duration>(Duration.DEFAULT_INSTANCE));
                        }
                    }
                }
                return parser;
            }
            case GET_MEMOIZED_IS_INITIALIZED: {
                return 1;
            }
            case SET_MEMOIZED_IS_INITIALIZED: {
                return null;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }
    
    public static Duration getDefaultInstance() {
        return Duration.DEFAULT_INSTANCE;
    }
    
    public static Parser<Duration> parser() {
        return ((GeneratedMessageLite<Duration, BuilderType>)Duration.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Duration defaultInstance = new Duration();
        GeneratedMessageLite.registerDefaultInstance(Duration.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Duration, Builder> implements DurationOrBuilder
    {
        private Builder() {
            super(Duration.DEFAULT_INSTANCE);
        }
        
        @Override
        public long getSeconds() {
            return ((Duration)this.instance).getSeconds();
        }
        
        public Builder setSeconds(final long value) {
            this.copyOnWrite();
            ((Duration)this.instance).setSeconds(value);
            return this;
        }
        
        public Builder clearSeconds() {
            this.copyOnWrite();
            ((Duration)this.instance).clearSeconds();
            return this;
        }
        
        @Override
        public int getNanos() {
            return ((Duration)this.instance).getNanos();
        }
        
        public Builder setNanos(final int value) {
            this.copyOnWrite();
            ((Duration)this.instance).setNanos(value);
            return this;
        }
        
        public Builder clearNanos() {
            this.copyOnWrite();
            ((Duration)this.instance).clearNanos();
            return this;
        }
    }
}
