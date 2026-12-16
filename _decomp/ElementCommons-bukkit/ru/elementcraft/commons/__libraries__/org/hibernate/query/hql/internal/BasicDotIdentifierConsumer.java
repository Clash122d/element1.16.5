// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFieldLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEnumLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEmbeddableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.DotIdentifierConsumer;

public class BasicDotIdentifierConsumer implements DotIdentifierConsumer
{
    private final SqmCreationState creationState;
    private final StringBuilder pathSoFar;
    private SemanticPathPart currentPart;
    
    public BasicDotIdentifierConsumer(final SqmCreationState creationState) {
        this.pathSoFar = new StringBuilder();
        this.creationState = creationState;
    }
    
    public BasicDotIdentifierConsumer(final SemanticPathPart initialState, final SqmCreationState creationState) {
        this.pathSoFar = new StringBuilder();
        this.currentPart = initialState;
        this.creationState = creationState;
    }
    
    protected SqmCreationState getCreationState() {
        return this.creationState;
    }
    
    @Override
    public SemanticPathPart getConsumedPart() {
        return this.currentPart;
    }
    
    @Override
    public void consumeIdentifier(final String identifier, final boolean isBase, final boolean isTerminal) {
        if (isBase) {
            this.reset();
        }
        if (this.pathSoFar.length() != 0) {
            this.pathSoFar.append('.');
        }
        this.pathSoFar.append(identifier);
        HqlLogging.QUERY_LOGGER.tracef("BasicDotIdentifierHandler#consumeIdentifier( %s, %s, %s ) - %s", identifier, isBase, isTerminal, this.pathSoFar);
        this.currentPart = this.currentPart.resolvePathPart(identifier, isTerminal, this.creationState);
    }
    
    @Override
    public void consumeTreat(final String importableName, final boolean isTerminal) {
        final SqmPath<?> sqmPath = (SqmPath<?>)this.currentPart;
        this.currentPart = sqmPath.treatAs(this.treatTarget(importableName));
    }
    
    private <T> Class<T> treatTarget(final String typeName) {
        final ManagedDomainType<T> managedType = this.creationState.getCreationContext().getJpaMetamodel().managedType(typeName);
        return managedType.getJavaType();
    }
    
    protected void reset() {
        this.pathSoFar.setLength();
        this.currentPart = this.createBasePart();
    }
    
    protected SemanticPathPart createBasePart() {
        return new BaseLocalSequencePart();
    }
    
    public class BaseLocalSequencePart implements SemanticPathPart
    {
        private boolean isBase;
        
        public BaseLocalSequencePart() {
            this.isBase = true;
        }
        
        @Override
        public SemanticPathPart resolvePathPart(final String identifier, final boolean isTerminal, final SqmCreationState creationState) {
            HqlLogging.QUERY_LOGGER.tracef("BaseLocalSequencePart#consumeIdentifier( %s, %s, %s ) - %s", identifier, this.isBase, isTerminal, BasicDotIdentifierConsumer.this.pathSoFar);
            if (this.isBase) {
                this.isBase = false;
                final SqmPathRegistry sqmPathRegistry = creationState.getProcessingStateStack().getCurrent().getPathRegistry();
                final SqmFrom<?, ?> pathRootByAlias = sqmPathRegistry.findFromByAlias(identifier, true);
                if (pathRootByAlias != null) {
                    this.validateAsRoot(pathRootByAlias);
                    if (isTerminal) {
                        return pathRootByAlias;
                    }
                    return new DomainPathPart(pathRootByAlias);
                }
                else {
                    final SqmFrom<?, ?> pathRootByExposedNavigable = sqmPathRegistry.findFromExposing(identifier);
                    if (pathRootByExposedNavigable != null) {
                        this.validateAsRoot(pathRootByExposedNavigable);
                        final SqmPath<?> sqmPath = pathRootByExposedNavigable.get(identifier);
                        if (isTerminal) {
                            return sqmPath;
                        }
                        return new DomainPathPart(sqmPath);
                    }
                }
            }
            final SqmCreationContext creationContext = creationState.getCreationContext();
            if (!isTerminal) {
                return this;
            }
            final String path = BasicDotIdentifierConsumer.this.pathSoFar.toString();
            final JpaMetamodelImplementor jpaMetamodel = creationContext.getJpaMetamodel();
            final String importableName = jpaMetamodel.qualifyImportableName(path);
            final NodeBuilder nodeBuilder = creationContext.getNodeBuilder();
            if (importableName != null) {
                final ManagedDomainType<?> managedType = jpaMetamodel.managedType(importableName);
                if (managedType instanceof EntityDomainType) {
                    return new SqmLiteralEntityType<Object>((EntityDomainType)managedType, nodeBuilder);
                }
                if (managedType instanceof EmbeddableDomainType) {
                    return new SqmLiteralEmbeddableType<Object>((EmbeddableDomainType)managedType, nodeBuilder);
                }
            }
            final SqmFunctionDescriptor functionDescriptor = creationContext.getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor(path);
            if (functionDescriptor != null) {
                return functionDescriptor.generateSqmExpression((ReturnableType<Object>)null, creationContext.getQueryEngine());
            }
            final int splitPosition = path.lastIndexOf(46);
            if (splitPosition > 0) {
                final String prefix = path.substring(0, splitPosition);
                final String terminal = path.substring(splitPosition + 1);
                try {
                    final EnumJavaType<?> enumType = jpaMetamodel.getEnumType(prefix);
                    if (enumType != null) {
                        return new SqmEnumLiteral<Object>(jpaMetamodel.enumValue(enumType, terminal), enumType, terminal, nodeBuilder);
                    }
                    final JavaType<?> fieldJtdTest = jpaMetamodel.getJavaConstantType(prefix, terminal);
                    if (fieldJtdTest != null) {
                        final Object constantValue = jpaMetamodel.getJavaConstant(prefix, terminal);
                        return new SqmFieldLiteral<Object>(constantValue, fieldJtdTest, terminal, nodeBuilder);
                    }
                }
                catch (final Exception ex) {}
            }
            throw new SemanticException(String.format("Could not interpret path expression '%s'", path));
        }
        
        protected void validateAsRoot(final SqmFrom<?, ?> pathRoot) {
        }
        
        @Override
        public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState processingState) {
            return BasicDotIdentifierConsumer.this.currentPart.resolveIndexedAccess(selector, isTerminal, processingState);
        }
    }
}
