// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.MultipatternSqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StringBuilderSqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Format;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderingSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmFunctionDescriptor;

public class FormatFunction extends AbstractSqmFunctionDescriptor implements FunctionRenderer
{
    private final String nativeFunctionName;
    private final boolean reversedArguments;
    private final boolean concatPattern;
    private final boolean supportsTime;
    
    public FormatFunction(final String nativeFunctionName, final TypeConfiguration typeConfiguration) {
        this(nativeFunctionName, false, true, typeConfiguration);
    }
    
    public FormatFunction(final String nativeFunctionName, final boolean reversedArguments, final boolean concatPattern, final TypeConfiguration typeConfiguration) {
        this(nativeFunctionName, reversedArguments, concatPattern, true, typeConfiguration);
    }
    
    public FormatFunction(final String nativeFunctionName, final boolean reversedArguments, final boolean concatPattern, final boolean supportsTime, final TypeConfiguration typeConfiguration) {
        super("format", new ArgumentTypesValidator(StandardArgumentsValidators.exactly(2), new FunctionParameterType[] { FunctionParameterType.TEMPORAL, FunctionParameterType.STRING }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.TEMPORAL, FunctionParameterType.STRING));
        this.nativeFunctionName = nativeFunctionName;
        this.reversedArguments = reversedArguments;
        this.concatPattern = concatPattern;
        this.supportsTime = supportsTime;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        sqlAppender.appendSql(this.nativeFunctionName);
        sqlAppender.append('(');
        final SqlAstNode expression = (SqlAstNode)sqlAstArguments.get(0);
        final SqlAstNode format = (SqlAstNode)sqlAstArguments.get(1);
        if (this.reversedArguments) {
            format.accept(walker);
            sqlAppender.append(',');
            if (!this.supportsTime && this.isTimeTemporal(expression)) {
                sqlAppender.append("date'1970-01-01'+");
            }
            expression.accept(walker);
        }
        else {
            if (!this.supportsTime && this.isTimeTemporal(expression)) {
                sqlAppender.append("date'1970-01-01'+");
            }
            expression.accept(walker);
            sqlAppender.append(',');
            format.accept(walker);
        }
        sqlAppender.append(')');
    }
    
