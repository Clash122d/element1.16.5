// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ObjectJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectJdbcType;

public class JavaObjectType extends AbstractSingleColumnStandardBasicType<Object>
{
    public static final JavaObjectType INSTANCE;
    
    public JavaObjectType() {
        super(ObjectJdbcType.INSTANCE, ObjectJavaType.INSTANCE);
    }
    
    public JavaObjectType(final JdbcType jdbcType, final JavaType<Object> javaType) {
        super(jdbcType, javaType);
    }
    
    @Override
    public String getName() {
        return "JAVA_OBJECT";
    }
    
    @Override
    protected boolean registerUnderJavaType() {
        return true;
    }
    
    static {
        INSTANCE = new JavaObjectType();
    }
}
