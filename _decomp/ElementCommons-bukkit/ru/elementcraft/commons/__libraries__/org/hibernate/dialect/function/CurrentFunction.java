// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class CurrentFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final String sql;
    
    public CurrentFunction(final String name, final String sql, final BasicType<?> type) {
        super(name, StandardArgumentsValidators.NO_ARGS, StandardFunctionReturnTypeResolvers.invariant(type), null);
        this.sql = sql;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        sqlAppender.appendSql(this.sql);
    }
    
    @Override
    public String getArgumentListSignature() {
        return "";
    }
    
    @Override
    public boolean alwaysIncludesParentheses() {
        return this.sql.indexOf(40) != -1;
    }
}
