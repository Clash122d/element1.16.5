// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SqlTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class AvgFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final SqlAstNodeRenderingMode defaultArgumentRenderingMode;
    private final CastFunction castFunction;
    private final BasicType<Double> doubleType;
    
    public AvgFunction(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqlAstNodeRenderingMode defaultArgumentRenderingMode) {
        super("avg", FunctionKind.AGGREGATE, new Validator(), new ReturnTypeResolver(typeConfiguration), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.NUMERIC));
        this.defaultArgumentRenderingMode = defaultArgumentRenderingMode;
        this.doubleType = typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.DOUBLE);
        this.castFunction = new CastFunction(dialect, dialect.getPreferredSqlTypeCodeForBoolean());
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, null, returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        final boolean caseWrapper = filter != null && !translator.supportsFilterClause();
        sqlAppender.appendSql("avg(");
        Expression arg;
        if (sqlAstArguments.get(0) instanceof Distinct) {
            sqlAppender.appendSql("distinct ");
            arg = ((Distinct)sqlAstArguments.get(0)).getExpression();
        }
        else {
            arg = (Expression)sqlAstArguments.get(0);
        }
        if (caseWrapper) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql("case when ");
            filter.accept(translator);
            translator.getCurrentClauseStack().pop();
            sqlAppender.appendSql(" then ");
            this.renderArgument(sqlAppender, translator, arg);
            sqlAppender.appendSql(" else null end)");
        }
        else {
            this.renderArgument(sqlAppender, translator, arg);
            sqlAppender.appendSql(')');
            if (filter != null) {
                translator.getCurrentClauseStack().push(Clause.WHERE);
                sqlAppender.appendSql(" filter (where ");
                filter.accept(translator);
                sqlAppender.appendSql(')');
                translator.getCurrentClauseStack().pop();
            }
        }
    }
    
    private void renderArgument(final SqlAppender sqlAppender, final SqlAstTranslator<?> translator, final Expression realArg) {
        final JdbcMapping sourceMapping = realArg.getExpressionType().getSingleJdbcMapping();
        if (sourceMapping.getJdbcType().isInteger()) {
            this.castFunction.render(sqlAppender, Arrays.asList(realArg, new CastTarget(this.doubleType)), this.doubleType, translator);
        }
        else {
            translator.render(realArg, this.defaultArgumentRenderingMode);
        }
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(NUMERIC arg)";
    }
    
    public static class Validator implements ArgumentsValidator
    {
        public static final ArgumentsValidator INSTANCE;
        
        @Override
        public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
            if (arguments.size() != 1) {
                throw new FunctionArgumentException(String.format(Locale.ROOT, "Function %s() has %d parameters, but %d arguments given", functionName, 1, arguments.size()));
            }
            final SqmTypedNode<?> argument = (SqmTypedNode<?>)arguments.get(0);
            final SqmExpressible<?> expressible = argument.getExpressible();
            final DomainType<?> domainType;
            if (expressible != null && (domainType = expressible.getSqmType()) != null) {
                final JdbcType jdbcType = getJdbcType(domainType, typeConfiguration);
                if (!isNumeric(jdbcType)) {
                    throw new FunctionArgumentException(String.format("Parameter %d of function '%s()' has type '%s', but argument is of type '%s'", 1, functionName, FunctionParameterType.NUMERIC, domainType.getTypeName()));
                }
            }
        }
        
        private static boolean isNumeric(final JdbcType jdbcType) {
            final int sqlTypeCode = jdbcType.getDefaultSqlTypeCode();
            return SqlTypes.isNumericType(sqlTypeCode) || (jdbcType instanceof ArrayJdbcType && isNumeric(((ArrayJdbcType)jdbcType).getElementJdbcType()));
        }
        
        private static JdbcType getJdbcType(final DomainType<?> domainType, final TypeConfiguration typeConfiguration) {
            if (domainType instanceof JdbcMapping) {
                return ((JdbcMapping)domainType).getJdbcType();
            }
            final JavaType<?> javaType = domainType.getExpressibleJavaType();
            if (javaType.getJavaTypeClass().isEnum()) {
                return ObjectJdbcType.INSTANCE;
            }
            return javaType.getRecommendedJdbcType(typeConfiguration.getCurrentBaseSqlTypeIndicators());
        }
        
        @Override
        public String getSignature() {
            return "(arg)";
        }
        
        static {
            INSTANCE = new Validator();
        }
    }
    
    public static class ReturnTypeResolver implements FunctionReturnTypeResolver
    {
        private final BasicType<Double> doubleType;
        
        public ReturnTypeResolver(final TypeConfiguration typeConfiguration) {
            this.doubleType = typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.DOUBLE);
        }
        
        @Override
        public BasicValuedMapping resolveFunctionReturnType(final Supplier<BasicValuedMapping> impliedTypeAccess, final List<? extends SqlAstNode> arguments) {
            final BasicValuedMapping impliedType = impliedTypeAccess.get();
            if (impliedType != null) {
                return impliedType;
            }
            final JdbcMapping jdbcMapping = ((Expression)arguments.get(0)).getExpressionType().getSingleJdbcMapping();
            if (jdbcMapping instanceof BasicPluralType) {
                return (BasicValuedMapping)jdbcMapping;
            }
            return this.doubleType;
        }
        
        @Override
        public ReturnableType<?> resolveFunctionReturnType(final ReturnableType<?> impliedType, final SqmToSqlAstConverter converter, final List<? extends SqmTypedNode<?>> arguments, final TypeConfiguration typeConfiguration) {
            final SqmExpressible<?> expressible = ((SqmTypedNode)arguments.get(0)).getExpressible();
            final DomainType<?> domainType;
            if (expressible != null && (domainType = expressible.getSqmType()) != null && domainType instanceof BasicPluralType) {
                return (ReturnableType)domainType;
            }
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.DOUBLE);
        }
    }
}
