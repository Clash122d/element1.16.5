// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.Objects;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal.InstantiationHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.util.Map;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.DynamicInstantiationNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaSelection;

public class SqmDynamicInstantiation<T> extends AbstractJpaSelection<T> implements SqmSelectableNode<T>, SqmAliasedExpressionContainer<SqmDynamicInstantiationArgument<?>>, JpaCompoundSelection<T>
{
    private static final Logger log;
    private final SqmDynamicInstantiationTarget<T> instantiationTarget;
    private List<SqmDynamicInstantiationArgument<?>> arguments;
    
    public static <R> SqmDynamicInstantiation<R> forClassInstantiation(final JavaType<R> targetJavaType, final NodeBuilder nodeBuilder) {
        return new SqmDynamicInstantiation<R>(new DynamicInstantiationTargetImpl<R>(DynamicInstantiationNature.CLASS, targetJavaType), nodeBuilder);
    }
    
    public static <R> SqmDynamicInstantiation<R> forClassInstantiation(final Class<R> targetJavaType, final NodeBuilder nodeBuilder) {
        return forClassInstantiation(nodeBuilder.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(targetJavaType), nodeBuilder);
    }
    
    public static <M extends Map<?, ?>> SqmDynamicInstantiation<M> forMapInstantiation(final JavaType<M> mapJavaType, final NodeBuilder nodeBuilder) {
        return new SqmDynamicInstantiation<M>(new DynamicInstantiationTargetImpl<M>(DynamicInstantiationNature.MAP, mapJavaType), nodeBuilder);
    }
    
