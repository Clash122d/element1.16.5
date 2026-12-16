// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.NullSqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SqlTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;

public class StandardFunctionReturnTypeResolvers
{
    private StandardFunctionReturnTypeResolvers() {
    }
    
    public static FunctionReturnTypeResolver invariant(final BasicType<?> invariantType) {
        if (invariantType == null) {
            throw new IllegalArgumentException("Passed `invariantType` for function return cannot be null");
        }
        return new FunctionReturnTypeResolver() {
            @Override
            public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
                return StandardFunctionReturnTypeResolvers.isAssignableTo(invariantType, impliedType) ? impliedType : invariantType;
            }
            
            @Override
            public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
                return StandardFunctionReturnTypeResolvers.useImpliedTypeIfPossible(invariantType, impliedTypeAccess.get());
            }
            
            @Override
            public String getReturnType() {
                return invariantType.getJavaType().getSimpleName();
            }
        };
    }
    
    public static FunctionReturnTypeResolver useArgType(final int argPosition) {
        return new FunctionReturnTypeResolver() {
            @Override
            public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
                final ReturnableType<?> argType = StandardFunctionReturnTypeResolvers.extractArgumentType(arguments, argPosition);
                return StandardFunctionReturnTypeResolvers.isAssignableTo(argType, impliedType) ? impliedType : argType;
            }
            
            @Override
            public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
                final BasicValuedMapping specifiedArgType = StandardFunctionReturnTypeResolvers.extractArgumentValuedMapping(arguments, argPosition);
                return StandardFunctionReturnTypeResolvers.useImpliedTypeIfPossible(specifiedArgType, impliedTypeAccess.get());
            }
        };
    }
    
    public static FunctionReturnTypeResolver useFirstNonNull() {
        return new FunctionReturnTypeResolver() {
            @Override
            public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
                for (final SqlAstNode arg : arguments) {
                    if (!(arg instanceof Expression)) {
                        continue;
                    }
                    final JdbcMappingContainer nodeType = ((Expression)arg).getExpressionType();
                    if (nodeType instanceof BasicValuedMapping) {
                        final BasicValuedMapping argType = (BasicValuedMapping)nodeType;
                        return StandardFunctionReturnTypeResolvers.useImpliedTypeIfPossible(argType, impliedTypeAccess.get());
                    }
                }
                return impliedTypeAccess.get();
            }
            
            @Override
            public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
                for (int i = 0; i < arguments.size(); ++i) {
                    if (arguments.get(i) != null) {
                        final ReturnableType<?> argType = StandardFunctionReturnTypeResolvers.extractArgumentType(arguments, i + 1);
                        if (argType != null) {
                            return StandardFunctionReturnTypeResolvers.isAssignableTo(argType, impliedType) ? impliedType : argType;
                        }
                    }
                }
                return impliedType;
            }
        };
    }
    
    @Internal
    public static boolean isAssignableTo(final ReturnableType<?> defined, final ReturnableType<?> implied) {
        return implied != null && (defined == null || (implied instanceof BasicType && defined instanceof BasicType && isAssignableTo(((BasicType)defined).getJdbcMapping(), ((BasicType)implied).getJdbcMapping())));
    }
    
    @Internal
    public static boolean isAssignableTo(final JdbcMapping defined, final JdbcMapping implied) {
        final int impliedTypeCode = implied.getJdbcType().getDefaultSqlTypeCode();
        final int definedTypeCode = defined.getJdbcType().getDefaultSqlTypeCode();
        return impliedTypeCode == definedTypeCode || (SqlTypes.isNumericType(impliedTypeCode) && SqlTypes.isNumericType(definedTypeCode)) || (SqlTypes.isCharacterOrClobType(impliedTypeCode) && SqlTypes.isCharacterOrClobType(definedTypeCode));
    }
    
    @Internal
    public static BasicValuedMapping useImpliedTypeIfPossible(final BasicValuedMapping defined, final BasicValuedMapping implied) {
        if (defined == null) {
            return implied;
        }
        if (implied == null) {
            return defined;
        }
        return areCompatible(defined, implied) ? implied : defined;
    }
    
    private static boolean areCompatible(final BasicValuedMapping defined, final BasicValuedMapping implied) {
        return defined == null || implied == null || defined.getJdbcMapping() == null || implied.getJdbcMapping() == null || isAssignableTo(defined.getJdbcMapping(), implied.getJdbcMapping());
    }
    
    public static ReturnableType<?> extractArgumentType(final List<? extends SqmTypedNode<?>> arguments, final int position) {
        final SqmTypedNode<?> specifiedArgument = (SqmTypedNode<?>)arguments.get(position - 1);
        final SqmExpressible<?> specifiedArgType = getArgumentExpressible(specifiedArgument);
        if (specifiedArgType == null || specifiedArgType instanceof NullSqmExpressible) {
            return null;
        }
        if (!(specifiedArgType instanceof ReturnableType)) {
            throw new FunctionArgumentException(String.format(Locale.ROOT, "Function argument [%s] of type [%s] at specified position [%d] in call arguments was not typed as an allowable function return type", specifiedArgument, specifiedArgType, position));
        }
        return (ReturnableType)specifiedArgType;
    }
    
    private static SqmExpressible<?> getArgumentExpressible(final SqmTypedNode<?> specifiedArgument) {
        final SqmExpressible<?> expressible = specifiedArgument.getExpressible();
        return (expressible != null) ? expressible.getSqmType() : null;
    }
    
    public static JdbcMapping extractArgumentJdbcMapping(final TypeConfiguration typeConfiguration, final List<? extends SqmTypedNode<?>> arguments, final int position) {
        final SqmTypedNode<?> specifiedArgument = (SqmTypedNode<?>)arguments.get(position - 1);
        final SqmExpressible<?> specifiedArgType = specifiedArgument.getNodeType();
        if (specifiedArgType instanceof BasicType) {
            return ((BasicType)specifiedArgType).getJdbcMapping();
        }
        final BasicType<?> basicType = typeConfiguration.getBasicTypeForJavaType(specifiedArgType.getExpressibleJavaType().getJavaTypeClass());
        if (basicType == null) {
            throw new FunctionArgumentException(String.format(Locale.ROOT, "Function argument [%s] of type [%s] at specified position [%d] in call arguments was not typed as basic type", specifiedArgument, specifiedArgType, position));
        }
        return basicType.getJdbcMapping();
    }
    
    public static BasicValuedMapping extractArgumentValuedMapping(final List<? extends SqlAstNode> arguments, final int position) {
        final SqlAstNode specifiedArgument = (SqlAstNode)arguments.get(position - 1);
        final JdbcMappingContainer specifiedArgType = (specifiedArgument instanceof Expression) ? ((Expression)specifiedArgument).getExpressionType() : null;
        if (specifiedArgType instanceof BasicValuedMapping) {
            return (BasicValuedMapping)specifiedArgType;
        }
        throw new FunctionArgumentException(String.format(Locale.ROOT, "Function argument [%s] at specified position [%d] in call arguments was not typed as an allowable function return type", specifiedArgument, position));
    }
}
