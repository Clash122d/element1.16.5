// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.FakeSqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;

public interface FunctionReturnTypeResolver
{
    @Deprecated(forRemoval = true)
    default ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
        return this.resolveFunctionReturnType(impliedType, new FakeSqmToSqlAstConverter(null), arguments, typeConfiguration);
    }
    
    @Deprecated(forRemoval = true)
    default ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final Supplier<MappingModelExpressible<?>> inferredTypeSupplier, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
        return this.resolveFunctionReturnType(impliedType, new FakeSqmToSqlAstConverter(null) {
            @Override
            public MappingModelExpressible<?> resolveFunctionImpliedReturnType() {
                return inferredTypeSupplier.get();
            }
        }, arguments, typeConfiguration);
    }
    
    default ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
        Object inferredTypeSupplier;
        if (converter == null) {
            inferredTypeSupplier = (() -> null);
        }
        else {
            Objects.requireNonNull(converter);
            inferredTypeSupplier = converter::resolveFunctionImpliedReturnType;
        }
        return this.resolveFunctionReturnType(impliedType, (Supplier<MappingModelExpressible<?>>)inferredTypeSupplier, arguments, typeConfiguration);
    }
    
    BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> p0, final List<? extends SqlAstNode> p1);
    
    default String getReturnType() {
        return "";
    }
}
