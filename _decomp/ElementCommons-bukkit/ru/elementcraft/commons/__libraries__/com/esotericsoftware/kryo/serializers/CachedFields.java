// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.SerializerFactory;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.reflectasm.FieldAccess;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Generics;
import java.security.AccessControlException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import java.util.Arrays;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;

class CachedFields implements Comparator<FieldSerializer.CachedField>
{
    static final FieldSerializer.CachedField[] emptyCachedFields;
    private final FieldSerializer serializer;
    FieldSerializer.CachedField[] fields;
    FieldSerializer.CachedField[] copyFields;
    private final ArrayList<Field> removedFields;
    private Object access;
    
    public CachedFields(final FieldSerializer serializer) {
        this.fields = new FieldSerializer.CachedField[0];
        this.copyFields = new FieldSerializer.CachedField[0];
        this.removedFields = new ArrayList<Field>();
        this.serializer = serializer;
    }
    
    public void rebuild() {
        if (this.serializer.type.isInterface()) {
            this.fields = CachedFields.emptyCachedFields;
            this.copyFields = CachedFields.emptyCachedFields;
            this.serializer.initializeCachedFields();
            return;
        }
        final ArrayList<FieldSerializer.CachedField> newFields = new ArrayList<FieldSerializer.CachedField>();
        final ArrayList<FieldSerializer.CachedField> newCopyFields = new ArrayList<FieldSerializer.CachedField>();
        final boolean asm = !Util.unsafe && !Util.isAndroid && Modifier.isPublic(this.serializer.type.getModifiers());
        for (Class nextClass = this.serializer.type; nextClass != Object.class; nextClass = nextClass.getSuperclass()) {
            for (final Field field : nextClass.getDeclaredFields()) {
                this.addField(field, asm, newFields, newCopyFields);
            }
        }
        if (this.fields.length != newFields.size()) {
            this.fields = new FieldSerializer.CachedField[newFields.size()];
        }
        newFields.toArray(this.fields);
        Arrays.sort(this.fields, this);
        if (this.copyFields.length != newCopyFields.size()) {
            this.copyFields = new FieldSerializer.CachedField[newCopyFields.size()];
        }
        newCopyFields.toArray(this.copyFields);
        Arrays.sort(this.copyFields, this);
        this.serializer.initializeCachedFields();
    }
    
    private void addField(final Field field, final boolean asm, final ArrayList<FieldSerializer.CachedField> fields, final ArrayList<FieldSerializer.CachedField> copyFields) {
        final int modifiers = field.getModifiers();
        if (Modifier.isStatic(modifiers)) {
            return;
        }
        final FieldSerializer.FieldSerializerConfig config = this.serializer.config;
        if (field.isSynthetic() && config.ignoreSyntheticFields) {
            return;
        }
        if (!field.isAccessible()) {
            if (!config.setFieldsAsAccessible) {
                return;
            }
            try {
                field.setAccessible(true);
            }
            catch (final AccessControlException ex) {
                if (Log.DEBUG) {
                    Log.debug("kryo", "Unable to set field as accessible: " + field);
                }
                return;
            }
        }
        final FieldSerializer.Optional optional = field.getAnnotation(FieldSerializer.Optional.class);
        if (optional != null && !this.serializer.kryo.getContext().containsKey(optional.value())) {
            return;
        }
        if (this.removedFields.contains(field)) {
            return;
        }
        final boolean isTransient = Modifier.isTransient(modifiers);
        if (isTransient && !config.serializeTransient && !config.copyTransient) {
            return;
        }
        final Class declaringClass = field.getDeclaringClass();
        final Generics.GenericType genericType = new Generics.GenericType(declaringClass, this.serializer.type, field.getGenericType());
        final Class fieldClass = (genericType.getType() instanceof Class) ? ((Class)genericType.getType()) : field.getType();
        int accessIndex = -1;
        if (asm && !Modifier.isFinal(modifiers) && Modifier.isPublic(modifiers) && Modifier.isPublic(fieldClass.getModifiers())) {
            try {
                if (this.access == null) {
                    this.access = FieldAccess.get(this.serializer.type);
                }
                accessIndex = ((FieldAccess)this.access).getIndex(field);
            }
            catch (final RuntimeException | LinkageError ex2) {
                if (Log.DEBUG) {
                    Log.debug("kryo", "Unable to use ReflectASM.", ex2);
                }
            }
        }
        FieldSerializer.CachedField cachedField;
        if (Util.unsafe) {
            cachedField = this.newUnsafeField(field, fieldClass, genericType);
        }
        else if (accessIndex != -1) {
            cachedField = this.newAsmField(field, fieldClass, genericType);
            cachedField.access = (FieldAccess)this.access;
            cachedField.accessIndex = accessIndex;
        }
        else {
            cachedField = this.newReflectField(field, fieldClass, genericType);
        }
        cachedField.varEncoding = config.varEncoding;
        if (config.extendedFieldNames) {
            cachedField.name = declaringClass.getSimpleName() + "." + field.getName();
        }
        else {
            cachedField.name = field.getName();
        }
        if (cachedField instanceof ReflectField) {
            cachedField.canBeNull = (config.fieldsCanBeNull && !field.isAnnotationPresent(FieldSerializer.NotNull.class));
            if (this.serializer.kryo.isFinal(fieldClass) || config.fixedFieldTypes) {
                cachedField.valueClass = fieldClass;
            }
            if (Log.TRACE) {
                Log.trace("kryo", "Cached " + fieldClass.getSimpleName() + " field: " + field.getName() + " (" + Util.className(declaringClass) + ")");
            }
        }
        else {
            cachedField.canBeNull = (fieldClass == String.class && config.fieldsCanBeNull);
            cachedField.valueClass = fieldClass;
            if (Log.TRACE) {
                Log.trace("kryo", "Cached " + fieldClass.getSimpleName() + " field: " + field.getName() + " (" + Util.className(declaringClass) + ")");
            }
        }
        this.applyAnnotations(cachedField);
        if (isTransient) {
            if (config.serializeTransient) {
                fields.add(cachedField);
            }
            if (config.copyTransient) {
                copyFields.add(cachedField);
            }
        }
        else {
            fields.add(cachedField);
            copyFields.add(cachedField);
        }
    }
    
