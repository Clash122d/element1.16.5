// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public interface TableGroup extends SqlAstNode, ColumnReferenceQualifier, SqmPathInterpretation, DomainResultProducer
{
    NavigablePath getNavigablePath();
    
    String getGroupAlias();
    
    ModelPartContainer getModelPart();
    
    String getSourceAlias();
    
    List<TableGroupJoin> getTableGroupJoins();
    
    List<TableGroupJoin> getNestedTableGroupJoins();
    
    boolean canUseInnerJoins();
    
    default boolean isLateral() {
        return false;
    }
    
    void addTableGroupJoin(final TableGroupJoin p0);
    
    void prependTableGroupJoin(final NavigablePath p0, final TableGroupJoin p1);
    
    void addNestedTableGroupJoin(final TableGroupJoin p0);
    
    void visitTableGroupJoins(final Consumer<TableGroupJoin> p0);
    
    void visitNestedTableGroupJoins(final Consumer<TableGroupJoin> p0);
    
    void applyAffectedTableNames(final Consumer<String> p0);
    
    TableReference getPrimaryTableReference();
    
    List<TableReferenceJoin> getTableReferenceJoins();
    
    default DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return this.getModelPart().createDomainResult(this.getNavigablePath(), this, resultVariable, creationState);
    }
    
    default void applySqlSelections(final DomainResultCreationState creationState) {
        final ModelPartContainer modelPart = this.getModelPart();
        ModelPart modelPartToApply;
        if (modelPart instanceof EntityValuedModelPart) {
            modelPartToApply = ((EntityValuedModelPart)modelPart).getEntityMappingType();
        }
        else {
            modelPartToApply = modelPart;
        }
        modelPartToApply.applySqlSelections(this.getNavigablePath(), creationState.getSqlAstCreationState().getFromClauseAccess().findTableGroup(this.getNavigablePath()), creationState);
    }
    
    default void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitTableGroup(this);
    }
    
    default boolean isRealTableGroup() {
        return false;
    }
    
    default boolean isFetched() {
        return false;
    }
    
    default boolean isInitialized() {
        return true;
    }
    
    default TableGroupJoin findCompatibleJoin(final TableGroupJoinProducer joinProducer, final SqlAstJoinType requestedJoinType) {
        for (final TableGroupJoin join : this.getTableGroupJoins()) {
            final SqlAstJoinType joinType = join.getJoinType();
            if (join.getJoinedGroup().getModelPart() == joinProducer && (requestedJoinType == joinType || (requestedJoinType == SqlAstJoinType.LEFT && joinType == SqlAstJoinType.INNER)) && (joinType == SqlAstJoinType.INNER || joinProducer.isSimpleJoinPredicate(join.getPredicate()))) {
                return join;
            }
        }
        return null;
    }
    
    default TableGroup findCompatibleJoinedGroup(final TableGroupJoinProducer joinProducer, final SqlAstJoinType requestedJoinType) {
        final TableGroupJoin compatibleJoin = this.findCompatibleJoin(joinProducer, requestedJoinType);
        return (compatibleJoin != null) ? compatibleJoin.getJoinedGroup() : null;
    }
    
    default TableGroupJoin findTableGroupJoin(final TableGroup tableGroup) {
        for (final TableGroupJoin join : this.getTableGroupJoins()) {
            if (join.getJoinedGroup() == tableGroup) {
                return join;
            }
        }
        for (final TableGroupJoin join : this.getNestedTableGroupJoins()) {
            if (join.getJoinedGroup() == tableGroup) {
                return join;
            }
        }
        return null;
    }
    
    default boolean hasRealJoins() {
        for (final TableGroupJoin join : this.getTableGroupJoins()) {
            final TableGroup joinedGroup = join.getJoinedGroup();
            if ((joinedGroup.isInitialized() && !joinedGroup.isVirtual()) || joinedGroup.hasRealJoins()) {
                return true;
            }
        }
        for (final TableGroupJoin join : this.getNestedTableGroupJoins()) {
            final TableGroup joinedGroup = join.getJoinedGroup();
            if ((joinedGroup.isInitialized() && !joinedGroup.isVirtual()) || joinedGroup.hasRealJoins()) {
                return true;
            }
        }
        return false;
    }
    
    default boolean isVirtual() {
        return false;
    }
}
