// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class SourceContext extends GeneratedMessageLite<SourceContext, Builder> implements SourceContextOrBuilder
{
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private String fileName_;
    private static final SourceContext DEFAULT_INSTANCE;
    private static volatile Parser<SourceContext> PARSER;
    
    private SourceContext() {
        this.fileName_ = "";
    }
    
    @Override
    public String getFileName() {
        return this.fileName_;
    }
    
    @Override
    public ByteString getFileNameBytes() {
        return ByteString.copyFromUtf8(this.fileName_);
    }
    
    private void setFileName(final String value) {
        final Class<?> valueClass = value.getClass();
        this.fileName_ = value;
    }
    
    private void clearFileName() {
        this.fileName_ = getDefaultInstance().getFileName();
    }
    
    private void setFileNameBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.fileName_ = value.toStringUtf8();
    }
    
    public static SourceContext parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, data);
    }
    
    public static SourceContext parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static SourceContext parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, data);
    }
    
    public static SourceContext parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static SourceContext parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, data);
    }
    
    public static SourceContext parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static SourceContext parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, input);
    }
    
    public static SourceContext parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static SourceContext parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(SourceContext.DEFAULT_INSTANCE, input);
    }
    
    public static SourceContext parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(SourceContext.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static SourceContext parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, input);
    }
    
    public static SourceContext parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(SourceContext.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)SourceContext.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final SourceContext prototype) {
        return SourceContext.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new SourceContext();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "fileName_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0208";
                return GeneratedMessageLite.newMessageInfo(SourceContext.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return SourceContext.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<SourceContext> parser = SourceContext.PARSER;
                if (parser == null) {
                    synchronized (SourceContext.class) {
                        parser = SourceContext.PARSER;
                        if (parser == null) {
                            parser = (SourceContext.PARSER = new DefaultInstanceBasedParser<SourceContext>(SourceContext.DEFAULT_INSTANCE));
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
    
    public static SourceContext getDefaultInstance() {
        return SourceContext.DEFAULT_INSTANCE;
    }
    
    public static Parser<SourceContext> parser() {
        return ((GeneratedMessageLite<SourceContext, BuilderType>)SourceContext.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final SourceContext defaultInstance = new SourceContext();
        GeneratedMessageLite.registerDefaultInstance(SourceContext.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<SourceContext, Builder> implements SourceContextOrBuilder
    {
        private Builder() {
            super(SourceContext.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getFileName() {
            return ((SourceContext)this.instance).getFileName();
        }
        
        @Override
        public ByteString getFileNameBytes() {
            return ((SourceContext)this.instance).getFileNameBytes();
        }
        
        public Builder setFileName(final String value) {
            this.copyOnWrite();
            ((SourceContext)this.instance).setFileName(value);
            return this;
        }
        
        public Builder clearFileName() {
            this.copyOnWrite();
            ((SourceContext)this.instance).clearFileName();
            return this;
        }
        
        public Builder setFileNameBytes(final ByteString value) {
            this.copyOnWrite();
            ((SourceContext)this.instance).setFileNameBytes(value);
            return this;
        }
    }
}
