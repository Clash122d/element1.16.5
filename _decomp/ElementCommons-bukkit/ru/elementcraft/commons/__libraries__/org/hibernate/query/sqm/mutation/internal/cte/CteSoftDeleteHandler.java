// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTable;

public class CteSoftDeleteHandler extends CteDeleteHandler
{
    protected CteSoftDeleteHandler(final CteTable cteTable, final SqmDeleteStatement<?> sqmDeleteStatement, final DomainParameterXref domainParameterXref, final CteMutationStrategy strategy, final SessionFactoryImplementor sessionFactory) {
        super(cteTable, sqmDeleteStatement, domainParameterXref, strategy, sessionFactory);
    }
    
    @Override
    protected void applyDmlOperations(final CteContainer statement, final CteStatement idSelectCte, final SessionFactoryImplementor factory, final TableGroup updatingTableGroup) {
        final SoftDeleteMapping softDeleteMapping = this.getEntityDescriptor().getSoftDeleteMapping();
        final TableDetails softDeleteTable = this.getEntityDescriptor().getSoftDeleteTableDetails();
        final CteTable dmlResultCte = new CteTable(this.getCteTableName(softDeleteTable.getTableName()), idSelectCte.getCteTable().getCteColumns());
        final TableReference updatingTableReference = updatingTableGroup.getTableReference(updatingTableGroup.getNavigablePath(), softDeleteTable.getTableName(), true);
        final NamedTableReference dmlTableReference = this.resolveUnionTableReference(updatingTableReference, softDeleteTable.getTableName());
        final List<ColumnReference> columnReferences = new ArrayList<ColumnReference>(idSelectCte.getCteTable().getCteColumns().size());
        final TableDetails.KeyDetails keyDetails = softDeleteTable.getKeyDetails();
        keyDetails.forEachKeyColumn((position, selectable) -> columnReferences.add(new ColumnReference(dmlTableReference, selectable)));
        final ColumnReference softDeleteColumnReference = new ColumnReference(dmlTableReference, softDeleteMapping);
        final JdbcLiteral<?> deletedIndicator = new JdbcLiteral<Object>(softDeleteMapping.getDeletedLiteralValue(), softDeleteMapping.getJdbcMapping());
        final Assignment assignment = new Assignment(softDeleteColumnReference, deletedIndicator);
        final MutationStatement dmlStatement = new UpdateStatement(dmlTableReference, Collections.singletonList(assignment), this.createIdSubQueryPredicate(columnReferences, idSelectCte, factory), columnReferences);
        statement.addCteStatement(new CteStatement(dmlResultCte, dmlStatement));
    }
}
