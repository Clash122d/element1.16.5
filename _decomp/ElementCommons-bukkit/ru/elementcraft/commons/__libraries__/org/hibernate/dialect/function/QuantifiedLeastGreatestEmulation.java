// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class QuantifiedLeastGreatestEmulation extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final String operator;
    
    public QuantifiedLeastGreatestEmulation(final boolean least) {
        super(least ? "least" : "greatest", new ArgumentTypesValidator(StandardArgumentsValidators.min(2), new FunctionParameterType[] { FunctionParameterType.COMPARABLE, FunctionParameterType.COMPARABLE }), StandardFunctionReturnTypeResolvers.useFirstNonNull(), StandardFunctionArgumentTypeResolvers.ARGUMENT_OR_IMPLIED_RESULT_TYPE);
        this.operator = (least ? "<=" : ">=");
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final int numberOfArguments = arguments.size();
        if (numberOfArguments > 1) {
            final int lastArgument = numberOfArguments - 1;
            sqlAppender.appendSql("case");
            for (int i = 0; i < lastArgument; ++i) {
                sqlAppender.appendSql(" when ");
                ((SqlAstNode)arguments.get(i)).accept(walker);
                sqlAppender.appendSql(this.operator);
                sqlAppender.appendSql("all(");
                String separator = "";
                for (int j = i + 1; j < numberOfArguments; ++j) {
                    sqlAppender.appendSql(separator);
                    ((SqlAstNode)arguments.get(j)).accept(walker);
                    separator = ",";
                }
                sqlAppender.appendSql(") then ");
                ((SqlAstNode)arguments.get(i)).accept(walker);
            }
            sqlAppender.appendSql(" else ");
            ((SqlAstNode)arguments.get(lastArgument)).accept(walker);
            sqlAppender.appendSql(" end");
        }
        else {
            ((SqlAstNode)arguments.get(0)).accept(walker);
        }
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(COMPARABLE arg0[, COMPARABLE arg1[, ...]])";
    }
}
