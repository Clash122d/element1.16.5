// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Empty extends GeneratedMessageLite<Empty, Builder> implements EmptyOrBuilder
{
    private static final Empty DEFAULT_INSTANCE;
    private static volatile Parser<Empty> PARSER;
    
    private Empty() {
    }
    
    public static Empty parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, data);
    }
    
    public static Empty parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Empty parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, data);
    }
    
    public static Empty parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Empty parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, data);
    }
    
    public static Empty parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Empty parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, input);
    }
    
    public static Empty parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Empty parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Empty.DEFAULT_INSTANCE, input);
    }
    
    public static Empty parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Empty.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Empty parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, input);
    }
    
    public static Empty parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Empty.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Empty.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Empty prototype) {
        return Empty.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Empty();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = null;
                final String info = "\u0000\u0000";
                return GeneratedMessageLite.newMessageInfo(Empty.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Empty.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Empty> parser = Empty.PARSER;
                if (parser == null) {
                    synchronized (Empty.class) {
                        parser = Empty.PARSER;
                        if (parser == null) {
                            parser = (Empty.PARSER = new DefaultInstanceBasedParser<Empty>(Empty.DEFAULT_INSTANCE));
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
    
    public static Empty getDefaultInstance() {
        return Empty.DEFAULT_INSTANCE;
    }
    
    public static Parser<Empty> parser() {
        return ((GeneratedMessageLite<Empty, BuilderType>)Empty.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Empty defaultInstance = new Empty();
        GeneratedMessageLite.registerDefaultInstance(Empty.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Empty, Builder> implements EmptyOrBuilder
    {
        private Builder() {
            super(Empty.DEFAULT_INSTANCE);
        }
    }
}
