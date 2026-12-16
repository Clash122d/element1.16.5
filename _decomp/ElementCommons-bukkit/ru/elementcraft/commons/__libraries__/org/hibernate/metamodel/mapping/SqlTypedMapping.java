// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;

public interface SqlTypedMapping
{
    String getColumnDefinition();
    
    Long getLength();
    
    Integer getPrecision();
    
    Integer getScale();
    
    Integer getTemporalPrecision();
    
    default boolean isLob() {
        return this.getJdbcMapping().getJdbcType().isLob();
    }
    
    JdbcMapping getJdbcMapping();
    
    default Size toSize() {
        final Size size = new Size();
        size.setLength(this.getLength());
        if (this.getTemporalPrecision() != null) {
            size.setPrecision(this.getTemporalPrecision());
        }
        else {
            size.setPrecision(this.getPrecision());
        }
        size.setScale(this.getScale());
        return size;
    }
}
