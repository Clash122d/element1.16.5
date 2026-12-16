// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Value extends GeneratedMessageLite<Value, Builder> implements ValueOrBuilder
{
    private int kindCase_;
    private Object kind_;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    private static final Value DEFAULT_INSTANCE;
    private static volatile Parser<Value> PARSER;
    
    private Value() {
        this.kindCase_ = 0;
    }
    
    @Override
    public KindCase getKindCase() {
        return KindCase.forNumber(this.kindCase_);
    }
    
    private void clearKind() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }
    
    @Override
    public boolean hasNullValue() {
        return this.kindCase_ == 1;
    }
    
    @Override
    public int getNullValueValue() {
        if (this.kindCase_ == 1) {
            return (int)this.kind_;
        }
        return 0;
    }
    
    @Override
    public NullValue getNullValue() {
        if (this.kindCase_ == 1) {
            final NullValue result = NullValue.forNumber((int)this.kind_);
            return (result == null) ? NullValue.UNRECOGNIZED : result;
        }
        return NullValue.NULL_VALUE;
    }
    
    private void setNullValueValue(final int value) {
        this.kindCase_ = 1;
        this.kind_ = value;
    }
    
    private void setNullValue(final NullValue value) {
        this.kind_ = value.getNumber();
        this.kindCase_ = 1;
    }
    
    private void clearNullValue() {
        if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }
    
    @Override
    public boolean hasNumberValue() {
        return this.kindCase_ == 2;
    }
    
    @Override
    public double getNumberValue() {
        if (this.kindCase_ == 2) {
            return (double)this.kind_;
        }
        return 0.0;
    }
    
    private void setNumberValue(final double value) {
        this.kindCase_ = 2;
        this.kind_ = value;
    }
    
    private void clearNumberValue() {
        if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }
    
    @Override
    public boolean hasStringValue() {
        return this.kindCase_ == 3;
    }
    
    @Override
    public String getStringValue() {
        String ref = "";
        if (this.kindCase_ == 3) {
            ref = (String)this.kind_;
        }
        return ref;
    }
    
    @Override
    public ByteString getStringValueBytes() {
        String ref = "";
        if (this.kindCase_ == 3) {
            ref = (String)this.kind_;
        }
        return ByteString.copyFromUtf8(ref);
    }
    
    private void setStringValue(final String value) {
        final Class<?> valueClass = value.getClass();
        this.kindCase_ = 3;
        this.kind_ = value;
    }
    
    private void clearStringValue() {
        if (this.kindCase_ == 3) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }
    
    private void setStringValueBytes(final ByteString value) {
        AbstractMessageLite.checkByteStringIsUtf8(value);
        this.kind_ = value.toStringUtf8();
        this.kindCase_ = 3;
    }
    
    @Override
    public boolean hasBoolValue() {
        return this.kindCase_ == 4;
    }
    
    @Override
    public boolean getBoolValue() {
        return this.kindCase_ == 4 && (boolean)this.kind_;
    }
    
    private void setBoolValue(final boolean value) {
        this.kindCase_ = 4;
        this.kind_ = value;
    }
    
    private void clearBoolValue() {
        if (this.kindCase_ == 4) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }
    
    @Override
    public boolean hasStructValue() {
        return this.kindCase_ == 5;
    }
    
    @Override
    public Struct getStructValue() {
        if (this.kindCase_ == 5) {
            return (Struct)this.kind_;
        }
        return Struct.getDefaultInstance();
    }
    
    private void setStructValue(final Struct value) {
        value.getClass();
        this.kind_ = value;
        this.kindCase_ = 5;
    }
    
    private void mergeStructValue(final Struct value) {
        value.getClass();
        if (this.kindCase_ == 5 && this.kind_ != Struct.getDefaultInstance()) {
            this.kind_ = ((GeneratedMessageLite.Builder<Object, BuilderType>)Struct.newBuilder((Struct)this.kind_).mergeFrom(value)).buildPartial();
        }
        else {
            this.kind_ = value;
        }
        this.kindCase_ = 5;
    }
    
    private void clearStructValue() {
        if (this.kindCase_ == 5) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }
    
    @Override
    public boolean hasListValue() {
        return this.kindCase_ == 6;
    }
    
    @Override
    public ListValue getListValue() {
        if (this.kindCase_ == 6) {
            return (ListValue)this.kind_;
        }
        return ListValue.getDefaultInstance();
    }
    
    private void setListValue(final ListValue value) {
        value.getClass();
        this.kind_ = value;
        this.kindCase_ = 6;
    }
    
    private void mergeListValue(final ListValue value) {
        value.getClass();
        if (this.kindCase_ == 6 && this.kind_ != ListValue.getDefaultInstance()) {
            this.kind_ = ((GeneratedMessageLite.Builder<Object, BuilderType>)ListValue.newBuilder((ListValue)this.kind_).mergeFrom(value)).buildPartial();
        }
        else {
            this.kind_ = value;
        }
        this.kindCase_ = 6;
    }
    
    private void clearListValue() {
        if (this.kindCase_ == 6) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }
    
    public static Value parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, data);
    }
    
    public static Value parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Value parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, data);
    }
    
    public static Value parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Value parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, data);
    }
    
    public static Value parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Value parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, input);
    }
    
    public static Value parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Value parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Value.DEFAULT_INSTANCE, input);
    }
    
    public static Value parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Value parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, input);
    }
    
    public static Value parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Value.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Value.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Value prototype) {
        return Value.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Value();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "kind_", "kindCase_", Struct.class, ListValue.class };
                final String info = "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003\u023b\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000";
                return GeneratedMessageLite.newMessageInfo(Value.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Value.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Value> parser = Value.PARSER;
                if (parser == null) {
                    synchronized (Value.class) {
                        parser = Value.PARSER;
                        if (parser == null) {
                            parser = (Value.PARSER = new DefaultInstanceBasedParser<Value>(Value.DEFAULT_INSTANCE));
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
    
    public static Value getDefaultInstance() {
        return Value.DEFAULT_INSTANCE;
    }
    
    public static Parser<Value> parser() {
        return ((GeneratedMessageLite<Value, BuilderType>)Value.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Value defaultInstance = new Value();
        GeneratedMessageLite.registerDefaultInstance(Value.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    public enum KindCase
    {
        NULL_VALUE(1), 
        NUMBER_VALUE(2), 
        STRING_VALUE(3), 
        BOOL_VALUE(4), 
        STRUCT_VALUE(5), 
        LIST_VALUE(6), 
        KIND_NOT_SET(0);
        
        private final int value;
        
        private KindCase(final int value) {
            this.value = value;
        }
        
        @Deprecated
        public static KindCase valueOf(final int value) {
            return forNumber(value);
        }
        
        public static KindCase forNumber(final int value) {
            switch (value) {
                case 1: {
                    return KindCase.NULL_VALUE;
                }
                case 2: {
                    return KindCase.NUMBER_VALUE;
                }
                case 3: {
                    return KindCase.STRING_VALUE;
                }
                case 4: {
                    return KindCase.BOOL_VALUE;
                }
                case 5: {
                    return KindCase.STRUCT_VALUE;
                }
                case 6: {
                    return KindCase.LIST_VALUE;
                }
                case 0: {
                    return KindCase.KIND_NOT_SET;
                }
                default: {
                    return null;
                }
            }
        }
        
        public int getNumber() {
            return this.value;
        }
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder
    {
        private Builder() {
            super(Value.DEFAULT_INSTANCE);
        }
        
        @Override
        public KindCase getKindCase() {
            return ((Value)this.instance).getKindCase();
        }
        
        public Builder clearKind() {
            this.copyOnWrite();
            ((Value)this.instance).clearKind();
            return this;
        }
        
        @Override
        public boolean hasNullValue() {
            return ((Value)this.instance).hasNullValue();
        }
        
        @Override
        public int getNullValueValue() {
            return ((Value)this.instance).getNullValueValue();
        }
        
        public Builder setNullValueValue(final int value) {
            this.copyOnWrite();
            ((Value)this.instance).setNullValueValue(value);
            return this;
        }
        
        @Override
        public NullValue getNullValue() {
            return ((Value)this.instance).getNullValue();
        }
        
        public Builder setNullValue(final NullValue value) {
            this.copyOnWrite();
            ((Value)this.instance).setNullValue(value);
            return this;
        }
        
        public Builder clearNullValue() {
            this.copyOnWrite();
            ((Value)this.instance).clearNullValue();
            return this;
        }
        
        @Override
        public boolean hasNumberValue() {
            return ((Value)this.instance).hasNumberValue();
        }
        
        @Override
        public double getNumberValue() {
            return ((Value)this.instance).getNumberValue();
        }
        
        public Builder setNumberValue(final double value) {
            this.copyOnWrite();
            ((Value)this.instance).setNumberValue(value);
            return this;
        }
        
        public Builder clearNumberValue() {
            this.copyOnWrite();
            ((Value)this.instance).clearNumberValue();
            return this;
        }
        
        @Override
        public boolean hasStringValue() {
            return ((Value)this.instance).hasStringValue();
        }
        
        @Override
        public String getStringValue() {
            return ((Value)this.instance).getStringValue();
        }
        
        @Override
        public ByteString getStringValueBytes() {
            return ((Value)this.instance).getStringValueBytes();
        }
        
        public Builder setStringValue(final String value) {
            this.copyOnWrite();
            ((Value)this.instance).setStringValue(value);
            return this;
        }
        
        public Builder clearStringValue() {
            this.copyOnWrite();
            ((Value)this.instance).clearStringValue();
            return this;
        }
        
        public Builder setStringValueBytes(final ByteString value) {
            this.copyOnWrite();
            ((Value)this.instance).setStringValueBytes(value);
            return this;
        }
        
        @Override
        public boolean hasBoolValue() {
            return ((Value)this.instance).hasBoolValue();
        }
        
        @Override
        public boolean getBoolValue() {
            return ((Value)this.instance).getBoolValue();
        }
        
        public Builder setBoolValue(final boolean value) {
            this.copyOnWrite();
            ((Value)this.instance).setBoolValue(value);
            return this;
        }
        
        public Builder clearBoolValue() {
            this.copyOnWrite();
            ((Value)this.instance).clearBoolValue();
            return this;
        }
        
        @Override
        public boolean hasStructValue() {
            return ((Value)this.instance).hasStructValue();
        }
        
        @Override
        public Struct getStructValue() {
            return ((Value)this.instance).getStructValue();
        }
        
        public Builder setStructValue(final Struct value) {
            this.copyOnWrite();
            ((Value)this.instance).setStructValue(value);
            return this;
        }
        
        public Builder setStructValue(final Struct.Builder builderForValue) {
            this.copyOnWrite();
            ((Value)this.instance).setStructValue(((GeneratedMessageLite.Builder<Struct, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder mergeStructValue(final Struct value) {
            this.copyOnWrite();
            ((Value)this.instance).mergeStructValue(value);
            return this;
        }
        
        public Builder clearStructValue() {
            this.copyOnWrite();
            ((Value)this.instance).clearStructValue();
            return this;
        }
        
        @Override
        public boolean hasListValue() {
            return ((Value)this.instance).hasListValue();
        }
        
        @Override
        public ListValue getListValue() {
            return ((Value)this.instance).getListValue();
        }
        
        public Builder setListValue(final ListValue value) {
            this.copyOnWrite();
            ((Value)this.instance).setListValue(value);
            return this;
        }
        
        public Builder setListValue(final ListValue.Builder builderForValue) {
            this.copyOnWrite();
            ((Value)this.instance).setListValue(((GeneratedMessageLite.Builder<ListValue, BuilderType>)builderForValue).build());
            return this;
        }
        
        public Builder mergeListValue(final ListValue value) {
            this.copyOnWrite();
            ((Value)this.instance).mergeListValue(value);
            return this;
        }
        
        public Builder clearListValue() {
            this.copyOnWrite();
            ((Value)this.instance).clearListValue();
            return this;
        }
    }
}
