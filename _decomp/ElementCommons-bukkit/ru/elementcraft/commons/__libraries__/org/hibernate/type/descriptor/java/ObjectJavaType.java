// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;

public class ObjectJavaType extends AbstractClassJavaType<Object>
{
    public static final ObjectJavaType INSTANCE;
    
    public ObjectJavaType() {
        super(Object.class);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public <X> X unwrap(final Object value, final Class<X> type, final WrapperOptions options) {
        return (X)value;
    }
    
    @Override
    public <X> Object wrap(final X value, final WrapperOptions options) {
        return value;
    }
    
    static {
        INSTANCE = new ObjectJavaType();
    }
}
