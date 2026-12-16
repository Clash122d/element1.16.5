// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class PrimitiveBasicTypeImpl<J> extends BasicTypeImpl<J>
{
    private final Class<J> primitiveClass;
    
    public PrimitiveBasicTypeImpl(final JavaType<J> javaType, final JdbcType jdbcType, final Class<J> primitiveClass) {
        super(javaType, jdbcType);
        assert primitiveClass.isPrimitive();
        this.primitiveClass = primitiveClass;
    }
    
    @Override
    public Class<J> getJavaType() {
        return this.primitiveClass;
    }
}
