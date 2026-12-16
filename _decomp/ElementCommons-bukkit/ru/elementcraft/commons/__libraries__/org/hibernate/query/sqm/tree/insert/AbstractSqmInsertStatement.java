// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaConflictClause;
import java.util.function.Consumer;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPolymorphicRootDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmDmlStatement;

public abstract class AbstractSqmInsertStatement<T> extends AbstractSqmDmlStatement<T> implements SqmInsertStatement<T>
{
    private List<SqmPath<?>> insertionTargetPaths;
    private SqmConflictClause<T> conflictClause;
    
    protected AbstractSqmInsertStatement(final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(querySource, nodeBuilder);
    }
    
    protected AbstractSqmInsertStatement(final SqmRoot<T> targetRoot, final SqmQuerySource querySource, final NodeBuilder nodeBuilder) {
        super(targetRoot, querySource, nodeBuilder);
    }
    
    @Deprecated(forRemoval = true)
    protected AbstractSqmInsertStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters, final Map<String, SqmCteStatement<?>> cteStatements, final SqmRoot<T> target, final List<SqmPath<?>> insertionTargetPaths) {
        this(builder, querySource, parameters, cteStatements, target, insertionTargetPaths, null);
    }
    
    protected AbstractSqmInsertStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters, final Map<String, SqmCteStatement<?>> cteStatements, final SqmRoot<T> target, final List<SqmPath<?>> insertionTargetPaths, final SqmConflictClause<T> conflictClause) {
        super(builder, querySource, parameters, cteStatements, target);
        this.insertionTargetPaths = insertionTargetPaths;
        this.conflictClause = conflictClause;
    }
    
    protected List<SqmPath<?>> copyInsertionTargetPaths(final SqmCopyContext context) {
        if (this.insertionTargetPaths == null) {
            return null;
        }
        final List<SqmPath<?>> insertionTargetPaths = new ArrayList<SqmPath<?>>(this.insertionTargetPaths.size());
        for (final SqmPath<?> insertionTargetPath : this.insertionTargetPaths) {
            insertionTargetPaths.add(insertionTargetPath.copy(context));
        }
        return insertionTargetPaths;
    }
    
    protected void verifyInsertTypesMatch(final List<SqmPath<?>> insertionTargetPaths, final List<? extends SqmTypedNode<?>> expressions) {
        final int size = insertionTargetPaths.size();
        final int expressionsSize = expressions.size();
        if (size != expressionsSize) {
            throw new SemanticException(String.format("Expected insert attribute count [%d] did not match Query selection count [%d]", size, expressionsSize), null, null);
        }
        final SessionFactoryImplementor factory = this.nodeBuilder().getSessionFactory();
        for (int i = 0; i < expressionsSize; ++i) {
            final SqmTypedNode<?> expression = (SqmTypedNode<?>)expressions.get(i);
            final SqmPath<?> targetPath = insertionTargetPaths.get(i);
            TypecheckUtil.assertAssignable(null, targetPath, expression, factory);
        }
    }
    
    @Override
    public void setTarget(final JpaRoot<T> root) {
        if (root.getModel() instanceof SqmPolymorphicRootDescriptor) {
            throw new SemanticException(String.format("Target type '%s' is not an entity", root.getModel().getHibernateEntityName()));
        }
        super.setTarget(root);
    }
    
    @Override
    public List<SqmPath<?>> getInsertionTargetPaths() {
        return (this.insertionTargetPaths == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends SqmPath<?>>)this.insertionTargetPaths);
    }
    
    @Override
    public SqmInsertStatement<T> setInsertionTargetPaths(final Path<?>... insertionTargetPaths) {
        return this.setInsertionTargetPaths(Arrays.asList((Path<?>[])insertionTargetPaths));
    }
    
    @Override
    public SqmInsertStatement<T> setInsertionTargetPaths(final List<? extends Path<?>> insertionTargetPaths) {
        this.insertionTargetPaths = (List<SqmPath<?>>)insertionTargetPaths;
        return this;
    }
    
    public void addInsertTargetStateField(final SqmPath<?> stateField) {
        if (this.insertionTargetPaths == null) {
            this.insertionTargetPaths = new ArrayList<SqmPath<?>>();
        }
        this.insertionTargetPaths.add(stateField);
    }
    
    @Override
    public void visitInsertionTargetPaths(final Consumer<SqmPath<?>> consumer) {
        if (this.insertionTargetPaths != null) {
            this.insertionTargetPaths.forEach(consumer);
        }
    }
    
    @Override
    public SqmConflictClause<T> createConflictClause() {
        return new SqmConflictClause<T>(this);
    }
    
    @Override
    public SqmConflictClause<T> getConflictClause() {
        return this.conflictClause;
    }
    
    @Override
    public JpaConflictClause<T> onConflict() {
        return this.conflictClause = this.createConflictClause();
    }
    
    @Override
    public JpaCriteriaInsert<T> onConflict(final JpaConflictClause<T> conflictClause) {
        this.conflictClause = (SqmConflictClause)conflictClause;
        return this;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.appendHqlCteString(sb);
        sb.append("insert into ");
        sb.append(this.getTarget().getEntityName());
        if (this.insertionTargetPaths != null && !this.insertionTargetPaths.isEmpty()) {
            sb.append('(');
            this.insertionTargetPaths.get(0).appendHqlString(sb);
            for (int i = 1; i < this.insertionTargetPaths.size(); ++i) {
                sb.append(", ");
                this.insertionTargetPaths.get(i).appendHqlString(sb);
            }
            sb.append(')');
        }
    }
}
