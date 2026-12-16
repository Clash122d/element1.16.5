// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;

public class ClassJavaType extends AbstractClassJavaType<Class>
{
    public static final ClassJavaType INSTANCE;
    
    public ClassJavaType() {
        super(Class.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Class value) {
        return value.getName();
    }
    
    @Override
    public Class fromString(final CharSequence string) {
        if (string == null) {
            return null;
        }
        try {
            return ReflectHelper.classForName(string.toString());
        }
        catch (final ClassNotFoundException e) {
            throw new HibernateException("Unable to locate named class " + string);
        }
    }
    
    @Override
    public <X> X unwrap(final Class value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Class.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)this.toString(value);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Class wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Class) {
            return (Class)value;
        }
        if (value instanceof CharSequence) {
            return this.fromString((CharSequence)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new ClassJavaType();
    }
}
