// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.lang.reflect.Type;

public class TypeInfo<T>
{
    private final Type type;
    private final Class<T> typeClass;
    private final Type[] typeArguments;
    
    private TypeInfo(final Type type, final Class<T> typeClass, final Type[] typeArguments) {
        Preconditions.notNull(type, "type");
        this.type = type;
        this.typeClass = typeClass;
        this.typeArguments = typeArguments;
    }
    
    public Type getType() {
        return this.type;
    }
    
    @Nullable
    public Class<T> getTypeClass() {
        return this.typeClass;
    }
    
    @Nullable
    public Type[] getTypeArguments() {
        return this.typeArguments;
    }
    
    public ReflectField<?>[] getDeclaredFields() throws ReflectiveOperationException {
        if (this.typeClass == null) {
            throw new TypeWithoutClassException("cannot read fields of type without class: " + this.type);
        }
        Field[] declaredFields;
        try {
            declaredFields = this.typeClass.getDeclaredFields();
        }
        catch (final Throwable t) {
            throw new ReflectiveOperationException(t);
        }
        final ReflectField<?>[] output = new ReflectField[declaredFields.length];
        for (int i = 0; i < declaredFields.length; ++i) {
            output[i] = ReflectField.wrap(declaredFields[i]);
        }
        return output;
    }
    
    public T newInstance() throws ReflectiveOperationException {
        if (this.typeClass == null) {
            throw new TypeWithoutClassException("cannot create instance of type without class: " + this.type);
        }
        try {
            final Constructor<T> constructor = this.typeClass.getDeclaredConstructor((Class<?>[])new Class[0]);
            constructor.setAccessible(true);
            return constructor.newInstance(new Object[0]);
        }
        catch (final ReflectiveOperationException e) {
            throw e;
        }
        catch (final Throwable t) {
            throw new ReflectiveOperationException(t);
        }
    }
    
    @Override
    public String toString() {
        return this.type.toString();
    }
    
    public static TypeInfo<?> of(final ReflectField<?> reflectField) throws ReflectiveOperationException {
        Preconditions.notNull(reflectField, "reflectField");
        return of(reflectField.getRawField());
    }
    
    public static TypeInfo<?> of(final Field field) throws ReflectiveOperationException {
        Preconditions.notNull(field, "field");
        Type genericType;
        try {
            genericType = field.getGenericType();
        }
        catch (final Throwable t) {
            throw new ReflectiveOperationException(t);
        }
        return of(genericType);
    }
    
    public static <T> TypeInfo<T> of(final Class<T> typeClass) {
        return new TypeInfo<T>(typeClass, typeClass, null);
    }
    
    public static TypeInfo<?> of(final Type type) throws ReflectiveOperationException {
        Type[] typeArguments;
        try {
            if (type instanceof ParameterizedType) {
                typeArguments = ((ParameterizedType)type).getActualTypeArguments();
            }
            else {
                typeArguments = null;
            }
        }
        catch (final Throwable t) {
            throw new ReflectiveOperationException(t);
        }
        return new TypeInfo<Object>(type, ReflectUtils.getClassFromType(type), typeArguments);
    }
}
