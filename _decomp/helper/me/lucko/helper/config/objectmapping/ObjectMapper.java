// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping;

import java.util.Iterator;
import me.lucko.helper.config.commented.CommentedConfigurationNode;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;
import me.lucko.helper.config.ConfigurationNode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Field;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Map;
import com.google.common.reflect.Invokable;
import com.google.common.reflect.TypeToken;

public class ObjectMapper<T>
{
    private final TypeToken<T> type;
    private final Class<? super T> clazz;
    private final Invokable<T, T> constructor;
    private final Map<String, FieldData> cachedFields;
    
    public static <T> ObjectMapper<T> forClass(final Class<T> clazz) throws ObjectMappingException {
        return DefaultObjectMapperFactory.getInstance().getMapper(clazz);
    }
    
    public static <T> ObjectMapper<T> forType(final TypeToken<T> type) throws ObjectMappingException {
        return DefaultObjectMapperFactory.getInstance().getMapper(type);
    }
    
    public static <T> BoundInstance forObject(final T obj) throws ObjectMappingException {
        return forClass(Objects.requireNonNull(obj).getClass()).bind(obj);
    }
    
    public static <T> BoundInstance forObject(final TypeToken<T> type, final T obj) throws ObjectMappingException {
        return forType(Objects.requireNonNull(type)).bind(obj);
    }
    
    @Deprecated
    protected ObjectMapper(final Class<T> type) throws ObjectMappingException {
        this(TypeToken.of((Class)type));
    }
    
    @Deprecated
    protected boolean isLegacy() {
        if (this.getClass().getPackage() != ObjectMapper.class.getPackage()) {
            try {
                this.getClass().getDeclaredMethod("collectFields", Map.class, Class.class);
                return true;
            }
            catch (final NoSuchMethodException ex) {}
        }
        return false;
    }
    
    protected ObjectMapper(final TypeToken<T> type) throws ObjectMappingException {
        this.cachedFields = new LinkedHashMap<String, FieldData>();
        this.type = type;
        this.clazz = type.getRawType();
        if (this.clazz.isInterface()) {
            throw new ObjectMappingException("ObjectMapper can only work with concrete types");
        }
        Invokable<T, T> constructor = null;
        try {
            constructor = (Invokable<T, T>)type.constructor((Constructor)type.getRawType().getDeclaredConstructor((Class[])new Class[0]));
            constructor.setAccessible(true);
        }
        catch (final NoSuchMethodException ex) {}
        this.constructor = constructor;
        TypeToken<? super T> collectType = type;
        Class<? super T> collectClass = type.getRawType();
        final boolean legacy = this.isLegacy();
        while (true) {
            if (legacy) {
                this.collectFields(this.cachedFields, collectClass);
            }
            else {
                this.collectFields(this.cachedFields, collectType);
            }
            collectClass = collectClass.getSuperclass();
            if (collectClass.equals(Object.class)) {
                break;
            }
            collectType = (TypeToken<? super T>)collectType.getSupertype((Class)collectClass);
        }
    }
    
    @Deprecated
    protected void collectFields(final Map<String, FieldData> cachedFields, final Class<? super T> clazz) throws ObjectMappingException {
    }
    
    protected void collectFields(final Map<String, FieldData> cachedFields, final TypeToken<? super T> clazz) throws ObjectMappingException {
        for (final Field field : clazz.getRawType().getDeclaredFields()) {
            if (field.isAnnotationPresent(Setting.class)) {
                final Setting setting = field.getAnnotation(Setting.class);
                String path = setting.value();
                if (path.isEmpty()) {
                    path = field.getName();
                }
                final TypeToken<?> fieldType = (TypeToken<?>)clazz.resolveType(field.getGenericType());
                final FieldData data = new FieldData(field, setting.comment(), fieldType);
                field.setAccessible(true);
                if (!cachedFields.containsKey(path)) {
                    cachedFields.put(path, data);
                }
            }
        }
    }
    
