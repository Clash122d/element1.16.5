// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.UnknownBasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TerminalPathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmIndexAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmElementAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollectionSize;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TrimSpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmSummarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameExclusion;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEvery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFormat;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOverflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDistinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmStar;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.SqlColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.NamedSqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterLabelException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmPositionalParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmNamedParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmHqlNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.time.DateTimeException;
import java.util.Calendar;
import java.util.GregorianCalendar;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.time.ZoneOffset;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralNull;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.LiteralNumberFormatException;
import java.time.OffsetDateTime;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.Instant;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSearched;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSimple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTuple;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ParserRuleContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmUnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmByUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmToDuration;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmBinaryArithmetic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapEntryReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntitySqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFkExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmAnyValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameterizedEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInSubQueryPredicate;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmMemberOfPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmLikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAnyDiscriminatorValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AnyDiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmTruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmEmptinessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNegatablePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmJunctionPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmGroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmQualifiedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCteJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmDerivedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmDerivedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownEntityException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.QuotingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.AbstractSqmSelectQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SyntaxException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAliasedNodeRef;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiationArgument;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmTreeCreationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmAliasedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCteRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Token;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteSearchClauseKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SetOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteMaterialization;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.StrictJpaComplianceViolation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmAssignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictUpdateAction;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictClause;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmCreationProcessingStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmDmlCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPolymorphicRootDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmQueryPartCreationProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTree;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ParsingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.StandardStack;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql.HqlParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.AbstractSqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.ParameterCollector;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.ParameterDeclarationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.DotIdentifierConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.BasicTypeImpl;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql.HqlParserBaseVisitor;

public class SemanticQueryBuilder<R> extends HqlParserBaseVisitor<Object> implements SqmCreationState
{
    private static final Logger log;
    private static final Set<String> JPA_STANDARD_FUNCTIONS;
    private static final BasicTypeImpl<Object> OBJECT_BASIC_TYPE;
    private final Class<R> expectedResultType;
    private final String expectedResultTypeName;
    private final String expectedResultTypeShortName;
    private final String expectedResultEntity;
    private final SqmCreationOptions creationOptions;
    private final SqmCreationContext creationContext;
    private final String query;
    private final Stack<DotIdentifierConsumer> dotIdentifierConsumerStack;
    private final Stack<ParameterDeclarationContext> parameterDeclarationContextStack;
    private final Stack<SqmCreationProcessingState> processingStateStack;
    private final BasicDomainType<Integer> integerDomainType;
    private final JavaType<List<?>> listJavaType;
    private final JavaType<Map<?, ?>> mapJavaType;
    private ParameterCollector parameterCollector;
    private ParameterStyle parameterStyle;
    private Map<Object, AbstractSqmParameter<?>> parameters;
    private boolean isExtractingJdbcTemporalType;
    private JpaCteCriteria<?> currentPotentialRecursiveCte;
    
    public static <R> SqmStatement<R> buildSemanticModel(final HqlParser.StatementContext hqlParseTree, final Class<R> expectedResultType, final SqmCreationOptions creationOptions, final SqmCreationContext creationContext, final String query) {
        return new SemanticQueryBuilder<R>(expectedResultType, creationOptions, creationContext, query).visitStatement(hqlParseTree);
    }
    
    public SemanticQueryBuilder(final Class<R> expectedResultType, final SqmCreationOptions creationOptions, final SqmCreationContext creationContext, final String query) {
        this(expectedResultType, (expectedResultType == null) ? null : expectedResultType.getTypeName(), (expectedResultType == null) ? null : expectedResultType.getSimpleName(), null, creationOptions, creationContext, query);
    }
    
    public SemanticQueryBuilder(final String expectedResultTypeName, final String expectedResultTypeShortName, final String expectedResultEntity, final SqmCreationOptions creationOptions, final SqmCreationContext creationContext, final String query) {
        this(null, expectedResultTypeName, expectedResultTypeShortName, expectedResultEntity, creationOptions, creationContext, query);
    }
    
    public SemanticQueryBuilder(final String expectedResultTypeName, final String expectedResultTypeShortName, final Class<R> expectedResultType, final SqmCreationOptions creationOptions, final SqmCreationContext creationContext, final String query) {
        this(expectedResultType, expectedResultTypeName, expectedResultTypeShortName, null, creationOptions, creationContext, query);
    }
    
    private SemanticQueryBuilder(final Class<R> expectedResultType, final String expectedResultTypeName, final String expectedResultTypeShortName, final String expectedResultEntity, final SqmCreationOptions creationOptions, final SqmCreationContext creationContext, final String query) {
        this.parameterDeclarationContextStack = new StandardStack<ParameterDeclarationContext>(ParameterDeclarationContext.class);
        this.processingStateStack = new StandardStack<SqmCreationProcessingState>(SqmCreationProcessingState.class);
        this.expectedResultType = expectedResultType;
        this.expectedResultTypeName = expectedResultTypeName;
        this.expectedResultTypeShortName = expectedResultTypeShortName;
        this.expectedResultEntity = expectedResultEntity;
        this.creationOptions = creationOptions;
        this.creationContext = creationContext;
        this.query = query;
        this.dotIdentifierConsumerStack = new StandardStack<DotIdentifierConsumer>(DotIdentifierConsumer.class, new BasicDotIdentifierConsumer(this));
        this.parameterStyle = (creationOptions.useStrictJpaCompliance() ? ParameterStyle.UNKNOWN : ParameterStyle.MIXED);
        final TypeConfiguration typeConfiguration = creationContext.getNodeBuilder().getTypeConfiguration();
        final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
        this.integerDomainType = typeConfiguration.standardBasicTypeForJavaType(Integer.class);
        this.listJavaType = javaTypeRegistry.resolveDescriptor(List.class);
        this.mapJavaType = javaTypeRegistry.resolveDescriptor(Map.class);
    }
    
    @Override
    public SqmCreationContext getCreationContext() {
        return this.creationContext;
    }
    
    @Override
    public SqmCreationOptions getCreationOptions() {
        return this.creationOptions;
    }
    
    @Override
    public Stack<SqmCreationProcessingState> getProcessingStateStack() {
        return this.processingStateStack;
    }
    
    @Override
    public SqmStatement<R> visitStatement(final HqlParser.StatementContext ctx) {
        this.parameterDeclarationContextStack.push(() -> false);
        try {
            final ParseTree parseTree = ctx.getChild(0);
            if (parseTree instanceof HqlParser.SelectStatementContext) {
                final SqmSelectStatement<R> selectStatement = this.visitSelectStatement((HqlParser.SelectStatementContext)parseTree);
                selectStatement.getQueryPart().validateQueryStructureAndFetchOwners();
                return selectStatement;
            }
            if (parseTree instanceof HqlParser.InsertStatementContext) {
                return this.visitInsertStatement((HqlParser.InsertStatementContext)parseTree);
            }
            if (parseTree instanceof HqlParser.UpdateStatementContext) {
                return this.visitUpdateStatement((HqlParser.UpdateStatementContext)parseTree);
            }
            if (parseTree instanceof HqlParser.DeleteStatementContext) {
                return this.visitDeleteStatement((HqlParser.DeleteStatementContext)parseTree);
            }
        }
        finally {
            this.parameterDeclarationContextStack.pop();
        }
        throw new ParsingException("Unexpected statement type [not INSERT, UPDATE, DELETE or SELECT] : " + ctx.getText());
    }
    
    @Override
    public SqmSelectStatement<R> visitSelectStatement(final HqlParser.SelectStatementContext ctx) {
        final HqlParser.QueryExpressionContext queryExpressionContext = ctx.queryExpression();
        final SqmSelectStatement<R> selectStatement = new SqmSelectStatement<R>(this.creationContext.getNodeBuilder());
        this.parameterCollector = selectStatement;
        this.processingStateStack.push(new SqmQueryPartCreationProcessingStateStandardImpl(this.processingStateStack.getCurrent(), selectStatement, this));
        try {
            queryExpressionContext.accept((ParseTreeVisitor<?>)this);
        }
        finally {
            this.processingStateStack.pop();
        }
        return selectStatement;
    }
    
    @Override
    public SqmRoot<R> visitTargetEntity(final HqlParser.TargetEntityContext dmlTargetContext) {
        return new SqmRoot<R>((EntityDomainType<R>)this.visitEntityName(dmlTargetContext.entityName()), this.extractAlias(dmlTargetContext.variable()), false, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmInsertStatement<R> visitInsertStatement(final HqlParser.InsertStatementContext ctx) {
        final HqlParser.TargetEntityContext dmlTargetContext = ctx.targetEntity();
        final HqlParser.TargetFieldsContext targetFieldsSpecContext = ctx.targetFields();
        final SqmRoot<R> root = this.visitTargetEntity(dmlTargetContext);
        if (root.getModel() instanceof SqmPolymorphicRootDescriptor) {
            throw new SemanticException("Target type '" + root.getModel().getHibernateEntityName() + "' in 'insert' statement is not an entity", this.query);
        }
        final HqlParser.QueryExpressionContext queryExpressionContext = ctx.queryExpression();
        if (queryExpressionContext != null) {
            final SqmInsertSelectStatement<R> insertStatement = new SqmInsertSelectStatement<R>(root, this.creationContext.getNodeBuilder());
            this.parameterCollector = insertStatement;
            final SqmDmlCreationProcessingState processingState = new SqmDmlCreationProcessingState(insertStatement, this);
            this.processingStateStack.push(processingState);
            try {
                final SqmCreationProcessingState stateFieldsProcessingState = new SqmCreationProcessingStateImpl(insertStatement, this);
                stateFieldsProcessingState.getPathRegistry().register(root);
                this.processingStateStack.push(stateFieldsProcessingState);
                try {
                    for (final HqlParser.SimplePathContext stateFieldCtx : targetFieldsSpecContext.simplePath()) {
                        final SqmPath<?> stateField = (SqmPath<?>)this.visitSimplePath(stateFieldCtx);
                        insertStatement.addInsertTargetStateField(stateField);
                    }
                }
                finally {
                    this.processingStateStack.pop();
                }
                queryExpressionContext.accept((ParseTreeVisitor<?>)this);
                insertStatement.onConflict(this.visitConflictClause(ctx.conflictClause()));
                insertStatement.validate(this.query);
                return insertStatement;
            }
            finally {
                this.processingStateStack.pop();
            }
        }
        final SqmInsertValuesStatement<R> insertStatement2 = new SqmInsertValuesStatement<R>(root, this.creationContext.getNodeBuilder());
        this.parameterCollector = insertStatement2;
        final SqmDmlCreationProcessingState processingState = new SqmDmlCreationProcessingState(insertStatement2, this);
        this.processingStateStack.push(processingState);
        processingState.getPathRegistry().register(root);
        try {
            for (final HqlParser.SimplePathContext stateFieldCtx2 : targetFieldsSpecContext.simplePath()) {
                final SqmPath<?> stateField2 = (SqmPath<?>)this.visitSimplePath(stateFieldCtx2);
                insertStatement2.addInsertTargetStateField(stateField2);
            }
            final ArrayList<SqmValues> valuesList = new ArrayList<SqmValues>();
            final HqlParser.ValuesListContext valuesListContext = ctx.valuesList();
            for (int i = 1; i < valuesListContext.getChildCount(); i += 2) {
                final ParseTree values = valuesListContext.getChild(i);
                final ArrayList<SqmExpression<?>> valuesExpressions = new ArrayList<SqmExpression<?>>();
                final Iterator<SqmPath<?>> iterator = insertStatement2.getInsertionTargetPaths().iterator();
                for (int j = 1; j < values.getChildCount(); j += 2) {
                    final SqmPath<?> targetPath = iterator.next();
                    final String targetPathJavaType = targetPath.getJavaTypeName();
                    final boolean isEnum = targetPath.isEnum();
                    final ParseTree valuesContext = values.getChild(j);
                    final HqlParser.ExpressionContext expressionContext;
                    final Set<String> possibleEnumTypes;
                    SqmExpression<?> value;
                    if (isEnum && valuesContext.getChild(0) instanceof HqlParser.ExpressionContext && (possibleEnumTypes = this.getPossibleEnumTypes(expressionContext = (HqlParser.ExpressionContext)valuesContext.getChild(0))) != null) {
                        value = this.resolveEnumShorthandLiteral(expressionContext, this.getPossibleEnumValue(expressionContext), targetPathJavaType, possibleEnumTypes);
                    }
                    else {
                        value = valuesContext.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
                    }
                    valuesExpressions.add(value);
                }
                valuesList.add(new SqmValues(valuesExpressions));
            }
            insertStatement2.values(valuesList);
            insertStatement2.onConflict(this.visitConflictClause(ctx.conflictClause()));
            insertStatement2.validate(this.query);
            return insertStatement2;
        }
        finally {
            this.processingStateStack.pop();
        }
    }
    
    @Override
    public SqmConflictClause<R> visitConflictClause(final HqlParser.ConflictClauseContext ctx) {
        if (ctx == null) {
            return null;
        }
        final SqmCreationProcessingState processingState = this.processingStateStack.getCurrent();
        final SqmInsertStatement<R> statement = (SqmInsertStatement)processingState.getProcessingQuery();
        final SqmConflictClause<R> conflictClause = new SqmConflictClause<R>(statement);
        final HqlParser.ConflictTargetContext conflictTargetContext = ctx.conflictTarget();
        if (conflictTargetContext != null) {
            final HqlParser.IdentifierContext identifierCtx = conflictTargetContext.identifier();
            if (identifierCtx != null) {
                conflictClause.conflictOnConstraint(this.visitIdentifier(identifierCtx));
            }
            else {
                final List<SqmPath<?>> constraintAttributes = new ArrayList<SqmPath<?>>();
                for (final HqlParser.SimplePathContext pathContext : conflictTargetContext.simplePath()) {
                    constraintAttributes.add(this.consumeDomainPath(pathContext));
                }
                conflictClause.conflictOnConstraintPaths((List<? extends Path<?>>)constraintAttributes);
            }
        }
        final HqlParser.ConflictActionContext conflictActionContext = ctx.conflictAction();
        final HqlParser.SetClauseContext setClauseContext = conflictActionContext.setClause();
        if (setClauseContext != null) {
            processingState.getPathRegistry().registerByAliasOnly(conflictClause.getExcludedRoot());
            final SqmConflictUpdateAction<R> updateAction = conflictClause.onConflictDoUpdate();
            for (final HqlParser.AssignmentContext assignmentContext : setClauseContext.assignment()) {
                updateAction.addAssignment(this.visitAssignment(assignmentContext));
            }
            final SqmPredicate sqmPredicate = this.visitWhereClause(conflictActionContext.whereClause());
            updateAction.where((Expression<Boolean>)sqmPredicate);
        }
        return conflictClause;
    }
    
    @Override
    public SqmUpdateStatement<R> visitUpdateStatement(final HqlParser.UpdateStatementContext ctx) {
        final SqmUpdateStatement<R> updateStatement = new SqmUpdateStatement<R>(this.creationContext.getNodeBuilder());
        this.parameterCollector = updateStatement;
        final SqmDmlCreationProcessingState processingState = new SqmDmlCreationProcessingState(updateStatement, this);
        this.processingStateStack.push(processingState);
        try {
            updateStatement.versioned(ctx.VERSIONED() != null);
            updateStatement.setTarget((JpaRoot<R>)this.visitEntityWithJoins(ctx.entityWithJoins()));
            final HqlParser.SetClauseContext setClauseCtx = ctx.setClause();
            for (final ParseTree subCtx : setClauseCtx.children) {
                if (subCtx instanceof HqlParser.AssignmentContext) {
                    updateStatement.applyAssignment(this.visitAssignment((HqlParser.AssignmentContext)subCtx));
                }
            }
            final HqlParser.WhereClauseContext whereClauseContext = ctx.whereClause();
            if (whereClauseContext != null) {
                updateStatement.applyPredicate(this.visitWhereClause(whereClauseContext));
            }
            updateStatement.validate(this.query);
            return updateStatement;
        }
        finally {
            this.processingStateStack.pop();
        }
    }
    
    @Override
    public SqmAssignment<?> visitAssignment(final HqlParser.AssignmentContext ctx) {
        final SqmPath<Object> targetPath = (SqmPath<Object>)this.consumeDomainPath(ctx.simplePath());
        final String targetPathJavaType = targetPath.getJavaTypeName();
        final boolean isEnum = targetPath.isEnum();
        final ParseTree rightSide = ctx.getChild(2);
        final HqlParser.ExpressionContext expressionContext;
        final Set<String> possibleEnumValues;
        SqmExpression<?> value;
        if (isEnum && rightSide.getChild(0) instanceof HqlParser.ExpressionContext && (possibleEnumValues = this.getPossibleEnumTypes(expressionContext = (HqlParser.ExpressionContext)rightSide.getChild(0))) != null) {
            value = this.resolveEnumShorthandLiteral(expressionContext, this.getPossibleEnumValue(expressionContext), targetPathJavaType, possibleEnumValues);
        }
        else {
            value = rightSide.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        }
        return new SqmAssignment<Object>(targetPath, value);
    }
    
    @Override
    public SqmDeleteStatement<R> visitDeleteStatement(final HqlParser.DeleteStatementContext ctx) {
        final SqmDeleteStatement<R> deleteStatement = new SqmDeleteStatement<R>(this.creationContext.getNodeBuilder());
        this.parameterCollector = deleteStatement;
        final SqmDmlCreationProcessingState sqmDeleteCreationState = new SqmDmlCreationProcessingState(deleteStatement, this);
        this.processingStateStack.push(sqmDeleteCreationState);
        try {
            deleteStatement.setTarget((JpaRoot<R>)this.visitEntityWithJoins(ctx.entityWithJoins()));
            final HqlParser.WhereClauseContext whereClauseContext = ctx.whereClause();
            if (whereClauseContext != null) {
                deleteStatement.applyPredicate(this.visitWhereClause(whereClauseContext));
            }
            return deleteStatement;
        }
        finally {
            this.processingStateStack.pop();
        }
    }
    
    @Override
    public Object visitWithClause(final HqlParser.WithClauseContext ctx) {
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.CTES);
        }
        final List<ParseTree> children = ctx.children;
        for (int i = 1; i < children.size(); i += 2) {
            this.visitCte(children.get(i));
        }
        return null;
    }
    
    @Override
    public Object visitCte(final HqlParser.CteContext ctx) {
        final SqmCteContainer cteContainer = (SqmCteContainer)this.processingStateStack.getCurrent().getProcessingQuery();
        final String name = this.visitIdentifier(ctx.children.get(0));
        final TerminalNode thirdChild = (TerminalNode)ctx.getChild(2);
        CteMaterialization materialization = null;
        int queryExpressionIndex = 0;
        switch (thirdChild.getSymbol().getType()) {
            case 154: {
                materialization = CteMaterialization.NOT_MATERIALIZED;
                queryExpressionIndex = 5;
                break;
            }
            case 138: {
                materialization = CteMaterialization.MATERIALIZED;
                queryExpressionIndex = 4;
                break;
            }
            default: {
                materialization = null;
                queryExpressionIndex = 3;
                break;
            }
        }
        final HqlParser.QueryExpressionContext queryExpressionContext = (HqlParser.QueryExpressionContext)ctx.getChild(queryExpressionIndex);
        SqmSelectQuery<Object> cte;
        if (cteContainer instanceof SqmSubQuery) {
            cte = new SqmSubQuery<Object>(this.processingStateStack.getCurrent().getProcessingQuery(), this.creationContext.getNodeBuilder());
        }
        else {
            cte = new SqmSelectStatement<Object>(this.creationContext.getNodeBuilder());
        }
        this.processingStateStack.push(new SqmQueryPartCreationProcessingStateStandardImpl(this.processingStateStack.getCurrent(), cte, this));
        final JpaCteCriteria<?> oldCte = this.currentPotentialRecursiveCte;
        try {
            this.currentPotentialRecursiveCte = null;
            if (queryExpressionContext instanceof HqlParser.SetQueryGroupContext) {
                final HqlParser.SetQueryGroupContext setContext = (HqlParser.SetQueryGroupContext)queryExpressionContext;
                if (setContext.getChildCount() < 5) {
                    final SetOperator setOperator = setContext.getChild(setContext.getChildCount() - 2).accept((ParseTreeVisitor<? extends SetOperator>)this);
                    switch (setOperator) {
                        case UNION:
                        case UNION_ALL: {
                            HqlParser.OrderedQueryContext nonRecursiveQueryContext;
                            HqlParser.OrderedQueryContext recursiveQueryContext;
                            if (setContext.getChildCount() == 4) {
                                nonRecursiveQueryContext = (HqlParser.OrderedQueryContext)setContext.getChild(1);
                                recursiveQueryContext = (HqlParser.OrderedQueryContext)setContext.getChild(3);
                            }
                            else {
                                nonRecursiveQueryContext = (HqlParser.OrderedQueryContext)setContext.getChild(0);
                                recursiveQueryContext = (HqlParser.OrderedQueryContext)setContext.getChild(2);
                            }
                            nonRecursiveQueryContext.accept((ParseTreeVisitor<?>)this);
                            final SqmSelectStatement<Object> recursivePart = new SqmSelectStatement<Object>(this.creationContext.getNodeBuilder());
                            this.processingStateStack.pop();
                            this.processingStateStack.push(new SqmQueryPartCreationProcessingStateStandardImpl(this.processingStateStack.getCurrent(), recursivePart, this));
                            JpaCteCriteria<Object> cteDefinition;
                            if (setOperator == SetOperator.UNION) {
                                cteDefinition = cteContainer.withRecursiveUnionDistinct(name, (AbstractQuery<Object>)cte, cteCriteria -> {
                                    this.currentPotentialRecursiveCte = cteCriteria;
                                    recursiveQueryContext.accept((ParseTreeVisitor<?>)this);
                                    return recursivePart;
                                });
                            }
                            else {
                                cteDefinition = cteContainer.withRecursiveUnionAll(name, (AbstractQuery<Object>)cte, cteCriteria -> {
                                    this.currentPotentialRecursiveCte = cteCriteria;
                                    recursiveQueryContext.accept((ParseTreeVisitor<?>)this);
                                    return recursivePart;
                                });
                            }
                            if (materialization != null) {
                                cteDefinition.setMaterialization(materialization);
                            }
                            final ParseTree lastChild = ctx.getChild(ctx.getChildCount() - 1);
                            ParseTree potentialSearchClause;
                            if (lastChild instanceof HqlParser.CycleClauseContext) {
                                this.applyCycleClause(cteDefinition, (HqlParser.CycleClauseContext)lastChild);
                                potentialSearchClause = ctx.getChild(ctx.getChildCount() - 2);
                            }
                            else {
                                potentialSearchClause = lastChild;
                            }
                            if (potentialSearchClause instanceof HqlParser.SearchClauseContext) {
                                this.applySearchClause(cteDefinition, (HqlParser.SearchClauseContext)potentialSearchClause);
                            }
                            return null;
                        }
                    }
                }
            }
            queryExpressionContext.accept((ParseTreeVisitor<?>)this);
            final JpaCteCriteria<Object> cteDefinition2 = cteContainer.with(name, cte);
            if (materialization != null) {
                cteDefinition2.setMaterialization(materialization);
            }
        }
        finally {
            this.processingStateStack.pop();
            this.currentPotentialRecursiveCte = oldCte;
        }
        return null;
    }
    
    private void applyCycleClause(final JpaCteCriteria<?> cteDefinition, final HqlParser.CycleClauseContext ctx) {
        final HqlParser.CteAttributesContext attributesContext = ctx.cteAttributes();
        final String cycleMarkAttributeName = this.visitIdentifier((HqlParser.IdentifierContext)ctx.getChild(3));
        final List<JpaCteCriteriaAttribute> cycleAttributes = new ArrayList<JpaCteCriteriaAttribute>(attributesContext.getChildCount() + 1 >> 1);
        final List<ParseTree> children = attributesContext.children;
        final JpaCteCriteriaType<?> type = cteDefinition.getType();
        for (int i = 0; i < children.size(); i += 2) {
            final String attributeName = this.visitIdentifier(children.get(i));
            final JpaCteCriteriaAttribute attribute = type.getAttribute(attributeName);
            if (attribute == null) {
                throw new SemanticException(String.format("Cycle attribute '%s' not found in the CTE %s", attributeName, cteDefinition.getName()), this.query);
            }
            cycleAttributes.add(attribute);
        }
        Object cycleValue;
        Object noCycleValue;
        String cyclePathAttributeName;
        if (ctx.getChildCount() > 4) {
            if (ctx.getChildCount() > 6) {
                final SqmLiteral<?> cycleLiteral = this.visitLiteral((HqlParser.LiteralContext)ctx.getChild(5));
                final SqmLiteral<?> noCycleLiteral = this.visitLiteral((HqlParser.LiteralContext)ctx.getChild(7));
                cycleValue = cycleLiteral.getLiteralValue();
                noCycleValue = noCycleLiteral.getLiteralValue();
            }
            else {
                cycleValue = Boolean.TRUE;
                noCycleValue = Boolean.FALSE;
            }
            final ParseTree lastChild = ctx.getChild(ctx.getChildCount() - 1);
            if (lastChild instanceof HqlParser.IdentifierContext) {
                cyclePathAttributeName = this.visitIdentifier((HqlParser.IdentifierContext)lastChild);
            }
            else {
                cyclePathAttributeName = null;
            }
        }
        else {
            cyclePathAttributeName = null;
            cycleValue = Boolean.TRUE;
            noCycleValue = Boolean.FALSE;
        }
        cteDefinition.cycleUsing(cycleMarkAttributeName, cyclePathAttributeName, cycleValue, noCycleValue, cycleAttributes);
    }
    
