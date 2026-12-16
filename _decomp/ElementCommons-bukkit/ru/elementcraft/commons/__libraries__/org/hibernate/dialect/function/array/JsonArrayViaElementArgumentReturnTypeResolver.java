// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DelegatingJdbcTypeIndicators;
import java.lang.reflect.Type;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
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

public class JsonArrayViaElementArgumentReturnTypeResolver implements FunctionReturnTypeResolver
{
    public static final FunctionReturnTypeResolver INSTANCE;
    
    private JsonArrayViaElementArgumentReturnTypeResolver() {
    }
    
    @Override
    public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
        if (converter != null) {
            if (converter.isInTypeInference()) {
                return null;
            }
            final MappingModelExpressible<?> inferredType = converter.resolveFunctionImpliedReturnType();
            if (inferredType != null) {
                if (inferredType instanceof ReturnableType) {
                    return (ReturnableType)inferredType;
                }
                if (inferredType instanceof BasicValuedMapping) {
                    return (ReturnableType)((BasicValuedMapping)inferredType).getJdbcMapping();
                }
            }
        }
        if (impliedType != null) {
            return impliedType;
        }
        for (final SqmTypedNode<?> argument : arguments) {
            final DomainType<?> sqmType = argument.getExpressible().getSqmType();
            if (sqmType instanceof ReturnableType) {
                return resolveJsonArrayType(sqmType, typeConfiguration);
            }
        }
        return null;
    }
    
    @Override
    public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
        return null;
    }
    
    public static BasicType<?> resolveJsonArrayType(final DomainType<?> elementType, final TypeConfiguration typeConfiguration) {
        final BasicPluralJavaType<Object> arrayJavaType = (BasicPluralJavaType)typeConfiguration.getJavaTypeRegistry().getDescriptor(Array.newInstance(elementType.getBindableJavaType(), 0).getClass());
        final Dialect dialect = typeConfiguration.getCurrentBaseSqlTypeIndicators().getDialect();
        final JdbcTypeIndicators jdbcTypeIndicators = new DelegatingJdbcTypeIndicators(typeConfiguration.getCurrentBaseSqlTypeIndicators()) {
            @Override
            public Integer getExplicitJdbcTypeCode() {
                return 3001;
            }
        };
        return arrayJavaType.resolveType(typeConfiguration, dialect, (BasicType)elementType, null, jdbcTypeIndicators);
    }
    
    static {
        INSTANCE = new JsonArrayViaElementArgumentReturnTypeResolver();
    }
}
