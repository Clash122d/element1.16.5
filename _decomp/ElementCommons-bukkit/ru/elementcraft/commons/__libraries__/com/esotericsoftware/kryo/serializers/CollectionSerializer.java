// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.SerializerFactory;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Registration;
import java.util.HashSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import java.util.Collection;

public class CollectionSerializer<T extends Collection> extends Serializer<T>
{
    private boolean elementsCanBeNull;
    private Serializer elementSerializer;
    private Class elementClass;
    
    public CollectionSerializer() {
        this.setAcceptsNull(this.elementsCanBeNull = true);
    }
    
    public void setElementsCanBeNull(final boolean elementsCanBeNull) {
        this.elementsCanBeNull = elementsCanBeNull;
    }
    
    public void setElementClass(final Class elementClass) {
        this.elementClass = elementClass;
    }
    
    public Class getElementClass() {
        return this.elementClass;
    }
    
    public void setElementClass(final Class elementClass, final Serializer serializer) {
        this.elementClass = elementClass;
        this.elementSerializer = serializer;
    }
    
    public void setElementSerializer(final Serializer elementSerializer) {
        this.elementSerializer = elementSerializer;
    }
    
    public Serializer getElementSerializer() {
        return this.elementSerializer;
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final T collection) {
        if (collection == null) {
            output.writeByte((byte)0);
            return;
        }
        final int length = collection.size();
        if (length == 0) {
            output.writeByte(1);
            this.writeHeader(kryo, output, collection);
            return;
        }
        boolean elementsCanBeNull = this.elementsCanBeNull;
        Serializer elementSerializer = this.elementSerializer;
        if (elementSerializer == null) {
            final Class genericClass = kryo.getGenerics().nextGenericClass();
            if (genericClass != null && kryo.isFinal(genericClass)) {
                elementSerializer = kryo.getSerializer(genericClass);
            }
        }
        try {
            Label_0344: {
                if (elementSerializer != null) {
                    Label_0172: {
                        if (elementsCanBeNull) {
                            for (final Object element : collection) {
                                if (element == null) {
                                    output.writeVarIntFlag(true, length + 1, true);
                                    break Label_0172;
                                }
                            }
                            output.writeVarIntFlag(false, length + 1, true);
                            elementsCanBeNull = false;
                        }
                        else {
                            output.writeVarInt(length + 1, true);
                        }
                    }
                    this.writeHeader(kryo, output, collection);
                }
                else {
                    Class elementType = null;
                    boolean hasNull = false;
                    for (final Object element2 : collection) {
                        if (element2 == null) {
                            hasNull = true;
                        }
                        else if (elementType == null) {
                            elementType = element2.getClass();
                        }
                        else {
                            if (element2.getClass() != elementType) {
                                output.writeVarIntFlag(false, length + 1, true);
                                this.writeHeader(kryo, output, collection);
                                break Label_0344;
                            }
                            continue;
                        }
                    }
                    output.writeVarIntFlag(true, length + 1, true);
                    this.writeHeader(kryo, output, collection);
                    if (elementType == null) {
                        output.writeByte((byte)0);
                        return;
                    }
                    kryo.writeClass(output, elementType);
                    elementSerializer = kryo.getSerializer(elementType);
                    if (elementsCanBeNull) {
                        output.writeBoolean(hasNull);
                        elementsCanBeNull = hasNull;
                    }
                }
            }
            if (elementSerializer != null) {
                if (elementsCanBeNull) {
                    for (final Object element : collection) {
                        kryo.writeObjectOrNull(output, element, elementSerializer);
                    }
                }
                else {
                    for (final Object element : collection) {
                        kryo.writeObject(output, element, elementSerializer);
                    }
                }
            }
            else {
                for (final Object element : collection) {
                    kryo.writeClassAndObject(output, element);
                }
            }
        }
        finally {
            kryo.getGenerics().popGenericType();
        }
    }
    
    protected void writeHeader(final Kryo kryo, final Output output, final T collection) {
    }
    
    protected T create(final Kryo kryo, final Input input, final Class<? extends T> type, final int size) {
        if (type == ArrayList.class) {
            return (T)new ArrayList(size);
        }
        if (type == HashSet.class) {
            return (T)new HashSet(Math.max((int)(size / 0.75f) + 1, 16));
        }
        final T collection = kryo.newInstance((Class<T>)type);
        if (collection instanceof ArrayList) {
            ((ArrayList)collection).ensureCapacity(size);
        }
        return collection;
    }
    
    @Override
    public T read(final Kryo kryo, final Input input, final Class<? extends T> type) {
        Class elementClass = this.elementClass;
        Serializer elementSerializer = this.elementSerializer;
        if (elementSerializer == null) {
            final Class genericClass = kryo.getGenerics().nextGenericClass();
            if (genericClass != null && kryo.isFinal(genericClass)) {
                elementSerializer = kryo.getSerializer(genericClass);
                elementClass = genericClass;
            }
        }
        try {
            boolean elementsCanBeNull = this.elementsCanBeNull;
            int length;
            T collection;
            if (elementSerializer != null) {
                if (elementsCanBeNull) {
                    elementsCanBeNull = input.readVarIntFlag();
                    length = input.readVarIntFlag(true);
                }
                else {
                    length = input.readVarInt(true);
                }
                if (length == 0) {
                    return null;
                }
                --length;
                collection = this.create(kryo, input, type, length);
                kryo.reference(collection);
                if (length == 0) {
                    return collection;
                }
            }
            else {
                final boolean sameType = input.readVarIntFlag();
                length = input.readVarIntFlag(true);
                if (length == 0) {
                    return null;
                }
                --length;
                collection = this.create(kryo, input, type, length);
                kryo.reference(collection);
                if (length == 0) {
                    return collection;
                }
                if (sameType) {
                    final Registration registration = kryo.readClass(input);
                    if (registration == null) {
                        for (int i = 0; i < length; ++i) {
                            collection.add(null);
                        }
                        kryo.getGenerics().popGenericType();
                        return collection;
                    }
                    elementClass = registration.getType();
                    elementSerializer = kryo.getSerializer(elementClass);
                    if (elementsCanBeNull) {
                        elementsCanBeNull = input.readBoolean();
                    }
                }
            }
            if (elementSerializer != null) {
                if (elementsCanBeNull) {
                    for (int j = 0; j < length; ++j) {
                        collection.add(kryo.readObjectOrNull(input, (Class<E>)elementClass, elementSerializer));
                    }
                }
                else {
                    for (int j = 0; j < length; ++j) {
                        collection.add(kryo.readObject(input, (Class<E>)elementClass, elementSerializer));
                    }
                }
            }
            else {
                for (int j = 0; j < length; ++j) {
                    collection.add(kryo.readClassAndObject(input));
                }
            }
            return collection;
        }
        finally {
            kryo.getGenerics().popGenericType();
        }
    }
    
    protected T createCopy(final Kryo kryo, final T original) {
        return kryo.newInstance(original.getClass());
    }
    
    @Override
    public T copy(final Kryo kryo, final T original) {
        final T copy = this.createCopy(kryo, original);
        kryo.reference(copy);
        for (final Object element : original) {
            copy.add(kryo.copy(element));
        }
        return copy;
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface BindCollection {
        Class elementClass() default Object.class;
        
        Class<? extends Serializer> elementSerializer() default Serializer.class;
        
        Class<? extends SerializerFactory> elementSerializerFactory() default SerializerFactory.class;
        
        boolean elementsCanBeNull() default true;
    }
}
