// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

public interface SqlExpressible extends JdbcMappingContainer
{
    JdbcMapping getJdbcMapping();
    
    default JdbcMapping getJdbcMapping(final int index) {
        assert index == 0;
        return this.getJdbcMapping();
    }
    
    default static {
        if (SqlExpressible$1.$assertionsDisabled) {}
    }
}
