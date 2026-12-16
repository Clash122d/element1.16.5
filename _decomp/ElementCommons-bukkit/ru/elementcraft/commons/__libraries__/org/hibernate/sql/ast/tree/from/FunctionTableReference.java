// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.FunctionExpression;

public class FunctionTableReference extends DerivedTableReference
{
    private final FunctionExpression functionExpression;
    
    public FunctionTableReference(final FunctionExpression functionExpression, final String identificationVariable, final List<String> columnNames, final boolean lateral, final SessionFactoryImplementor sessionFactory) {
        super(identificationVariable, columnNames, lateral, sessionFactory);
        this.functionExpression = functionExpression;
    }
    
    public FunctionExpression getFunctionExpression() {
        return this.functionExpression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.functionExpression.accept(sqlTreeWalker);
    }
    
    @Override
    public Boolean visitAffectedTableNames(final Function<String, Boolean> nameCollector) {
        return null;
    }
}
