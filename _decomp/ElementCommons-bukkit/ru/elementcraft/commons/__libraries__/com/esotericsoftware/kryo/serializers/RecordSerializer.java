// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.util.function.Function;
import java.util.Arrays;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class RecordSerializer<T> extends ImmutableSerializer<T>
{
    private static final Method IS_RECORD;
    private static final Method GET_RECORD_COMPONENTS;
    private static final Method GET_NAME;
    private static final Method GET_TYPE;
    private static final ClassValue<Constructor<?>> CONSTRUCTOR;
    private static final ClassValue<RecordComponent[]> RECORD_COMPONENTS;
    private boolean fixedFieldTypes;
    
    @Deprecated(forRemoval = true)
    public RecordSerializer() {
        this.fixedFieldTypes = false;
    }
    
    public RecordSerializer(final Class<T> clazz) {
        this.fixedFieldTypes = false;
        if (!this.isRecord(clazz)) {
            throw new KryoException(clazz + " is not a record");
        }
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final T object) {
        for (final RecordComponent rc : RecordSerializer.RECORD_COMPONENTS.get(object.getClass())) {
            final Class<?> type = rc.type();
            final String name = rc.name();
            try {
                if (Log.TRACE) {
                    Log.trace("kryo", "Write property: " + name + " (" + type.getName() + ")");
                }
                if (type.isPrimitive()) {
                    kryo.writeObject(output, rc.getValue(object));
                }
                else if (this.fixedFieldTypes || kryo.isFinal(type)) {
                    kryo.writeObjectOrNull(output, rc.getValue(object), type);
                }
                else {
                    kryo.writeClassAndObject(output, rc.getValue(object));
                }
            }
            catch (final KryoException ex) {
                ex.addTrace(name + " (" + type.getName() + ")");
                throw ex;
            }
            catch (final Throwable t) {
                final KryoException ex2 = new KryoException(t);
                ex2.addTrace(name + " (" + type.getName() + ")");
                throw ex2;
            }
        }
    }
    
    @Override
    public T read(final Kryo kryo, final Input input, final Class<? extends T> type) {
        final RecordComponent[] components = RecordSerializer.RECORD_COMPONENTS.get(type);
        final Object[] values = new Object[components.length];
        for (int i = 0; i < components.length; ++i) {
            final RecordComponent rc = components[i];
            final String name = rc.name();
            final Class<?> rcType = rc.type();
            try {
                if (Log.TRACE) {
                    Log.trace("kryo", "Read property: " + name + " (" + type.getName() + ")");
                }
                if (rcType.isPrimitive()) {
                    values[rc.index()] = kryo.readObject(input, rcType);
                }
                else if (this.fixedFieldTypes || kryo.isFinal(rcType)) {
                    values[rc.index()] = kryo.readObjectOrNull(input, rcType);
                }
                else {
                    values[rc.index()] = kryo.readClassAndObject(input);
                }
            }
            catch (final KryoException ex) {
                ex.addTrace(name + " (" + type.getName() + ")");
                throw ex;
            }
            catch (final Throwable t) {
                final KryoException ex2 = new KryoException(t);
                ex2.addTrace(name + " (" + type.getName() + ")");
                throw ex2;
            }
        }
        return this.invokeCanonicalConstructor(type, values);
    }
    
    private boolean isRecord(final Class<?> type) {
        try {
            return (boolean)RecordSerializer.IS_RECORD.invoke(type, new Object[0]);
        }
        catch (final Throwable t) {
            throw new KryoException("Could not determine type (" + type + ")");
        }
    }
    
    private static <T> RecordComponent[] recordComponents(final Class<T> type, final Comparator<RecordComponent> comparator) {
        try {
            final Object[] rawComponents = (Object[])RecordSerializer.GET_RECORD_COMPONENTS.invoke(type, new Object[0]);
            final RecordComponent[] recordComponents = new RecordComponent[rawComponents.length];
            for (int i = 0; i < rawComponents.length; ++i) {
                final Object comp = rawComponents[i];
                recordComponents[i] = new RecordComponent(type, (String)RecordSerializer.GET_NAME.invoke(comp, new Object[0]), (Class<?>)RecordSerializer.GET_TYPE.invoke(comp, new Object[0]), i);
            }
            if (comparator != null) {
                Arrays.sort(recordComponents, comparator);
            }
            return recordComponents;
        }
        catch (final Throwable t) {
            final KryoException ex = new KryoException(t);
            ex.addTrace("Could not retrieve record components (" + type.getName() + ")");
            throw ex;
        }
    }
    
    private T invokeCanonicalConstructor(final Class<? extends T> recordType, final Object[] args) {
        try {
            return (T)RecordSerializer.CONSTRUCTOR.get(recordType).newInstance(args);
        }
        catch (final Throwable t) {
            final KryoException ex = new KryoException(t);
            ex.addTrace("Could not construct type (" + recordType.getName() + ")");
            throw ex;
        }
    }
    
    private static <T> Constructor<T> getCanonicalConstructor(final Class<T> recordType, final RecordComponent[] recordComponents) {
        try {
            final Class<?>[] paramTypes = Arrays.stream(recordComponents).map((Function<? super RecordComponent, ?>)RecordComponent::type).toArray(Class[]::new);
            return getCanonicalConstructor(recordType, paramTypes);
        }
        catch (final Throwable t) {
            final KryoException ex = new KryoException(t);
            ex.addTrace("Could not retrieve record canonical constructor (" + recordType.getName() + ")");
            throw ex;
        }
    }
    
    private static <T> Constructor<T> getCanonicalConstructor(final Class<T> recordType, final Class<?>[] paramTypes) throws NoSuchMethodException {
        Constructor<T> canonicalConstructor;
        try {
            canonicalConstructor = recordType.getConstructor(paramTypes);
            if (!canonicalConstructor.canAccess(null)) {
                canonicalConstructor.setAccessible(true);
            }
        }
        catch (final Exception e) {
            canonicalConstructor = recordType.getDeclaredConstructor(paramTypes);
            canonicalConstructor.setAccessible(true);
        }
        return canonicalConstructor;
    }
    
    public void setFixedFieldTypes(final boolean fixedFieldTypes) {
        this.fixedFieldTypes = fixedFieldTypes;
    }
    
    static {
        Method isRecord;
        Method getRecordComponents;
        Method getName;
        Method getType;
        try {
            final Class<?> c = Class.forName("java.lang.reflect.RecordComponent");
            isRecord = Class.class.getDeclaredMethod("isRecord", (Class<?>[])new Class[0]);
            getRecordComponents = Class.class.getMethod("getRecordComponents", (Class<?>[])new Class[0]);
            getName = c.getMethod("getName", (Class<?>[])new Class[0]);
            getType = c.getMethod("getType", (Class<?>[])new Class[0]);
        }
        catch (final ClassNotFoundException | NoSuchMethodException e) {
            isRecord = null;
            getRecordComponents = null;
            getName = null;
            getType = null;
        }
        IS_RECORD = isRecord;
        GET_RECORD_COMPONENTS = getRecordComponents;
        GET_NAME = getName;
        GET_TYPE = getType;
        CONSTRUCTOR = new ClassValue<Constructor<?>>() {
            @Override
            protected Constructor<?> computeValue(final Class<?> clazz) {
                final RecordComponent[] components = recordComponents((Class<Object>)clazz, Comparator.comparing((Function<? super Object, ? extends Comparable>)RecordComponent::index));
                return getCanonicalConstructor(clazz, components);
            }
        };
        RECORD_COMPONENTS = new ClassValue<RecordComponent[]>() {
            @Override
            protected RecordComponent[] computeValue(final Class<?> type) {
                return recordComponents((Class<Object>)type, Comparator.comparing((Function<? super Object, ? extends Comparable>)RecordComponent::name));
            }
        };
    }
    
    static final class RecordComponent
    {
        private final Class<?> recordType;
        private final String name;
        private final Class<?> type;
        private final int index;
        private final Method getter;
        
        RecordComponent(final Class<?> recordType, final String name, final Class<?> type, final int index) {
            this.recordType = recordType;
            this.name = name;
            this.type = type;
            this.index = index;
            try {
                this.getter = recordType.getDeclaredMethod(name, (Class<?>[])new Class[0]);
                if (!this.getter.isAccessible()) {
                    this.getter.setAccessible(true);
                }
            }
            catch (final Exception t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace("Could not retrieve record component getter (" + recordType.getName() + ")");
                throw ex;
            }
        }
        
        String name() {
            return this.name;
        }
        
        Class<?> type() {
            return this.type;
        }
        
        int index() {
            return this.index;
        }
        
        Object getValue(final Object recordObject) {
            try {
                return this.getter.invoke(recordObject, new Object[0]);
            }
            catch (final Exception t) {
                final KryoException ex = new KryoException(t);
                ex.addTrace("Could not retrieve record component value (" + this.recordType.getName() + ")");
                throw ex;
            }
        }
    }
}
