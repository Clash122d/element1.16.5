// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;

public class ArrayAndElementArgumentTypeResolver implements FunctionArgumentTypeResolver
{
    public static final FunctionArgumentTypeResolver DEFAULT_INSTANCE;
    private final int arrayIndex;
    private final int[] elementIndexes;
    
    public ArrayAndElementArgumentTypeResolver(final int arrayIndex, final int... elementIndexes) {
        this.arrayIndex = arrayIndex;
        this.elementIndexes = elementIndexes;
    }
    
    @Override
    public MappingModelExpressible<?> resolveFunctionArgumentType(final SqmFunction<?> function, final int argumentIndex, final SqmToSqlAstConverter converter) {
        if (argumentIndex == this.arrayIndex) {
            for (final int elementIndex : this.elementIndexes) {
                final SqmTypedNode<?> node = (SqmTypedNode<?>)function.getArguments().get(elementIndex);
                if (node instanceof SqmExpression) {
                    final MappingModelExpressible<?> expressible = converter.determineValueMapping((SqmExpression)node);
                    if (expressible != null) {
                        return DdlTypeHelper.resolveArrayType((DomainType<?>)expressible.getSingleJdbcMapping(), converter.getCreationContext().getSessionFactory().getTypeConfiguration());
                    }
                }
            }
        }
        else if (ArrayHelper.contains(this.elementIndexes, argumentIndex)) {
            final SqmTypedNode<?> node2 = (SqmTypedNode<?>)function.getArguments().get(this.arrayIndex);
            if (node2 instanceof SqmExpression) {
                final MappingModelExpressible<?> expressible2 = converter.determineValueMapping((SqmExpression)node2);
                if (expressible2 != null && expressible2.getSingleJdbcMapping() instanceof BasicPluralType) {
                    return ((BasicPluralType)expressible2.getSingleJdbcMapping()).getElementType();
                }
            }
        }
        return null;
    }
    
    static {
        DEFAULT_INSTANCE = new ArrayAndElementArgumentTypeResolver(0, new int[] { 1 });
    }
}
