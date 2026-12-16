// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;

public class QueryPartTableReference extends DerivedTableReference
{
    private final SelectStatement selectStatement;
    
    public QueryPartTableReference(final SelectStatement selectStatement, final String identificationVariable, final List<String> columnNames, final boolean lateral, final SessionFactoryImplementor sessionFactory) {
        super(identificationVariable, columnNames, lateral, sessionFactory);
        this.selectStatement = selectStatement;
    }
    
    public QueryPart getQueryPart() {
        return this.selectStatement.getQueryPart();
    }
    
    public SelectStatement getStatement() {
        return this.selectStatement;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitQueryPartTableReference(this);
    }
    
    @Override
    public Boolean visitAffectedTableNames(final Function<String, Boolean> nameCollector) {
        final Function<TableReference, Boolean> tableReferenceBooleanFunction = (Function<TableReference, Boolean>)(tableReference -> tableReference.visitAffectedTableNames(nameCollector));
        return this.selectStatement.getQueryPart().queryQuerySpecs(querySpec -> querySpec.getFromClause().queryTableReferences((Function<TableReference, Boolean>)tableReferenceBooleanFunction));
    }
}
