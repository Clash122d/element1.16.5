// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.Collections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Method extends GeneratedMessageLite<Method, Builder> implements MethodOrBuilder
{
    public static final int NAME_FIELD_NUMBER = 1;
    private String name_;
    public static final int REQUEST_TYPE_URL_FIELD_NUMBER = 2;
    private String requestTypeUrl_;
    public static final int REQUEST_STREAMING_FIELD_NUMBER = 3;
    private boolean requestStreaming_;
    public static final int RESPONSE_TYPE_URL_FIELD_NUMBER = 4;
    private String responseTypeUrl_;
    public static final int RESPONSE_STREAMING_FIELD_NUMBER = 5;
    private boolean responseStreaming_;
    public static final int OPTIONS_FIELD_NUMBER = 6;
    private Internal.ProtobufList<Option> options_;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private int syntax_;
    private static final Method DEFAULT_INSTANCE;
    private static volatile Parser<Method> PARSER;
    
    private Method() {
        this.name_ = "";
        this.requestTypeUrl_ = "";
        this.responseTypeUrl_ = "";
        this.options_ = GeneratedMessageLite.emptyProtobufList();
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
    public String getRequestTypeUrl() {
        return this.requestTypeUrl_;
    }
    
    @Override
    public ByteString getRequestTypeUrlBytes() {
        return ByteString.copyFromUtf8(this.requestTypeUrl_);
    }
    
    private void setRequestTypeUrl(final String value) {
        final Class<?> valueClass = value.getClass();
        this.requestTypeUrl_ = value;
    }
    
    private void clearRequestTypeUrl() {
        this.requestTypeUrl_ = getDefaultInstance().getRequestTypeUrl();
    }
    
    private void setRequestTypeUrlBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.requestTypeUrl_ = value.toStringUtf8();
    }
    
    @Override
    public boolean getRequestStreaming() {
        return this.requestStreaming_;
    }
    
    private void setRequestStreaming(final boolean value) {
        this.requestStreaming_ = value;
    }
    
    private void clearRequestStreaming() {
        this.requestStreaming_ = false;
    }
    
    @Override
    public String getResponseTypeUrl() {
        return this.responseTypeUrl_;
    }
    
    @Override
    public ByteString getResponseTypeUrlBytes() {
        return ByteString.copyFromUtf8(this.responseTypeUrl_);
    }
    
    private void setResponseTypeUrl(final String value) {
        final Class<?> valueClass = value.getClass();
        this.responseTypeUrl_ = value;
    }
    
    private void clearResponseTypeUrl() {
        this.responseTypeUrl_ = getDefaultInstance().getResponseTypeUrl();
    }
    
    private void setResponseTypeUrlBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.responseTypeUrl_ = value.toStringUtf8();
    }
    
    @Override
    public boolean getResponseStreaming() {
        return this.responseStreaming_;
    }
    
    private void setResponseStreaming(final boolean value) {
        this.responseStreaming_ = value;
    }
    
    private void clearResponseStreaming() {
        this.responseStreaming_ = false;
    }
    
    @Override
    public List<Option> getOptionsList() {
        return this.options_;
    }
    
    public List<? extends OptionOrBuilder> getOptionsOrBuilderList() {
        return this.options_;
    }
    
    @Override
    public int getOptionsCount() {
        return this.options_.size();
    }
    
    @Override
    public Option getOptions(final int index) {
        return this.options_.get(index);
    }
    
    public OptionOrBuilder getOptionsOrBuilder(final int index) {
        return this.options_.get(index);
    }
    
    private void ensureOptionsIsMutable() {
        final Internal.ProtobufList<Option> tmp = this.options_;
        if (!tmp.isModifiable()) {
            this.options_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setOptions(final int index, final Option value) {
        value.getClass();
        this.ensureOptionsIsMutable();
        this.options_.set(index, value);
    }
    
    private void addOptions(final Option value) {
        value.getClass();
        this.ensureOptionsIsMutable();
        this.options_.add(value);
    }
    
    private void addOptions(final int index, final Option value) {
        value.getClass();
        this.ensureOptionsIsMutable();
        this.options_.add(index, value);
    }
    
    private void addAllOptions(final Iterable<? extends Option> values) {
        this.ensureOptionsIsMutable();
        AbstractMessageLite.addAll(values, this.options_);
    }
    
    private void clearOptions() {
        this.options_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void removeOptions(final int index) {
        this.ensureOptionsIsMutable();
        this.options_.remove(index);
    }
    
    @Override
    public int getSyntaxValue() {
        return this.syntax_;
    }
    
    @Override
    public Syntax getSyntax() {
        final Syntax result = Syntax.forNumber(this.syntax_);
        return (result == null) ? Syntax.UNRECOGNIZED : result;
    }
    
    private void setSyntaxValue(final int value) {
        this.syntax_ = value;
    }
    
    private void setSyntax(final Syntax value) {
        this.syntax_ = value.getNumber();
    }
    
    private void clearSyntax() {
        this.syntax_ = 0;
    }
    
    public static Method parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, data);
    }
    
    public static Method parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Method parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, data);
    }
    
    public static Method parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Method parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, data);
    }
    
    public static Method parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Method parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, input);
    }
    
    public static Method parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Method parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Method.DEFAULT_INSTANCE, input);
    }
    
    public static Method parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Method.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Method parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, input);
    }
    
    public static Method parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Method.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Method.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Method prototype) {
        return Method.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Method();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "name_", "requestTypeUrl_", "requestStreaming_", "responseTypeUrl_", "responseStreaming_", "options_", Option.class, "syntax_" };
                final String info = "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0208\u0002\u0208\u0003\u0007\u0004\u0208\u0005\u0007\u0006\u001b\u0007\f";
                return GeneratedMessageLite.newMessageInfo(Method.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Method.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Method> parser = Method.PARSER;
                if (parser == null) {
                    synchronized (Method.class) {
                        parser = Method.PARSER;
                        if (parser == null) {
                            parser = (Method.PARSER = new DefaultInstanceBasedParser<Method>(Method.DEFAULT_INSTANCE));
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
    
    public static Method getDefaultInstance() {
        return Method.DEFAULT_INSTANCE;
    }
    
    public static Parser<Method> parser() {
        return ((GeneratedMessageLite<Method, BuilderType>)Method.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Method defaultInstance = new Method();
        GeneratedMessageLite.registerDefaultInstance(Method.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Method, Builder> implements MethodOrBuilder
    {
        private Builder() {
            super(Method.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getName() {
            return ((Method)this.instance).getName();
        }
        
        @Override
        public ByteString getNameBytes() {
            return ((Method)this.instance).getNameBytes();
        }
        
        public Builder setName(final String value) {
            this.copyOnWrite();
            ((Method)this.instance).setName(value);
            return this;
        }
        
        public Builder clearName() {
            this.copyOnWrite();
            ((Method)this.instance).clearName();
            return this;
        }
        
        public Builder setNameBytes(final ByteString value) {
            this.copyOnWrite();
            ((Method)this.instance).setNameBytes(value);
            return this;
        }
        
        @Override
        public String getRequestTypeUrl() {
            return ((Method)this.instance).getRequestTypeUrl();
        }
        
        @Override
        public ByteString getRequestTypeUrlBytes() {
            return ((Method)this.instance).getRequestTypeUrlBytes();
        }
        
        public Builder setRequestTypeUrl(final String value) {
            this.copyOnWrite();
            ((Method)this.instance).setRequestTypeUrl(value);
            return this;
        }
        
        public Builder clearRequestTypeUrl() {
            this.copyOnWrite();
            ((Method)this.instance).clearRequestTypeUrl();
            return this;
        }
        
        public Builder setRequestTypeUrlBytes(final ByteString value) {
            this.copyOnWrite();
            ((Method)this.instance).setRequestTypeUrlBytes(value);
            return this;
        }
        
        @Override
        public boolean getRequestStreaming() {
            return ((Method)this.instance).getRequestStreaming();
        }
        
        public Builder setRequestStreaming(final boolean value) {
            this.copyOnWrite();
            ((Method)this.instance).setRequestStreaming(value);
            return this;
        }
        
        public Builder clearRequestStreaming() {
            this.copyOnWrite();
            ((Method)this.instance).clearRequestStreaming();
            return this;
        }
        
        @Override
        public String getResponseTypeUrl() {
            return ((Method)this.instance).getResponseTypeUrl();
        }
        
        @Override
        public ByteString getResponseTypeUrlBytes() {
            return ((Method)this.instance).getResponseTypeUrlBytes();
        }
        
        public Builder setResponseTypeUrl(final String value) {
            this.copyOnWrite();
            ((Method)this.instance).setResponseTypeUrl(value);
            return this;
        }
        
        public Builder clearResponseTypeUrl() {
            this.copyOnWrite();
            ((Method)this.instance).clearResponseTypeUrl();
            return this;
        }
        
        public Builder setResponseTypeUrlBytes(final ByteString value) {
            this.copyOnWrite();
            ((Method)this.instance).setResponseTypeUrlBytes(value);
            return this;
        }
        
        @Override
        public boolean getResponseStreaming() {
            return ((Method)this.instance).getResponseStreaming();
        }
        
        public Builder setResponseStreaming(final boolean value) {
            this.copyOnWrite();
            ((Method)this.instance).setResponseStreaming(value);
            return this;
        }
        
        public Builder clearResponseStreaming() {
            this.copyOnWrite();
            ((Method)this.instance).clearResponseStreaming();
            return this;
        }
        
        @Override
        public List<Option> getOptionsList() {
            return Collections.unmodifiableList((List<? extends Option>)((Method)this.instance).getOptionsList());
        }
        
        @Override
        public int getOptionsCount() {
            return ((Method)this.instance).getOptionsCount();
        }
        
        @Override
        public Option getOptions(final int index) {
            return ((Method)this.instance).getOptions(index);
        }
        
        public Builder setOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((Method)this.instance).setOptions(index, value);
            return this;
        }
        
        public Builder setOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Method)this.instance).setOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final Option value) {
            this.copyOnWrite();
            ((Method)this.instance).addOptions(value);
            return this;
        }
        
        public Builder addOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((Method)this.instance).addOptions(index, value);
            return this;
        }
        
        public Builder addOptions(final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Method)this.instance).addOptions(((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Method)this.instance).addOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllOptions(final Iterable<? extends Option> values) {
            this.copyOnWrite();
            ((Method)this.instance).addAllOptions(values);
            return this;
        }
        
        public Builder clearOptions() {
            this.copyOnWrite();
            ((Method)this.instance).clearOptions();
            return this;
        }
        
        public Builder removeOptions(final int index) {
            this.copyOnWrite();
            ((Method)this.instance).removeOptions(index);
            return this;
        }
        
        @Override
        public int getSyntaxValue() {
            return ((Method)this.instance).getSyntaxValue();
        }
        
        public Builder setSyntaxValue(final int value) {
            this.copyOnWrite();
            ((Method)this.instance).setSyntaxValue(value);
            return this;
        }
        
        @Override
        public Syntax getSyntax() {
            return ((Method)this.instance).getSyntax();
        }
        
        public Builder setSyntax(final Syntax value) {
            this.copyOnWrite();
            ((Method)this.instance).setSyntax(value);
            return this;
        }
        
        public Builder clearSyntax() {
            this.copyOnWrite();
            ((Method)this.instance).clearSyntax();
            return this;
        }
    }
}
