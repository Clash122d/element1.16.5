// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;

public class SumReturnTypeResolver implements FunctionReturnTypeResolver
{
    private final BasicType<Long> longType;
    private final BasicType<Double> doubleType;
    private final BasicType<BigInteger> bigIntegerType;
    private final BasicType<BigDecimal> bigDecimalType;
    
    public SumReturnTypeResolver(final TypeConfiguration typeConfiguration) {
        final BasicType<Long> longType = typeConfiguration.getBasicTypeForJavaType(Long.class);
        final BasicType<Double> doubleType = typeConfiguration.getBasicTypeForJavaType(Double.class);
        final BasicType<BigInteger> bigIntegerType = typeConfiguration.getBasicTypeForJavaType(BigInteger.class);
        final BasicType<BigDecimal> bigDecimalType = typeConfiguration.getBasicTypeForJavaType(BigDecimal.class);
        this.longType = longType;
        this.doubleType = doubleType;
        this.bigIntegerType = bigIntegerType;
        this.bigDecimalType = bigDecimalType;
    }
    
    @Override
    public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
        if (impliedType != null) {
            return impliedType;
        }
        final ReturnableType<?> argType = StandardFunctionReturnTypeResolvers.extractArgumentType(arguments, 1);
        BasicType<?> basicType;
        if (argType instanceof BasicType) {
            basicType = (BasicType)argType;
        }
        else {
            basicType = typeConfiguration.getBasicTypeForJavaType(argType.getJavaType());
            if (basicType == null) {
                return impliedType;
            }
        }
        switch (basicType.getJdbcType().getDefaultSqlTypeCode()) {
            case -6:
            case -5:
            case 4:
            case 5: {
                return this.longType;
            }
            case 6:
            case 7:
            case 8: {
                return this.doubleType;
            }
            case 2:
            case 3: {
                return (ReturnableType<?>)(BigInteger.class.isAssignableFrom(basicType.getJavaType()) ? this.bigIntegerType : this.bigDecimalType);
            }
            case 10000: {
                return basicType;
            }
            default: {
                return this.bigDecimalType;
            }
        }
    }
    
    @Override
    public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
        if (impliedTypeAccess != null) {
            final BasicValuedMapping basicValuedMapping = impliedTypeAccess.get();
            if (basicValuedMapping != null) {
                return basicValuedMapping;
            }
        }
        final BasicValuedMapping specifiedArgType = StandardFunctionReturnTypeResolvers.extractArgumentValuedMapping(arguments, 1);
        final JdbcMapping jdbcMapping = specifiedArgType.getJdbcMapping();
        switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
            case -6:
            case -5:
            case 4:
            case 5: {
                return this.longType;
            }
            case 6:
            case 7:
            case 8: {
                return this.doubleType;
            }
            case 2:
            case 3: {
                final Class<?> argTypeClass = jdbcMapping.getJavaTypeDescriptor().getJavaTypeClass();
                return (BasicValuedMapping)(BigInteger.class.isAssignableFrom(argTypeClass) ? this.bigIntegerType : this.bigDecimalType);
            }
            case 10000: {
                return (BasicValuedMapping)jdbcMapping;
            }
            default: {
                return this.bigDecimalType;
            }
        }
    }
}
