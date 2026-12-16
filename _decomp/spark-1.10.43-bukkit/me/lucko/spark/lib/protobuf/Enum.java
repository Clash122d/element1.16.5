// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.Collections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Enum extends GeneratedMessageLite<Enum, Builder> implements EnumOrBuilder
{
    public static final int NAME_FIELD_NUMBER = 1;
    private String name_;
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    private Internal.ProtobufList<EnumValue> enumvalue_;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private Internal.ProtobufList<Option> options_;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    private SourceContext sourceContext_;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private int syntax_;
    private static final Enum DEFAULT_INSTANCE;
    private static volatile Parser<Enum> PARSER;
    
    private Enum() {
        this.name_ = "";
        this.enumvalue_ = GeneratedMessageLite.emptyProtobufList();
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
    public List<EnumValue> getEnumvalueList() {
        return this.enumvalue_;
    }
    
    public List<? extends EnumValueOrBuilder> getEnumvalueOrBuilderList() {
        return this.enumvalue_;
    }
    
    @Override
    public int getEnumvalueCount() {
        return this.enumvalue_.size();
    }
    
    @Override
    public EnumValue getEnumvalue(final int index) {
        return this.enumvalue_.get(index);
    }
    
    public EnumValueOrBuilder getEnumvalueOrBuilder(final int index) {
        return this.enumvalue_.get(index);
    }
    
    private void ensureEnumvalueIsMutable() {
        final Internal.ProtobufList<EnumValue> tmp = this.enumvalue_;
        if (!tmp.isModifiable()) {
            this.enumvalue_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setEnumvalue(final int index, final EnumValue value) {
        value.getClass();
        this.ensureEnumvalueIsMutable();
        this.enumvalue_.set(index, value);
    }
    
    private void addEnumvalue(final EnumValue value) {
        value.getClass();
        this.ensureEnumvalueIsMutable();
        this.enumvalue_.add(value);
    }
    
    private void addEnumvalue(final int index, final EnumValue value) {
        value.getClass();
        this.ensureEnumvalueIsMutable();
        this.enumvalue_.add(index, value);
    }
    
    private void addAllEnumvalue(final Iterable<? extends EnumValue> values) {
        this.ensureEnumvalueIsMutable();
        AbstractMessageLite.addAll(values, this.enumvalue_);
    }
    
    private void clearEnumvalue() {
        this.enumvalue_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void removeEnumvalue(final int index) {
        this.ensureEnumvalueIsMutable();
        this.enumvalue_.remove(index);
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
    
    public static Enum parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, data);
    }
    
    public static Enum parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Enum parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, data);
    }
    
    public static Enum parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Enum parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, data);
    }
    
    public static Enum parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Enum parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, input);
    }
    
    public static Enum parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Enum parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Enum.DEFAULT_INSTANCE, input);
    }
    
    public static Enum parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Enum.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Enum parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, input);
    }
    
    public static Enum parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Enum.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Enum.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Enum prototype) {
        return Enum.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Enum();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "name_", "enumvalue_", EnumValue.class, "options_", Option.class, "sourceContext_", "syntax_" };
                final String info = "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0208\u0002\u001b\u0003\u001b\u0004\t\u0005\f";
                return GeneratedMessageLite.newMessageInfo(Enum.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Enum.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Enum> parser = Enum.PARSER;
                if (parser == null) {
                    synchronized (Enum.class) {
                        parser = Enum.PARSER;
                        if (parser == null) {
                            parser = (Enum.PARSER = new DefaultInstanceBasedParser<Enum>(Enum.DEFAULT_INSTANCE));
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
    
    public static Enum getDefaultInstance() {
        return Enum.DEFAULT_INSTANCE;
    }
    
    public static Parser<Enum> parser() {
        return ((GeneratedMessageLite<Enum, BuilderType>)Enum.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Enum defaultInstance = new Enum();
        GeneratedMessageLite.registerDefaultInstance(Enum.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Enum, Builder> implements EnumOrBuilder
    {
        private Builder() {
            super(Enum.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getName() {
            return ((Enum)this.instance).getName();
        }
        
        @Override
        public ByteString getNameBytes() {
            return ((Enum)this.instance).getNameBytes();
        }
        
        public Builder setName(final String value) {
            this.copyOnWrite();
            ((Enum)this.instance).setName(value);
            return this;
        }
        
        public Builder clearName() {
            this.copyOnWrite();
            ((Enum)this.instance).clearName();
            return this;
        }
        
        public Builder setNameBytes(final ByteString value) {
            this.copyOnWrite();
            ((Enum)this.instance).setNameBytes(value);
            return this;
        }
        
        @Override
        public List<EnumValue> getEnumvalueList() {
            return Collections.unmodifiableList((List<? extends EnumValue>)((Enum)this.instance).getEnumvalueList());
        }
        
        @Override
        public int getEnumvalueCount() {
            return ((Enum)this.instance).getEnumvalueCount();
        }
        
        @Override
        public EnumValue getEnumvalue(final int index) {
            return ((Enum)this.instance).getEnumvalue(index);
        }
        
        public Builder setEnumvalue(final int index, final EnumValue value) {
            this.copyOnWrite();
            ((Enum)this.instance).setEnumvalue(index, value);
            return this;
        }
        
        public Builder setEnumvalue(final int index, final EnumValue.Builder builderForValue) {
            this.copyOnWrite();
            ((Enum)this.instance).setEnumvalue(index, ((GeneratedMessageLite.Builder<EnumValue, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addEnumvalue(final EnumValue value) {
            this.copyOnWrite();
            ((Enum)this.instance).addEnumvalue(value);
            return this;
        }
        
        public Builder addEnumvalue(final int index, final EnumValue value) {
            this.copyOnWrite();
            ((Enum)this.instance).addEnumvalue(index, value);
            return this;
        }
        
        public Builder addEnumvalue(final EnumValue.Builder builderForValue) {
            this.copyOnWrite();
            ((Enum)this.instance).addEnumvalue(((GeneratedMessageLite.Builder<EnumValue, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addEnumvalue(final int index, final EnumValue.Builder builderForValue) {
            this.copyOnWrite();
            ((Enum)this.instance).addEnumvalue(index, ((GeneratedMessageLite.Builder<EnumValue, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllEnumvalue(final Iterable<? extends EnumValue> values) {
            this.copyOnWrite();
            ((Enum)this.instance).addAllEnumvalue(values);
            return this;
        }
        
        public Builder clearEnumvalue() {
            this.copyOnWrite();
            ((Enum)this.instance).clearEnumvalue();
            return this;
        }
        
        public Builder removeEnumvalue(final int index) {
            this.copyOnWrite();
            ((Enum)this.instance).removeEnumvalue(index);
            return this;
        }
        
        @Override
        public List<Option> getOptionsList() {
            return Collections.unmodifiableList((List<? extends Option>)((Enum)this.instance).getOptionsList());
        }
        
        @Override
        public int getOptionsCount() {
            return ((Enum)this.instance).getOptionsCount();
        }
        
        @Override
        public Option getOptions(final int index) {
            return ((Enum)this.instance).getOptions(index);
        }
        
        public Builder setOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((Enum)this.instance).setOptions(index, value);
            return this;
        }
        
        public Builder setOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Enum)this.instance).setOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final Option value) {
            this.copyOnWrite();
            ((Enum)this.instance).addOptions(value);
            return this;
        }
        
        public Builder addOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((Enum)this.instance).addOptions(index, value);
            return this;
        }
        
        public Builder addOptions(final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Enum)this.instance).addOptions(((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Enum)this.instance).addOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllOptions(final Iterable<? extends Option> values) {
            this.copyOnWrite();
            ((Enum)this.instance).addAllOptions(values);
            return this;
        }
        
        public Builder clearOptions() {
            this.copyOnWrite();
            ((Enum)this.instance).clearOptions();
            return this;
        }
        
        public Builder removeOptions(final int index) {
            this.copyOnWrite();
            ((Enum)this.instance).removeOptions(index);
            return this;
        }
        
        @Override
        public boolean hasSourceContext() {
            return ((Enum)this.instance).hasSourceContext();
        }
        
        @Override
        public SourceContext getSourceContext() {
            return ((Enum)this.instance).getSourceContext();
        }
        
        public Builder setSourceContext(final SourceContext value) {
            this.copyOnWrite();
            ((Enum)this.instance).setSourceContext(value);
            return this;
        }
        
        public Builder setSourceContext(final SourceContext.Builder builderForValue) {
            this.copyOnWrite();
            ((Enum)this.instance).setSourceContext(((GeneratedMessageLite.Builder<SourceContext, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder mergeSourceContext(final SourceContext value) {
            this.copyOnWrite();
            ((Enum)this.instance).mergeSourceContext(value);
            return this;
        }
        
        public Builder clearSourceContext() {
            this.copyOnWrite();
            ((Enum)this.instance).clearSourceContext();
            return this;
        }
        
        @Override
        public int getSyntaxValue() {
            return ((Enum)this.instance).getSyntaxValue();
        }
        
        public Builder setSyntaxValue(final int value) {
            this.copyOnWrite();
            ((Enum)this.instance).setSyntaxValue(value);
            return this;
        }
        
        @Override
        public Syntax getSyntax() {
            return ((Enum)this.instance).getSyntax();
        }
        
        public Builder setSyntax(final Syntax value) {
            this.copyOnWrite();
            ((Enum)this.instance).setSyntax(value);
            return this;
        }
        
        public Builder clearSyntax() {
            this.copyOnWrite();
            ((Enum)this.instance).clearSyntax();
            return this;
        }
    }
}
