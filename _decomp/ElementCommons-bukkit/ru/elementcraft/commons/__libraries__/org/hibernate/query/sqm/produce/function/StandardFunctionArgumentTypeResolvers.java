// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import java.sql.Time;
import java.sql.Date;
import java.sql.Timestamp;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public final class StandardFunctionArgumentTypeResolvers
{
    public static final FunctionArgumentTypeResolver NULL;
    public static final FunctionArgumentTypeResolver IMPLIED_RESULT_TYPE;
    public static final FunctionArgumentTypeResolver ARGUMENT_OR_IMPLIED_RESULT_TYPE;
    
    private StandardFunctionArgumentTypeResolvers() {
    }
    
    public static FunctionArgumentTypeResolver invariant(final TypeConfiguration typeConfiguration, final FunctionParameterType type) {
        final MappingModelExpressible<?> expressible = getMappingModelExpressible(typeConfiguration, type);
        return (function, argumentIndex, converter) -> expressible;
    }
    
    public static FunctionArgumentTypeResolver invariant(final TypeConfiguration typeConfiguration, final FunctionParameterType... types) {
        final MappingModelExpressible<?>[] expressibles = new MappingModelExpressible[types.length];
        for (int i = 0; i < types.length; ++i) {
            expressibles[i] = getMappingModelExpressible(typeConfiguration, types[i]);
        }
        return (function, argumentIndex, converter) -> expressibles[argumentIndex];
    }
    
    public static FunctionArgumentTypeResolver invariant(final FunctionParameterType... types) {
        return (function, argumentIndex, converter) -> getMappingModelExpressible(function.nodeBuilder().getTypeConfiguration(), types[argumentIndex]);
    }
    
    public static FunctionArgumentTypeResolver impliedOrInvariant(final TypeConfiguration typeConfiguration, final FunctionParameterType type) {
        final MappingModelExpressible<?> expressible = getMappingModelExpressible(typeConfiguration, type);
        return (function, argumentIndex, converter) -> {
            final MappingModelExpressible<?> mappingModelExpressible = converter.resolveFunctionImpliedReturnType();
            if (mappingModelExpressible != null) {
                return mappingModelExpressible;
            }
            else {
                return expressible;
            }
        };
    }
    
    public static FunctionArgumentTypeResolver argumentsOrImplied(final int... indices) {
        return (function, argumentIndex, converter) -> {
            final List arguments = function.getArguments();
            final int argumentsSize = arguments.size();
            final int length = indices.length;
            int i = 0;
            while (i < length) {
                final int index = indices[i];
                if (index < argumentIndex) {
                    if (index >= argumentsSize) {
                        break;
                    }
                    else {
                        final SqmTypedNode<?> node = (SqmTypedNode<?>)arguments.get(index);
                        if (node instanceof SqmExpression) {
                            final MappingModelExpressible<?> expressible = converter.determineValueMapping((SqmExpression<?>)node);
                            if (expressible != null) {
                                return expressible;
                            }
                        }
                        ++i;
                    }
                }
                else {
                    break;
                }
            }
            final int length2 = indices.length;
            int j = 0;
            while (j < length2) {
                final int index2 = indices[j];
                if (index2 > argumentIndex) {
                    if (index2 >= argumentsSize) {
                        break;
                    }
                    else {
                        final SqmTypedNode<?> node2 = (SqmTypedNode<?>)arguments.get(index2);
                        if (node2 instanceof SqmExpression) {
                            final MappingModelExpressible<?> expressible2 = converter.determineValueMapping((SqmExpression<?>)node2);
                            if (expressible2 != null) {
                                return expressible2;
                            }
                        }
                        ++j;
                    }
                }
                else {
                    break;
                }
            }
            return converter.resolveFunctionImpliedReturnType();
        };
    }
    
    public static FunctionArgumentTypeResolver composite(final FunctionArgumentTypeResolver... resolvers) {
        return (function, argumentIndex, converter) -> {
            final int length = resolvers.length;
            int i = 0;
            while (i < length) {
                final FunctionArgumentTypeResolver resolver = resolvers[i];
                final MappingModelExpressible<?> result = resolver.resolveFunctionArgumentType(function, argumentIndex, converter);
                if (result != null) {
                    return result;
                }
                else {
                    ++i;
                }
            }
            return null;
        };
    }
    
    public static FunctionArgumentTypeResolver byArgument(final FunctionArgumentTypeResolver... resolvers) {
        return (function, argumentIndex, converter) -> resolvers[argumentIndex].resolveFunctionArgumentType(function, argumentIndex, converter);
    }
    
    private static MappingModelExpressible<?> getMappingModelExpressible(final TypeConfiguration typeConfiguration, final FunctionParameterType type) {
        switch (type) {
            case STRING:
            case STRING_OR_CLOB: {
                return typeConfiguration.getBasicTypeForJavaType(String.class);
            }
            case NUMERIC: {
                return typeConfiguration.getBasicTypeForJavaType(BigDecimal.class);
            }
            case INTEGER: {
                return typeConfiguration.getBasicTypeForJavaType(Integer.class);
            }
            case TEMPORAL: {
                return typeConfiguration.getBasicTypeForJavaType(Timestamp.class);
            }
            case DATE: {
                return typeConfiguration.getBasicTypeForJavaType(Date.class);
            }
            case TIME: {
                return typeConfiguration.getBasicTypeForJavaType(Time.class);
            }
            case BOOLEAN: {
                return typeConfiguration.getBasicTypeForJavaType(Boolean.class);
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        NULL = ((function, argumentIndex, converter) -> null);
        IMPLIED_RESULT_TYPE = ((function, argumentIndex, converter) -> converter.resolveFunctionImpliedReturnType());
        ARGUMENT_OR_IMPLIED_RESULT_TYPE = ((function, argumentIndex, converter) -> {
            final List arguments = function.getArguments();
            final int argumentsSize = arguments.size();
            for (int i = 0; i < argumentIndex; ++i) {
                final SqmTypedNode<?> node = (SqmTypedNode<?>)arguments.get(i);
                if (node instanceof SqmExpression) {
                    final MappingModelExpressible<?> expressible = converter.determineValueMapping((SqmExpression<?>)node);
                    if (expressible != null) {
                        return expressible;
                    }
                }
            }
            for (int j = argumentIndex + 1; j < argumentsSize; ++j) {
                final SqmTypedNode<?> node2 = (SqmTypedNode<?>)arguments.get(j);
                if (node2 instanceof SqmExpression) {
                    final MappingModelExpressible<?> expressible2 = converter.determineValueMapping((SqmExpression<?>)node2);
                    if (expressible2 != null) {
                        return expressible2;
                    }
                }
            }
            return converter.resolveFunctionImpliedReturnType();
        });
    }
}
