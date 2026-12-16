// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;

public class NamedTableReference extends AbstractTableReference
{
    private final String tableExpression;
    private String prunedTableExpression;
    
    public NamedTableReference(final String tableExpression, final String identificationVariable) {
        this(tableExpression, identificationVariable, false);
    }
    
    public NamedTableReference(final String tableExpression, final String identificationVariable, final boolean isOptional) {
        super(identificationVariable, isOptional);
        assert tableExpression != null;
        this.tableExpression = tableExpression;
    }
    
    public String getTableExpression() {
        return (this.prunedTableExpression == null) ? this.tableExpression : this.prunedTableExpression;
    }
    
    @Override
    public String getTableId() {
        return this.getTableExpression();
    }
    
    public void setPrunedTableExpression(final String prunedTableExpression) {
        this.prunedTableExpression = prunedTableExpression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitNamedTableReference(this);
    }
    
    @Override
    public List<String> getAffectedTableNames() {
        return Collections.singletonList(this.tableExpression);
    }
    
    @Override
    public boolean containsAffectedTableName(final String requestedName) {
        return StringHelper.isEmpty(requestedName) || this.tableExpression.equals(requestedName);
    }
    
    @Override
    public Boolean visitAffectedTableNames(final Function<String, Boolean> nameCollector) {
        return nameCollector.apply(this.tableExpression);
    }
    
    @Override
    public TableReference resolveTableReference(final NavigablePath navigablePath, final String tableExpression) {
        if (this.tableExpression.equals(tableExpression)) {
            return this;
        }
        throw new UnknownTableReferenceException(tableExpression, String.format(Locale.ROOT, "Unable to determine TableReference (`%s`) for `%s`", tableExpression, navigablePath));
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        return this.tableExpression.equals(tableExpression) ? this : null;
    }
    
    @Override
    public String toString() {
        return this.getTableExpression() + "(" + this.getIdentificationVariable();
    }
}
