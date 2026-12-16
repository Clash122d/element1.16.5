// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.NonAggregatedCompositeSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmAnyValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEmbeddedValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBasicValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.BaseSemanticQueryWalker;

public class SqmPathVisitor extends BaseSemanticQueryWalker
{
    private final Consumer<SqmPath<?>> pathConsumer;
    
    public SqmPathVisitor(final Consumer<SqmPath<?>> pathConsumer) {
        this.pathConsumer = pathConsumer;
    }
    
    @Override
    public Object visitBasicValuedPath(final SqmBasicValuedSimplePath<?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
    
    @Override
    public Object visitEmbeddableValuedPath(final SqmEmbeddedValuedSimplePath<?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
    
    @Override
    public Object visitEntityValuedPath(final SqmEntityValuedSimplePath<?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
    
    @Override
    public Object visitAnyValuedValuedPath(final SqmAnyValuedSimplePath<?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
    
    @Override
    public Object visitQualifiedAttributeJoin(final SqmAttributeJoin<?, ?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
    
    @Override
    public Object visitTreatedPath(final SqmTreatedPath<?, ?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
    
    @Override
    public Object visitDiscriminatorPath(final DiscriminatorSqmPath<?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
    
    @Override
    public Object visitPluralValuedPath(final SqmPluralValuedSimplePath<?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
    
    @Override
    public Object visitNonAggregatedCompositeValuedPath(final NonAggregatedCompositeSimplePath<?> path) {
        this.pathConsumer.accept(path);
        return path;
    }
}
