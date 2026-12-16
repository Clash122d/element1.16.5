// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import java.util.Locale;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;

public class NamedSqmFunctionDescriptor extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final String functionName;
    private final boolean useParenthesesWhenNoArgs;
    private final String argumentListSignature;
    private final SqlAstNodeRenderingMode argumentRenderingMode;
    
    public NamedSqmFunctionDescriptor(final String functionName, final boolean useParenthesesWhenNoArgs, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver) {
        this(functionName, useParenthesesWhenNoArgs, argumentsValidator, returnTypeResolver, null, functionName, FunctionKind.NORMAL, null, SqlAstNodeRenderingMode.DEFAULT);
    }
    
    public NamedSqmFunctionDescriptor(final String functionName, final boolean useParenthesesWhenNoArgs, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final FunctionArgumentTypeResolver argumentTypeResolver) {
        this(functionName, useParenthesesWhenNoArgs, argumentsValidator, returnTypeResolver, argumentTypeResolver, functionName, FunctionKind.NORMAL, null, SqlAstNodeRenderingMode.DEFAULT);
    }
    
    public NamedSqmFunctionDescriptor(final String functionName, final boolean useParenthesesWhenNoArgs, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final FunctionArgumentTypeResolver argumentTypeResolver, final String name, final FunctionKind functionKind, final String argumentListSignature, final SqlAstNodeRenderingMode argumentRenderingMode) {
        super(name, functionKind, argumentsValidator, returnTypeResolver, argumentTypeResolver);
        this.functionName = functionName;
        this.useParenthesesWhenNoArgs = useParenthesesWhenNoArgs;
        this.argumentListSignature = argumentListSignature;
        this.argumentRenderingMode = argumentRenderingMode;
    }
    
    @Override
    public String getName() {
        return this.functionName;
    }
    
    @Override
    public String getArgumentListSignature() {
        return (this.argumentListSignature == null) ? super.getArgumentListSignature() : this.argumentListSignature;
    }
    
    @Override
    public boolean alwaysIncludesParentheses() {
        return this.useParenthesesWhenNoArgs;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        this.render(sqlAppender, sqlAstArguments, null, Collections.emptyList(), null, null, translator);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        this.render(sqlAppender, sqlAstArguments, filter, Collections.emptyList(), null, null, translator);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        this.render(sqlAppender, sqlAstArguments, filter, withinGroup, null, null, translator);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, filter, Collections.emptyList(), respectNulls, fromFirst, walker);
    }
    
    private void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final Boolean respectNulls, final Boolean fromFirst, final SqlAstTranslator<?> translator) {
        final boolean useParens = this.useParenthesesWhenNoArgs || !sqlAstArguments.isEmpty();
        final boolean caseWrapper = filter != null && !translator.supportsFilterClause();
        sqlAppender.appendSql(this.functionName);
        if (useParens) {
            sqlAppender.appendSql("(");
        }
        boolean firstPass = true;
        for (final SqlAstNode arg : sqlAstArguments) {
            if (!firstPass) {
                sqlAppender.appendSql(",");
            }
            if (caseWrapper && !(arg instanceof Distinct)) {
                translator.getCurrentClauseStack().push(Clause.WHERE);
                sqlAppender.appendSql("case when ");
                filter.accept(translator);
                translator.getCurrentClauseStack().pop();
                sqlAppender.appendSql(" then ");
                if (arg instanceof Star) {
                    sqlAppender.appendSql("1");
                }
                else {
                    translator.render(arg, this.argumentRenderingMode);
                }
                sqlAppender.appendSql(" else null end");
            }
            else {
                translator.render(arg, this.argumentRenderingMode);
            }
            firstPass = false;
        }
        if (useParens) {
            sqlAppender.appendSql(")");
        }
        if (withinGroup != null && !withinGroup.isEmpty()) {
            translator.getCurrentClauseStack().push(Clause.WITHIN_GROUP);
            sqlAppender.appendSql(" within group (order by");
            translator.render(withinGroup.get(0), this.argumentRenderingMode);
            for (int i = 1; i < withinGroup.size(); ++i) {
                sqlAppender.appendSql(',');
                translator.render(withinGroup.get(0), this.argumentRenderingMode);
            }
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
        if (fromFirst != null) {
            if (fromFirst) {
                sqlAppender.appendSql(" from first");
            }
            else {
                sqlAppender.appendSql(" from last");
            }
        }
        if (respectNulls != null) {
            if (respectNulls) {
                sqlAppender.appendSql(" respect nulls");
            }
            else {
                sqlAppender.appendSql(" ignore nulls");
            }
        }
        if (filter != null && !caseWrapper) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql(" filter (where ");
            filter.accept(translator);
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "NamedSqmFunctionTemplate(%s)", this.functionName);
    }
}
