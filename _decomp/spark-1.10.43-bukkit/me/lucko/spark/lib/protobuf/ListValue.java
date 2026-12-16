// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.util.Collections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class ListValue extends GeneratedMessageLite<ListValue, Builder> implements ListValueOrBuilder
{
    public static final int VALUES_FIELD_NUMBER = 1;
    private Internal.ProtobufList<Value> values_;
    private static final ListValue DEFAULT_INSTANCE;
    private static volatile Parser<ListValue> PARSER;
    
    private ListValue() {
        this.values_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    @Override
    public List<Value> getValuesList() {
        return this.values_;
    }
    
    public List<? extends ValueOrBuilder> getValuesOrBuilderList() {
        return this.values_;
    }
    
    @Override
    public int getValuesCount() {
        return this.values_.size();
    }
    
    @Override
    public Value getValues(final int index) {
        return this.values_.get(index);
    }
    
    public ValueOrBuilder getValuesOrBuilder(final int index) {
        return this.values_.get(index);
    }
    
    private void ensureValuesIsMutable() {
        final Internal.ProtobufList<Value> tmp = this.values_;
        if (!tmp.isModifiable()) {
            this.values_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }
    
    private void setValues(final int index, final Value value) {
        value.getClass();
        this.ensureValuesIsMutable();
        this.values_.set(index, value);
    }
    
    private void addValues(final Value value) {
        value.getClass();
        this.ensureValuesIsMutable();
        this.values_.add(value);
    }
    
    private void addValues(final int index, final Value value) {
        value.getClass();
        this.ensureValuesIsMutable();
        this.values_.add(index, value);
    }
    
    private void addAllValues(final Iterable<? extends Value> values) {
        this.ensureValuesIsMutable();
        AbstractMessageLite.addAll(values, this.values_);
    }
    
    private void clearValues() {
        this.values_ = GeneratedMessageLite.emptyProtobufList();
    }
    
    private void removeValues(final int index) {
        this.ensureValuesIsMutable();
        this.values_.remove(index);
    }
    
    public static ListValue parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, data);
    }
    
    public static ListValue parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static ListValue parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, data);
    }
    
    public static ListValue parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static ListValue parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, data);
    }
    
    public static ListValue parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static ListValue parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, input);
    }
    
    public static ListValue parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static ListValue parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(ListValue.DEFAULT_INSTANCE, input);
    }
    
    public static ListValue parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(ListValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static ListValue parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, input);
    }
    
    public static ListValue parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(ListValue.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ListValue.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final ListValue prototype) {
        return ListValue.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new ListValue();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "values_", Value.class };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b";
                return GeneratedMessageLite.newMessageInfo(ListValue.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return ListValue.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<ListValue> parser = ListValue.PARSER;
                if (parser == null) {
                    synchronized (ListValue.class) {
                        parser = ListValue.PARSER;
                        if (parser == null) {
                            parser = (ListValue.PARSER = new DefaultInstanceBasedParser<ListValue>(ListValue.DEFAULT_INSTANCE));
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
    
    public static ListValue getDefaultInstance() {
        return ListValue.DEFAULT_INSTANCE;
    }
    
    public static Parser<ListValue> parser() {
        return ((GeneratedMessageLite<ListValue, BuilderType>)ListValue.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final ListValue defaultInstance = new ListValue();
        GeneratedMessageLite.registerDefaultInstance(ListValue.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<ListValue, Builder> implements ListValueOrBuilder
    {
        private Builder() {
            super(ListValue.DEFAULT_INSTANCE);
        }
        
        @Override
        public List<Value> getValuesList() {
            return Collections.unmodifiableList((List<? extends Value>)((ListValue)this.instance).getValuesList());
        }
        
        @Override
        public int getValuesCount() {
            return ((ListValue)this.instance).getValuesCount();
        }
        
        @Override
        public Value getValues(final int index) {
            return ((ListValue)this.instance).getValues(index);
        }
        
        public Builder setValues(final int index, final Value value) {
            this.copyOnWrite();
            ((ListValue)this.instance).setValues(index, value);
            return this;
        }
        
        public Builder setValues(final int index, final Value.Builder builderForValue) {
            this.copyOnWrite();
            ((ListValue)this.instance).setValues(index, ((GeneratedMessageLite.Builder<Value, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addValues(final Value value) {
            this.copyOnWrite();
            ((ListValue)this.instance).addValues(value);
            return this;
        }
        
        public Builder addValues(final int index, final Value value) {
            this.copyOnWrite();
            ((ListValue)this.instance).addValues(index, value);
            return this;
        }
        
        public Builder addValues(final Value.Builder builderForValue) {
            this.copyOnWrite();
            ((ListValue)this.instance).addValues(((GeneratedMessageLite.Builder<Value, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addValues(final int index, final Value.Builder builderForValue) {
            this.copyOnWrite();
            ((ListValue)this.instance).addValues(index, ((GeneratedMessageLite.Builder<Value, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder addAllValues(final Iterable<? extends Value> values) {
            this.copyOnWrite();
            ((ListValue)this.instance).addAllValues(values);
            return this;
        }
        
        public Builder clearValues() {
            this.copyOnWrite();
            ((ListValue)this.instance).clearValues();
            return this;
        }
        
        public Builder removeValues(final int index) {
            this.copyOnWrite();
            ((ListValue)this.instance).removeValues(index);
            return this;
        }
    }
}