    public static <M extends Map<?, ?>> SqmDynamicInstantiation<M> forMapInstantiation(final NodeBuilder nodeBuilder) {
        return forMapInstantiation(nodeBuilder.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Map.class), nodeBuilder);
    }
    
    public static <L extends List<?>> SqmDynamicInstantiation<L> forListInstantiation(final JavaType<L> listJavaType, final NodeBuilder nodeBuilder) {
        return new SqmDynamicInstantiation<L>(new DynamicInstantiationTargetImpl<L>(DynamicInstantiationNature.LIST, listJavaType), nodeBuilder);
    }
    
    public static <L extends List<?>> SqmDynamicInstantiation<L> forListInstantiation(final NodeBuilder nodeBuilder) {
        return forListInstantiation(nodeBuilder.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(List.class), nodeBuilder);
    }
    
    private SqmDynamicInstantiation(final SqmDynamicInstantiationTarget<T> instantiationTarget, final NodeBuilder nodeBuilder) {
        super(instantiationTarget, nodeBuilder);
        this.instantiationTarget = instantiationTarget;
    }
    
    private SqmDynamicInstantiation(final SqmExpressible<T> sqmExpressible, final NodeBuilder criteriaBuilder, final SqmDynamicInstantiationTarget<T> instantiationTarget, final List<SqmDynamicInstantiationArgument<?>> arguments) {
        super(sqmExpressible, criteriaBuilder);
        this.instantiationTarget = instantiationTarget;
        this.arguments = arguments;
    }
    
    public boolean checkInstantiation(final TypeConfiguration typeConfiguration) {
        if (this.getInstantiationTarget().getNature() != DynamicInstantiationNature.CLASS) {
            return true;
        }
        if (this.getJavaType().isArray()) {
            return true;
        }
        final List<Class<?>> argTypes = this.argumentTypes();
        if (this.isFullyAliased()) {
            final List<String> aliases = this.getArguments().stream().map((Function<? super Object, ?>)SqmDynamicInstantiationArgument::getAlias).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            return InstantiationHelper.isInjectionCompatible(this.getJavaType(), aliases, argTypes) || InstantiationHelper.isConstructorCompatible(this.getJavaType(), argTypes, typeConfiguration);
        }
        return InstantiationHelper.isConstructorCompatible(this.getJavaType(), argTypes, typeConfiguration);
    }
    
    private List<Class<?>> argumentTypes() {
        return this.getArguments().stream().map(arg -> {
            final SqmExpressible<?> expressible = arg.getExpressible();
            return (expressible != null && expressible.getExpressibleJavaType() != null) ? expressible.getExpressibleJavaType().getJavaTypeClass() : Void.class;
        }).collect((Collector<? super Object, ?, List<Class<?>>>)Collectors.toList());
    }
    
    public boolean isFullyAliased() {
        return this.getArguments().stream().allMatch(arg -> arg.getAlias() != null);
    }
    
    @Override
    public SqmDynamicInstantiation<T> copy(final SqmCopyContext context) {
        final SqmDynamicInstantiation<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        List<SqmDynamicInstantiationArgument<?>> arguments;
        if (this.arguments == null) {
            arguments = null;
        }
        else {
            arguments = new ArrayList<SqmDynamicInstantiationArgument<?>>(this.arguments.size());
            for (final SqmDynamicInstantiationArgument<?> argument : this.arguments) {
                arguments.add(argument.copy(context));
            }
        }
        final SqmDynamicInstantiation<T> instantiation = context.registerCopy(this, new SqmDynamicInstantiation(this.getExpressible(), this.nodeBuilder(), (SqmDynamicInstantiationTarget<Object>)this.instantiationTarget, arguments));
        this.copyTo(instantiation, context);
        return instantiation;
    }
    
    public SqmDynamicInstantiationTarget<T> getInstantiationTarget() {
        return this.instantiationTarget;
    }
    
    public List<SqmDynamicInstantiationArgument<?>> getArguments() {
        return this.arguments;
    }
    
    @Override
    public JavaType<T> getJavaTypeDescriptor() {
        return this.getInstantiationTarget().getTargetTypeDescriptor();
    }
    
    @Override
    public String asLoggableText() {
        return "<new " + this.instantiationTarget.getJavaType().getName();
    }
    
    public void addArgument(final SqmDynamicInstantiationArgument<?> argument) {
        if (this.instantiationTarget.getNature() == DynamicInstantiationNature.LIST) {
            if (argument.getAlias() != null && SqmDynamicInstantiation.log.isDebugEnabled()) {
                SqmDynamicInstantiation.log.debugf("Argument [%s] for dynamic List instantiation declared an 'injection alias' [%s] but such aliases are ignored for dynamic List instantiations", argument.getSelectableNode().asLoggableText(), argument.getAlias());
            }
        }
        else if (this.instantiationTarget.getNature() == DynamicInstantiationNature.MAP && argument.getAlias() == null) {
            SqmDynamicInstantiation.log.warnf("Argument [%s] for dynamic Map instantiation did not declare an 'injection alias' [%s] but such aliases are needed for dynamic Map instantiations; will likely cause problems later translating sqm", argument.getSelectableNode().asLoggableText(), argument.getAlias());
        }
        if (this.arguments == null) {
            this.arguments = new ArrayList<SqmDynamicInstantiationArgument<?>>();
        }
        this.arguments.add(argument);
    }
    
    @Override
    public SqmDynamicInstantiationArgument<?> add(final SqmExpression<?> expression, final String alias) {
        final SqmDynamicInstantiationArgument<?> argument = new SqmDynamicInstantiationArgument<Object>(expression, alias, this.nodeBuilder());
        this.addArgument(argument);
        return argument;
    }
    
    @Override
    public void add(final SqmDynamicInstantiationArgument<?> aliasExpression) {
        this.addArgument(aliasExpression);
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitDynamicInstantiation(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("new ");
        if (this.instantiationTarget.getNature() == DynamicInstantiationNature.LIST) {
            sb.append("list");
        }
        else if (this.instantiationTarget.getNature() == DynamicInstantiationNature.MAP) {
            sb.append("map");
        }
        else {
            sb.append(this.instantiationTarget.getTargetTypeDescriptor().getJavaTypeClass().getTypeName());
        }
        sb.append('(');
        this.arguments.get(0).appendHqlString(sb);
        for (int i = 1; i < this.arguments.size(); ++i) {
            sb.append(", ");
            this.arguments.get(i).appendHqlString(sb);
        }
        sb.append(')');
    }
    
    public SqmDynamicInstantiation<T> makeShallowCopy() {
        return new SqmDynamicInstantiation<T>(this.getInstantiationTarget(), this.nodeBuilder());
    }
    
    @Override
    public void visitSubSelectableNodes(final Consumer<SqmSelectableNode<?>> consumer) {
        for (final SqmDynamicInstantiationArgument<?> argument : this.arguments) {
            consumer.accept(argument.getSelectableNode());
        }
    }
    
    @Override
    public List<SqmSelectableNode<?>> getSelectionItems() {
        final ArrayList obj;
        final List<SqmSelectableNode<?>> list = obj = new ArrayList();
        Objects.requireNonNull(obj);
        this.visitSubSelectableNodes((Consumer<SqmSelectableNode<?>>)obj::add);
        return list;
    }
    
    static {
        log = Logger.getLogger(SqmDynamicInstantiation.class);
    }
    
    private static class DynamicInstantiationTargetImpl<T> implements SqmDynamicInstantiationTarget<T>
    {
        private final DynamicInstantiationNature nature;
        private final JavaType<T> javaType;
        
        private DynamicInstantiationTargetImpl(final DynamicInstantiationNature nature, final JavaType<T> javaType) {
            this.nature = nature;
            this.javaType = javaType;
        }
        
        @Override
        public DynamicInstantiationNature getNature() {
            return this.nature;
        }
        
        @Override
        public JavaType<T> getTargetTypeDescriptor() {
            return this.javaType;
        }
        
        @Override
        public JavaType<T> getExpressibleJavaType() {
            return this.getTargetTypeDescriptor();
        }
        
        @Override
        public Class<T> getBindableJavaType() {
            return this.getTargetTypeDescriptor().getJavaTypeClass();
        }
        
        @Override
        public DomainType<T> getSqmType() {
            return null;
        }
    }
}
