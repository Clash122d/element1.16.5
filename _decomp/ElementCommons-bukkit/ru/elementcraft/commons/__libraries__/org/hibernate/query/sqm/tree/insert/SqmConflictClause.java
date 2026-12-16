// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaConflictUpdateAction;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;

public class SqmConflictClause<T> implements SqmVisitableNode, JpaConflictClause<T>
{
    private final SqmInsertStatement<T> insertStatement;
    private final SqmRoot<T> excludedRoot;
    private String constraintName;
    private List<SqmPath<?>> constraintPaths;
    private SqmConflictUpdateAction<T> updateAction;
    
    public SqmConflictClause(final SqmInsertStatement<T> insertStatement) {
        this.insertStatement = insertStatement;
        this.excludedRoot = new SqmRoot<T>(insertStatement.getTarget().getManagedType(), "excluded", false, insertStatement.nodeBuilder());
    }
    
    private SqmConflictClause(final SqmInsertStatement<T> insertStatement, final SqmRoot<T> excludedRoot, final String constraintName, final List<SqmPath<?>> constraintPaths, final SqmConflictUpdateAction<T> updateAction) {
        this.insertStatement = insertStatement;
        this.excludedRoot = excludedRoot;
        this.constraintName = constraintName;
        this.constraintPaths = Collections.unmodifiableList((List<? extends SqmPath<?>>)constraintPaths);
        this.updateAction = updateAction;
    }
    
    @Override
    public SqmRoot<T> getExcludedRoot() {
        return this.excludedRoot;
    }
    
    @Override
    public String getConstraintName() {
        return this.constraintName;
    }
    
    @Override
    public SqmConflictClause<T> conflictOnConstraint(final String constraintName) {
        if (this.constraintPaths != null && !this.constraintPaths.isEmpty()) {
            throw new IllegalStateException("Constraint paths were already set: " + this.constraintPaths);
        }
        this.constraintName = constraintName;
        return this;
    }
    
    @Override
    public JpaConflictClause<T> conflictOnConstraintAttributes(final String... attributes) {
        final ArrayList<SqmPath<?>> paths = new ArrayList<SqmPath<?>>(attributes.length);
        for (final String attribute : attributes) {
            paths.add(this.insertStatement.getTarget().get(attribute));
        }
        return this.conflictOnConstraintPaths((List<? extends Path<?>>)paths);
    }
    
    @Override
    public JpaConflictClause<T> conflictOnConstraintAttributes(final SingularAttribute<T, ?>... attributes) {
        final ArrayList<SqmPath<?>> paths = new ArrayList<SqmPath<?>>(attributes.length);
        for (final SingularAttribute<T, ?> attribute : attributes) {
            paths.add(this.insertStatement.getTarget().get((SingularAttribute<? super Object, ?>)attribute));
        }
        return this.conflictOnConstraintPaths((List<? extends Path<?>>)paths);
    }
    
    @Override
    public SqmConflictClause<T> conflictOnConstraintPaths(final Path<?>... paths) {
        return this.conflictOnConstraintPaths(Arrays.asList((Path<?>[])paths));
    }
    
    @Override
    public SqmConflictClause<T> conflictOnConstraintPaths(final List<? extends Path<?>> paths) {
        if (this.constraintName != null) {
            throw new IllegalStateException("Constraint name was already set: " + this.constraintName);
        }
        this.constraintPaths = Collections.unmodifiableList((List<? extends SqmPath<?>>)paths);
        return this;
    }
    
    @Override
    public List<SqmPath<?>> getConstraintPaths() {
        return (this.constraintPaths == null) ? Collections.emptyList() : this.constraintPaths;
    }
    
    @Override
    public SqmConflictUpdateAction<T> createConflictUpdateAction() {
        return new SqmConflictUpdateAction<T>(this.insertStatement);
    }
    
    @Override
    public SqmConflictUpdateAction<T> getConflictAction() {
        return this.updateAction;
    }
    
    @Override
    public JpaConflictClause<T> onConflictDo(final JpaConflictUpdateAction<T> action) {
        this.updateAction = (SqmConflictUpdateAction)action;
        return this;
    }
    
    @Override
    public SqmConflictUpdateAction<T> onConflictDoUpdate() {
        final SqmConflictUpdateAction<T> conflictUpdateAction = this.createConflictUpdateAction();
        this.onConflictDo(conflictUpdateAction);
        return conflictUpdateAction;
    }
    
    @Override
    public NodeBuilder nodeBuilder() {
        return this.insertStatement.nodeBuilder();
    }
    
    @Override
    public SqmConflictClause<T> copy(final SqmCopyContext context) {
        final SqmConflictClause<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, new SqmConflictClause((SqmInsertStatement<Object>)this.insertStatement.copy(context), (SqmRoot<Object>)this.excludedRoot.copy(context), this.constraintName, this.copyOf(this.constraintPaths, context), (SqmConflictUpdateAction<Object>)((this.updateAction == null) ? null : this.updateAction.copy(context))));
    }
    
    private List<SqmPath<?>> copyOf(final List<SqmPath<?>> constraintPaths, final SqmCopyContext context) {
        if (constraintPaths.isEmpty()) {
            return constraintPaths;
        }
        final ArrayList<SqmPath<?>> copies = new ArrayList<SqmPath<?>>(constraintPaths.size());
        for (final SqmPath<?> constraintPath : constraintPaths) {
            copies.add(constraintPath.copy(context));
        }
        return copies;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitConflictClause(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(" on conflict");
        if (this.constraintName != null) {
            sb.append(" on constraint ");
            sb.append(this.constraintName);
        }
        else if (!this.constraintPaths.isEmpty()) {
            char separator = '(';
            for (final SqmPath<?> path : this.constraintPaths) {
                sb.append(separator);
                appendUnqualifiedPath(sb, path);
                separator = ',';
            }
            sb.append(')');
        }
        if (this.updateAction == null) {
            sb.append(" do nothing");
        }
        else {
            this.updateAction.appendHqlString(sb);
        }
    }
    
    private static void appendUnqualifiedPath(final StringBuilder sb, final SqmPath<?> path) {
        if (path.getLhs() == null) {
            return;
        }
        appendUnqualifiedPath(sb, path.getLhs());
        if (path.getLhs().getLhs() != null) {
            sb.append('.');
        }
        sb.append(path.getReferencedPathSource().getPathName());
    }
}
