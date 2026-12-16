// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcValueDescriptor;
import java.util.function.Consumer;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Set;

public class BindingGroup
{
    private final String tableName;
    private final Set<Binding> bindings;
    
    public BindingGroup(final String tableName) {
        this.tableName = tableName;
        this.bindings = new TreeSet<Binding>(Comparator.comparing((Function<? super Binding, ? extends Comparable>)Binding::getPosition));
    }
    
    public String getTableName() {
        return this.tableName;
    }
    
    public Set<Binding> getBindings() {
        return this.bindings;
    }
    
    public void forEachBinding(final Consumer<Binding> action) {
        this.bindings.forEach(action);
    }
    
    public void bindValue(final String columnName, final Object value, final JdbcValueDescriptor valueDescriptor) {
        assert Objects.equals(columnName, valueDescriptor.getColumnName());
        this.bindings.add(new Binding(columnName, value, valueDescriptor));
    }
    
    public void clear() {
        this.bindings.clear();
    }
}
