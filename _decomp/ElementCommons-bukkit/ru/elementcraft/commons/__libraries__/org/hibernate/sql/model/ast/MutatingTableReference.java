// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;

public class MutatingTableReference implements TableReference
{
    private final TableMapping tableMapping;
    
    public MutatingTableReference(final TableMapping tableMapping) {
        this.tableMapping = tableMapping;
    }
    
    public TableMapping getTableMapping() {
        return this.tableMapping;
    }
    
    public String getTableName() {
        return this.tableMapping.getTableName();
    }
    
    @Override
    public String getIdentificationVariable() {
        return null;
    }
    
    @Override
    public String getTableId() {
        return this.getTableName();
    }
    
    @Override
    public boolean isOptional() {
        return this.tableMapping.isOptional();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        throw new UnsupportedOperationException("Mutating table reference should be handled by the statement visitation");
    }
    
    @Override
    public Boolean visitAffectedTableNames(final Function<String, Boolean> nameCollector) {
        return nameCollector.apply(this.getTableName());
    }
    
    @Override
    public TableReference resolveTableReference(final NavigablePath navigablePath, final String tableExpression) {
        if (this.getTableName().equals(tableExpression)) {
            return this;
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "Table-expression (%s) did not match mutating table name - %s", tableExpression, this.getTableName()));
    }
    
    @Override
    public TableReference resolveTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression) {
        if (this.getTableName().equals(tableExpression)) {
            return this;
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "Table-expression (%s) did not match mutating table name - %s", tableExpression, this.getTableName()));
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        return this.getTableName().equals(tableExpression) ? this : null;
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression, final boolean resolve) {
        return this.getTableName().equals(tableExpression) ? this : null;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MutatingTableReference that = (MutatingTableReference)o;
        return Objects.equals(this.getTableName(), that.getTableName());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getTableName());
    }
    
    @Override
    public String toString() {
        return "MutatingTableReference(" + this.getTableName();
    }
}
