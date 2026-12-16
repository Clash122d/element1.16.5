// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class PostgreSQLMinMaxFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public PostgreSQLMinMaxFunction(final String name) {
        super(name, FunctionKind.AGGREGATE, new ArgumentTypesValidator(StandardArgumentsValidators.exactly(1), new FunctionParameterType[] { FunctionParameterType.COMPARABLE }), StandardFunctionReturnTypeResolvers.useFirstNonNull(), StandardFunctionArgumentTypeResolvers.IMPLIED_RESULT_TYPE);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, null, returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        final boolean caseWrapper = filter != null && !translator.supportsFilterClause();
        sqlAppender.appendSql(this.getName());
        sqlAppender.appendSql('(');
        final Expression arg = (Expression)sqlAstArguments.get(0);
        String castTarget;
        if (caseWrapper) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql("case when ");
            filter.accept(translator);
            translator.getCurrentClauseStack().pop();
            sqlAppender.appendSql(" then ");
            castTarget = this.renderArgument(sqlAppender, translator, arg);
            sqlAppender.appendSql(" else null end)");
        }
        else {
            castTarget = this.renderArgument(sqlAppender, translator, arg);
            sqlAppender.appendSql(')');
            if (filter != null) {
                translator.getCurrentClauseStack().push(Clause.WHERE);
                sqlAppender.appendSql(" filter (where ");
                filter.accept(translator);
                sqlAppender.appendSql(')');
                translator.getCurrentClauseStack().pop();
            }
        }
        if (castTarget != null) {
            sqlAppender.appendSql("::");
            sqlAppender.appendSql(castTarget);
        }
    }
    
    private String renderArgument(final SqlAppender sqlAppender, final SqlAstTranslator<?> translator, final Expression arg) {
        final JdbcMapping sourceMapping = arg.getExpressionType().getSingleJdbcMapping();
        if (sourceMapping.getJdbcType().getDefaultSqlTypeCode() == 3000) {
            sqlAppender.appendSql("cast(");
            arg.accept(translator);
            sqlAppender.appendSql(" as text)");
            return "uuid";
        }
        arg.accept(translator);
        return null;
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(COMPARABLE arg)";
    }
}
