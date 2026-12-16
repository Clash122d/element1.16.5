// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;

public class ArrayIncludesArgumentTypeResolver implements FunctionArgumentTypeResolver
{
    public static final FunctionArgumentTypeResolver INSTANCE;
    
    @Override
    public MappingModelExpressible<?> resolveFunctionArgumentType(final SqmFunction<?> function, final int argumentIndex, final SqmToSqlAstConverter converter) {
        if (argumentIndex == 0) {
            final SqmTypedNode<?> node = (SqmTypedNode<?>)function.getArguments().get(1);
            if (node instanceof SqmExpression) {
                return converter.determineValueMapping((SqmExpression)node);
            }
        }
        else if (argumentIndex == 1) {
            final SqmTypedNode<?> node = (SqmTypedNode<?>)function.getArguments().get(0);
            if (node instanceof SqmExpression) {
                return converter.determineValueMapping((SqmExpression)node);
            }
        }
        return null;
    }
    
    static {
        INSTANCE = new ArrayIncludesArgumentTypeResolver();
    }
}