    private FieldSerializer.CachedField newUnsafeField(final Field field, final Class fieldClass, final Generics.GenericType genericType) {
        if (fieldClass.isPrimitive()) {
            if (fieldClass == Integer.TYPE) {
                return new UnsafeField.IntUnsafeField(field);
            }
            if (fieldClass == Float.TYPE) {
                return new UnsafeField.FloatUnsafeField(field);
            }
            if (fieldClass == Boolean.TYPE) {
                return new UnsafeField.BooleanUnsafeField(field);
            }
            if (fieldClass == Long.TYPE) {
                return new UnsafeField.LongUnsafeField(field);
            }
            if (fieldClass == Double.TYPE) {
                return new UnsafeField.DoubleUnsafeField(field);
            }
            if (fieldClass == Short.TYPE) {
                return new UnsafeField.ShortUnsafeField(field);
            }
            if (fieldClass == Character.TYPE) {
                return new UnsafeField.CharUnsafeField(field);
            }
            if (fieldClass == Byte.TYPE) {
                return new UnsafeField.ByteUnsafeField(field);
            }
        }
        if (fieldClass == String.class && (!this.serializer.kryo.getReferences() || !this.serializer.kryo.getReferenceResolver().useReferences(String.class))) {
            return new UnsafeField.StringUnsafeField(field);
        }
        return new UnsafeField(field, this.serializer, genericType);
    }
    
    private FieldSerializer.CachedField newAsmField(final Field field, final Class fieldClass, final Generics.GenericType genericType) {
        if (fieldClass.isPrimitive()) {
            if (fieldClass == Integer.TYPE) {
                return new AsmField.IntAsmField(field);
            }
            if (fieldClass == Float.TYPE) {
                return new AsmField.FloatAsmField(field);
            }
            if (fieldClass == Boolean.TYPE) {
                return new AsmField.BooleanAsmField(field);
            }
            if (fieldClass == Long.TYPE) {
                return new AsmField.LongAsmField(field);
            }
            if (fieldClass == Double.TYPE) {
                return new AsmField.DoubleAsmField(field);
            }
            if (fieldClass == Short.TYPE) {
                return new AsmField.ShortAsmField(field);
            }
            if (fieldClass == Character.TYPE) {
                return new AsmField.CharAsmField(field);
            }
            if (fieldClass == Byte.TYPE) {
                return new AsmField.ByteAsmField(field);
            }
        }
        if (fieldClass == String.class && (!this.serializer.kryo.getReferences() || !this.serializer.kryo.getReferenceResolver().useReferences(String.class))) {
            return new AsmField.StringAsmField(field);
        }
        return new AsmField(field, this.serializer, genericType);
    }
    
