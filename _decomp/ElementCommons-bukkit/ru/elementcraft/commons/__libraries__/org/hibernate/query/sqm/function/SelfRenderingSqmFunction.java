// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;

public class SelfRenderingSqmFunction<T> extends SqmFunction<T>
{
    private final ReturnableType<T> impliedResultType;
    private final ArgumentsValidator argumentsValidator;
    private final FunctionReturnTypeResolver returnTypeResolver;
    private final FunctionRenderingSupport renderingSupport;
    private final FunctionRenderer renderer;
    private ReturnableType<?> resultType;
    
    @Deprecated(forRemoval = true)
    public SelfRenderingSqmFunction(final SqmFunctionDescriptor descriptor, final FunctionRenderingSupport renderingSupport, final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final NodeBuilder nodeBuilder, final String name) {
        super(name, descriptor, impliedResultType, arguments, nodeBuilder);
        Objects.requireNonNull(this.renderingSupport = renderingSupport);
        this.renderer = renderingSupport::render;
        this.impliedResultType = impliedResultType;
        this.argumentsValidator = argumentsValidator;
        this.returnTypeResolver = returnTypeResolver;
    }
    
    public SelfRenderingSqmFunction(final SqmFunctionDescriptor descriptor, final FunctionRenderer renderer, final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final NodeBuilder nodeBuilder, final String name) {
        super(name, descriptor, impliedResultType, arguments, nodeBuilder);
        this.renderingSupport = renderer;
        this.renderer = renderer;
        this.impliedResultType = impliedResultType;
        this.argumentsValidator = argumentsValidator;
        this.returnTypeResolver = returnTypeResolver;
    }
    
