// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmFunctionDescriptor;

public class PostgreSQLTruncRoundFunction extends AbstractSqmFunctionDescriptor implements FunctionRenderer
{
    private final boolean supportsTwoArguments;
    
    public PostgreSQLTruncRoundFunction(final String name, final boolean supportsTwoArguments) {
        super(name, new ArgumentTypesValidator(StandardArgumentsValidators.between(1, 2), new FunctionParameterType[] { FunctionParameterType.NUMERIC, FunctionParameterType.INTEGER }), StandardFunctionReturnTypeResolvers.useArgType(1), StandardFunctionArgumentTypeResolvers.invariant(FunctionParameterType.NUMERIC, FunctionParameterType.INTEGER));
        this.supportsTwoArguments = supportsTwoArguments;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final int numberOfArguments = arguments.size();
        final Expression firstArg = (Expression)arguments.get(0);
        final JdbcType jdbcType = firstArg.getExpressionType().getSingleJdbcMapping().getJdbcType();
        if (numberOfArguments == 1 || (this.supportsTwoArguments && jdbcType.isDecimal())) {
            sqlAppender.appendSql(this.getName());
            sqlAppender.appendSql("(");
            firstArg.accept(walker);
            if (numberOfArguments > 1) {
                sqlAppender.appendSql(", ");
                ((SqlAstNode)arguments.get(1)).accept(walker);
            }
            sqlAppender.appendSql(")");
        }
        else {
            if (this.getName().equals("trunc")) {
                sqlAppender.appendSql("sign(");
                firstArg.accept(walker);
                sqlAppender.appendSql(")*floor(abs(");
                firstArg.accept(walker);
                sqlAppender.appendSql(")*1e");
                ((SqlAstNode)arguments.get(1)).accept(walker);
            }
            else {
                sqlAppender.appendSql("floor(");
                firstArg.accept(walker);
                sqlAppender.appendSql("*1e");
                ((SqlAstNode)arguments.get(1)).accept(walker);
                sqlAppender.appendSql("+0.5");
            }
            sqlAppender.appendSql(")/1e");
            ((SqlAstNode)arguments.get(1)).accept(walker);
        }
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(NUMERIC number[, INTEGER places])";
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return new SelfRenderingSqmFunction<T>(this, this, arguments, impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
}