    private FieldSerializer.CachedField newReflectField(final Field field, final Class fieldClass, final Generics.GenericType genericType) {
        if (fieldClass.isPrimitive()) {
            if (fieldClass == Integer.TYPE) {
                return new ReflectField.IntReflectField(field);
            }
            if (fieldClass == Float.TYPE) {
                return new ReflectField.FloatReflectField(field);
            }
            if (fieldClass == Boolean.TYPE) {
                return new ReflectField.BooleanReflectField(field);
            }
            if (fieldClass == Long.TYPE) {
                return new ReflectField.LongReflectField(field);
            }
            if (fieldClass == Double.TYPE) {
                return new ReflectField.DoubleReflectField(field);
            }
            if (fieldClass == Short.TYPE) {
                return new ReflectField.ShortReflectField(field);
            }
            if (fieldClass == Character.TYPE) {
                return new ReflectField.CharReflectField(field);
            }
            if (fieldClass == Byte.TYPE) {
                return new ReflectField.ByteReflectField(field);
            }
        }
        return new ReflectField(field, this.serializer, genericType);
    }
    
    @Override
    public int compare(final FieldSerializer.CachedField o1, final FieldSerializer.CachedField o2) {
        return o1.name.compareTo(o2.name);
    }
    
    public void removeField(final String fieldName) {
        boolean found = false;
        for (int i = 0; i < this.fields.length; ++i) {
            final FieldSerializer.CachedField cachedField = this.fields[i];
            if (cachedField.name.equals(fieldName)) {
                final FieldSerializer.CachedField[] newFields = new FieldSerializer.CachedField[this.fields.length - 1];
                System.arraycopy(this.fields, 0, newFields, 0, i);
                System.arraycopy(this.fields, i + 1, newFields, i, newFields.length - i);
                this.fields = newFields;
                this.removedFields.add(cachedField.field);
                found = true;
                break;
            }
        }
        for (int i = 0; i < this.copyFields.length; ++i) {
            final FieldSerializer.CachedField cachedField = this.copyFields[i];
            if (cachedField.name.equals(fieldName)) {
                final FieldSerializer.CachedField[] newFields = new FieldSerializer.CachedField[this.copyFields.length - 1];
                System.arraycopy(this.copyFields, 0, newFields, 0, i);
                System.arraycopy(this.copyFields, i + 1, newFields, i, newFields.length - i);
                this.copyFields = newFields;
                this.removedFields.add(cachedField.field);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new IllegalArgumentException("Field \"" + fieldName + "\" not found on class: " + this.serializer.type.getName());
        }
    }
    
    public void removeField(final FieldSerializer.CachedField removeField) {
        boolean found = false;
        for (int i = 0; i < this.fields.length; ++i) {
            final FieldSerializer.CachedField cachedField = this.fields[i];
            if (cachedField == removeField) {
                final FieldSerializer.CachedField[] newFields = new FieldSerializer.CachedField[this.fields.length - 1];
                System.arraycopy(this.fields, 0, newFields, 0, i);
                System.arraycopy(this.fields, i + 1, newFields, i, newFields.length - i);
                this.fields = newFields;
                this.removedFields.add(cachedField.field);
                found = true;
                break;
            }
        }
        for (int i = 0; i < this.copyFields.length; ++i) {
            final FieldSerializer.CachedField cachedField = this.copyFields[i];
            if (cachedField == removeField) {
                final FieldSerializer.CachedField[] newFields = new FieldSerializer.CachedField[this.copyFields.length - 1];
                System.arraycopy(this.copyFields, 0, newFields, 0, i);
                System.arraycopy(this.copyFields, i + 1, newFields, i, newFields.length - i);
                this.copyFields = newFields;
                this.removedFields.add(cachedField.field);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new IllegalArgumentException("Field \"" + removeField + "\" not found on class: " + this.serializer.type.getName());
        }
    }
    
    private void applyAnnotations(final FieldSerializer.CachedField cachedField) {
        final Field field = cachedField.field;
        if (field.isAnnotationPresent(FieldSerializer.Bind.class)) {
            if (cachedField.serializer != null) {
                throw new KryoException("@Bind applied to a field that already has a serializer: " + cachedField.field.getDeclaringClass().getName() + "." + cachedField.field.getName());
            }
            final FieldSerializer.Bind annotation = field.getAnnotation(FieldSerializer.Bind.class);
            Class valueClass = annotation.valueClass();
            if (valueClass == Object.class) {
                valueClass = null;
            }
            if (valueClass != null) {
                cachedField.setValueClass(valueClass);
            }
            final Serializer serializer = this.newSerializer(valueClass, annotation.serializer(), annotation.serializerFactory());
            if (serializer != null) {
                cachedField.setSerializer(serializer);
            }
            cachedField.setCanBeNull(annotation.canBeNull());
            cachedField.setVariableLengthEncoding(annotation.variableLengthEncoding());
            cachedField.setOptimizePositive(annotation.optimizePositive());
        }
        if (field.isAnnotationPresent(CollectionSerializer.BindCollection.class)) {
            if (cachedField.serializer != null) {
                throw new KryoException("@BindCollection applied to a field that already has a serializer: " + cachedField.field.getDeclaringClass().getName() + "." + cachedField.field.getName());
            }
            if (!Collection.class.isAssignableFrom(field.getType())) {
                throw new KryoException("@BindCollection can only be used with a field implementing Collection: " + Util.className(field.getType()));
            }
            final CollectionSerializer.BindCollection annotation2 = field.getAnnotation(CollectionSerializer.BindCollection.class);
            Class elementClass = annotation2.elementClass();
            if (elementClass == Object.class) {
                elementClass = null;
            }
            final Serializer elementSerializer = this.newSerializer(elementClass, annotation2.elementSerializer(), annotation2.elementSerializerFactory());
            final CollectionSerializer serializer2 = new CollectionSerializer();
            serializer2.setElementsCanBeNull(annotation2.elementsCanBeNull());
            if (elementClass != null) {
                serializer2.setElementClass(elementClass);
            }
            if (elementSerializer != null) {
                serializer2.setElementSerializer(elementSerializer);
            }
            cachedField.setSerializer(serializer2);
        }
        if (field.isAnnotationPresent(MapSerializer.BindMap.class)) {
            if (cachedField.serializer != null) {
                throw new KryoException("@BindMap applied to a field that already has a serializer: " + cachedField.field.getDeclaringClass().getName() + "." + cachedField.field.getName());
            }
            if (!Map.class.isAssignableFrom(field.getType())) {
                throw new KryoException("@BindMap can only be used with a field implementing Map: " + Util.className(field.getType()));
            }
            final MapSerializer.BindMap annotation3 = field.getAnnotation(MapSerializer.BindMap.class);
            Class valueClass = annotation3.valueClass();
            if (valueClass == Object.class) {
                valueClass = null;
            }
            final Serializer valueSerializer = this.newSerializer(valueClass, annotation3.valueSerializer(), annotation3.valueSerializerFactory());
            Class keyClass = annotation3.keyClass();
            if (keyClass == Object.class) {
                keyClass = null;
            }
            final Serializer keySerializer = this.newSerializer(keyClass, annotation3.keySerializer(), annotation3.keySerializerFactory());
            final MapSerializer serializer3 = new MapSerializer();
            serializer3.setKeysCanBeNull(annotation3.keysCanBeNull());
            serializer3.setValuesCanBeNull(annotation3.valuesCanBeNull());
            if (keyClass != null) {
                serializer3.setKeyClass(keyClass);
            }
            if (keySerializer != null) {
                serializer3.setKeySerializer(keySerializer);
            }
            if (valueClass != null) {
                serializer3.setValueClass(valueClass);
            }
            if (valueSerializer != null) {
                serializer3.setValueSerializer(valueSerializer);
            }
            cachedField.setSerializer(serializer3);
        }
    }
    
    private Serializer newSerializer(final Class valueClass, Class serializerClass, Class factoryClass) {
        if (serializerClass == Serializer.class) {
            serializerClass = null;
        }
        if (factoryClass == SerializerFactory.class) {
            factoryClass = null;
        }
        if (factoryClass == null && serializerClass != null) {
            factoryClass = SerializerFactory.ReflectionSerializerFactory.class;
        }
        if (factoryClass == null) {
            return null;
        }
        return Util.newFactory((Class<SerializerFactory>)factoryClass, serializerClass).newSerializer(this.serializer.kryo, valueClass);
    }
    
    static {
        emptyCachedFields = new FieldSerializer.CachedField[0];
    }
}