    protected T constructObject() throws ObjectMappingException {
        if (this.constructor == null) {
            throw new ObjectMappingException("No zero-arg constructor is available for class " + this.type + " but is required to construct new instances!");
        }
        try {
            return (T)this.constructor.invoke((Object)null, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new ObjectMappingException("Unable to create instance of target class " + this.type, e);
        }
    }
    
    public boolean canCreateInstances() {
        return this.constructor != null;
    }
    
    public BoundInstance bind(final T instance) {
        return new BoundInstance(instance);
    }
    
    public BoundInstance bindToNew() throws ObjectMappingException {
        return new BoundInstance(this.constructObject());
    }
    
    @Deprecated
    public Class<T> getMappedType() {
        return (Class<T>)this.clazz;
    }
    
    public TypeToken<T> getType() {
        return this.type;
    }
    
    protected static class FieldData
    {
        private final Field field;
        private final TypeToken<?> fieldType;
        private final String comment;
        
        public FieldData(final Field field, final String comment) throws ObjectMappingException {
            this(field, comment, (TypeToken<?>)TypeToken.of(field.getGenericType()));
        }
        
        public FieldData(final Field field, final String comment, final TypeToken<?> resolvedFieldType) {
            this.field = field;
            this.comment = comment;
            this.fieldType = resolvedFieldType;
        }
        
        public void deserializeFrom(final Object instance, final ConfigurationNode node) throws ObjectMappingException {
            final TypeSerializer<?> serial = node.getOptions().getSerializers().get(this.fieldType);
            if (serial == null) {
                throw new ObjectMappingException("No TypeSerializer found for field " + this.field.getName() + " of type " + this.fieldType);
            }
            final Object newVal = node.isVirtual() ? null : serial.deserialize(this.fieldType, node);
            try {
                if (newVal == null) {
                    final Object existingVal = this.field.get(instance);
                    if (existingVal != null) {
                        this.serializeTo(instance, node);
                    }
                }
                else {
                    this.field.set(instance, newVal);
                }
            }
            catch (final IllegalAccessException e) {
                throw new ObjectMappingException("Unable to deserialize field " + this.field.getName(), e);
            }
        }
        
        public void serializeTo(final Object instance, final ConfigurationNode node) throws ObjectMappingException {
            try {
                final Object fieldVal = this.field.get(instance);
                if (fieldVal == null) {
                    node.setValue(null);
                }
                else {
                    final TypeSerializer serial = node.getOptions().getSerializers().get(this.fieldType);
                    if (serial == null) {
                        throw new ObjectMappingException("No TypeSerializer found for field " + this.field.getName() + " of type " + this.fieldType);
                    }
                    serial.serialize(this.fieldType, fieldVal, node);
                }
                if (node instanceof CommentedConfigurationNode && this.comment != null && !this.comment.isEmpty()) {
                    final CommentedConfigurationNode commentNode = (CommentedConfigurationNode)node;
                    if (!commentNode.getComment().isPresent()) {
                        commentNode.setComment(this.comment);
                    }
                }
            }
            catch (final IllegalAccessException e) {
                throw new ObjectMappingException("Unable to serialize field " + this.field.getName(), e);
            }
        }
    }
    
    public class BoundInstance
    {
        private final T boundInstance;
        
        protected BoundInstance(final T boundInstance) {
            this.boundInstance = boundInstance;
        }
        
        public T populate(final ConfigurationNode source) throws ObjectMappingException {
            for (final Map.Entry<String, FieldData> ent : ObjectMapper.this.cachedFields.entrySet()) {
                final ConfigurationNode node = source.getNode(ent.getKey());
                ent.getValue().deserializeFrom(this.boundInstance, node);
            }
            return this.boundInstance;
        }
        
        public void serialize(final ConfigurationNode target) throws ObjectMappingException {
            for (final Map.Entry<String, FieldData> ent : ObjectMapper.this.cachedFields.entrySet()) {
                final ConfigurationNode node = target.getNode(ent.getKey());
                ent.getValue().serializeTo(this.boundInstance, node);
            }
        }
        
        public T getInstance() {
            return this.boundInstance;
        }
    }
}
