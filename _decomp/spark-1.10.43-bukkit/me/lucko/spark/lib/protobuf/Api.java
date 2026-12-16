// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.Collections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Api extends GeneratedMessageLite<Api, Builder> implements ApiOrBuilder
{
    public static final int NAME_FIELD_NUMBER = 1;
    private String name_;
    public static final int METHODS_FIELD_NUMBER = 2;
    private Internal.ProtobufList<Method> methods_;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private Internal.ProtobufList<Option> options_;
    public static final int VERSION_FIELD_NUMBER = 4;
    private String version_;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    private SourceContext sourceContext_;
    public static final int MIXINS_FIELD_NUMBER = 6;
    private Internal.ProtobufList<Mixin> mixins_;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private int syntax_;
    private static final Api DEFAULT_INSTANCE;
    private static volatile Parser<Api> PARSER;
    
    private Api() {
        this.name_ = "";
        this.methods_ = GeneratedMessageLite.emptyProtobufList();
        this.options_ = GeneratedMessageLite.emptyProtobufList();
        this.version_ = "";
        this.mixins_ = GeneratedMessageLite.emptyProtobufList();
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
    public List<Method> getMethodsList() {
        return this.methods_;
    }
    
    public List<? extends MethodOrBuilder> getMethodsOrBuilderList() {
        return this.methods_;
    }
    
    @Override
    public int getMethodsCount() {
        return this.methods_.size();
    }
    
    @Override
    public Method getMethods(final int index) {
        return this.methods_.get(index);
    }
    
    public MethodOrBuilder getMethodsOrBuilder(final int index) {
        return this.methods_.get(index);
    }
    
    private void ensureMethodsIsMutable() {
        final Internal.ProtobufList<Method> tmp = this.methods_;
        if (!tmp.isModifiable()) {
            this.methods_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setMethods(final int index, final Method value) {
        value.getClass();
        this.ensureMethodsIsMutable();
        this.methods_.set(index, value);
    }
    
    private void addMethods(final Method value) {
        value.getClass();
        this.ensureMethodsIsMutable();
        this.methods_.add(value);
    }
    
    private void addMethods(final int index, final Method value) {
        value.getClass();
        this.ensureMethodsIsMutable();
        this.methods_.add(index, value);
    }
    
    private void addAllMethods(final Iterable<? extends Method> values) {
        this.ensureMethodsIsMutable();
        AbstractMessageLite.addAll(values, this.methods_);
    }
    
    private void clearMethods() {
        this.methods_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void removeMethods(final int index) {
        this.ensureMethodsIsMutable();
        this.methods_.remove(index);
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
    public String getVersion() {
        return this.version_;
    }
    
    @Override
    public ByteString getVersionBytes() {
        return ByteString.copyFromUtf8(this.version_);
    }
    
    private void setVersion(final String value) {
        final Class<?> valueClass = value.getClass();
        this.version_ = value;
    }
    
    private void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }
    
    private void setVersionBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.version_ = value.toStringUtf8();
    }
    
    @Override
    public boolean hasSourceContext() {
        return this.sourceContext_ != null;
    }
    
    @Override
    public SourceContext getSourceContext() {
        return (this.sourceContext_ == null) ? SourceContext.getDefaultInstance() : this.sourceContext_;
    }
    
    private void setSourceContext(final SourceContext value) {
        value.getClass();
        this.sourceContext_ = value;
    }
    
    private void mergeSourceContext(final SourceContext value) {
        value.getClass();
        if (this.sourceContext_ != null && this.sourceContext_ != SourceContext.getDefaultInstance()) {
            this.sourceContext_ = ((GeneratedMessageLite.Builder<SourceContext, BuilderType>)SourceContext.newBuilder(this.sourceContext_).mergeFrom(value)).buildPartial();
        }
        else {
            this.sourceContext_ = value;
        }
    }
    
    private void clearSourceContext() {
        this.sourceContext_ = null;
    }
    
    @Override
    public List<Mixin> getMixinsList() {
        return this.mixins_;
    }
    
    public List<? extends MixinOrBuilder> getMixinsOrBuilderList() {
        return this.mixins_;
    }
    
    @Override
    public int getMixinsCount() {
        return this.mixins_.size();
    }
    
    @Override
    public Mixin getMixins(final int index) {
        return this.mixins_.get(index);
    }
    
    public MixinOrBuilder getMixinsOrBuilder(final int index) {
        return this.mixins_.get(index);
    }
    
    private void ensureMixinsIsMutable() {
        final Internal.ProtobufList<Mixin> tmp = this.mixins_;
        if (!tmp.isModifiable()) {
            this.mixins_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setMixins(final int index, final Mixin value) {
        value.getClass();
        this.ensureMixinsIsMutable();
        this.mixins_.set(index, value);
    }
    
    private void addMixins(final Mixin value) {
        value.getClass();
        this.ensureMixinsIsMutable();
        this.mixins_.add(value);
    }
    
    private void addMixins(final int index, final Mixin value) {
        value.getClass();
        this.ensureMixinsIsMutable();
        this.mixins_.add(index, value);
    }
    
    private void addAllMixins(final Iterable<? extends Mixin> values) {
        this.ensureMixinsIsMutable();
        AbstractMessageLite.addAll(values, this.mixins_);
    }
    
    private void clearMixins() {
        this.mixins_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void removeMixins(final int index) {
        this.ensureMixinsIsMutable();
        this.mixins_.remove(index);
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
    
    public static Api parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, data);
    }
    
    public static Api parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Api parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, data);
    }
    
    public static Api parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Api parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, data);
    }
    
    public static Api parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Api parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, input);
    }
    
    public static Api parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Api parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Api.DEFAULT_INSTANCE, input);
    }
    
    public static Api parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Api.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Api parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, input);
    }
    
    public static Api parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Api.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Api.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Api prototype) {
        return Api.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Api();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "name_", "methods_", Method.class, "options_", Option.class, "version_", "sourceContext_", "mixins_", Mixin.class, "syntax_" };
                final String info = "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0003\u0000\u0001\u0208\u0002\u001b\u0003\u001b\u0004\u0208\u0005\t\u0006\u001b\u0007\f";
                return GeneratedMessageLite.newMessageInfo(Api.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Api.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Api> parser = Api.PARSER;
                if (parser == null) {
                    synchronized (Api.class) {
                        parser = Api.PARSER;
                        if (parser == null) {
                            parser = (Api.PARSER = new DefaultInstanceBasedParser<Api>(Api.DEFAULT_INSTANCE));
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
    
    public static Api getDefaultInstance() {
        return Api.DEFAULT_INSTANCE;
    }
    
    public static Parser<Api> parser() {
        return ((GeneratedMessageLite<Api, BuilderType>)Api.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Api defaultInstance = new Api();
        GeneratedMessageLite.registerDefaultInstance(Api.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Api, Builder> implements ApiOrBuilder
    {
        private Builder() {
            super(Api.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getName() {
            return ((Api)this.instance).getName();
        }
        
        @Override
        public ByteString getNameBytes() {
            return ((Api)this.instance).getNameBytes();
        }
        
        public Builder setName(final String value) {
            this.copyOnWrite();
            ((Api)this.instance).setName(value);
            return this;
        }
        
        public Builder clearName() {
            this.copyOnWrite();
            ((Api)this.instance).clearName();
            return this;
        }
        
        public Builder setNameBytes(final ByteString value) {
            this.copyOnWrite();
            ((Api)this.instance).setNameBytes(value);
            return this;
        }
        
        @Override
        public List<Method> getMethodsList() {
            return Collections.unmodifiableList((List<? extends Method>)((Api)this.instance).getMethodsList());
        }
        
        @Override
        public int getMethodsCount() {
            return ((Api)this.instance).getMethodsCount();
        }
        
        @Override
        public Method getMethods(final int index) {
            return ((Api)this.instance).getMethods(index);
        }
        
        public Builder setMethods(final int index, final Method value) {
            this.copyOnWrite();
            ((Api)this.instance).setMethods(index, value);
            return this;
        }
        
        public Builder setMethods(final int index, final Method.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).setMethods(index, ((GeneratedMessageLite.Builder<Method, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addMethods(final Method value) {
            this.copyOnWrite();
            ((Api)this.instance).addMethods(value);
            return this;
        }
        
        public Builder addMethods(final int index, final Method value) {
            this.copyOnWrite();
            ((Api)this.instance).addMethods(index, value);
            return this;
        }
        
        public Builder addMethods(final Method.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).addMethods(((GeneratedMessageLite.Builder<Method, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addMethods(final int index, final Method.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).addMethods(index, ((GeneratedMessageLite.Builder<Method, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllMethods(final Iterable<? extends Method> values) {
            this.copyOnWrite();
            ((Api)this.instance).addAllMethods(values);
            return this;
        }
        
        public Builder clearMethods() {
            this.copyOnWrite();
            ((Api)this.instance).clearMethods();
            return this;
        }
        
        public Builder removeMethods(final int index) {
            this.copyOnWrite();
            ((Api)this.instance).removeMethods(index);
            return this;
        }
        
        @Override
        public List<Option> getOptionsList() {
            return Collections.unmodifiableList((List<? extends Option>)((Api)this.instance).getOptionsList());
        }
        
        @Override
        public int getOptionsCount() {
            return ((Api)this.instance).getOptionsCount();
        }
        
        @Override
        public Option getOptions(final int index) {
            return ((Api)this.instance).getOptions(index);
        }
        
        public Builder setOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((Api)this.instance).setOptions(index, value);
            return this;
        }
        
        public Builder setOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).setOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final Option value) {
            this.copyOnWrite();
            ((Api)this.instance).addOptions(value);
            return this;
        }
        
        public Builder addOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((Api)this.instance).addOptions(index, value);
            return this;
        }
        
        public Builder addOptions(final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).addOptions(((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).addOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllOptions(final Iterable<? extends Option> values) {
            this.copyOnWrite();
            ((Api)this.instance).addAllOptions(values);
            return this;
        }
        
        public Builder clearOptions() {
            this.copyOnWrite();
            ((Api)this.instance).clearOptions();
            return this;
        }
        
        public Builder removeOptions(final int index) {
            this.copyOnWrite();
            ((Api)this.instance).removeOptions(index);
            return this;
        }
        
        @Override
        public String getVersion() {
            return ((Api)this.instance).getVersion();
        }
        
        @Override
        public ByteString getVersionBytes() {
            return ((Api)this.instance).getVersionBytes();
        }
        
        public Builder setVersion(final String value) {
            this.copyOnWrite();
            ((Api)this.instance).setVersion(value);
            return this;
        }
        
        public Builder clearVersion() {
            this.copyOnWrite();
            ((Api)this.instance).clearVersion();
            return this;
        }
        
        public Builder setVersionBytes(final ByteString value) {
            this.copyOnWrite();
            ((Api)this.instance).setVersionBytes(value);
            return this;
        }
        
        @Override
        public boolean hasSourceContext() {
            return ((Api)this.instance).hasSourceContext();
        }
        
        @Override
        public SourceContext getSourceContext() {
            return ((Api)this.instance).getSourceContext();
        }
        
        public Builder setSourceContext(final SourceContext value) {
            this.copyOnWrite();
            ((Api)this.instance).setSourceContext(value);
            return this;
        }
        
        public Builder setSourceContext(final SourceContext.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).setSourceContext(((GeneratedMessageLite.Builder<SourceContext, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder mergeSourceContext(final SourceContext value) {
            this.copyOnWrite();
            ((Api)this.instance).mergeSourceContext(value);
            return this;
        }
        
        public Builder clearSourceContext() {
            this.copyOnWrite();
            ((Api)this.instance).clearSourceContext();
            return this;
        }
        
        @Override
        public List<Mixin> getMixinsList() {
            return Collections.unmodifiableList((List<? extends Mixin>)((Api)this.instance).getMixinsList());
        }
        
        @Override
        public int getMixinsCount() {
            return ((Api)this.instance).getMixinsCount();
        }
        
        @Override
        public Mixin getMixins(final int index) {
            return ((Api)this.instance).getMixins(index);
        }
        
        public Builder setMixins(final int index, final Mixin value) {
            this.copyOnWrite();
            ((Api)this.instance).setMixins(index, value);
            return this;
        }
        
        public Builder setMixins(final int index, final Mixin.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).setMixins(index, ((GeneratedMessageLite.Builder<Mixin, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addMixins(final Mixin value) {
            this.copyOnWrite();
            ((Api)this.instance).addMixins(value);
            return this;
        }
        
        public Builder addMixins(final int index, final Mixin value) {
            this.copyOnWrite();
            ((Api)this.instance).addMixins(index, value);
            return this;
        }
        
        public Builder addMixins(final Mixin.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).addMixins(((GeneratedMessageLite.Builder<Mixin, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addMixins(final int index, final Mixin.Builder builderForValue) {
            this.copyOnWrite();
            ((Api)this.instance).addMixins(index, ((GeneratedMessageLite.Builder<Mixin, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllMixins(final Iterable<? extends Mixin> values) {
            this.copyOnWrite();
            ((Api)this.instance).addAllMixins(values);
            return this;
        }
        
        public Builder clearMixins() {
            this.copyOnWrite();
            ((Api)this.instance).clearMixins();
            return this;
        }
        
        public Builder removeMixins(final int index) {
            this.copyOnWrite();
            ((Api)this.instance).removeMixins(index);
            return this;
        }
        
        @Override
        public int getSyntaxValue() {
            return ((Api)this.instance).getSyntaxValue();
        }
        
        public Builder setSyntaxValue(final int value) {
            this.copyOnWrite();
            ((Api)this.instance).setSyntaxValue(value);
            return this;
        }
        
        @Override
        public Syntax getSyntax() {
            return ((Api)this.instance).getSyntax();
        }
        
        public Builder setSyntax(final Syntax value) {
            this.copyOnWrite();
            ((Api)this.instance).setSyntax(value);
            return this;
        }
        
        public Builder clearSyntax() {
            this.copyOnWrite();
            ((Api)this.instance).clearSyntax();
            return this;
        }
    }
}
