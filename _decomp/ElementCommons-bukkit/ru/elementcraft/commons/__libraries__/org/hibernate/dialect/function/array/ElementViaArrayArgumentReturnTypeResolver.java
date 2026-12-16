// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;

public class ElementViaArrayArgumentReturnTypeResolver implements FunctionReturnTypeResolver
{
    public static final FunctionReturnTypeResolver DEFAULT_INSTANCE;
    private final int arrayIndex;
    
    private ElementViaArrayArgumentReturnTypeResolver(final int arrayIndex) {
        this.arrayIndex = arrayIndex;
    }
    
    @Override
    public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
        final MappingModelExpressible<?> inferredType = (converter == null) ? null : converter.resolveFunctionImpliedReturnType();
        if (inferredType != null) {
            if (inferredType instanceof ReturnableType) {
                return (ReturnableType)inferredType;
            }
            if (inferredType instanceof BasicValuedMapping) {
                return (ReturnableType)((BasicValuedMapping)inferredType).getJdbcMapping();
            }
        }
        if (impliedType != null) {
            return impliedType;
        }
        final SqmExpressible<?> expressible = ((SqmTypedNode)arguments.get(this.arrayIndex)).getExpressible();
        final DomainType<?> type;
        if (expressible != null && (type = expressible.getSqmType()) instanceof BasicPluralType) {
            return ((BasicPluralType)type).getElementType();
        }
        return null;
    }
    
    @Override
    public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
        return null;
    }
    
    static {
        DEFAULT_INSTANCE = new ElementViaArrayArgumentReturnTypeResolver(0);
    }
}