    private boolean isTimeTemporal(final SqlAstNode expression) {
        if (expression instanceof Expression) {
            final JdbcMappingContainer expressionType = ((Expression)expression).getExpressionType();
            if (expressionType.getJdbcTypeCount() == 1) {
                switch (expressionType.getSingleJdbcMapping().getJdbcType().getDefaultSqlTypeCode()) {
                    case 92:
                    case 2013:
                    case 3007: {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        return new FormatSqmFunction<T>(this, this, arguments, impliedResultType, this.getArgumentsValidator(), this.getReturnTypeResolver(), this.concatPattern, queryEngine);
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(TEMPORAL datetime as STRING pattern)";
    }
    
    private static CaseSearchedExpression zoneOffsetSeconds(final BasicType<String> stringType, final BasicType<Integer> integerType, final Expression offsetExpression) {
        final CaseSearchedExpression caseSearchedExpression = new CaseSearchedExpression(stringType);
        caseSearchedExpression.getWhenFragments().add(new CaseSearchedExpression.WhenFragment(new ComparisonPredicate(offsetExpression, ComparisonOperator.LESS_THAN_OR_EQUAL, new QueryLiteral<Object>((Object)(-36000), integerType)), new QueryLiteral<Object>("-", stringType)));
        caseSearchedExpression.getWhenFragments().add(new CaseSearchedExpression.WhenFragment(new ComparisonPredicate(offsetExpression, ComparisonOperator.LESS_THAN, new QueryLiteral<Object>((Object)0, integerType)), new QueryLiteral<Object>("-0", stringType)));
        caseSearchedExpression.getWhenFragments().add(new CaseSearchedExpression.WhenFragment(new ComparisonPredicate(offsetExpression, ComparisonOperator.GREATER_THAN_OR_EQUAL, new QueryLiteral<Object>((Object)36000, integerType)), new QueryLiteral<Object>("+", stringType)));
        caseSearchedExpression.otherwise(new QueryLiteral<Object>("+0", stringType));
        return caseSearchedExpression;
    }
    
    protected static class FormatSqmFunction<T> extends SelfRenderingSqmFunction<T>
    {
        private final boolean supportsPatternLiterals;
        private final TypeConfiguration typeConfiguration;
        
        @Deprecated(forRemoval = true)
        public FormatSqmFunction(final SqmFunctionDescriptor descriptor, final FunctionRenderingSupport renderingSupport, final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final boolean supportsPatternLiterals, final QueryEngine queryEngine) {
            super(descriptor, renderingSupport, arguments, impliedResultType, argumentsValidator, returnTypeResolver, queryEngine.getCriteriaBuilder(), "format");
            this.supportsPatternLiterals = supportsPatternLiterals;
            this.typeConfiguration = queryEngine.getTypeConfiguration();
        }
        
        public FormatSqmFunction(final SqmFunctionDescriptor descriptor, final FunctionRenderer renderer, final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final ArgumentsValidator argumentsValidator, final FunctionReturnTypeResolver returnTypeResolver, final boolean supportsPatternLiterals, final QueryEngine queryEngine) {
            super(descriptor, renderer, arguments, impliedResultType, argumentsValidator, returnTypeResolver, queryEngine.getCriteriaBuilder(), "format");
            this.supportsPatternLiterals = supportsPatternLiterals;
            this.typeConfiguration = queryEngine.getTypeConfiguration();
        }
        
        @Override
        public ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression convertToSqlAst(final SqmToSqlAstConverter walker) {
            final List<SqlAstNode> arguments = this.resolveSqlAstArguments(this.getArguments(), walker);
            final ReturnableType<?> resultType = this.resolveResultType(walker);
            final MappingModelExpressible<?> mappingModelExpressible = (resultType == null) ? null : this.getMappingModelExpressible(walker, resultType, arguments);
            final SqlAstNode expression = arguments.get(0);
            if (expression instanceof SqlTupleContainer) {
                final SqlTuple sqlTuple = ((SqlTupleContainer)expression).getSqlTuple();
                final AbstractSqmSelfRenderingFunctionDescriptor timestampaddFunction = this.getFunction(walker, "timestampadd");
                final BasicType<Integer> integerType = this.typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER);
                arguments.set(0, this.getOffsetAdjusted(sqlTuple, timestampaddFunction, integerType));
                if (this.getArgumentsValidator() != null) {
                    this.getArgumentsValidator().validateSqlTypes(arguments, this.getFunctionName());
                }
                final Format format = arguments.get(1);
                if (format.getFormat().contains("x") || !this.supportsPatternLiterals) {
                    final AbstractSqmSelfRenderingFunctionDescriptor concatFunction = this.getFunction(walker, "concat");
                    final AbstractSqmSelfRenderingFunctionDescriptor substringFunction = this.getFunction(walker, "substring", 3);
                    final BasicType<String> stringType = this.typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING);
                    final Dialect dialect = walker.getCreationContext().getSessionFactory().getJdbcServices().getDialect();
                    ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression formatExpression = null;
                    final StringBuilder sb = new StringBuilder();
                    final StringBuilderSqlAppender sqlAppender = new StringBuilderSqlAppender(sb);
                    String delimiter;
                    if (this.supportsPatternLiterals) {
                        dialect.appendDatetimeFormat(sqlAppender, "'a'");
                        delimiter = sb.substring().replace("''", "'");
                    }
                    else {
                        delimiter = "";
                    }
                    final String[] chunks = StringHelper.splitFull("'", format.getFormat());
                    final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression offsetExpression = (ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression)sqlTuple.getExpressions().get(1);
                    for (int i = 0; i < chunks.length; i += 2) {
                        final String[] fullParts = StringHelper.splitFull("xxx", chunks[i]);
                        for (int j = 0; j < fullParts.length; ++j) {
                            if (!fullParts[j].isEmpty()) {
                                final String[] mediumParts = StringHelper.splitFull("xx", fullParts[j]);
                                for (int k = 0; k < mediumParts.length; ++k) {
                                    if (!mediumParts[k].isEmpty()) {
                                        final String[] smallParts = StringHelper.splitFull("x", mediumParts[k]);
                                        for (int l = 0; l < smallParts.length; ++l) {
                                            if (!smallParts[l].isEmpty()) {
                                                sb.setLength();
                                                dialect.appendDatetimeFormat(sqlAppender, smallParts[l]);
                                                final String formatPart = sb.toString();
                                                if (this.supportsPatternLiterals) {
                                                    formatExpression = this.concat(concatFunction, stringType, formatExpression, new QueryLiteral<Object>(formatPart, stringType));
                                                }
                                                else {
                                                    formatExpression = this.concat(concatFunction, stringType, formatExpression, new SelfRenderingFunctionSqlAstExpression(this.getFunctionName(), this.getFunctionRenderer(), List.of(arguments.get(0), new QueryLiteral<Object>(formatPart, stringType)), resultType, mappingModelExpressible));
                                                }
                                                if (l + 1 < smallParts.length) {
                                                    formatExpression = this.concatAsLiteral(concatFunction, stringType, delimiter, formatExpression, this.createSmallOffset(concatFunction, substringFunction, stringType, integerType, offsetExpression));
                                                }
                                            }
                                        }
                                        if (k + 1 < mediumParts.length) {
                                            formatExpression = this.concatAsLiteral(concatFunction, stringType, delimiter, formatExpression, this.createMediumOffset(concatFunction, substringFunction, stringType, integerType, offsetExpression));
                                        }
                                    }
                                }
                                if (j + 1 < fullParts.length) {
                                    formatExpression = this.concatAsLiteral(concatFunction, stringType, delimiter, formatExpression, this.createFullOffset(concatFunction, stringType, integerType, offsetExpression));
                                }
                            }
                        }
                        if (i + 1 < chunks.length) {
                            String formatLiteralPart;
                            if (this.supportsPatternLiterals) {
                                sb.setLength();
                                dialect.appendDatetimeFormat((SqlAppender)sqlAppender, "'" + chunks[i + 1]);
                                formatLiteralPart = sb.toString().replace("''", "'");
                            }
                            else {
                                formatLiteralPart = chunks[i + 1];
                            }
                            formatExpression = this.concat(concatFunction, stringType, formatExpression, new QueryLiteral<Object>(formatLiteralPart, stringType));
                        }
                    }
                    if (!this.supportsPatternLiterals) {
                        return formatExpression;
                    }
                    arguments.set(1, formatExpression);
                }
            }
            else {
                if (this.getArgumentsValidator() != null) {
                    this.getArgumentsValidator().validateSqlTypes(arguments, this.getFunctionName());
                }
                if (!this.supportsPatternLiterals) {
                    final AbstractSqmSelfRenderingFunctionDescriptor concatFunction2 = this.getFunction(walker, "concat");
                    final BasicType<String> stringType2 = this.typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING);
                    ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression formatExpression2 = null;
                    final Format format = arguments.get(1);
                    final String[] chunks2 = StringHelper.splitFull("'", format.getFormat());
                    for (int m = 0; m < chunks2.length; m += 2) {
                        formatExpression2 = this.concat(concatFunction2, stringType2, formatExpression2, new SelfRenderingFunctionSqlAstExpression(this.getFunctionName(), this.getFunctionRenderer(), List.of(arguments.get(0), new Format(chunks2[m])), resultType, mappingModelExpressible));
                        if (m + 1 < chunks2.length) {
                            formatExpression2 = this.concat(concatFunction2, stringType2, formatExpression2, new QueryLiteral<Object>(chunks2[m + 1], stringType2));
                        }
                    }
                    return formatExpression2;
                }
            }
            return new SelfRenderingFunctionSqlAstExpression(this.getFunctionName(), this.getFunctionRenderer(), arguments, resultType, mappingModelExpressible);
        }
        
        private AbstractSqmSelfRenderingFunctionDescriptor getFunction(final SqmToSqlAstConverter walker, final String name) {
            return (AbstractSqmSelfRenderingFunctionDescriptor)walker.getCreationContext().getSessionFactory().getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor(name);
        }
        
        private AbstractSqmSelfRenderingFunctionDescriptor getFunction(final SqmToSqlAstConverter walker, final String name, final int argumentCount) {
            final SqmFunctionDescriptor functionDescriptor = walker.getCreationContext().getSessionFactory().getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor(name);
            if (functionDescriptor instanceof MultipatternSqmFunctionDescriptor) {
                return (AbstractSqmSelfRenderingFunctionDescriptor)((MultipatternSqmFunctionDescriptor)functionDescriptor).getFunction(argumentCount);
            }
            return (AbstractSqmSelfRenderingFunctionDescriptor)functionDescriptor;
        }
        
        private SqlAstNode getOffsetAdjusted(final SqlTuple sqlTuple, final AbstractSqmSelfRenderingFunctionDescriptor timestampaddFunction, final BasicType<Integer> integerType) {
            final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression instantExpression = (ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression)sqlTuple.getExpressions().get(0);
            final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression offsetExpression = (ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression)sqlTuple.getExpressions().get(1);
            return new SelfRenderingFunctionSqlAstExpression("timestampadd", timestampaddFunction, List.of(new DurationUnit(TemporalUnit.SECOND, integerType), offsetExpression, instantExpression), (ReturnableType<?>)instantExpression.getExpressionType(), instantExpression.getExpressionType());
        }
        
        private ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression createFullOffset(final AbstractSqmSelfRenderingFunctionDescriptor concatFunction, final BasicType<String> stringType, final BasicType<Integer> integerType, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression offsetExpression) {
            if (offsetExpression.getExpressionType().getSingleJdbcMapping().getJdbcType().isString()) {
                return offsetExpression;
            }
            final CaseSearchedExpression caseSearchedExpression = FormatFunction.zoneOffsetSeconds(stringType, integerType, offsetExpression);
            final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression hours = this.getHours(integerType, offsetExpression);
            final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression minutes = this.getMinutes(integerType, offsetExpression);
            final CaseSearchedExpression minuteStart = new CaseSearchedExpression(stringType);
            minuteStart.getWhenFragments().add(new CaseSearchedExpression.WhenFragment(new BetweenPredicate(minutes, new QueryLiteral<Object>((Object)(-9), integerType), new QueryLiteral<Object>((Object)9, integerType), false, null), new QueryLiteral<Object>(":0", stringType)));
            minuteStart.otherwise(new QueryLiteral<Object>(":", stringType));
            return this.concat(concatFunction, stringType, this.concat(concatFunction, stringType, this.concat(concatFunction, stringType, caseSearchedExpression, hours), minuteStart), minutes);
        }
        
        private ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression createMediumOffset(final AbstractSqmSelfRenderingFunctionDescriptor concatFunction, final AbstractSqmSelfRenderingFunctionDescriptor substringFunction, final BasicType<String> stringType, final BasicType<Integer> integerType, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression offsetExpression) {
            if (offsetExpression.getExpressionType().getSingleJdbcMapping().getJdbcType().isString()) {
                return this.concat(concatFunction, stringType, this.createSmallOffset(concatFunction, substringFunction, stringType, integerType, offsetExpression), new SelfRenderingFunctionSqlAstExpression("substring", substringFunction, List.of(offsetExpression, new QueryLiteral<Object>((Object)4, integerType), new QueryLiteral<Object>((Object)6, integerType)), stringType, stringType));
            }
            final CaseSearchedExpression caseSearchedExpression = FormatFunction.zoneOffsetSeconds(stringType, integerType, offsetExpression);
            final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression hours = this.getHours(integerType, offsetExpression);
            final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression minutes = this.getMinutes(integerType, offsetExpression);
            final CaseSearchedExpression minuteStart = new CaseSearchedExpression(stringType);
            minuteStart.getWhenFragments().add(new CaseSearchedExpression.WhenFragment(new BetweenPredicate(minutes, new QueryLiteral<Object>((Object)(-9), integerType), new QueryLiteral<Object>((Object)9, integerType), false, null), new QueryLiteral<Object>("0", stringType)));
            minuteStart.otherwise(new QueryLiteral<Object>("", stringType));
            return this.concat(concatFunction, stringType, this.concat(concatFunction, stringType, this.concat(concatFunction, stringType, caseSearchedExpression, hours), minuteStart), minutes);
        }
        
        private ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression createSmallOffset(final AbstractSqmSelfRenderingFunctionDescriptor concatFunction, final AbstractSqmSelfRenderingFunctionDescriptor substringFunction, final BasicType<String> stringType, final BasicType<Integer> integerType, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression offsetExpression) {
            if (offsetExpression.getExpressionType().getSingleJdbcMapping().getJdbcType().isString()) {
                return new SelfRenderingFunctionSqlAstExpression("substring", substringFunction, List.of(offsetExpression, new QueryLiteral<Object>((Object)1, integerType), new QueryLiteral<Object>((Object)4, integerType)), stringType, stringType);
            }
            final CaseSearchedExpression caseSearchedExpression = FormatFunction.zoneOffsetSeconds(stringType, integerType, offsetExpression);
            final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression hours = this.getHours(integerType, offsetExpression);
            return this.concat(concatFunction, stringType, caseSearchedExpression, hours);
        }
        
        private ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression concatAsLiteral(final AbstractSqmSelfRenderingFunctionDescriptor concatFunction, final BasicType<String> stringType, final String delimiter, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression expression, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression expression2) {
            return this.concat(concatFunction, stringType, this.concat(concatFunction, stringType, this.concat(concatFunction, stringType, expression, new QueryLiteral<Object>(delimiter, stringType)), expression2), new QueryLiteral<Object>(delimiter, stringType));
        }
        
        private ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression concat(final AbstractSqmSelfRenderingFunctionDescriptor concatFunction, final BasicType<String> stringType, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression expression, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression expression2) {
            if (expression == null) {
                return expression2;
            }
            if (expression instanceof SelfRenderingFunctionSqlAstExpression && "concat".equals(((SelfRenderingFunctionSqlAstExpression)expression).getFunctionName())) {
                final List<SqlAstNode> list = (List<SqlAstNode>)((SelfRenderingFunctionSqlAstExpression)expression).getArguments();
                final SqlAstNode lastOperand = list.get(list.size() - 1);
                if (expression2 instanceof QueryLiteral && lastOperand instanceof QueryLiteral) {
                    list.set(list.size() - 1, new QueryLiteral<Object>(((QueryLiteral)lastOperand).getLiteralValue().toString() + ((QueryLiteral)expression2).getLiteralValue().toString(), (SqlExpressible)stringType));
                }
                else {
                    list.add(expression2);
                }
                return expression;
            }
            if (expression2 instanceof SelfRenderingFunctionSqlAstExpression && "concat".equals(((SelfRenderingFunctionSqlAstExpression)expression2).getFunctionName())) {
                final List<SqlAstNode> list = (List<SqlAstNode>)((SelfRenderingFunctionSqlAstExpression)expression2).getArguments();
                final SqlAstNode firstOperand = list.get(0);
                if (expression instanceof QueryLiteral && firstOperand instanceof QueryLiteral) {
                    list.set(list.size() - 1, new QueryLiteral<Object>(((QueryLiteral)expression).getLiteralValue().toString() + ((QueryLiteral)firstOperand).getLiteralValue().toString(), (SqlExpressible)stringType));
                }
                else {
                    list.add(0, expression);
                }
                return expression2;
            }
            if (expression instanceof QueryLiteral && expression2 instanceof QueryLiteral) {
                return new QueryLiteral<Object>(((QueryLiteral)expression).getLiteralValue().toString() + ((QueryLiteral)expression2).getLiteralValue().toString(), (SqlExpressible)stringType);
            }
            final List<ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression> list2 = new ArrayList<ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression>(2);
            list2.add(expression);
            list2.add(expression2);
            return new SelfRenderingFunctionSqlAstExpression("concat", concatFunction, list2, stringType, stringType);
        }
        
        private ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression getHours(final BasicType<Integer> integerType, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression offsetExpression) {
            return new BinaryArithmeticExpression(offsetExpression, BinaryArithmeticOperator.DIVIDE_PORTABLE, new QueryLiteral<Object>((Object)3600, integerType), integerType);
        }
        
        private ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression getMinutes(final BasicType<Integer> integerType, final ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression offsetExpression) {
            return new BinaryArithmeticExpression(new BinaryArithmeticExpression(offsetExpression, BinaryArithmeticOperator.MODULO, new QueryLiteral<Object>((Object)3600, integerType), integerType), BinaryArithmeticOperator.DIVIDE_PORTABLE, new QueryLiteral<Object>((Object)60, integerType), integerType);
        }
    }
}
