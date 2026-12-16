// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ObjectJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectNullResolvingJdbcType;

public class NullType extends JavaObjectType
{
    public static final NullType INSTANCE;
    
    public NullType() {
        super(ObjectNullResolvingJdbcType.INSTANCE, ObjectJavaType.INSTANCE);
    }
    
    public NullType(final JdbcType jdbcType, final JavaType<Object> javaType) {
        super(jdbcType, javaType);
    }
    
    @Override
    public String getName() {
        return "null";
    }
    
    @Override
    protected boolean registerUnderJavaType() {
        return false;
    }
    
    static {
        INSTANCE = new NullType();
    }
}
