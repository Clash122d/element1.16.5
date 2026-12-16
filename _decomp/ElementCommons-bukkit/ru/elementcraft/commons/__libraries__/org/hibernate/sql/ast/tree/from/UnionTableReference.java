// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class UnionTableReference extends NamedTableReference
{
    private final String[] subclassTableSpaceExpressions;
    
    public UnionTableReference(final String unionTableExpression, final String[] subclassTableSpaceExpressions, final String identificationVariable) {
        this(unionTableExpression, subclassTableSpaceExpressions, identificationVariable, false);
    }
    
    public UnionTableReference(final String unionTableExpression, final String[] subclassTableSpaceExpressions, final String identificationVariable, final boolean isOptional) {
        super(unionTableExpression, identificationVariable, isOptional);
        this.subclassTableSpaceExpressions = subclassTableSpaceExpressions;
    }
    
    @Override
    public TableReference resolveTableReference(final NavigablePath navigablePath, final String tableExpression) {
        if (this.hasTableExpression(tableExpression)) {
            return this;
        }
        throw new UnknownTableReferenceException(tableExpression, String.format(Locale.ROOT, "Unable to determine TableReference (`%s`) for `%s`", tableExpression, navigablePath));
    }
    
    @Override
    public TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression, final boolean resolve) {
        if (this.hasTableExpression(tableExpression)) {
            return this;
        }
        return null;
    }
    
    private boolean hasTableExpression(final String tableExpression) {
        for (final String expression : this.subclassTableSpaceExpressions) {
            if (tableExpression.equals(expression)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean containsAffectedTableName(final String requestedName) {
        return StringHelper.isEmpty(requestedName) || this.hasTableExpression(requestedName);
    }
    
    @Override
    public Boolean visitAffectedTableNames(final Function<String, Boolean> nameCollector) {
        for (final String expression : this.subclassTableSpaceExpressions) {
            final Boolean result = nameCollector.apply(expression);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
}
