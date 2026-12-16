// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;

public class PatternBasedSqmFunctionDescriptor extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final PatternRenderer renderer;
    private final String argumentListSignature;
    
    public PatternBasedSqmFunctionDescriptor(final PatternRenderer renderer, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final FunctionArgumentTypeResolver argumentTypeResolver, final String name, final FunctionKind functionKind, final String argumentListSignature) {
        super(name, functionKind, (argumentsValidator != null) ? argumentsValidator : (renderer.hasVarargs() ? StandardArgumentsValidators.min(renderer.getParamCount()) : StandardArgumentsValidators.exactly(renderer.getParamCount())), returnTypeResolver, argumentTypeResolver);
        this.renderer = renderer;
        this.argumentListSignature = argumentListSignature;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.renderer.render(sqlAppender, sqlAstArguments, null, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.renderer.render(sqlAppender, sqlAstArguments, filter, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.renderer.render(sqlAppender, sqlAstArguments, filter, withinGroup, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.renderer.render(sqlAppender, sqlAstArguments, filter, respectNulls, fromFirst, walker);
    }
    
    @Override
    public String getArgumentListSignature() {
        return (this.argumentListSignature == null) ? super.getArgumentListSignature() : this.argumentListSignature;
    }
}
