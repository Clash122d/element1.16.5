// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Locale;
import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class EmbeddableFunctionTableReference extends AbstractTableReference
{
    private final String tableExpression;
    private final Expression expression;
    
    public EmbeddableFunctionTableReference(final NavigablePath navigablePath, final EmbeddableMappingType embeddableMappingType, final Expression expression) {
        super(navigablePath.getFullPath(), false);
        this.tableExpression = embeddableMappingType.getAggregateMapping().getContainingTableExpression();
        this.expression = expression;
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    @Override
    public boolean isEmbeddableFunctionTableReference() {
        return true;
    }
    
    @Override
    public EmbeddableFunctionTableReference asEmbeddableFunctionTableReference() {
        return this;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.expression.accept(sqlTreeWalker);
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
    public void applyAffectedTableNames(final Consumer<String> nameCollector) {
        nameCollector.accept(this.tableExpression);
    }
    
    @Override
    public String getTableId() {
        return this.tableExpression;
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
        return this.identificationVariable;
    }
}