    private void applySearchClause(final JpaCteCriteria<?> cteDefinition, final HqlParser.SearchClauseContext ctx) {
        CteSearchClauseKind kind;
        if (((TerminalNode)ctx.getChild(1)).getSymbol().getType() == 55) {
            kind = CteSearchClauseKind.BREADTH_FIRST;
        }
        else {
            kind = CteSearchClauseKind.DEPTH_FIRST;
        }
        final String searchAttributeName = this.visitIdentifier(ctx.identifier());
        final HqlParser.SearchSpecificationsContext searchCtx = ctx.searchSpecifications();
        final List<JpaSearchOrder> searchOrders = new ArrayList<JpaSearchOrder>(searchCtx.getChildCount() + 1 >> 1);
        final List<ParseTree> children = searchCtx.children;
        final JpaCteCriteriaType<?> type = cteDefinition.getType();
        for (int i = 0; i < children.size(); i += 2) {
            final HqlParser.SearchSpecificationContext specCtx = children.get(i);
            final String attributeName = this.visitIdentifier(specCtx.identifier());
            final JpaCteCriteriaAttribute attribute = type.getAttribute(attributeName);
            if (attribute == null) {
                throw new SemanticException(String.format("Search attribute '%s' not found in the CTE %s", attributeName, cteDefinition.getName()), this.query);
            }
            SortDirection sortOrder = SortDirection.ASCENDING;
            NullPrecedence nullPrecedence = NullPrecedence.NONE;
            int index = 1;
            if (index < specCtx.getChildCount()) {
                if (specCtx.getChild(index) instanceof HqlParser.SortDirectionContext) {
                    final HqlParser.SortDirectionContext sortCtx = specCtx.sortDirection();
                    switch (((TerminalNode)sortCtx.getChild(0)).getSymbol().getType()) {
                        case 51: {
                            sortOrder = SortDirection.ASCENDING;
                            break;
                        }
                        case 79: {
                            sortOrder = SortDirection.DESCENDING;
                            break;
                        }
                        default: {
                            throw new UnsupportedOperationException("Unrecognized sort ordering: " + sortCtx.getText());
                        }
                    }
                    ++index;
                }
                if (index < specCtx.getChildCount()) {
                    final HqlParser.NullsPrecedenceContext nullsPrecedenceContext = specCtx.nullsPrecedence();
                    switch (((TerminalNode)nullsPrecedenceContext.getChild(1)).getSymbol().getType()) {
                        case 98: {
                            nullPrecedence = NullPrecedence.FIRST;
                            break;
                        }
                        case 125: {
                            nullPrecedence = NullPrecedence.LAST;
                            break;
                        }
                        default: {
                            throw new UnsupportedOperationException("Unrecognized null precedence: " + nullsPrecedenceContext.getText());
                        }
                    }
                }
            }
            searchOrders.add(this.creationContext.getNodeBuilder().search(attribute, sortOrder, nullPrecedence));
        }
        cteDefinition.search(kind, searchAttributeName, searchOrders);
    }
    
    @Override
    public SqmQueryPart<?> visitSimpleQueryGroup(final HqlParser.SimpleQueryGroupContext ctx) {
        final int lastChild = ctx.getChildCount() - 1;
        if (lastChild != 0) {
            ctx.getChild(0).accept((ParseTreeVisitor<?>)this);
        }
        return ctx.getChild(lastChild).accept((ParseTreeVisitor<? extends SqmQueryPart<?>>)this);
    }
    
    @Override
    public SqmQueryPart<?> visitQueryOrderExpression(final HqlParser.QueryOrderExpressionContext ctx) {
        final SqmQuerySpec<?> sqmQuerySpec = this.currentQuerySpec();
        final SqmFromClause fromClause = this.buildInferredFromClause(null);
        sqmQuerySpec.setFromClause(fromClause);
        sqmQuerySpec.setSelectClause(this.buildInferredSelectClause(fromClause));
        this.visitQueryOrder(sqmQuerySpec, ctx.queryOrder());
        return sqmQuerySpec;
    }
    
    @Override
    public SqmQueryPart<?> visitQuerySpecExpression(final HqlParser.QuerySpecExpressionContext ctx) {
        final SqmQueryPart<?> queryPart = this.visitQuery(ctx.query());
        final HqlParser.QueryOrderContext queryOrderContext = ctx.queryOrder();
        if (queryOrderContext != null) {
            this.visitQueryOrder(queryPart, queryOrderContext);
        }
        return queryPart;
    }
    
    @Override
    public SqmQueryPart<?> visitNestedQueryExpression(final HqlParser.NestedQueryExpressionContext ctx) {
        final SqmQueryPart<?> queryPart = ctx.queryExpression().accept((ParseTreeVisitor<? extends SqmQueryPart<?>>)this);
        final HqlParser.QueryOrderContext queryOrderContext = ctx.queryOrder();
        if (queryOrderContext != null) {
            final SqmCreationProcessingState firstProcessingState = this.processingStateStack.pop();
            this.processingStateStack.push(new SqmQueryPartCreationProcessingStateStandardImpl(this.processingStateStack.getCurrent(), firstProcessingState.getProcessingQuery(), this));
            this.visitQueryOrder(queryPart, queryOrderContext);
        }
        return queryPart;
    }
    
