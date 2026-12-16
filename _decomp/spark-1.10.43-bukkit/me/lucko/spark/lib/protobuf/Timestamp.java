// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Timestamp extends GeneratedMessageLite<Timestamp, Builder> implements TimestampOrBuilder
{
    public static final int SECONDS_FIELD_NUMBER = 1;
    private long seconds_;
    public static final int NANOS_FIELD_NUMBER = 2;
    private int nanos_;
    private static final Timestamp DEFAULT_INSTANCE;
    private static volatile Parser<Timestamp> PARSER;
    
    private Timestamp() {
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
    
    public static Timestamp parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, data);
    }
    
    public static Timestamp parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Timestamp parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, data);
    }
    
    public static Timestamp parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Timestamp parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, data);
    }
    
    public static Timestamp parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Timestamp parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, input);
    }
    
    public static Timestamp parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Timestamp parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Timestamp.DEFAULT_INSTANCE, input);
    }
    
    public static Timestamp parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Timestamp.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Timestamp parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, input);
    }
    
    public static Timestamp parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Timestamp.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Timestamp.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Timestamp prototype) {
        return Timestamp.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Timestamp();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "seconds_", "nanos_" };
                final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004";
                return GeneratedMessageLite.newMessageInfo(Timestamp.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Timestamp.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Timestamp> parser = Timestamp.PARSER;
                if (parser == null) {
                    synchronized (Timestamp.class) {
                        parser = Timestamp.PARSER;
                        if (parser == null) {
                            parser = (Timestamp.PARSER = new DefaultInstanceBasedParser<Timestamp>(Timestamp.DEFAULT_INSTANCE));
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
    
    public static Timestamp getDefaultInstance() {
        return Timestamp.DEFAULT_INSTANCE;
    }
    
    public static Parser<Timestamp> parser() {
        return ((GeneratedMessageLite<Timestamp, BuilderType>)Timestamp.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Timestamp defaultInstance = new Timestamp();
        GeneratedMessageLite.registerDefaultInstance(Timestamp.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Timestamp, Builder> implements TimestampOrBuilder
    {
        private Builder() {
            super(Timestamp.DEFAULT_INSTANCE);
        }
        
        @Override
        public long getSeconds() {
            return ((Timestamp)this.instance).getSeconds();
        }
        
        public Builder setSeconds(final long value) {
            this.copyOnWrite();
            ((Timestamp)this.instance).setSeconds(value);
            return this;
        }
        
        public Builder clearSeconds() {
            this.copyOnWrite();
            ((Timestamp)this.instance).clearSeconds();
            return this;
        }
        
        @Override
        public int getNanos() {
            return ((Timestamp)this.instance).getNanos();
        }
        
        public Builder setNanos(final int value) {
            this.copyOnWrite();
            ((Timestamp)this.instance).setNanos(value);
            return this;
        }
        
        public Builder clearNanos() {
            this.copyOnWrite();
            ((Timestamp)this.instance).clearNanos();
            return this;
        }
    }
}
