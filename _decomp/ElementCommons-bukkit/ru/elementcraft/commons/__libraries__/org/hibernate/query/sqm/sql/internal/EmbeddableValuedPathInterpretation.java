// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEmbeddedValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;

public class EmbeddableValuedPathInterpretation<T> extends AbstractSqmPathInterpretation<T> implements Assignable, SqlTupleContainer
{
    private final SqlTuple sqlExpression;
    
    public static <T> Expression from(final SqmEmbeddedValuedSimplePath<T> sqmPath, final SqmToSqlAstConverter sqlAstCreationState, final boolean jpaQueryComplianceEnabled) {
        final SqmPath<?> lhs = sqmPath.getLhs();
        final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().getTableGroup(lhs.getNavigablePath());
        EntityMappingType treatTarget = null;
        if (jpaQueryComplianceEnabled) {
            final MappingMetamodel mappingMetamodel = sqlAstCreationState.getCreationContext().getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
            if (lhs instanceof SqmTreatedPath && ((SqmTreatedPath)lhs).getTreatTarget().getPersistenceType() == Type.PersistenceType.ENTITY) {
                final EntityDomainType<?> treatTargetDomainType = (EntityDomainType)((SqmTreatedPath)lhs).getTreatTarget();
                treatTarget = mappingMetamodel.findEntityDescriptor(treatTargetDomainType.getHibernateEntityName());
            }
            else if (lhs.getNodeType() instanceof EntityDomainType) {
                final EntityDomainType<?> entityDomainType = (EntityDomainType)lhs.getNodeType();
                treatTarget = mappingMetamodel.findEntityDescriptor(entityDomainType.getHibernateEntityName());
            }
        }
        final ModelPartContainer modelPartContainer = tableGroup.getModelPart();
        final EmbeddableValuedModelPart mapping = (EmbeddableValuedModelPart)SqmUtil.getTargetMappingIfNeeded(sqmPath, modelPartContainer, sqlAstCreationState).findSubPart(sqmPath.getReferencedPathSource().getPathName(), treatTarget);
        return new EmbeddableValuedPathInterpretation<Object>(mapping.toSqlExpression(tableGroup, sqlAstCreationState.getCurrentClauseStack().getCurrent(), sqlAstCreationState, sqlAstCreationState), sqmPath.getNavigablePath(), mapping, tableGroup);
    }
    
    public EmbeddableValuedPathInterpretation(final SqlTuple sqlExpression, final NavigablePath navigablePath, final EmbeddableValuedModelPart mapping, final TableGroup tableGroup) {
        super(navigablePath, mapping, tableGroup);
        this.sqlExpression = sqlExpression;
    }
    
    @Override
    public SqlTuple getSqlExpression() {
        return this.sqlExpression;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.sqlExpression.accept(sqlTreeWalker);
    }
    
    @Override
    public String toString() {
        return "EmbeddableValuedPathInterpretation(" + this.getNavigablePath();
    }
    
    @Override
    public void visitColumnReferences(final Consumer<ColumnReference> columnReferenceConsumer) {
        for (final Expression expression : this.sqlExpression.getExpressions()) {
            if (!(expression instanceof ColumnReference)) {
                throw new IllegalArgumentException("Expecting ColumnReference, found : " + expression);
            }
            columnReferenceConsumer.accept((ColumnReference)expression);
        }
    }
    
    @Override
    public List<ColumnReference> getColumnReferences() {
        final ArrayList obj;
        final List<ColumnReference> results = obj = new ArrayList();
        Objects.requireNonNull(obj);
        this.visitColumnReferences((Consumer<ColumnReference>)obj::add);
        return results;
    }
    
    @Override
    public SqlTuple getSqlTuple() {
        return this.sqlExpression;
    }
}
