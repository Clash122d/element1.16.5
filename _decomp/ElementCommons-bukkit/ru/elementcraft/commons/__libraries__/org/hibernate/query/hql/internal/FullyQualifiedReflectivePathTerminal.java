// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFieldLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEnumLiteral;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlInterpretationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class FullyQualifiedReflectivePathTerminal extends FullyQualifiedReflectivePath implements SqmExpression
{
    private final SqmExpressible<?> expressibleType;
    private final SqmCreationState creationState;
    private final Function<SemanticQueryWalker<?>, ?> handler;
    
    public FullyQualifiedReflectivePathTerminal(final FullyQualifiedReflectivePathSource pathSource, final String subPathName, final SqmCreationState creationState) {
        super(pathSource, subPathName);
        this.creationState = creationState;
        this.handler = this.resolveTerminalSemantic();
        this.expressibleType = null;
    }
    
    @Override
    public FullyQualifiedReflectivePathTerminal copy(final SqmCopyContext context) {
        return this;
    }
    
    private Function<SemanticQueryWalker<?>, ?> resolveTerminalSemantic() {
        return semanticQueryWalker -> {
            final SqmCreationContext creationContext = this.creationState.getCreationContext();
            final ClassLoaderService cls = creationContext.getServiceRegistry().requireService(ClassLoaderService.class);
            final String fullPath = this.getFullPath();
            final EntityDomainType<Object> entityDescriptor = creationContext.getJpaMetamodel().entity(fullPath);
            if (entityDescriptor != null) {
                return new SqmLiteralEntityType(entityDescriptor, creationContext.getNodeBuilder());
            }
            else {
                try {
                    final Class<?> namedClass = cls.classForName(fullPath);
                    if (namedClass != null) {
                        return semanticQueryWalker.visitFullyQualifiedClass(namedClass);
                    }
                }
                catch (final ClassLoadingException ex) {}
                final String parentFullPath = this.getParent().getFullPath();
                try {
                    final Class<?> namedClass2 = cls.classForName(parentFullPath);
                    if (namedClass2 != null) {
                        return this.createEnumOrFieldLiteral(namedClass2);
                    }
                }
                catch (final ClassLoadingException | NoSuchFieldException ex2) {}
                throw new HqlInterpretationException("Unsure how to handle semantic path terminal - " + fullPath);
            }
        };
    }
    
    private SqmExpression createEnumOrFieldLiteral(final Class namedClass) throws NoSuchFieldException {
        if (namedClass.isEnum()) {
            return new SqmEnumLiteral(Enum.valueOf((Class<Enum>)namedClass, this.getLocalName()), (EnumJavaType)this.javaTypeRegistry().resolveDescriptor((Type)namedClass, () -> new EnumJavaType(namedClass)), this.getLocalName(), this.nodeBuilder());
        }
        return new SqmFieldLiteral(namedClass.getField(this.getLocalName()), this.javaTypeRegistry().resolveDescriptor((Type)namedClass, () -> new EnumJavaType(namedClass)), this.nodeBuilder());
    }
    
    private JavaTypeRegistry javaTypeRegistry() {
        return this.creationState.getCreationContext().getTypeConfiguration().getJavaTypeRegistry();
    }
    
    @Override
    public SqmExpressible<?> getNodeType() {
        return this.expressibleType;
    }
    
    @Override
    public Object accept(final SemanticQueryWalker walker) {
        return this.handler.apply(walker);
    }
    
    @Override
    public JavaType<?> getJavaTypeDescriptor() {
        return (this.expressibleType == null) ? null : this.expressibleType.getExpressibleJavaType();
    }
    
    @Override
    public void applyInferableType(final SqmExpressible type) {
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.getParent().getFullPath());
        sb.append('.');
        sb.append(this.getLocalName());
    }
    
    @Override
    public SqmExpression<Long> asLong() {
        return null;
    }
    
    @Override
    public SqmExpression<Integer> asInteger() {
        return null;
    }
    
    @Override
    public SqmExpression<Float> asFloat() {
        return null;
    }
    
    @Override
    public SqmExpression<Double> asDouble() {
        return null;
    }
    
    @Override
    public SqmExpression<BigDecimal> asBigDecimal() {
        return null;
    }
    
    @Override
    public SqmExpression<BigInteger> asBigInteger() {
        return null;
    }
    
    @Override
    public SqmExpression<String> asString() {
        return null;
    }
    
    @Override
    public SqmExpression<?> as(final Class type) {
        return null;
    }
    
    @Override
    public SqmPredicate isNull() {
        return null;
    }
    
    @Override
    public SqmPredicate isNotNull() {
        return null;
    }
    
    @Override
    public SqmPredicate equalTo(final Expression that) {
        return null;
    }
    
    @Override
    public SqmPredicate equalTo(final Object that) {
        return null;
    }
    
    @Override
    public SqmPredicate in(final Object... values) {
        return null;
    }
    
    @Override
    public SqmPredicate in(final Expression[] values) {
        return null;
    }
    
    @Override
    public SqmPredicate in(final Collection values) {
        return null;
    }
    
    @Override
    public SqmPredicate in(final Expression values) {
        return null;
    }
    
    @Override
    public List<? extends JpaSelection<?>> getSelectionItems() {
        return null;
    }
    
    @Override
    public JpaSelection<?> alias(final String name) {
        return null;
    }
    
    @Override
    public boolean isCompoundSelection() {
        return false;
    }
    
    @Override
    public String getAlias() {
        return null;
    }
    
    @Override
    public NodeBuilder nodeBuilder() {
        return null;
    }
}
