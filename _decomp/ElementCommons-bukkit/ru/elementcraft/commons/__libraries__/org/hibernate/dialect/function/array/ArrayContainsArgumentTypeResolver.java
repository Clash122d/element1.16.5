// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;

public class ArrayContainsArgumentTypeResolver implements FunctionArgumentTypeResolver
{
    public static final FunctionArgumentTypeResolver INSTANCE;
    
    @Override
    public MappingModelExpressible<?> resolveFunctionArgumentType(final SqmFunction<?> function, final int argumentIndex, final SqmToSqlAstConverter converter) {
        if (argumentIndex == 0) {
            final SqmTypedNode<?> node = (SqmTypedNode<?>)function.getArguments().get(1);
            if (node instanceof SqmExpression) {
                final MappingModelExpressible<?> expressible = converter.determineValueMapping((SqmExpression)node);
                if (expressible != null) {
                    if (expressible.getSingleJdbcMapping() instanceof BasicPluralType) {
                        return expressible;
                    }
                    return DdlTypeHelper.resolveArrayType((DomainType<?>)expressible.getSingleJdbcMapping(), converter.getCreationContext().getSessionFactory().getTypeConfiguration());
                }
            }
        }
        else if (argumentIndex == 1) {
            final SqmTypedNode<?> nodeToResolve = (SqmTypedNode<?>)function.getArguments().get(1);
            if (nodeToResolve.getExpressible() instanceof MappingModelExpressible) {
                return null;
            }
            final SqmTypedNode<?> node2 = (SqmTypedNode<?>)function.getArguments().get(0);
            if (node2 instanceof SqmExpression) {
                final MappingModelExpressible<?> expressible2 = converter.determineValueMapping((SqmExpression)node2);
                if (expressible2 instanceof BasicPluralType) {
                    return expressible2;
                }
            }
        }
        return null;
    }
    
    static {
        INSTANCE = new ArrayContainsArgumentTypeResolver();
    }
}
