// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;

public class MapKeyColumnDelegator implements Column
{
    private final MapKeyColumn column;
    
    public MapKeyColumnDelegator(final MapKeyColumn column) {
        this.column = column;
    }
    
    @Override
    public String name() {
        return this.column.name();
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
    public int length() {
        return this.column.length();
    }
    
    @Override
    public int precision() {
        return this.column.precision();
    }
    
    @Override
    public int scale() {
        return this.column.scale();
    }
    
    @Override
    public Class<? extends Annotation> annotationType() {
        return Column.class;
    }
}
