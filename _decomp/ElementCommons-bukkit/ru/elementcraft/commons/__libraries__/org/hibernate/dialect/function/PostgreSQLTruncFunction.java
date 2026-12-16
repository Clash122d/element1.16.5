// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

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

public class PostgreSQLTruncFunction extends TruncFunction
{
    private final PostgreSQLTruncRoundFunction postgreSQLTruncRoundFunction;
    
    public PostgreSQLTruncFunction(final boolean supportsTwoArguments, final TypeConfiguration typeConfiguration) {
        super("trunc(?1)", null, DatetimeTrunc.DATE_TRUNC, null, typeConfiguration);
        this.postgreSQLTruncRoundFunction = new PostgreSQLTruncRoundFunction("trunc", supportsTwoArguments);
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final List<SqmTypedNode<?>> args = new ArrayList<SqmTypedNode<?>>(arguments);
        if (arguments.size() != 2 || !(arguments.get(1) instanceof SqmExtractUnit)) {
            return this.postgreSQLTruncRoundFunction.generateSqmFunctionExpression(arguments, impliedResultType, queryEngine);
        }
        return new SelfRenderingSqmFunction<T>(this, this.datetimeRenderingSupport, args, impliedResultType, TruncArgumentsValidator.DATETIME_VALIDATOR, this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
}
