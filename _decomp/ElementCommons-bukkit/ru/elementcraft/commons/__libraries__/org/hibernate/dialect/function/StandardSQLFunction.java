// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.NamedSqmFunctionDescriptor;

public class StandardSQLFunction extends NamedSqmFunctionDescriptor
{
    private final BasicTypeReference<?> type;
    
    public StandardSQLFunction(final String name) {
        this(name, (BasicTypeReference<?>)null);
    }
    
    public StandardSQLFunction(final String name, final BasicTypeReference<?> type) {
        this(name, true, type);
    }
    
    public StandardSQLFunction(final String name, final boolean useParentheses, final BasicTypeReference<?> type) {
        super(name, useParentheses, null, new FunctionReturnTypeResolver() {
            @Override
            public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
                return (type == null) ? null : typeConfiguration.getBasicTypeRegistry().resolve(type);
            }
            
            @Override
            public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
                return (type == null || impliedTypeAccess == null) ? null : impliedTypeAccess.get();
            }
        });
        this.type = type;
    }
    
    public BasicTypeReference<?> getType() {
        return this.type;
    }
}