    @Override
    public SelfRenderingSqmFunction<T> copy(final SqmCopyContext context) {
        final SelfRenderingSqmFunction<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmTypedNode<?>> arguments = new ArrayList<SqmTypedNode<?>>(this.getArguments().size());
        for (final SqmTypedNode<?> argument : this.getArguments()) {
            arguments.add(argument.copy(context));
        }
        final SelfRenderingSqmFunction<T> expression = context.registerCopy(this, new SelfRenderingSqmFunction(this.getFunctionDescriptor(), this.getFunctionRenderer(), arguments, this.getImpliedResultType(), this.getArgumentsValidator(), this.getReturnTypeResolver(), this.nodeBuilder(), this.getFunctionName()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Deprecated(forRemoval = true)
    public FunctionRenderingSupport getRenderingSupport() {
        return this.renderingSupport;
    }
    
    public FunctionRenderer getFunctionRenderer() {
        return this.renderer;
    }
    
    protected ReturnableType<T> getImpliedResultType() {
        return this.impliedResultType;
    }
    
    protected ArgumentsValidator getArgumentsValidator() {
        return this.argumentsValidator;
    }
    
    protected FunctionReturnTypeResolver getReturnTypeResolver() {
        return this.returnTypeResolver;
    }
    
    protected List<SqlAstNode> resolveSqlAstArguments(final List<? extends SqmTypedNode<?>> sqmArguments, final SqmToSqlAstConverter walker) {
        if (sqmArguments.isEmpty()) {
            return Collections.emptyList();
        }
        FunctionArgumentTypeResolver argumentTypeResolver;
        if (this.getFunctionDescriptor() instanceof AbstractSqmFunctionDescriptor) {
            argumentTypeResolver = ((AbstractSqmFunctionDescriptor)this.getFunctionDescriptor()).getArgumentTypeResolver();
        }
        else {
            argumentTypeResolver = null;
        }
        if (argumentTypeResolver == null) {
            final ArrayList<SqlAstNode> sqlAstArguments = new ArrayList<SqlAstNode>(sqmArguments.size());
            for (int i = 0; i < sqmArguments.size(); ++i) {
                sqlAstArguments.add((SqlAstNode)((SqmTypedNode)sqmArguments.get(i)).accept(walker));
            }
            return sqlAstArguments;
        }
        final FunctionArgumentTypeResolverTypeAccess typeAccess = new FunctionArgumentTypeResolverTypeAccess(walker, this, argumentTypeResolver);
        final ArrayList<SqlAstNode> sqlAstArguments2 = new ArrayList<SqlAstNode>(sqmArguments.size());
        for (int j = 0; j < sqmArguments.size(); ++j) {
            typeAccess.argumentIndex = j;
            sqlAstArguments2.add((SqlAstNode)walker.visitWithInferredType((SqmVisitableNode)sqmArguments.get(j), typeAccess));
        }
        return sqlAstArguments2;
    }
    
    @Override
    public ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression convertToSqlAst(final SqmToSqlAstConverter walker) {
        final ReturnableType<?> resultType = this.resolveResultType(walker);
        final List<SqlAstNode> arguments = this.resolveSqlAstArguments(this.getArguments(), walker);
        final ArgumentsValidator validator = this.argumentsValidator;
        if (validator != null) {
            validator.validateSqlTypes(arguments, this.getFunctionName());
        }
        return new SelfRenderingFunctionSqlAstExpression(this.getFunctionName(), this.getFunctionRenderer(), arguments, resultType, (resultType == null) ? null : this.getMappingModelExpressible(walker, resultType, arguments));
    }
    
    @Override
    public SqmExpressible<T> getNodeType() {
        SqmExpressible<T> nodeType = super.getNodeType();
        if (nodeType == null) {
            nodeType = (SqmExpressible<T>)this.determineResultType(null, this.nodeBuilder().getTypeConfiguration());
            this.setExpressibleType(nodeType);
        }
        return nodeType;
    }
    
    @Deprecated(forRemoval = true)
    protected ReturnableType<?> resolveResultType(final TypeConfiguration typeConfiguration) {
        return this.resolveResultType(() -> null, typeConfiguration);
    }
    
    public ReturnableType<?> resolveResultType(final SqmToSqlAstConverter walker) {
        if (this.resultType == null) {
            this.setExpressibleType(this.resultType = this.determineResultType(walker, walker.getCreationContext().getMappingMetamodel().getTypeConfiguration()));
        }
        return this.resultType;
    }
    
    protected ReturnableType<?> determineResultType(final SqmToSqlAstConverter converter, final TypeConfiguration typeConfiguration) {
        return this.returnTypeResolver.resolveFunctionReturnType(this.impliedResultType, converter, this.getArguments(), typeConfiguration);
    }
    
    @Deprecated(forRemoval = true)
    protected ReturnableType<?> resolveResultType(final Supplier<MappingModelExpressible<?>> inferredTypeSupplier, final TypeConfiguration typeConfiguration) {
        if (this.resultType == null) {
            this.setExpressibleType(this.resultType = this.returnTypeResolver.resolveFunctionReturnType(this.impliedResultType, inferredTypeSupplier, this.getArguments(), typeConfiguration));
        }
        return this.resultType;
    }
    
    protected MappingModelExpressible<?> getMappingModelExpressible(final SqmToSqlAstConverter walker, final ReturnableType<?> resultType, final List<SqlAstNode> arguments) {
        MappingModelExpressible<?> mapping;
        if (resultType instanceof MappingModelExpressible) {
            mapping = (MappingModelExpressible)resultType;
        }
        else {
            mapping = this.returnTypeResolver.resolveFunctionReturnType(() -> {
                try {
                    final MappingMetamodelImplementor mappingMetamodel;
                    final MappingMetamodelImplementor domainModel = mappingMetamodel = walker.getCreationContext().getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
                    this.getNodeType();
                    walker.getFromClauseAccess();
                    final FromClauseAccess obj;
                    Objects.requireNonNull(obj);
                    final SqmExpressible<?> sqmExpressible;
                    return mappingMetamodel.resolveMappingExpressible(sqmExpressible, obj::getTableGroup);
                }
                catch (final Exception e) {
                    return null;
                }
            }, (List<? extends SqlAstNode>)arguments);
        }
        return mapping;
    }
    
    private static class FunctionArgumentTypeResolverTypeAccess implements Supplier<MappingModelExpressible<?>>
    {
        private final SqmToSqlAstConverter converter;
        private final SqmFunction<?> function;
        private final FunctionArgumentTypeResolver argumentTypeResolver;
        private int argumentIndex;
        
        public FunctionArgumentTypeResolverTypeAccess(final SqmToSqlAstConverter converter, final SqmFunction<?> function, final FunctionArgumentTypeResolver argumentTypeResolver) {
            this.converter = converter;
            this.function = function;
            this.argumentTypeResolver = argumentTypeResolver;
        }
        
        @Override
        public MappingModelExpressible<?> get() {
            return this.argumentTypeResolver.resolveFunctionArgumentType(this.function, this.argumentIndex, this.converter);
        }
    }
}
