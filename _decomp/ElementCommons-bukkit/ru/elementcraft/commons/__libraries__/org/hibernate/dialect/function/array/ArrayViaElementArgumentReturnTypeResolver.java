// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;

public class ArrayViaElementArgumentReturnTypeResolver implements FunctionReturnTypeResolver
{
    public static final FunctionReturnTypeResolver DEFAULT_INSTANCE;
    public static final FunctionReturnTypeResolver DEFAULT_LIST_INSTANCE;
    public static final FunctionReturnTypeResolver VARARGS_INSTANCE;
    public static final FunctionReturnTypeResolver VARARGS_LIST_INSTANCE;
    private final boolean list;
    private final int elementIndex;
    
    private ArrayViaElementArgumentReturnTypeResolver(final boolean list, final int elementIndex) {
        this.list = list;
        this.elementIndex = elementIndex;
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
        if (this.elementIndex == -1) {
            for (final SqmTypedNode<?> argument : arguments) {
                final DomainType<?> sqmType = argument.getExpressible().getSqmType();
                if (sqmType instanceof ReturnableType) {
                    return this.list ? DdlTypeHelper.resolveListType(sqmType, typeConfiguration) : DdlTypeHelper.resolveArrayType(sqmType, typeConfiguration);
                }
            }
        }
        else {
            final DomainType<?> sqmType2 = ((SqmTypedNode)arguments.get(this.elementIndex)).getExpressible().getSqmType();
            if (sqmType2 instanceof ReturnableType) {
                return this.list ? DdlTypeHelper.resolveListType(sqmType2, typeConfiguration) : DdlTypeHelper.resolveArrayType(sqmType2, typeConfiguration);
            }
        }
        return null;
    }
    
    @Override
    public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
        return null;
    }
    
    static {
        DEFAULT_INSTANCE = new ArrayViaElementArgumentReturnTypeResolver(false, 0);
        DEFAULT_LIST_INSTANCE = new ArrayViaElementArgumentReturnTypeResolver(true, 0);
        VARARGS_INSTANCE = new ArrayViaElementArgumentReturnTypeResolver(false, -1);
        VARARGS_LIST_INSTANCE = new ArrayViaElementArgumentReturnTypeResolver(true, -1);
    }
}
