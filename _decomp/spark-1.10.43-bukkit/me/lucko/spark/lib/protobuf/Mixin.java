// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Mixin extends GeneratedMessageLite<Mixin, Builder> implements MixinOrBuilder
{
    public static final int NAME_FIELD_NUMBER = 1;
    private String name_;
    public static final int ROOT_FIELD_NUMBER = 2;
    private String root_;
    private static final Mixin DEFAULT_INSTANCE;
    private static volatile Parser<Mixin> PARSER;
    
    private Mixin() {
        this.name_ = "";
        this.root_ = "";
    }
    
    @Override
    public String getName() {
        return this.name_;
    }
    
    @Override
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }
    
    private void setName(final String value) {
        final Class<?> valueClass = value.getClass();
        this.name_ = value;
    }
    
    private void clearName() {
        this.name_ = getDefaultInstance().getName();
    }
    
    private void setNameBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.name_ = value.toStringUtf8();
    }
    
    @Override
    public String getRoot() {
        return this.root_;
    }
    
    @Override
    public ByteString getRootBytes() {
        return ByteString.copyFromUtf8(this.root_);
    }
    
    private void setRoot(final String value) {
        final Class<?> valueClass = value.getClass();
        this.root_ = value;
    }
    
    private void clearRoot() {
        this.root_ = getDefaultInstance().getRoot();
    }
    
    private void setRootBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.root_ = value.toStringUtf8();
    }
    
    public static Mixin parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, data);
    }
    
    public static Mixin parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Mixin parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, data);
    }
    
    public static Mixin parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Mixin parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, data);
    }
    
    public static Mixin parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Mixin parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, input);
    }
    
    public static Mixin parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Mixin parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Mixin.DEFAULT_INSTANCE, input);
    }
    
    public static Mixin parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Mixin.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Mixin parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, input);
    }
    
    public static Mixin parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Mixin.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Mixin.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Mixin prototype) {
        return Mixin.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Mixin();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "name_", "root_" };
                final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\u0208";
                return GeneratedMessageLite.newMessageInfo(Mixin.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Mixin.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Mixin> parser = Mixin.PARSER;
                if (parser == null) {
                    synchronized (Mixin.class) {
                        parser = Mixin.PARSER;
                        if (parser == null) {
                            parser = (Mixin.PARSER = new DefaultInstanceBasedParser<Mixin>(Mixin.DEFAULT_INSTANCE));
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
    
    public static Mixin getDefaultInstance() {
        return Mixin.DEFAULT_INSTANCE;
    }
    
    public static Parser<Mixin> parser() {
        return ((GeneratedMessageLite<Mixin, BuilderType>)Mixin.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Mixin defaultInstance = new Mixin();
        GeneratedMessageLite.registerDefaultInstance(Mixin.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Mixin, Builder> implements MixinOrBuilder
    {
        private Builder() {
            super(Mixin.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getName() {
            return ((Mixin)this.instance).getName();
        }
        
        @Override
        public ByteString getNameBytes() {
            return ((Mixin)this.instance).getNameBytes();
        }
        
        public Builder setName(final String value) {
            this.copyOnWrite();
            ((Mixin)this.instance).setName(value);
            return this;
        }
        
        public Builder clearName() {
            this.copyOnWrite();
            ((Mixin)this.instance).clearName();
            return this;
        }
        
        public Builder setNameBytes(final ByteString value) {
            this.copyOnWrite();
            ((Mixin)this.instance).setNameBytes(value);
            return this;
        }
        
        @Override
        public String getRoot() {
            return ((Mixin)this.instance).getRoot();
        }
        
        @Override
        public ByteString getRootBytes() {
            return ((Mixin)this.instance).getRootBytes();
        }
        
        public Builder setRoot(final String value) {
            this.copyOnWrite();
            ((Mixin)this.instance).setRoot(value);
            return this;
        }
        
        public Builder clearRoot() {
            this.copyOnWrite();
            ((Mixin)this.instance).clearRoot();
            return this;
        }
        
        public Builder setRootBytes(final ByteString value) {
            this.copyOnWrite();
            ((Mixin)this.instance).setRootBytes(value);
            return this;
        }
    }
}
