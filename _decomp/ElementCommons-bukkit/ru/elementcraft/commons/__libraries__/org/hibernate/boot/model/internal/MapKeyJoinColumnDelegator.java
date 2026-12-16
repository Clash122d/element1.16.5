// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ForeignKey;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyJoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;

public class MapKeyJoinColumnDelegator implements JoinColumn
{
    private final MapKeyJoinColumn column;
    
    public MapKeyJoinColumnDelegator(final MapKeyJoinColumn column) {
        this.column = column;
    }
    
    @Override
    public String name() {
        return this.column.name();
    }
    
    @Override
    public String referencedColumnName() {
        return this.column.referencedColumnName();
    }
    
    @Override
    public boolean unique() {
        return this.column.unique();
    }
    
    @Override
    public boolean nullable() {
        return this.column.nullable();
    }
    
    @Override
    public boolean insertable() {
        return this.column.insertable();
    }
    
    @Override
    public boolean updatable() {
        return this.column.updatable();
    }
    
    @Override
    public String columnDefinition() {
        return this.column.columnDefinition();
    }
    
    @Override
    public String table() {
        return this.column.table();
    }
    
    @Override
    public ForeignKey foreignKey() {
        return this.column.foreignKey();
    }
    
    @Override
    public Class<? extends Annotation> annotationType() {
        return Column.class;
    }
}
