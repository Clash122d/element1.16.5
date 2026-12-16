// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public class StandardBasicTypeTemplate<J> extends AbstractSingleColumnStandardBasicType<J>
{
    private final String name;
    private final String[] registrationKeys;
    
    public StandardBasicTypeTemplate(final JdbcType jdbcType, final JavaType<J> javaType, final String... registrationKeys) {
        super(jdbcType, javaType);
        this.registrationKeys = registrationKeys;
        this.name = ((javaType.getJavaType() == null) ? "(map-mode)" : (javaType.getTypeName() + " -> " + jdbcType.getDefaultSqlTypeCode()));
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String[] getRegistrationKeys() {
        return this.registrationKeys;
    }
}
