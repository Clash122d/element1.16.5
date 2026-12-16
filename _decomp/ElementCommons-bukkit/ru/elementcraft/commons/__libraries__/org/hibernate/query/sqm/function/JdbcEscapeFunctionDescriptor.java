// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;

public class JdbcEscapeFunctionDescriptor extends AbstractSqmFunctionDescriptor
{
    private final SqmFunctionDescriptor wrapped;
    
    public JdbcEscapeFunctionDescriptor(final String name, final SqmFunctionDescriptor wrapped) {
        super(name);
        this.wrapped = wrapped;
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final SelfRenderingSqmFunction<T> delegate = this.wrapped.generateSqmExpression(arguments, impliedResultType, queryEngine);
        return new SelfRenderingSqmFunction<T>(this, (sqlAppender, sqlAstArguments, returnType, walker) -> {
            sqlAppender.appendSql("{fn ");
            delegate.getFunctionRenderer().render(sqlAppender, sqlAstArguments, returnType, walker);
            sqlAppender.appendSql("}");
        }, arguments, impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
}
