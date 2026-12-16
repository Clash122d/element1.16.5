// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class SqlServerConvertTruncFunction extends TruncFunction
{
    private final DateTruncConvertEmulation dateTruncEmulation;
    
    public SqlServerConvertTruncFunction(final TypeConfiguration typeConfiguration) {
        super("round(?1,0,1)", "round(?1,?2,1)", null, null, typeConfiguration);
        this.dateTruncEmulation = new DateTruncConvertEmulation(typeConfiguration);
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final List<SqmTypedNode<?>> args = new ArrayList<SqmTypedNode<?>>(arguments);
        if (arguments.size() == 2 && arguments.get(1) instanceof SqmExtractUnit) {
            return this.dateTruncEmulation.generateSqmExpression(arguments, impliedResultType, queryEngine);
        }
        return new SelfRenderingSqmFunction<T>(this, this.numericRenderingSupport, args, impliedResultType, TruncArgumentsValidator.NUMERIC_VALIDATOR, this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
    
    private static class DateTruncConvertEmulation extends DateTruncEmulation
    {
        public DateTruncConvertEmulation(final TypeConfiguration typeConfiguration) {
            super("convert", typeConfiguration);
        }
        
        @Override
        public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
            sqlAppender.appendSql(this.toDateFunction);
            sqlAppender.append('(');
            sqlAppender.append("datetime,");
            ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
            sqlAppender.append(')');
        }
    }
}
