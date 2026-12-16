// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcValueDescriptor;

public class Binding
{
    private final String columnName;
    private final Object value;
    private final JdbcValueDescriptor valueDescriptor;
    
    public Binding(final String columnName, final Object value, final JdbcValueDescriptor valueDescriptor) {
        this.columnName = columnName;
        this.value = value;
        this.valueDescriptor = valueDescriptor;
    }
    
    public String getColumnName() {
        return this.columnName;
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public JdbcValueDescriptor getValueDescriptor() {
        return this.valueDescriptor;
    }
    
    public <T> ValueBinder<T> getValueBinder() {
        return this.getValueDescriptor().getJdbcMapping().getJdbcValueBinder();
    }
    
    public int getPosition() {
        return this.getValueDescriptor().getJdbcPosition();
    }
    
    @Override
    public int hashCode() {
        return this.getPosition();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Binding other = (Binding)o;
        return this.getPosition() == other.getPosition();
    }
    
    @Override
    public String toString() {
        return "Binding(" + this.columnName;
    }
}
