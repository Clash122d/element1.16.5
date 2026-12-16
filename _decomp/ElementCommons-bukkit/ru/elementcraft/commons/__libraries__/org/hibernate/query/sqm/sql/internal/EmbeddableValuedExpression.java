// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.EmbeddableExpressionResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class EmbeddableValuedExpression<T> implements Expression, DomainResultProducer<T>, Assignable, SqlTupleContainer
{
    private final NavigablePath navigablePath;
    private final EmbeddableValuedModelPart mapping;
    private final SqlTuple sqlExpression;
    
    public EmbeddableValuedExpression(final NavigablePath baseNavigablePath, final EmbeddableValuedModelPart mapping, final SqlTuple sqlExpression) {
        assert mapping != null;
        assert sqlExpression != null;
        assert mapping.getEmbeddableTypeDescriptor().getNumberOfAttributeMappings() == sqlExpression.getExpressions().size();
        this.navigablePath = baseNavigablePath.append(mapping.getPartName(), SqmCreationHelper.acquireUniqueAlias());
        this.mapping = mapping;
        this.sqlExpression = sqlExpression;
    }
    
    @Override
    public ModelPart getExpressionType() {
        return this.mapping;
    }
    
    @Override
    public DomainResult<T> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return new EmbeddableExpressionResultImpl<T>(this.navigablePath, this.mapping, this.sqlExpression, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        final EmbeddableMappingType mappingType = this.mapping.getEmbeddableTypeDescriptor();
        final int numberOfAttributeMappings = mappingType.getNumberOfAttributeMappings();
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final TypeConfiguration typeConfiguration = sqlAstCreationState.getCreationContext().getSessionFactory().getTypeConfiguration();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        for (int i = 0; i < numberOfAttributeMappings; ++i) {
            final AttributeMapping attributeMapping = mappingType.getAttributeMapping(i);
            assert attributeMapping instanceof BasicAttributeMapping;
            sqlExpressionResolver.resolveSqlSelection((Expression)this.sqlExpression.getExpressions().get(i), attributeMapping.getJavaType(), null, typeConfiguration);
        }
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
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.sqlExpression.accept(sqlTreeWalker);
    }
}
