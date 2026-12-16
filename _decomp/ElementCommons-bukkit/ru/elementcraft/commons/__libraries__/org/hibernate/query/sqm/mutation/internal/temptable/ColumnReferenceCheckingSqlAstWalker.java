// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.SqlFragmentPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.FilterPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstWalker;

public class ColumnReferenceCheckingSqlAstWalker extends AbstractSqlAstWalker
{
    private final String identificationVariable;
    private boolean allColumnReferencesFromIdentificationVariable;
    
    public ColumnReferenceCheckingSqlAstWalker(final String identificationVariable) {
        this.allColumnReferencesFromIdentificationVariable = true;
        this.identificationVariable = identificationVariable;
    }
    
    public boolean isAllColumnReferencesFromIdentificationVariable() {
        return this.allColumnReferencesFromIdentificationVariable;
    }
    
    @Override
    public void visitSelectStatement(final SelectStatement statement) {
    }
    
    @Override
    public void visitColumnReference(final ColumnReference columnReference) {
        if (this.allColumnReferencesFromIdentificationVariable && !this.identificationVariable.equals(columnReference.getQualifier())) {
            this.allColumnReferencesFromIdentificationVariable = false;
        }
    }
    
    @Override
    public void visitFilterPredicate(final FilterPredicate filterPredicate) {
        this.allColumnReferencesFromIdentificationVariable = false;
    }
    
    @Override
    public void visitFilterFragmentPredicate(final FilterPredicate.FilterFragmentPredicate fragmentPredicate) {
        this.allColumnReferencesFromIdentificationVariable = false;
    }
    
    @Override
    public void visitSqlFragmentPredicate(final SqlFragmentPredicate predicate) {
        this.allColumnReferencesFromIdentificationVariable = false;
    }
}
