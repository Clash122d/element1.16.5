// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.SerializerFactory;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Generics;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import java.util.Map;

public class MapSerializer<T extends Map> extends Serializer<T>
{
    private Class keyClass;
    private Class valueClass;
    private Serializer keySerializer;
    private Serializer valueSerializer;
    private boolean keysCanBeNull;
    private boolean valuesCanBeNull;
    
    public MapSerializer() {
        this.keysCanBeNull = true;
        this.setAcceptsNull(this.valuesCanBeNull = true);
    }
    
    public void setKeysCanBeNull(final boolean keysCanBeNull) {
        this.keysCanBeNull = keysCanBeNull;
    }
    
    public void setKeyClass(final Class keyClass) {
        this.keyClass = keyClass;
    }
    
    public Class getKeyClass() {
        return this.keyClass;
    }
    
    public void setKeyClass(final Class keyClass, final Serializer keySerializer) {
        this.keyClass = keyClass;
        this.keySerializer = keySerializer;
    }
    
    public void setKeySerializer(final Serializer keySerializer) {
        this.keySerializer = keySerializer;
    }
    
    public Serializer getKeySerializer() {
        return this.keySerializer;
    }
    
    public void setValueClass(final Class valueClass) {
        this.valueClass = valueClass;
    }
    
    public Class getValueClass() {
        return this.valueClass;
    }
    
    public void setValueClass(final Class valueClass, final Serializer valueSerializer) {
        this.valueClass = valueClass;
        this.valueSerializer = valueSerializer;
    }
    
    public void setValueSerializer(final Serializer valueSerializer) {
        this.valueSerializer = valueSerializer;
    }
    
    public Serializer getValueSerializer() {
        return this.valueSerializer;
    }
    
    public void setValuesCanBeNull(final boolean valuesCanBeNull) {
        this.valuesCanBeNull = valuesCanBeNull;
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final T map) {
        if (map == null) {
            output.writeByte(0);
            return;
        }
        final int size = map.size();
        if (size == 0) {
            output.writeByte(1);
            this.writeHeader(kryo, output, map);
            return;
        }
        output.writeVarInt(size + 1, true);
        this.writeHeader(kryo, output, map);
        Serializer keySerializer = this.keySerializer;
        Serializer valueSerializer = this.valueSerializer;
        final Generics.GenericType[] genericTypes = kryo.getGenerics().nextGenericTypes();
        if (genericTypes != null) {
            if (keySerializer == null) {
                final Class keyType = genericTypes[0].resolve(kryo.getGenerics());
                if (keyType != null && kryo.isFinal(keyType)) {
                    keySerializer = kryo.getSerializer(keyType);
                }
            }
            if (valueSerializer == null) {
                final Class valueType = genericTypes[1].resolve(kryo.getGenerics());
                if (valueType != null && kryo.isFinal(valueType)) {
                    valueSerializer = kryo.getSerializer(valueType);
                }
            }
        }
        for (final Map.Entry entry : map.entrySet()) {
            if (genericTypes != null) {
                kryo.getGenerics().pushGenericType(genericTypes[0]);
            }
            if (keySerializer != null) {
                if (this.keysCanBeNull) {
                    kryo.writeObjectOrNull(output, entry.getKey(), keySerializer);
                }
                else {
                    kryo.writeObject(output, entry.getKey(), keySerializer);
                }
            }
            else {
                kryo.writeClassAndObject(output, entry.getKey());
            }
            if (genericTypes != null) {
                kryo.getGenerics().popGenericType();
            }
            if (valueSerializer != null) {
                if (this.valuesCanBeNull) {
                    kryo.writeObjectOrNull(output, entry.getValue(), valueSerializer);
                }
                else {
                    kryo.writeObject(output, entry.getValue(), valueSerializer);
                }
            }
            else {
                kryo.writeClassAndObject(output, entry.getValue());
            }
        }
        kryo.getGenerics().popGenericType();
    }
    
    protected void writeHeader(final Kryo kryo, final Output output, final T map) {
    }
    
    protected T create(final Kryo kryo, final Input input, final Class<? extends T> type, int size) {
        if (type == HashMap.class) {
            if (size < 3) {
                ++size;
            }
            else if (size < 1073741824) {
                size = (int)(size / 0.75f + 1.0f);
            }
            return (T)new HashMap(size);
        }
        return kryo.newInstance((Class<T>)type);
    }
    
    @Override
    public T read(final Kryo kryo, final Input input, final Class<? extends T> type) {
        int length = input.readVarInt(true);
        if (length == 0) {
            return null;
        }
        --length;
        final T map = this.create(kryo, input, type, length);
        kryo.reference(map);
        if (length == 0) {
            return map;
        }
        Class keyClass = this.keyClass;
        Class valueClass = this.valueClass;
        Serializer keySerializer = this.keySerializer;
        Serializer valueSerializer = this.valueSerializer;
        final Generics.GenericType[] genericTypes = kryo.getGenerics().nextGenericTypes();
        if (genericTypes != null) {
            if (keySerializer == null) {
                final Class genericClass = genericTypes[0].resolve(kryo.getGenerics());
                if (genericClass != null && kryo.isFinal(genericClass)) {
                    keySerializer = kryo.getSerializer(genericClass);
                    keyClass = genericClass;
                }
            }
            if (valueSerializer == null) {
                final Class genericClass = genericTypes[1].resolve(kryo.getGenerics());
                if (genericClass != null && kryo.isFinal(genericClass)) {
                    valueSerializer = kryo.getSerializer(genericClass);
                    valueClass = genericClass;
                }
            }
        }
        for (int i = 0; i < length; ++i) {
            if (genericTypes != null) {
                kryo.getGenerics().pushGenericType(genericTypes[0]);
            }
            Object key;
            if (keySerializer != null) {
                if (this.keysCanBeNull) {
                    key = kryo.readObjectOrNull(input, (Class<Object>)keyClass, keySerializer);
                }
                else {
                    key = kryo.readObject(input, (Class<Object>)keyClass, keySerializer);
                }
            }
            else {
                key = kryo.readClassAndObject(input);
            }
            if (genericTypes != null) {
                kryo.getGenerics().popGenericType();
            }
            Object value;
            if (valueSerializer != null) {
                if (this.valuesCanBeNull) {
                    value = kryo.readObjectOrNull(input, (Class<Object>)valueClass, valueSerializer);
                }
                else {
                    value = kryo.readObject(input, (Class<Object>)valueClass, valueSerializer);
                }
            }
            else {
                value = kryo.readClassAndObject(input);
            }
            map.put(key, value);
        }
        kryo.getGenerics().popGenericType();
        return map;
    }
    
    protected T createCopy(final Kryo kryo, final T original) {
        return kryo.newInstance(original.getClass());
    }
    
    @Override
    public T copy(final Kryo kryo, final T original) {
        final T copy = this.createCopy(kryo, original);
        for (final Map.Entry entry : original.entrySet()) {
            copy.put(kryo.copy(entry.getKey()), kryo.copy(entry.getValue()));
        }
        return copy;
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface BindMap {
        Class keyClass() default Object.class;
        
        Class<? extends Serializer> keySerializer() default Serializer.class;
        
        Class<? extends SerializerFactory> keySerializerFactory() default SerializerFactory.class;
        
        Class valueClass() default Object.class;
        
        Class<? extends Serializer> valueSerializer() default Serializer.class;
        
        Class<? extends SerializerFactory> valueSerializerFactory() default SerializerFactory.class;
        
        boolean keysCanBeNull() default true;
        
        boolean valuesCanBeNull() default true;
    }
}
