// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

public final class Struct extends GeneratedMessageLite<Struct, Builder> implements StructOrBuilder
{
    public static final int FIELDS_FIELD_NUMBER = 1;
    private MapFieldLite<String, Value> fields_;
    private static final Struct DEFAULT_INSTANCE;
    private static volatile Parser<Struct> PARSER;
    
    private Struct() {
        this.fields_ = MapFieldLite.emptyMapField();
    }
    
    private MapFieldLite<String, Value> internalGetFields() {
        return this.fields_;
    }
    
    private MapFieldLite<String, Value> internalGetMutableFields() {
        if (!this.fields_.isMutable()) {
            this.fields_ = this.fields_.mutableCopy();
        }
        return this.fields_;
    }
    
    @Override
    public int getFieldsCount() {
        return this.internalGetFields().size();
    }
    
    @Override
    public boolean containsFields(final String key) {
        final Class<?> keyClass = key.getClass();
        return this.internalGetFields().containsKey(key);
    }
    
    @Deprecated
    @Override
    public Map<String, Value> getFields() {
        return this.getFieldsMap();
    }
    
    @Override
    public Map<String, Value> getFieldsMap() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Value>)this.internalGetFields());
    }
    
    @Override
    public Value getFieldsOrDefault(final String key, final Value defaultValue) {
        final Class<?> keyClass = key.getClass();
        final Map<String, Value> map = this.internalGetFields();
        return map.containsKey(key) ? map.get(key) : defaultValue;
    }
    
    @Override
    public Value getFieldsOrThrow(final String key) {
        final Class<?> keyClass = key.getClass();
        final Map<String, Value> map = this.internalGetFields();
        if (!map.containsKey(key)) {
            throw new IllegalArgumentException();
        }
        return map.get(key);
    }
    
    private Map<String, Value> getMutableFieldsMap() {
        return this.internalGetMutableFields();
    }
    
    public static Struct parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, data);
    }
    
    public static Struct parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Struct parseFrom(final ByteString data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, data);
    }
    
    public static Struct parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Struct parseFrom(final byte[] data) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, data);
    }
    
    public static Struct parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, data, extensionRegistry);
    }
    
    public static Struct parseFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, input);
    }
    
    public static Struct parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Struct parseDelimitedFrom(final InputStream input) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Struct.DEFAULT_INSTANCE, input);
    }
    
    public static Struct parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseDelimitedFrom(Struct.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Struct parseFrom(final CodedInputStream input) throws IOException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, input);
    }
    
    public static Struct parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
        return GeneratedMessageLite.parseFrom(Struct.DEFAULT_INSTANCE, input, extensionRegistry);
    }
    
    public static Builder newBuilder() {
        return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Struct.DEFAULT_INSTANCE).createBuilder();
    }
    
    public static Builder newBuilder(final Struct prototype) {
        return Struct.DEFAULT_INSTANCE.createBuilder(prototype);
    }
    
    @Override
    protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE: {
                return new Struct();
            }
            case NEW_BUILDER: {
                return new Builder();
            }
            case BUILD_MESSAGE_INFO: {
                final Object[] objects = { "fields_", FieldsDefaultEntryHolder.defaultEntry };
                final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012";
                return GeneratedMessageLite.newMessageInfo(Struct.DEFAULT_INSTANCE, info, objects);
            }
            case GET_DEFAULT_INSTANCE: {
                return Struct.DEFAULT_INSTANCE;
            }
            case GET_PARSER: {
                Parser<Struct> parser = Struct.PARSER;
                if (parser == null) {
                    synchronized (Struct.class) {
                        parser = Struct.PARSER;
                        if (parser == null) {
                            parser = (Struct.PARSER = new DefaultInstanceBasedParser<Struct>(Struct.DEFAULT_INSTANCE));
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
    
    public static Struct getDefaultInstance() {
        return Struct.DEFAULT_INSTANCE;
    }
    
    public static Parser<Struct> parser() {
        return ((GeneratedMessageLite<Struct, BuilderType>)Struct.DEFAULT_INSTANCE).getParserForType();
    }
    
    static {
        final Struct defaultInstance = new Struct();
        GeneratedMessageLite.registerDefaultInstance(Struct.class, DEFAULT_INSTANCE = defaultInstance);
    }
    
    private static final class FieldsDefaultEntryHolder
    {
        static final MapEntryLite<String, Value> defaultEntry;
        
        static {
            defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.getDefaultInstance());
        }
    }
    
    public static final class Builder extends GeneratedMessageLite.Builder<Struct, Builder> implements StructOrBuilder
    {
        private Builder() {
            super(Struct.DEFAULT_INSTANCE);
        }
        
        @Override
        public int getFieldsCount() {
            return ((Struct)this.instance).getFieldsMap().size();
        }
        
        @Override
        public boolean containsFields(final String key) {
            final Class<?> keyClass = key.getClass();
            return ((Struct)this.instance).getFieldsMap().containsKey(key);
        }
        
        public Builder clearFields() {
            this.copyOnWrite();
            ((Struct)this.instance).getMutableFieldsMap().clear();
            return this;
        }
        
        public Builder removeFields(final String key) {
            final Class<?> keyClass = key.getClass();
            this.copyOnWrite();
            ((Struct)this.instance).getMutableFieldsMap().remove(key);
            return this;
        }
        
        @Deprecated
        @Override
        public Map<String, Value> getFields() {
            return this.getFieldsMap();
        }
        
        @Override
        public Map<String, Value> getFieldsMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends Value>)((Struct)this.instance).getFieldsMap());
        }
        
        @Override
        public Value getFieldsOrDefault(final String key, final Value defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, Value> map = ((Struct)this.instance).getFieldsMap();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public Value getFieldsOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, Value> map = ((Struct)this.instance).getFieldsMap();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        public Builder putFields(final String key, final Value value) {
            final Class<?> keyClass = key.getClass();
            final Class<?> valueClass = value.getClass();
            this.copyOnWrite();
            ((Struct)this.instance).getMutableFieldsMap().put(key, value);
            return this;
        }
        
        public Builder putAllFields(final Map<String, Value> values) {
            this.copyOnWrite();
            ((Struct)this.instance).getMutableFieldsMap().putAll(values);
            return this;
        }
    }
}
