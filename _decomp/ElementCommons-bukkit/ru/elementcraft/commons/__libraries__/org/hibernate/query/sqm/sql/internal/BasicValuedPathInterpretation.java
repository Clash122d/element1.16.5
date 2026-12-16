// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlSelectionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownPathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.StrictJpaComplianceViolation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBasicValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;

public class BasicValuedPathInterpretation<T> extends AbstractSqmPathInterpretation<T> implements Assignable, DomainResultProducer<T>
{
    private final ColumnReference columnReference;
    
    public static <T> BasicValuedPathInterpretation<T> from(final SqmBasicValuedSimplePath<T> sqmPath, final SqmToSqlAstConverter sqlAstCreationState, final boolean jpaQueryComplianceEnabled) {
        final SqmPath<?> lhs = sqmPath.getLhs();
        final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().getTableGroup(lhs.getNavigablePath());
        EntityMappingType treatTarget = null;
        ModelPartContainer modelPartContainer;
        if (lhs instanceof SqmTreatedPath && ((SqmTreatedPath)lhs).getTreatTarget().getPersistenceType() == Type.PersistenceType.ENTITY) {
            final EntityDomainType<?> treatTargetDomainType = (EntityDomainType)((SqmTreatedPath)lhs).getTreatTarget();
            final MappingMetamodel mappingMetamodel = sqlAstCreationState.getCreationContext().getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
            final EntityPersister treatEntityDescriptor = mappingMetamodel.findEntityDescriptor(treatTargetDomainType.getHibernateEntityName());
            final MappingType tableGroupMappingType = tableGroup.getModelPart().getPartMappingType();
            if (tableGroupMappingType instanceof EntityMappingType && treatEntityDescriptor.isTypeOrSuperType((EntityMappingType)tableGroupMappingType)) {
                modelPartContainer = tableGroup.getModelPart();
                treatTarget = treatEntityDescriptor;
            }
            else {
                modelPartContainer = treatEntityDescriptor;
            }
        }
        else {
            modelPartContainer = tableGroup.getModelPart();
            if (jpaQueryComplianceEnabled && lhs.getNodeType() instanceof EntityDomainType) {
                final EntityDomainType<?> entityDomainType = (EntityDomainType)lhs.getNodeType();
                final MappingMetamodel mappingMetamodel = sqlAstCreationState.getCreationContext().getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
                treatTarget = mappingMetamodel.findEntityDescriptor(entityDomainType.getHibernateEntityName());
            }
        }
        final ModelPart modelPart = SqmUtil.getTargetMappingIfNeeded(sqmPath, modelPartContainer, sqlAstCreationState).findSubPart(sqmPath.getReferencedPathSource().getPathName(), treatTarget);
        if (modelPart == null) {
            if (jpaQueryComplianceEnabled) {
                final ModelPart subPart = tableGroup.getModelPart().findSubPart(sqmPath.getReferencedPathSource().getPathName(), null);
                if (subPart != null) {
                    throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.IMPLICIT_TREAT);
                }
            }
            throw new UnknownPathException("Path '" + sqmPath.getNavigablePath() + "' did not reference a known model part");
        }
        final BasicValuedModelPart mapping = NullnessUtil.castNonNull(modelPart.asBasicValuedModelPart());
        final TableReference tableReference = tableGroup.resolveTableReference(sqmPath.getNavigablePath(), mapping, mapping.getContainingTableExpression());
        final Expression expression = sqlAstCreationState.getSqlExpressionResolver().resolveSqlExpression(tableReference, mapping);
        ColumnReference columnReference;
        if (expression instanceof ColumnReference) {
            columnReference = (ColumnReference)expression;
        }
        else {
            if (!(expression instanceof SqlSelectionExpression)) {
                throw new UnsupportedOperationException("Unsupported basic-valued path expression : " + expression);
            }
            final Expression selectedExpression = ((SqlSelectionExpression)expression).getSelection().getExpression();
            assert selectedExpression instanceof ColumnReference;
            columnReference = (ColumnReference)selectedExpression;
        }
        return new BasicValuedPathInterpretation<T>(columnReference, sqmPath.getNavigablePath(), mapping, tableGroup);
    }
    
    public BasicValuedPathInterpretation(final ColumnReference columnReference, final NavigablePath navigablePath, final BasicValuedModelPart mapping, final TableGroup tableGroup) {
        super(navigablePath, mapping, tableGroup);
        assert columnReference != null;
        this.columnReference = columnReference;
    }
    
    @Override
    public Expression getSqlExpression() {
        return this.columnReference;
    }
    
    @Override
    public ColumnReference getColumnReference() {
        return this.columnReference;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.columnReference.accept(sqlTreeWalker);
    }
    
    @Override
    public String toString() {
        return "BasicValuedPathInterpretation(" + this.getNavigablePath();
    }
    
    @Override
    public void visitColumnReferences(final Consumer<ColumnReference> columnReferenceConsumer) {
        columnReferenceConsumer.accept(this.columnReference);
    }
    
    @Override
    public List<ColumnReference> getColumnReferences() {
        return Collections.singletonList(this.columnReference);
    }
}