    @Override
    public SqmQueryGroup<?> visitSetQueryGroup(final HqlParser.SetQueryGroupContext ctx) {
        final List<ParseTree> children = ctx.children;
        int firstIndex;
        if (children.get(0) instanceof HqlParser.WithClauseContext) {
            children.get(0).accept((ParseTreeVisitor<?>)this);
            firstIndex = 1;
        }
        else {
            firstIndex = 0;
        }
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.SET_OPERATIONS);
        }
        final SqmQueryPart<?> firstQueryPart = children.get(firstIndex).accept((ParseTreeVisitor<? extends SqmQueryPart<?>>)this);
        SqmQueryGroup<?> queryGroup;
        if (firstQueryPart instanceof SqmQueryGroup) {
            queryGroup = (SqmQueryGroup)firstQueryPart;
        }
        else {
            queryGroup = new SqmQueryGroup<Object>(firstQueryPart);
        }
        this.setCurrentQueryPart(queryGroup);
        final int size = children.size();
        final SqmCreationProcessingState firstProcessingState = this.processingStateStack.pop();
        for (int i = firstIndex + 1; i < size; i += 2) {
            final SetOperator operator = this.visitSetOperator(children.get(i));
            final HqlParser.OrderedQueryContext simpleQueryCtx = children.get(i + 1);
            queryGroup = this.getSqmQueryGroup(operator, simpleQueryCtx, queryGroup, size, firstProcessingState, i);
        }
        this.processingStateStack.push(firstProcessingState);
        return queryGroup;
    }
    
    private <X> SqmQueryGroup<X> getSqmQueryGroup(final SetOperator operator, final HqlParser.OrderedQueryContext simpleQueryCtx, SqmQueryGroup<X> queryGroup, final int size, final SqmCreationProcessingState firstProcessingState, final int i) {
        this.processingStateStack.push(new SqmQueryPartCreationProcessingStateStandardImpl(this.processingStateStack.getCurrent(), firstProcessingState.getProcessingQuery(), this));
        List<SqmQueryPart<X>> queryParts;
        if (queryGroup.getSetOperator() == null || queryGroup.getSetOperator() == operator) {
            queryGroup.setSetOperator(operator);
            queryParts = queryGroup.queryParts();
        }
        else {
            queryParts = new ArrayList<SqmQueryPart<X>>(size - (i >> 1));
            queryParts.add(queryGroup);
            queryGroup = new SqmQueryGroup<X>(this.creationContext.getNodeBuilder(), operator, queryParts);
            this.setCurrentQueryPart(queryGroup);
        }
        try {
            final List<ParseTree> subChildren = simpleQueryCtx.children;
            if (subChildren.get(0) instanceof HqlParser.QueryContext) {
                final SqmQuerySpec<X> querySpec = new SqmQuerySpec<X>(this.creationContext.getNodeBuilder());
                queryParts.add(querySpec);
                this.visitQuerySpecExpression((HqlParser.QuerySpecExpressionContext)simpleQueryCtx);
            }
            else {
                try {
                    final SqmSelectStatement<Object> selectStatement = new SqmSelectStatement<Object>(this.creationContext.getNodeBuilder());
                    this.processingStateStack.push(new SqmQueryPartCreationProcessingStateStandardImpl(this.processingStateStack.getCurrent(), selectStatement, this));
                    final SqmQueryPart<X> queryPart = (SqmQueryPart<X>)this.visitNestedQueryExpression((HqlParser.NestedQueryExpressionContext)simpleQueryCtx);
                    queryParts.add(queryPart);
                }
                finally {
                    this.processingStateStack.pop();
                }
            }
        }
        finally {
            this.processingStateStack.pop();
        }
        return queryGroup;
    }
    
    @Override
    public SetOperator visitSetOperator(final HqlParser.SetOperatorContext ctx) {
        final Token token = ((TerminalNode)ctx.getChild(0)).getSymbol();
        final boolean all = ctx.getChildCount() == 2;
        switch (token.getType()) {
            case 205: {
                return all ? SetOperator.UNION_ALL : SetOperator.UNION;
            }
            case 118: {
                return all ? SetOperator.INTERSECT_ALL : SetOperator.INTERSECT;
            }
            case 92: {
                return all ? SetOperator.EXCEPT_ALL : SetOperator.EXCEPT;
            }
            default: {
                throw new ParsingException("Unrecognized set operator: " + token.getText());
            }
        }
    }
    
    protected void visitQueryOrder(final SqmQueryPart<?> sqmQueryPart, final HqlParser.QueryOrderContext ctx) {
        if (ctx == null) {
            return;
        }
        final HqlParser.OrderByClauseContext orderByClauseContext = ctx.orderByClause();
        SqmOrderByClause orderByClause;
        if (orderByClauseContext != null) {
            if (this.creationOptions.useStrictJpaCompliance() && this.processingStateStack.depth() > 1) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.SUBQUERY_ORDER_BY);
            }
            orderByClause = this.visitOrderByClause(orderByClauseContext);
            sqmQueryPart.setOrderByClause(orderByClause);
        }
        else {
            orderByClause = null;
        }
        final HqlParser.LimitClauseContext limitClauseContext = ctx.limitClause();
        final HqlParser.OffsetClauseContext offsetClauseContext = ctx.offsetClause();
        final HqlParser.FetchClauseContext fetchClauseContext = ctx.fetchClause();
        if (limitClauseContext != null || offsetClauseContext != null || fetchClauseContext != null) {
            if (this.getCreationOptions().useStrictJpaCompliance()) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.LIMIT_OFFSET_CLAUSE);
            }
            if (this.processingStateStack.depth() > 1 && orderByClause == null) {
                throw new SemanticException("A 'limit', 'offset', or 'fetch' clause requires an 'order by' clause when used in a subquery", this.query);
            }
            this.setOffsetFetchLimit(sqmQueryPart, limitClauseContext, offsetClauseContext, fetchClauseContext);
        }
    }
    
    private void setOffsetFetchLimit(final SqmQueryPart<?> sqmQueryPart, final HqlParser.LimitClauseContext limitClauseContext, final HqlParser.OffsetClauseContext offsetClauseContext, final HqlParser.FetchClauseContext fetchClauseContext) {
        sqmQueryPart.setOffsetExpression((SqmExpression<? extends Number>)this.visitOffsetClause(offsetClauseContext));
        if (limitClauseContext == null) {
            sqmQueryPart.setFetchExpression((SqmExpression<? extends Number>)this.visitFetchClause(fetchClauseContext), this.visitFetchClauseType(fetchClauseContext));
        }
        else {
            if (fetchClauseContext != null) {
                throw new SemanticException("The 'limit' and 'fetch' clauses may not be used together", this.query);
            }
            sqmQueryPart.setFetchExpression((SqmExpression<? extends Number>)this.visitLimitClause(limitClauseContext));
        }
    }
    
    @Override
    public SqmQuerySpec<?> visitQuery(final HqlParser.QueryContext ctx) {
        final SqmQuerySpec<?> sqmQuerySpec = this.currentQuerySpec();
        final SqmFromClause fromClause = (ctx.fromClause() == null) ? this.buildInferredFromClause(ctx.selectClause()) : this.visitFromClause(ctx.fromClause());
        sqmQuerySpec.setFromClause(fromClause);
        final SqmSelectClause selectClause = (ctx.selectClause() == null) ? this.buildInferredSelectClause(fromClause) : this.visitSelectClause(ctx.selectClause());
        sqmQuerySpec.setSelectClause(selectClause);
        final SqmWhereClause whereClause = new SqmWhereClause(this.creationContext.getNodeBuilder());
        if (ctx.whereClause() != null) {
            whereClause.setPredicate(ctx.whereClause().accept((ParseTreeVisitor<? extends SqmPredicate>)this));
        }
        sqmQuerySpec.setWhereClause(whereClause);
        if (ctx.groupByClause() != null) {
            sqmQuerySpec.setGroupByClauseExpressions(this.visitGroupByClause(ctx.groupByClause()));
        }
        if (ctx.havingClause() != null) {
            sqmQuerySpec.setHavingClausePredicate(this.visitHavingClause(ctx.havingClause()));
        }
        return sqmQuerySpec;
    }
    
    private SqmFromClause buildInferredFromClause(final HqlParser.SelectClauseContext selectClauseContext) {
        if (selectClauseContext != null || this.processingStateStack.depth() > 1) {
            return new SqmFromClause();
        }
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation("Encountered implicit 'from' clause, but strict JPQL compliance was requested", StrictJpaComplianceViolation.Type.IMPLICIT_FROM);
        }
        final SqmFromClause fromClause = new SqmFromClause();
        final EntityDomainType<R> entityDescriptor = this.getResultEntity();
        if (entityDescriptor != null) {
            final SqmRoot<R> sqmRoot = new SqmRoot<R>(entityDescriptor, null, false, this.creationContext.getNodeBuilder());
            this.processingStateStack.getCurrent().getPathRegistry().register(sqmRoot);
            fromClause.addRoot(sqmRoot);
        }
        return fromClause;
    }
    
    private EntityDomainType<R> getResultEntity() {
        final JpaMetamodelImplementor jpaMetamodel = this.creationContext.getJpaMetamodel();
        if (this.expectedResultEntity != null) {
            final EntityDomainType<R> entityDescriptor = jpaMetamodel.entity(this.expectedResultEntity);
            if (entityDescriptor == null) {
                throw new SemanticException("Query has no 'from' clause, and the result type '" + this.expectedResultEntity + "' is not an entity type", this.query);
            }
            return entityDescriptor;
        }
        else {
            if (this.expectedResultType == null) {
                return null;
            }
            final EntityDomainType<R> entityDescriptor = jpaMetamodel.findEntityType(this.expectedResultType);
            if (entityDescriptor == null) {
                throw new SemanticException("Query has no 'from' clause, and the result type '" + this.expectedResultTypeShortName + "' is not an entity type", this.query);
            }
            return entityDescriptor;
        }
    }
    
    protected SqmSelectClause buildInferredSelectClause(final SqmFromClause fromClause) {
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation("Encountered implicit 'select' clause, but strict JPQL compliance was requested", StrictJpaComplianceViolation.Type.IMPLICIT_SELECT);
        }
        if (fromClause.getNumberOfRoots() == 0) {
            throw new SemanticException("query has no 'select' clause, and no root entities (every selection query must have an explicit 'select', an explicit 'from', or an explicit entity result type)", this.query);
        }
        final NodeBuilder nodeBuilder = this.creationContext.getNodeBuilder();
        SqmSelectClause selectClause;
        boolean singleEntityResult;
        SqmRoot<?> sqmRoot = null;
        if (this.expectedResultType == null) {
            selectClause = new SqmSelectClause(false, nodeBuilder);
            singleEntityResult = (fromClause.getNumberOfRoots() == 1);
        }
        else {
            singleEntityResult = (this.creationContext.getJpaMetamodel().findEntityType(this.expectedResultType) != null);
            if (singleEntityResult) {
                if (fromClause.getNumberOfRoots() > 1) {
                    throw new SemanticException("Query has no 'select' clause, and multiple root entities, but query result type is an entity class (specify an explicit 'select' list, or a different result type, for example, 'Object[].class')", this.query);
                }
                sqmRoot = fromClause.getRoots().get(0);
                if (sqmRoot instanceof SqmCteRoot) {
                    throw new SemanticException("Query has no 'select' clause, and the 'from' clause refers to a CTE, but query result type is an entity class (specify an explicit 'select' list)", this.query);
                }
                selectClause = new SqmSelectClause(false, 1, nodeBuilder);
            }
            else {
                selectClause = new SqmSelectClause(false, nodeBuilder);
            }
        }
        fromClause.visitRoots(sqmRoot -> {
            selectClause.addSelection(new SqmSelection<Object>(sqmRoot, sqmRoot.getAlias(), nodeBuilder));
            if (!singleEntityResult) {
                this.applyJoinsToInferredSelectClause(sqmRoot, selectClause);
            }
            return;
        });
        return selectClause;
    }
    
    private void applyJoinsToInferredSelectClause(final SqmFrom<?, ?> sqm, final SqmSelectClause selectClause) {
        sqm.visitSqmJoins(sqmJoin -> {
            if (sqmJoin.isImplicitlySelectable()) {
                selectClause.addSelection(new SqmSelection<Object>(sqmJoin, sqmJoin.getAlias(), this.creationContext.getNodeBuilder()));
                this.applyJoinsToInferredSelectClause(sqmJoin, selectClause);
            }
        });
    }
    
    @Override
    public SqmSelectClause visitSelectClause(final HqlParser.SelectClauseContext ctx) {
        final SqmSelectClause selectClause = new SqmSelectClause(ctx.DISTINCT() != null, this.creationContext.getNodeBuilder());
        final HqlParser.SelectionListContext selectionListContext = ctx.selectionList();
        for (final HqlParser.SelectionContext selectionContext : selectionListContext.selection()) {
            selectClause.addSelection(this.visitSelection(selectionContext));
        }
        return selectClause;
    }
    
    @Override
    public SqmSelection<?> visitSelection(final HqlParser.SelectionContext ctx) {
        final SqmSelectableNode<?> selectableNode = this.visitSelectableNode(ctx);
        final String resultIdentifier = SqmTreeCreationHelper.extractJpaCompliantAlias(ctx.variable(), this);
        final SqmSelection<?> selection = new SqmSelection<Object>(selectableNode, resultIdentifier, this.creationContext.getNodeBuilder());
        if (!(selectableNode instanceof SqmDynamicInstantiation)) {
            this.processingStateStack.getCurrent().getPathRegistry().register(selection);
        }
        return selection;
    }
    
    private SqmSelectableNode<?> visitSelectableNode(final HqlParser.SelectionContext ctx) {
        final ParseTree subCtx = ctx.getChild(0).getChild(0);
        if (subCtx instanceof HqlParser.ExpressionOrPredicateContext) {
            final SqmExpression<?> sqmExpression = subCtx.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            if (sqmExpression instanceof SqmPath) {
                final SqmPath<?> sqmPath = (SqmPath)sqmExpression;
                if (sqmPath.getReferencedPathSource() instanceof PluralPersistentAttribute) {
                    if (this.creationOptions.useStrictJpaCompliance()) {
                        SqmTreeCreationLogger.LOGGER.debugf("Raw selection of plural attribute not supported by JPA: %s.  Use `value(%s)` or `key(%s)` to indicate what part of the collection to select", sqmPath.getAlias(), sqmPath.getAlias(), sqmPath.getAlias());
                    }
                    final SqmPath<?> elementPath = sqmPath.resolvePathPart(CollectionPart.Nature.ELEMENT.getName(), true, (SqmCreationState)this);
                    this.processingStateStack.getCurrent().getPathRegistry().register(elementPath);
                    return elementPath;
                }
            }
            return sqmExpression;
        }
        return subCtx.accept((ParseTreeVisitor<? extends SqmSelectableNode<?>>)this);
    }
    
    @Override
    public SqmDynamicInstantiation<?> visitInstantiation(final HqlParser.InstantiationContext ctx) {
        final ParseTree instantiationTarget = ctx.instantiationTarget().getChild(0);
        SqmDynamicInstantiation<?> dynamicInstantiation = null;
        if (instantiationTarget instanceof HqlParser.SimplePathContext) {
            String className = instantiationTarget.getText();
            if (this.expectedResultTypeName != null && this.expectedResultTypeShortName.equals(className)) {
                className = this.expectedResultTypeName;
            }
            try {
                dynamicInstantiation = SqmDynamicInstantiation.forClassInstantiation(this.resolveInstantiationTargetJtd(className), this.creationContext.getNodeBuilder());
            }
            catch (final ClassLoadingException e) {
                throw new SemanticException("Could not resolve class '" + className + "' named for instantiation", this.query);
            }
        }
        else {
            final TerminalNode terminalNode = (TerminalNode)instantiationTarget;
            switch (terminalNode.getSymbol().getType()) {
                case 137: {
                    dynamicInstantiation = SqmDynamicInstantiation.forMapInstantiation((JavaType<?>)this.mapJavaType, this.creationContext.getNodeBuilder());
                    break;
                }
                case 131: {
                    dynamicInstantiation = SqmDynamicInstantiation.forListInstantiation((JavaType<?>)this.listJavaType, this.creationContext.getNodeBuilder());
                    break;
                }
                default: {
                    throw new UnsupportedOperationException("Unsupported instantiation target: " + terminalNode);
                }
            }
        }
        for (final HqlParser.InstantiationArgumentContext arg : ctx.instantiationArguments().instantiationArgument()) {
            dynamicInstantiation.addArgument(this.visitInstantiationArgument(arg));
        }
        if (dynamicInstantiation.checkInstantiation(this.creationContext.getTypeConfiguration())) {
            return dynamicInstantiation;
        }
        final String typeName = dynamicInstantiation.getJavaType().getSimpleName();
        if (dynamicInstantiation.isFullyAliased()) {
            throw new SemanticException("Missing constructor or attributes for injection into type '" + typeName, this.query);
        }
        throw new SemanticException("Missing constructor for type '" + typeName, this.query);
    }
    
    private JavaType<?> resolveInstantiationTargetJtd(final String className) {
        final Class<?> targetJavaType = this.classForName(this.creationContext.getJpaMetamodel().qualifyImportableName(className));
        return this.creationContext.getJpaMetamodel().getTypeConfiguration().getJavaTypeRegistry().resolveDescriptor(targetJavaType);
    }
    
    private Class<?> classForName(final String className) {
        return this.creationContext.getServiceRegistry().requireService(ClassLoaderService.class).classForName(className);
    }
    
    @Override
    public SqmDynamicInstantiationArgument<?> visitInstantiationArgument(final HqlParser.InstantiationArgumentContext ctx) {
        final HqlParser.VariableContext variable = ctx.variable();
        final String alias = (variable == null) ? null : this.extractAlias(variable);
        final SqmSelectableNode<?> argExpression = ctx.instantiationArgumentExpression().accept((ParseTreeVisitor<? extends SqmSelectableNode<?>>)this);
        final SqmDynamicInstantiationArgument<?> argument = new SqmDynamicInstantiationArgument<Object>(argExpression, alias, this.creationContext.getNodeBuilder());
        if (!(argExpression instanceof SqmDynamicInstantiation)) {
            this.processingStateStack.getCurrent().getPathRegistry().register(argument);
        }
        return argument;
    }
    
    @Override
    public SqmPath<?> visitJpaSelectObjectSyntax(final HqlParser.JpaSelectObjectSyntaxContext ctx) {
        final String alias = ctx.getChild(2).getText();
        final SqmFrom<?, ?> sqmFromByAlias = this.processingStateStack.getCurrent().getPathRegistry().findFromByAlias(alias, true);
        if (sqmFromByAlias == null) {
            throw new SemanticException("Could not resolve alias '" + alias + "' in selection [" + ctx.getText(), this.query);
        }
        return sqmFromByAlias;
    }
    
    @Override
    public List<SqmExpression<?>> visitGroupByClause(final HqlParser.GroupByClauseContext ctx) {
        final int size = ctx.getChildCount();
        final int estimateExpressionsCount = (size >> 1) - 1;
        final List<SqmExpression<?>> expressions = new ArrayList<SqmExpression<?>>(estimateExpressionsCount);
        for (int i = 0; i < size; ++i) {
            final ParseTree parseTree = ctx.getChild(i);
            if (parseTree instanceof HqlParser.GroupByExpressionContext) {
                expressions.add(parseTree.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this));
            }
        }
        return expressions;
    }
    
    private SqmExpression<?> resolveOrderByOrGroupByExpression(final ParseTree child, final boolean definedCollate, final boolean allowPositionalOrAliases) {
        final NodeBuilder nodeBuilder = this.creationContext.getNodeBuilder();
        final SqmCreationProcessingState processingState = this.processingStateStack.getCurrent();
        final SqmQuery<?> processingQuery = processingState.getProcessingQuery();
        SqmQueryPart<?> queryPart;
        if (processingQuery instanceof SqmInsertSelectStatement) {
            queryPart = ((SqmInsertSelectStatement)processingQuery).getSelectQueryPart();
        }
        else if (processingQuery instanceof SqmSelectQuery) {
            queryPart = ((SqmSelectQuery)processingQuery).getQueryPart();
        }
        else {
            queryPart = null;
        }
        if (!(child instanceof TerminalNode)) {
            if (child instanceof HqlParser.IdentifierContext) {
                final String identifierText = this.visitIdentifier((HqlParser.IdentifierContext)child);
                if (queryPart instanceof SqmQueryGroup) {
                    SqmFrom<?, ?> found = null;
                    int sqmPosition = 0;
                    final List<SqmSelection<?>> selections = queryPart.getFirstQuerySpec().getSelectClause().getSelections();
                    for (int i = 0; i < selections.size(); ++i) {
                        final SqmSelection<?> sqmSelection = selections.get(i);
                        if (identifierText.equals(sqmSelection.getAlias())) {
                            return new SqmAliasedNodeRef(i + 1, nodeBuilder.getIntegerType(), nodeBuilder);
                        }
                        final SqmSelectableNode<?> selectableNode = sqmSelection.getSelectableNode();
                        if (selectableNode instanceof SqmFrom) {
                            final SqmFrom<?, ?> fromElement = (SqmFrom)selectableNode;
                            final SqmPathSource<?> pathSource = fromElement.getReferencedPathSource();
                            if (pathSource.findSubPathSource(identifierText) != null) {
                                if (sqmPosition != 0) {
                                    throw new IllegalStateException("Multiple from elements expose unqualified attribute: " + identifierText);
                                }
                                found = fromElement;
                                sqmPosition = i + 1;
                            }
                        }
                        else if (selectableNode instanceof SqmPath) {
                            final SqmPath<?> path = (SqmPath)selectableNode;
                            if (identifierText.equals(path.getReferencedPathSource().getPathName())) {
                                if (sqmPosition != 0) {
                                    throw new IllegalStateException("Multiple from elements expose unqualified attribute: " + identifierText);
                                }
                                sqmPosition = i + 1;
                            }
                        }
                    }
                    if (found != null) {
                        return new SqmAliasedNodeRef(sqmPosition, found.get(identifierText).getNavigablePath(), nodeBuilder.getIntegerType(), nodeBuilder);
                    }
                    if (sqmPosition != 0) {
                        return new SqmAliasedNodeRef(sqmPosition, nodeBuilder.getIntegerType(), nodeBuilder);
                    }
                }
                else {
                    final Integer correspondingPosition = allowPositionalOrAliases ? processingState.getPathRegistry().findAliasedNodePosition(identifierText) : null;
                    if (correspondingPosition != null) {
                        if (definedCollate) {
                            throw new SyntaxException("'collate' is not allowed for alias-based 'order by' or 'group by' items");
                        }
                        return new SqmAliasedNodeRef(correspondingPosition, this.integerDomainType, nodeBuilder);
                    }
                    else {
                        final SqmFrom<?, ?> sqmFrom = processingState.getPathRegistry().findFromByAlias(identifierText, true);
                        if (sqmFrom == null) {
                            final DotIdentifierConsumer dotIdentifierConsumer = this.dotIdentifierConsumerStack.getCurrent();
                            dotIdentifierConsumer.consumeIdentifier(identifierText, true, true);
                            return (SqmExpression)dotIdentifierConsumer.getConsumedPart();
                        }
                        if (definedCollate) {
                            throw new SyntaxException("'collate' is not allowed for alias-based 'order by' or 'group by' items");
                        }
                        return sqmFrom;
                    }
                }
            }
            return child.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        }
        if (definedCollate) {
            throw new SyntaxException("'collate' is not allowed for position based 'order by' or 'group by' items");
        }
        if (!allowPositionalOrAliases) {
            throw new SyntaxException("Position based 'order by' is not allowed in 'over' or 'within group' clauses");
        }
        final int position = Integer.parseInt(child.getText());
        SqmAliasedNode<?> nodeByPosition;
        if (queryPart instanceof SqmQueryGroup) {
            final List<SqmSelection<?>> selections2 = queryPart.getFirstQuerySpec().getSelectClause().getSelections();
            nodeByPosition = ((position <= selections2.size()) ? ((SqmAliasedNode)selections2.get(position - 1)) : null);
        }
        else {
            nodeByPosition = processingState.getPathRegistry().findAliasedNodeByPosition(position);
        }
        if (nodeByPosition == null) {
            throw new SemanticException("Numeric literal '" + position + "' used in 'group by' does not match a registered select item", this.query);
        }
        return new SqmAliasedNodeRef(position, this.integerDomainType, nodeBuilder);
    }
    
    @Override
    public SqmExpression<?> visitGroupByExpression(final HqlParser.GroupByExpressionContext ctx) {
        return this.resolveOrderByOrGroupByExpression(ctx.getChild(0), ctx.getChildCount() > 1, true);
    }
    
    @Override
    public SqmPredicate visitHavingClause(final HqlParser.HavingClauseContext ctx) {
        return ctx.getChild(1).accept((ParseTreeVisitor<? extends SqmPredicate>)this);
    }
    
    @Override
    public SqmOrderByClause visitOrderByClause(final HqlParser.OrderByClauseContext ctx) {
        return this.visitOrderByClause(ctx, true);
    }
    
    private SqmOrderByClause visitOrderByClause(final HqlParser.OrderByClauseContext ctx, final boolean allowPositionalOrAliases) {
        final int size = ctx.getChildCount();
        final int estimateExpressionsCount = (size >> 1) - 1;
        final SqmOrderByClause orderByClause = new SqmOrderByClause(estimateExpressionsCount);
        for (int i = 0; i < size; ++i) {
            final ParseTree parseTree = ctx.getChild(i);
            if (parseTree instanceof HqlParser.SortSpecificationContext) {
                orderByClause.addSortSpecification(this.visitSortSpecification((HqlParser.SortSpecificationContext)parseTree, allowPositionalOrAliases));
            }
        }
        return orderByClause;
    }
    
    @Override
    public SqmSortSpecification visitSortSpecification(final HqlParser.SortSpecificationContext ctx) {
        return this.visitSortSpecification(ctx, true);
    }
    
    private SqmSortSpecification visitSortSpecification(final HqlParser.SortSpecificationContext ctx, final boolean allowPositionalOrAliases) {
        final SqmExpression<?> sortExpression = this.visitSortExpression(ctx.sortExpression(), allowPositionalOrAliases);
        if (sortExpression == null) {
            throw new SemanticException("Could not resolve sort expression: '" + ctx.sortExpression().getText(), this.query);
        }
        if (sortExpression instanceof SqmLiteral || sortExpression instanceof SqmParameter) {
            HqlLogging.QUERY_LOGGER.debugf("Questionable sorting by constant value : %s", sortExpression);
        }
        final SortDirection sortOrder = (ctx.sortDirection() == null || ctx.sortDirection().DESC() == null) ? SortDirection.ASCENDING : SortDirection.DESCENDING;
        NullPrecedence nullPrecedence;
        if (ctx.nullsPrecedence() == null) {
            nullPrecedence = NullPrecedence.NONE;
        }
        else if (ctx.nullsPrecedence().FIRST() != null) {
            nullPrecedence = NullPrecedence.FIRST;
        }
        else {
            if (ctx.nullsPrecedence().LAST() == null) {
                throw new ParsingException("Unrecognized null precedence");
            }
            nullPrecedence = NullPrecedence.LAST;
        }
        return new SqmSortSpecification(sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public SqmExpression<?> visitSortExpression(final HqlParser.SortExpressionContext ctx) {
        return this.visitSortExpression(ctx, true);
    }
    
    public SqmExpression<?> visitSortExpression(final HqlParser.SortExpressionContext ctx, final boolean allowPositionalOrAliases) {
        return this.resolveOrderByOrGroupByExpression(ctx.getChild(0), ctx.getChildCount() > 1, allowPositionalOrAliases);
    }
    
    private SqmQuerySpec<?> currentQuerySpec() {
        final SqmQuery<?> processingQuery = this.processingStateStack.getCurrent().getProcessingQuery();
        if (processingQuery instanceof SqmInsertSelectStatement) {
            return ((SqmInsertSelectStatement)processingQuery).getSelectQueryPart().getLastQuerySpec();
        }
        return ((SqmSelectQuery)processingQuery).getQueryPart().getLastQuerySpec();
    }
    
    private <X> void setCurrentQueryPart(final SqmQueryPart<X> queryPart) {
        final SqmQuery<X> processingQuery = (SqmQuery<X>)this.processingStateStack.getCurrent().getProcessingQuery();
        if (processingQuery instanceof SqmInsertSelectStatement) {
            ((SqmInsertSelectStatement)processingQuery).setSelectQueryPart(queryPart);
        }
        else {
            ((AbstractSqmSelectQuery)processingQuery).setQueryPart(queryPart);
        }
    }
    
    @Override
    public SqmExpression<?> visitLimitClause(final HqlParser.LimitClauseContext ctx) {
        if (ctx == null) {
            return null;
        }
        return ctx.parameterOrIntegerLiteral().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
    }
    
    @Override
    public SqmExpression<?> visitOffsetClause(final HqlParser.OffsetClauseContext ctx) {
        if (ctx == null) {
            return null;
        }
        return ctx.parameterOrIntegerLiteral().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
    }
    
    @Override
    public SqmExpression<?> visitFetchClause(final HqlParser.FetchClauseContext ctx) {
        if (ctx == null) {
            return null;
        }
        final HqlParser.FetchCountOrPercentContext fetchCountOrPercent = ctx.fetchCountOrPercent();
        if (fetchCountOrPercent.PERCENT() == null) {
            return fetchCountOrPercent.parameterOrIntegerLiteral().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        }
        return fetchCountOrPercent.parameterOrNumberLiteral().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
    }
    
    private FetchClauseType visitFetchClauseType(final HqlParser.FetchClauseContext ctx) {
        if (ctx == null) {
            return FetchClauseType.ROWS_ONLY;
        }
        if (ctx.fetchCountOrPercent().PERCENT() == null) {
            return (ctx.TIES() == null) ? FetchClauseType.ROWS_ONLY : FetchClauseType.ROWS_WITH_TIES;
        }
        return (ctx.TIES() == null) ? FetchClauseType.PERCENT_ONLY : FetchClauseType.PERCENT_WITH_TIES;
    }
    
    @Override
    public Object visitSyntacticPathExpression(final HqlParser.SyntacticPathExpressionContext ctx) {
        SemanticPathPart part = this.visitSyntacticDomainPath(ctx.syntacticDomainPath());
        if (ctx.getChildCount() == 2) {
            this.dotIdentifierConsumerStack.push(new BasicDotIdentifierConsumer(part, this) {
                @Override
                protected void reset() {
                }
            });
            try {
                part = ctx.pathContinuation().simplePath().accept((ParseTreeVisitor<? extends SemanticPathPart>)this);
            }
            finally {
                this.dotIdentifierConsumerStack.pop();
            }
        }
        if (part instanceof DomainPathPart) {
            return ((DomainPathPart)part).getSqmExpression();
        }
        return part;
    }
    
    @Override
    public Object visitGeneralPathExpression(final HqlParser.GeneralPathExpressionContext ctx) {
        final SemanticPathPart part = this.visitGeneralPathFragment(ctx.generalPathFragment());
        if (part instanceof DomainPathPart) {
            return ((DomainPathPart)part).getSqmExpression();
        }
        return part;
    }
    
    @Override
    public SqmExpression<?> visitFunctionExpression(final HqlParser.FunctionExpressionContext ctx) {
        return ctx.function().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
    }
    
    @Override
    public SqmExpression<?> visitParameterOrIntegerLiteral(final HqlParser.ParameterOrIntegerLiteralContext ctx) {
        if (ctx.INTEGER_LITERAL() != null) {
            return this.integerLiteral(ctx.INTEGER_LITERAL().getText());
        }
        return ctx.parameter().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
    }
    
    @Override
    public SqmExpression<?> visitParameterOrNumberLiteral(final HqlParser.ParameterOrNumberLiteralContext ctx) {
        if (ctx.INTEGER_LITERAL() != null) {
            return this.integerLiteral(ctx.INTEGER_LITERAL().getText());
        }
        if (ctx.FLOAT_LITERAL() != null) {
            return this.floatLiteral(ctx.FLOAT_LITERAL().getText());
        }
        if (ctx.DOUBLE_LITERAL() != null) {
            return this.doubleLiteral(ctx.DOUBLE_LITERAL().getText());
        }
        if (ctx.parameter() != null) {
            return ctx.parameter().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        }
        final ParseTree firstChild = ctx.getChild(0);
        if (!(firstChild instanceof TerminalNode)) {
            return firstChild.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        }
        switch (((TerminalNode)firstChild).getSymbol().getType()) {
            case 3: {
                return this.integerLiteral(firstChild.getText());
            }
            case 5: {
                return this.floatLiteral(firstChild.getText());
            }
            case 6: {
                return this.doubleLiteral(firstChild.getText());
            }
            default: {
                throw new UnsupportedOperationException("Unsupported literal: " + firstChild.getText());
            }
        }
    }
    
    public String getEntityName(final HqlParser.EntityNameContext parserEntityName) {
        final StringBuilder sb = new StringBuilder();
        final int end = parserEntityName.getChildCount();
        sb.append(this.visitIdentifier((HqlParser.IdentifierContext)parserEntityName.getChild(0)));
        for (int i = 2; i < end; i += 2) {
            sb.append('.');
            sb.append(this.visitIdentifier((HqlParser.IdentifierContext)parserEntityName.getChild(i)));
        }
        return sb.toString();
    }
    
    @Override
    public String visitIdentifier(final HqlParser.IdentifierContext ctx) {
        final ParseTree child = ctx.getChild(0);
        return (child instanceof TerminalNode) ? child.getText() : this.visitNakedIdentifier((HqlParser.NakedIdentifierContext)child);
    }
    
    @Override
    public String visitNakedIdentifier(final HqlParser.NakedIdentifierContext ctx) {
        final TerminalNode node = (TerminalNode)ctx.getChild(0);
        final String text = node.getText();
        return (node.getSymbol().getType() == 222) ? QuotingHelper.unquoteIdentifier(text) : text;
    }
    
    @Override
    public EntityDomainType<?> visitEntityName(final HqlParser.EntityNameContext parserEntityName) {
        final String entityName = this.getEntityName(parserEntityName);
        final EntityDomainType<?> entityReference = this.getCreationContext().getJpaMetamodel().getHqlEntityReference(entityName);
        if (entityReference == null) {
            throw new UnknownEntityException("Could not resolve target entity '" + entityName, entityName);
        }
        this.checkFQNEntityNameJpaComplianceViolationIfNeeded(entityName, entityReference);
        if (entityReference instanceof SqmPolymorphicRootDescriptor && this.getCreationOptions().useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation("Encountered the use of a non entity name [" + entityName + "], but strict JPQL compliance was requested which doesn't allow this", StrictJpaComplianceViolation.Type.NON_ENTITY_NAME);
        }
        return entityReference;
    }
    
    @Override
    public SqmFromClause visitFromClause(final HqlParser.FromClauseContext parserFromClause) {
        final List<HqlParser.EntityWithJoinsContext> roots = parserFromClause.entityWithJoins();
        final SqmFromClause fromClause = new SqmFromClause(roots.size());
        this.currentQuerySpec().setFromClause(fromClause);
        if (this.creationOptions.useStrictJpaCompliance() && roots.size() > 1) {
            final SqmRoot<?> sqmRoot = this.visitEntityWithJoins(roots.get(0));
            fromClause.addRoot(sqmRoot);
            for (int i = 1; i < roots.size(); ++i) {
                final HqlParser.EntityWithJoinsContext secondaryRoot = roots.get(i);
                SqmTreeCreationHelper.handleRootAsCrossJoin(secondaryRoot, sqmRoot, this);
            }
        }
        else {
            for (final HqlParser.EntityWithJoinsContext root : roots) {
                final SqmRoot<?> sqmRoot2 = this.visitEntityWithJoins(root);
                if (!(sqmRoot2 instanceof SqmCorrelation)) {
                    fromClause.addRoot(sqmRoot2);
                }
            }
        }
        return fromClause;
    }
    
    @Override
    public SqmRoot<?> visitEntityWithJoins(final HqlParser.EntityWithJoinsContext parserSpace) {
        final SqmRoot<?> sqmRoot = parserSpace.fromRoot().accept((ParseTreeVisitor<? extends SqmRoot<?>>)this);
        for (int size = parserSpace.getChildCount(), i = 1; i < size; ++i) {
            final ParseTree parseTree = parserSpace.getChild(i);
            if (parseTree instanceof HqlParser.CrossJoinContext) {
                this.consumeCrossJoin((HqlParser.CrossJoinContext)parseTree, sqmRoot);
            }
            else if (parseTree instanceof HqlParser.JoinContext) {
                this.consumeJoin((HqlParser.JoinContext)parseTree, sqmRoot);
            }
            else if (parseTree instanceof HqlParser.JpaCollectionJoinContext) {
                this.consumeJpaCollectionJoin((HqlParser.JpaCollectionJoinContext)parseTree, sqmRoot);
            }
        }
        return sqmRoot;
    }
    
    @Override
    public SqmRoot<?> visitRootEntity(final HqlParser.RootEntityContext ctx) {
        final HqlParser.EntityNameContext entityNameContext = ctx.entityName();
        final String name = this.getEntityName(entityNameContext);
        final EntityDomainType<?> entityDescriptor = this.creationContext.getJpaMetamodel().getHqlEntityReference(name);
        final String alias = this.extractAlias(ctx.variable());
        final SqmCreationProcessingState processingState = this.processingStateStack.getCurrent();
        final SqmPathRegistry pathRegistry = processingState.getPathRegistry();
        if (entityDescriptor == null) {
            return this.resolveRootEntity(entityNameContext, name, alias, processingState, pathRegistry);
        }
        this.checkFQNEntityNameJpaComplianceViolationIfNeeded(name, entityDescriptor);
        if (entityDescriptor instanceof SqmPolymorphicRootDescriptor) {
            if (this.getCreationOptions().useStrictJpaCompliance()) {
                throw new StrictJpaComplianceViolation("Encountered unmapped polymorphic reference [" + entityDescriptor.getHibernateEntityName() + "], but strict JPQL compliance was requested", StrictJpaComplianceViolation.Type.UNMAPPED_POLYMORPHISM);
            }
            if (this.processingStateStack.depth() > 1) {
                throw new SemanticException("Implicitly-polymorphic domain path in subquery '" + entityDescriptor.getName(), this.query);
            }
        }
        final SqmRoot<?> sqmRoot = new SqmRoot<Object>(entityDescriptor, alias, true, this.creationContext.getNodeBuilder());
        pathRegistry.register(sqmRoot);
        return sqmRoot;
    }
    
    private SqmRoot<?> resolveRootEntity(final HqlParser.EntityNameContext entityNameContext, final String name, final String alias, final SqmCreationProcessingState processingState, final SqmPathRegistry pathRegistry) {
        final List<ParseTree> entityNameParseTreeChildren = entityNameContext.children;
        final int size = entityNameParseTreeChildren.size();
        if (this.processingStateStack.depth() > 1 && size > 2) {
            final String parentAlias = entityNameParseTreeChildren.get(0).getText();
            final AbstractSqmFrom<?, ?> correlation = processingState.getPathRegistry().findFromByAlias(parentAlias, true);
            if (correlation instanceof SqmCorrelation) {
                final DotIdentifierConsumer dotIdentifierConsumer = new QualifiedJoinPathConsumer(correlation, SqmJoinType.INNER, false, alias, this);
                final int lastIdx = size - 1;
                for (int i = 2; i != lastIdx; i += 2) {
                    dotIdentifierConsumer.consumeIdentifier(entityNameParseTreeChildren.get(i).getText(), false, false);
                }
                dotIdentifierConsumer.consumeIdentifier(entityNameParseTreeChildren.get(lastIdx).getText(), false, true);
                return ((SqmCorrelation)correlation).getCorrelatedRoot();
            }
            throw new SemanticException("Could not resolve entity or correlation path '" + name, this.query);
        }
        else {
            final SqmCteStatement<?> cteStatement = this.findCteStatement(name);
            if (cteStatement != null) {
                final SqmCteRoot<?> root = new SqmCteRoot<Object>(cteStatement, alias);
                pathRegistry.register(root);
                return root;
            }
            throw new UnknownEntityException("Could not resolve root entity '" + name, name);
        }
    }
    
    @Override
    public SqmCteStatement<?> findCteStatement(final String name) {
        if (this.currentPotentialRecursiveCte != null && name.equals(this.currentPotentialRecursiveCte.getName())) {
            return (SqmCteStatement)this.currentPotentialRecursiveCte;
        }
        return this.processingStateStack.findCurrentFirstWithParameter(name, SemanticQueryBuilder::matchCteStatement);
    }
    
    private static SqmCteStatement<?> matchCteStatement(final SqmCreationProcessingState state, final String n) {
        if (state.getProcessingQuery() instanceof SqmCteContainer) {
            final SqmCteContainer container = (SqmCteContainer)state.getProcessingQuery();
            return container.getCteStatement(n);
        }
        return null;
    }
    
    @Override
    public SqmRoot<?> visitRootSubquery(final HqlParser.RootSubqueryContext ctx) {
        if (this.getCreationOptions().useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation("The JPA specification does not support subqueries in the from clause. Please disable the JPA query compliance if you want to use this feature.", StrictJpaComplianceViolation.Type.FROM_SUBQUERY);
        }
        final SqmSubQuery<?> subQuery = ctx.subquery().accept((ParseTreeVisitor<? extends SqmSubQuery<?>>)this);
        final String alias = this.extractAlias(ctx.variable());
        final SqmRoot<?> sqmRoot = new SqmDerivedRoot<Object>(subQuery, alias);
        this.processingStateStack.getCurrent().getPathRegistry().register(sqmRoot);
        return sqmRoot;
    }
    
    @Override
    public String visitVariable(final HqlParser.VariableContext ctx) {
        return this.extractAlias(ctx);
    }
    
    protected String extractAlias(final HqlParser.VariableContext ctx) {
        return SqmTreeCreationHelper.extractAlias(ctx, this);
    }
    
    protected String applyJpaCompliance(final String text) {
        return SqmTreeCreationHelper.applyJpaCompliance(text, this);
    }
    
    @Override
    public final SqmCrossJoin<?> visitCrossJoin(final HqlParser.CrossJoinContext ctx) {
        throw new UnsupportedOperationException("Unexpected call to #visitCrossJoin, see #consumeCrossJoin");
    }
    
    protected <T> void consumeCrossJoin(final HqlParser.CrossJoinContext parserJoin, final SqmRoot<T> sqmRoot) {
        final String name = this.getEntityName(parserJoin.entityName());
        SqmTreeCreationLogger.LOGGER.debugf("Handling root path - %s", name);
        final EntityDomainType<T> entityDescriptor = this.getCreationContext().getJpaMetamodel().resolveHqlEntityReference(name);
        if (entityDescriptor instanceof SqmPolymorphicRootDescriptor) {
            throw new SemanticException("Unmapped polymorphic reference cannot be used as a target of 'cross join'", this.query);
        }
        final SqmCrossJoin<T> join = new SqmCrossJoin<T>(entityDescriptor, this.extractAlias(parserJoin.variable()), sqmRoot);
        this.processingStateStack.getCurrent().getPathRegistry().register(join);
        sqmRoot.addSqmJoin(join);
    }
    
    @Override
    public final SqmJoin<?, ?> visitJoin(final HqlParser.JoinContext parserJoin) {
        throw new UnsupportedOperationException("Unexpected call to #visitJoin, see #consumeJoin");
    }
    
    protected <X> void consumeJoin(final HqlParser.JoinContext parserJoin, final SqmRoot<X> sqmRoot) {
        final SqmJoinType joinType = getSqmJoinType(parserJoin.joinType());
        final HqlParser.JoinTargetContext qualifiedJoinTargetContext = parserJoin.joinTarget();
        final String alias = this.extractAlias(getVariable(qualifiedJoinTargetContext));
        final boolean fetch = parserJoin.FETCH() != null;
        if (fetch && this.processingStateStack.depth() > 1) {
            throw new SemanticException("The 'from' clause of a subquery has a 'fetch'", this.query);
        }
        this.dotIdentifierConsumerStack.push(new QualifiedJoinPathConsumer(sqmRoot, joinType, fetch, alias, this));
        try {
            final SqmQualifiedJoin<X, ?> join = this.getJoin(sqmRoot, joinType, qualifiedJoinTargetContext, alias, fetch);
            final HqlParser.JoinRestrictionContext joinRestrictionContext = parserJoin.joinRestriction();
            if (join instanceof SqmEntityJoin || join instanceof SqmDerivedJoin || join instanceof SqmCteJoin) {
                sqmRoot.addSqmJoin(join);
            }
            else if (join instanceof SqmAttributeJoin) {
                final SqmAttributeJoin<?, ?> attributeJoin = (SqmAttributeJoin)join;
                if (this.getCreationOptions().useStrictJpaCompliance() && join.getExplicitAlias() != null && attributeJoin.isFetched()) {
                    throw new StrictJpaComplianceViolation("Encountered aliased fetch join, but strict JPQL compliance was requested", StrictJpaComplianceViolation.Type.ALIASED_FETCH_JOIN);
                }
                if (joinRestrictionContext != null && attributeJoin.isFetched()) {
                    throw new SemanticException("Fetch join has a 'with' clause (use a filter instead)", this.query);
                }
            }
            if (joinRestrictionContext != null) {
                this.dotIdentifierConsumerStack.push(new QualifiedJoinPredicatePathConsumer(join, this));
                try {
                    join.setJoinPredicate(joinRestrictionContext.getChild(1).accept((ParseTreeVisitor<? extends SqmPredicate>)this));
                }
                finally {
                    this.dotIdentifierConsumerStack.pop();
                }
            }
        }
        finally {
            this.dotIdentifierConsumerStack.pop();
        }
    }
    
    private static HqlParser.VariableContext getVariable(final HqlParser.JoinTargetContext joinTargetContext) {
        if (joinTargetContext instanceof HqlParser.JoinPathContext) {
            return ((HqlParser.JoinPathContext)joinTargetContext).variable();
        }
        if (joinTargetContext instanceof HqlParser.JoinSubqueryContext) {
            return ((HqlParser.JoinSubqueryContext)joinTargetContext).variable();
        }
        throw new ParsingException("unexpected join type");
    }
    
    private <X> SqmQualifiedJoin<X, ?> getJoin(final SqmRoot<X> sqmRoot, final SqmJoinType joinType, final HqlParser.JoinTargetContext joinTargetContext, final String alias, final boolean fetch) {
        if (joinTargetContext instanceof HqlParser.JoinPathContext) {
            final HqlParser.JoinPathContext joinPathContext = (HqlParser.JoinPathContext)joinTargetContext;
            return joinPathContext.path().accept((ParseTreeVisitor<? extends SqmQualifiedJoin<X, ?>>)this);
        }
        if (!(joinTargetContext instanceof HqlParser.JoinSubqueryContext)) {
            throw new ParsingException("unexpected join type");
        }
        if (fetch) {
            throw new SemanticException("The 'from' clause of a subquery has a 'fetch' join", this.query);
        }
        if (this.getCreationOptions().useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation("The JPA specification does not support subqueries in the from clause. Please disable the JPA query compliance if you want to use this feature.", StrictJpaComplianceViolation.Type.FROM_SUBQUERY);
        }
        final HqlParser.JoinSubqueryContext joinSubqueryContext = (HqlParser.JoinSubqueryContext)joinTargetContext;
        final boolean lateral = joinSubqueryContext.LATERAL() != null;
        final DotIdentifierConsumer identifierConsumer = this.dotIdentifierConsumerStack.pop();
        final SqmSubQuery<X> subQuery = joinSubqueryContext.subquery().accept((ParseTreeVisitor<? extends SqmSubQuery<X>>)this);
        this.dotIdentifierConsumerStack.push(identifierConsumer);
        final SqmQualifiedJoin<X, ?> join = (SqmQualifiedJoin<X, ?>)new SqmDerivedJoin((SqmSubQuery<Object>)subQuery, alias, joinType, lateral, sqmRoot);
        this.processingStateStack.getCurrent().getPathRegistry().register(join);
        return join;
    }
    
    private static SqmJoinType getSqmJoinType(final HqlParser.JoinTypeContext joinTypeContext) {
        if (joinTypeContext == null || joinTypeContext.getChildCount() == 0) {
            return SqmJoinType.INNER;
        }
        final TerminalNode firstChild = (TerminalNode)joinTypeContext.getChild(0);
        switch (firstChild.getSymbol().getType()) {
            case 103: {
                return SqmJoinType.FULL;
            }
            case 179: {
                return SqmJoinType.RIGHT;
            }
            case 128:
            case 166: {
                return SqmJoinType.LEFT;
            }
            default: {
                return SqmJoinType.INNER;
            }
        }
    }
    
    @Override
    public SqmJoin<?, ?> visitJpaCollectionJoin(final HqlParser.JpaCollectionJoinContext ctx) {
        throw new UnsupportedOperationException();
    }
    
    protected void consumeJpaCollectionJoin(final HqlParser.JpaCollectionJoinContext ctx, final SqmRoot<?> sqmRoot) {
        final String alias = this.extractAlias(ctx.variable());
        this.dotIdentifierConsumerStack.push(new QualifiedJoinPathConsumer(sqmRoot, SqmJoinType.INNER, false, alias, this));
        try {
            this.consumePluralAttributeReference(ctx.path());
        }
        finally {
            this.dotIdentifierConsumerStack.pop();
        }
    }
    
    @Override
    public SqmPredicate visitWhereClause(final HqlParser.WhereClauseContext ctx) {
        if (ctx == null || ctx.predicate() == null) {
            return null;
        }
        return ctx.predicate().accept((ParseTreeVisitor<? extends SqmPredicate>)this);
    }
    
    @Override
    public SqmGroupedPredicate visitGroupedPredicate(final HqlParser.GroupedPredicateContext ctx) {
        return new SqmGroupedPredicate(ctx.predicate().accept((ParseTreeVisitor<? extends SqmPredicate>)this), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmPredicate visitAndPredicate(final HqlParser.AndPredicateContext ctx) {
        return this.junction(Predicate.BooleanOperator.AND, ctx.predicate(0).accept((ParseTreeVisitor<? extends SqmPredicate>)this), ctx.predicate(1).accept((ParseTreeVisitor<? extends SqmPredicate>)this));
    }
    
    @Override
    public SqmPredicate visitOrPredicate(final HqlParser.OrPredicateContext ctx) {
        return this.junction(Predicate.BooleanOperator.OR, ctx.predicate(0).accept((ParseTreeVisitor<? extends SqmPredicate>)this), ctx.predicate(1).accept((ParseTreeVisitor<? extends SqmPredicate>)this));
    }
    
    private SqmPredicate junction(final Predicate.BooleanOperator operator, final SqmPredicate lhs, final SqmPredicate rhs) {
        if (lhs instanceof SqmJunctionPredicate) {
            final SqmJunctionPredicate junction = (SqmJunctionPredicate)lhs;
            if (junction.getOperator() == operator) {
                junction.getPredicates().add(rhs);
                return junction;
            }
        }
        if (rhs instanceof SqmJunctionPredicate) {
            final SqmJunctionPredicate junction = (SqmJunctionPredicate)rhs;
            if (junction.getOperator() == operator) {
                junction.getPredicates().add(0, lhs);
                return junction;
            }
        }
        return new SqmJunctionPredicate(operator, lhs, rhs, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmPredicate visitNegatedPredicate(final HqlParser.NegatedPredicateContext ctx) {
        final SqmPredicate predicate = ctx.predicate().accept((ParseTreeVisitor<? extends SqmPredicate>)this);
        if (predicate instanceof SqmNegatablePredicate) {
            ((SqmNegatablePredicate)predicate).negate();
            return predicate;
        }
        return new SqmNegatedPredicate(predicate, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmBetweenPredicate visitBetweenPredicate(final HqlParser.BetweenPredicateContext ctx) {
        return new SqmBetweenPredicate(ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), ctx.expression(2).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), ctx.NOT() != null, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmNullnessPredicate visitIsNullPredicate(final HqlParser.IsNullPredicateContext ctx) {
        return new SqmNullnessPredicate(ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), ctx.NOT() != null, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmEmptinessPredicate visitIsEmptyPredicate(final HqlParser.IsEmptyPredicateContext ctx) {
        final SqmExpression<?> expression = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        if (expression instanceof SqmPluralValuedSimplePath) {
            return new SqmEmptinessPredicate((SqmPluralValuedSimplePath)expression, ctx.NOT() != null, this.creationContext.getNodeBuilder());
        }
        throw new SemanticException("Operand of 'is empty' operator must be a plural path", this.query);
    }
    
    @Override
    public Object visitIsTruePredicate(final HqlParser.IsTruePredicateContext ctx) {
        return new SqmTruthnessPredicate(ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), true, ctx.NOT() != null, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitIsFalsePredicate(final HqlParser.IsFalsePredicateContext ctx) {
        return new SqmTruthnessPredicate(ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), false, ctx.NOT() != null, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitComparisonOperator(final HqlParser.ComparisonOperatorContext ctx) {
        final TerminalNode firstToken = (TerminalNode)ctx.getChild(0);
        switch (firstToken.getSymbol().getType()) {
            case 16: {
                return ComparisonOperator.EQUAL;
            }
            case 17: {
                return ComparisonOperator.NOT_EQUAL;
            }
            case 20: {
                return ComparisonOperator.LESS_THAN;
            }
            case 21: {
                return ComparisonOperator.LESS_THAN_OR_EQUAL;
            }
            case 18: {
                return ComparisonOperator.GREATER_THAN;
            }
            case 19: {
                return ComparisonOperator.GREATER_THAN_OR_EQUAL;
            }
            default: {
                throw new ParsingException("Unrecognized comparison operator");
            }
        }
    }
    
    @Override
    public SqmPredicate visitComparisonPredicate(final HqlParser.ComparisonPredicateContext ctx) {
        final ComparisonOperator comparisonOperator = ctx.comparisonOperator().accept((ParseTreeVisitor<? extends ComparisonOperator>)this);
        final HqlParser.ExpressionContext leftExpressionContext = ctx.expression(0);
        final HqlParser.ExpressionContext rightExpressionContext = ctx.expression(1);
        return this.createComparisonPredicate(comparisonOperator, leftExpressionContext, rightExpressionContext);
    }
    
    @Override
    public SqmPredicate visitIsDistinctFromPredicate(final HqlParser.IsDistinctFromPredicateContext ctx) {
        final HqlParser.ExpressionContext leftExpressionContext = ctx.expression(0);
        final HqlParser.ExpressionContext rightExpressionContext = ctx.expression(1);
        final ComparisonOperator comparisonOperator = (ctx.NOT() == null) ? ComparisonOperator.DISTINCT_FROM : ComparisonOperator.NOT_DISTINCT_FROM;
        return this.createComparisonPredicate(comparisonOperator, leftExpressionContext, rightExpressionContext);
    }
    
    private SqmComparisonPredicate createComparisonPredicate(final ComparisonOperator comparisonOperator, final HqlParser.ExpressionContext leftExpressionContext, final HqlParser.ExpressionContext rightExpressionContext) {
        Set<String> possibleEnumTypes;
        SqmExpression<?> right;
        SqmExpression<?> left;
        if ((possibleEnumTypes = this.getPossibleEnumTypes(leftExpressionContext)) != null) {
            right = rightExpressionContext.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            left = this.resolveEnumShorthandLiteral(leftExpressionContext, this.getPossibleEnumValue(leftExpressionContext), right.getJavaTypeName(), possibleEnumTypes);
        }
        else if ((possibleEnumTypes = this.getPossibleEnumTypes(rightExpressionContext)) != null) {
            left = leftExpressionContext.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            right = this.resolveEnumShorthandLiteral(rightExpressionContext, this.getPossibleEnumValue(rightExpressionContext), left.getJavaTypeName(), possibleEnumTypes);
        }
        else {
            final SqmExpression<?> l = leftExpressionContext.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            final SqmExpression<?> r = rightExpressionContext.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            if (l instanceof AnyDiscriminatorSqmPath && r instanceof SqmLiteralEntityType) {
                left = l;
                right = this.createDiscriminatorValue((AnyDiscriminatorSqmPath<?>)(AnyDiscriminatorSqmPath)left, rightExpressionContext);
            }
            else if (r instanceof AnyDiscriminatorSqmPath && l instanceof SqmLiteralEntityType) {
                left = this.createDiscriminatorValue((AnyDiscriminatorSqmPath<?>)(AnyDiscriminatorSqmPath)r, leftExpressionContext);
                right = r;
            }
            else {
                left = l;
                right = r;
            }
        }
        return new SqmComparisonPredicate(left, comparisonOperator, right, this.creationContext.getNodeBuilder());
    }
    
    private <T> SqmExpression<T> createDiscriminatorValue(final AnyDiscriminatorSqmPath<T> anyDiscriminatorTypeSqmPath, final HqlParser.ExpressionContext valueExpressionContext) {
        return new SqmAnyDiscriminatorValue<T>(anyDiscriminatorTypeSqmPath.getNodeType().getPathName(), this.creationContext.getJpaMetamodel().resolveHqlEntityReference(valueExpressionContext.getText()), anyDiscriminatorTypeSqmPath.getExpressible().getSqmPathType(), this.creationContext.getNodeBuilder());
    }
    
    private SqmExpression<?> resolveEnumShorthandLiteral(final HqlParser.ExpressionContext expressionContext, final String enumValue, final String enumType, final Set<String> enumTypes) {
        if (enumValue != null && enumType != null && enumTypes.contains(enumType)) {
            final DotIdentifierConsumer dotIdentifierConsumer = this.dotIdentifierConsumerStack.getCurrent();
            dotIdentifierConsumer.consumeIdentifier(enumType, true, false);
            dotIdentifierConsumer.consumeIdentifier(enumValue, false, true);
            return (SqmExpression)this.dotIdentifierConsumerStack.getCurrent().getConsumedPart();
        }
        return expressionContext.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
    }
    
    private Set<String> getPossibleEnumTypes(final HqlParser.ExpressionContext expressionContext) {
        if (expressionContext instanceof HqlParser.BarePrimaryExpressionContext && expressionContext.getChildCount() == 1) {
            ParseTree ctx;
            for (ctx = expressionContext.getChild(0); ctx instanceof HqlParser.PrimaryExpressionContext && ctx.getChildCount() == 1; ctx = ctx.getChild(0)) {}
            if (ctx instanceof HqlParser.GeneralPathFragmentContext && ctx.getChildCount() == 1) {
                ctx = ctx.getChild(0);
                if (ctx instanceof HqlParser.SimplePathContext) {
                    return this.creationContext.getJpaMetamodel().getEnumTypesForValue(ctx.getText());
                }
            }
        }
        return null;
    }
    
    private String getPossibleEnumValue(final HqlParser.ExpressionContext expressionContext) {
        if (expressionContext instanceof HqlParser.BarePrimaryExpressionContext && expressionContext.getChildCount() == 1) {
            ParseTree ctx;
            for (ctx = expressionContext.getChild(0); ctx instanceof HqlParser.PrimaryExpressionContext && ctx.getChildCount() == 1; ctx = ctx.getChild(0)) {}
            if (ctx instanceof HqlParser.GeneralPathFragmentContext && ctx.getChildCount() == 1) {
                ctx = ctx.getChild(0);
                if (ctx instanceof HqlParser.SimplePathContext) {
                    final HqlParser.SimplePathContext simplePathContext = (HqlParser.SimplePathContext)ctx;
                    final int size = simplePathContext.simplePathElement().size();
                    if (size == 0) {
                        return simplePathContext.getText();
                    }
                    return simplePathContext.simplePathElement(size - 1).identifier().getText();
                }
            }
        }
        return null;
    }
    
    @Override
    public SqmPredicate visitContainsPredicate(final HqlParser.ContainsPredicateContext ctx) {
        final boolean negated = ctx.NOT() != null;
        final SqmExpression<?> lhs = ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> rhs = ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpressible<?> lhsExpressible = lhs.getExpressible();
        if (lhsExpressible != null && !(lhsExpressible.getSqmType() instanceof BasicPluralType)) {
            throw new SemanticException("First operand for contains predicate must be a basic plural type expression, but found: " + lhsExpressible.getSqmType(), this.query);
        }
        final SelfRenderingSqmFunction<Boolean> contains = this.getFunctionDescriptor("array_contains").generateSqmExpression(Arrays.asList(lhs, rhs), (ReturnableType<Boolean>)null, this.creationContext.getQueryEngine());
        return new SqmBooleanExpressionPredicate(contains, negated, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmPredicate visitIncludesPredicate(final HqlParser.IncludesPredicateContext ctx) {
        final boolean negated = ctx.NOT() != null;
        final SqmExpression<?> lhs = ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> rhs = ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpressible<?> lhsExpressible = lhs.getExpressible();
        final SqmExpressible<?> rhsExpressible = rhs.getExpressible();
        if (lhsExpressible != null && !(lhsExpressible.getSqmType() instanceof BasicPluralType)) {
            throw new SemanticException("First operand for includes predicate must be a basic plural type expression, but found: " + lhsExpressible.getSqmType(), this.query);
        }
        if (rhsExpressible != null && !(rhsExpressible.getSqmType() instanceof BasicPluralType)) {
            throw new SemanticException("Second operand for includes predicate must be a basic plural type expression, but found: " + rhsExpressible.getSqmType(), this.query);
        }
        final SelfRenderingSqmFunction<Boolean> contains = this.getFunctionDescriptor("array_includes").generateSqmExpression(Arrays.asList(lhs, rhs), (ReturnableType<Boolean>)null, this.creationContext.getQueryEngine());
        return new SqmBooleanExpressionPredicate(contains, negated, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmPredicate visitIntersectsPredicate(final HqlParser.IntersectsPredicateContext ctx) {
        final boolean negated = ctx.NOT() != null;
        final SqmExpression<?> lhs = ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> rhs = ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpressible<?> lhsExpressible = lhs.getExpressible();
        if (lhsExpressible != null && !(lhsExpressible.getSqmType() instanceof BasicPluralType)) {
            throw new SemanticException("First operand for intersects predicate must be a basic plural type expression, but found: " + lhsExpressible.getSqmType(), this.query);
        }
        final SelfRenderingSqmFunction<Boolean> contains = this.getFunctionDescriptor("array_intersects").generateSqmExpression(Arrays.asList(lhs, rhs), (ReturnableType<Boolean>)null, this.creationContext.getQueryEngine());
        return new SqmBooleanExpressionPredicate(contains, negated, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmPredicate visitLikePredicate(final HqlParser.LikePredicateContext ctx) {
        final boolean negated = ctx.NOT() != null;
        final boolean caseSensitive = ctx.LIKE() != null;
        if (ctx.likeEscape() == null) {
            return new SqmLikePredicate(ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), negated, caseSensitive, this.creationContext.getNodeBuilder());
        }
        return new SqmLikePredicate(ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), ctx.likeEscape().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), negated, caseSensitive, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitLikeEscape(final HqlParser.LikeEscapeContext ctx) {
        final HqlParser.ParameterContext parameter = ctx.parameter();
        if (parameter instanceof HqlParser.NamedParameterContext) {
            return this.visitNamedParameter((HqlParser.NamedParameterContext)parameter, this.creationContext.getNodeBuilder().getCharacterType());
        }
        if (parameter instanceof HqlParser.PositionalParameterContext) {
            return this.visitPositionalParameter((HqlParser.PositionalParameterContext)parameter, this.creationContext.getNodeBuilder().getCharacterType());
        }
        final TerminalNode terminalNode = (TerminalNode)ctx.getChild(1);
        final String escape = QuotingHelper.unquoteStringLiteral(terminalNode.getText());
        if (escape.length() != 1) {
            throw new SemanticException("Escape character literals must have exactly a single character, but found: " + escape, this.query);
        }
        return new SqmLiteral(escape.charAt(0), (SqmExpressible<? super Object>)this.creationContext.getNodeBuilder().getCharacterType(), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmPredicate visitMemberOfPredicate(final HqlParser.MemberOfPredicateContext ctx) {
        final boolean negated = ctx.NOT() != null;
        final SqmPath<?> sqmPluralPath = this.consumeDomainPath(ctx.path());
        if (sqmPluralPath instanceof SqmPluralValuedSimplePath) {
            return new SqmMemberOfPredicate(ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), (SqmPluralValuedSimplePath)sqmPluralPath, negated, this.creationContext.getNodeBuilder());
        }
        throw new SemanticException("Operand of 'member of' operator must be a plural path", this.query);
    }
    
    @Override
    public SqmPredicate visitInPredicate(final HqlParser.InPredicateContext ctx) {
        final boolean negated = ctx.getChildCount() == 4;
        final SqmExpression<?> testExpression = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final HqlParser.InListContext inListContext = ctx.inList();
        if (inListContext instanceof HqlParser.ExplicitTupleInListContext) {
            final HqlParser.ExplicitTupleInListContext tupleExpressionListContext = (HqlParser.ExplicitTupleInListContext)inListContext;
            final int size = tupleExpressionListContext.getChildCount();
            final int estimatedSize = size >> 1;
            final String testExpressionJavaType = testExpression.getJavaTypeName();
            final boolean isEnum = testExpression.isEnum();
            this.parameterDeclarationContextStack.push(() -> size == 3);
            try {
                final List<SqmExpression<?>> listExpressions = new ArrayList<SqmExpression<?>>(estimatedSize);
                for (int i = 1; i < size; ++i) {
                    final ParseTree parseTree = tupleExpressionListContext.getChild(i);
                    if (parseTree instanceof HqlParser.ExpressionOrPredicateContext) {
                        final ParseTree child = parseTree.getChild(0);
                        final HqlParser.ExpressionContext expressionContext;
                        final Set<String> possibleEnumTypes;
                        if (isEnum && child instanceof HqlParser.ExpressionContext && (possibleEnumTypes = this.getPossibleEnumTypes(expressionContext = (HqlParser.ExpressionContext)child)) != null) {
                            listExpressions.add(this.resolveEnumShorthandLiteral(expressionContext, this.getPossibleEnumValue(expressionContext), testExpressionJavaType, possibleEnumTypes));
                        }
                        else {
                            listExpressions.add(child.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this));
                        }
                    }
                }
                return new SqmInListPredicate<Object>(testExpression, listExpressions, negated, this.creationContext.getNodeBuilder());
            }
            finally {
                this.parameterDeclarationContextStack.pop();
            }
        }
        if (inListContext instanceof HqlParser.ParamInListContext) {
            final HqlParser.ParamInListContext tupleExpressionListContext2 = (HqlParser.ParamInListContext)inListContext;
            this.parameterDeclarationContextStack.push(() -> true);
            try {
                return new SqmInListPredicate<Object>(testExpression, Collections.singletonList(tupleExpressionListContext2.parameter().accept((ParseTreeVisitor<? extends SqmExpression<T>>)this)), negated, this.creationContext.getNodeBuilder());
            }
            finally {
                this.parameterDeclarationContextStack.pop();
            }
        }
        if (inListContext instanceof HqlParser.SubqueryInListContext) {
            final HqlParser.SubqueryInListContext subQueryOrParamInListContext = (HqlParser.SubqueryInListContext)inListContext;
            final SqmSubQuery<?> subquery = this.visitSubquery(subQueryOrParamInListContext.subquery());
            return new SqmInSubQueryPredicate<Object>(testExpression, subquery, negated, this.creationContext.getNodeBuilder());
        }
        if (inListContext instanceof HqlParser.PersistentCollectionReferenceInListContext) {
            if (this.getCreationOptions().useStrictJpaCompliance()) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.HQL_COLLECTION_FUNCTION);
            }
            final HqlParser.PersistentCollectionReferenceInListContext collectionReferenceInListContext = (HqlParser.PersistentCollectionReferenceInListContext)inListContext;
            return new SqmInSubQueryPredicate<Object>(testExpression, this.createCollectionReferenceSubQuery(collectionReferenceInListContext.simplePath(), (TerminalNode)collectionReferenceInListContext.collectionQuantifier().getChild(0).getChild(0)), negated, this.creationContext.getNodeBuilder());
        }
        else {
            if (!(inListContext instanceof HqlParser.ArrayInListContext)) {
                throw new ParsingException("Unexpected IN predicate type [" + ctx.getClass().getSimpleName() + "] : " + ctx.getText());
            }
            if (this.getCreationOptions().useStrictJpaCompliance()) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.HQL_COLLECTION_FUNCTION);
            }
            final HqlParser.ArrayInListContext arrayInListContext = (HqlParser.ArrayInListContext)inListContext;
            final SqmExpression<?> arrayExpr = arrayInListContext.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            final SqmExpressible<?> arrayExpressible = arrayExpr.getExpressible();
            if (arrayExpressible != null) {
                if (!(arrayExpressible.getSqmType() instanceof BasicPluralType)) {
                    throw new SemanticException("Right operand for in-array predicate must be a basic plural type expression, but found: " + arrayExpressible.getSqmType(), this.query);
                }
                testExpression.applyInferableType(((BasicPluralType)arrayExpressible.getSqmType()).getElementType());
            }
            final SelfRenderingSqmFunction<Boolean> contains = this.getFunctionDescriptor("array_contains").generateSqmExpression(Arrays.asList(arrayExpr, testExpression), (ReturnableType<Boolean>)null, this.creationContext.getQueryEngine());
            return new SqmBooleanExpressionPredicate(contains, negated, this.creationContext.getNodeBuilder());
        }
    }
    
    @Override
    public SqmPredicate visitExistsCollectionPartPredicate(final HqlParser.ExistsCollectionPartPredicateContext ctx) {
        final SqmSubQuery<Object> subQuery = this.createCollectionReferenceSubQuery(ctx.simplePath(), null);
        return new SqmExistsPredicate(subQuery, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmPredicate visitExistsPredicate(final HqlParser.ExistsPredicateContext ctx) {
        final SqmExpression<?> expression = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        return new SqmExistsPredicate(expression, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmPredicate visitBooleanExpressionPredicate(final HqlParser.BooleanExpressionPredicateContext ctx) {
        final SqmExpression<?> expression = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        if (SqmUtil.resolveExpressibleJavaTypeClass(expression) != Boolean.class) {
            throw new SemanticException("Non-boolean expression used in predicate context: " + ctx.getText(), this.query);
        }
        final SqmExpression<Boolean> booleanExpression = (SqmExpression<Boolean>)expression;
        return new SqmBooleanExpressionPredicate(booleanExpression, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitEntityTypeExpression(final HqlParser.EntityTypeExpressionContext ctx) {
        final HqlParser.EntityTypeReferenceContext entityTypeReferenceContext = ctx.entityTypeReference();
        final HqlParser.ParameterContext parameter = entityTypeReferenceContext.parameter();
        final HqlParser.PathContext path = entityTypeReferenceContext.path();
        if (parameter != null) {
            return new SqmParameterizedEntityType(parameter.accept((ParseTreeVisitor<? extends SqmParameter<Object>>)this), this.creationContext.getNodeBuilder());
        }
        if (path != null) {
            final SqmPath<?> sqmPath = path.accept((ParseTreeVisitor<? extends SqmPath<?>>)this);
            return sqmPath.type();
        }
        throw new ParsingException("Could not interpret grammar context as entity type expression: " + ctx.getText());
    }
    
    @Override
    public SqmExpression<?> visitEntityIdExpression(final HqlParser.EntityIdExpressionContext ctx) {
        return this.visitEntityIdReference(ctx.entityIdReference());
    }
    
    @Override
    public SqmPath<?> visitEntityIdReference(final HqlParser.EntityIdReferenceContext ctx) {
        if (ctx.pathContinuation() != null) {
            throw new UnsupportedOperationException("Path continuation from 'id()' reference not yet implemented");
        }
        final SqmPath<?> sqmPath = this.consumeDomainPath(ctx.path());
        final DomainType<?> sqmPathType = sqmPath.getReferencedPathSource().getSqmPathType();
        if (sqmPathType instanceof IdentifiableDomainType) {
            final IdentifiableDomainType<?> identifiableType = (IdentifiableDomainType)sqmPathType;
            final SqmPathSource<?> identifierDescriptor = identifiableType.getIdentifierDescriptor();
            if (identifierDescriptor == null) {
                throw new FunctionArgumentException("Argument '" + sqmPath.getNavigablePath() + "' of 'id()' is a '" + identifiableType.getTypeName() + "' and does not have a well-defined '@Id' attribute");
            }
            return sqmPath.get(identifierDescriptor.getPathName());
        }
        else {
            if (sqmPath instanceof SqmAnyValuedSimplePath) {
                return sqmPath.resolvePathPart("{key}", true, this.processingStateStack.getCurrent().getCreationState());
            }
            throw new FunctionArgumentException("Argument '" + sqmPath.getNavigablePath() + "' of 'id()' does not resolve to an entity type");
        }
    }
    
    @Override
    public SqmExpression<?> visitEntityVersionExpression(final HqlParser.EntityVersionExpressionContext ctx) {
        return this.visitEntityVersionReference(ctx.entityVersionReference());
    }
    
    @Override
    public SqmPath<?> visitEntityVersionReference(final HqlParser.EntityVersionReferenceContext ctx) {
        final SqmPath<?> sqmPath = this.consumeDomainPath(ctx.path());
        final DomainType<?> sqmPathType = sqmPath.getReferencedPathSource().getSqmPathType();
        if (!(sqmPathType instanceof IdentifiableDomainType)) {
            throw new FunctionArgumentException("Argument '" + sqmPath.getNavigablePath() + "' of 'version()' does not resolve to an entity type");
        }
        final IdentifiableDomainType<?> identifiableType = (IdentifiableDomainType)sqmPathType;
        if (!identifiableType.hasVersionAttribute()) {
            throw new FunctionArgumentException("Argument '" + sqmPath.getNavigablePath() + "' of 'version()' is a '" + identifiableType.getTypeName() + "' and does not have a '@Version' attribute");
        }
        final SingularPersistentAttribute<Object, ?> versionAttribute = (SingularPersistentAttribute<Object, ?>)identifiableType.findVersionAttribute();
        return sqmPath.get((SingularAttribute<?, ?>)versionAttribute);
    }
    
    @Override
    public SqmPath<?> visitEntityNaturalIdExpression(final HqlParser.EntityNaturalIdExpressionContext ctx) {
        return this.visitEntityNaturalIdReference(ctx.entityNaturalIdReference());
    }
    
    @Override
    public SqmPath<?> visitEntityNaturalIdReference(final HqlParser.EntityNaturalIdReferenceContext ctx) {
        if (ctx.pathContinuation() != null) {
            throw new UnsupportedOperationException("Path continuation from 'naturalid()' reference not yet implemented");
        }
        final SqmPath<?> sqmPath = this.consumeDomainPath(ctx.path());
        final DomainType<?> sqmPathType = sqmPath.getReferencedPathSource().getSqmPathType();
        if (!(sqmPathType instanceof IdentifiableDomainType)) {
            throw new FunctionArgumentException("Argument '" + sqmPath.getNavigablePath() + "' of 'naturalid()' does not resolve to an entity type");
        }
        final IdentifiableDomainType<Object> identifiableType = (IdentifiableDomainType)sqmPathType;
        final List<? extends PersistentAttribute<Object, ?>> attributes = (List<? extends PersistentAttribute<Object, ?>>)identifiableType.findNaturalIdAttributes();
        if (attributes == null) {
            throw new FunctionArgumentException("Argument '" + sqmPath.getNavigablePath() + "' of 'naturalid()' is a '" + identifiableType.getTypeName() + "' and does not have a natural id");
        }
        if (attributes.size() > 1) {
            throw new FunctionArgumentException("Argument '" + sqmPath.getNavigablePath() + "' of 'naturalid()' is a '" + identifiableType.getTypeName() + "' and has a composite natural id");
        }
        final SingularAttribute<Object, ?> naturalIdAttribute = (SingularAttribute<Object, ?>)attributes.get(0);
        return sqmPath.get((SingularAttribute<?, ?>)naturalIdAttribute);
    }
    
    @Override
    public SqmFkExpression<?> visitToOneFkReference(final HqlParser.ToOneFkReferenceContext ctx) {
        final SqmPath<?> sqmPath = this.consumeDomainPath((HqlParser.PathContext)ctx.getChild(2));
        final SqmPathSource<?> toOneReference = sqmPath.getReferencedPathSource();
        final boolean validToOneRef = toOneReference.getBindableType() == Bindable.BindableType.SINGULAR_ATTRIBUTE && toOneReference instanceof EntitySqmPathSource;
        if (!validToOneRef) {
            throw new FunctionArgumentException(String.format(Locale.ROOT, "Argument '%s' of 'fk()' function is not a single-valued association", sqmPath.getNavigablePath()));
        }
        return new SqmFkExpression<Object>((SqmEntityValuedSimplePath)sqmPath);
    }
    
    @Override
    public SqmMapEntryReference<?, ?> visitMapEntrySelection(final HqlParser.MapEntrySelectionContext ctx) {
        return new SqmMapEntryReference<Object, Object>(this.consumePluralAttributeReference(ctx.path()), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmExpression<?> visitConcatenationExpression(final HqlParser.ConcatenationExpressionContext ctx) {
        if (ctx.getChildCount() != 3) {
            throw new SyntaxException("Expecting two operands to the '||' operator");
        }
        final SqmExpression<?> lhs = ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> rhs = ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpressible<?> lhsExpressible = lhs.getExpressible();
        final SqmExpressible<?> rhsExpressible = rhs.getExpressible();
        if (lhsExpressible != null && lhsExpressible.getSqmType() instanceof BasicPluralType) {
            if (rhsExpressible == null || rhsExpressible.getSqmType() instanceof BasicPluralType) {
                return this.getFunctionDescriptor("array_concat").generateSqmExpression(Arrays.asList(lhs, rhs), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
            }
            return this.getFunctionDescriptor("array_append").generateSqmExpression(Arrays.asList(lhs, rhs), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
        }
        else {
            if (rhsExpressible == null || !(rhsExpressible.getSqmType() instanceof BasicPluralType)) {
                return this.getFunctionDescriptor("concat").generateSqmExpression(Arrays.asList(lhs, rhs), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
            }
            if (lhsExpressible == null) {
                return this.getFunctionDescriptor("array_concat").generateSqmExpression(Arrays.asList(lhs, rhs), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
            }
            return this.getFunctionDescriptor("array_prepend").generateSqmExpression(Arrays.asList(lhs, rhs), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
        }
    }
    
    @Override
    public Object visitSignOperator(final HqlParser.SignOperatorContext ctx) {
        switch (((TerminalNode)ctx.getChild(0)).getSymbol().getType()) {
            case 30: {
                return UnaryArithmeticOperator.UNARY_PLUS;
            }
            case 31: {
                return UnaryArithmeticOperator.UNARY_MINUS;
            }
            default: {
                throw new ParsingException("Unrecognized sign operator");
            }
        }
    }
    
    @Override
    public Object visitAdditiveOperator(final HqlParser.AdditiveOperatorContext ctx) {
        switch (((TerminalNode)ctx.getChild(0)).getSymbol().getType()) {
            case 30: {
                return BinaryArithmeticOperator.ADD;
            }
            case 31: {
                return BinaryArithmeticOperator.SUBTRACT;
            }
            default: {
                throw new ParsingException("Unrecognized additive operator");
            }
        }
    }
    
    @Override
    public Object visitMultiplicativeOperator(final HqlParser.MultiplicativeOperatorContext ctx) {
        switch (((TerminalNode)ctx.getChild(0)).getSymbol().getType()) {
            case 32: {
                return BinaryArithmeticOperator.MULTIPLY;
            }
            case 33: {
                return this.creationOptions.isPortableIntegerDivisionEnabled() ? BinaryArithmeticOperator.DIVIDE_PORTABLE : BinaryArithmeticOperator.DIVIDE;
            }
            case 34: {
                return BinaryArithmeticOperator.MODULO;
            }
            default: {
                throw new ParsingException("Unrecognized multiplicative operator");
            }
        }
    }
    
    @Override
    public Object visitAdditionExpression(final HqlParser.AdditionExpressionContext ctx) {
        if (ctx.getChildCount() != 3) {
            throw new SyntaxException("Expecting two operands to the additive operator");
        }
        final SqmExpression<?> left = ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> right = ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final BinaryArithmeticOperator operator = ctx.additiveOperator().accept((ParseTreeVisitor<? extends BinaryArithmeticOperator>)this);
        TypecheckUtil.assertOperable(left, right, operator);
        return new SqmBinaryArithmetic(operator, left, right, this.creationContext.getJpaMetamodel(), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitMultiplicationExpression(final HqlParser.MultiplicationExpressionContext ctx) {
        if (ctx.getChildCount() != 3) {
            throw new SyntaxException("Expecting two operands to the multiplicative operator");
        }
        final SqmExpression<?> left = ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> right = ctx.expression(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final BinaryArithmeticOperator operator = ctx.multiplicativeOperator().accept((ParseTreeVisitor<? extends BinaryArithmeticOperator>)this);
        TypecheckUtil.assertOperable(left, right, operator);
        if (operator == BinaryArithmeticOperator.MODULO) {
            return this.getFunctionDescriptor("mod").generateSqmExpression(Arrays.asList(left, right), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
        }
        return new SqmBinaryArithmetic(operator, left, right, this.creationContext.getJpaMetamodel(), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitToDurationExpression(final HqlParser.ToDurationExpressionContext ctx) {
        return new SqmToDuration(ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this), this.toDurationUnit(ctx.datetimeField().accept((ParseTreeVisitor<? extends SqmExtractUnit<?>>)this)), (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Duration.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmDurationUnit<Long> toDurationUnit(final SqmExtractUnit<?> extractUnit) {
        return new SqmDurationUnit<Long>(extractUnit.getUnit(), this.resolveExpressibleTypeBasic(Long.class), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitFromDurationExpression(final HqlParser.FromDurationExpressionContext ctx) {
        final SqmExpression<?> expression = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        TypecheckUtil.assertDuration(expression);
        return new SqmByUnit(this.toDurationUnit(ctx.datetimeField().accept((ParseTreeVisitor<? extends SqmExtractUnit<?>>)this)), expression, this.resolveExpressibleTypeBasic(Long.class), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmUnaryOperation<?> visitUnaryExpression(final HqlParser.UnaryExpressionContext ctx) {
        final SqmExpression<?> expression = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final UnaryArithmeticOperator operator = ctx.signOperator().accept((ParseTreeVisitor<? extends UnaryArithmeticOperator>)this);
        TypecheckUtil.assertNumeric(expression, operator);
        return new SqmUnaryOperation<Object>(operator, expression);
    }
    
    @Override
    public Object visitGroupedExpression(final HqlParser.GroupedExpressionContext ctx) {
        return ctx.getChild(1).accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public Object visitCollateFunction(final HqlParser.CollateFunctionContext ctx) {
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.COLLATIONS);
        }
        final SqmExpression<?> expressionToCollate = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmCollation castTargetExpression = ctx.collation().accept((ParseTreeVisitor<? extends SqmCollation>)this);
        return this.getFunctionDescriptor("collate").generateSqmExpression(Arrays.asList(expressionToCollate, castTargetExpression), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public Object visitCollation(final HqlParser.CollationContext ctx) {
        final StringBuilder collation = new StringBuilder();
        final HqlParser.SimplePathContext simplePathContext = ctx.simplePath();
        final boolean quoted = simplePathContext.getStart().getType() == 222;
        if (quoted) {
            collation.append("\"");
        }
        collation.append(this.visitIdentifier(simplePathContext.identifier()));
        for (final HqlParser.SimplePathElementContext pathElementContext : simplePathContext.simplePathElement()) {
            collation.append(this.visitIdentifier(pathElementContext.identifier()));
        }
        if (quoted) {
            collation.append("\"");
        }
        return new SqmCollation(collation.toString(), null, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitTupleExpression(final HqlParser.TupleExpressionContext ctx) {
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.TUPLES);
        }
        final List<SqmExpression<?>> expressions = this.visitExpressions(ctx);
        return new SqmTuple(expressions, this.creationContext.getNodeBuilder());
    }
    
    private List<SqmExpression<?>> visitExpressions(final ParserRuleContext parentContext) {
        final int size = parentContext.getChildCount();
        final int estimateExpressionsCount = (size >> 1) - 1;
        final List<SqmExpression<?>> expressions = new ArrayList<SqmExpression<?>>(estimateExpressionsCount);
        for (int i = 0; i < size; ++i) {
            final ParseTree parseTree = parentContext.getChild(i);
            if (parseTree instanceof HqlParser.ExpressionOrPredicateContext) {
                expressions.add(parseTree.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this));
            }
        }
        return expressions;
    }
    
    @Override
    public Object visitCaseExpression(final HqlParser.CaseExpressionContext ctx) {
        return ctx.getChild(0).accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public SqmCaseSimple<?, ?> visitSimpleCaseList(final HqlParser.SimpleCaseListContext ctx) {
        final int size = ctx.simpleCaseWhen().size();
        final SqmExpression<?> expression = ctx.expressionOrPredicate().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmCaseSimple caseExpression = new SqmCaseSimple((SqmExpression<T>)expression, size, this.creationContext.getNodeBuilder());
        for (int i = 0; i < size; ++i) {
            final HqlParser.SimpleCaseWhenContext simpleCaseWhenContext = ctx.simpleCaseWhen(i);
            final HqlParser.ExpressionContext testExpression = simpleCaseWhenContext.expression();
            final Set<String> possibleEnumTypes;
            SqmExpression<?> test;
            if ((possibleEnumTypes = this.getPossibleEnumTypes(testExpression)) != null) {
                test = this.resolveEnumShorthandLiteral(testExpression, this.getPossibleEnumValue(testExpression), expression.getJavaTypeName(), possibleEnumTypes);
            }
            else {
                test = testExpression.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            }
            final SqmExpression<?> result = simpleCaseWhenContext.expressionOrPredicate().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            caseExpression.when(test, result);
        }
        final HqlParser.CaseOtherwiseContext caseOtherwiseContext = ctx.caseOtherwise();
        if (caseOtherwiseContext != null) {
            caseExpression.otherwise(caseOtherwiseContext.expressionOrPredicate().accept((ParseTreeVisitor<? extends SqmExpression>)this));
        }
        return caseExpression;
    }
    
    @Override
    public SqmCaseSearched<?> visitSearchedCaseList(final HqlParser.SearchedCaseListContext ctx) {
        final int size = ctx.searchedCaseWhen().size();
        final SqmCaseSearched caseExpression = new SqmCaseSearched(size, this.creationContext.getNodeBuilder());
        for (int i = 0; i < size; ++i) {
            final HqlParser.SearchedCaseWhenContext searchedCaseWhenContext = ctx.searchedCaseWhen(i);
            caseExpression.when(searchedCaseWhenContext.predicate().accept((ParseTreeVisitor<? extends SqmPredicate>)this), searchedCaseWhenContext.expressionOrPredicate().accept((ParseTreeVisitor<? extends SqmExpression>)this));
        }
        final HqlParser.CaseOtherwiseContext caseOtherwiseContext = ctx.caseOtherwise();
        if (caseOtherwiseContext != null) {
            caseExpression.otherwise(caseOtherwiseContext.expressionOrPredicate().accept((ParseTreeVisitor<? extends SqmExpression>)this));
        }
        return caseExpression;
    }
    
    @Override
    public SqmExpression<?> visitCurrentDateFunction(final HqlParser.CurrentDateFunctionContext ctx) {
        return this.getFunctionDescriptor("current_date").generateSqmExpression(this.resolveExpressibleTypeBasic(Date.class), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitCurrentTimeFunction(final HqlParser.CurrentTimeFunctionContext ctx) {
        return this.getFunctionDescriptor("current_time").generateSqmExpression(this.resolveExpressibleTypeBasic(Time.class), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitCurrentTimestampFunction(final HqlParser.CurrentTimestampFunctionContext ctx) {
        return this.getFunctionDescriptor("current_timestamp").generateSqmExpression(this.resolveExpressibleTypeBasic(Timestamp.class), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitInstantFunction(final HqlParser.InstantFunctionContext ctx) {
        return this.getFunctionDescriptor("instant").generateSqmExpression(this.resolveExpressibleTypeBasic(Instant.class), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitLocalDateFunction(final HqlParser.LocalDateFunctionContext ctx) {
        return this.getFunctionDescriptor("local_date").generateSqmExpression(this.resolveExpressibleTypeBasic(LocalDate.class), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitLocalTimeFunction(final HqlParser.LocalTimeFunctionContext ctx) {
        return this.getFunctionDescriptor("local_time").generateSqmExpression(this.resolveExpressibleTypeBasic(LocalTime.class), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitLocalDateTimeFunction(final HqlParser.LocalDateTimeFunctionContext ctx) {
        return this.getFunctionDescriptor("local_datetime").generateSqmExpression(this.resolveExpressibleTypeBasic(LocalDateTime.class), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitOffsetDateTimeFunction(final HqlParser.OffsetDateTimeFunctionContext ctx) {
        return this.getFunctionDescriptor("offset_datetime").generateSqmExpression(this.resolveExpressibleTypeBasic(OffsetDateTime.class), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitLiteralExpression(final HqlParser.LiteralExpressionContext ctx) {
        return ctx.getChild(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
    }
    
    @Override
    public SqmExpression<?> visitUnaryNumericLiteralExpression(final HqlParser.UnaryNumericLiteralExpressionContext ctx) {
        final TerminalNode node = (TerminalNode)ctx.getChild(1).getChild(0);
        String text;
        if (((TerminalNode)ctx.getChild(0).getChild(0)).getSymbol().getType() == 31) {
            text = "-" + node.getText();
        }
        else {
            text = node.getText();
        }
        switch (node.getSymbol().getType()) {
            case 3: {
                return this.integerLiteral(text);
            }
            case 4: {
                return this.longLiteral(text);
            }
            case 7: {
                return this.bigIntegerLiteral(text);
            }
            case 9: {
                return this.hexLiteral(text);
            }
            case 5: {
                return this.floatLiteral(text);
            }
            case 6: {
                return this.doubleLiteral(text);
            }
            case 8: {
                return this.bigDecimalLiteral(text);
            }
            default: {
                throw new ParsingException("Unexpected terminal node [" + text);
            }
        }
    }
    
    @Override
    public Object visitBinaryLiteral(final HqlParser.BinaryLiteralContext ctx) {
        final TerminalNode firstNode = (TerminalNode)ctx.getChild(0);
        if (firstNode.getSymbol().getType() == 12) {
            return this.binaryLiteral(firstNode.getText());
        }
        final StringBuilder text = new StringBuilder("x'");
        for (int size = ctx.getChildCount(), i = 0; i < size; ++i) {
            final TerminalNode hex = (TerminalNode)ctx.getChild(i);
            if (hex.getSymbol().getType() == 9) {
                final String hexText = hex.getText();
                if (hexText.length() != 4) {
                    throw new LiteralNumberFormatException("not a byte: " + hexText);
                }
                text.append(hexText, 2, hexText.length());
            }
        }
        return this.binaryLiteral(text.append("'").toString());
    }
    
    @Override
    public Object visitArrayLiteral(final HqlParser.ArrayLiteralContext ctx) {
        final List<HqlParser.ExpressionContext> expressionContexts = ctx.expression();
        final int count = expressionContexts.size();
        final List<SqmTypedNode<?>> arguments = new ArrayList<SqmTypedNode<?>>(count);
        for (final HqlParser.ExpressionContext expressionContext : expressionContexts) {
            arguments.add(expressionContext.accept((ParseTreeVisitor<? extends SqmTypedNode<?>>)this));
        }
        return this.getFunctionDescriptor("array").generateSqmExpression(arguments, (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public Object visitGeneralizedLiteral(final HqlParser.GeneralizedLiteralContext ctx) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SqmExpression<?> visitTerminal(final TerminalNode node) {
        if (node.getSymbol().getType() == -1) {
            return null;
        }
        switch (node.getSymbol().getType()) {
            case 10: {
                return this.stringLiteral(node.getText());
            }
            case 11: {
                return this.javaStringLiteral(node.getText());
            }
            case 3: {
                return this.integerLiteral(node.getText());
            }
            case 4: {
                return this.longLiteral(node.getText());
            }
            case 7: {
                return this.bigIntegerLiteral(node.getText());
            }
            case 9: {
                return this.hexLiteral(node.getText());
            }
            case 5: {
                return this.floatLiteral(node.getText());
            }
            case 6: {
                return this.doubleLiteral(node.getText());
            }
            case 8: {
                return this.bigDecimalLiteral(node.getText());
            }
            case 219: {
                return this.booleanLiteral(false);
            }
            case 218: {
                return this.booleanLiteral(true);
            }
            case 220: {
                return new SqmLiteralNull<Object>(this.creationContext.getNodeBuilder());
            }
            case 12: {
                return this.binaryLiteral(node.getText());
            }
            default: {
                throw new ParsingException("Unexpected terminal node [" + node.getText());
            }
        }
    }
    
    @Override
    public Object visitDateTimeLiteral(final HqlParser.DateTimeLiteralContext ctx) {
        return ctx.getChild(0).accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public Object visitLocalDateTimeLiteral(final HqlParser.LocalDateTimeLiteralContext ctx) {
        return ctx.localDateTime().accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public Object visitZonedDateTimeLiteral(final HqlParser.ZonedDateTimeLiteralContext ctx) {
        return ctx.zonedDateTime().accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public Object visitOffsetDateTimeLiteral(final HqlParser.OffsetDateTimeLiteralContext ctx) {
        if (ctx.offsetDateTime() != null) {
            return ctx.offsetDateTime().accept((ParseTreeVisitor<?>)this);
        }
        if (ctx.offsetDateTimeWithMinutes() != null) {
            return ctx.offsetDateTimeWithMinutes().accept((ParseTreeVisitor<?>)this);
        }
        return null;
    }
    
    @Override
    public Object visitDateLiteral(final HqlParser.DateLiteralContext ctx) {
        return ctx.date().accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public Object visitTimeLiteral(final HqlParser.TimeLiteralContext ctx) {
        return ctx.time().accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public Object visitJdbcTimestampLiteral(final HqlParser.JdbcTimestampLiteralContext ctx) {
        final HqlParser.DateTimeContext dateTime = ctx.dateTime();
        if (dateTime != null) {
            return dateTime.accept((ParseTreeVisitor<?>)this);
        }
        return this.sqlTimestampLiteralFrom(ctx.genericTemporalLiteralText().getText());
    }
    
    @Override
    public Object visitJdbcDateLiteral(final HqlParser.JdbcDateLiteralContext ctx) {
        final HqlParser.DateContext date = ctx.date();
        if (date != null) {
            return date.accept((ParseTreeVisitor<?>)this);
        }
        return this.sqlDateLiteralFrom(ctx.genericTemporalLiteralText().getText());
    }
    
    @Override
    public Object visitJdbcTimeLiteral(final HqlParser.JdbcTimeLiteralContext ctx) {
        final HqlParser.TimeContext time = ctx.time();
        if (time != null) {
            return time.accept((ParseTreeVisitor<?>)this);
        }
        return this.sqlTimeLiteralFrom(ctx.genericTemporalLiteralText().getText());
    }
    
    @Override
    public Object visitDateTime(final HqlParser.DateTimeContext ctx) {
        return ctx.getChild(0).accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public Object visitLocalDateTime(final HqlParser.LocalDateTimeContext ctx) {
        return this.localDateTimeLiteralFrom(ctx.date(), ctx.time());
    }
    
    @Override
    public Object visitOffsetDateTime(final HqlParser.OffsetDateTimeContext ctx) {
        return this.offsetDatetimeLiteralFrom(ctx.date(), ctx.time(), ctx.offset());
    }
    
    @Override
    public Object visitOffsetDateTimeWithMinutes(final HqlParser.OffsetDateTimeWithMinutesContext ctx) {
        return this.offsetDatetimeLiteralFrom(ctx.date(), ctx.time(), ctx.offsetWithMinutes());
    }
    
    @Override
    public Object visitZonedDateTime(final HqlParser.ZonedDateTimeContext ctx) {
        return this.zonedDateTimeLiteralFrom(ctx.date(), ctx.time(), ctx.zoneId());
    }
    
    private SqmLiteral<?> localDateTimeLiteralFrom(final HqlParser.DateContext date, final HqlParser.TimeContext time) {
        return new SqmLiteral<Object>(LocalDateTime.of(localDate(date), localTime(time)), this.resolveExpressibleTypeBasic(LocalDateTime.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmLiteral<?> zonedDateTimeLiteralFrom(final HqlParser.DateContext date, final HqlParser.TimeContext time, final HqlParser.ZoneIdContext timezone) {
        return new SqmLiteral<Object>(ZonedDateTime.of(localDate(date), localTime(time), this.visitZoneId(timezone)), this.resolveExpressibleTypeBasic(ZonedDateTime.class), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public ZoneId visitZoneId(final HqlParser.ZoneIdContext ctx) {
        final TerminalNode firstChild = (TerminalNode)ctx.getChild(0);
        String timezoneText;
        if (firstChild.getSymbol().getType() == 10) {
            timezoneText = QuotingHelper.unquoteStringLiteral(ctx.getText());
        }
        else {
            timezoneText = ctx.getText();
        }
        final String timezoneFullName = ZoneId.SHORT_IDS.get(timezoneText);
        if (timezoneFullName == null) {
            return ZoneId.of(timezoneText);
        }
        return ZoneId.of(timezoneFullName);
    }
    
    private SqmLiteral<?> offsetDatetimeLiteralFrom(final HqlParser.DateContext date, final HqlParser.TimeContext time, final HqlParser.OffsetContext offset) {
        return new SqmLiteral<Object>(OffsetDateTime.of(localDate(date), localTime(time), zoneOffset(offset)), this.resolveExpressibleTypeBasic(OffsetDateTime.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmLiteral<?> offsetDatetimeLiteralFrom(final HqlParser.DateContext date, final HqlParser.TimeContext time, final HqlParser.OffsetWithMinutesContext offset) {
        return new SqmLiteral<Object>(OffsetDateTime.of(localDate(date), localTime(time), zoneOffset(offset)), this.resolveExpressibleTypeBasic(OffsetDateTime.class), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitDate(final HqlParser.DateContext ctx) {
        return new SqmLiteral(localDate(ctx), (SqmExpressible<? super Object>)this.resolveExpressibleTypeBasic(LocalDate.class), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitTime(final HqlParser.TimeContext ctx) {
        return new SqmLiteral(localTime(ctx), (SqmExpressible<? super Object>)this.resolveExpressibleTypeBasic(LocalTime.class), this.creationContext.getNodeBuilder());
    }
    
    private static LocalTime localTime(final HqlParser.TimeContext ctx) {
        final int hour = Integer.parseInt(ctx.hour().getText());
        final int minute = Integer.parseInt(ctx.minute().getText());
        final HqlParser.SecondContext secondContext = ctx.second();
        if (secondContext == null) {
            return LocalTime.of(hour, minute);
        }
        final String secondText = secondContext.getText();
        final int index = secondText.indexOf(46);
        if (index < 0) {
            return LocalTime.of(hour, minute, Integer.parseInt(secondText));
        }
        final String secondFractions = secondText.substring(index + 1);
        return LocalTime.of(hour, minute, Integer.parseInt(secondText.substring(0, index)), Integer.parseInt(secondFractions) * (int)Math.pow(10.0, 9 - secondFractions.length()));
    }
    
    private static LocalDate localDate(final HqlParser.DateContext ctx) {
        return LocalDate.of(Integer.parseInt(ctx.year().getText()), Integer.parseInt(ctx.month().getText()), Integer.parseInt(ctx.day().getText()));
    }
    
    private static ZoneOffset zoneOffset(final HqlParser.OffsetContext offset) {
        final int factor = (((TerminalNode)offset.getChild(0)).getSymbol().getType() == 30) ? 1 : -1;
        final int hour = factor * Integer.parseInt(offset.hour().getText());
        if (offset.getChildCount() == 2) {
            return ZoneOffset.ofHours(hour);
        }
        return ZoneOffset.ofHoursMinutes(hour, factor * Integer.parseInt(offset.minute().getText()));
    }
    
    private static ZoneOffset zoneOffset(final HqlParser.OffsetWithMinutesContext offset) {
        final int factor = (((TerminalNode)offset.getChild(0)).getSymbol().getType() == 30) ? 1 : -1;
        final int hour = factor * Integer.parseInt(offset.hour().getText());
        if (offset.getChildCount() == 2) {
            return ZoneOffset.ofHours(hour);
        }
        return ZoneOffset.ofHoursMinutes(hour, factor * Integer.parseInt(offset.minute().getText()));
    }
    
    private SqmLiteral<?> sqlTimestampLiteralFrom(final String literalText) {
        final TemporalAccessor parsed = DateTimeUtils.DATE_TIME.parse(literalText.subSequence(1, literalText.length() - 1));
        try {
            final ZonedDateTime zonedDateTime = ZonedDateTime.from(parsed);
            final Calendar literal = GregorianCalendar.from(zonedDateTime);
            return new SqmLiteral<Object>(literal, this.resolveExpressibleTypeBasic(Calendar.class), this.creationContext.getNodeBuilder());
        }
        catch (final DateTimeException dte) {
            final LocalDateTime localDateTime = LocalDateTime.from(parsed);
            final Timestamp literal2 = Timestamp.valueOf(localDateTime);
            return new SqmLiteral<Object>(literal2, this.resolveExpressibleTypeBasic(Timestamp.class), this.creationContext.getNodeBuilder());
        }
    }
    
    private SqmLiteral<Date> sqlDateLiteralFrom(final String literalText) {
        final LocalDate localDate = LocalDate.from(DateTimeFormatter.ISO_LOCAL_DATE.parse(literalText.subSequence(1, literalText.length() - 1)));
        final Date literal = Date.valueOf(localDate);
        return new SqmLiteral<Date>(literal, this.resolveExpressibleTypeBasic(Date.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmLiteral<Time> sqlTimeLiteralFrom(final String literalText) {
        final LocalTime localTime = LocalTime.from(DateTimeFormatter.ISO_LOCAL_TIME.parse(literalText.subSequence(1, literalText.length() - 1)));
        final Time literal = Time.valueOf(localTime);
        return new SqmLiteral<Time>(literal, this.resolveExpressibleTypeBasic(Time.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmLiteral<Boolean> booleanLiteral(final boolean value) {
        return new SqmLiteral<Boolean>(value, this.resolveExpressibleTypeBasic(Boolean.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmLiteral<String> stringLiteral(final String text) {
        return new SqmLiteral<String>(QuotingHelper.unquoteStringLiteral(text), this.resolveExpressibleTypeBasic(String.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmLiteral<String> javaStringLiteral(final String text) {
        final String unquoted = QuotingHelper.unquoteJavaStringLiteral(text);
        return new SqmLiteral<String>(unquoted, this.resolveExpressibleTypeBasic(String.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmLiteral<byte[]> binaryLiteral(final String text) {
        return new SqmLiteral<byte[]>(PrimitiveByteArrayJavaType.INSTANCE.fromString(CharSequenceHelper.subSequence(text, 2, text.length() - 1)), this.resolveExpressibleTypeBasic(byte[].class), this.creationContext.getNodeBuilder());
    }
    
    private SqmHqlNumericLiteral<Integer> integerLiteral(String text) {
        text = text.replace("_", "");
        if (this.isHexOrOctal(text)) {
            final int intValue = Integer.decode(text);
            text = Integer.toString(intValue);
        }
        return new SqmHqlNumericLiteral<Integer>(text, this.integerDomainType, this.creationContext.getNodeBuilder());
    }
    
    private boolean isHexOrOctal(final String text) {
        return text.startsWith("0x") || text.startsWith("-0x") || ((text.startsWith("0") && text.length() > 1) || (text.startsWith("-0") && text.length() > 2));
    }
    
    private SqmHqlNumericLiteral<Long> longLiteral(final String text) {
        assert text.endsWith("l") || text.endsWith("L");
        return new SqmHqlNumericLiteral<Long>(text.substring(0, text.length() - 1).replace("_", ""), this.resolveExpressibleTypeBasic(Long.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmHqlNumericLiteral<BigInteger> bigIntegerLiteral(final String text) {
        assert text.endsWith("bi") || text.endsWith("BI");
        return new SqmHqlNumericLiteral<BigInteger>(text.substring(0, text.length() - 2).replace("_", ""), this.resolveExpressibleTypeBasic(BigInteger.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmHqlNumericLiteral<? extends Number> floatLiteral(final String text) {
        assert text.endsWith("f") || text.endsWith("F");
        return new SqmHqlNumericLiteral<Number>(text.substring(0, text.length() - 1).replace("_", ""), this.resolveExpressibleTypeBasic(Float.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmHqlNumericLiteral<Double> doubleLiteral(String text) {
        if (text.endsWith("d") || text.endsWith("D")) {
            text = text.substring(0, text.length() - 1);
        }
        return new SqmHqlNumericLiteral<Double>(text.replace("_", ""), this.resolveExpressibleTypeBasic(Double.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmHqlNumericLiteral<BigDecimal> bigDecimalLiteral(final String text) {
        assert text.endsWith("bd") || text.endsWith("BD");
        return new SqmHqlNumericLiteral<BigDecimal>(text.substring(0, text.length() - 2).replace("_", ""), this.resolveExpressibleTypeBasic(BigDecimal.class), this.creationContext.getNodeBuilder());
    }
    
    private SqmHqlNumericLiteral<? extends Number> hexLiteral(final String text) {
        if (text.endsWith("l") || text.endsWith("L")) {
            return this.longLiteral(text);
        }
        return this.integerLiteral(text);
    }
    
    private <J> BasicType<J> resolveExpressibleTypeBasic(final Class<J> javaType) {
        return this.creationContext.getTypeConfiguration().standardBasicTypeForJavaType(javaType);
    }
    
    @Override
    public Object visitParameterExpression(final HqlParser.ParameterExpressionContext ctx) {
        return ctx.getChild(0).accept((ParseTreeVisitor<?>)this);
    }
    
    @Override
    public SqmNamedParameter<?> visitNamedParameter(final HqlParser.NamedParameterContext ctx) {
        return this.visitNamedParameter(ctx, (SqmExpressible<?>)null);
    }
    
    private <T> SqmNamedParameter<T> visitNamedParameter(final HqlParser.NamedParameterContext ctx, final SqmExpressible<T> expressibleType) {
        this.parameterStyle = this.parameterStyle.withNamed();
        return this.resolveParameter(new SqmNamedParameter<T>(ctx.getChild(1).getText(), this.parameterDeclarationContextStack.getCurrent().isMultiValuedBindingAllowed(), expressibleType, this.creationContext.getNodeBuilder()));
    }
    
    @Override
    public SqmPositionalParameter<?> visitPositionalParameter(final HqlParser.PositionalParameterContext ctx) {
        return this.visitPositionalParameter(ctx, (SqmExpressible<?>)null);
    }
    
    private <T> SqmPositionalParameter<T> visitPositionalParameter(final HqlParser.PositionalParameterContext ctx, final SqmExpressible<T> expressibleType) {
        if (ctx.getChildCount() == 1) {
            throw new ParameterLabelException("Unlabeled ordinal parameter ('?' rather than ?1)");
        }
        this.parameterStyle = this.parameterStyle.withPositional();
        return this.resolveParameter(new SqmPositionalParameter<T>(Integer.parseInt(ctx.getChild(1).getText()), this.parameterDeclarationContextStack.getCurrent().isMultiValuedBindingAllowed(), expressibleType, this.creationContext.getNodeBuilder()));
    }
    
    private <T extends AbstractSqmParameter<?>> T resolveParameter(final T parameter) {
        if (this.parameters == null) {
            this.parameters = new HashMap<Object, AbstractSqmParameter<?>>();
        }
        final Object key = (parameter.getName() == null) ? parameter.getPosition() : parameter.getName();
        final AbstractSqmParameter<?> existingParameter = this.parameters.putIfAbsent(key, parameter);
        if (existingParameter == null) {
            this.parameterCollector.addParameter(parameter);
            return parameter;
        }
        if (existingParameter.allowMultiValuedBinding() && !parameter.allowMultiValuedBinding()) {
            existingParameter.disallowMultiValuedBinding();
        }
        return (T)existingParameter;
    }
    
    private String toName(final HqlParser.JpaNonstandardFunctionNameContext ctx) {
        return (ctx.STRING_LITERAL() == null) ? ctx.identifier().getText().toLowerCase() : QuotingHelper.unquoteStringLiteral(ctx.STRING_LITERAL().getText()).toLowerCase();
    }
    
    @Override
    public SqmExpression<?> visitJpaNonstandardFunction(final HqlParser.JpaNonstandardFunctionContext ctx) {
        final String functionName = this.toName(ctx.jpaNonstandardFunctionName());
        final HqlParser.GenericFunctionArgumentsContext argumentsContext = ctx.genericFunctionArguments();
        final List<SqmTypedNode<?>> functionArguments = (List<SqmTypedNode<?>>)((argumentsContext == null) ? Collections.emptyList() : argumentsContext.accept((ParseTreeVisitor<? extends List<Object>>)this));
        final BasicType<?> returnableType = this.returnType(ctx.castTarget());
        SqmFunctionDescriptor functionTemplate = this.getFunctionDescriptor(functionName);
        if (functionTemplate == null) {
            functionTemplate = new NamedSqmFunctionDescriptor(functionName, true, null, StandardFunctionReturnTypeResolvers.invariant(returnableType), null);
        }
        return functionTemplate.generateSqmExpression(functionArguments, returnableType, this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitColumnFunction(final HqlParser.ColumnFunctionContext ctx) {
        final String columnName = this.toName(ctx.jpaNonstandardFunctionName());
        final SemanticPathPart semanticPathPart = this.visitPath(ctx.path());
        final BasicType<?> resultType = this.returnType(ctx.castTarget());
        return new SqlColumn(columnName, resultType).generateSqmExpression((SqmTypedNode<?>)semanticPathPart, resultType, this.creationContext.getQueryEngine());
    }
    
    private BasicType<?> returnType(final HqlParser.CastTargetContext castTarget) {
        if (castTarget == null) {
            return SemanticQueryBuilder.OBJECT_BASIC_TYPE;
        }
        return (BasicType)this.visitCastTarget(castTarget).getType();
    }
    
    @Override
    public String visitGenericFunctionName(final HqlParser.GenericFunctionNameContext ctx) {
        final StringBuilder functionName = new StringBuilder(this.visitIdentifier(ctx.simplePath().identifier()));
        for (final HqlParser.SimplePathElementContext sp : ctx.simplePath().simplePathElement()) {
            functionName.append('.').append(this.visitIdentifier(sp.identifier()));
        }
        return functionName.toString();
    }
    
    private String getFunctionName(final HqlParser.GenericFunctionContext ctx) {
        final String originalFunctionName = this.visitGenericFunctionName(ctx.genericFunctionName());
        final String functionName = originalFunctionName.toLowerCase();
        if (this.creationOptions.useStrictJpaCompliance() && !SemanticQueryBuilder.JPA_STANDARD_FUNCTIONS.contains(functionName)) {
            throw new StrictJpaComplianceViolation("Encountered non-compliant non-standard function call [" + originalFunctionName + "], but strict JPA compliance was requested; use FUNCTION(functionName[,...]) syntax name instead", StrictJpaComplianceViolation.Type.FUNCTION_CALL);
        }
        return functionName;
    }
    
    @Override
    public Object visitGenericFunction(final HqlParser.GenericFunctionContext ctx) {
        final SqmFunctionDescriptor functionTemplate = this.getFunctionTemplate(ctx);
        final List<SqmTypedNode<?>> functionArguments = this.getFunctionArguments(ctx);
        final SqmPredicate filterExpression = this.getFilterExpression(ctx);
        SqmFunction<?> function = null;
        switch (functionTemplate.getFunctionKind()) {
            case ORDERED_SET_AGGREGATE: {
                function = functionTemplate.generateOrderedSetAggregateSqmExpression(functionArguments, filterExpression, (ctx.withinGroupClause() == null) ? null : this.visitOrderByClause(ctx.withinGroupClause().orderByClause(), false), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
                break;
            }
            case AGGREGATE: {
                function = functionTemplate.generateAggregateSqmExpression(functionArguments, filterExpression, (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
                break;
            }
            case WINDOW: {
                function = functionTemplate.generateWindowSqmExpression(functionArguments, filterExpression, null, null, (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
                break;
            }
            default: {
                function = functionTemplate.generateSqmExpression(functionArguments, (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
                break;
            }
        }
        return this.applyOverClause(ctx.overClause(), function);
    }
    
    private SqmFunctionDescriptor getFunctionTemplate(final HqlParser.GenericFunctionContext ctx) {
        final String functionName = this.getFunctionName(ctx);
        final SqmFunctionDescriptor functionTemplate = this.getFunctionDescriptor(functionName);
        if (functionTemplate == null) {
            return new NamedSqmFunctionDescriptor(functionName, true, null, StandardFunctionReturnTypeResolvers.invariant(this.resolveExpressibleTypeBasic(Object.class)), null, functionName, inferFunctionKind(ctx), null, SqlAstNodeRenderingMode.DEFAULT);
        }
        final FunctionKind functionKind = functionTemplate.getFunctionKind();
        if (ctx.filterClause() != null && functionKind == FunctionKind.NORMAL) {
            throw new SemanticException("'FILTER' clause is illegal for non-aggregate function: " + functionName, this.query);
        }
        if (ctx.overClause() != null && functionKind == FunctionKind.NORMAL) {
            throw new SemanticException("'OVER' clause is illegal for non-aggregate function: " + functionName, this.query);
        }
        if (ctx.withinGroupClause() != null && functionKind == FunctionKind.NORMAL) {
            throw new SemanticException("'WITHIN' GROUP clause is illegal for non-aggregate function: " + functionName, this.query);
        }
        if (ctx.overClause() == null && functionKind == FunctionKind.WINDOW) {
            throw new SemanticException("'OVER' clause is mandatory for window-only function: " + functionName, this.query);
        }
        if (ctx.withinGroupClause() == null && ctx.overClause() == null && functionKind == FunctionKind.ORDERED_SET_AGGREGATE) {
            throw new SemanticException("'WITHIN GROUP' or 'OVER' clause is mandatory for ordered set aggregate function: " + functionName, this.query);
        }
        if (ctx.nullsClause() != null) {
            final String s = functionName;
            switch (s) {
                case "lag":
                case "lead":
                case "first_value":
                case "last_value":
                case "nth_value": {
                    break;
                }
                default: {
                    throw new SemanticException("'RESPECT NULLS' or 'IGNORE NULLS' are illegal for function: " + functionName, this.query);
                }
            }
        }
        if (ctx.nthSideClause() != null && !"nth_value".equals(functionName)) {
            throw new SemanticException("'FROM FIRST' or 'FROM LAST' are illegal for function: " + functionName, this.query);
        }
        return functionTemplate;
    }
    
    private static FunctionKind inferFunctionKind(final HqlParser.GenericFunctionContext ctx) {
        if (ctx.withinGroupClause() != null) {
            return FunctionKind.ORDERED_SET_AGGREGATE;
        }
        if (ctx.overClause() != null) {
            return FunctionKind.WINDOW;
        }
        if (ctx.filterClause() != null) {
            return FunctionKind.AGGREGATE;
        }
        return FunctionKind.NORMAL;
    }
    
    private List<SqmTypedNode<?>> getFunctionArguments(final HqlParser.GenericFunctionContext ctx) {
        if (ctx.genericFunctionArguments() != null) {
            final List<SqmTypedNode<?>> node = ctx.genericFunctionArguments().accept((ParseTreeVisitor<? extends List<SqmTypedNode<?>>>)this);
            return node;
        }
        if (ctx.ASTERISK() != null) {
            return (List<SqmTypedNode<?>>)Collections.singletonList(new SqmStar(this.getCreationContext().getNodeBuilder()));
        }
        return Collections.emptyList();
    }
    
    @Override
    public Object visitListaggFunction(final HqlParser.ListaggFunctionContext ctx) {
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation("Encountered non-compliant non-standard function call [listagg], but strict JPA compliance was requested; use FUNCTION(functionName[,...]) syntax name instead", StrictJpaComplianceViolation.Type.FUNCTION_CALL);
        }
        final SqmFunctionDescriptor functionTemplate = this.getFunctionDescriptor("listagg");
        if (functionTemplate == null) {
            throw new SemanticException("The listagg() function was not registered for the dialect", this.query);
        }
        return this.applyOverClause(ctx.overClause(), functionTemplate.generateOrderedSetAggregateSqmExpression(this.getListaggArguments(ctx), this.getFilterExpression(ctx), (ctx.withinGroupClause() == null) ? null : this.visitOrderByClause(ctx.withinGroupClause().orderByClause(), false), (ReturnableType<Object>)null, this.creationContext.getQueryEngine()));
    }
    
    private List<SqmTypedNode<?>> getListaggArguments(final HqlParser.ListaggFunctionContext ctx) {
        final SqmExpression<?> firstArgument = ctx.expressionOrPredicate(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> secondArgument = ctx.expressionOrPredicate(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final HqlParser.OnOverflowClauseContext overflowCtx = ctx.onOverflowClause();
        final List<SqmTypedNode<?>> functionArguments = new ArrayList<SqmTypedNode<?>>(3);
        if (ctx.DISTINCT() != null) {
            functionArguments.add(new SqmDistinct<Object>((SqmExpression<Object>)firstArgument, this.creationContext.getNodeBuilder()));
        }
        else {
            functionArguments.add(firstArgument);
        }
        if (overflowCtx != null) {
            if (overflowCtx.ERROR() != null) {
                functionArguments.add(new SqmOverflow<Object>((SqmExpression<Object>)secondArgument, null, false));
            }
            else {
                SqmExpression<?> fillerExpression;
                if (overflowCtx.expression() != null) {
                    fillerExpression = overflowCtx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
                }
                else {
                    fillerExpression = new SqmLiteral<Object>("...", this.resolveExpressibleTypeBasic(String.class), secondArgument.nodeBuilder());
                }
                final boolean withCount = overflowCtx.WITH() != null;
                functionArguments.add(new SqmOverflow<Object>((SqmExpression<Object>)secondArgument, (SqmExpression<Object>)fillerExpression, withCount));
            }
        }
        else {
            functionArguments.add(secondArgument);
        }
        return functionArguments;
    }
    
    @Override
    public List<SqmTypedNode<?>> visitGenericFunctionArguments(final HqlParser.GenericFunctionArgumentsContext ctx) {
        final List<HqlParser.ExpressionOrPredicateContext> argumentContexts = ctx.expressionOrPredicate();
        final int count = argumentContexts.size();
        final List<SqmTypedNode<?>> arguments = new ArrayList<SqmTypedNode<?>>(count + 1);
        final HqlParser.DatetimeFieldContext datetimeFieldContext = ctx.datetimeField();
        if (datetimeFieldContext != null) {
            arguments.add(this.toDurationUnit(datetimeFieldContext.accept((ParseTreeVisitor<? extends SqmExtractUnit<?>>)this)));
        }
        for (int i = 0; i < count - 1; ++i) {
            final HqlParser.ExpressionOrPredicateContext argumentContext = argumentContexts.get(i);
            arguments.add(argumentContext.accept((ParseTreeVisitor<? extends SqmTypedNode<?>>)this));
        }
        final HqlParser.ExpressionOrPredicateContext argumentContext2 = argumentContexts.get(count - 1);
        arguments.add(this.visitFinalFunctionArgument(argumentContext2));
        if (ctx.DISTINCT() != null) {
            final NodeBuilder nodeBuilder = this.getCreationContext().getNodeBuilder();
            if (arguments.size() != 1) {
                final List<SqmTypedNode<?>> newArguments = new ArrayList<SqmTypedNode<?>>(1);
                final List<SqmExpression<?>> expressions = (List<SqmExpression<?>>)arguments;
                newArguments.add(new SqmDistinct<Object>(new SqmTuple<Object>(expressions, nodeBuilder), nodeBuilder));
                return newArguments;
            }
            arguments.set(0, new SqmDistinct<Object>((SqmExpression<Object>)arguments.get(0), nodeBuilder));
        }
        return arguments;
    }
    
    private SqmExpression<?> visitFinalFunctionArgument(final ParseTree expression) {
        this.parameterDeclarationContextStack.push(() -> !this.creationOptions.useStrictJpaCompliance());
        try {
            return expression.accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        }
        finally {
            this.parameterDeclarationContextStack.pop();
        }
    }
    
    private SqmFunctionDescriptor getFunctionDescriptor(final String name) {
        return this.creationContext.getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor(name);
    }
    
    @Override
    public SqmExtractUnit<?> visitDatetimeField(final HqlParser.DatetimeFieldContext ctx) {
        final NodeBuilder nodeBuilder = this.creationContext.getNodeBuilder();
        switch (((TerminalNode)ctx.getChild(0)).getSymbol().getType()) {
            case 75: {
                return new SqmExtractUnit<Object>(TemporalUnit.DAY, this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 149: {
                return new SqmExtractUnit<Object>(TemporalUnit.MONTH, this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 216: {
                return new SqmExtractUnit<Object>(TemporalUnit.YEAR, this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 108: {
                return new SqmExtractUnit<Object>(TemporalUnit.HOUR, this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 148: {
                return new SqmExtractUnit<Object>(TemporalUnit.MINUTE, this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 184: {
                return new SqmExtractUnit<Object>(TemporalUnit.SECOND, this.resolveExpressibleTypeBasic(Float.class), nodeBuilder);
            }
            case 150: {
                return new SqmExtractUnit<Object>(TemporalUnit.NANOSECOND, this.resolveExpressibleTypeBasic(Long.class), nodeBuilder);
            }
            case 210: {
                return new SqmExtractUnit<Object>(TemporalUnit.WEEK, this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 176: {
                return new SqmExtractUnit<Object>(TemporalUnit.QUARTER, this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 88: {
                return new SqmExtractUnit<Object>(TemporalUnit.EPOCH, this.resolveExpressibleTypeBasic(Long.class), nodeBuilder);
            }
            default: {
                throw new ParsingException("Unsupported datetime field [" + ctx.getText());
            }
        }
    }
    
    @Override
    public Object visitDayField(final HqlParser.DayFieldContext ctx) {
        final NodeBuilder nodeBuilder = this.creationContext.getNodeBuilder();
        switch (((TerminalNode)ctx.getChild(2)).getSymbol().getType()) {
            case 149: {
                return new SqmExtractUnit(TemporalUnit.DAY_OF_MONTH, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 210: {
                return new SqmExtractUnit(TemporalUnit.DAY_OF_WEEK, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 216: {
                return new SqmExtractUnit(TemporalUnit.DAY_OF_YEAR, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            default: {
                throw new ParsingException("Unsupported day field [" + ctx.getText());
            }
        }
    }
    
    @Override
    public Object visitWeekField(final HqlParser.WeekFieldContext ctx) {
        final NodeBuilder nodeBuilder = this.creationContext.getNodeBuilder();
        switch (((TerminalNode)ctx.getChild(2)).getSymbol().getType()) {
            case 149: {
                return new SqmExtractUnit(TemporalUnit.WEEK_OF_MONTH, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 216: {
                return new SqmExtractUnit(TemporalUnit.WEEK_OF_YEAR, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            default: {
                throw new ParsingException("Unsupported week field [" + ctx.getText());
            }
        }
    }
    
    @Override
    public Object visitDateOrTimeField(final HqlParser.DateOrTimeFieldContext ctx) {
        final NodeBuilder nodeBuilder = this.creationContext.getNodeBuilder();
        switch (((TerminalNode)ctx.getChild(0)).getSymbol().getType()) {
            case 73: {
                return this.isExtractingJdbcTemporalType ? new SqmExtractUnit(TemporalUnit.DATE, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Date.class), nodeBuilder) : new SqmExtractUnit(TemporalUnit.DATE, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(LocalDate.class), nodeBuilder);
            }
            case 193: {
                return this.isExtractingJdbcTemporalType ? new SqmExtractUnit(TemporalUnit.TIME, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Time.class), nodeBuilder) : new SqmExtractUnit(TemporalUnit.TIME, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(LocalTime.class), nodeBuilder);
            }
            default: {
                throw new ParsingException("Unsupported date or time field [" + ctx.getText());
            }
        }
    }
    
    @Override
    public Object visitTimeZoneField(final HqlParser.TimeZoneFieldContext ctx) {
        final NodeBuilder nodeBuilder = this.creationContext.getNodeBuilder();
        switch (((TerminalNode)ctx.getChild(ctx.getChildCount() - 1)).getSymbol().getType()) {
            case 108:
            case 195: {
                return new SqmExtractUnit(TemporalUnit.TIMEZONE_HOUR, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 148:
            case 196: {
                return new SqmExtractUnit(TemporalUnit.TIMEZONE_MINUTE, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(Integer.class), nodeBuilder);
            }
            case 159: {
                return new SqmExtractUnit(TemporalUnit.OFFSET, (ReturnableType<Object>)this.resolveExpressibleTypeBasic(ZoneOffset.class), nodeBuilder);
            }
            default: {
                throw new ParsingException("Unsupported time zone field [" + ctx.getText());
            }
        }
    }
    
    @Override
    public Object visitExtractFunction(final HqlParser.ExtractFunctionContext ctx) {
        SqmExtractUnit<?> extractFieldExpression;
        if (ctx.extractField() != null) {
            extractFieldExpression = ctx.extractField().accept((ParseTreeVisitor<? extends SqmExtractUnit<?>>)this);
        }
        else {
            extractFieldExpression = ctx.datetimeField().accept((ParseTreeVisitor<? extends SqmExtractUnit<?>>)this);
        }
        final SqmExpression<?> expressionToExtract = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        this.isExtractingJdbcTemporalType = TypeConfiguration.isJdbcTemporalType(expressionToExtract.getNodeType());
        return this.getFunctionDescriptor("extract").generateSqmExpression(Arrays.asList(extractFieldExpression, expressionToExtract), extractFieldExpression.getType(), this.creationContext.getQueryEngine());
    }
    
    @Override
    public Object visitTruncFunction(final HqlParser.TruncFunctionContext ctx) {
        final SqmExpression<?> expression = ctx.expression(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        SqmTypedNode<?> secondArg;
        if (ctx.expression().size() > 1) {
            secondArg = ctx.expression(1).accept((ParseTreeVisitor<? extends SqmTypedNode<?>>)this);
        }
        else if (ctx.datetimeField() != null) {
            secondArg = ctx.datetimeField().accept((ParseTreeVisitor<? extends SqmTypedNode<?>>)this);
        }
        else {
            secondArg = null;
        }
        return this.getFunctionDescriptor("trunc").generateSqmExpression((secondArg == null) ? Collections.singletonList(expression) : Arrays.asList(expression, secondArg), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public Object visitFormat(final HqlParser.FormatContext ctx) {
        final String format = QuotingHelper.unquoteStringLiteral(ctx.STRING_LITERAL().getText());
        return new SqmFormat(format, this.resolveExpressibleTypeBasic(String.class), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmExpression<?> visitFormatFunction(final HqlParser.FormatFunctionContext ctx) {
        final SqmExpression<?> expressionToCast = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmLiteral<?> format = ctx.format().accept((ParseTreeVisitor<? extends SqmLiteral<?>>)this);
        return this.getFunctionDescriptor("format").generateSqmExpression(Arrays.asList(expressionToCast, format), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitCastFunction(final HqlParser.CastFunctionContext ctx) {
        final SqmExpression<?> expressionToCast = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmCastTarget<?> castTargetExpression = ctx.castTarget().accept((ParseTreeVisitor<? extends SqmCastTarget<?>>)this);
        return this.getFunctionDescriptor("cast").generateSqmExpression(Arrays.asList(expressionToCast, castTargetExpression), castTargetExpression.getType(), this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmCastTarget<?> visitCastTarget(final HqlParser.CastTargetContext castTargetContext) {
        final HqlParser.CastTargetTypeContext castTargetTypeContext = castTargetContext.castTargetType();
        final String targetName = castTargetTypeContext.fullTargetName;
        final TerminalNode firstArg = castTargetContext.INTEGER_LITERAL(0);
        final TerminalNode secondArg = castTargetContext.INTEGER_LITERAL(1);
        final Long length = (firstArg == null) ? null : Long.valueOf(firstArg.getText());
        final Integer precision = (firstArg == null) ? null : Integer.valueOf(firstArg.getText());
        final Integer scale = (secondArg == null) ? null : Integer.valueOf(secondArg.getText());
        return new SqmCastTarget<Object>(this.creationContext.getTypeConfiguration().resolveCastTargetType(targetName), length, precision, scale, this.creationContext.getNodeBuilder());
    }
    
    @Override
    public Object visitPositionFunction(final HqlParser.PositionFunctionContext ctx) {
        final SqmExpression<?> patternOrElement = ctx.positionFunctionPatternArgument().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> stringOrArray = ctx.positionFunctionStringArgument().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpressible<?> stringOrArrayExpressible = stringOrArray.getExpressible();
        if (stringOrArrayExpressible != null && stringOrArrayExpressible.getSqmType() instanceof BasicPluralType) {
            return this.getFunctionDescriptor("array_position").generateSqmExpression(Arrays.asList(stringOrArray, patternOrElement), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
        }
        return this.getFunctionDescriptor("position").generateSqmExpression(Arrays.asList(patternOrElement, stringOrArray), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public Object visitOverlayFunction(final HqlParser.OverlayFunctionContext ctx) {
        final SqmExpression<?> string = ctx.overlayFunctionStringArgument().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> replacement = ctx.overlayFunctionReplacementArgument().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> start = ctx.overlayFunctionStartArgument().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> length = (ctx.overlayFunctionLengthArgument() != null) ? ctx.overlayFunctionLengthArgument().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this) : null;
        return this.getFunctionDescriptor("overlay").generateSqmExpression((length == null) ? Arrays.asList(string, replacement, start) : Arrays.asList(string, replacement, start, length), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitEveryFunction(final HqlParser.EveryFunctionContext ctx) {
        if (ctx.subquery() != null) {
            final SqmSubQuery<?> subquery = ctx.subquery().accept((ParseTreeVisitor<? extends SqmSubQuery<?>>)this);
            return new SqmEvery<Object>(subquery, this.creationContext.getNodeBuilder());
        }
        if (ctx.predicate() != null) {
            if (this.getCreationOptions().useStrictJpaCompliance()) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.FUNCTION_CALL);
            }
            final SqmExpression<?> argument = ctx.predicate().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            return this.applyOverClause(ctx.overClause(), this.getFunctionDescriptor("every").generateAggregateSqmExpression(Collections.singletonList(argument), this.getFilterExpression(ctx), this.resolveExpressibleTypeBasic(Boolean.class), this.creationContext.getQueryEngine()));
        }
        else {
            if (this.getCreationOptions().useStrictJpaCompliance()) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.HQL_COLLECTION_FUNCTION);
            }
            return new SqmEvery<Object>(this.createCollectionReferenceSubQuery(ctx.simplePath(), (TerminalNode)ctx.collectionQuantifier().getChild(0).getChild(0)), this.creationContext.getNodeBuilder());
        }
    }
    
    @Override
    public SqmExpression<?> visitAnyFunction(final HqlParser.AnyFunctionContext ctx) {
        if (ctx.subquery() != null) {
            final SqmSubQuery<?> subquery = ctx.subquery().accept((ParseTreeVisitor<? extends SqmSubQuery<?>>)this);
            return new SqmAny<Object>(subquery, this.creationContext.getNodeBuilder());
        }
        if (ctx.predicate() != null) {
            if (this.getCreationOptions().useStrictJpaCompliance()) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.FUNCTION_CALL);
            }
            final SqmExpression<?> argument = ctx.predicate().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            return this.applyOverClause(ctx.overClause(), this.getFunctionDescriptor("any").generateAggregateSqmExpression(Collections.singletonList(argument), this.getFilterExpression(ctx), this.resolveExpressibleTypeBasic(Boolean.class), this.creationContext.getQueryEngine()));
        }
        else {
            if (this.getCreationOptions().useStrictJpaCompliance()) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.HQL_COLLECTION_FUNCTION);
            }
            return new SqmAny<Object>(this.createCollectionReferenceSubQuery(ctx.simplePath(), (TerminalNode)ctx.collectionQuantifier().getChild(0).getChild(0)), this.creationContext.getNodeBuilder());
        }
    }
    
    private <X> SqmSubQuery<X> createCollectionReferenceSubQuery(final HqlParser.SimplePathContext pathCtx, final TerminalNode collectionReferenceCtx) {
        final SqmPath<?> pluralAttributePath = this.consumeDomainPath(pathCtx);
        final SqmPathSource<?> referencedPathSource = pluralAttributePath.getReferencedPathSource();
        if (!(referencedPathSource instanceof PluralPersistentAttribute)) {
            throw new SemanticException("Path is not a plural path '" + pluralAttributePath.getNavigablePath(), this.query);
        }
        final SqmSubQuery<?> subQuery = new SqmSubQuery<Object>(this.processingStateStack.getCurrent().getProcessingQuery(), this.creationContext.getNodeBuilder());
        final SqmSelectClause selectClause = new SqmSelectClause(false, 1, this.creationContext.getNodeBuilder());
        final SqmFromClause fromClause = new SqmFromClause(1);
        SqmPath<?> lhs = pluralAttributePath.getLhs();
        final List<String> implicitJoinPaths = new ArrayList<String>();
        while (!(lhs instanceof AbstractSqmFrom)) {
            implicitJoinPaths.add(lhs.getNavigablePath().getLocalName());
            lhs = lhs.getLhs();
        }
        final AbstractSqmFrom<?, ?> correlationBase = (AbstractSqmFrom)lhs;
        SqmFrom<?, ?> joinBase;
        final SqmCorrelation<?, ?> correlation = (SqmCorrelation<?, ?>)(joinBase = correlationBase.createCorrelation());
        for (int i = implicitJoinPaths.size() - 1; i >= 0; --i) {
            joinBase = joinBase.join((String)implicitJoinPaths.get(i));
        }
        final SqmAttributeJoin<?, ?> collectionJoin = joinBase.join(pluralAttributePath.getNavigablePath().getLocalName());
        fromClause.addRoot(correlation.getCorrelatedRoot());
        if (collectionReferenceCtx == null) {
            final SqmLiteral<Integer> literal = new SqmLiteral<Integer>(1, this.creationContext.getNodeBuilder().getIntegerType(), this.creationContext.getNodeBuilder());
            subQuery.applyInferableType(literal.getNodeType());
            selectClause.setSelection(literal);
        }
        else {
            String partName = null;
            switch (collectionReferenceCtx.getSymbol().getType()) {
                case 83: {
                    partName = CollectionPart.Nature.ELEMENT.getName();
                    break;
                }
                case 114: {
                    partName = CollectionPart.Nature.INDEX.getName();
                    break;
                }
                default: {
                    throw new ParsingException("Unexpected collection reference : " + collectionReferenceCtx.getText());
                }
            }
            final SqmPath<?> path = collectionJoin.resolvePathPart(partName, true, (SqmCreationState)this);
            subQuery.applyInferableType(path.getNodeType());
            selectClause.setSelection(path);
        }
        final SqmQuerySpec<?> querySpec = subQuery.getQuerySpec();
        querySpec.setFromClause(fromClause);
        querySpec.setSelectClause(selectClause);
        return (SqmSubQuery<X>)subQuery;
    }
    
    private SqmPredicate getFilterExpression(final ParseTree functionCtx) {
        for (int i = functionCtx.getChildCount() - 2; i < functionCtx.getChildCount(); ++i) {
            final ParseTree child = functionCtx.getChild(i);
            if (child instanceof HqlParser.FilterClauseContext) {
                return child.getChild(2).getChild(1).accept((ParseTreeVisitor<? extends SqmPredicate>)this);
            }
        }
        return null;
    }
    
    private SqmExpression<?> applyOverClause(final HqlParser.OverClauseContext ctx, final SqmFunction<?> function) {
        if (ctx == null) {
            return function;
        }
        List<SqmExpression<?>> partitions;
        if (ctx.partitionClause() != null) {
            final HqlParser.PartitionClauseContext partitionClause = ctx.partitionClause();
            partitions = new ArrayList<SqmExpression<?>>((partitionClause.getChildCount() >> 1) - 1);
            for (int i = 2; i < partitionClause.getChildCount(); i += 2) {
                partitions.add(partitionClause.getChild(i).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this));
            }
        }
        else {
            partitions = Collections.emptyList();
        }
        final List<SqmSortSpecification> orderList = (ctx.orderByClause() != null) ? this.visitOrderByClause(ctx.orderByClause(), false).getSortSpecifications() : Collections.emptyList();
        final HqlParser.FrameClauseContext frameClause = ctx.frameClause();
        FrameMode mode = null;
        FrameKind endKind;
        SqmExpression<?> endExpression;
        FrameKind startKind;
        SqmExpression<?> startExpression;
        FrameExclusion exclusion = null;
        if (frameClause != null) {
            switch (((TerminalNode)frameClause.getChild(0)).getSymbol().getType()) {
                case 177: {
                    mode = FrameMode.RANGE;
                    break;
                }
                case 182: {
                    mode = FrameMode.ROWS;
                    break;
                }
                case 106: {
                    mode = FrameMode.GROUPS;
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unexpected frame mode: " + frameClause.getChild(0));
                }
            }
            int frameStartIndex;
            if (frameClause.getChild(1) instanceof TerminalNode) {
                frameStartIndex = 2;
                endKind = this.getFrameKind(frameClause.getChild(4));
                endExpression = ((endKind == FrameKind.OFFSET_FOLLOWING || endKind == FrameKind.OFFSET_PRECEDING) ? frameClause.getChild(4).getChild(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this) : null);
            }
            else {
                frameStartIndex = 1;
                endKind = FrameKind.CURRENT_ROW;
                endExpression = null;
            }
            startKind = this.getFrameKind(frameClause.getChild(frameStartIndex));
            startExpression = ((startKind == FrameKind.OFFSET_FOLLOWING || startKind == FrameKind.OFFSET_PRECEDING) ? frameClause.getChild(frameStartIndex).getChild(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this) : null);
            final ParseTree lastChild = frameClause.getChild(frameClause.getChildCount() - 1);
            if (lastChild instanceof HqlParser.FrameExclusionContext) {
                switch (((TerminalNode)lastChild.getChild(1)).getSymbol().getType()) {
                    case 67: {
                        exclusion = FrameExclusion.CURRENT_ROW;
                        break;
                    }
                    case 105: {
                        exclusion = FrameExclusion.GROUP;
                        break;
                    }
                    case 192: {
                        exclusion = FrameExclusion.TIES;
                        break;
                    }
                    case 153: {
                        exclusion = FrameExclusion.NO_OTHERS;
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("Unexpected frame exclusion: " + lastChild);
                    }
                }
            }
            else {
                exclusion = FrameExclusion.NO_OTHERS;
            }
        }
        else {
            mode = FrameMode.RANGE;
            startKind = FrameKind.UNBOUNDED_PRECEDING;
            startExpression = null;
            endKind = FrameKind.CURRENT_ROW;
            endExpression = null;
            exclusion = FrameExclusion.NO_OTHERS;
        }
        return new SqmOver<Object>(function, partitions, orderList, mode, startKind, startExpression, endKind, endExpression, exclusion);
    }
    
    private FrameKind getFrameKind(final ParseTree child) {
        switch (((TerminalNode)child.getChild(1)).getSymbol().getType()) {
            case 175: {
                if (child.getChild(0) instanceof TerminalNode) {
                    return FrameKind.UNBOUNDED_PRECEDING;
                }
                return FrameKind.OFFSET_PRECEDING;
            }
            case 99: {
                if (child.getChild(0) instanceof TerminalNode) {
                    return FrameKind.UNBOUNDED_FOLLOWING;
                }
                return FrameKind.OFFSET_FOLLOWING;
            }
            case 181: {
                return FrameKind.CURRENT_ROW;
            }
            default: {
                throw new IllegalArgumentException("Illegal frame kind: " + child);
            }
        }
    }
    
    @Override
    public SqmExpression<?> visitCube(final HqlParser.CubeContext ctx) {
        return new SqmSummarization<Object>(SqmSummarization.Kind.CUBE, this.visitExpressions(ctx), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmExpression<?> visitRollup(final HqlParser.RollupContext ctx) {
        return new SqmSummarization<Object>(SqmSummarization.Kind.ROLLUP, this.visitExpressions(ctx), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmExpression<?> visitSubstringFunction(final HqlParser.SubstringFunctionContext ctx) {
        final SqmExpression<?> source = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> start = ctx.substringFunctionStartArgument().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> length = (ctx.substringFunctionLengthArgument() != null) ? ctx.substringFunctionLengthArgument().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this) : null;
        return this.getFunctionDescriptor("substring").generateSqmExpression((length == null) ? Arrays.asList(source, start) : Arrays.asList(source, start, length), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmExpression<?> visitPadFunction(final HqlParser.PadFunctionContext ctx) {
        final SqmExpression<?> source = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmExpression<?> length = ctx.padLength().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmTrimSpecification padSpec = this.visitPadSpecification(ctx.padSpecification());
        final SqmLiteral<Character> padChar = (ctx.padCharacter() != null) ? this.visitPadCharacter(ctx.padCharacter()) : null;
        return this.getFunctionDescriptor("pad").generateSqmExpression((padChar != null) ? Arrays.asList(source, length, padSpec, padChar) : Arrays.asList(source, length, padSpec), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmTrimSpecification visitPadSpecification(final HqlParser.PadSpecificationContext ctx) {
        switch (((TerminalNode)ctx.getChild(0)).getSymbol().getType()) {
            case 127: {
                return new SqmTrimSpecification(TrimSpec.LEADING, this.creationContext.getNodeBuilder());
            }
            case 198: {
                return new SqmTrimSpecification(TrimSpec.TRAILING, this.creationContext.getNodeBuilder());
            }
            default: {
                throw new ParsingException("Unsupported pad specification [" + ctx.getText());
            }
        }
    }
    
    @Override
    public SqmLiteral<Character> visitPadCharacter(final HqlParser.PadCharacterContext ctx) {
        final String padCharText = ctx.STRING_LITERAL().getText();
        if (padCharText.length() != 3) {
            throw new SemanticException("Pad character for pad() function must be single character, found '" + padCharText, this.query);
        }
        return new SqmLiteral<Character>(padCharText.charAt(1), this.resolveExpressibleTypeBasic(Character.class), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmExpression<?> visitTrimFunction(final HqlParser.TrimFunctionContext ctx) {
        final SqmExpression<?> source = ctx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final SqmTrimSpecification trimSpec = this.visitTrimSpecification(ctx.trimSpecification());
        final SqmExpression<Character> trimChar = this.visitTrimCharacter(ctx.trimCharacter());
        return this.getFunctionDescriptor("trim").generateSqmExpression(Arrays.asList(trimSpec, trimChar, source), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
    }
    
    @Override
    public SqmTrimSpecification visitTrimSpecification(final HqlParser.TrimSpecificationContext ctx) {
        final TrimSpec spec = (ctx != null) ? trimSpec(ctx) : TrimSpec.BOTH;
        return new SqmTrimSpecification(spec, this.creationContext.getNodeBuilder());
    }
    
    private static TrimSpec trimSpec(final HqlParser.TrimSpecificationContext ctx) {
        switch (((TerminalNode)ctx.getChild(0)).getSymbol().getType()) {
            case 127: {
                return TrimSpec.LEADING;
            }
            case 198: {
                return TrimSpec.TRAILING;
            }
            case 54: {
                return TrimSpec.BOTH;
            }
            default: {
                throw new ParsingException("Unrecognized trim specification");
            }
        }
    }
    
    @Override
    public SqmExpression<Character> visitTrimCharacter(final HqlParser.TrimCharacterContext ctx) {
        String trimCharText;
        if (ctx == null) {
            trimCharText = " ";
        }
        else {
            final ParseTree child = ctx.getChild(0);
            if (child instanceof HqlParser.ParameterContext) {
                return child.accept((ParseTreeVisitor<? extends SqmExpression<Character>>)this);
            }
            trimCharText = QuotingHelper.unquoteStringLiteral(ctx.getText());
            if (trimCharText.length() != 1) {
                throw new SemanticException("Trim character for trim() function must be single character, found '" + trimCharText, this.query);
            }
        }
        return new SqmLiteral<Character>(trimCharText.charAt(0), this.resolveExpressibleTypeBasic(Character.class), this.creationContext.getNodeBuilder());
    }
    
    @Override
    public SqmCollectionSize visitCollectionSizeFunction(final HqlParser.CollectionSizeFunctionContext ctx) {
        return new SqmCollectionSize(this.consumeDomainPath((HqlParser.PathContext)ctx.getChild(2)), this.resolveExpressibleTypeBasic(Integer.class), this.creationContext.getNodeBuilder());
    }
    
    private boolean isIndexedPluralAttribute(final SqmPath<?> path) {
        return path.getReferencedPathSource() instanceof PluralPersistentAttribute;
    }
    
    @Override
    public SqmPath<?> visitCollectionFunctionMisuse(final HqlParser.CollectionFunctionMisuseContext ctx) {
        SemanticQueryBuilder.log.warn("Misuse of HQL elements() or indices() function, use element() or index() instead");
        if (this.getCreationOptions().useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.HQL_COLLECTION_FUNCTION);
        }
        final SqmPath<?> pluralAttributePath = this.consumeDomainPath(ctx.path());
        final SqmPathSource<?> referencedPathSource = pluralAttributePath.getReferencedPathSource();
        final TerminalNode firstNode = (TerminalNode)ctx.getChild(0).getChild(0);
        if (!(referencedPathSource instanceof PluralPersistentAttribute)) {
            throw new FunctionArgumentException(String.format("Argument '%s' of '%s()' function is not a plural path ", pluralAttributePath.getNavigablePath(), firstNode.getSymbol().getText()));
        }
        CollectionPart.Nature nature = null;
        switch (firstNode.getSymbol().getType()) {
            case 83: {
                nature = CollectionPart.Nature.ELEMENT;
                break;
            }
            case 114: {
                nature = CollectionPart.Nature.INDEX;
                break;
            }
            default: {
                throw new ParsingException("Impossible symbol");
            }
        }
        return pluralAttributePath.resolvePathPart(nature.getName(), true, (SqmCreationState)this);
    }
    
    @Override
    public SqmExpression<?> visitElementAggregateFunction(final HqlParser.ElementAggregateFunctionContext ctx) {
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.HQL_COLLECTION_FUNCTION);
        }
        final String functionName = ctx.getChild(0).getText().substring(0, 3);
        final SqmPath<?> pluralPath = this.consumePluralAttributeReference(ctx.path());
        if (pluralPath instanceof SqmPluralValuedSimplePath) {
            return new SqmElementAggregateFunction<Object>(pluralPath, functionName);
        }
        if (pluralPath instanceof SqmMapJoin) {
            throw new FunctionArgumentException("Path '" + ctx.path().getText() + "' resolved to a joined map instead of a compound path");
        }
        if (pluralPath instanceof SqmListJoin) {
            throw new FunctionArgumentException("Path '" + ctx.path().getText() + "' resolved to a joined list instead of a compound path");
        }
        throw new FunctionArgumentException("Path '" + ctx.path().getText() + "' did not resolve to a many-valued attribute");
    }
    
    @Override
    public SqmExpression<?> visitIndexAggregateFunction(final HqlParser.IndexAggregateFunctionContext ctx) {
        if (this.creationOptions.useStrictJpaCompliance()) {
            throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.HQL_COLLECTION_FUNCTION);
        }
        final String functionName = ctx.getChild(0).getText().substring(0, 3);
        final SqmPath<?> pluralPath = this.consumePluralAttributeReference(ctx.path());
        if (pluralPath instanceof SqmPluralValuedSimplePath) {
            if (this.isIndexedPluralAttribute(pluralPath)) {
                return new SqmIndexAggregateFunction<Object>(pluralPath, functionName);
            }
            throw new FunctionArgumentException("Path '" + ctx.path() + "' resolved to '" + pluralPath.getReferencedPathSource() + "' which is not an indexed collection");
        }
        else {
            if (pluralPath instanceof SqmMapJoin) {
                throw new FunctionArgumentException("Path '" + ctx.path().getText() + "' resolved to a joined map instead of a compound path");
            }
            if (pluralPath instanceof SqmListJoin) {
                throw new FunctionArgumentException("Path '" + ctx.path().getText() + "' resolved to a joined list instead of a compound path");
            }
            throw new FunctionArgumentException("Path '" + ctx.path().getText() + "' did not resolve to a many-valued attribute");
        }
    }
    
    @Override
    public SqmSubQuery<?> visitSubqueryExpression(final HqlParser.SubqueryExpressionContext ctx) {
        return this.visitSubquery((HqlParser.SubqueryContext)ctx.getChild(1));
    }
    
    @Override
    public SqmSubQuery<?> visitSubquery(final HqlParser.SubqueryContext ctx) {
        final HqlParser.QueryExpressionContext queryExpressionContext = ctx.queryExpression();
        final SqmSubQuery<?> subQuery = new SqmSubQuery<Object>(this.processingStateStack.getCurrent().getProcessingQuery(), this.creationContext.getNodeBuilder());
        this.processingStateStack.push(new SqmQueryPartCreationProcessingStateStandardImpl(this.processingStateStack.getCurrent(), subQuery, this));
        try {
            queryExpressionContext.accept((ParseTreeVisitor<?>)this);
            final List<SqmSelection<?>> selections = subQuery.getQuerySpec().getSelectClause().getSelections();
            if (selections.size() == 1) {
                final SqmExpressible<?> expressible = selections.get(0).getExpressible();
                if (expressible != null) {
                    subQuery.applyInferableType(expressible.getSqmType());
                }
            }
            return subQuery;
        }
        finally {
            this.processingStateStack.pop();
        }
    }
    
    @Override
    public SemanticPathPart visitPath(final HqlParser.PathContext ctx) {
        final HqlParser.SyntacticDomainPathContext syntacticDomainPath = ctx.syntacticDomainPath();
        final HqlParser.GeneralPathFragmentContext generalPathFragment = ctx.generalPathFragment();
        if (syntacticDomainPath != null) {
            return this.visitPathContinuation(this.visitSyntacticDomainPath(syntacticDomainPath), ctx.pathContinuation());
        }
        if (generalPathFragment != null) {
            return generalPathFragment.accept((ParseTreeVisitor<? extends SemanticPathPart>)this);
        }
        throw new ParsingException("Illegal path '" + ctx.getText());
    }
    
    @Override
    public SemanticPathPart visitGeneralPathFragment(final HqlParser.GeneralPathFragmentContext ctx) {
        return this.visitIndexedPathAccessFragment(this.visitSimplePath(ctx.simplePath()), ctx.indexedPathAccessFragment());
    }
    
    @Override
    public SemanticPathPart visitSyntacticDomainPath(final HqlParser.SyntacticDomainPathContext ctx) {
        if (ctx.treatedNavigablePath() != null) {
            return this.visitTreatedNavigablePath(ctx.treatedNavigablePath());
        }
        if (ctx.collectionValueNavigablePath() != null) {
            return this.visitCollectionValueNavigablePath(ctx.collectionValueNavigablePath());
        }
        if (ctx.mapKeyNavigablePath() != null) {
            return this.visitMapKeyNavigablePath(ctx.mapKeyNavigablePath());
        }
        if (ctx.toOneFkReference() != null) {
            return this.visitToOneFkReference(ctx.toOneFkReference());
        }
        if (ctx.function() != null) {
            final HqlParser.SlicedPathAccessFragmentContext slicedFragmentsCtx = ctx.slicedPathAccessFragment();
            if (slicedFragmentsCtx != null) {
                final List<HqlParser.ExpressionContext> slicedFragments = slicedFragmentsCtx.expression();
                return this.getFunctionDescriptor("array_slice").generateSqmExpression(List.of((? extends SqmTypedNode<?>)this.visitFunction(ctx.function()), (SqmTypedNode<?>)slicedFragments.get(0).accept((ParseTreeVisitor<? extends SqmTypedNode<?>>)this), (SqmTypedNode<?>)slicedFragments.get(1).accept((ParseTreeVisitor<? extends SqmTypedNode<?>>)this)), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
            }
            return this.visitPathContinuation(this.visitIndexedPathAccessFragment(this.visitFunction(ctx.function()), ctx.indexedPathAccessFragment()), ctx.pathContinuation());
        }
        else {
            if (ctx.simplePath() != null && ctx.indexedPathAccessFragment() != null) {
                return this.visitIndexedPathAccessFragment(this.visitSimplePath(ctx.simplePath()), ctx.indexedPathAccessFragment());
            }
            if (ctx.simplePath() == null || ctx.slicedPathAccessFragment() == null) {
                throw new ParsingException("Illegal domain path '" + ctx.getText());
            }
            final List<HqlParser.ExpressionContext> slicedFragments2 = ctx.slicedPathAccessFragment().expression();
            final SqmTypedNode<?> lhs = (SqmTypedNode<?>)this.visitSimplePath(ctx.simplePath());
            final SqmExpressible<?> lhsExpressible = lhs.getExpressible();
            if (lhsExpressible != null && lhsExpressible.getSqmType() instanceof BasicPluralType) {
                return this.getFunctionDescriptor("array_slice").generateSqmExpression(List.of(lhs, (SqmTypedNode<?>)slicedFragments2.get(0).accept((ParseTreeVisitor<? extends SqmTypedNode<?>>)this), (SqmTypedNode<?>)slicedFragments2.get(1).accept((ParseTreeVisitor<? extends SqmTypedNode<?>>)this)), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
            }
            final SqmExpression<?> start = slicedFragments2.get(0).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            final SqmExpression<?> end = slicedFragments2.get(1).accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
            return this.getFunctionDescriptor("substring").generateSqmExpression(List.of(lhs, start, new SqmBinaryArithmetic(BinaryArithmeticOperator.ADD, new SqmBinaryArithmetic<Object>(BinaryArithmeticOperator.SUBTRACT, end, start, this.creationContext.getJpaMetamodel(), this.creationContext.getNodeBuilder()), new SqmLiteral<Object>((Object)1, this.creationContext.getNodeBuilder().getIntegerType(), this.creationContext.getNodeBuilder()), this.creationContext.getJpaMetamodel(), this.creationContext.getNodeBuilder())), (ReturnableType<Object>)null, this.creationContext.getQueryEngine());
        }
    }
    
    private SemanticPathPart visitIndexedPathAccessFragment(final SemanticPathPart pathPart, final HqlParser.IndexedPathAccessFragmentContext idxCtx) {
        if (idxCtx == null) {
            return pathPart;
        }
        final SqmExpression<?> indexExpression = idxCtx.expression().accept((ParseTreeVisitor<? extends SqmExpression<?>>)this);
        final boolean hasIndexContinuation = idxCtx.DOT() != null;
        final SqmPath<?> indexedPath = pathPart.resolveIndexedAccess(indexExpression, !hasIndexContinuation, this);
        if (hasIndexContinuation) {
            this.dotIdentifierConsumerStack.push(new BasicDotIdentifierConsumer(indexedPath, this) {
                @Override
                protected void reset() {
                }
            });
            try {
                return idxCtx.generalPathFragment().accept((ParseTreeVisitor<? extends SemanticPathPart>)this);
            }
            finally {
                this.dotIdentifierConsumerStack.pop();
            }
        }
        return indexedPath;
    }
    
    private SemanticPathPart visitPathContinuation(final SemanticPathPart pathPart, final HqlParser.PathContinuationContext pathContinuation) {
        if (pathContinuation == null) {
            return pathPart;
        }
        this.dotIdentifierConsumerStack.push(new BasicDotIdentifierConsumer(pathPart, this) {
            @Override
            protected void reset() {
            }
        });
        try {
            return pathContinuation.simplePath().accept((ParseTreeVisitor<? extends SemanticPathPart>)this);
        }
        finally {
            this.dotIdentifierConsumerStack.pop();
        }
    }
    
    @Override
    public SemanticPathPart visitIndexedPathAccessFragment(final HqlParser.IndexedPathAccessFragmentContext idxCtx) {
        throw new UnsupportedOperationException("Should be handled by #visitIndexedPathAccessFragment");
    }
    
    @Override
    public SemanticPathPart visitSimplePath(final HqlParser.SimplePathContext ctx) {
        final int numberOfContinuations = ctx.simplePathElement().size();
        final DotIdentifierConsumer dotIdentifierConsumer = this.dotIdentifierConsumerStack.getCurrent();
        final HqlParser.IdentifierContext identifierContext = ctx.identifier();
        assert identifierContext.getChildCount() == 1;
        dotIdentifierConsumer.consumeIdentifier(this.visitIdentifier(identifierContext), true, numberOfContinuations == 0);
        for (int i = 0; i < numberOfContinuations; ++i) {
            final HqlParser.SimplePathElementContext continuation = ctx.simplePathElement(i);
            final HqlParser.IdentifierContext identifier = continuation.identifier();
            assert identifier.getChildCount() == 1;
            dotIdentifierConsumer.consumeIdentifier(this.visitIdentifier(identifier), false, i + 1 == numberOfContinuations);
        }
        return dotIdentifierConsumer.getConsumedPart();
    }
    
    @Override
    public SqmPath<?> visitTreatedNavigablePath(final HqlParser.TreatedNavigablePathContext ctx) {
        final DotIdentifierConsumer consumer = this.dotIdentifierConsumerStack.getCurrent();
        boolean madeNested;
        if (consumer instanceof QualifiedJoinPathConsumer) {
            final QualifiedJoinPathConsumer qualifiedJoinPathConsumer = (QualifiedJoinPathConsumer)consumer;
            madeNested = !qualifiedJoinPathConsumer.isNested();
            if (madeNested) {
                qualifiedJoinPathConsumer.setNested(true);
            }
        }
        else {
            madeNested = false;
        }
        this.consumeManagedTypeReference(ctx.path());
        final String treatTargetName = ctx.simplePath().getText();
        final String importableName = this.getCreationContext().getJpaMetamodel().qualifyImportableName(treatTargetName);
        if (importableName == null) {
            throw new SemanticException("Could not resolve treat target type '" + treatTargetName, this.query);
        }
        final boolean hasContinuation = ctx.getChildCount() == 7;
        consumer.consumeTreat(importableName, !hasContinuation);
        SqmPath<?> result = (SqmPath<?>)consumer.getConsumedPart();
        if (hasContinuation) {
            if (madeNested) {
                ((QualifiedJoinPathConsumer)consumer).setNested(false);
            }
            final boolean addConsumer = !(consumer instanceof QualifiedJoinPathConsumer);
            if (addConsumer) {
                this.dotIdentifierConsumerStack.push(new BasicDotIdentifierConsumer(result, this) {
                    @Override
                    protected void reset() {
                    }
                });
            }
            try {
                result = this.consumeDomainPath(ctx.pathContinuation().simplePath());
            }
            finally {
                if (addConsumer) {
                    this.dotIdentifierConsumerStack.pop();
                }
            }
        }
        return result;
    }
    
    @Override
    public SqmPath<?> visitCollectionValueNavigablePath(final HqlParser.CollectionValueNavigablePathContext ctx) {
        final DotIdentifierConsumer consumer = this.dotIdentifierConsumerStack.getCurrent();
        boolean madeNested;
        if (consumer instanceof QualifiedJoinPathConsumer) {
            final QualifiedJoinPathConsumer qualifiedJoinPathConsumer = (QualifiedJoinPathConsumer)consumer;
            madeNested = !qualifiedJoinPathConsumer.isNested();
            if (madeNested) {
                qualifiedJoinPathConsumer.setNested(true);
            }
        }
        else {
            madeNested = false;
        }
        final SqmPath<?> sqmPath = this.consumeDomainPath(ctx.path());
        final boolean hasContinuation = ctx.getChildCount() == 5;
        final SqmPathSource<?> referencedPathSource = sqmPath.getReferencedPathSource();
        final TerminalNode firstNode = (TerminalNode)ctx.elementValueQuantifier().getChild(0);
        this.checkPluralPath(sqmPath, referencedPathSource, firstNode);
        if (this.getCreationOptions().useStrictJpaCompliance()) {
            final PluralPersistentAttribute<?, ?, ?> attribute = (PluralPersistentAttribute)referencedPathSource;
            if (attribute.getCollectionClassification() != CollectionClassification.MAP && firstNode.getSymbol().getType() == 208) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.VALUE_FUNCTION_ON_NON_MAP);
            }
        }
        SqmPath<?> result;
        if (consumer instanceof QualifiedJoinPathConsumer) {
            if (madeNested && !hasContinuation) {
                ((QualifiedJoinPathConsumer)consumer).setNested(false);
            }
            consumer.consumeIdentifier(CollectionPart.Nature.ELEMENT.getName(), false, !hasContinuation);
            result = (SqmPath)consumer.getConsumedPart();
        }
        else {
            result = sqmPath.resolvePathPart(CollectionPart.Nature.ELEMENT.getName(), true, (SqmCreationState)this);
        }
        if (hasContinuation) {
            if (madeNested) {
                ((QualifiedJoinPathConsumer)consumer).setNested(false);
            }
            final HqlParser.SimplePathContext identCtx = ctx.pathContinuation().simplePath();
            if (consumer instanceof QualifiedJoinPathConsumer) {
                result = this.consumeDomainPath(identCtx);
            }
            else {
                this.dotIdentifierConsumerStack.push(new BasicDotIdentifierConsumer(result, this) {
                    @Override
                    protected void reset() {
                    }
                });
                try {
                    result = this.consumeDomainPath(identCtx);
                }
                finally {
                    this.dotIdentifierConsumerStack.pop();
                }
            }
        }
        return result;
    }
    
    @Override
    public SqmPath<?> visitMapKeyNavigablePath(final HqlParser.MapKeyNavigablePathContext ctx) {
        final DotIdentifierConsumer consumer = this.dotIdentifierConsumerStack.getCurrent();
        boolean madeNested;
        if (consumer instanceof QualifiedJoinPathConsumer) {
            final QualifiedJoinPathConsumer qualifiedJoinPathConsumer = (QualifiedJoinPathConsumer)consumer;
            madeNested = !qualifiedJoinPathConsumer.isNested();
            if (madeNested) {
                qualifiedJoinPathConsumer.setNested(true);
            }
        }
        else {
            madeNested = false;
        }
        final SqmPath<?> sqmPath = this.consumeDomainPath(ctx.path());
        final boolean hasContinuation = ctx.getChildCount() == 5;
        final SqmPathSource<?> referencedPathSource = sqmPath.getReferencedPathSource();
        final TerminalNode firstNode = (TerminalNode)ctx.indexKeyQuantifier().getChild(0);
        this.checkPluralPath(sqmPath, referencedPathSource, firstNode);
        if (this.getCreationOptions().useStrictJpaCompliance()) {
            final PluralPersistentAttribute<?, ?, ?> attribute = (PluralPersistentAttribute)referencedPathSource;
            if (attribute.getCollectionClassification() != CollectionClassification.MAP && firstNode.getSymbol().getType() == 123) {
                throw new StrictJpaComplianceViolation(StrictJpaComplianceViolation.Type.KEY_FUNCTION_ON_NON_MAP);
            }
        }
        SqmPath<?> result;
        if (sqmPath instanceof SqmMapJoin) {
            final SqmMapJoin<?, ?, ?> sqmMapJoin = (SqmMapJoin)sqmPath;
            if (consumer instanceof QualifiedJoinPathConsumer) {
                if (madeNested && !hasContinuation) {
                    ((QualifiedJoinPathConsumer)consumer).setNested(false);
                }
                consumer.consumeIdentifier(CollectionPart.Nature.INDEX.getName(), false, !hasContinuation);
                result = (SqmPath)consumer.getConsumedPart();
            }
            else {
                result = sqmMapJoin.key();
            }
        }
        else if (sqmPath instanceof SqmListJoin) {
            if (hasContinuation) {
                throw new TerminalPathException("List index has no attributes");
            }
            final SqmListJoin<?, ?> listJoin = (SqmListJoin)sqmPath;
            result = listJoin.resolvePathPart(CollectionPart.Nature.INDEX.getName(), true, this);
        }
        else {
            assert sqmPath instanceof SqmPluralValuedSimplePath;
            final SqmPluralValuedSimplePath<?> mapPath = (SqmPluralValuedSimplePath)sqmPath;
            result = mapPath.resolvePathPart(CollectionPart.Nature.INDEX.getName(), !hasContinuation, this);
        }
        if (hasContinuation) {
            if (madeNested) {
                ((QualifiedJoinPathConsumer)consumer).setNested(false);
            }
            final HqlParser.SimplePathContext identCtx = ctx.pathContinuation().simplePath();
            if (consumer instanceof QualifiedJoinPathConsumer) {
                result = this.consumeDomainPath(identCtx);
            }
            else {
                this.dotIdentifierConsumerStack.push(new BasicDotIdentifierConsumer(result, this) {
                    @Override
                    protected void reset() {
                    }
                });
                try {
                    result = this.consumeDomainPath(identCtx);
                }
                finally {
                    this.dotIdentifierConsumerStack.pop();
                }
            }
        }
        return result;
    }
    
    private void checkPluralPath(final SqmPath<?> pluralAttributePath, final SqmPathSource<?> referencedPathSource, final TerminalNode firstNode) {
        if (!(referencedPathSource instanceof PluralPersistentAttribute)) {
            throw new FunctionArgumentException(String.format("Argument of '%s' is not a plural path '%s'", firstNode.getSymbol().getText(), pluralAttributePath.getNavigablePath()));
        }
    }
    
    private SqmPath<?> consumeDomainPath(final HqlParser.PathContext parserPath) {
        final SemanticPathPart consumedPart = parserPath.accept((ParseTreeVisitor<? extends SemanticPathPart>)this);
        if (consumedPart instanceof SqmPath) {
            return (SqmPath)consumedPart;
        }
        throw new PathException("Expecting domain-model path, but found: " + consumedPart);
    }
    
    private SqmPath<?> consumeDomainPath(final HqlParser.SimplePathContext sequence) {
        final SemanticPathPart consumedPart = sequence.accept((ParseTreeVisitor<? extends SemanticPathPart>)this);
        if (consumedPart instanceof SqmPath) {
            return (SqmPath)consumedPart;
        }
        throw new PathException("Expecting domain-model path, but found: " + consumedPart);
    }
    
    private SqmPath<?> consumeManagedTypeReference(final HqlParser.PathContext parserPath) {
        final SqmPath<?> sqmPath = this.consumeDomainPath(parserPath);
        final SqmPathSource<?> pathSource = sqmPath.getReferencedPathSource();
        if (pathSource.getSqmPathType() instanceof ManagedDomainType) {
            return sqmPath;
        }
        throw new PathException("Expecting ManagedType valued path [" + sqmPath.getNavigablePath() + "], but found: " + pathSource.getSqmPathType());
    }
    
    private SqmPath<?> consumePluralAttributeReference(final HqlParser.PathContext parserPath) {
        final SqmPath<?> sqmPath = this.consumeDomainPath(parserPath);
        if (sqmPath.getReferencedPathSource() instanceof PluralPersistentAttribute) {
            return sqmPath;
        }
        throw new PathException("Expecting plural attribute valued path [" + sqmPath.getNavigablePath() + "], but found: " + sqmPath.getReferencedPathSource().getSqmPathType());
    }
    
    private void checkFQNEntityNameJpaComplianceViolationIfNeeded(final String name, final EntityDomainType<?> entityDescriptor) {
        if (this.getCreationOptions().useStrictJpaCompliance() && !name.equals(entityDescriptor.getName())) {
            throw new StrictJpaComplianceViolation("Encountered FQN entity name [" + name + "], but strict JPQL compliance was requested ( [" + entityDescriptor.getName() + "] should be used instead )", StrictJpaComplianceViolation.Type.FQN_ENTITY_NAME);
        }
    }
    
    static {
        log = Logger.getLogger(SemanticQueryBuilder.class);
        OBJECT_BASIC_TYPE = new BasicTypeImpl<Object>(new UnknownBasicJavaType<Object>(Object.class), ObjectJdbcType.INSTANCE);
        final Set<String> jpaStandardFunctions = new HashSet<String>();
        jpaStandardFunctions.add("avg");
        jpaStandardFunctions.add("max");
        jpaStandardFunctions.add("min");
        jpaStandardFunctions.add("sum");
        jpaStandardFunctions.add("count");
        jpaStandardFunctions.add("length");
        jpaStandardFunctions.add("locate");
        jpaStandardFunctions.add("abs");
        jpaStandardFunctions.add("sqrt");
        jpaStandardFunctions.add("mod");
        jpaStandardFunctions.add("size");
        jpaStandardFunctions.add("index");
        jpaStandardFunctions.add("current_date");
        jpaStandardFunctions.add("current_time");
        jpaStandardFunctions.add("current_timestamp");
        jpaStandardFunctions.add("concat");
        jpaStandardFunctions.add("substring");
        jpaStandardFunctions.add("trim");
        jpaStandardFunctions.add("lower");
        jpaStandardFunctions.add("upper");
        jpaStandardFunctions.add("coalesce");
        jpaStandardFunctions.add("nullif");
        JPA_STANDARD_FUNCTIONS = jpaStandardFunctions;
    }
    
    private enum ParameterStyle
    {
        UNKNOWN {
            @Override
            ParameterStyle withNamed() {
                return SemanticQueryBuilder$ParameterStyle$1.NAMED;
            }
            
            @Override
            ParameterStyle withPositional() {
                return SemanticQueryBuilder$ParameterStyle$1.POSITIONAL;
            }
        }, 
        NAMED {
            @Override
            ParameterStyle withNamed() {
                return SemanticQueryBuilder$ParameterStyle$2.NAMED;
            }
            
            @Override
            ParameterStyle withPositional() {
                throw new StrictJpaComplianceViolation("Cannot mix ordinal and named parameters", StrictJpaComplianceViolation.Type.MIXED_POSITIONAL_NAMED_PARAMETERS);
            }
        }, 
        POSITIONAL {
            @Override
            ParameterStyle withNamed() {
                throw new StrictJpaComplianceViolation("Cannot mix positional and named parameters", StrictJpaComplianceViolation.Type.MIXED_POSITIONAL_NAMED_PARAMETERS);
            }
            
            @Override
            ParameterStyle withPositional() {
                return SemanticQueryBuilder$ParameterStyle$3.POSITIONAL;
            }
        }, 
        MIXED {
            @Override
            ParameterStyle withNamed() {
                return SemanticQueryBuilder$ParameterStyle$4.MIXED;
            }
            
            @Override
            ParameterStyle withPositional() {
                return SemanticQueryBuilder$ParameterStyle$4.MIXED;
            }
        };
        
        abstract ParameterStyle withNamed();
        
        abstract ParameterStyle withPositional();
    }
}
