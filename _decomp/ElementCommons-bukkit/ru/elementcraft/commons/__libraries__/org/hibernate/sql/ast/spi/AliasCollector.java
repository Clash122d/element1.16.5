// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.Map;

public class AliasCollector extends AbstractSqlAstWalker
{
    private final Map<String, TableReference> tableReferenceMap;
    
    public AliasCollector() {
        this.tableReferenceMap = new HashMap<String, TableReference>();
    }
    
    public static Map<String, TableReference> getTableReferences(final SqlAstNode node) {
        final AliasCollector aliasCollector = new AliasCollector();
        node.accept(aliasCollector);
        return aliasCollector.tableReferenceMap;
    }
    
    @Override
    public void visitNamedTableReference(final NamedTableReference tableReference) {
        this.tableReferenceMap.put(tableReference.getIdentificationVariable(), tableReference);
    }
    
    @Override
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
        this.tableReferenceMap.put(tableReference.getIdentificationVariable(), tableReference);
    }
    
    @Override
    public void visitQueryPartTableReference(final QueryPartTableReference tableReference) {
        this.tableReferenceMap.put(tableReference.getIdentificationVariable(), tableReference);
    }
    
    @Override
    public void visitFunctionTableReference(final FunctionTableReference tableReference) {
        this.tableReferenceMap.put(tableReference.getIdentificationVariable(), tableReference);
    }
}
