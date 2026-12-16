// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.Collections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class FieldMask extends GeneratedMessageLite<FieldMask, Builder> implements FieldMaskOrBuilder
{
    public static final int PATHS_FIELD_NUMBER = 1;
    private Internal.ProtobufList<String> paths_;
    private static final FieldMask DEFAULT_INSTANCE;
    private static volatile Parser<FieldMask> PARSER;
    
    private FieldMask() {
        this.paths_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    @Override
    public List<String> getPathsList() {
        return this.paths_;
    }
    
    @Override
    public int getPathsCount() {
        return this.paths_.size();
    }
    
    @Override
    public String getPaths(final int index) {
        return this.paths_.get(index);
    }
    
    @Override
    public ByteString getPathsBytes(final int index) {
        return ByteString.copyFromUtf8(this.paths_.get(index));
    }
    
    private void ensurePathsIsMutable() {
        final Internal.ProtobufList<String> tmp = this.paths_;
        if (!tmp.isModifiable()) {
            this.paths_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setPaths(final int index, final String value) {
        final Class<?> valueClass = value.getClass();
        this.ensurePathsIsMutable();
        this.paths_.set(index, value);
    }
    
    private void addPaths(final String value) {
        final Class<?> valueClass = value.getClass();
        this.ensurePathsIsMutable();
        this.paths_.add(value);
    }
    
    private void addAllPaths(final Iterable<String> values) {
        this.ensurePathsIsMutable();
        AbstractMessageLite.addAll(values, this.paths_);
    }
    
    private void clearPaths() {
        this.paths_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void addPathsBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.ensurePathsIsMutable();
        this.paths_.add(value.toStringUtf8());
    }
    
    public static FieldMask parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, data);
    }
    
    public static FieldMask parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static FieldMask parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, data);
    }
    
    public static FieldMask parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static FieldMask parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, data);
    }
    
    public static FieldMask parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static FieldMask parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, input);
    }
    
    public static FieldMask parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static FieldMask parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(FieldMask.DEFAULT_INSTANCE, input);
    }
    
    public static FieldMask parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(FieldMask.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static FieldMask parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, input);
    }
    
    public static FieldMask parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(FieldMask.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)FieldMask.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final FieldMask prototype) {
        return FieldMask.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new FieldMask();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "paths_" };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u021a";
                return GeneratedMessageLite.newMessageInfo(FieldMask.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return FieldMask.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<FieldMask> parser = FieldMask.PARSER;
                if (parser == null) {
                    synchronized (FieldMask.class) {
                        parser = FieldMask.PARSER;
                        if (parser == null) {
                            parser = (FieldMask.PARSER = new DefaultInstanceBasedParser<FieldMask>(FieldMask.DEFAULT_INSTANCE));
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
    
    public static FieldMask getDefaultInstance() {
        return FieldMask.DEFAULT_INSTANCE;
    }
    
    public static Parser<FieldMask> parser() {
        return ((GeneratedMessageLite<FieldMask, BuilderType>)FieldMask.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final FieldMask defaultInstance = new FieldMask();
        GeneratedMessageLite.registerDefaultInstance(FieldMask.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<FieldMask, Builder> implements FieldMaskOrBuilder
    {
        private Builder() {
            super(FieldMask.DEFAULT_INSTANCE);
        }
        
        @Override
        public List<String> getPathsList() {
            return Collections.unmodifiableList((List<? extends String>)((FieldMask)this.instance).getPathsList());
        }
        
        @Override
        public int getPathsCount() {
            return ((FieldMask)this.instance).getPathsCount();
        }
        
        @Override
        public String getPaths(final int index) {
            return ((FieldMask)this.instance).getPaths(index);
        }
        
        @Override
        public ByteString getPathsBytes(final int index) {
            return ((FieldMask)this.instance).getPathsBytes(index);
        }
        
        public Builder setPaths(final int index, final String value) {
            this.copyOnWrite();
            ((FieldMask)this.instance).setPaths(index, value);
            return this;
        }
        
        public Builder addPaths(final String value) {
            this.copyOnWrite();
            ((FieldMask)this.instance).addPaths(value);
            return this;
        }
        
        public Builder addAllPaths(final Iterable<String> values) {
            this.copyOnWrite();
            ((FieldMask)this.instance).addAllPaths(values);
            return this;
        }
        
        public Builder clearPaths() {
            this.copyOnWrite();
            ((FieldMask)this.instance).clearPaths();
            return this;
        }
        
        public Builder addPathsBytes(final ByteString value) {
            this.copyOnWrite();
            ((FieldMask)this.instance).addPathsBytes(value);
            return this;
        }
    }
}
