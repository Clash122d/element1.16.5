// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.Collections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class Type extends GeneratedMessageLite<Type, Builder> implements TypeOrBuilder
{
    public static final int NAME_FIELD_NUMBER = 1;
    private String name_;
    public static final int FIELDS_FIELD_NUMBER = 2;
    private Internal.ProtobufList<Field> fields_;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    private Internal.ProtobufList<String> oneofs_;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    private Internal.ProtobufList<Option> options_;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    private SourceContext sourceContext_;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private int syntax_;
    private static final Type DEFAULT_INSTANCE;
    private static volatile Parser<Type> PARSER;
    
    private Type() {
        this.name_ = "";
        this.fields_ = GeneratedMessageLite.emptyProtobufList();
        this.oneofs_ = GeneratedMessageLite.emptyProtobufList();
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
    public List<Field> getFieldsList() {
        return this.fields_;
    }
    
    public List<? extends FieldOrBuilder> getFieldsOrBuilderList() {
        return this.fields_;
    }
    
    @Override
    public int getFieldsCount() {
        return this.fields_.size();
    }
    
    @Override
    public Field getFields(final int index) {
        return this.fields_.get(index);
    }
    
    public FieldOrBuilder getFieldsOrBuilder(final int index) {
        return this.fields_.get(index);
    }
    
    private void ensureFieldsIsMutable() {
        final Internal.ProtobufList<Field> tmp = this.fields_;
        if (!tmp.isModifiable()) {
            this.fields_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setFields(final int index, final Field value) {
        value.getClass();
        this.ensureFieldsIsMutable();
        this.fields_.set(index, value);
    }
    
    private void addFields(final Field value) {
        value.getClass();
        this.ensureFieldsIsMutable();
        this.fields_.add(value);
    }
    
    private void addFields(final int index, final Field value) {
        value.getClass();
        this.ensureFieldsIsMutable();
        this.fields_.add(index, value);
    }
    
    private void addAllFields(final Iterable<? extends Field> values) {
        this.ensureFieldsIsMutable();
        AbstractMessageLite.addAll(values, this.fields_);
    }
    
    private void clearFields() {
        this.fields_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void removeFields(final int index) {
        this.ensureFieldsIsMutable();
        this.fields_.remove(index);
    }
    
    @Override
    public List<String> getOneofsList() {
        return this.oneofs_;
    }
    
    @Override
    public int getOneofsCount() {
        return this.oneofs_.size();
    }
    
    @Override
    public String getOneofs(final int index) {
        return this.oneofs_.get(index);
    }
    
    @Override
    public ByteString getOneofsBytes(final int index) {
        return ByteString.copyFromUtf8(this.oneofs_.get(index));
    }
    
    private void ensureOneofsIsMutable() {
        final Internal.ProtobufList<String> tmp = this.oneofs_;
        if (!tmp.isModifiable()) {
            this.oneofs_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setOneofs(final int index, final String value) {
        final Class<?> valueClass = value.getClass();
        this.ensureOneofsIsMutable();
        this.oneofs_.set(index, value);
    }
    
    private void addOneofs(final String value) {
        final Class<?> valueClass = value.getClass();
        this.ensureOneofsIsMutable();
        this.oneofs_.add(value);
    }
    
    private void addAllOneofs(final Iterable<String> values) {
        this.ensureOneofsIsMutable();
        AbstractMessageLite.addAll(values, this.oneofs_);
    }
    
    private void clearOneofs() {
        this.oneofs_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void addOneofsBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.ensureOneofsIsMutable();
        this.oneofs_.add(value.toStringUtf8());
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
    
    public static Type parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, data);
    }
    
    public static Type parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Type parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, data);
    }
    
    public static Type parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Type parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, data);
    }
    
    public static Type parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Type parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, input);
    }
    
    public static Type parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Type parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Type.DEFAULT_INSTANCE, input);
    }
    
    public static Type parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Type.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Type parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, input);
    }
    
    public static Type parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Type.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Type.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Type prototype) {
        return Type.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Type();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "name_", "fields_", Field.class, "oneofs_", "options_", Option.class, "sourceContext_", "syntax_" };
                final String info = "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0003\u0000\u0001\u0208\u0002\u001b\u0003\u021a\u0004\u001b\u0005\t\u0006\f";
                return GeneratedMessageLite.newMessageInfo(Type.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Type.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Type> parser = Type.PARSER;
                if (parser == null) {
                    synchronized (Type.class) {
                        parser = Type.PARSER;
                        if (parser == null) {
                            parser = (Type.PARSER = new DefaultInstanceBasedParser<Type>(Type.DEFAULT_INSTANCE));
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
    
    public static Type getDefaultInstance() {
        return Type.DEFAULT_INSTANCE;
    }
    
    public static Parser<Type> parser() {
        return ((GeneratedMessageLite<Type, BuilderType>)Type.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Type defaultInstance = new Type();
        GeneratedMessageLite.registerDefaultInstance(Type.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Type, Builder> implements TypeOrBuilder
    {
        private Builder() {
            super(Type.DEFAULT_INSTANCE);
        }
        
        @Override
        public String getName() {
            return ((Type)this.instance).getName();
        }
        
        @Override
        public ByteString getNameBytes() {
            return ((Type)this.instance).getNameBytes();
        }
        
        public Builder setName(final String value) {
            this.copyOnWrite();
            ((Type)this.instance).setName(value);
            return this;
        }
        
        public Builder clearName() {
            this.copyOnWrite();
            ((Type)this.instance).clearName();
            return this;
        }
        
        public Builder setNameBytes(final ByteString value) {
            this.copyOnWrite();
            ((Type)this.instance).setNameBytes(value);
            return this;
        }
        
        @Override
        public List<Field> getFieldsList() {
            return Collections.unmodifiableList((List<? extends Field>)((Type)this.instance).getFieldsList());
        }
        
        @Override
        public int getFieldsCount() {
            return ((Type)this.instance).getFieldsCount();
        }
        
        @Override
        public Field getFields(final int index) {
            return ((Type)this.instance).getFields(index);
        }
        
        public Builder setFields(final int index, final Field value) {
            this.copyOnWrite();
            ((Type)this.instance).setFields(index, value);
            return this;
        }
        
        public Builder setFields(final int index, final Field.Builder builderForValue) {
            this.copyOnWrite();
            ((Type)this.instance).setFields(index, ((GeneratedMessageLite.Builder<Field, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addFields(final Field value) {
            this.copyOnWrite();
            ((Type)this.instance).addFields(value);
            return this;
        }
        
        public Builder addFields(final int index, final Field value) {
            this.copyOnWrite();
            ((Type)this.instance).addFields(index, value);
            return this;
        }
        
        public Builder addFields(final Field.Builder builderForValue) {
            this.copyOnWrite();
            ((Type)this.instance).addFields(((GeneratedMessageLite.Builder<Field, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addFields(final int index, final Field.Builder builderForValue) {
            this.copyOnWrite();
            ((Type)this.instance).addFields(index, ((GeneratedMessageLite.Builder<Field, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllFields(final Iterable<? extends Field> values) {
            this.copyOnWrite();
            ((Type)this.instance).addAllFields(values);
            return this;
        }
        
        public Builder clearFields() {
            this.copyOnWrite();
            ((Type)this.instance).clearFields();
            return this;
        }
        
        public Builder removeFields(final int index) {
            this.copyOnWrite();
            ((Type)this.instance).removeFields(index);
            return this;
        }
        
        @Override
        public List<String> getOneofsList() {
            return Collections.unmodifiableList((List<? extends String>)((Type)this.instance).getOneofsList());
        }
        
        @Override
        public int getOneofsCount() {
            return ((Type)this.instance).getOneofsCount();
        }
        
        @Override
        public String getOneofs(final int index) {
            return ((Type)this.instance).getOneofs(index);
        }
        
        @Override
        public ByteString getOneofsBytes(final int index) {
            return ((Type)this.instance).getOneofsBytes(index);
        }
        
        public Builder setOneofs(final int index, final String value) {
            this.copyOnWrite();
            ((Type)this.instance).setOneofs(index, value);
            return this;
        }
        
        public Builder addOneofs(final String value) {
            this.copyOnWrite();
            ((Type)this.instance).addOneofs(value);
            return this;
        }
        
        public Builder addAllOneofs(final Iterable<String> values) {
            this.copyOnWrite();
            ((Type)this.instance).addAllOneofs(values);
            return this;
        }
        
        public Builder clearOneofs() {
            this.copyOnWrite();
            ((Type)this.instance).clearOneofs();
            return this;
        }
        
        public Builder addOneofsBytes(final ByteString value) {
            this.copyOnWrite();
            ((Type)this.instance).addOneofsBytes(value);
            return this;
        }
        
        @Override
        public List<Option> getOptionsList() {
            return Collections.unmodifiableList((List<? extends Option>)((Type)this.instance).getOptionsList());
        }
        
        @Override
        public int getOptionsCount() {
            return ((Type)this.instance).getOptionsCount();
        }
        
        @Override
        public Option getOptions(final int index) {
            return ((Type)this.instance).getOptions(index);
        }
        
        public Builder setOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((Type)this.instance).setOptions(index, value);
            return this;
        }
        
        public Builder setOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Type)this.instance).setOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final Option value) {
            this.copyOnWrite();
            ((Type)this.instance).addOptions(value);
            return this;
        }
        
        public Builder addOptions(final int index, final Option value) {
            this.copyOnWrite();
            ((Type)this.instance).addOptions(index, value);
            return this;
        }
        
        public Builder addOptions(final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Type)this.instance).addOptions(((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addOptions(final int index, final Option.Builder builderForValue) {
            this.copyOnWrite();
            ((Type)this.instance).addOptions(index, ((GeneratedMessageLite.Builder<Option, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllOptions(final Iterable<? extends Option> values) {
            this.copyOnWrite();
            ((Type)this.instance).addAllOptions(values);
            return this;
        }
        
        public Builder clearOptions() {
            this.copyOnWrite();
            ((Type)this.instance).clearOptions();
            return this;
        }
        
        public Builder removeOptions(final int index) {
            this.copyOnWrite();
            ((Type)this.instance).removeOptions(index);
            return this;
        }
        
        @Override
        public boolean hasSourceContext() {
            return ((Type)this.instance).hasSourceContext();
        }
        
        @Override
        public SourceContext getSourceContext() {
            return ((Type)this.instance).getSourceContext();
        }
        
        public Builder setSourceContext(final SourceContext value) {
            this.copyOnWrite();
            ((Type)this.instance).setSourceContext(value);
            return this;
        }
        
        public Builder setSourceContext(final SourceContext.Builder builderForValue) {
            this.copyOnWrite();
            ((Type)this.instance).setSourceContext(((GeneratedMessageLite.Builder<SourceContext, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder mergeSourceContext(final SourceContext value) {
            this.copyOnWrite();
            ((Type)this.instance).mergeSourceContext(value);
            return this;
        }
        
        public Builder clearSourceContext() {
            this.copyOnWrite();
            ((Type)this.instance).clearSourceContext();
            return this;
        }
        
        @Override
        public int getSyntaxValue() {
            return ((Type)this.instance).getSyntaxValue();
        }
        
        public Builder setSyntaxValue(final int value) {
            this.copyOnWrite();
            ((Type)this.instance).setSyntaxValue(value);
            return this;
        }
        
        @Override
        public Syntax getSyntax() {
            return ((Type)this.instance).getSyntax();
        }
        
        public Builder setSyntax(final Syntax value) {
            this.copyOnWrite();
            ((Type)this.instance).setSyntax(value);
            return this;
        }
        
        public Builder clearSyntax() {
            this.copyOnWrite();
            ((Type)this.instance).clearSyntax();
            return this;
        }
    }
}
