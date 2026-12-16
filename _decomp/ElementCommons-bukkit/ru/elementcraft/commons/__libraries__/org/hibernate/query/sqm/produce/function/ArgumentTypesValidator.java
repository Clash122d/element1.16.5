// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralNull;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTrimSpecification;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;

public class ArgumentTypesValidator implements ArgumentsValidator
{
    final ArgumentsValidator delegate;
    private final FunctionParameterType[] types;
    
    public ArgumentTypesValidator(ArgumentsValidator delegate, final FunctionParameterType... types) {
        this.types = types;
        if (delegate == null) {
            delegate = StandardArgumentsValidators.exactly(types.length);
        }
        this.delegate = delegate;
    }
    
    @Override
    public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        this.delegate.validate(arguments, functionName, typeConfiguration);
        int count = 0;
        for (final SqmTypedNode<?> argument : arguments) {
            final SqmExpressible<?> nodeType = argument.getNodeType();
            final FunctionParameterType type = (count < this.types.length) ? this.types[count++] : this.types[this.types.length - 1];
            if (nodeType != null && type != FunctionParameterType.ANY) {
                final JavaType<?> javaType = nodeType.getRelationalJavaType();
                if (javaType != null) {
                    this.checkArgumentType(functionName, count, argument, type, javaType);
                }
                switch (type) {
                    case TEMPORAL_UNIT: {
                        if (!(argument instanceof SqmExtractUnit) && !(argument instanceof SqmDurationUnit)) {
                            throwError(type, Object.class, null, functionName, count);
                            continue;
                        }
                        continue;
                    }
                    case TRIM_SPEC: {
                        if (!(argument instanceof SqmTrimSpecification)) {
                            throwError(type, Object.class, null, functionName, count);
                            continue;
                        }
                        continue;
                    }
                    case COLLATION: {
                        if (!(argument instanceof SqmCollation)) {
                            throwError(type, Object.class, null, functionName, count);
                            continue;
                        }
                        continue;
                    }
                    case NO_UNTYPED: {
                        if (argument instanceof SqmLiteralNull) {
                            throw new FunctionArgumentException(String.format("Parameter %d of function '%s()' does not permit untyped expressions like null literals. Please cast the expression to a type", count, functionName));
                        }
                        continue;
                    }
                }
            }
        }
    }
    
    private void checkArgumentType(final String functionName, final int count, final SqmTypedNode<?> argument, final FunctionParameterType type, final JavaType<?> javaType) {
        if (!JavaTypeHelper.isUnknown(javaType)) {
            final DomainType<?> domainType = argument.getExpressible().getSqmType();
            if (domainType instanceof JdbcMapping) {
                final JdbcMapping jdbcMapping = (JdbcMapping)domainType;
                checkArgumentType(count, functionName, type, jdbcMapping.getJdbcType(), javaType.getJavaTypeClass());
            }
        }
    }
    
    @Override
    public void validateSqlTypes(final List<? extends SqlAstNode> arguments, final String functionName) {
        int count = 0;
        for (final SqlAstNode argument : arguments) {
            if (argument instanceof Expression) {
                final Expression expression = (Expression)argument;
                final JdbcMappingContainer expressionType = expression.getExpressionType();
                if (expressionType == null) {
                    continue;
                }
                if (isUnknownExpressionType(expressionType)) {
                    count += expressionType.getJdbcTypeCount();
                }
                else {
                    count = this.validateArgument(count, expressionType, functionName);
                }
            }
        }
    }
    
    private static boolean isUnknownExpressionType(final JdbcMappingContainer expressionType) {
        return expressionType instanceof JavaObjectType || (expressionType instanceof BasicType && JavaTypeHelper.isUnknown(((BasicType)expressionType).getJavaTypeDescriptor()));
    }
    
    private int validateArgument(int paramNumber, final JdbcMappingContainer expressionType, final String functionName) {
        for (int jdbcTypeCount = expressionType.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
            final JdbcMapping mapping = expressionType.getJdbcMapping(i);
            final FunctionParameterType type = (paramNumber < this.types.length) ? this.types[paramNumber++] : this.types[this.types.length - 1];
            if (type != null) {
                checkArgumentType(paramNumber, functionName, type, mapping.getJdbcType(), mapping.getJavaTypeDescriptor().getJavaType());
            }
        }
        return paramNumber;
    }
    
    private static void checkArgumentType(final int paramNumber, final String functionName, final FunctionParameterType type, final JdbcType jdbcType, final Type javaType) {
        if (!isCompatible(type, jdbcType) && (type != FunctionParameterType.COMPARABLE || !isBinaryUuid(jdbcType, javaType))) {
            throwError(type, javaType, jdbcType.getFriendlyName(), functionName, paramNumber);
        }
    }
    
    private static boolean isBinaryUuid(final JdbcType jdbcType, final Type javaType) {
        return javaType == UUID.class && jdbcType.isBinary();
    }
    
    @Internal
    private static boolean isCompatible(final FunctionParameterType type, final JdbcType jdbcType) {
        switch (type) {
            case COMPARABLE: {
                return jdbcType.isComparable();
            }
            case STRING: {
                return jdbcType.isStringLikeExcludingClob();
            }
            case STRING_OR_CLOB: {
                return jdbcType.isString();
            }
            case NUMERIC: {
                return jdbcType.isNumber();
            }
            case INTEGER: {
                return jdbcType.isInteger();
            }
            case BOOLEAN: {
                return jdbcType.isBoolean() || jdbcType.isSmallInteger();
            }
            case TEMPORAL: {
                return jdbcType.isTemporal();
            }
            case DATE: {
                return jdbcType.hasDatePart();
            }
            case TIME: {
                return jdbcType.hasTimePart();
            }
            case SPATIAL: {
                return jdbcType.isSpatial();
            }
            default: {
                return true;
            }
        }
    }
    
    private static void throwError(final FunctionParameterType type, final Type javaType, final String sqlType, final String functionName, final int paramNumber) {
        if (sqlType == null) {
            throw new FunctionArgumentException(String.format("Parameter %d of function '%s()' has type '%s', but argument is of type '%s'", paramNumber, functionName, type, javaType.getTypeName()));
        }
        throw new FunctionArgumentException(String.format("Parameter %d of function '%s()' has type '%s', but argument is of type '%s' mapped to '%s'", paramNumber, functionName, type, javaType.getTypeName(), sqlType));
    }
    
    @Override
    public String getSignature() {
        String sig = this.delegate.getSignature();
        for (int i = 0; i < this.types.length; ++i) {
            final String argName = (this.types.length == 1) ? "arg" : ("arg" + i);
            sig = sig.replace((CharSequence)argName, this.types[i] + " " + argName);
        }
        return sig;
    }
}
