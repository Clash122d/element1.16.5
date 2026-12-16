// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.SerializerFactory;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.reflectasm.FieldAccess;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Generics;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;

public class FieldSerializer<T> extends Serializer<T>
{
    final Kryo kryo;
    final Class type;
    final FieldSerializerConfig config;
    final CachedFields cachedFields;
    private final Generics.GenericsHierarchy genericsHierarchy;
    
    public FieldSerializer(final Kryo kryo, final Class type) {
        this(kryo, type, new FieldSerializerConfig());
    }
    
    public FieldSerializer(final Kryo kryo, final Class type, final FieldSerializerConfig config) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (type.isPrimitive()) {
            throw new IllegalArgumentException("type cannot be a primitive class: " + type);
        }
        if (config == null) {
            throw new IllegalArgumentException("config cannot be null.");
        }
        this.kryo = kryo;
        this.type = type;
        this.config = config;
        final Generics generics = kryo.getGenerics();
        this.genericsHierarchy = generics.buildHierarchy(type);
        (this.cachedFields = new CachedFields(this)).rebuild();
    }
    
    protected void initializeCachedFields() {
    }
    
    public FieldSerializerConfig getFieldSerializerConfig() {
        return this.config;
    }
    
    public void updateFields() {
        if (Log.TRACE) {
            Log.trace("kryo", "Update fields: " + Util.className(this.type));
        }
        this.cachedFields.rebuild();
    }
    
    @Override
    public void write(final Kryo kryo, final Output output, final T object) {
        final int pop = this.pushTypeVariables();
        final CachedField[] fields = this.cachedFields.fields;
        for (int i = 0, n = fields.length; i < n; ++i) {
            if (Log.TRACE) {
                this.log("Write", fields[i], output.position());
            }
            try {
                fields[i].write(output, object);
            }
            catch (final KryoException e) {
                throw e;
            }
            catch (final OutOfMemoryError | Exception e2) {
                throw new KryoException("Error writing " + fields[i] + " at position " + output.position(), e2);
            }
        }
        this.popTypeVariables(pop);
    }
    
    @Override
    public T read(final Kryo kryo, final Input input, final Class<? extends T> type) {
        final int pop = this.pushTypeVariables();
        final T object = this.create(kryo, input, type);
        kryo.reference(object);
        final CachedField[] fields = this.cachedFields.fields;
        for (int i = 0, n = fields.length; i < n; ++i) {
            if (Log.TRACE) {
                this.log("Read", fields[i], input.position());
            }
            try {
                fields[i].read(input, object);
            }
            catch (final KryoException e) {
                throw e;
            }
            catch (final OutOfMemoryError | Exception e2) {
                throw new KryoException("Error reading " + fields[i] + " at position " + input.position(), e2);
            }
        }
        this.popTypeVariables(pop);
        return object;
    }
    
    protected int pushTypeVariables() {
        final Generics.GenericType[] genericTypes = this.kryo.getGenerics().nextGenericTypes();
        if (genericTypes == null) {
            return 0;
        }
        final int pop = this.kryo.getGenerics().pushTypeVariables(this.genericsHierarchy, genericTypes);
        if (Log.TRACE && pop > 0) {
            Log.trace("kryo", "Generics: " + this.kryo.getGenerics());
        }
        return pop;
    }
    
    protected void popTypeVariables(final int pop) {
        final Generics generics = this.kryo.getGenerics();
        if (pop > 0) {
            generics.popTypeVariables(pop);
        }
        generics.popGenericType();
    }
    
    protected T create(final Kryo kryo, final Input input, final Class<? extends T> type) {
        return kryo.newInstance((Class<T>)type);
    }
    
    protected void log(final String prefix, final CachedField cachedField, final int position) {
        String fieldClassName;
        if (cachedField instanceof ReflectField) {
            final ReflectField reflectField = (ReflectField)cachedField;
            Class fieldClass = reflectField.resolveFieldClass();
            if (fieldClass == null) {
                fieldClass = cachedField.field.getType();
            }
            fieldClassName = Util.simpleName(fieldClass, reflectField.genericType);
        }
        else if (cachedField.valueClass != null) {
            fieldClassName = cachedField.valueClass.getSimpleName();
        }
        else {
            fieldClassName = cachedField.field.getType().getSimpleName();
        }
        Log.trace("kryo", prefix + " field " + fieldClassName + ": " + cachedField.name + " (" + Util.className(cachedField.field.getDeclaringClass()) + ')' + Util.pos(position));
    }
    
    public CachedField getField(final String fieldName) {
        for (final CachedField cachedField : this.cachedFields.fields) {
            if (cachedField.name.equals(fieldName)) {
                return cachedField;
            }
        }
        throw new IllegalArgumentException("Field \"" + fieldName + "\" not found on class: " + this.type.getName());
    }
    
    public void removeField(final String fieldName) {
        this.cachedFields.removeField(fieldName);
    }
    
    public void removeField(final CachedField field) {
        this.cachedFields.removeField(field);
    }
    
    public CachedField[] getFields() {
        return this.cachedFields.fields;
    }
    
    public CachedField[] getCopyFields() {
        return this.cachedFields.copyFields;
    }
    
    public Class getType() {
        return this.type;
    }
    
    public Kryo getKryo() {
        return this.kryo;
    }
    
    protected T createCopy(final Kryo kryo, final T original) {
        return kryo.newInstance(original.getClass());
    }
    
    @Override
    public T copy(final Kryo kryo, final T original) {
        final T copy = this.createCopy(kryo, original);
        kryo.reference(copy);
        for (int i = 0, n = this.cachedFields.copyFields.length; i < n; ++i) {
            this.cachedFields.copyFields[i].copy(original, copy);
        }
        return copy;
    }
    
    public abstract static class CachedField
    {
        final Field field;
        String name;
        Class valueClass;
        Serializer serializer;
        boolean canBeNull;
        boolean varEncoding;
        boolean optimizePositive;
        boolean reuseSerializer;
        FieldAccess access;
        int accessIndex;
        long offset;
        int tag;
        
        public CachedField(final Field field) {
            this.varEncoding = true;
            this.reuseSerializer = true;
            this.accessIndex = -1;
            this.field = field;
        }
        
        public void setValueClass(final Class valueClass) {
            this.valueClass = valueClass;
        }
        
        public Class getValueClass() {
            return this.valueClass;
        }
        
        public void setValueClass(final Class valueClass, final Serializer serializer) {
            this.valueClass = valueClass;
            this.serializer = serializer;
        }
        
        public void setSerializer(final Serializer serializer) {
            this.serializer = serializer;
        }
        
        public Serializer getSerializer() {
            return this.serializer;
        }
        
        public void setCanBeNull(final boolean canBeNull) {
            this.canBeNull = canBeNull;
        }
        
        public boolean getCanBeNull() {
            return this.canBeNull;
        }
        
        public void setVariableLengthEncoding(final boolean varEncoding) {
            this.varEncoding = varEncoding;
        }
        
        public boolean getVariableLengthEncoding() {
            return this.varEncoding;
        }
        
        public void setOptimizePositive(final boolean optimizePositive) {
            this.optimizePositive = optimizePositive;
        }
        
        public boolean getOptimizePositive() {
            return this.optimizePositive;
        }
        
        void setReuseSerializer(final boolean reuseSerializer) {
            this.reuseSerializer = reuseSerializer;
        }
        
        boolean getReuseSerializer() {
            return this.reuseSerializer;
        }
        
        public String getName() {
            return this.name;
        }
        
        public Field getField() {
            return this.field;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        public abstract void write(final Output p0, final Object p1);
        
        public abstract void read(final Input p0, final Object p1);
        
        public abstract void copy(final Object p0, final Object p1);
    }
    
    public static class FieldSerializerConfig implements Cloneable
    {
        boolean fieldsCanBeNull;
        boolean setFieldsAsAccessible;
        boolean ignoreSyntheticFields;
        boolean fixedFieldTypes;
        boolean copyTransient;
        boolean serializeTransient;
        boolean varEncoding;
        boolean extendedFieldNames;
        
        public FieldSerializerConfig() {
            this.fieldsCanBeNull = true;
            this.setFieldsAsAccessible = true;
            this.ignoreSyntheticFields = true;
            this.copyTransient = true;
            this.varEncoding = true;
        }
        
        public FieldSerializerConfig clone() {
            try {
                return (FieldSerializerConfig)super.clone();
            }
            catch (final CloneNotSupportedException ex) {
                throw new KryoException(ex);
            }
        }
        
        public void setFieldsCanBeNull(final boolean fieldsCanBeNull) {
            this.fieldsCanBeNull = fieldsCanBeNull;
            if (Log.TRACE) {
                Log.trace("kryo", "FieldSerializerConfig fieldsCanBeNull: " + fieldsCanBeNull);
            }
        }
        
        public boolean getFieldsCanBeNull() {
            return this.fieldsCanBeNull;
        }
        
        public void setFieldsAsAccessible(final boolean setFieldsAsAccessible) {
            this.setFieldsAsAccessible = setFieldsAsAccessible;
            if (Log.TRACE) {
                Log.trace("kryo", "FieldSerializerConfig setFieldsAsAccessible: " + setFieldsAsAccessible);
            }
        }
        
        public boolean getSetFieldsAsAccessible() {
            return this.setFieldsAsAccessible;
        }
        
        public void setIgnoreSyntheticFields(final boolean ignoreSyntheticFields) {
            this.ignoreSyntheticFields = ignoreSyntheticFields;
            if (Log.TRACE) {
                Log.trace("kryo", "FieldSerializerConfig ignoreSyntheticFields: " + ignoreSyntheticFields);
            }
        }
        
        public boolean getIgnoreSyntheticFields() {
            return this.ignoreSyntheticFields;
        }
        
        public void setFixedFieldTypes(final boolean fixedFieldTypes) {
            this.fixedFieldTypes = fixedFieldTypes;
            if (Log.TRACE) {
                Log.trace("kryo", "FieldSerializerConfig fixedFieldTypes: " + fixedFieldTypes);
            }
        }
        
        public boolean getFixedFieldTypes() {
            return this.fixedFieldTypes;
        }
        
        public void setCopyTransient(final boolean copyTransient) {
            this.copyTransient = copyTransient;
            if (Log.TRACE) {
                Log.trace("kryo", "FieldSerializerConfig copyTransient: " + copyTransient);
            }
        }
        
        public boolean getCopyTransient() {
            return this.copyTransient;
        }
        
        public void setSerializeTransient(final boolean serializeTransient) {
            this.serializeTransient = serializeTransient;
            if (Log.TRACE) {
                Log.trace("kryo", "FieldSerializerConfig serializeTransient: " + serializeTransient);
            }
        }
        
        public boolean getSerializeTransient() {
            return this.serializeTransient;
        }
        
        public void setVariableLengthEncoding(final boolean varEncoding) {
            this.varEncoding = varEncoding;
            if (Log.TRACE) {
                Log.trace("kryo", "FieldSerializerConfig variable length encoding: " + varEncoding);
            }
        }
        
        public boolean getVariableLengthEncoding() {
            return this.varEncoding;
        }
        
        public void setExtendedFieldNames(final boolean extendedFieldNames) {
            this.extendedFieldNames = extendedFieldNames;
            if (Log.TRACE) {
                Log.trace("kryo", "FieldSerializerConfig extendedFieldNames: " + extendedFieldNames);
            }
        }
        
        public boolean getExtendedFieldNames() {
            return this.extendedFieldNames;
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface NotNull {
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface Bind {
        Class valueClass() default Object.class;
        
        Class<? extends Serializer> serializer() default Serializer.class;
        
        Class<? extends SerializerFactory> serializerFactory() default SerializerFactory.class;
        
        boolean canBeNull() default true;
        
        boolean variableLengthEncoding() default true;
        
        boolean optimizePositive() default false;
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface Optional {
        String value();
    }
}
