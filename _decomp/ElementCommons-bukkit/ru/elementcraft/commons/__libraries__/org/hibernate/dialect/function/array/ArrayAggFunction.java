// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class ArrayAggFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public static final String FUNCTION_NAME = "array_agg";
    private final String functionName;
    private final boolean withinGroupClause;
    private final boolean supportsFilter;
    
    public ArrayAggFunction(final String functionName, final boolean withinGroupClause, final boolean supportsFilter) {
        super("array_agg", FunctionKind.ORDERED_SET_AGGREGATE, StandardArgumentsValidators.exactly(1), ArrayViaElementArgumentReturnTypeResolver.VARARGS_INSTANCE, StandardFunctionArgumentTypeResolvers.NULL);
        this.functionName = functionName;
        this.withinGroupClause = withinGroupClause;
        this.supportsFilter = supportsFilter;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, null, Collections.emptyList(), returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, filter, Collections.emptyList(), returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        final boolean caseWrapper = filter != null && (!this.supportsFilter || !translator.supportsFilterClause());
        sqlAppender.appendSql(this.functionName);
        sqlAppender.appendSql('(');
        final SqlAstNode firstArg = (SqlAstNode)sqlAstArguments.get(0);
        Expression arg;
        if (firstArg instanceof Distinct) {
            sqlAppender.appendSql("distinct ");
            arg = ((Distinct)firstArg).getExpression();
        }
        else {
            arg = (Expression)firstArg;
        }
        if (caseWrapper) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql("case when ");
            filter.accept(translator);
            sqlAppender.appendSql(" then ");
            arg.accept(translator);
            sqlAppender.appendSql(" else null end");
            translator.getCurrentClauseStack().pop();
        }
        else {
            arg.accept(translator);
        }
        if (withinGroup != null && !withinGroup.isEmpty()) {
            if (this.withinGroupClause) {
                sqlAppender.appendSql(')');
                sqlAppender.appendSql(" within group (");
            }
            translator.getCurrentClauseStack().push(Clause.WITHIN_GROUP);
            sqlAppender.appendSql(" order by ");
            withinGroup.get(0).accept(translator);
            for (int i = 1; i < withinGroup.size(); ++i) {
                sqlAppender.appendSql(',');
                withinGroup.get(i).accept(translator);
            }
            translator.getCurrentClauseStack().pop();
        }
        sqlAppender.appendSql(')');
        if (!caseWrapper && filter != null) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql(" filter (where ");
            filter.accept(translator);
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
    }
}
