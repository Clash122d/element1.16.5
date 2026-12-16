// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityAssociationMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.AbstractJdbcParameter;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.AbstractDelegatingWrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal.ParameterMarkerStrategyStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableDeleteStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableUpdateStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertCustomSql;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.TableInsertStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ThruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.LikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InArrayPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MathHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.GroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.SqlFragmentPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterJdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.FilterPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.UnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.UnparsedNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Every;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Any;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.Conversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.DiscriminatorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EmbeddableTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EntityTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Collation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Overflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.TrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Format;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DmlTargetColumnQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AggregateColumnWriteExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.NestedColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingAggregateFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SetOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.LazyTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FunctionTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal.TableGroupHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.SelfRenderingPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingSqlFragmentExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.LiteralAsParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.SqlTypedMappingJdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSimpleExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameExclusion;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.OrderedSetAggregateFunctionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.SelectItemReferenceStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlSelectionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.MultipatternSqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.SearchClauseSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteSearchClauseKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.SelfRenderingCteObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteMaterialization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteObject;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.VirtualTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.RowLockStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.DerivedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.ValuesTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.AbstractUpdateOrDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreePrinter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultGraphPrinter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcOperationQueryInsertImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmParameterInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcLockStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.StandardStack;
import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParametersImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;

public abstract class AbstractSqlAstTranslator<T extends JdbcOperation> implements SqlAstTranslator<T>, SqlAppender
{
    private static final int MAX_RECURSION_DEPTH_ESTIMATE = 1000;
    private static final int DATE_CHAR_SIZE_ESTIMATE = 10;
    private static final int TIME_CHAR_SIZE_ESTIMATE = 8;
    private static final int TIMESTAMP_CHAR_SIZE_ESTIMATE = 29;
    private static final int OFFSET_TIMESTAMP_CHAR_SIZE_ESTIMATE = 36;
    private final SessionFactoryImplementor sessionFactory;
    private final StringBuilder sqlBuffer;
    private final List<JdbcParameterBinder> parameterBinders;
    private final JdbcParametersImpl jdbcParameters;
    private JdbcParameterBindings jdbcParameterBindings;
    private Map<JdbcParameter, JdbcParameterBinding> appliedParameterBindings;
    private SqlAstNodeRenderingMode parameterRenderingMode;
    private final ParameterMarkerStrategy parameterMarkerStrategy;
    private final Stack<Clause> clauseStack;
    private final Stack<QueryPart> queryPartStack;
    private final Stack<Statement> statementStack;
    private final Dialect dialect;
    private final Set<String> affectedTableNames;
    private CteStatement currentCteStatement;
    private boolean needsSelectAliases;
    private List<String> columnAliases;
    private Predicate additionalWherePredicate;
    private QueryPart queryPartForRowNumbering;
    private int queryPartForRowNumberingClauseDepth;
    private int queryPartForRowNumberingAliasCounter;
    private int queryGroupAliasCounter;
    private int topLevelWithClauseIndex;
    private int withClauseRecursiveIndex;
    private transient AbstractSqmSelfRenderingFunctionDescriptor castFunction;
    private transient LazySessionWrapperOptions lazySessionWrapperOptions;
    private transient BasicType<Integer> integerType;
    private transient BasicType<String> stringType;
    private transient BasicType<Boolean> booleanType;
    private LockOptions lockOptions;
    private Limit limit;
    private JdbcParameter offsetParameter;
    private JdbcParameter limitParameter;
    private ForUpdateClause forUpdate;
    
    protected AbstractSqlAstTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        this.sqlBuffer = new StringBuilder();
        this.parameterBinders = new ArrayList<JdbcParameterBinder>();
        this.jdbcParameters = new JdbcParametersImpl();
        this.appliedParameterBindings = Collections.emptyMap();
        this.parameterRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
        this.clauseStack = new StandardStack<Clause>(Clause.class);
        this.queryPartStack = new StandardStack<QueryPart>(QueryPart.class);
        this.statementStack = new StandardStack<Statement>(Statement.class);
        this.affectedTableNames = new HashSet<String>();
        this.queryPartForRowNumberingClauseDepth = -1;
        this.withClauseRecursiveIndex = -1;
        this.sessionFactory = sessionFactory;
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        this.dialect = jdbcServices.getDialect();
        this.statementStack.push(statement);
        this.parameterMarkerStrategy = jdbcServices.getParameterMarkerStrategy();
    }
    
    private static Clause matchWithClause(final Clause clause) {
        if (clause == Clause.WITH) {
            return Clause.WITH;
        }
        return null;
    }
    
    public Dialect getDialect() {
        return this.dialect;
    }
    
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    protected AbstractSqmSelfRenderingFunctionDescriptor castFunction() {
        if (this.castFunction == null) {
            this.castFunction = this.findSelfRenderingFunction("cast", 2);
        }
        return this.castFunction;
    }
    
    protected WrapperOptions getWrapperOptions() {
        if (this.lazySessionWrapperOptions == null) {
            this.lazySessionWrapperOptions = new LazySessionWrapperOptions(this.sessionFactory);
        }
        return this.lazySessionWrapperOptions;
    }
    
    public BasicType<Integer> getIntegerType() {
        if (this.integerType == null) {
            this.integerType = this.sessionFactory.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER);
        }
        return this.integerType;
    }
    
    public BasicType<String> getStringType() {
        if (this.stringType == null) {
            this.stringType = this.sessionFactory.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.STRING);
        }
        return this.stringType;
    }
    
    public BasicType<Boolean> getBooleanType() {
        if (this.booleanType == null) {
            this.booleanType = this.sessionFactory.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.BOOLEAN);
        }
        return this.booleanType;
    }
    
    public String getSql() {
        return this.sqlBuffer.toString();
    }
    
    @Internal
    public StringBuilder getSqlBuffer() {
        return this.sqlBuffer;
    }
    
    protected void cleanup() {
        if (this.lazySessionWrapperOptions != null) {
            this.lazySessionWrapperOptions.cleanup();
            this.lazySessionWrapperOptions = null;
        }
        this.jdbcParameterBindings = null;
        this.lockOptions = null;
        this.limit = null;
        this.setOffsetParameter(null);
        this.setLimitParameter(null);
    }
    
    public List<JdbcParameterBinder> getParameterBinders() {
        return this.parameterBinders;
    }
    
    protected SqlAppender getSqlAppender() {
        return this;
    }
    
    @Override
    public Set<String> getAffectedTableNames() {
        return this.affectedTableNames;
    }
    
    protected Statement getStatement() {
        return this.statementStack.getRoot();
    }
    
    public MutationStatement getCurrentDmlStatement() {
        return this.statementStack.findCurrentFirst(AbstractSqlAstTranslator::matchMutationStatement);
    }
    
    private static MutationStatement matchMutationStatement(final Statement stmt) {
        if (stmt instanceof MutationStatement) {
            return (MutationStatement)stmt;
        }
        return null;
    }
    
    protected SqlAstNodeRenderingMode getParameterRenderingMode() {
        return this.parameterRenderingMode;
    }
    
    protected void addAdditionalWherePredicate(final Predicate predicate) {
        this.additionalWherePredicate = Predicate.combinePredicates(this.additionalWherePredicate, predicate);
    }
    
    @Override
    public boolean supportsFilterClause() {
        return false;
    }
    
    @Override
    public void appendSql(final String fragment) {
        this.sqlBuffer.append(fragment);
    }
    
    @Override
    public void appendSql(final char fragment) {
        this.sqlBuffer.append(fragment);
    }
    
    @Override
    public void appendSql(final int value) {
        this.sqlBuffer.append(value);
    }
    
    @Override
    public void appendSql(final long value) {
        this.sqlBuffer.append(value);
    }
    
    @Override
    public void appendSql(final boolean value) {
        this.sqlBuffer.append(value);
    }
    
    @Override
    public Appendable append(final CharSequence csq) {
        this.sqlBuffer.append(csq);
        return this;
    }
    
    @Override
    public Appendable append(final CharSequence csq, final int start, final int end) {
        this.sqlBuffer.append(csq, start, end);
        return this;
    }
    
    @Override
    public Appendable append(final char c) {
        this.sqlBuffer.append(c);
        return this;
    }
    
    protected JdbcServices getJdbcServices() {
        return this.getSessionFactory().getJdbcServices();
    }
    
    protected void addAppliedParameterBinding(final JdbcParameter parameter, final JdbcParameterBinding binding) {
        if (this.appliedParameterBindings.isEmpty()) {
            this.appliedParameterBindings = new IdentityHashMap<JdbcParameter, JdbcParameterBinding>();
        }
        if (binding == null) {
            this.appliedParameterBindings.put(parameter, null);
        }
        else {
            final JdbcMapping bindType = binding.getBindType();
            final Object value = bindType.getJdbcJavaType().getMutabilityPlan().deepCopy(binding.getBindValue());
            this.appliedParameterBindings.put(parameter, new JdbcParameterBindingImpl(bindType, value));
        }
    }
    
    protected Map<JdbcParameter, JdbcParameterBinding> getAppliedParameterBindings() {
        return this.appliedParameterBindings;
    }
    
    protected JdbcLockStrategy getJdbcLockStrategy() {
        return (this.lockOptions == null) ? JdbcLockStrategy.FOLLOW_ON : JdbcLockStrategy.NONE;
    }
    
    protected JdbcParameterBindings getJdbcParameterBindings() {
        return this.jdbcParameterBindings;
    }
    
    protected LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    protected Limit getLimit() {
        return this.limit;
    }
    
    protected boolean hasLimit() {
        return this.limit != null && !this.limit.isEmpty();
    }
    
    protected boolean hasLimit(final QueryPart queryPart) {
        return (queryPart.isRoot() && this.hasLimit() && this.limit.getMaxRows() != null) || queryPart.getFetchClauseExpression() != null;
    }
    
    protected boolean hasOffset(final QueryPart queryPart) {
        return (queryPart.isRoot() && this.hasLimit() && this.limit.getFirstRow() != null) || queryPart.getOffsetClauseExpression() != null;
    }
    
    protected boolean useOffsetFetchClause(final QueryPart queryPart) {
        return !queryPart.isRoot() || this.limit == null || this.limit.isEmpty();
    }
    
    protected boolean isRowsOnlyFetchClauseType(final QueryPart queryPart) {
        return (queryPart.isRoot() && this.hasLimit()) || queryPart.getFetchClauseType() == null || queryPart.getFetchClauseType() == FetchClauseType.ROWS_ONLY;
    }
    
    protected JdbcParameter getOffsetParameter() {
        return this.offsetParameter;
    }
    
    protected void setOffsetParameter(final JdbcParameter offsetParameter) {
        this.offsetParameter = offsetParameter;
    }
    
    protected JdbcParameter getLimitParameter() {
        return this.limitParameter;
    }
    
    protected void setLimitParameter(final JdbcParameter limitParameter) {
        this.limitParameter = limitParameter;
    }
    
    protected <R> R interpretExpression(final Expression expression, final JdbcParameterBindings jdbcParameterBindings) {
        if (expression instanceof Literal) {
            return (R)((Literal)expression).getLiteralValue();
        }
        if (expression instanceof JdbcParameter) {
            if (jdbcParameterBindings == null) {
                throw new IllegalArgumentException("Can't interpret expression because no parameter bindings are available");
            }
            return (R)this.getParameterBindValue((JdbcParameter)expression);
        }
        else {
            if (!(expression instanceof SqmParameterInterpretation)) {
                throw new UnsupportedOperationException("Can't interpret expression: " + expression);
            }
            if (jdbcParameterBindings == null) {
                throw new IllegalArgumentException("Can't interpret expression because no parameter bindings are available");
            }
            return (R)this.getParameterBindValue((JdbcParameter)((SqmParameterInterpretation)expression).getResolvedExpression());
        }
    }
    
    protected void renderExpressionAsLiteral(final Expression expression, final JdbcParameterBindings jdbcParameterBindings) {
        if (expression instanceof Literal) {
            expression.accept(this);
            return;
        }
        if (expression instanceof JdbcParameter) {
            if (jdbcParameterBindings == null) {
                throw new IllegalArgumentException("Can't interpret expression because no parameter bindings are available");
            }
            final JdbcParameter parameter = (JdbcParameter)expression;
            this.renderAsLiteral(parameter, this.getParameterBindValue(parameter));
        }
        else {
            if (!(expression instanceof SqmParameterInterpretation)) {
                throw new UnsupportedOperationException("Can't render expression as literal: " + expression);
            }
            if (jdbcParameterBindings == null) {
                throw new IllegalArgumentException("Can't interpret expression because no parameter bindings are available");
            }
            final JdbcParameter parameter = (JdbcParameter)((SqmParameterInterpretation)expression).getResolvedExpression();
            this.renderAsLiteral(parameter, this.getParameterBindValue(parameter));
        }
    }
    
    protected Object getParameterBindValue(final JdbcParameter parameter) {
        JdbcParameterBinding binding;
        if (parameter == this.getOffsetParameter()) {
            binding = new JdbcParameterBindingImpl(this.getIntegerType(), this.getLimit().getFirstRow());
        }
        else if (parameter == this.getLimitParameter()) {
            binding = new JdbcParameterBindingImpl(this.getIntegerType(), this.getLimit().getMaxRows());
        }
        else {
            binding = this.jdbcParameterBindings.getBinding(parameter);
        }
        this.addAppliedParameterBinding(parameter, binding);
        return binding.getBindValue();
    }
    
    protected Expression getLeftHandExpression(final Predicate predicate) {
        if (predicate instanceof NullnessPredicate) {
            return ((NullnessPredicate)predicate).getExpression();
        }
        assert predicate instanceof ComparisonPredicate;
        return ((ComparisonPredicate)predicate).getLeftHandExpression();
    }
    
    protected boolean inOverOrWithinGroupClause() {
        return this.clauseStack.findCurrentFirst(AbstractSqlAstTranslator::matchOverOrWithinGroupClauses) != null;
    }
    
    private static Boolean matchOverOrWithinGroupClauses(final Clause clause) {
        switch (clause) {
            case OVER:
            case WITHIN_GROUP: {
                return Boolean.TRUE;
            }
            default: {
                return null;
            }
        }
    }
    
    protected Stack<Clause> getClauseStack() {
        return this.clauseStack;
    }
    
    protected Stack<Statement> getStatementStack() {
        return this.statementStack;
    }
    
    protected Stack<QueryPart> getQueryPartStack() {
        return this.queryPartStack;
    }
    
    @Override
    public QueryPart getCurrentQueryPart() {
        return this.queryPartStack.getCurrent();
    }
    
    @Override
    public Stack<Clause> getCurrentClauseStack() {
        return this.clauseStack;
    }
    
    protected CteStatement getCurrentCteStatement() {
        return this.currentCteStatement;
    }
    
    protected CteStatement getCteStatement(final String cteName) {
        return this.statementStack.findCurrentFirstWithParameter(cteName, AbstractSqlAstTranslator::matchCteStatement);
    }
    
    private static CteStatement matchCteStatement(final Statement stmt, final String cteName) {
        if (stmt instanceof CteContainer) {
            final CteContainer cteContainer = (CteContainer)stmt;
            return cteContainer.getCteStatement(cteName);
        }
        return null;
    }
    
    private static CteContainer matchCteContainerByStatement(final Statement stmt, final String cteName) {
        if (stmt instanceof CteContainer) {
            final CteContainer cteContainer = (CteContainer)stmt;
            if (cteContainer.getCteStatement(cteName) != null) {
                return cteContainer;
            }
        }
        return null;
    }
    
    @Override
    public T translate(final JdbcParameterBindings jdbcParameterBindings, final QueryOptions queryOptions) {
        try {
            this.jdbcParameterBindings = jdbcParameterBindings;
            final Statement statement = this.statementStack.pop();
            if (statement instanceof TableMutation) {
                return this.translateTableMutation((TableMutation<?>)statement);
            }
            this.lockOptions = queryOptions.getLockOptions().makeCopy();
            this.limit = ((queryOptions.getLimit() == null) ? null : queryOptions.getLimit().makeCopy());
            JdbcOperation jdbcOperation;
            if (statement instanceof DeleteStatement) {
                jdbcOperation = this.translateDelete((DeleteStatement)statement);
            }
            else if (statement instanceof UpdateStatement) {
                jdbcOperation = this.translateUpdate((UpdateStatement)statement);
            }
            else if (statement instanceof InsertSelectStatement) {
                jdbcOperation = this.translateInsert((InsertSelectStatement)statement);
            }
            else {
                if (!(statement instanceof SelectStatement)) {
                    throw new IllegalArgumentException("Unexpected statement - " + statement);
                }
                jdbcOperation = this.translateSelect((SelectStatement)statement);
            }
            return (T)jdbcOperation;
        }
        finally {
            this.cleanup();
        }
    }
    
    protected JdbcOperationQueryDelete translateDelete(final DeleteStatement sqlAst) {
        this.visitDeleteStatement(sqlAst);
        return new JdbcOperationQueryDelete(this.getSql(), this.getParameterBinders(), this.getAffectedTableNames(), this.getAppliedParameterBindings());
    }
    
    protected JdbcOperationQueryUpdate translateUpdate(final UpdateStatement sqlAst) {
        this.visitUpdateStatement(sqlAst);
        return new JdbcOperationQueryUpdate(this.getSql(), this.getParameterBinders(), this.getAffectedTableNames(), this.getAppliedParameterBindings());
    }
    
    protected JdbcOperationQueryInsert translateInsert(final InsertSelectStatement sqlAst) {
        this.visitInsertStatement(sqlAst);
        return new JdbcOperationQueryInsertImpl(this.getSql(), this.getParameterBinders(), this.getAffectedTableNames(), this.getUniqueConstraintNameThatMayFail(sqlAst));
    }
    
    protected String getUniqueConstraintNameThatMayFail(final InsertSelectStatement sqlAst) {
        final ConflictClause conflictClause = sqlAst.getConflictClause();
        if (conflictClause == null || !conflictClause.getConstraintColumnNames().isEmpty()) {
            return null;
        }
        if ((sqlAst.getSourceSelectStatement() != null && !this.isFetchFirstRowOnly(sqlAst.getSourceSelectStatement())) || sqlAst.getValuesList().size() > 1) {
            throw new IllegalQueryOperationException("Can't emulate conflict clause with constraint name for more than one row to insert");
        }
        return (conflictClause.getConstraintName() == null) ? "" : conflictClause.getConstraintName();
    }
    
    protected JdbcOperationQuerySelect translateSelect(final SelectStatement selectStatement) {
        DomainResultGraphPrinter.logDomainResultGraph(selectStatement.getDomainResultDescriptors());
        SqlTreePrinter.logSqlAst(selectStatement);
        this.visitSelectStatement(selectStatement);
        final int rowsToSkip;
        return new JdbcOperationQuerySelect(this.getSql(), this.getParameterBinders(), this.buildJdbcValuesMappingProducer(selectStatement), this.getAffectedTableNames(), rowsToSkip = this.getRowsToSkip(selectStatement, this.getJdbcParameterBindings()), this.getMaxRows(selectStatement, this.getJdbcParameterBindings(), rowsToSkip), this.getAppliedParameterBindings(), this.getJdbcLockStrategy(), this.getOffsetParameter(), this.getLimitParameter());
    }
    
    private JdbcValuesMappingProducer buildJdbcValuesMappingProducer(final SelectStatement selectStatement) {
        return this.getSessionFactory().getFastSessionServices().getJdbcValuesMappingProducerProvider().buildMappingProducer(selectStatement, this.getSessionFactory());
    }
    
    protected int getRowsToSkip(final SelectStatement sqlAstSelect, final JdbcParameterBindings jdbcParameterBindings) {
        if (this.hasLimit()) {
            if (this.offsetParameter != null && this.needsRowsToSkip()) {
                return this.interpretExpression(this.offsetParameter, jdbcParameterBindings);
            }
        }
        else {
            final Expression offsetClauseExpression = sqlAstSelect.getQueryPart().getOffsetClauseExpression();
            if (offsetClauseExpression != null && this.needsRowsToSkip()) {
                return this.interpretExpression(offsetClauseExpression, jdbcParameterBindings);
            }
        }
        return 0;
    }
    
    protected int getMaxRows(final SelectStatement sqlAstSelect, final JdbcParameterBindings jdbcParameterBindings, final int rowsToSkip) {
        if (this.hasLimit()) {
            if (this.limitParameter != null && this.needsMaxRows()) {
                final Number fetchCount = this.interpretExpression(this.limitParameter, jdbcParameterBindings);
                return rowsToSkip + fetchCount.intValue();
            }
        }
        else {
            final Expression fetchClauseExpression = sqlAstSelect.getQueryPart().getFetchClauseExpression();
            if (fetchClauseExpression != null && this.needsMaxRows()) {
                final Number fetchCount2 = this.interpretExpression(fetchClauseExpression, jdbcParameterBindings);
                return rowsToSkip + fetchCount2.intValue();
            }
        }
        return Integer.MAX_VALUE;
    }
    
    protected boolean needsRowsToSkip() {
        return false;
    }
    
    protected boolean needsMaxRows() {
        return false;
    }
    
    protected void prepareLimitOffsetParameters() {
        final Limit limit = this.getLimit();
        if (limit.getFirstRow() != null) {
            this.setOffsetParameter(new OffsetJdbcParameter(this.sessionFactory.getTypeConfiguration().getBasicTypeForJavaType(Integer.class)));
        }
        if (limit.getMaxRows() != null) {
            this.setLimitParameter(new LimitJdbcParameter(this.sessionFactory.getTypeConfiguration().getBasicTypeForJavaType(Integer.class)));
        }
    }
    
    @Override
    public void visitSelectStatement(final SelectStatement statement) {
        final SqlAstNodeRenderingMode oldParameterRenderingMode = this.getParameterRenderingMode();
        try {
            this.statementStack.push(statement);
            this.parameterRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
            final boolean needsParenthesis = !statement.getQueryPart().isRoot();
            if (needsParenthesis) {
                this.appendSql('(');
            }
            this.visitCteContainer(statement);
            statement.getQueryPart().accept(this);
            if (needsParenthesis) {
                this.appendSql(')');
            }
        }
        finally {
            this.parameterRenderingMode = oldParameterRenderingMode;
            this.statementStack.pop();
        }
    }
    
    @Override
    public void visitDeleteStatement(final DeleteStatement statement) {
        try {
            this.statementStack.push(statement);
            this.visitCteContainer(statement);
            this.visitDeleteStatementOnly(statement);
        }
        finally {
            this.statementStack.pop();
        }
    }
    
    @Override
    public void visitUpdateStatement(final UpdateStatement statement) {
        try {
            this.statementStack.push(statement);
            this.visitCteContainer(statement);
            this.visitUpdateStatementOnly(statement);
        }
        finally {
            this.statementStack.pop();
        }
    }
    
    @Override
    public void visitAssignment(final Assignment assignment) {
        throw new SqlTreeCreationException("Encountered unexpected assignment clause");
    }
    
    @Override
    public void visitInsertStatement(final InsertSelectStatement statement) {
        try {
            this.statementStack.push(statement);
            this.visitCteContainer(statement);
            this.visitInsertStatementOnly(statement);
        }
        finally {
            this.statementStack.pop();
        }
    }
    
    protected void visitDeleteStatementOnly(final DeleteStatement statement) {
        this.renderDeleteClause(statement);
        if (this.supportsJoinsInDelete() || !hasNonTrivialFromClause(statement.getFromClause())) {
            this.visitWhereClause(statement.getRestriction());
        }
        else {
            this.visitWhereClause(this.determineWhereClauseRestrictionWithJoinEmulation(statement));
        }
        this.visitReturningColumns(statement.getReturningColumns());
    }
    
    protected boolean supportsJoinsInDelete() {
        return false;
    }
    
    protected void renderDeleteClause(final DeleteStatement statement) {
        this.appendSql("delete from ");
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.DELETE);
            this.renderDmlTargetTableExpression(statement.getTargetTable());
        }
        finally {
            clauseStack.pop();
        }
    }
    
    protected void visitUpdateStatementOnly(final UpdateStatement statement) {
        this.renderUpdateClause(statement);
        this.renderSetClause(statement.getAssignments());
        this.renderFromClauseAfterUpdateSet(statement);
        if (this.dialect.supportsFromClauseInUpdate() || !hasNonTrivialFromClause(statement.getFromClause())) {
            this.visitWhereClause(statement.getRestriction());
        }
        else {
            this.visitWhereClause(this.determineWhereClauseRestrictionWithJoinEmulation(statement));
        }
        this.visitReturningColumns(statement.getReturningColumns());
    }
    
    protected void renderUpdateClause(final UpdateStatement updateStatement) {
        this.appendSql("update ");
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.UPDATE);
            this.renderDmlTargetTableExpression(updateStatement.getTargetTable());
        }
        finally {
            clauseStack.pop();
        }
    }
    
    protected void renderDmlTargetTableExpression(final NamedTableReference tableReference) {
        this.appendSql(tableReference.getTableExpression());
        this.registerAffectedTable(tableReference);
    }
    
    protected static boolean hasNonTrivialFromClause(final FromClause fromClause) {
        return fromClause != null && !fromClause.getRoots().isEmpty() && (fromClause.getRoots().size() > 1 || fromClause.getRoots().get(0).hasRealJoins());
    }
    
    protected Predicate determineWhereClauseRestrictionWithJoinEmulation(final AbstractUpdateOrDeleteStatement statement) {
        return this.determineWhereClauseRestrictionWithJoinEmulation(statement, null);
    }
    
    protected Predicate determineWhereClauseRestrictionWithJoinEmulation(final AbstractUpdateOrDeleteStatement statement, final String dmlTargetAlias) {
        final QuerySpec querySpec = new QuerySpec(false);
        querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new QueryLiteral<Object>((Object)1, this.getIntegerType())));
        querySpec.applyPredicate(statement.getRestriction());
        if (this.supportsJoinInMutationStatementSubquery()) {
            for (final TableGroup root : statement.getFromClause().getRoots()) {
                if (root.getPrimaryTableReference() == statement.getTargetTable()) {
                    final TableGroup dmlTargetTableGroup = new StandardTableGroup(true, new NavigablePath("dual"), null, null, new NamedTableReference(this.getDual(), "d_"), null, this.sessionFactory);
                    querySpec.getFromClause().addRoot(dmlTargetTableGroup);
                    dmlTargetTableGroup.getTableReferenceJoins().addAll(root.getTableReferenceJoins());
                    for (final TableGroupJoin tableGroupJoin : root.getTableGroupJoins()) {
                        dmlTargetTableGroup.addTableGroupJoin(tableGroupJoin);
                    }
                    for (final TableGroupJoin tableGroupJoin : root.getNestedTableGroupJoins()) {
                        dmlTargetTableGroup.addNestedTableGroupJoin(tableGroupJoin);
                    }
                }
                else {
                    querySpec.getFromClause().addRoot(root);
                }
            }
        }
        else {
            assert dmlTargetAlias != null;
            final TableGroup dmlTargetTableGroup2 = statement.getFromClause().getRoots().get(0);
            assert dmlTargetTableGroup2.getPrimaryTableReference() == statement.getTargetTable();
            for (final TableGroup root2 : statement.getFromClause().getRoots()) {
                querySpec.getFromClause().addRoot(root2);
            }
            querySpec.applyPredicate(this.createRowMatchingPredicate(dmlTargetTableGroup2, dmlTargetAlias, dmlTargetTableGroup2.getPrimaryTableReference().getIdentificationVariable()));
        }
        return new ExistsPredicate(querySpec, false, this.getBooleanType());
    }
    
    protected void renderSetClause(final List<Assignment> assignments) {
        this.appendSql(" set");
        char separator = ' ';
        try {
            this.clauseStack.push(Clause.SET);
            for (final Assignment assignment : assignments) {
                this.appendSql(separator);
                separator = ',';
                this.visitSetAssignment(assignment);
            }
        }
        finally {
            this.clauseStack.pop();
        }
    }
    
    protected void visitSetAssignment(final Assignment assignment) {
        final List<ColumnReference> columnReferences = assignment.getAssignable().getColumnReferences();
        if (columnReferences.size() == 1) {
            columnReferences.get(0).appendColumnForWrite(this, null);
            this.appendSql('=');
            final Expression assignedValue = assignment.getAssignedValue();
            final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(assignedValue);
            if (sqlTuple != null) {
                assert sqlTuple.getExpressions().size() == 1;
                ((Expression)sqlTuple.getExpressions().get(0)).accept(this);
            }
            else {
                assignedValue.accept(this);
            }
        }
        else {
            char separator = '(';
            for (final ColumnReference columnReference : columnReferences) {
                this.appendSql(separator);
                columnReference.appendColumnForWrite(this, null);
                separator = ',';
            }
            this.appendSql(")=");
            assignment.getAssignedValue().accept(this);
        }
    }
    
    protected void visitSetAssignmentEmulateJoin(final Assignment assignment, final UpdateStatement statement) {
        final List<ColumnReference> columnReferences = assignment.getAssignable().getColumnReferences();
        Expression valueExpression;
        if (columnReferences.size() == 1) {
            columnReferences.get(0).appendColumnForWrite(this, null);
            this.appendSql('=');
            final Expression assignedValue = assignment.getAssignedValue();
            final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(assignedValue);
            if (sqlTuple != null) {
                assert sqlTuple.getExpressions().size() == 1;
                valueExpression = (Expression)sqlTuple.getExpressions().get(0);
            }
            else {
                valueExpression = assignedValue;
            }
        }
        else {
            char separator = '(';
            for (final ColumnReference columnReference : columnReferences) {
                this.appendSql(separator);
                columnReference.appendColumnForWrite(this, null);
                separator = ',';
            }
            this.appendSql(")=");
            valueExpression = assignment.getAssignedValue();
        }
        final QuerySpec querySpec = new QuerySpec(false, 1);
        final TableGroup dmlTargetTableGroup = statement.getFromClause().getRoots().get(0);
        assert dmlTargetTableGroup.getPrimaryTableReference() == statement.getTargetTable();
        for (final TableGroup root : statement.getFromClause().getRoots()) {
            querySpec.getFromClause().addRoot(root);
        }
        querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(valueExpression));
        querySpec.applyPredicate(this.createRowMatchingPredicate(dmlTargetTableGroup, "dml_target_", dmlTargetTableGroup.getPrimaryTableReference().getIdentificationVariable()));
        new SelectStatement(querySpec).accept(this);
    }
    
    protected boolean isStruct(final JdbcMappingContainer expressionType) {
        if (expressionType instanceof EmbeddableValuedModelPart) {
            final EmbeddableMappingType embeddableMappingType = ((EmbeddableValuedModelPart)expressionType).getEmbeddableTypeDescriptor();
            return embeddableMappingType.getAggregateMapping() != null && embeddableMappingType.getAggregateMapping().getJdbcMapping().getJdbcType().getDefaultSqlTypeCode() == 2002;
        }
        if (expressionType instanceof BasicValuedMapping) {
            final JdbcMapping jdbcMapping = ((BasicValuedMapping)expressionType).getJdbcMapping();
            return jdbcMapping.getJdbcType().getDefaultSqlTypeCode() == 2002;
        }
        return false;
    }
    
    protected void visitInsertStatementOnly(final InsertSelectStatement statement) {
        this.clauseStack.push(Clause.INSERT);
        this.appendSql("insert into ");
        this.renderDmlTargetTableExpression(statement.getTargetTable());
        this.appendSql('(');
        boolean firstPass = true;
        final List<ColumnReference> targetColumnReferences = statement.getTargetColumns();
        if (targetColumnReferences == null) {
            this.renderImplicitTargetColumnSpec();
        }
        else {
            for (final ColumnReference targetColumnReference : targetColumnReferences) {
                if (firstPass) {
                    firstPass = false;
                }
                else {
                    this.appendSql(',');
                }
                this.appendSql(targetColumnReference.getColumnExpression());
            }
        }
        this.appendSql(") ");
        this.clauseStack.pop();
        this.visitInsertSource(statement);
        this.visitConflictClause(statement.getConflictClause());
        this.visitReturningColumns(statement.getReturningColumns());
    }
    
    protected boolean isIntegerDivisionEmulationRequired(final BinaryArithmeticExpression expression) {
        return expression.getOperator() == BinaryArithmeticOperator.DIVIDE_PORTABLE && this.jdbcType(expression.getLeftHandOperand()).isInteger() && this.jdbcType(expression.getRightHandOperand()).isInteger();
    }
    
    private JdbcType jdbcType(final Expression expression) {
        return expression.getExpressionType().getSingleJdbcMapping().getJdbcType();
    }
    
    protected void visitInsertSource(final InsertSelectStatement statement) {
        if (statement.getSourceSelectStatement() != null) {
            statement.getSourceSelectStatement().accept(this);
        }
        else {
            this.visitValuesList(statement.getValuesList());
        }
    }
    
    protected void visitInsertStatementEmulateMerge(final InsertSelectStatement statement) {
        assert statement.getConflictClause() != null;
        final ConflictClause conflictClause = statement.getConflictClause();
        final String constraintName = conflictClause.getConstraintName();
        if (constraintName != null) {
            throw new IllegalQueryOperationException("Dialect does not support constraint name in conflict clause");
        }
        this.appendSql("merge into ");
        this.clauseStack.push(Clause.MERGE);
        this.renderNamedTableReference(statement.getTargetTable(), LockMode.NONE);
        this.clauseStack.pop();
        this.appendSql(" using ");
        final List<ColumnReference> targetColumnReferences = statement.getTargetColumns();
        final List<String> columnNames = new ArrayList<String>(targetColumnReferences.size());
        for (final ColumnReference targetColumnReference : targetColumnReferences) {
            columnNames.add(targetColumnReference.getColumnExpression());
        }
        DerivedTableReference derivedTableReference;
        if (statement.getSourceSelectStatement() != null) {
            derivedTableReference = new QueryPartTableReference(new SelectStatement(statement.getSourceSelectStatement()), "excluded", columnNames, false, this.sessionFactory);
        }
        else {
            derivedTableReference = new ValuesTableReference(statement.getValuesList(), "excluded", columnNames, this.sessionFactory);
        }
        this.clauseStack.push(Clause.FROM);
        derivedTableReference.accept(this);
        this.appendSql(" on (");
        String separator = "";
        for (final String constraintColumnName : conflictClause.getConstraintColumnNames()) {
            this.appendSql(separator);
            this.appendSql(statement.getTargetTable().getIdentificationVariable());
            this.appendSql('.');
            this.appendSql(constraintColumnName);
            this.appendSql("=excluded.");
            this.appendSql(constraintColumnName);
            separator = " and ";
        }
        this.appendSql(')');
        final List<Assignment> assignments = conflictClause.getAssignments();
        if (!assignments.isEmpty()) {
            this.appendSql(" when matched");
            this.renderMergeUpdateClause(assignments, conflictClause.getPredicate());
        }
        this.appendSql(" when not matched then insert ");
        char separatorChar = '(';
        for (final ColumnReference targetColumnReference2 : targetColumnReferences) {
            this.appendSql(separatorChar);
            this.appendSql(targetColumnReference2.getColumnExpression());
            separatorChar = ',';
        }
        this.clauseStack.pop();
        this.clauseStack.push(Clause.VALUES);
        this.appendSql(") values ");
        separatorChar = '(';
        for (final ColumnReference targetColumnReference2 : targetColumnReferences) {
            this.appendSql(separatorChar);
            this.appendSql("excluded.");
            this.appendSql(targetColumnReference2.getColumnExpression());
            separatorChar = ',';
        }
        this.clauseStack.pop();
        this.appendSql(')');
        this.visitReturningColumns(statement.getReturningColumns());
    }
    
    protected void visitUpdateStatementEmulateMerge(final UpdateStatement statement) {
        this.appendSql("merge into ");
        this.clauseStack.push(Clause.MERGE);
        this.appendSql(statement.getTargetTable().getTableExpression());
        this.registerAffectedTable(statement.getTargetTable());
        this.appendSql(" as t");
        this.clauseStack.pop();
        final QueryPartTableReference inlineView = this.updateSourceAsSubquery(statement, false);
        this.appendSql(" using ");
        this.clauseStack.push(Clause.FROM);
        this.visitQueryPartTableReference(inlineView);
        this.clauseStack.pop();
        this.appendSql(" on ");
        final String rowIdExpression = this.dialect.rowId(null);
        if (rowIdExpression == null) {
            final TableGroup dmlTargetTableGroup = statement.getFromClause().getRoots().get(0);
            assert dmlTargetTableGroup.getPrimaryTableReference() == statement.getTargetTable();
            this.createRowMatchingPredicate(dmlTargetTableGroup, "t", "s").accept(this);
        }
        else {
            this.appendSql("t.");
            this.appendSql(rowIdExpression);
            this.appendSql("=s.c");
            this.appendSql(inlineView.getColumnNames().size() - 1);
        }
        this.appendSql(" when matched then update set");
        char separator = ' ';
        int column = 0;
        for (final Assignment assignment : statement.getAssignments()) {
            final List<ColumnReference> columnReferences = assignment.getAssignable().getColumnReferences();
            for (int j = 0; j < columnReferences.size(); ++j) {
                this.appendSql(separator);
                columnReferences.get(j).appendColumnForWrite(this, "t");
                this.appendSql("=s.c");
                this.appendSql(column++);
                separator = ',';
            }
        }
        this.visitReturningColumns(statement.getReturningColumns());
    }
    
    private QueryPartTableReference updateSourceAsSubquery(final UpdateStatement statement, final boolean correlated) {
        final QuerySpec inlineView = new QuerySpec(!correlated);
        final SelectClause selectClause = inlineView.getSelectClause();
        final List<Assignment> assignments = statement.getAssignments();
        final List<String> columnNames = new ArrayList<String>(assignments.size());
        for (Assignment assignment : assignments) {
            final List<ColumnReference> columnReferences = assignment.getAssignable().getColumnReferences();
            final Expression assignedValue = assignment.getAssignedValue();
            if (columnReferences.size() == 1) {
                selectClause.addSqlSelection(new SqlSelectionImpl(assignedValue));
                columnNames.add("c" + columnNames.size());
            }
            else {
                if (!(assignedValue instanceof SqlTuple)) {
                    throw new IllegalQueryOperationException("Unsupported tuple assignment in update query with joins.");
                }
                final List<? extends Expression> expressions = ((SqlTuple)assignedValue).getExpressions();
                for (int i = 0; i < columnReferences.size(); ++i) {
                    selectClause.addSqlSelection(new SqlSelectionImpl((Expression)expressions.get(i)));
                    columnNames.add("c" + columnNames.size());
                }
            }
        }
        if (!correlated) {
            final String rowIdExpression = this.dialect.rowId(null);
            if (rowIdExpression == null) {
                final TableGroup dmlTargetTableGroup = statement.getFromClause().getRoots().get(0);
                assert dmlTargetTableGroup.getPrimaryTableReference() == statement.getTargetTable();
                final EntityIdentifierMapping identifierMapping = dmlTargetTableGroup.getModelPart().asEntityMappingType().getIdentifierMapping();
                identifierMapping.forEachSelectable(0, (selectionIndex, selectableMapping) -> {
                    new SqlSelectionImpl(new ColumnReference(statement.getTargetTable(), selectableMapping));
                    final SqlSelectionImpl sqlSelection;
                    selectClause.addSqlSelection(sqlSelection);
                    columnNames.add(selectableMapping.getSelectionExpression());
                    return;
                });
            }
            else {
                selectClause.addSqlSelection(new SqlSelectionImpl(new ColumnReference(statement.getTargetTable(), rowIdExpression, this.sessionFactory.getTypeConfiguration().getBasicTypeRegistry().resolve(Object.class, this.dialect.rowIdSqlType()))));
                columnNames.add("c" + columnNames.size());
            }
        }
        if (correlated) {
            for (final TableGroup root : statement.getFromClause().getRoots()) {
                if (statement.getTargetTable() == root.getPrimaryTableReference()) {
                    final TableGroup dmlTargetTableGroup2 = new StandardTableGroup(true, new NavigablePath("dual"), null, null, new NamedTableReference(this.getDual(), "d_"), null, this.sessionFactory);
                    inlineView.getFromClause().addRoot(dmlTargetTableGroup2);
                    dmlTargetTableGroup2.getTableReferenceJoins().addAll(root.getTableReferenceJoins());
                    for (final TableGroupJoin tableGroupJoin : root.getTableGroupJoins()) {
                        dmlTargetTableGroup2.addTableGroupJoin(tableGroupJoin);
                    }
                    for (final TableGroupJoin tableGroupJoin : root.getNestedTableGroupJoins()) {
                        dmlTargetTableGroup2.addNestedTableGroupJoin(tableGroupJoin);
                    }
                }
                else {
                    inlineView.getFromClause().addRoot(root);
                }
            }
        }
        else {
            for (final TableGroup root : statement.getFromClause().getRoots()) {
                inlineView.getFromClause().addRoot(root);
            }
        }
        inlineView.applyPredicate(statement.getRestriction());
        return new QueryPartTableReference(new SelectStatement(inlineView), "s", columnNames, false, this.getSessionFactory());
    }
    
    protected void visitUpdateStatementEmulateInlineView(final UpdateStatement statement) {
        this.appendSql("update ");
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.UPDATE);
            final QueryPartTableReference inlineView = this.updateSourceAsInlineView(statement);
            this.visitQueryPartTableReference(inlineView);
            this.appendSql(" set");
            char separator = ' ';
            for (int i = 0; i < inlineView.getColumnNames().size(); i += 2) {
                this.appendSql(separator);
                this.appendSql("t.c");
                this.appendSql(i);
                this.appendSql("=t.c");
                this.appendSql(i + 1);
                separator = ',';
            }
        }
        finally {
            clauseStack.pop();
        }
        this.visitReturningColumns(statement.getReturningColumns());
    }
    
    protected void visitUpdateStatementEmulateTupleSet(final UpdateStatement statement) {
        this.renderUpdateClause(statement);
        this.appendSql(" set ");
        char separator = '(';
        try {
            this.clauseStack.push(Clause.SET);
            for (final Assignment assignment : statement.getAssignments()) {
                final List<ColumnReference> columnReferences = assignment.getAssignable().getColumnReferences();
                for (final ColumnReference columnReference : columnReferences) {
                    this.appendSql(separator);
                    separator = ',';
                    columnReference.appendColumnForWrite(this, null);
                }
            }
            this.appendSql(")=");
            this.updateSourceAsSubquery(statement, true).getStatement().accept(this);
        }
        finally {
            this.clauseStack.pop();
        }
        this.visitWhereClause(this.determineWhereClauseRestrictionWithJoinEmulation(statement));
    }
    
    private QueryPartTableReference updateSourceAsInlineView(final UpdateStatement statement) {
        final QuerySpec inlineView = new QuerySpec(true);
        final SelectClause selectClause = inlineView.getSelectClause();
        final List<Assignment> assignments = statement.getAssignments();
        final List<String> columnNames = new ArrayList<String>(assignments.size());
        for (Assignment assignment : assignments) {
            final List<ColumnReference> columnReferences = assignment.getAssignable().getColumnReferences();
            final Expression assignedValue = assignment.getAssignedValue();
            if (columnReferences.size() == 1) {
                selectClause.addSqlSelection(new SqlSelectionImpl(columnReferences.get(0)));
                selectClause.addSqlSelection(new SqlSelectionImpl(assignedValue));
                columnNames.add("c" + columnNames.size());
                columnNames.add("c" + columnNames.size());
            }
            else {
                if (!(assignedValue instanceof SqlTuple)) {
                    throw new IllegalQueryOperationException("Unsupported tuple assignment in update query with joins.");
                }
                final List<? extends Expression> expressions = ((SqlTuple)assignedValue).getExpressions();
                for (int i = 0; i < columnReferences.size(); ++i) {
                    selectClause.addSqlSelection(new SqlSelectionImpl(columnReferences.get(i)));
                    selectClause.addSqlSelection(new SqlSelectionImpl((Expression)expressions.get(i)));
                    columnNames.add("c" + columnNames.size());
                    columnNames.add("c" + columnNames.size());
                }
            }
        }
        for (final TableGroup root : statement.getFromClause().getRoots()) {
            inlineView.getFromClause().addRoot(root);
        }
        inlineView.applyPredicate(statement.getRestriction());
        return new QueryPartTableReference(new SelectStatement(inlineView), "t", columnNames, false, this.getSessionFactory());
    }
    
    protected void renderMergeUpdateClause(final List<Assignment> assignments, final Predicate wherePredicate) {
        if (wherePredicate != null) {
            this.appendSql(" and ");
            this.clauseStack.push(Clause.WHERE);
            wherePredicate.accept(this);
            this.clauseStack.pop();
        }
        this.appendSql(" then update");
        this.renderSetClause(assignments);
    }
    
    private void renderImplicitTargetColumnSpec() {
    }
    
    protected void visitValuesList(final List<Values> valuesList) {
        this.visitValuesListStandard(valuesList);
    }
    
    protected final void visitValuesListStandard(final List<Values> valuesList) {
        if (valuesList.size() != 1 && !this.dialect.supportsValuesListForInsert()) {
            throw new IllegalQueryOperationException("Dialect does not support values lists for insert statements");
        }
        this.appendSql("values");
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.VALUES);
            for (int i = 0; i < valuesList.size(); ++i) {
                if (i != 0) {
                    this.appendSql(',');
                }
                this.appendSql(" (");
                final List<Expression> expressions = valuesList.get(i).getExpressions();
                for (int j = 0; j < expressions.size(); ++j) {
                    if (j != 0) {
                        this.appendSql(',');
                    }
                    expressions.get(j).accept(this);
                }
                this.appendSql(')');
            }
        }
        finally {
            clauseStack.pop();
        }
    }
    
    protected void visitValuesListEmulateSelectUnion(final List<Values> valuesList) {
        String separator = "";
        final Stack<Clause> clauseStack = this.getClauseStack();
        try {
            clauseStack.push(Clause.VALUES);
            for (int i = 0; i < valuesList.size(); ++i) {
                this.appendSql(separator);
                this.renderExpressionsAsSubquery(valuesList.get(i).getExpressions());
                separator = " union all ";
            }
        }
        finally {
            clauseStack.pop();
        }
    }
    
    protected void visitForUpdateClause(final QuerySpec querySpec) {
        if (querySpec.isRoot()) {
            if (this.forUpdate != null) {
                final Boolean followOnLocking = (this.getLockOptions() == null) ? Boolean.FALSE : this.getLockOptions().getFollowOnLocking();
                if (Boolean.TRUE.equals(followOnLocking)) {
                    this.lockOptions = null;
                }
                else {
                    this.forUpdate.merge(this.getLockOptions());
                    this.forUpdate.applyAliases(this.dialect.getWriteRowLockStrategy(), querySpec);
                    if (LockMode.READ.lessThan(this.forUpdate.getLockMode())) {
                        final LockStrategy lockStrategy = this.determineLockingStrategy(querySpec, this.forUpdate, followOnLocking);
                        switch (lockStrategy) {
                            case CLAUSE: {
                                this.renderForUpdateClause(querySpec, this.forUpdate);
                                break;
                            }
                            case FOLLOW_ON: {
                                this.lockOptions = null;
                                break;
                            }
                        }
                    }
                }
                this.forUpdate = null;
            }
            else {
                final LockOptions lockOptions = this.getLockOptions();
                final Boolean followOnLocking2 = (lockOptions == null) ? Boolean.FALSE : lockOptions.getFollowOnLocking();
                if (Boolean.TRUE.equals(followOnLocking2)) {
                    this.lockOptions = null;
                }
                else if (lockOptions != null && lockOptions.getLockMode() != LockMode.NONE) {
                    final ForUpdateClause forUpdateClause = new ForUpdateClause();
                    forUpdateClause.merge(this.getLockOptions());
                    forUpdateClause.applyAliases(this.dialect.getWriteRowLockStrategy(), querySpec);
                    if (LockMode.READ.lessThan(forUpdateClause.getLockMode())) {
                        final LockStrategy lockStrategy2 = this.determineLockingStrategy(querySpec, forUpdateClause, followOnLocking2);
                        switch (lockStrategy2) {
                            case CLAUSE: {
                                this.renderForUpdateClause(querySpec, forUpdateClause);
                                break;
                            }
                            case FOLLOW_ON: {
                                if (Boolean.FALSE.equals(followOnLocking2)) {
                                    throw new UnsupportedOperationException("");
                                }
                                this.lockOptions = null;
                                break;
                            }
                        }
                    }
                }
            }
        }
        else if (this.forUpdate != null) {
            this.forUpdate.merge(this.getLockOptions());
            this.forUpdate.applyAliases(this.dialect.getWriteRowLockStrategy(), querySpec);
            if (LockMode.READ.lessThan(this.forUpdate.getLockMode())) {
                final LockStrategy lockStrategy3 = this.determineLockingStrategy(querySpec, this.forUpdate, null);
                switch (lockStrategy3) {
                    case CLAUSE: {
                        this.renderForUpdateClause(querySpec, this.forUpdate);
                        break;
                    }
                    case FOLLOW_ON: {
                        throw new UnsupportedOperationException("Follow-on locking for subqueries is not supported");
                    }
                }
            }
            this.forUpdate = null;
        }
    }
    
    protected void renderForUpdateClause(final QuerySpec querySpec, final ForUpdateClause forUpdateClause) {
        int timeoutMillis = forUpdateClause.getTimeoutMillis();
        LockKind lockKind = LockKind.NONE;
        switch (forUpdateClause.getLockMode()) {
            case PESSIMISTIC_WRITE: {
                lockKind = LockKind.UPDATE;
                break;
            }
            case PESSIMISTIC_READ: {
                lockKind = LockKind.SHARE;
                break;
            }
            case UPGRADE_NOWAIT:
            case PESSIMISTIC_FORCE_INCREMENT: {
                timeoutMillis = 0;
                lockKind = LockKind.UPDATE;
                break;
            }
            case UPGRADE_SKIPLOCKED: {
                timeoutMillis = -2;
                lockKind = LockKind.UPDATE;
                break;
            }
        }
        if (lockKind != LockKind.NONE) {
            if (lockKind == LockKind.SHARE) {
                this.appendSql(this.getForShare(timeoutMillis));
                if (forUpdateClause.hasAliases() && this.dialect.getReadRowLockStrategy() != RowLockStrategy.NONE) {
                    this.appendSql(" of ");
                    forUpdateClause.appendAliases(this);
                }
            }
            else {
                this.appendSql(this.getForUpdate());
                if (forUpdateClause.hasAliases() && this.dialect.getWriteRowLockStrategy() != RowLockStrategy.NONE) {
                    this.appendSql(" of ");
                    forUpdateClause.appendAliases(this);
                }
            }
            this.appendSql(this.getForUpdateWithClause());
            switch (timeoutMillis) {
                case 0: {
                    if (this.dialect.supportsNoWait()) {
                        this.appendSql(this.getNoWait());
                        break;
                    }
                    break;
                }
                case -2: {
                    if (this.dialect.supportsSkipLocked()) {
                        this.appendSql(this.getSkipLocked());
                        break;
                    }
                    break;
                }
                case -1: {
                    break;
                }
                default: {
                    if (this.dialect.supportsWait()) {
                        this.appendSql(" wait ");
                        this.appendSql(Math.round(timeoutMillis / 1000.0f));
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    protected String getForUpdate() {
        return " for update";
    }
    
    protected String getForShare(final int timeoutMillis) {
        return " for update";
    }
    
    protected String getForUpdateWithClause() {
        return "";
    }
    
    protected String getNoWait() {
        return " nowait";
    }
    
    protected String getSkipLocked() {
        return " skip locked";
    }
    
    protected LockMode getEffectiveLockMode(final String alias) {
        final QueryPart currentQueryPart = this.getQueryPartStack().getCurrent();
        return (currentQueryPart == null) ? LockMode.NONE : this.getEffectiveLockMode(alias, currentQueryPart.isRoot());
    }
    
    protected LockMode getEffectiveLockMode(final String alias, final boolean isRoot) {
        if (this.getLockOptions() == null) {
            return LockMode.NONE;
        }
        LockMode lockMode = this.getLockOptions().getAliasSpecificLockMode(alias);
        if (isRoot && lockMode == null) {
            lockMode = this.getLockOptions().getLockMode();
        }
        return (lockMode == null) ? LockMode.NONE : lockMode;
    }
    
    protected int getEffectiveLockTimeout(final LockMode lockMode) {
        if (this.getLockOptions() == null) {
            return -1;
        }
        int timeoutMillis = this.getLockOptions().getTimeOut();
        switch (lockMode) {
            case UPGRADE_NOWAIT:
            case PESSIMISTIC_FORCE_INCREMENT: {
                timeoutMillis = 0;
                break;
            }
            case UPGRADE_SKIPLOCKED: {
                timeoutMillis = -2;
                break;
            }
        }
        return timeoutMillis;
    }
    
    protected boolean hasAggregateFunctions(final QuerySpec querySpec) {
        return AggregateFunctionChecker.hasAggregateFunctions(querySpec);
    }
    
    protected LockStrategy determineLockingStrategy(final QuerySpec querySpec, final ForUpdateClause forUpdateClause, final Boolean followOnLocking) {
        LockStrategy strategy = LockStrategy.CLAUSE;
        if (!querySpec.getGroupByClauseExpressions().isEmpty()) {
            if (Boolean.FALSE.equals(followOnLocking)) {
                throw new IllegalQueryOperationException("Locking with GROUP BY is not supported");
            }
            strategy = LockStrategy.FOLLOW_ON;
        }
        if (querySpec.getHavingClauseRestrictions() != null) {
            if (Boolean.FALSE.equals(followOnLocking)) {
                throw new IllegalQueryOperationException("Locking with HAVING is not supported");
            }
            strategy = LockStrategy.FOLLOW_ON;
        }
        if (querySpec.getSelectClause().isDistinct()) {
            if (Boolean.FALSE.equals(followOnLocking)) {
                throw new IllegalQueryOperationException("Locking with DISTINCT is not supported");
            }
            strategy = LockStrategy.FOLLOW_ON;
        }
        if (!this.dialect.supportsOuterJoinForUpdate()) {
            if (forUpdateClause.hasAliases()) {
                if (querySpec.getFromClause().queryTableGroupJoins(tableGroupJoin -> {
                    final TableGroup group = tableGroupJoin.getJoinedGroup();
                    if (forUpdateClause.hasAlias(group.getSourceAlias()) && tableGroupJoin.isInitialized() && tableGroupJoin.getJoinType() != SqlAstJoinType.INNER && !group.isVirtual()) {
                        if (Boolean.FALSE.equals(followOnLocking)) {
                            throw new IllegalQueryOperationException("Locking with OUTER joins is not supported");
                        }
                        else {
                            return Boolean.TRUE;
                        }
                    }
                    else {
                        return null;
                    }
                }) != null) {
                    strategy = LockStrategy.FOLLOW_ON;
                }
            }
            else if (querySpec.getFromClause().queryTableJoins(tableJoin -> {
                if (tableJoin.isInitialized() && tableJoin.getJoinType() != SqlAstJoinType.INNER && !(tableJoin.getJoinedNode() instanceof VirtualTableGroup)) {
                    if (Boolean.FALSE.equals(followOnLocking)) {
                        throw new IllegalQueryOperationException("Locking with OUTER joins is not supported");
                    }
                    else {
                        return Boolean.TRUE;
                    }
                }
                else {
                    return null;
                }
            }) != null) {
                strategy = LockStrategy.FOLLOW_ON;
            }
        }
        if (this.hasAggregateFunctions(querySpec)) {
            if (Boolean.FALSE.equals(followOnLocking)) {
                throw new IllegalQueryOperationException("Locking with aggregate functions is not supported");
            }
            strategy = LockStrategy.FOLLOW_ON;
        }
        return strategy;
    }
    
    protected void visitConflictClause(final ConflictClause conflictClause) {
        if (conflictClause != null) {
            if (!conflictClause.getConstraintColumnNames().isEmpty()) {
                throw new IllegalQueryOperationException("Insert conflict clause with constraint column names is not supported");
            }
            if (conflictClause.isDoUpdate()) {
                throw new IllegalQueryOperationException("Insert conflict do update clause is not supported");
            }
        }
    }
    
    protected void visitStandardConflictClause(final ConflictClause conflictClause) {
        if (conflictClause == null) {
            return;
        }
        this.clauseStack.push(Clause.CONFLICT);
        this.appendSql(" on conflict");
        final String constraintName = conflictClause.getConstraintName();
        if (constraintName != null) {
            this.appendSql(" on constraint ");
            this.appendSql(constraintName);
        }
        else if (!conflictClause.getConstraintColumnNames().isEmpty()) {
            char separator = '(';
            for (final String columnName : conflictClause.getConstraintColumnNames()) {
                this.appendSql(separator);
                this.appendSql(columnName);
                separator = ',';
            }
            this.appendSql(')');
        }
        final List<Assignment> assignments = conflictClause.getAssignments();
        if (assignments.isEmpty()) {
            this.appendSql(" do nothing");
        }
        else {
            this.appendSql(" do update");
            this.renderSetClause(assignments);
            final Predicate predicate = conflictClause.getPredicate();
            if (predicate != null) {
                this.clauseStack.push(Clause.WHERE);
                this.appendSql(" where ");
                predicate.accept(this);
                this.clauseStack.pop();
            }
        }
        this.clauseStack.pop();
    }
    
    protected void visitOnDuplicateKeyConflictClause(final ConflictClause conflictClause) {
        if (conflictClause == null) {
            return;
        }
        final String constraintName = conflictClause.getConstraintName();
        if (constraintName == null) {
            final InsertSelectStatement statement = this.statementStack.getCurrent();
            this.clauseStack.push(Clause.CONFLICT);
            this.appendSql(" on duplicate key update");
            final List<Assignment> assignments = conflictClause.getAssignments();
            if (assignments.isEmpty()) {
                final ColumnReference columnReference = statement.getTargetColumns().get(0);
                try {
                    this.clauseStack.push(Clause.SET);
                    this.appendSql(' ');
                    this.appendSql(columnReference.getColumnExpression());
                    this.appendSql('=');
                    this.visitColumnReference(columnReference);
                }
                finally {
                    this.clauseStack.pop();
                }
            }
            else {
                this.renderPredicatedSetAssignments(assignments, conflictClause.getPredicate());
            }
            this.clauseStack.pop();
            return;
        }
        if (conflictClause.isDoUpdate()) {
            throw new IllegalQueryOperationException("Insert conflict 'do update' clause with constraint name is not supported");
        }
    }
    
    private void renderPredicatedSetAssignments(final List<Assignment> assignments, final Predicate predicate) {
        char separator = ' ';
        try {
            this.clauseStack.push(Clause.SET);
            for (final Assignment assignment : assignments) {
                this.appendSql(separator);
                separator = ',';
                if (predicate == null) {
                    this.visitSetAssignment(assignment);
                }
                else {
                    assert assignment.getAssignable().getColumnReferences().size() == 1;
                    final Expression expression = new CaseSearchedExpression((MappingModelExpressible)assignment.getAssignedValue().getExpressionType(), List.of(new CaseSearchedExpression.WhenFragment(predicate, assignment.getAssignedValue())), assignment.getAssignable().getColumnReferences().get(0));
                    this.visitSetAssignment(new Assignment(assignment.getAssignable(), expression));
                }
            }
        }
        finally {
            this.clauseStack.pop();
        }
    }
    
    protected void visitReturningColumns(final Supplier<List<ColumnReference>> returningColumnsAccess) {
        final List<ColumnReference> returningColumns = returningColumnsAccess.get();
        if (returningColumns.isEmpty()) {
            return;
        }
        this.visitReturningColumns(returningColumns);
    }
    
    protected void visitReturningColumns(final List<ColumnReference> returningColumns) {
        final int size = returningColumns.size();
        if (size == 0) {
            return;
        }
        this.appendSql(" returning ");
        String separator = "";
        for (int i = 0; i < size; ++i) {
            this.appendSql(separator);
            this.appendSql(returningColumns.get(i).getColumnExpression());
            separator = ",";
        }
    }
    
    public void visitCteContainer(final CteContainer cteContainer) {
        final Collection<CteStatement> originalCteStatements = cteContainer.getCteStatements().values();
        Collection<CteStatement> cteStatements;
        if (this.needsCteInlining() && !originalCteStatements.isEmpty()) {
            cteStatements = new ArrayList<CteStatement>(originalCteStatements.size());
            for (final CteStatement cteStatement : originalCteStatements) {
                if (cteStatement.isRecursive()) {
                    cteStatements.add(cteStatement);
                }
            }
        }
        else {
            cteStatements = originalCteStatements;
        }
        final Collection<CteObject> cteObjects = cteContainer.getCteObjects().values();
        if (cteStatements.isEmpty() && cteObjects.isEmpty()) {
            return;
        }
        if (!this.supportsWithClause()) {
            if (this.isRecursive(cteStatements) && cteObjects.isEmpty()) {
                throw new UnsupportedOperationException("Can't emulate recursive CTEs!");
            }
            throw new IllegalStateException("Non-recursive CTEs found that need inlining, but were collected: " + cteStatements);
        }
        else {
            final boolean renderRecursiveKeyword = this.needsRecursiveKeywordInWithClause() && this.isRecursive(cteStatements);
            if (renderRecursiveKeyword && !this.dialect.supportsRecursiveCTE()) {
                throw new UnsupportedOperationException("Can't emulate recursive CTEs!");
            }
            final boolean isTopLevel = this.clauseStack.isEmpty();
            final boolean pushToTopLevel = !isTopLevel && (!this.supportsNestedWithClause() || (!this.supportsWithClauseInSubquery() && this.isInSubquery()));
            final boolean inNestedWithClause = this.clauseStack.findCurrentFirst(AbstractSqlAstTranslator::matchWithClause) != null;
            this.clauseStack.push(Clause.WITH);
            if (!pushToTopLevel) {
                this.appendSql("with ");
                this.withClauseRecursiveIndex = this.sqlBuffer.length();
                if (renderRecursiveKeyword) {
                    this.appendSql("recursive ");
                }
            }
            String mainSeparator = "";
            if (isTopLevel) {
                this.topLevelWithClauseIndex = this.sqlBuffer.length();
                for (final CteObject cte : cteObjects) {
                    this.visitCteObject(cte);
                    this.topLevelWithClauseIndex = this.sqlBuffer.length();
                }
                for (final CteStatement cte2 : cteStatements) {
                    this.appendSql(mainSeparator);
                    this.visitCteStatement(cte2);
                    mainSeparator = ",";
                    this.topLevelWithClauseIndex = this.sqlBuffer.length();
                }
                this.appendSql(' ');
            }
            else if (pushToTopLevel) {
                if (this.topLevelWithClauseIndex == 0) {
                    this.withClauseRecursiveIndex = 5;
                    if (renderRecursiveKeyword) {
                        this.sqlBuffer.insert(0, "with recursive ");
                        this.topLevelWithClauseIndex = 15;
                    }
                    else {
                        this.sqlBuffer.insert(0, "with ");
                        this.topLevelWithClauseIndex = 5;
                    }
                }
                else if (renderRecursiveKeyword) {
                    final String recursiveKeyword = "recursive ";
                    if (!this.sqlBuffer.substring().equals("recursive ")) {
                        this.sqlBuffer.insert(this.withClauseRecursiveIndex, "recursive ");
                        this.topLevelWithClauseIndex += "recursive ".length();
                    }
                }
                final String temporaryRest = this.sqlBuffer.substring();
                this.sqlBuffer.setLength();
                if (this.sqlBuffer.charAt() == ')') {
                    mainSeparator = ",";
                }
                for (final CteObject cte3 : cteObjects) {
                    this.visitCteObject(cte3);
                    this.topLevelWithClauseIndex = this.sqlBuffer.length();
                }
                for (final CteStatement cte4 : cteStatements) {
                    this.appendSql(mainSeparator);
                    this.visitCteStatement(cte4);
                    mainSeparator = ",";
                    this.topLevelWithClauseIndex = this.sqlBuffer.length();
                }
                if (inNestedWithClause) {
                    this.appendSql(mainSeparator);
                }
                this.sqlBuffer.append(temporaryRest);
            }
            else {
                for (final CteObject cte : cteObjects) {
                    this.visitCteObject(cte);
                }
                for (final CteStatement cte2 : cteStatements) {
                    this.appendSql(mainSeparator);
                    this.visitCteStatement(cte2);
                    mainSeparator = ",";
                }
                this.appendSql(' ');
            }
            this.clauseStack.pop();
        }
    }
    
    private void visitCteStatement(final CteStatement cte) {
        this.appendSql(cte.getCteTable().getTableExpression());
        this.appendSql(" (");
        this.renderCteColumns(cte);
        this.appendSql(") as ");
        if (cte.getMaterialization() != CteMaterialization.UNDEFINED) {
            this.renderMaterializationHint(cte.getMaterialization());
        }
        final boolean needsParenthesis = !(cte.getCteDefinition() instanceof SelectStatement) || ((SelectStatement)cte.getCteDefinition()).getQueryPart().isRoot();
        if (needsParenthesis) {
            this.appendSql('(');
        }
        this.visitCteDefinition(cte);
        if (needsParenthesis) {
            this.appendSql(')');
        }
        this.renderSearchClause(cte);
        this.renderCycleClause(cte);
    }
    
    protected void visitCteObject(final CteObject cteObject) {
        if (cteObject instanceof SelfRenderingCteObject) {
            ((SelfRenderingCteObject)cteObject).render(this, this, this.sessionFactory);
            return;
        }
        throw new IllegalArgumentException("Can't render CTE object " + cteObject.getName() + ": " + cteObject);
    }
    
    private boolean isRecursive(final Collection<CteStatement> cteStatements) {
        for (final CteStatement cteStatement : cteStatements) {
            if (cteStatement.isRecursive()) {
                return true;
            }
        }
        return false;
    }
    
    protected void renderCteColumns(final CteStatement cte) {
        String separator = "";
        if (cte.getCteTable().getCteColumns() == null) {
            final List<String> columnExpressions = new ArrayList<String>();
            cte.getCteTable().getTableGroupProducer().visitSubParts(modelPart -> modelPart.forEachSelectable(0, (index, mapping) -> columnExpressions.add(mapping.getSelectionExpression())), null);
            for (final String columnExpression : columnExpressions) {
                this.appendSql(separator);
                this.appendSql(columnExpression);
                separator = ",";
            }
        }
        else {
            for (final CteColumn cteColumn : cte.getCteTable().getCteColumns()) {
                this.appendSql(separator);
                this.appendSql(cteColumn.getColumnExpression());
                separator = ",";
            }
        }
        if (cte.isRecursive()) {
            if (!this.supportsRecursiveSearchClause() && cte.getSearchColumn() != null) {
                this.appendSql(",");
                if (cte.getSearchClauseKind() == CteSearchClauseKind.BREADTH_FIRST) {
                    this.appendSql(this.determineDepthColumnName(cte));
                    this.appendSql(",");
                }
                this.appendSql(cte.getSearchColumn().getColumnExpression());
            }
            if (!this.supportsRecursiveCycleClause() && cte.getCycleMarkColumn() != null) {
                this.appendSql(",");
                this.appendSql(cte.getCycleMarkColumn().getColumnExpression());
            }
            if ((cte.getCycleMarkColumn() != null && !this.supportsRecursiveCycleClause()) || (cte.getCyclePathColumn() != null && !this.supportsRecursiveCycleUsingClause())) {
                this.appendSql(",");
                this.appendSql(this.determineCyclePathColumnName(cte));
            }
        }
    }
    
    private String determineDepthColumnName(final CteStatement cte) {
        final String baseName = "depth";
        int tries = 0;
    Label_0006:
        while (tries < 5) {
            final String name = (tries == 0) ? baseName : (baseName + "_" + tries);
            while (true) {
                for (final CteColumn cteColumn : cte.getCteTable().getCteColumns()) {
                    if (name.equals(cteColumn.getColumnExpression())) {
                        ++tries;
                        continue Label_0006;
                    }
                }
                if (cte.getSearchColumn() != null && name.equals(cte.getSearchColumn().getColumnExpression())) {
                    continue;
                }
                if (cte.getCycleMarkColumn() != null && name.equals(cte.getCycleMarkColumn().getColumnExpression())) {
                    continue;
                }
                if (cte.getCyclePathColumn() != null && name.equals(cte.getCyclePathColumn().getColumnExpression())) {
                    continue;
                }
                break;
            }
            return name;
        }
        throw new IllegalStateException("Could not determine a depth column name after 5 tries!");
    }
    
    protected String determineCyclePathColumnName(final CteStatement cte) {
        final CteColumn cyclePathColumn = cte.getCyclePathColumn();
        if (cyclePathColumn != null) {
            return cyclePathColumn.getColumnExpression();
        }
        final String baseName = "path";
        int tries = 0;
    Label_0021:
        while (tries < 5) {
            final String name = (tries == 0) ? baseName : (baseName + "_" + tries);
            while (true) {
                for (final CteColumn cteColumn : cte.getCteTable().getCteColumns()) {
                    if (name.equals(cteColumn.getColumnExpression())) {
                        ++tries;
                        continue Label_0021;
                    }
                }
                if (cte.getSearchColumn() != null && name.equals(cte.getSearchColumn().getColumnExpression())) {
                    continue;
                }
                if (cte.getCycleMarkColumn() != null && name.equals(cte.getCycleMarkColumn().getColumnExpression())) {
                    continue;
                }
                break;
            }
            return name;
        }
        throw new IllegalStateException("Could not determine a path column name after 5 tries!");
    }
    
    protected boolean isInRecursiveQueryPart() {
        return this.currentCteStatement != null && this.currentCteStatement.isRecursive() && ((QueryGroup)((SelectStatement)this.currentCteStatement.getCteDefinition()).getQueryPart()).getQueryParts().get(1) == this.getCurrentQueryPart();
    }
    
    protected boolean isInSubquery() {
        return this.statementStack.depth() > 1 && this.statementStack.getCurrent() instanceof SelectStatement && !this.statementStack.getCurrent().getQueryPart().isRoot();
    }
    
    protected void visitCteDefinition(final CteStatement cte) {
        final CteStatement oldCteStatement = this.currentCteStatement;
        this.currentCteStatement = cte;
        final Limit oldLimit = this.limit;
        this.limit = null;
        cte.getCteDefinition().accept(this);
        this.currentCteStatement = oldCteStatement;
        this.limit = oldLimit;
    }
    
    protected boolean supportsWithClause() {
        return true;
    }
    
    protected boolean supportsNestedWithClause() {
        return this.supportsWithClauseInSubquery();
    }
    
    protected boolean supportsWithClauseInSubquery() {
        return this.supportsWithClause();
    }
    
    protected boolean needsCteInlining() {
        return !this.supportsWithClause() || (!this.supportsWithClauseInSubquery() && this.isInSubquery());
    }
    
    protected boolean shouldInlineCte(final TableGroup tableGroup) {
        if (tableGroup instanceof CteTableGroup) {
            if (!this.supportsWithClause()) {
                return true;
            }
            if (!this.supportsWithClauseInSubquery() && this.isInSubquery()) {
                final String cteName = tableGroup.getPrimaryTableReference().getTableId();
                final CteContainer cteOwner = this.statementStack.findCurrentFirstWithParameter(cteName, AbstractSqlAstTranslator::matchCteContainerByStatement);
                return cteOwner != this.statementStack.getRoot() && !cteOwner.getCteStatement(cteName).isRecursive();
            }
        }
        return false;
    }
    
    protected boolean needsRecursiveKeywordInWithClause() {
        return true;
    }
    
    protected boolean supportsRecursiveSearchClause() {
        return false;
    }
    
    protected boolean supportsRecursiveCycleClause() {
        return false;
    }
    
    protected boolean supportsRecursiveCycleUsingClause() {
        return false;
    }
    
    protected boolean supportsRecursiveClauseArrayAndRowEmulation() {
        return (this.supportsRowConstructor() || (this.currentCteStatement.getSearchClauseKind() == CteSearchClauseKind.DEPTH_FIRST && this.currentCteStatement.getSearchBySpecifications().size() == 1)) && this.supportsArrayConstructor();
    }
    
    protected boolean supportsRowConstructor() {
        return false;
    }
    
    protected boolean supportsArrayConstructor() {
        return false;
    }
    
    protected void renderMaterializationHint(final CteMaterialization materialization) {
    }
    
    protected void renderSearchClause(final CteStatement cte) {
        if (this.supportsRecursiveSearchClause()) {
            this.renderStandardSearchClause(cte);
        }
    }
    
    protected void renderStandardSearchClause(final CteStatement cte) {
        if (cte.getSearchClauseKind() != null) {
            this.appendSql(" search ");
            if (cte.getSearchClauseKind() == CteSearchClauseKind.DEPTH_FIRST) {
                this.appendSql(" depth ");
            }
            else {
                this.appendSql(" breadth ");
            }
            this.appendSql(" first by ");
            String separator = "";
            for (final SearchClauseSpecification searchBySpecification : cte.getSearchBySpecifications()) {
                this.appendSql(separator);
                this.appendSql(searchBySpecification.getCteColumn().getColumnExpression());
                final SortDirection sortOrder = searchBySpecification.getSortOrder();
                if (sortOrder != null) {
                    NullPrecedence nullPrecedence = searchBySpecification.getNullPrecedence();
                    if (nullPrecedence == null || nullPrecedence == NullPrecedence.NONE) {
                        nullPrecedence = this.sessionFactory.getSessionFactoryOptions().getDefaultNullPrecedence();
                    }
                    final boolean renderNullPrecedence = nullPrecedence != null && !nullPrecedence.isDefaultOrdering(sortOrder, this.dialect.getNullOrdering());
                    if (sortOrder == SortDirection.DESCENDING) {
                        this.appendSql(" desc");
                    }
                    else if (renderNullPrecedence) {
                        this.appendSql(" asc");
                    }
                    if (renderNullPrecedence) {
                        if (searchBySpecification.getNullPrecedence() == NullPrecedence.FIRST) {
                            this.appendSql(" nulls first");
                        }
                        else {
                            this.appendSql(" nulls last");
                        }
                    }
                }
                separator = ",";
            }
            this.appendSql(" set ");
            this.appendSql(cte.getSearchColumn().getColumnExpression());
        }
    }
    
    protected void renderCycleClause(final CteStatement cte) {
        if (this.supportsRecursiveCycleClause()) {
            this.renderStandardCycleClause(cte);
        }
    }
    
    protected void renderStandardCycleClause(final CteStatement cte) {
        if (cte.getCycleMarkColumn() != null) {
            this.appendSql(" cycle ");
            String separator = "";
            for (final CteColumn cycleColumn : cte.getCycleColumns()) {
                this.appendSql(separator);
                this.appendSql(cycleColumn.getColumnExpression());
                separator = ",";
            }
            this.appendSql(" set ");
            this.appendSql(cte.getCycleMarkColumn().getColumnExpression());
            this.appendSql(" to ");
            cte.getCycleValue().accept(this);
            this.appendSql(" default ");
            cte.getNoCycleValue().accept(this);
            if (cte.getCyclePathColumn() != null && this.supportsRecursiveCycleUsingClause()) {
                this.appendSql(" using ");
                this.appendSql(cte.getCyclePathColumn().getColumnExpression());
            }
        }
    }
    
    protected void renderRecursiveCteVirtualSelections(final SelectClause selectClause) {
        if (this.currentCteStatement != null && this.currentCteStatement.isRecursive()) {
            if (this.currentCteStatement.getSearchColumn() != null && !this.supportsRecursiveSearchClause()) {
                this.appendSql(",");
                if (this.supportsRecursiveClauseArrayAndRowEmulation()) {
                    this.emulateSearchClauseOrderWithRowAndArray(selectClause);
                }
                else {
                    this.emulateSearchClauseOrderWithString(selectClause);
                }
            }
            if ((!this.supportsRecursiveCycleClause() || (this.currentCteStatement.getCyclePathColumn() != null && !this.supportsRecursiveCycleUsingClause())) && this.currentCteStatement.getCycleMarkColumn() != null) {
                this.appendSql(",");
                if (this.supportsRecursiveClauseArrayAndRowEmulation()) {
                    this.emulateCycleClauseWithRowAndArray(selectClause);
                }
                else {
                    this.emulateCycleClauseWithString(selectClause);
                }
                if (!this.supportsRecursiveCycleClause() && this.isInRecursiveQueryPart()) {
                    final ColumnReference cycleColumnReference = new ColumnReference(this.findTableReferenceByTableId(this.currentCteStatement.getCteTable().getTableExpression()), this.currentCteStatement.getCycleMarkColumn().getColumnExpression(), false, null, this.currentCteStatement.getCycleMarkColumn().getJdbcMapping());
                    if (this.currentCteStatement.getCycleValue().getJdbcMapping() == this.getBooleanType() && this.currentCteStatement.getCycleValue().getLiteralValue() == Boolean.TRUE && this.currentCteStatement.getNoCycleValue().getLiteralValue() == Boolean.FALSE) {
                        this.addAdditionalWherePredicate(new BooleanExpressionPredicate(cycleColumnReference, true, cycleColumnReference.getExpressionType()));
                    }
                    else {
                        this.addAdditionalWherePredicate(new ComparisonPredicate(cycleColumnReference, ComparisonOperator.EQUAL, this.currentCteStatement.getNoCycleValue()));
                    }
                }
            }
        }
    }
    
    protected void emulateSearchClauseOrderWithRowAndArray(final SelectClause selectClause) {
        final BasicType<Integer> integerType = this.getIntegerType();
        if (this.isInRecursiveQueryPart()) {
            final TableReference recursiveTableReference = this.findTableReferenceByTableId(this.currentCteStatement.getCteTable().getTableExpression());
            if (this.currentCteStatement.getSearchClauseKind() == CteSearchClauseKind.BREADTH_FIRST) {
                final String depthColumnName = this.determineDepthColumnName(this.currentCteStatement);
                final ColumnReference depthColumnReference = new ColumnReference(recursiveTableReference, depthColumnName, false, null, integerType);
                this.visitColumnReference(depthColumnReference);
                this.appendSql("+1");
                this.appendSql(",");
                this.appendSql("row(");
                this.visitColumnReference(depthColumnReference);
                for (final SearchClauseSpecification searchBySpecification : this.currentCteStatement.getSearchBySpecifications()) {
                    if (searchBySpecification.getSortOrder() == SortDirection.DESCENDING) {
                        throw new IllegalArgumentException("Can't emulate search clause for descending search specifications");
                    }
                    if (searchBySpecification.getNullPrecedence() != NullPrecedence.NONE) {
                        throw new IllegalArgumentException("Can't emulate search clause for search specifications with explicit null precedence");
                    }
                    final int selectionIndex = this.currentCteStatement.getCteTable().getCteColumns().indexOf(searchBySpecification.getCteColumn());
                    final SqlSelection sqlSelection = selectClause.getSqlSelections().get(selectionIndex);
                    this.appendSql(",");
                    sqlSelection.accept(this);
                }
                this.appendSql(')');
            }
            else {
                this.visitColumnReference(new ColumnReference(recursiveTableReference, this.currentCteStatement.getSearchColumn().getColumnExpression(), false, null, this.currentCteStatement.getSearchColumn().getJdbcMapping()));
                this.appendSql("||");
                this.appendSql("array[");
                if (this.currentCteStatement.getSearchBySpecifications().size() > 1) {
                    this.appendSql("row(");
                }
                String separator = "";
                for (final SearchClauseSpecification searchBySpecification2 : this.currentCteStatement.getSearchBySpecifications()) {
                    if (searchBySpecification2.getSortOrder() == SortDirection.DESCENDING) {
                        throw new IllegalArgumentException("Can't emulate search clause for descending search specifications");
                    }
                    if (searchBySpecification2.getNullPrecedence() != NullPrecedence.NONE) {
                        throw new IllegalArgumentException("Can't emulate search clause for search specifications with explicit null precedence");
                    }
                    final int selectionIndex2 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(searchBySpecification2.getCteColumn());
                    final SqlSelection sqlSelection2 = selectClause.getSqlSelections().get(selectionIndex2);
                    this.appendSql(separator);
                    sqlSelection2.accept(this);
                    separator = ",";
                }
                if (this.currentCteStatement.getSearchBySpecifications().size() > 1) {
                    this.appendSql(')');
                }
                this.appendSql(']');
            }
        }
        else if (this.currentCteStatement.getSearchClauseKind() == CteSearchClauseKind.BREADTH_FIRST) {
            this.appendSql('1');
            this.appendSql(",");
            this.appendSql("row(0");
            for (final SearchClauseSpecification searchBySpecification3 : this.currentCteStatement.getSearchBySpecifications()) {
                if (searchBySpecification3.getSortOrder() == SortDirection.DESCENDING) {
                    throw new IllegalArgumentException("Can't emulate search clause for descending search specifications");
                }
                if (searchBySpecification3.getNullPrecedence() != NullPrecedence.NONE) {
                    throw new IllegalArgumentException("Can't emulate search clause for search specifications with explicit null precedence");
                }
                final int selectionIndex3 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(searchBySpecification3.getCteColumn());
                final SqlSelection sqlSelection3 = selectClause.getSqlSelections().get(selectionIndex3);
                this.appendSql(",");
                sqlSelection3.accept(this);
            }
            this.appendSql(')');
        }
        else {
            this.appendSql("array[");
            if (this.currentCteStatement.getSearchBySpecifications().size() > 1) {
                this.appendSql("row(");
            }
            String separator2 = "";
            for (final SearchClauseSpecification searchBySpecification4 : this.currentCteStatement.getSearchBySpecifications()) {
                if (searchBySpecification4.getSortOrder() == SortDirection.DESCENDING) {
                    throw new IllegalArgumentException("Can't emulate search clause for descending search specifications");
                }
                if (searchBySpecification4.getNullPrecedence() != NullPrecedence.NONE) {
                    throw new IllegalArgumentException("Can't emulate search clause for search specifications with explicit null precedence");
                }
                final int selectionIndex4 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(searchBySpecification4.getCteColumn());
                final SqlSelection sqlSelection4 = selectClause.getSqlSelections().get(selectionIndex4);
                this.appendSql(separator2);
                sqlSelection4.accept(this);
                separator2 = ",";
            }
            if (this.currentCteStatement.getSearchBySpecifications().size() > 1) {
                this.appendSql(')');
            }
            this.appendSql(']');
        }
    }
    
    private void emulateSearchClauseOrderWithString(final SelectClause selectClause) {
        final AbstractSqmSelfRenderingFunctionDescriptor concat = this.findSelfRenderingFunction("concat", 2);
        final AbstractSqmSelfRenderingFunctionDescriptor coalesce = this.findSelfRenderingFunction("coalesce", 2);
        final BasicType<String> stringType = this.getStringType();
        final BasicType<Integer> integerType = this.getIntegerType();
        final List<SqlAstNode> arguments = new ArrayList<SqlAstNode>(this.currentCteStatement.getSearchBySpecifications().size() << 1);
        final Expression nullSeparator = this.createNullSeparator();
        if (this.isInRecursiveQueryPart()) {
            final TableReference recursiveTableReference = this.findTableReferenceByTableId(this.currentCteStatement.getCteTable().getTableExpression());
            if (this.currentCteStatement.getSearchClauseKind() == CteSearchClauseKind.BREADTH_FIRST) {
                final String depthColumnName = this.determineDepthColumnName(this.currentCteStatement);
                final ColumnReference depthColumnReference = new ColumnReference(recursiveTableReference, depthColumnName, false, null, integerType);
                this.visitColumnReference(depthColumnReference);
                this.appendSql("+1");
                this.appendSql(",");
                arguments.add(this.lpad(this.castToString(depthColumnReference), 10, "0"));
                arguments.add(nullSeparator);
                for (final SearchClauseSpecification searchBySpecification : this.currentCteStatement.getSearchBySpecifications()) {
                    if (searchBySpecification.getSortOrder() == SortDirection.DESCENDING) {
                        throw new IllegalArgumentException("Can't emulate search clause for descending search specifications");
                    }
                    if (searchBySpecification.getNullPrecedence() != NullPrecedence.NONE) {
                        throw new IllegalArgumentException("Can't emulate search clause for search specifications with explicit null precedence");
                    }
                    final int selectionIndex = this.currentCteStatement.getCteTable().getCteColumns().indexOf(searchBySpecification.getCteColumn());
                    final Expression selectionExpression = selectClause.getSqlSelections().get(selectionIndex).getExpression();
                    arguments.add(new SelfRenderingFunctionSqlAstExpression("coalesce", coalesce, List.of(this.wrapRowComponentAsOrderPreservingConcatArgument(selectionExpression), nullSeparator), stringType, stringType));
                    arguments.add(nullSeparator);
                }
                concat.render(this, arguments, stringType, this);
            }
            else {
                arguments.add(new ColumnReference(recursiveTableReference, this.currentCteStatement.getSearchColumn().getColumnExpression(), false, null, this.currentCteStatement.getSearchColumn().getJdbcMapping()));
                for (final SearchClauseSpecification searchBySpecification2 : this.currentCteStatement.getSearchBySpecifications()) {
                    if (searchBySpecification2.getSortOrder() == SortDirection.DESCENDING) {
                        throw new IllegalArgumentException("Can't emulate search clause for descending search specifications");
                    }
                    if (searchBySpecification2.getNullPrecedence() != NullPrecedence.NONE) {
                        throw new IllegalArgumentException("Can't emulate search clause for search specifications with explicit null precedence");
                    }
                    final int selectionIndex2 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(searchBySpecification2.getCteColumn());
                    final Expression selectionExpression2 = selectClause.getSqlSelections().get(selectionIndex2).getExpression();
                    arguments.add(new SelfRenderingFunctionSqlAstExpression("coalesce", coalesce, List.of(this.wrapRowComponentAsOrderPreservingConcatArgument(selectionExpression2), nullSeparator), stringType, stringType));
                    arguments.add(nullSeparator);
                }
                arguments.add(nullSeparator);
                concat.render(this, arguments, stringType, this);
            }
        }
        else {
            int columnSizeEstimate = 0;
            if (this.currentCteStatement.getSearchClauseKind() == CteSearchClauseKind.BREADTH_FIRST) {
                this.appendSql('1');
                this.appendSql(",");
                arguments.add(new QueryLiteral<Object>(StringHelper.repeat('0', 10), stringType));
                arguments.add(nullSeparator);
                columnSizeEstimate += 11;
                for (final SearchClauseSpecification searchBySpecification2 : this.currentCteStatement.getSearchBySpecifications()) {
                    if (searchBySpecification2.getSortOrder() == SortDirection.DESCENDING) {
                        throw new IllegalArgumentException("Can't emulate search clause for descending search specifications");
                    }
                    if (searchBySpecification2.getNullPrecedence() != NullPrecedence.NONE) {
                        throw new IllegalArgumentException("Can't emulate search clause for search specifications with explicit null precedence");
                    }
                    final int selectionIndex2 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(searchBySpecification2.getCteColumn());
                    final Expression selectionExpression2 = selectClause.getSqlSelections().get(selectionIndex2).getExpression();
                    arguments.add(new SelfRenderingFunctionSqlAstExpression("coalesce", coalesce, List.of(this.wrapRowComponentAsOrderPreservingConcatArgument(selectionExpression2), nullSeparator), stringType, stringType));
                    arguments.add(nullSeparator);
                    columnSizeEstimate += this.wrapRowComponentAsOrderPreservingConcatArgumentSizeEstimate(selectionExpression2) + 1;
                }
                this.visitRecursivePath(new SelfRenderingFunctionSqlAstExpression("concat", concat, arguments, stringType, stringType), columnSizeEstimate);
            }
            else {
                for (final SearchClauseSpecification searchBySpecification2 : this.currentCteStatement.getSearchBySpecifications()) {
                    if (searchBySpecification2.getSortOrder() == SortDirection.DESCENDING) {
                        throw new IllegalArgumentException("Can't emulate search clause for descending search specifications");
                    }
                    if (searchBySpecification2.getNullPrecedence() != NullPrecedence.NONE) {
                        throw new IllegalArgumentException("Can't emulate search clause for search specifications with explicit null precedence");
                    }
                    final int selectionIndex2 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(searchBySpecification2.getCteColumn());
                    final Expression selectionExpression2 = selectClause.getSqlSelections().get(selectionIndex2).getExpression();
                    arguments.add(new SelfRenderingFunctionSqlAstExpression("coalesce", coalesce, List.of(this.wrapRowComponentAsEqualityPreservingConcatArgument(selectionExpression2), nullSeparator), stringType, stringType));
                    arguments.add(nullSeparator);
                    columnSizeEstimate += this.wrapRowComponentAsOrderPreservingConcatArgumentSizeEstimate(selectionExpression2) + 1;
                }
                arguments.add(nullSeparator);
                ++columnSizeEstimate;
                this.visitRecursivePath(new SelfRenderingFunctionSqlAstExpression("concat", concat, arguments, stringType, stringType), columnSizeEstimate * 1000);
            }
        }
    }
    
    protected void visitRecursivePath(final Expression recursivePath, final int sizeEstimate) {
        recursivePath.accept(this);
    }
    
    protected void emulateCycleClauseWithRowAndArray(final SelectClause selectClause) {
        if (this.isInRecursiveQueryPart()) {
            final BasicType<String> stringType = this.getStringType();
            final TableReference recursiveTableReference = this.findTableReferenceByTableId(this.currentCteStatement.getCteTable().getTableExpression());
            final String cyclePathColumnName = this.determineCyclePathColumnName(this.currentCteStatement);
            final ColumnReference cyclePathColumnReference = new ColumnReference(recursiveTableReference, cyclePathColumnName, false, null, stringType);
            if (!this.supportsRecursiveCycleClause()) {
                this.appendSql("case when ");
                final String arrayContainsFunction = this.getArrayContainsFunction();
                if (arrayContainsFunction != null) {
                    this.appendSql(arrayContainsFunction);
                    this.appendSql('(');
                    this.visitColumnReference(cyclePathColumnReference);
                    this.appendSql(",");
                }
                if (this.currentCteStatement.getCycleColumns().size() > 1) {
                    this.appendSql("row(");
                    String separator = "";
                    for (final CteColumn cycleColumn : this.currentCteStatement.getCycleColumns()) {
                        final int selectionIndex = this.currentCteStatement.getCteTable().getCteColumns().indexOf(cycleColumn);
                        final SqlSelection sqlSelection = selectClause.getSqlSelections().get(selectionIndex);
                        this.appendSql(separator);
                        sqlSelection.accept(this);
                        separator = ",";
                    }
                    this.appendSql(')');
                }
                else {
                    final int selectionIndex2 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(this.currentCteStatement.getCycleColumns().get(0));
                    final SqlSelection sqlSelection2 = selectClause.getSqlSelections().get(selectionIndex2);
                    sqlSelection2.accept(this);
                }
                if (arrayContainsFunction == null) {
                    this.appendSql("=any(");
                    this.visitColumnReference(cyclePathColumnReference);
                }
                this.appendSql(')');
                this.appendSql(" then ");
                this.currentCteStatement.getCycleValue().accept(this);
                this.appendSql(" else ");
                this.currentCteStatement.getNoCycleValue().accept(this);
                this.appendSql(" end");
                this.appendSql(",");
            }
            this.visitColumnReference(cyclePathColumnReference);
            this.appendSql("||array[");
            if (this.currentCteStatement.getCycleColumns().size() > 1) {
                this.appendSql("row(");
            }
            String separator2 = "";
            for (final CteColumn cycleColumn2 : this.currentCteStatement.getCycleColumns()) {
                final int selectionIndex3 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(cycleColumn2);
                final SqlSelection sqlSelection3 = selectClause.getSqlSelections().get(selectionIndex3);
                this.appendSql(separator2);
                sqlSelection3.accept(this);
                separator2 = ",";
            }
            if (this.currentCteStatement.getCycleColumns().size() > 1) {
                this.appendSql(')');
            }
            this.appendSql(']');
        }
        else {
            if (!this.supportsRecursiveCycleClause()) {
                this.currentCteStatement.getNoCycleValue().accept(this);
                this.appendSql(",");
            }
            this.appendSql("array[");
            if (this.currentCteStatement.getCycleColumns().size() > 1) {
                this.appendSql("row(");
            }
            String separator3 = "";
            for (final CteColumn cycleColumn3 : this.currentCteStatement.getCycleColumns()) {
                final int selectionIndex4 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(cycleColumn3);
                final SqlSelection sqlSelection4 = selectClause.getSqlSelections().get(selectionIndex4);
                this.appendSql(separator3);
                sqlSelection4.accept(this);
                separator3 = ",";
            }
            if (this.currentCteStatement.getCycleColumns().size() > 1) {
                this.appendSql(')');
            }
            this.appendSql(']');
        }
    }
    
    protected String getArrayContainsFunction() {
        return null;
    }
    
    private Expression createNullSeparator() {
        final AbstractSqmSelfRenderingFunctionDescriptor chr = this.findSelfRenderingFunction("chr", 1);
        final BasicType<String> stringType = this.getStringType();
        return new SelfRenderingFunctionSqlAstExpression("chr", chr, List.of(new QueryLiteral(0, this.getIntegerType())), stringType, stringType);
    }
    
    private void emulateCycleClauseWithString(final SelectClause selectClause) {
        final AbstractSqmSelfRenderingFunctionDescriptor concat = this.findSelfRenderingFunction("concat", 2);
        final AbstractSqmSelfRenderingFunctionDescriptor coalesce = this.findSelfRenderingFunction("coalesce", 2);
        final BasicType<String> stringType = this.getStringType();
        final List<SqlAstNode> arguments = new ArrayList<SqlAstNode>(this.currentCteStatement.getCycleColumns().size() << 2);
        final Expression nullSeparator = this.createNullSeparator();
        if (this.isInRecursiveQueryPart()) {
            final TableReference recursiveTableReference = this.findTableReferenceByTableId(this.currentCteStatement.getCteTable().getTableExpression());
            final String cyclePathColumnName = this.determineCyclePathColumnName(this.currentCteStatement);
            final ColumnReference cyclePathColumnReference = new ColumnReference(recursiveTableReference, cyclePathColumnName, false, null, stringType);
            for (final CteColumn cycleColumn : this.currentCteStatement.getCycleColumns()) {
                final int selectionIndex = this.currentCteStatement.getCteTable().getCteColumns().indexOf(cycleColumn);
                final Expression selectionExpression = selectClause.getSqlSelections().get(selectionIndex).getExpression();
                arguments.add(nullSeparator);
                arguments.add(new SelfRenderingFunctionSqlAstExpression("coalesce", coalesce, List.of(this.wrapRowComponentAsEqualityPreservingConcatArgument(selectionExpression), nullSeparator), stringType, stringType));
                arguments.add(nullSeparator);
            }
            arguments.add(nullSeparator);
            if (!this.supportsRecursiveCycleClause()) {
                this.appendSql("case when ");
                this.renderStringContainsExactlyPredicate(cyclePathColumnReference, new SelfRenderingFunctionSqlAstExpression("concat", concat, arguments, stringType, stringType));
                this.appendSql(" then ");
                this.currentCteStatement.getCycleValue().accept(this);
                this.appendSql(" else ");
                this.currentCteStatement.getNoCycleValue().accept(this);
                this.appendSql(" end");
                this.appendSql(",");
            }
            arguments.add(0, cyclePathColumnReference);
            concat.render(this, arguments, stringType, this);
        }
        else {
            if (!this.supportsRecursiveCycleClause()) {
                this.currentCteStatement.getNoCycleValue().accept(this);
                this.appendSql(",");
            }
            int columnSizeEstimate = 1;
            for (final CteColumn cycleColumn2 : this.currentCteStatement.getCycleColumns()) {
                final int selectionIndex2 = this.currentCteStatement.getCteTable().getCteColumns().indexOf(cycleColumn2);
                final Expression selectionExpression2 = selectClause.getSqlSelections().get(selectionIndex2).getExpression();
                arguments.add(nullSeparator);
                arguments.add(new SelfRenderingFunctionSqlAstExpression("coalesce", coalesce, List.of(this.wrapRowComponentAsEqualityPreservingConcatArgument(selectionExpression2), nullSeparator), stringType, stringType));
                arguments.add(nullSeparator);
                columnSizeEstimate += this.wrapRowComponentAsEqualityPreservingConcatArgumentSizeEstimate(selectionExpression2) + 1;
            }
            arguments.add(nullSeparator);
            this.visitRecursivePath(new SelfRenderingFunctionSqlAstExpression("concat", concat, arguments, stringType, stringType), columnSizeEstimate * 1000);
        }
    }
    
    protected void renderStringContainsExactlyPredicate(final Expression haystack, final Expression needle) {
        final AbstractSqmSelfRenderingFunctionDescriptor position = this.findSelfRenderingFunction("position", 2);
        new SelfRenderingFunctionSqlAstExpression("position", position, List.of(needle, haystack), this.getStringType(), this.getStringType()).accept(this);
        this.append(">0");
    }
    
    private SqlAstNode wrapRowComponentAsOrderPreservingConcatArgument(final Expression expression) {
        final JdbcMapping jdbcMapping = expression.getExpressionType().getSingleJdbcMapping();
        switch (jdbcMapping.getCastType()) {
            case STRING: {
                return expression;
            }
            case BOOLEAN:
            case INTEGER_BOOLEAN:
            case TF_BOOLEAN:
            case YN_BOOLEAN: {
                return this.castToString(expression);
            }
            case INTEGER:
            case LONG: {
                return this.castNumberToString(expression, 19, 0);
            }
            case FIXED: {
                if (expression.getExpressionType() instanceof SqlTypedMapping) {
                    final SqlTypedMapping sqlTypedMapping = (SqlTypedMapping)expression.getExpressionType();
                    if (sqlTypedMapping.getPrecision() != null && sqlTypedMapping.getScale() != null) {
                        return this.castNumberToString(expression, sqlTypedMapping.getPrecision(), sqlTypedMapping.getScale());
                    }
                }
                throw new IllegalArgumentException(String.format("Can't emulate order preserving row constructor through string concatenation for numeric expression [%s] without precision or scale", expression));
            }
            default: {
                throw new IllegalArgumentException(String.format("Can't emulate order preserving row constructor through string concatenation for expression [%s] which is of type [%s]", expression, jdbcMapping.getCastType()));
            }
        }
    }
    
    private int wrapRowComponentAsOrderPreservingConcatArgumentSizeEstimate(final Expression expression) {
        final JdbcMapping jdbcMapping = expression.getExpressionType().getSingleJdbcMapping();
        switch (jdbcMapping.getCastType()) {
            case STRING: {
                if (expression.getExpressionType() instanceof SqlTypedMapping) {
                    final SqlTypedMapping sqlTypedMapping = (SqlTypedMapping)expression.getExpressionType();
                    if (sqlTypedMapping.getLength() != null) {
                        return sqlTypedMapping.getLength().intValue();
                    }
                }
                return 32767;
            }
            case BOOLEAN:
            case INTEGER_BOOLEAN:
            case TF_BOOLEAN:
            case YN_BOOLEAN: {
                return 5;
            }
            case INTEGER:
            case LONG: {
                return 20;
            }
            case FIXED: {
                if (!(expression.getExpressionType() instanceof SqlTypedMapping)) {
                    break;
                }
                final SqlTypedMapping sqlTypedMapping = (SqlTypedMapping)expression.getExpressionType();
                if (sqlTypedMapping.getPrecision() != null && sqlTypedMapping.getScale() != null) {
                    return sqlTypedMapping.getPrecision() + sqlTypedMapping.getScale() + 2;
                }
                break;
            }
        }
        return 1;
    }
    
    private SqlAstNode wrapRowComponentAsEqualityPreservingConcatArgument(final Expression expression) {
        final JdbcMapping jdbcMapping = expression.getExpressionType().getSingleJdbcMapping();
        switch (jdbcMapping.getCastType()) {
            case STRING: {
                return expression;
            }
            case BOOLEAN:
            case INTEGER_BOOLEAN:
            case TF_BOOLEAN:
            case YN_BOOLEAN:
            case INTEGER:
            case LONG:
            case FIXED:
            case DATE:
            case TIME:
            case TIMESTAMP:
            case OFFSET_TIMESTAMP:
            case ZONE_TIMESTAMP: {
                if (this.dialect.requiresCastForConcatenatingNonStrings()) {
                    return this.castToString(expression);
                }
                final BasicType<String> stringType = this.getStringType();
                final AbstractSqmSelfRenderingFunctionDescriptor concat = this.findSelfRenderingFunction("concat", 2);
                return new SelfRenderingFunctionSqlAstExpression("concat", concat, List.of(expression, new QueryLiteral<Object>("", stringType)), stringType, stringType);
            }
            default: {
                throw new IllegalArgumentException(String.format("Can't emulate equality preserving row constructor through string concatenation for expression [%s] which is of type [%s]", expression, jdbcMapping.getCastType()));
            }
        }
    }
    
    private int wrapRowComponentAsEqualityPreservingConcatArgumentSizeEstimate(final Expression expression) {
        final JdbcMapping jdbcMapping = expression.getExpressionType().getSingleJdbcMapping();
        switch (jdbcMapping.getCastType()) {
            case STRING: {
                if (expression.getExpressionType() instanceof SqlTypedMapping) {
                    final SqlTypedMapping sqlTypedMapping = (SqlTypedMapping)expression.getExpressionType();
                    if (sqlTypedMapping.getLength() != null) {
                        return sqlTypedMapping.getLength().intValue();
                    }
                }
                return 32767;
            }
            case BOOLEAN:
            case INTEGER_BOOLEAN:
            case TF_BOOLEAN:
            case YN_BOOLEAN: {
                return 5;
            }
            case INTEGER:
            case LONG: {
                return 20;
            }
            case FIXED: {
                if (!(expression.getExpressionType() instanceof SqlTypedMapping)) {
                    return 10;
                }
                final SqlTypedMapping sqlTypedMapping = (SqlTypedMapping)expression.getExpressionType();
                if (sqlTypedMapping.getPrecision() != null && sqlTypedMapping.getScale() != null) {
                    return sqlTypedMapping.getPrecision() + sqlTypedMapping.getScale() + 2;
                }
                return 10;
            }
            case DATE: {
                return 10;
            }
            case TIME: {
                return 8;
            }
            case TIMESTAMP: {
                return 29;
            }
            case OFFSET_TIMESTAMP:
            case ZONE_TIMESTAMP: {
                return 36;
            }
            default: {
                return 1;
            }
        }
    }
    
    private Expression abs(final Expression expression) {
        final AbstractSqmSelfRenderingFunctionDescriptor abs = this.findSelfRenderingFunction("abs", 2);
        return new SelfRenderingFunctionSqlAstExpression("abs", abs, List.of(expression), (ReturnableType<?>)expression.getExpressionType(), expression.getExpressionType());
    }
    
    private Expression lpad(final Expression expression, final int stringLength, final String padString) {
        final BasicType<String> stringType = this.getStringType();
        final AbstractSqmSelfRenderingFunctionDescriptor lpad = this.findSelfRenderingFunction("lpad", 3);
        return new SelfRenderingFunctionSqlAstExpression("lpad", lpad, List.of(expression, new QueryLiteral<Object>((Object)stringLength, this.getIntegerType()), new QueryLiteral<Object>(padString, stringType)), stringType, stringType);
    }
    
    private AbstractSqmSelfRenderingFunctionDescriptor findSelfRenderingFunction(final String functionName, final int argumentCount) {
        final SqmFunctionDescriptor functionDescriptor = this.sessionFactory.getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor(functionName);
        if (functionDescriptor instanceof MultipatternSqmFunctionDescriptor) {
            final MultipatternSqmFunctionDescriptor multiPatternFunction = (MultipatternSqmFunctionDescriptor)functionDescriptor;
            return (AbstractSqmSelfRenderingFunctionDescriptor)multiPatternFunction.getFunction(argumentCount);
        }
        return (AbstractSqmSelfRenderingFunctionDescriptor)functionDescriptor;
    }
    
    protected Expression castNumberToString(final Expression expression, final int precision, final int scale) {
        final BasicType<String> stringType = this.getStringType();
        final AbstractSqmSelfRenderingFunctionDescriptor concat = this.findSelfRenderingFunction("concat", 2);
        final CaseSearchedExpression signExpression = new CaseSearchedExpression(stringType);
        signExpression.when(new ComparisonPredicate(expression, ComparisonOperator.LESS_THAN, new QueryLiteral<Object>((Object)0, this.getIntegerType())), new QueryLiteral<Object>("-", stringType));
        signExpression.otherwise(new QueryLiteral<Object>("-", stringType));
        final int stringLength = precision + ((scale > 0) ? (scale + 1) : 0);
        return new SelfRenderingFunctionSqlAstExpression("concat", concat, List.of(signExpression, this.lpad(this.castToString(this.abs(expression)), stringLength, "0")), stringType, stringType);
    }
    
    private Expression castToString(final SqlAstNode node) {
        final BasicType<String> stringType = this.getStringType();
        return new SelfRenderingFunctionSqlAstExpression("cast", this.castFunction(), List.of(node, new CastTarget(stringType)), stringType, stringType);
    }
    
    private TableReference findTableReferenceByTableId(final String tableExpression) {
        final QuerySpec currentQuerySpec = (QuerySpec)this.getCurrentQueryPart();
        return currentQuerySpec.getFromClause().queryTableReferences(tableReference -> {
            if (tableExpression.equals(tableReference.getTableId())) {
                return tableReference;
            }
            else {
                return null;
            }
        });
    }
    
    @Override
    public void visitQueryGroup(final QueryGroup queryGroup) {
        this.renderQueryGroup(queryGroup, true);
    }
    
    protected void renderQueryGroup(final QueryGroup queryGroup, final boolean renderOrderByAndOffsetFetchClause) {
        final QueryPart queryPartForRowNumbering = this.queryPartForRowNumbering;
        final int queryPartForRowNumberingClauseDepth = this.queryPartForRowNumberingClauseDepth;
        final boolean needsSelectAliases = this.needsSelectAliases;
        try {
            String queryGroupAlias = null;
            final QueryPart currentQueryPart = this.queryPartStack.getCurrent();
            if (currentQueryPart != null && queryPartForRowNumberingClauseDepth != this.clauseStack.depth()) {
                this.queryPartForRowNumbering = null;
                this.queryPartForRowNumberingClauseDepth = -1;
                this.needsSelectAliases = (this.columnAliases != null);
            }
            final boolean needsRowNumberingWrapper = queryPartForRowNumbering == queryGroup || (this.additionalWherePredicate != null && !this.additionalWherePredicate.isEmpty());
            final boolean needsQueryGroupWrapper = currentQueryPart instanceof QueryGroup && !this.supportsSimpleQueryGrouping();
            boolean needsParenthesis;
            if (currentQueryPart instanceof QueryGroup) {
                needsParenthesis = (!needsRowNumberingWrapper && !needsQueryGroupWrapper);
            }
            else {
                needsParenthesis = (queryGroup.hasOffsetOrFetchClause() && !queryGroup.isRoot());
            }
            if (needsParenthesis) {
                this.appendSql('(');
            }
            if (needsRowNumberingWrapper) {
                this.needsSelectAliases = true;
                queryGroupAlias = "grp_" + this.queryGroupAliasCounter;
                ++this.queryGroupAliasCounter;
                this.appendSql("select ");
                this.appendSql(queryGroupAlias);
                this.appendSql(".* ");
                final SelectClause firstSelectClause = queryGroup.getFirstQuerySpec().getSelectClause();
                final List<SqlSelection> sqlSelections = firstSelectClause.getSqlSelections();
                final int sqlSelectionsSize = sqlSelections.size();
                final SelectClause syntheticSelectClause = new SelectClause(sqlSelectionsSize);
                for (int i = 0; i < sqlSelectionsSize; ++i) {
                    syntheticSelectClause.addSqlSelection(new SqlSelectionImpl(i, new ColumnReference(queryGroupAlias, "c" + i, false, (String)null, (JdbcMapping)this.getIntegerType())));
                }
                this.renderRowNumberingSelectItems(syntheticSelectClause, queryPartForRowNumbering);
                this.appendSql(" from (");
            }
            else if (needsQueryGroupWrapper) {
                this.needsSelectAliases = true;
                queryGroupAlias = "grp_" + this.queryGroupAliasCounter;
                ++this.queryGroupAliasCounter;
                this.appendSql("select ");
                this.appendSql(queryGroupAlias);
                this.appendSql(".* ");
                this.appendSql(" from (");
            }
            this.queryPartStack.push(queryGroup);
            final List<QueryPart> queryParts = queryGroup.getQueryParts();
            final String setOperatorString = " " + queryGroup.getSetOperator().sqlString();
            String separator = "";
            for (int j = 0; j < queryParts.size(); ++j) {
                this.appendSql(separator);
                queryParts.get(j).accept(this);
                separator = setOperatorString;
            }
            if (renderOrderByAndOffsetFetchClause) {
                this.visitOrderBy(queryGroup.getSortSpecifications());
                this.visitOffsetFetchClause(queryGroup);
            }
            if (queryGroupAlias != null) {
                this.appendSql(") ");
                this.appendSql(queryGroupAlias);
                if (this.additionalWherePredicate != null && !this.additionalWherePredicate.isEmpty()) {
                    this.visitWhereClause(this.additionalWherePredicate);
                }
            }
            if (needsParenthesis) {
                this.appendSql(')');
            }
        }
        finally {
            this.queryPartStack.pop();
            this.queryPartForRowNumbering = queryPartForRowNumbering;
            this.queryPartForRowNumberingClauseDepth = queryPartForRowNumberingClauseDepth;
            this.needsSelectAliases = needsSelectAliases;
        }
    }
    
    @Override
    public void visitQuerySpec(final QuerySpec querySpec) {
        final QueryPart queryPartForRowNumbering = this.queryPartForRowNumbering;
        final int queryPartForRowNumberingClauseDepth = this.queryPartForRowNumberingClauseDepth;
        final boolean needsSelectAliases = this.needsSelectAliases;
        final Predicate additionalWherePredicate = this.additionalWherePredicate;
        final ForUpdateClause forUpdate = this.forUpdate;
        try {
            this.additionalWherePredicate = null;
            this.forUpdate = null;
            final QueryPart currentQueryPart = this.queryPartStack.getCurrent();
            if (currentQueryPart != null && (queryPartForRowNumbering instanceof QueryGroup || queryPartForRowNumberingClauseDepth != this.clauseStack.depth())) {
                this.queryPartForRowNumbering = null;
                this.queryPartForRowNumberingClauseDepth = -1;
            }
            String queryGroupAlias = null;
            if (currentQueryPart instanceof QueryGroup && (querySpec.hasOffsetOrFetchClause() || querySpec.hasSortSpecifications())) {
                queryGroupAlias = "";
                if ((!this.supportsSimpleQueryGrouping() || currentQueryPart.hasOffsetOrFetchClause()) && queryPartForRowNumbering != querySpec) {
                    queryGroupAlias = " grp_" + this.queryGroupAliasCounter;
                    ++this.queryGroupAliasCounter;
                    this.appendSql("select");
                    this.appendSql(queryGroupAlias);
                    this.appendSql(".* from ");
                    this.needsSelectAliases = (this.needsSelectAliases || this.hasDuplicateSelectItems(querySpec));
                }
                else if (!this.supportsDuplicateSelectItemsInQueryGroup()) {
                    this.needsSelectAliases = (this.needsSelectAliases || this.hasDuplicateSelectItems(querySpec));
                }
            }
            this.queryPartStack.push(querySpec);
            if (queryGroupAlias != null) {
                this.appendSql('(');
            }
            this.visitSelectClause(querySpec.getSelectClause());
            this.visitFromClause(querySpec.getFromClause());
            this.visitWhereClause(querySpec.getWhereClauseRestrictions());
            this.visitGroupByClause(querySpec, this.dialect.getGroupBySelectItemReferenceStrategy());
            this.visitHavingClause(querySpec);
            this.visitOrderBy(querySpec.getSortSpecifications());
            this.visitOffsetFetchClause(querySpec);
            if (queryPartForRowNumbering == null) {
                this.visitForUpdateClause(querySpec);
            }
            if (queryGroupAlias != null) {
                this.appendSql(')');
                this.appendSql(queryGroupAlias);
            }
        }
        finally {
            this.queryPartStack.pop();
            this.queryPartForRowNumbering = queryPartForRowNumbering;
            this.queryPartForRowNumberingClauseDepth = queryPartForRowNumberingClauseDepth;
            this.needsSelectAliases = needsSelectAliases;
            this.additionalWherePredicate = additionalWherePredicate;
            if (queryPartForRowNumbering == null) {
                this.forUpdate = forUpdate;
            }
        }
    }
    
    private boolean hasDuplicateSelectItems(final QuerySpec querySpec) {
        final List<SqlSelection> sqlSelections = querySpec.getSelectClause().getSqlSelections();
        final Map<Expression, Boolean> map = new IdentityHashMap<Expression, Boolean>(sqlSelections.size());
        for (int i = 0; i < sqlSelections.size(); ++i) {
            if (map.put(sqlSelections.get(i).getExpression(), Boolean.TRUE) != null) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean supportsSimpleQueryGrouping() {
        return true;
    }
    
    protected boolean supportsDuplicateSelectItemsInQueryGroup() {
        return true;
    }
    
    protected final void visitWhereClause(final Predicate whereClauseRestrictions) {
        final Predicate additionalWherePredicate = this.additionalWherePredicate;
        if ((whereClauseRestrictions != null && !whereClauseRestrictions.isEmpty()) || additionalWherePredicate != null) {
            this.appendSql(" where ");
            this.clauseStack.push(Clause.WHERE);
            try {
                if (whereClauseRestrictions != null && !whereClauseRestrictions.isEmpty()) {
                    whereClauseRestrictions.accept(this);
                    if (additionalWherePredicate != null) {
                        this.appendSql(" and ");
                        this.additionalWherePredicate = null;
                        additionalWherePredicate.accept(this);
                    }
                }
                else if (additionalWherePredicate != null) {
                    this.additionalWherePredicate = null;
                    additionalWherePredicate.accept(this);
                }
            }
            finally {
                this.clauseStack.pop();
            }
        }
    }
    
    protected Expression resolveAliasedExpression(final Expression expression) {
        if (this.queryPartStack.getCurrent() != null) {
            return this.resolveAliasedExpression(this.queryPartStack.getCurrent().getFirstQuerySpec().getSelectClause().getSqlSelections(), expression);
        }
        assert expression instanceof SqlSelectionExpression;
        return ((SqlSelectionExpression)expression).getSelection().getExpression();
    }
    
    protected Expression resolveAliasedExpression(final List<SqlSelection> sqlSelections, final Expression expression) {
        if (expression instanceof Literal) {
            final Object literalValue = ((Literal)expression).getLiteralValue();
            if (literalValue instanceof Integer) {
                return sqlSelections.get((int)literalValue).getExpression();
            }
        }
        else {
            if (expression instanceof SqlSelectionExpression) {
                return ((SqlSelectionExpression)expression).getSelection().getExpression();
            }
            if (expression instanceof SqmPathInterpretation) {
                final Expression sqlExpression = ((SqmPathInterpretation)expression).getSqlExpression();
                if (sqlExpression instanceof SqlSelectionExpression) {
                    return ((SqlSelectionExpression)sqlExpression).getSelection().getExpression();
                }
            }
        }
        return expression;
    }
    
    protected Expression resolveExpressionToAlias(final Expression expression) {
        int index = -1;
        if (expression instanceof SqlSelectionExpression) {
            index = ((SqlSelectionExpression)expression).getSelection().getValuesArrayPosition();
        }
        else if (expression instanceof SqmPathInterpretation) {
            final Expression sqlExpression = ((SqmPathInterpretation)expression).getSqlExpression();
            if (sqlExpression instanceof SqlSelectionExpression) {
                index = ((SqlSelectionExpression)sqlExpression).getSelection().getValuesArrayPosition();
            }
        }
        if (index == -1) {
            return expression;
        }
        return new ColumnReference((String)null, "c" + index, false, (String)null, expression.getExpressionType().getSingleJdbcMapping());
    }
    
    protected final void visitGroupByClause(final QuerySpec querySpec, final SelectItemReferenceStrategy referenceStrategy) {
        final List<Expression> partitionExpressions = querySpec.getGroupByClauseExpressions();
        if (!partitionExpressions.isEmpty()) {
            try {
                this.clauseStack.push(Clause.GROUP);
                this.appendSql(" group by ");
                this.visitPartitionExpressions(partitionExpressions, referenceStrategy);
            }
            finally {
                this.clauseStack.pop();
            }
        }
    }
    
    protected final void visitPartitionByClause(final List<Expression> partitionExpressions) {
        if (!partitionExpressions.isEmpty()) {
            try {
                this.clauseStack.push(Clause.PARTITION);
                this.appendSql("partition by ");
                this.visitPartitionExpressions(partitionExpressions, SelectItemReferenceStrategy.EXPRESSION);
            }
            finally {
                this.clauseStack.pop();
            }
        }
    }
    
    protected final void visitPartitionExpressions(final List<Expression> partitionExpressions, final SelectItemReferenceStrategy referenceStrategy) {
        Function<Expression, Expression> resolveAliasExpression = null;
        boolean inlineParametersOfAliasedExpressions = false;
        switch (referenceStrategy) {
            case POSITION: {
                resolveAliasExpression = Function.identity();
                inlineParametersOfAliasedExpressions = false;
                break;
            }
            case ALIAS: {
                resolveAliasExpression = this::resolveExpressionToAlias;
                inlineParametersOfAliasedExpressions = false;
                break;
            }
            default: {
                resolveAliasExpression = this::resolveAliasedExpression;
                inlineParametersOfAliasedExpressions = true;
                break;
            }
        }
        this.visitPartitionExpressions(partitionExpressions, resolveAliasExpression, inlineParametersOfAliasedExpressions);
    }
    
    protected final void visitPartitionExpressions(final List<Expression> partitionExpressions, final Function<Expression, Expression> resolveAliasExpression, final boolean inlineParametersOfAliasedExpressions) {
        String separator = "";
        for (final Expression partitionExpression : partitionExpressions) {
            final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(partitionExpression);
            if (sqlTuple != null) {
                for (final Expression e : sqlTuple.getExpressions()) {
                    this.appendSql(separator);
                    final Expression resolved = resolveAliasExpression.apply(e);
                    if (inlineParametersOfAliasedExpressions && resolved != e) {
                        final SqlAstNodeRenderingMode original = this.parameterRenderingMode;
                        this.parameterRenderingMode = SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS;
                        this.renderPartitionItem(resolved);
                        this.parameterRenderingMode = original;
                    }
                    else {
                        this.renderPartitionItem(resolved);
                    }
                    separator = ",";
                }
            }
            else {
                this.appendSql(separator);
                final Expression resolved2 = resolveAliasExpression.apply(partitionExpression);
                if (inlineParametersOfAliasedExpressions && resolved2 != partitionExpression) {
                    final SqlAstNodeRenderingMode original2 = this.parameterRenderingMode;
                    this.parameterRenderingMode = SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS;
                    this.renderPartitionItem(resolved2);
                    this.parameterRenderingMode = original2;
                }
                else {
                    this.renderPartitionItem(resolved2);
                }
            }
            separator = ",";
        }
    }
    
    protected void renderPartitionItem(final Expression expression) {
        if (expression instanceof Literal) {
            this.appendSql("()");
        }
        else if (expression instanceof Summarization) {
            final Summarization summarization = (Summarization)expression;
            this.appendSql(summarization.getKind().sqlText());
            this.appendSql('(');
            this.renderCommaSeparated(summarization.getGroupings());
            this.appendSql(')');
        }
        else {
            expression.accept(this);
        }
    }
    
    protected final void visitHavingClause(final QuerySpec querySpec) {
        final Predicate havingClauseRestrictions = querySpec.getHavingClauseRestrictions();
        if (havingClauseRestrictions != null && !havingClauseRestrictions.isEmpty()) {
            this.appendSql(" having ");
            this.clauseStack.push(Clause.HAVING);
            try {
                havingClauseRestrictions.accept(this);
            }
            finally {
                this.clauseStack.pop();
            }
        }
    }
    
    protected void visitOrderBy(final List<SortSpecification> sortSpecifications) {
        if (this.queryPartForRowNumbering == null) {
            this.renderOrderBy(true, sortSpecifications);
        }
    }
    
    protected void renderOrderBy(final boolean addWhitespace, final List<SortSpecification> sortSpecifications) {
        if (sortSpecifications != null && !sortSpecifications.isEmpty()) {
            if (addWhitespace) {
                this.appendSql(' ');
            }
            this.appendSql("order by ");
            this.clauseStack.push(Clause.ORDER);
            try {
                String separator = "";
                for (final SortSpecification sortSpecification : sortSpecifications) {
                    this.appendSql(separator);
                    this.visitSortSpecification(sortSpecification);
                    separator = ",";
                }
            }
            finally {
                this.clauseStack.pop();
            }
        }
    }
    
    protected void emulateSelectTupleComparison(final List<SqlSelection> lhsSelections, final List<? extends SqlAstNode> rhsExpressions, final ComparisonOperator operator, final boolean indexOptimized) {
        List<? extends SqlAstNode> lhsExpressions;
        if (lhsSelections.size() == rhsExpressions.size()) {
            lhsExpressions = lhsSelections;
        }
        else if (lhsSelections.size() == 1) {
            lhsExpressions = SqlTupleContainer.getSqlTuple(lhsSelections.get(0).getExpression()).getExpressions();
        }
        else {
            final List<Expression> list = new ArrayList<Expression>(rhsExpressions.size());
            for (final SqlSelection lhsSelection : lhsSelections) {
                list.addAll(SqlTupleContainer.getSqlTuple(lhsSelection.getExpression()).getExpressions());
            }
            lhsExpressions = list;
        }
        this.emulateTupleComparison(lhsExpressions, rhsExpressions, operator, indexOptimized);
    }
    
    protected void emulateTupleComparison(final List<? extends SqlAstNode> lhsExpressions, final List<? extends SqlAstNode> rhsExpressions, final ComparisonOperator operator, final boolean indexOptimized) {
        final boolean isCurrentWhereClause = this.clauseStack.getCurrent() == Clause.WHERE;
        if (isCurrentWhereClause) {
            this.appendSql('(');
        }
        final int size = lhsExpressions.size();
        assert size == rhsExpressions.size();
        switch (operator) {
            case DISTINCT_FROM: {
                this.appendSql("not ");
            }
            case NOT_DISTINCT_FROM: {
                if (this.supportsIntersect()) {
                    this.appendSql("exists (select ");
                    this.renderCommaSeparatedSelectExpression(lhsExpressions);
                    this.appendSql(this.getFromDualForSelectOnly());
                    this.appendSql(" intersect select ");
                    this.renderCommaSeparatedSelectExpression(rhsExpressions);
                    this.appendSql(this.getFromDualForSelectOnly());
                    this.appendSql(')');
                    break;
                }
                this.appendSql("exists (select 1 from ");
                this.appendSql(this.getDual());
                this.appendSql(" d_ where (");
                String separator = "";
                for (int i = 0; i < size; ++i) {
                    this.appendSql(separator);
                    ((SqlAstNode)lhsExpressions.get(i)).accept(this);
                    this.appendSql('=');
                    ((SqlAstNode)rhsExpressions.get(i)).accept(this);
                    this.appendSql(" or ");
                    ((SqlAstNode)lhsExpressions.get(i)).accept(this);
                    this.appendSql(" is null and ");
                    ((SqlAstNode)rhsExpressions.get(i)).accept(this);
                    this.appendSql(" is null");
                    separator = ") and (";
                }
                this.appendSql("))");
                break;
            }
            case EQUAL: {
                final String operatorText = operator.sqlText();
                String separator2 = "";
                for (int j = 0; j < size; ++j) {
                    this.appendSql(separator2);
                    ((SqlAstNode)lhsExpressions.get(j)).accept(this);
                    this.appendSql(operatorText);
                    ((SqlAstNode)rhsExpressions.get(j)).accept(this);
                    separator2 = " and ";
                }
                break;
            }
            case NOT_EQUAL: {
                final String operatorText = operator.sqlText();
                String separator2 = "";
                for (int j = 0; j < size; ++j) {
                    this.appendSql(separator2);
                    ((SqlAstNode)lhsExpressions.get(j)).accept(this);
                    this.appendSql(operatorText);
                    ((SqlAstNode)rhsExpressions.get(j)).accept(this);
                    separator2 = " or ";
                }
                break;
            }
            case LESS_THAN_OR_EQUAL:
            case GREATER_THAN_OR_EQUAL:
            case LESS_THAN:
            case GREATER_THAN: {
                if (indexOptimized) {
                    ((SqlAstNode)lhsExpressions.get(0)).accept(this);
                    this.appendSql(operator.broader().sqlText());
                    ((SqlAstNode)rhsExpressions.get(0)).accept(this);
                    this.appendSql(" and not ");
                    final String negatedOperatorText = operator.negated().sqlText();
                    this.emulateTupleComparisonSimple(lhsExpressions, rhsExpressions, negatedOperatorText, negatedOperatorText, true);
                    break;
                }
                this.emulateTupleComparisonSimple(lhsExpressions, rhsExpressions, operator.sharper().sqlText(), operator.sqlText(), false);
                break;
            }
        }
        if (isCurrentWhereClause) {
            this.appendSql(')');
        }
    }
    
    protected boolean supportsIntersect() {
        return true;
    }
    
    protected boolean supportsNestedSubqueryCorrelation() {
        return true;
    }
    
    protected void renderExpressionsAsSubquery(final List<? extends Expression> expressions) {
        this.clauseStack.push(Clause.SELECT);
        try {
            this.appendSql("select ");
            this.renderCommaSeparatedSelectExpression(expressions);
            this.appendSql(this.getFromDualForSelectOnly());
        }
        finally {
            this.clauseStack.pop();
        }
    }
    
    private void emulateTupleComparisonSimple(final List<? extends SqlAstNode> lhsExpressions, final List<? extends SqlAstNode> rhsExpressions, final String operatorText, final String finalOperatorText, final boolean optimized) {
        final int size = lhsExpressions.size();
        final int lastIndex = size - 1;
        this.appendSql('(');
        String separator = "";
        int i;
        if (optimized) {
            i = 1;
        }
        else {
            ((SqlAstNode)lhsExpressions.get(0)).accept(this);
            this.appendSql(operatorText);
            ((SqlAstNode)rhsExpressions.get(0)).accept(this);
            separator = " or ";
            i = 1;
        }
        while (i < lastIndex) {
            this.appendSql(separator);
            ((SqlAstNode)lhsExpressions.get(i - 1)).accept(this);
            this.appendSql('=');
            ((SqlAstNode)rhsExpressions.get(i - 1)).accept(this);
            this.appendSql(" and (");
            ((SqlAstNode)lhsExpressions.get(i)).accept(this);
            this.appendSql(operatorText);
            ((SqlAstNode)rhsExpressions.get(i)).accept(this);
            separator = " or ";
            ++i;
        }
        this.appendSql(separator);
        ((SqlAstNode)lhsExpressions.get(lastIndex - 1)).accept(this);
        this.appendSql('=');
        ((SqlAstNode)rhsExpressions.get(lastIndex - 1)).accept(this);
        this.appendSql(" and ");
        ((SqlAstNode)lhsExpressions.get(lastIndex)).accept(this);
        this.appendSql(finalOperatorText);
        ((SqlAstNode)rhsExpressions.get(lastIndex)).accept(this);
        for (i = (optimized ? 1 : 0); i < lastIndex + 1; ++i) {
            this.appendSql(')');
        }
    }
    
    protected void renderSelectSimpleComparison(final List<SqlSelection> lhsExpressions, final Expression expression, final ComparisonOperator operator) {
        this.renderComparison(lhsExpressions.get(0).getExpression(), operator, expression);
    }
    
    protected void renderSelectTupleComparison(final List<SqlSelection> lhsExpressions, final SqlTuple tuple, final ComparisonOperator operator) {
        this.renderTupleComparisonStandard(lhsExpressions, tuple, operator);
    }
    
    protected void renderTupleComparisonStandard(final List<SqlSelection> lhsExpressions, final SqlTuple tuple, final ComparisonOperator operator) {
        this.appendSql('(');
        String separator = "";
        for (final SqlSelection lhsExpression : lhsExpressions) {
            this.appendSql(separator);
            lhsExpression.getExpression().accept(this);
            separator = ",";
        }
        this.appendSql(')');
        this.appendSql(operator.sqlText());
        tuple.accept(this);
    }
    
    protected void renderComparison(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        this.renderComparisonStandard(lhs, operator, rhs);
    }
    
    protected void renderComparisonStandard(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        lhs.accept(this);
        this.appendSql(operator.sqlText());
        rhs.accept(this);
    }
    
    protected void renderComparisonDistinctOperator(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        boolean notWrapper = false;
        String operatorText = null;
        switch (operator) {
            case DISTINCT_FROM: {
                notWrapper = true;
                operatorText = "<=>";
                break;
            }
            case NOT_DISTINCT_FROM: {
                notWrapper = false;
                operatorText = "<=>";
                break;
            }
            default: {
                notWrapper = false;
                operatorText = operator.sqlText();
                break;
            }
        }
        if (notWrapper) {
            this.appendSql("not(");
        }
        lhs.accept(this);
        this.appendSql(operatorText);
        rhs.accept(this);
        if (notWrapper) {
            this.appendSql(')');
        }
    }
    
    protected void renderComparisonEmulateDecode(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        this.renderComparisonEmulateDecode(lhs, operator, rhs, SqlAstNodeRenderingMode.DEFAULT);
    }
    
    protected void renderComparisonEmulateDecode(final Expression lhs, final ComparisonOperator operator, final Expression rhs, final SqlAstNodeRenderingMode firstArgRenderingMode) {
        switch (operator) {
            case DISTINCT_FROM: {
                this.appendSql("decode(");
                this.render(lhs, firstArgRenderingMode);
                this.appendSql(',');
                rhs.accept(this);
                this.appendSql(",0,1)=1");
                break;
            }
            case NOT_DISTINCT_FROM: {
                this.appendSql("decode(");
                this.render(lhs, firstArgRenderingMode);
                this.appendSql(',');
                rhs.accept(this);
                this.appendSql(",0,1)=0");
                break;
            }
            default: {
                lhs.accept(this);
                this.appendSql(operator.sqlText());
                rhs.accept(this);
                break;
            }
        }
    }
    
    protected void renderComparisonEmulateCase(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        switch (operator) {
            case DISTINCT_FROM: {
                this.appendSql("case when ");
                lhs.accept(this);
                this.appendSql('=');
                rhs.accept(this);
                this.appendSql(" or ");
                lhs.accept(this);
                this.appendSql(" is null and ");
                rhs.accept(this);
                this.appendSql(" is null then 0 else 1 end=1");
                break;
            }
            case NOT_DISTINCT_FROM: {
                this.appendSql("case when ");
                lhs.accept(this);
                this.appendSql('=');
                rhs.accept(this);
                this.appendSql(" or ");
                lhs.accept(this);
                this.appendSql(" is null and ");
                rhs.accept(this);
                this.appendSql(" is null then 0 else 1 end=0");
                break;
            }
            default: {
                lhs.accept(this);
                this.appendSql(operator.sqlText());
                rhs.accept(this);
                break;
            }
        }
    }
    
    protected void renderComparisonEmulateIntersect(final Expression lhs, final ComparisonOperator operator, final Expression rhs) {
        switch (operator) {
            case DISTINCT_FROM: {
                this.appendSql("not ");
            }
            case NOT_DISTINCT_FROM: {
                this.appendSql("exists (select ");
                this.clauseStack.push(Clause.SELECT);
                this.visitSqlSelectExpression(lhs);
                this.appendSql(this.getFromDualForSelectOnly());
                this.appendSql(" intersect select ");
                this.visitSqlSelectExpression(rhs);
                this.appendSql(this.getFromDualForSelectOnly());
                this.clauseStack.pop();
                this.appendSql(')');
                return;
            }
            default: {
                lhs.accept(this);
                this.appendSql(operator.sqlText());
                rhs.accept(this);
            }
        }
    }
    
    @Override
    public void visitSortSpecification(final SortSpecification sortSpecification) {
        final Expression sortExpression = sortSpecification.getSortExpression();
        final NullPrecedence nullPrecedence = sortSpecification.getNullPrecedence();
        final SortDirection sortOrder = sortSpecification.getSortOrder();
        final boolean ignoreCase = sortSpecification.isIgnoreCase();
        final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(sortExpression);
        if (sqlTuple != null) {
            String separator = "";
            for (final Expression expression : sqlTuple.getExpressions()) {
                this.appendSql(separator);
                this.visitSortSpecification(expression, sortOrder, nullPrecedence, ignoreCase);
                separator = ",";
            }
        }
        else {
            this.visitSortSpecification(sortExpression, sortOrder, nullPrecedence, ignoreCase);
        }
    }
    
    protected void visitSortSpecification(final Expression sortExpression, final SortDirection sortOrder, NullPrecedence nullPrecedence, final boolean ignoreCase) {
        if (nullPrecedence == null || nullPrecedence == NullPrecedence.NONE) {
            nullPrecedence = this.sessionFactory.getSessionFactoryOptions().getDefaultNullPrecedence();
        }
        final boolean renderNullPrecedence = nullPrecedence != null && !nullPrecedence.isDefaultOrdering(sortOrder, this.dialect.getNullOrdering());
        final boolean supportsNullPrecedence = renderNullPrecedence && this.supportsNullPrecedence();
        if (renderNullPrecedence && !supportsNullPrecedence) {
            this.emulateSortSpecificationNullPrecedence(sortExpression, nullPrecedence);
        }
        this.renderSortExpression(sortExpression, ignoreCase);
        if (sortOrder == SortDirection.DESCENDING) {
            this.appendSql(" desc");
        }
        else if (sortOrder == SortDirection.ASCENDING && renderNullPrecedence && supportsNullPrecedence) {
            this.appendSql(" asc");
        }
        if (renderNullPrecedence && supportsNullPrecedence) {
            this.appendSql(" nulls ");
            this.appendSql((nullPrecedence == NullPrecedence.LAST) ? "last" : "first");
        }
    }
    
    protected void renderSortExpression(final Expression sortExpression, final boolean ignoreCase) {
        if (ignoreCase) {
            this.appendSql(this.dialect.getLowercaseFunction());
            this.appendSql('(');
        }
        if (this.inOverOrWithinGroupClause() || ignoreCase) {
            this.resolveAliasedExpression(sortExpression).accept(this);
        }
        else {
            sortExpression.accept(this);
        }
        if (ignoreCase) {
            this.appendSql(')');
        }
    }
    
    protected boolean supportsNullPrecedence() {
        return this.dialect.supportsNullPrecedence();
    }
    
    protected void emulateSortSpecificationNullPrecedence(final Expression sortExpression, final NullPrecedence nullPrecedence) {
        this.appendSql("case when (");
        this.resolveAliasedExpression(sortExpression).accept(this);
        this.appendSql(") is null then ");
        if (nullPrecedence == NullPrecedence.FIRST) {
            this.appendSql("0 else 1");
        }
        else {
            this.appendSql("1 else 0");
        }
        this.appendSql(" end");
        this.appendSql(',');
    }
    
    @Override
    public void visitOffsetFetchClause(final QueryPart queryPart) {
        if (!this.isRowNumberingCurrentQueryPart()) {
            this.renderOffsetFetchClause(queryPart, true);
        }
    }
    
    protected void renderOffsetFetchClause(final QueryPart queryPart, final boolean renderOffsetRowsKeyword) {
        if (queryPart.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderOffsetFetchClause(this.getOffsetParameter(), this.getLimitParameter(), FetchClauseType.ROWS_ONLY, renderOffsetRowsKeyword);
        }
        else {
            this.renderOffsetFetchClause(queryPart.getOffsetClauseExpression(), queryPart.getFetchClauseExpression(), queryPart.getFetchClauseType(), renderOffsetRowsKeyword);
        }
    }
    
    protected void renderOffsetFetchClause(final Expression offsetExpression, final Expression fetchExpression, final FetchClauseType fetchClauseType, final boolean renderOffsetRowsKeyword) {
        if (offsetExpression != null) {
            this.renderOffset(offsetExpression, renderOffsetRowsKeyword);
        }
        if (fetchExpression != null) {
            this.renderFetch(fetchExpression, null, fetchClauseType);
        }
    }
    
    protected void renderOffset(final Expression offsetExpression, final boolean renderOffsetRowsKeyword) {
        this.appendSql(" offset ");
        this.clauseStack.push(Clause.OFFSET);
        try {
            this.renderOffsetExpression(offsetExpression);
        }
        finally {
            this.clauseStack.pop();
        }
        if (renderOffsetRowsKeyword) {
            this.appendSql(" rows");
        }
    }
    
    protected void renderFetch(final Expression fetchExpression, final Expression offsetExpressionToAdd, final FetchClauseType fetchClauseType) {
        this.appendSql(" fetch first ");
        this.clauseStack.push(Clause.FETCH);
        try {
            if (offsetExpressionToAdd == null) {
                this.renderFetchExpression(fetchExpression);
            }
            else {
                this.renderFetchPlusOffsetExpression(fetchExpression, offsetExpressionToAdd, 0);
            }
        }
        finally {
            this.clauseStack.pop();
        }
        switch (fetchClauseType) {
            case ROWS_ONLY: {
                this.appendSql(" rows only");
                break;
            }
            case ROWS_WITH_TIES: {
                this.appendSql(" rows with ties");
                break;
            }
            case PERCENT_ONLY: {
                this.appendSql(" percent rows only");
                break;
            }
            case PERCENT_WITH_TIES: {
                this.appendSql(" percent rows with ties");
                break;
            }
        }
    }
    
    protected void renderOffsetExpression(final Expression offsetExpression) {
        offsetExpression.accept(this);
    }
    
    protected void renderFetchExpression(final Expression fetchExpression) {
        fetchExpression.accept(this);
    }
    
    protected void renderTopClause(final QuerySpec querySpec, final boolean addOffset, final boolean needsParenthesis) {
        if (querySpec.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderTopClause(this.getOffsetParameter(), this.getLimitParameter(), FetchClauseType.ROWS_ONLY, addOffset, needsParenthesis);
        }
        else {
            this.renderTopClause(querySpec.getOffsetClauseExpression(), querySpec.getFetchClauseExpression(), querySpec.getFetchClauseType(), addOffset, needsParenthesis);
        }
    }
    
    protected void renderTopClause(final Expression offsetExpression, final Expression fetchExpression, final FetchClauseType fetchClauseType, final boolean addOffset, final boolean needsParenthesis) {
        if (fetchExpression != null) {
            this.appendSql("top ");
            if (needsParenthesis) {
                this.appendSql('(');
            }
            final Stack<Clause> clauseStack = this.getClauseStack();
            clauseStack.push(Clause.FETCH);
            try {
                if (addOffset && offsetExpression != null) {
                    this.renderFetchPlusOffsetExpression(fetchExpression, offsetExpression, 0);
                }
                else {
                    this.renderFetchExpression(fetchExpression);
                }
            }
            finally {
                clauseStack.pop();
            }
            if (needsParenthesis) {
                this.appendSql(')');
            }
            this.appendSql(' ');
            switch (fetchClauseType) {
                case ROWS_WITH_TIES: {
                    this.appendSql("with ties ");
                    break;
                }
                case PERCENT_ONLY: {
                    this.appendSql("percent ");
                    break;
                }
                case PERCENT_WITH_TIES: {
                    this.appendSql("percent with ties ");
                    break;
                }
            }
        }
    }
    
    protected void renderTopStartAtClause(final QuerySpec querySpec) {
        if (querySpec.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderTopStartAtClause(this.getOffsetParameter(), this.getLimitParameter(), FetchClauseType.ROWS_ONLY);
        }
        else {
            this.renderTopStartAtClause(querySpec.getOffsetClauseExpression(), querySpec.getFetchClauseExpression(), querySpec.getFetchClauseType());
        }
    }
    
    protected void renderTopStartAtClause(final Expression offsetExpression, final Expression fetchExpression, final FetchClauseType fetchClauseType) {
        if (fetchExpression != null) {
            this.appendSql("top ");
            final Stack<Clause> clauseStack = this.getClauseStack();
            clauseStack.push(Clause.FETCH);
            try {
                this.renderFetchExpression(fetchExpression);
            }
            finally {
                clauseStack.pop();
            }
            if (offsetExpression != null) {
                clauseStack.push(Clause.OFFSET);
                try {
                    this.appendSql(" start at ");
                    this.renderOffsetExpression(offsetExpression);
                }
                finally {
                    clauseStack.pop();
                }
            }
            this.appendSql(' ');
            switch (fetchClauseType) {
                case ROWS_WITH_TIES: {
                    this.appendSql("with ties ");
                    break;
                }
                case PERCENT_ONLY: {
                    this.appendSql("percent ");
                    break;
                }
                case PERCENT_WITH_TIES: {
                    this.appendSql("percent with ties ");
                    break;
                }
            }
        }
    }
    
    protected void renderRowsToClause(final QuerySpec querySpec) {
        if (querySpec.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderRowsToClause(this.getOffsetParameter(), this.getLimitParameter());
        }
        else {
            this.assertRowsOnlyFetchClauseType(querySpec);
            this.renderRowsToClause(querySpec.getOffsetClauseExpression(), querySpec.getFetchClauseExpression());
        }
    }
    
    protected void renderRowsToClause(final Expression offsetClauseExpression, final Expression fetchClauseExpression) {
        if (fetchClauseExpression != null) {
            this.appendSql("rows ");
            final Stack<Clause> clauseStack = this.getClauseStack();
            clauseStack.push(Clause.FETCH);
            try {
                this.renderFetchExpression(fetchClauseExpression);
            }
            finally {
                clauseStack.pop();
            }
            if (offsetClauseExpression != null) {
                clauseStack.push(Clause.OFFSET);
                try {
                    this.appendSql(" to ");
                    this.renderFetchPlusOffsetExpression(fetchClauseExpression, offsetClauseExpression, 1);
                }
                finally {
                    clauseStack.pop();
                }
            }
            this.appendSql(' ');
        }
    }
    
    protected void renderFetchPlusOffsetExpression(final Expression fetchClauseExpression, final Expression offsetClauseExpression, final int offset) {
        this.renderFetchExpression(fetchClauseExpression);
        this.appendSql('+');
        this.renderOffsetExpression(offsetClauseExpression);
        if (offset != 0) {
            this.appendSql('+');
            this.appendSql(offset);
        }
    }
    
    protected void renderFetchPlusOffsetExpressionAsLiteral(final Expression fetchClauseExpression, final Expression offsetClauseExpression, final int offset) {
        final Number offsetCount = this.interpretExpression(offsetClauseExpression, this.jdbcParameterBindings);
        final Number fetchCount = this.interpretExpression(fetchClauseExpression, this.jdbcParameterBindings);
        this.appendSql(fetchCount.intValue() + offsetCount.intValue() + offset);
    }
    
    protected void renderFetchPlusOffsetExpressionAsSingleParameter(final Expression fetchClauseExpression, final Expression offsetClauseExpression, final int offset) {
        if (fetchClauseExpression instanceof Literal) {
            final Number fetchCount = (Number)((Literal)fetchClauseExpression).getLiteralValue();
            if (offsetClauseExpression instanceof Literal) {
                final Number offsetCount = (Number)((Literal)offsetClauseExpression).getLiteralValue();
                this.appendSql(fetchCount.intValue() + offsetCount.intValue() + offset);
            }
            else {
                this.appendSql('?');
                final JdbcParameter offsetParameter = (JdbcParameter)offsetClauseExpression;
                final int offsetValue = offset + fetchCount.intValue();
                this.jdbcParameters.addParameter(offsetParameter);
                this.parameterBinders.add((statement, startPosition, jdbcParameterBindings, executionContext) -> {
                    final JdbcParameterBinding binding = jdbcParameterBindings.getBinding(offsetParameter);
                    if (binding == null) {
                        throw new ExecutionException("JDBC parameter value not bound - " + offsetParameter);
                    }
                    else {
                        final Number bindValue = (Number)binding.getBindValue();
                        offsetParameter.getExpressionType().getSingleJdbcMapping().getJdbcValueBinder().bind(statement, bindValue.intValue() + offsetValue, startPosition, executionContext.getSession());
                    }
                });
            }
        }
        else {
            this.appendSql('?');
            final JdbcParameter offsetParameter2 = (JdbcParameter)offsetClauseExpression;
            final JdbcParameter fetchParameter = (JdbcParameter)fetchClauseExpression;
            final OffsetReceivingParameterBinder fetchBinder = new OffsetReceivingParameterBinder(offsetParameter2, fetchParameter, offset);
            if (!(offsetParameter2 instanceof OffsetJdbcParameter)) {
                this.jdbcParameters.addParameter(offsetParameter2);
                final JdbcParameter offsetParameter;
                this.parameterBinders.add((statement, startPosition, jdbcParameterBindings, executionContext) -> {
                    final JdbcParameterBinding binding2 = jdbcParameterBindings.getBinding(offsetParameter);
                    if (binding2 == null) {
                        throw new ExecutionException("JDBC parameter value not bound - " + offsetParameter);
                    }
                    else {
                        fetchBinder.dynamicOffset = (Number)binding2.getBindValue();
                        return;
                    }
                });
            }
            this.jdbcParameters.addParameter(fetchParameter);
            this.parameterBinders.add(fetchBinder);
        }
    }
    
    protected void renderFirstSkipClause(final QuerySpec querySpec) {
        if (querySpec.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderFirstSkipClause(this.getOffsetParameter(), this.getLimitParameter());
        }
        else {
            this.assertRowsOnlyFetchClauseType(querySpec);
            this.renderFirstSkipClause(querySpec.getOffsetClauseExpression(), querySpec.getFetchClauseExpression());
        }
    }
    
    protected void renderFirstSkipClause(final Expression offsetExpression, final Expression fetchExpression) {
        final Stack<Clause> clauseStack = this.getClauseStack();
        if (fetchExpression != null) {
            this.appendSql("first ");
            clauseStack.push(Clause.FETCH);
            try {
                this.renderFetchExpression(fetchExpression);
            }
            finally {
                clauseStack.pop();
            }
            this.appendSql(' ');
        }
        if (offsetExpression != null) {
            this.appendSql("skip ");
            clauseStack.push(Clause.OFFSET);
            try {
                this.renderOffsetExpression(offsetExpression);
            }
            finally {
                clauseStack.pop();
            }
            this.appendSql(' ');
        }
    }
    
    protected void renderSkipFirstClause(final QuerySpec querySpec) {
        if (querySpec.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderSkipFirstClause(this.getOffsetParameter(), this.getLimitParameter());
        }
        else {
            this.assertRowsOnlyFetchClauseType(querySpec);
            this.renderSkipFirstClause(querySpec.getOffsetClauseExpression(), querySpec.getFetchClauseExpression());
        }
    }
    
    protected void renderSkipFirstClause(final Expression offsetExpression, final Expression fetchExpression) {
        final Stack<Clause> clauseStack = this.getClauseStack();
        if (offsetExpression != null) {
            this.appendSql("skip ");
            clauseStack.push(Clause.OFFSET);
            try {
                this.renderOffsetExpression(offsetExpression);
            }
            finally {
                clauseStack.pop();
            }
            this.appendSql(' ');
        }
        if (fetchExpression != null) {
            this.appendSql("first ");
            clauseStack.push(Clause.FETCH);
            try {
                this.renderFetchExpression(fetchExpression);
            }
            finally {
                clauseStack.pop();
            }
            this.appendSql(' ');
        }
    }
    
    protected void renderFirstClause(final QuerySpec querySpec) {
        if (querySpec.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderFirstClause(this.getOffsetParameter(), this.getLimitParameter());
        }
        else {
            this.assertRowsOnlyFetchClauseType(querySpec);
            this.renderFirstClause(querySpec.getOffsetClauseExpression(), querySpec.getFetchClauseExpression());
        }
    }
    
    protected void renderFirstClause(final Expression offsetExpression, final Expression fetchExpression) {
        final Stack<Clause> clauseStack = this.getClauseStack();
        if (fetchExpression != null) {
            this.appendSql("first ");
            clauseStack.push(Clause.FETCH);
            try {
                this.renderFetchPlusOffsetExpression(fetchExpression, offsetExpression, 0);
            }
            finally {
                clauseStack.pop();
            }
            this.appendSql(' ');
        }
    }
    
    protected void renderCombinedLimitClause(final QueryPart queryPart) {
        if (queryPart.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderCombinedLimitClause(this.getOffsetParameter(), this.getLimitParameter());
        }
        else {
            this.assertRowsOnlyFetchClauseType(queryPart);
            this.renderCombinedLimitClause(queryPart.getOffsetClauseExpression(), queryPart.getFetchClauseExpression());
        }
    }
    
    protected void renderCombinedLimitClause(final Expression offsetExpression, final Expression fetchExpression) {
        if (offsetExpression != null) {
            final Stack<Clause> clauseStack = this.getClauseStack();
            this.appendSql(" limit ");
            clauseStack.push(Clause.OFFSET);
            try {
                this.renderOffsetExpression(offsetExpression);
            }
            finally {
                clauseStack.pop();
            }
            this.appendSql(',');
            if (fetchExpression != null) {
                clauseStack.push(Clause.FETCH);
                try {
                    this.renderFetchExpression(fetchExpression);
                }
                finally {
                    clauseStack.pop();
                }
            }
            else {
                this.appendSql(Integer.MAX_VALUE);
            }
        }
        else if (fetchExpression != null) {
            final Stack<Clause> clauseStack = this.getClauseStack();
            this.appendSql(" limit ");
            clauseStack.push(Clause.FETCH);
            try {
                this.renderFetchExpression(fetchExpression);
            }
            finally {
                clauseStack.pop();
            }
        }
    }
    
    protected void renderLimitOffsetClause(final QueryPart queryPart) {
        if (queryPart.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.renderLimitOffsetClause(this.getOffsetParameter(), this.getLimitParameter());
        }
        else {
            this.assertRowsOnlyFetchClauseType(queryPart);
            this.renderLimitOffsetClause(queryPart.getOffsetClauseExpression(), queryPart.getFetchClauseExpression());
        }
    }
    
    protected void renderLimitOffsetClause(final Expression offsetExpression, final Expression fetchExpression) {
        if (fetchExpression != null) {
            this.appendSql(" limit ");
            this.clauseStack.push(Clause.FETCH);
            try {
                this.renderFetchExpression(fetchExpression);
            }
            finally {
                this.clauseStack.pop();
            }
        }
        else if (offsetExpression != null) {
            this.appendSql(" limit ");
            this.appendSql(Integer.MAX_VALUE);
        }
        if (offsetExpression != null) {
            final Stack<Clause> clauseStack = this.getClauseStack();
            this.appendSql(" offset ");
            clauseStack.push(Clause.OFFSET);
            try {
                this.renderOffsetExpression(offsetExpression);
            }
            finally {
                clauseStack.pop();
            }
        }
    }
    
    protected void assertRowsOnlyFetchClauseType(final QueryPart queryPart) {
        if (!queryPart.isRoot() || !this.hasLimit()) {
            final FetchClauseType fetchClauseType = queryPart.getFetchClauseType();
            if (fetchClauseType != null && fetchClauseType != FetchClauseType.ROWS_ONLY) {
                throw new IllegalArgumentException("Can't emulate fetch clause type: " + fetchClauseType);
            }
        }
    }
    
    protected QueryPart getQueryPartForRowNumbering() {
        return this.queryPartForRowNumbering;
    }
    
    protected boolean isRowNumberingCurrentQueryPart() {
        return this.queryPartForRowNumbering != null;
    }
    
    protected void emulateFetchOffsetWithWindowFunctions(final QueryPart queryPart, final boolean emulateFetchClause) {
        if (queryPart.isRoot() && this.hasLimit()) {
            this.prepareLimitOffsetParameters();
            this.emulateFetchOffsetWithWindowFunctions(queryPart, this.getOffsetParameter(), this.getLimitParameter(), FetchClauseType.ROWS_ONLY, emulateFetchClause);
        }
        else {
            this.emulateFetchOffsetWithWindowFunctions(queryPart, queryPart.getOffsetClauseExpression(), queryPart.getFetchClauseExpression(), queryPart.getFetchClauseType(), emulateFetchClause);
        }
    }
    
    protected void emulateFetchOffsetWithWindowFunctions(final QueryPart queryPart, final Expression offsetExpression, final Expression fetchExpression, final FetchClauseType fetchClauseType, final boolean emulateFetchClause) {
        final QueryPart queryPartForRowNumbering = this.queryPartForRowNumbering;
        final int queryPartForRowNumberingClauseDepth = this.queryPartForRowNumberingClauseDepth;
        final boolean needsSelectAliases = this.needsSelectAliases;
        try {
            this.queryPartForRowNumbering = queryPart;
            this.queryPartForRowNumberingClauseDepth = this.clauseStack.depth();
            this.needsSelectAliases = true;
            final String alias = "r_" + this.queryPartForRowNumberingAliasCounter;
            ++this.queryPartForRowNumberingAliasCounter;
            final boolean needsParenthesis = queryPart instanceof QueryGroup && queryPart.hasOffsetOrFetchClause() && !queryPart.isRoot();
            if (needsParenthesis) {
                this.appendSql('(');
            }
            this.appendSql("select ");
            if (this.getClauseStack().isEmpty() && !(this.getStatement() instanceof InsertSelectStatement) && !(this.getCurrentQueryPart() instanceof QueryGroup)) {
                this.appendSql('*');
            }
            else if (this.columnAliases != null) {
                String separator = "";
                for (final String columnAlias : this.columnAliases) {
                    this.appendSql(separator);
                    this.appendSql(alias);
                    this.appendSql('.');
                    this.appendSql(columnAlias);
                    separator = ",";
                }
            }
            else {
                int size = 0;
                for (final SqlSelection sqlSelection : queryPart.getFirstQuerySpec().getSelectClause().getSqlSelections()) {
                    size += sqlSelection.getExpressionType().getJdbcTypeCount();
                }
                String separator2 = "";
                for (int i = 0; i < size; ++i) {
                    this.appendSql(separator2);
                    this.appendSql(alias);
                    this.appendSql(".c");
                    this.appendSql(i);
                    separator2 = ",";
                }
            }
            this.appendSql(" from ");
            this.emulateFetchOffsetWithWindowFunctionsVisitQueryPart(queryPart);
            this.appendSql(' ');
            this.appendSql(alias);
            this.appendSql(" where ");
            final Stack<Clause> clauseStack = this.getClauseStack();
            clauseStack.push(Clause.WHERE);
            try {
                if (emulateFetchClause && fetchExpression != null) {
                    switch (fetchClauseType) {
                        case PERCENT_ONLY: {
                            this.appendSql(alias);
                            this.appendSql(".rn<=");
                            if (offsetExpression != null) {
                                offsetExpression.accept(this);
                                this.appendSql('+');
                            }
                            this.appendSql("ceil(");
                            this.appendSql(alias);
                            this.appendSql(".cnt*");
                            fetchExpression.accept(this);
                            this.appendSql("/100)");
                            break;
                        }
                        case ROWS_ONLY: {
                            this.appendSql(alias);
                            this.appendSql(".rn<=");
                            if (offsetExpression != null) {
                                offsetExpression.accept(this);
                                this.appendSql('+');
                            }
                            fetchExpression.accept(this);
                            break;
                        }
                        case PERCENT_WITH_TIES: {
                            this.appendSql(alias);
                            this.appendSql(".rnk<=");
                            if (offsetExpression != null) {
                                offsetExpression.accept(this);
                                this.appendSql('+');
                            }
                            this.appendSql("ceil(");
                            this.appendSql(alias);
                            this.appendSql(".cnt*");
                            fetchExpression.accept(this);
                            this.appendSql("/100)");
                            break;
                        }
                        case ROWS_WITH_TIES: {
                            this.appendSql(alias);
                            this.appendSql(".rnk<=");
                            if (offsetExpression != null) {
                                offsetExpression.accept(this);
                                this.appendSql('+');
                            }
                            fetchExpression.accept(this);
                            break;
                        }
                    }
                }
                if (offsetExpression == null) {
                    final Predicate additionalWherePredicate = this.additionalWherePredicate;
                    if (additionalWherePredicate != null && !additionalWherePredicate.isEmpty()) {
                        this.additionalWherePredicate = null;
                        this.appendSql(" and ");
                        additionalWherePredicate.accept(this);
                    }
                    if (queryPart.isRoot()) {
                        switch (fetchClauseType) {
                            case ROWS_ONLY:
                            case PERCENT_ONLY: {
                                this.appendSql(" order by ");
                                this.appendSql(alias);
                                this.appendSql(".rn");
                                break;
                            }
                            case ROWS_WITH_TIES:
                            case PERCENT_WITH_TIES: {
                                this.appendSql(" order by ");
                                this.appendSql(alias);
                                this.appendSql(".rnk");
                                break;
                            }
                        }
                    }
                }
                else {
                    if (emulateFetchClause && fetchExpression != null) {
                        this.appendSql(" and ");
                    }
                    this.appendSql(alias);
                    this.appendSql(".rn>");
                    offsetExpression.accept(this);
                    final Predicate additionalWherePredicate = this.additionalWherePredicate;
                    if (additionalWherePredicate != null && !additionalWherePredicate.isEmpty()) {
                        this.additionalWherePredicate = null;
                        this.appendSql(" and ");
                        additionalWherePredicate.accept(this);
                    }
                    if (queryPart.isRoot()) {
                        this.appendSql(" order by ");
                        this.appendSql(alias);
                        this.appendSql(".rn");
                    }
                }
                if (queryPart instanceof QuerySpec) {
                    this.visitForUpdateClause((QuerySpec)queryPart);
                }
            }
            finally {
                clauseStack.pop();
            }
            if (needsParenthesis) {
                this.appendSql(')');
            }
        }
        finally {
            this.queryPartForRowNumbering = queryPartForRowNumbering;
            this.queryPartForRowNumberingClauseDepth = queryPartForRowNumberingClauseDepth;
            this.needsSelectAliases = needsSelectAliases;
        }
    }
    
    protected void emulateFetchOffsetWithWindowFunctionsVisitQueryPart(final QueryPart queryPart) {
        this.appendSql('(');
        queryPart.accept(this);
        this.appendSql(')');
    }
    
    protected final void withRowNumbering(final QueryPart queryPart, final boolean needsSelectAliases, final Runnable r) {
        final QueryPart queryPartForRowNumbering = this.queryPartForRowNumbering;
        final int queryPartForRowNumberingClauseDepth = this.queryPartForRowNumberingClauseDepth;
        final boolean originalNeedsSelectAliases = this.needsSelectAliases;
        try {
            this.queryPartForRowNumbering = queryPart;
            this.queryPartForRowNumberingClauseDepth = this.clauseStack.depth();
            this.needsSelectAliases = needsSelectAliases;
            r.run();
        }
        finally {
            this.queryPartForRowNumbering = queryPartForRowNumbering;
            this.queryPartForRowNumberingClauseDepth = queryPartForRowNumberingClauseDepth;
            this.needsSelectAliases = originalNeedsSelectAliases;
        }
    }
    
    @Override
    public void visitSelectClause(final SelectClause selectClause) {
        this.clauseStack.push(Clause.SELECT);
        try {
            this.appendSql("select ");
            if (selectClause.isDistinct()) {
                this.appendSql("distinct ");
            }
            this.visitSqlSelections(selectClause);
            this.renderVirtualSelections(selectClause);
        }
        finally {
            this.clauseStack.pop();
        }
    }
    
    protected void visitSqlSelections(final SelectClause selectClause) {
        final List<SqlSelection> sqlSelections = selectClause.getSqlSelections();
        final int size = sqlSelections.size();
        final SelectItemReferenceStrategy referenceStrategy = this.dialect.getGroupBySelectItemReferenceStrategy();
        BitSet selectItemsToInline;
        if (referenceStrategy == SelectItemReferenceStrategy.EXPRESSION) {
            selectItemsToInline = this.getSelectItemsToInline();
        }
        else {
            selectItemsToInline = null;
        }
        final SqlAstNodeRenderingMode original = this.parameterRenderingMode;
        SqlAstNodeRenderingMode defaultRenderingMode;
        if (this.getStatement() instanceof InsertSelectStatement && this.clauseStack.depth() == 1 && this.queryPartStack.depth() == 1) {
            defaultRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
        }
        else {
            defaultRenderingMode = SqlAstNodeRenderingMode.NO_PLAIN_PARAMETER;
        }
        if (this.needsSelectAliases || (referenceStrategy == SelectItemReferenceStrategy.ALIAS && this.hasSelectAliasInGroupByClause())) {
            String separator = "";
            int offset = 0;
            for (int i = 0; i < size; ++i) {
                final SqlSelection sqlSelection = sqlSelections.get(i);
                if (!sqlSelection.isVirtual()) {
                    if (selectItemsToInline != null && selectItemsToInline.get(i)) {
                        this.parameterRenderingMode = SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS;
                    }
                    else {
                        this.parameterRenderingMode = defaultRenderingMode;
                    }
                    final Expression expression = sqlSelection.getExpression();
                    final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(expression);
                    if (sqlTuple != null) {
                        final List<? extends Expression> expressions = sqlTuple.getExpressions();
                        for (final Expression e : expressions) {
                            this.appendSql(separator);
                            this.renderSelectExpression(e);
                            this.appendSql(' ');
                            if (this.columnAliases == null) {
                                this.appendSql('c');
                                this.appendSql(offset);
                            }
                            else {
                                this.appendSql(this.columnAliases.get(offset));
                            }
                            ++offset;
                            separator = ",";
                        }
                    }
                    else {
                        this.appendSql(separator);
                        this.renderSelectExpression(expression);
                        this.appendSql(' ');
                        if (this.columnAliases == null) {
                            this.appendSql('c');
                            this.appendSql(offset);
                        }
                        else {
                            this.appendSql(this.columnAliases.get(offset));
                        }
                        ++offset;
                        separator = ",";
                    }
                    this.parameterRenderingMode = original;
                }
            }
            if (this.queryPartForRowNumbering != null) {
                this.renderRowNumberingSelectItems(selectClause, this.queryPartForRowNumbering);
            }
        }
        else {
            assert this.columnAliases == null;
            String separator = "";
            for (int j = 0; j < size; ++j) {
                final SqlSelection sqlSelection2 = sqlSelections.get(j);
                if (!sqlSelection2.isVirtual()) {
                    this.appendSql(separator);
                    if (selectItemsToInline != null && selectItemsToInline.get(j)) {
                        this.parameterRenderingMode = SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS;
                    }
                    else {
                        this.parameterRenderingMode = defaultRenderingMode;
                    }
                    this.visitSqlSelection(sqlSelection2);
                    this.parameterRenderingMode = original;
                    separator = ",";
                }
            }
        }
    }
    
    protected void renderVirtualSelections(final SelectClause selectClause) {
        this.renderRecursiveCteVirtualSelections(selectClause);
    }
    
    private BitSet getSelectItemsToInline() {
        final QuerySpec querySpec = this.getQueryPartStack().getCurrent();
        final List<SqlSelection> sqlSelections = querySpec.getSelectClause().getSqlSelections();
        final BitSet bitSet = new BitSet(sqlSelections.size());
        for (final Expression groupByClauseExpression : querySpec.getGroupByClauseExpressions()) {
            final SqlSelectionExpression selectItemReference = this.getSelectItemReference(groupByClauseExpression);
            if (selectItemReference != null) {
                bitSet.set(sqlSelections.indexOf(selectItemReference.getSelection()));
            }
        }
        return bitSet;
    }
    
    private boolean hasSelectAliasInGroupByClause() {
        final QuerySpec querySpec = this.getQueryPartStack().getCurrent();
        for (final Expression groupByClauseExpression : querySpec.getGroupByClauseExpressions()) {
            if (this.getSelectItemReference(groupByClauseExpression) != null) {
                return true;
            }
        }
        return false;
    }
    
    protected final SqlSelectionExpression getSelectItemReference(final Expression expression) {
        final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(expression);
        if (sqlTuple != null) {
            for (final Expression e : sqlTuple.getExpressions()) {
                if (e instanceof SqlSelectionExpression) {
                    return (SqlSelectionExpression)e;
                }
                if (!(e instanceof SqmPathInterpretation)) {
                    continue;
                }
                final Expression sqlExpression = ((SqmPathInterpretation)e).getSqlExpression();
                if (sqlExpression instanceof SqlSelectionExpression) {
                    return (SqlSelectionExpression)sqlExpression;
                }
            }
        }
        else {
            if (expression instanceof SqlSelectionExpression) {
                return (SqlSelectionExpression)expression;
            }
            if (expression instanceof SqmPathInterpretation) {
                final Expression sqlExpression2 = ((SqmPathInterpretation)expression).getSqlExpression();
                if (sqlExpression2 instanceof SqlSelectionExpression) {
                    return (SqlSelectionExpression)sqlExpression2;
                }
            }
        }
        return null;
    }
    
    protected void renderRowNumberingSelectItems(final SelectClause selectClause, final QueryPart queryPart) {
        final FetchClauseType fetchClauseType = this.getFetchClauseTypeForRowNumbering(queryPart);
        if (fetchClauseType != null) {
            this.appendSql(',');
            switch (fetchClauseType) {
                case PERCENT_ONLY: {
                    this.appendSql("count(*) over () cnt,");
                }
                case ROWS_ONLY: {
                    this.renderRowNumber(selectClause, queryPart);
                    this.appendSql(" rn");
                    break;
                }
                case PERCENT_WITH_TIES: {
                    this.appendSql("count(*) over () cnt,");
                }
                case ROWS_WITH_TIES: {
                    if (queryPart.getOffsetClauseExpression() != null) {
                        this.renderRowNumber(selectClause, queryPart);
                        this.appendSql(" rn,");
                    }
                    if (selectClause.isDistinct()) {
                        this.appendSql("dense_rank()");
                    }
                    else {
                        this.appendSql("rank()");
                    }
                    this.visitOverClause(Collections.emptyList(), this.getSortSpecificationsRowNumbering(selectClause, queryPart));
                    this.appendSql(" rnk");
                    break;
                }
            }
        }
    }
    
    protected FetchClauseType getFetchClauseTypeForRowNumbering(final QueryPart queryPartForRowNumbering) {
        if (queryPartForRowNumbering.isRoot() && this.hasLimit()) {
            return FetchClauseType.ROWS_ONLY;
        }
        return queryPartForRowNumbering.getFetchClauseType();
    }
    
    @Override
    public void visitOver(final Over<?> over) {
        final Expression overExpression = over.getExpression();
        overExpression.accept(this);
        boolean orderedSetAggregate;
        if (overExpression instanceof OrderedSetAggregateFunctionExpression) {
            final OrderedSetAggregateFunctionExpression expression = (OrderedSetAggregateFunctionExpression)overExpression;
            orderedSetAggregate = (expression.getWithinGroup() != null && !expression.getWithinGroup().isEmpty());
        }
        else {
            orderedSetAggregate = false;
        }
        this.visitOverClause(over.getPartitions(), over.getOrderList(), over.getMode(), over.getStartKind(), over.getStartExpression(), over.getEndKind(), over.getEndExpression(), over.getExclusion(), orderedSetAggregate);
    }
    
    protected final void visitOverClause(final List<Expression> partitionExpressions, final List<SortSpecification> sortSpecifications) {
        this.visitOverClause(partitionExpressions, sortSpecifications, FrameMode.RANGE, FrameKind.UNBOUNDED_PRECEDING, null, FrameKind.CURRENT_ROW, null, FrameExclusion.NO_OTHERS, false);
    }
    
    protected void visitOverClause(final List<Expression> partitionExpressions, final List<SortSpecification> sortSpecifications, final FrameMode mode, final FrameKind startKind, final Expression startExpression, final FrameKind endKind, final Expression endExpression, final FrameExclusion exclusion, final boolean orderedSetAggregate) {
        try {
            this.clauseStack.push(Clause.OVER);
            this.appendSql(" over(");
            this.visitPartitionByClause(partitionExpressions);
            if (!orderedSetAggregate) {
                this.renderOrderBy(!partitionExpressions.isEmpty(), sortSpecifications);
            }
            if (mode != FrameMode.RANGE || startKind != FrameKind.UNBOUNDED_PRECEDING || endKind != FrameKind.CURRENT_ROW || exclusion != FrameExclusion.NO_OTHERS) {
                if (!partitionExpressions.isEmpty() || !sortSpecifications.isEmpty()) {
                    this.append(' ');
                }
                switch (mode) {
                    case GROUPS: {
                        this.append("groups ");
                        break;
                    }
                    case RANGE: {
                        this.append("range ");
                        break;
                    }
                    case ROWS: {
                        this.append("rows ");
                        break;
                    }
                }
                if (endKind == FrameKind.CURRENT_ROW) {
                    this.renderFrameKind(startKind, startExpression);
                }
                else {
                    this.append("between ");
                    this.renderFrameKind(startKind, startExpression);
                    this.append(" and ");
                    this.renderFrameKind(endKind, endExpression);
                }
                switch (exclusion) {
                    case TIES: {
                        this.append(" exclude ties");
                        break;
                    }
                    case CURRENT_ROW: {
                        this.append(" exclude current row");
                        break;
                    }
                    case GROUP: {
                        this.append(" exclude group");
                        break;
                    }
                }
            }
            this.appendSql(')');
        }
        finally {
            this.clauseStack.pop();
        }
    }
    
    private void renderFrameKind(final FrameKind kind, final Expression expression) {
        switch (kind) {
            case CURRENT_ROW: {
                this.append("current row");
                break;
            }
            case UNBOUNDED_PRECEDING: {
                this.append("unbounded preceding");
                break;
            }
            case UNBOUNDED_FOLLOWING: {
                this.append("unbounded following");
                break;
            }
            case OFFSET_PRECEDING: {
                expression.accept(this);
                this.append(" preceding");
                break;
            }
            case OFFSET_FOLLOWING: {
                expression.accept(this);
                this.append(" following");
                break;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported frame kind: " + kind);
            }
        }
    }
    
    protected void renderRowNumber(final SelectClause selectClause, final QueryPart queryPart) {
        if (selectClause.isDistinct()) {
            this.appendSql("dense_rank()");
        }
        else {
            this.appendSql("row_number()");
        }
        this.visitOverClause(Collections.emptyList(), this.getSortSpecificationsRowNumbering(selectClause, queryPart));
    }
    
    protected final boolean isParameter(final Expression expression) {
        return expression instanceof JdbcParameter || expression instanceof SqmParameterInterpretation;
    }
    
    protected final boolean isLiteral(final Expression expression) {
        return expression instanceof Literal;
    }
    
    protected List<SortSpecification> getSortSpecificationsRowNumbering(final SelectClause selectClause, final QueryPart queryPart) {
        List<SortSpecification> sortSpecifications;
        if (queryPart.hasSortSpecifications()) {
            sortSpecifications = queryPart.getSortSpecifications();
        }
        else {
            sortSpecifications = Collections.emptyList();
        }
        if (selectClause.isDistinct()) {
            final List<SqlSelection> sqlSelections = new ArrayList<SqlSelection>(selectClause.getSqlSelections());
            final int specificationsSize = sortSpecifications.size();
            for (int i = sqlSelections.size() - 1; i != 0; --i) {
                final Expression selectionExpression = sqlSelections.get(i).getExpression();
                for (int j = 0; j < specificationsSize; ++j) {
                    final Expression expression = this.resolveAliasedExpression(sqlSelections, sortSpecifications.get(j).getSortExpression());
                    if (expression.equals(selectionExpression)) {
                        sqlSelections.remove(i);
                        break;
                    }
                }
            }
            final int sqlSelectionsSize = sqlSelections.size();
            if (sqlSelectionsSize == 0) {
                return sortSpecifications;
            }
            final List<SortSpecification> sortSpecificationsRowNumbering = new ArrayList<SortSpecification>(sqlSelectionsSize + specificationsSize);
            sortSpecificationsRowNumbering.addAll(sortSpecifications);
            for (int k = 0; k < sqlSelectionsSize; ++k) {
                sortSpecificationsRowNumbering.add(new SortSpecification(new SqlSelectionExpression(sqlSelections.get(k)), SortDirection.ASCENDING, NullPrecedence.NONE));
            }
            return sortSpecificationsRowNumbering;
        }
        else {
            if (queryPart instanceof QueryGroup) {
                final int specificationsSize2 = sortSpecifications.size();
                final List<SortSpecification> sortSpecificationsRowNumbering2 = new ArrayList<SortSpecification>(specificationsSize2);
                final List<SqlSelection> sqlSelections2 = selectClause.getSqlSelections();
                for (int l = 0; l < specificationsSize2; ++l) {
                    final SortSpecification sortSpecification = sortSpecifications.get(l);
                    int position;
                    if (sortSpecification.getSortExpression() instanceof SqlSelectionExpression) {
                        position = ((SqlSelectionExpression)sortSpecification.getSortExpression()).getSelection().getValuesArrayPosition();
                    }
                    else {
                        assert sortSpecification.getSortExpression() instanceof QueryLiteral;
                        final QueryLiteral<?> queryLiteral = (QueryLiteral<?>)sortSpecification.getSortExpression();
                        assert queryLiteral.getLiteralValue() instanceof Integer;
                        position = (int)queryLiteral.getLiteralValue();
                    }
                    sortSpecificationsRowNumbering2.add(new SortSpecification(new SqlSelectionExpression(sqlSelections2.get(position)), sortSpecification.getSortOrder(), sortSpecification.getNullPrecedence()));
                }
                return sortSpecificationsRowNumbering2;
            }
            return sortSpecifications;
        }
    }
    
    @Override
    public void visitSqlSelection(final SqlSelection sqlSelection) {
        this.visitSqlSelectExpression(sqlSelection.getExpression());
    }
    
    protected void visitSqlSelectExpression(final Expression expression) {
        final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(expression);
        if (sqlTuple != null) {
            boolean isFirst = true;
            for (final Expression e : sqlTuple.getExpressions()) {
                if (isFirst) {
                    isFirst = false;
                }
                else {
                    this.appendSql(',');
                }
                this.renderSelectExpression(e);
            }
        }
        else {
            this.renderSelectExpression(expression);
        }
    }
    
    protected void renderSelectExpression(final Expression expression) {
        this.renderExpressionAsClauseItem(expression);
    }
    
    protected void renderExpressionAsClauseItem(final Expression expression) {
        if (expression instanceof Predicate) {
            this.appendSql("case when ");
            expression.accept(this);
            this.appendSql(" then ");
            this.dialect.appendBooleanValueString(this, true);
            this.appendSql(" else ");
            this.dialect.appendBooleanValueString(this, false);
            this.appendSql(" end");
        }
        else {
            expression.accept(this);
        }
    }
    
    protected void renderSelectExpressionWithCastedOrInlinedPlainParameters(final Expression expression) {
        if (expression instanceof Literal) {
            final Literal literal = (Literal)expression;
            if (literal.getLiteralValue() == null) {
                this.renderCasted(literal);
            }
            else {
                this.renderLiteral(literal, true);
            }
        }
        else if (this.isParameter(expression)) {
            final SqlAstNodeRenderingMode parameterRenderingMode = this.getParameterRenderingMode();
            if (parameterRenderingMode == SqlAstNodeRenderingMode.INLINE_PARAMETERS || parameterRenderingMode == SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS) {
                this.renderExpressionAsLiteral(expression, this.getJdbcParameterBindings());
            }
            else {
                this.renderCasted(expression);
            }
        }
        else if (expression instanceof CaseSimpleExpression) {
            this.visitCaseSimpleExpression((CaseSimpleExpression)expression, true);
        }
        else if (expression instanceof CaseSearchedExpression) {
            this.visitCaseSearchedExpression((CaseSearchedExpression)expression, true);
        }
        else {
            this.renderExpressionAsClauseItem(expression);
        }
    }
    
    protected void renderCasted(Expression expression) {
        if (expression instanceof SqmParameterInterpretation) {
            expression = ((SqmParameterInterpretation)expression).getResolvedExpression();
        }
        final List<SqlAstNode> arguments = new ArrayList<SqlAstNode>(2);
        arguments.add(expression);
        CastTarget castTarget;
        if (expression instanceof SqlTypedMappingJdbcParameter) {
            final SqlTypedMappingJdbcParameter parameter = (SqlTypedMappingJdbcParameter)expression;
            final SqlTypedMapping sqlTypedMapping = parameter.getSqlTypedMapping();
            castTarget = new CastTarget(parameter.getJdbcMapping(), sqlTypedMapping.getColumnDefinition(), sqlTypedMapping.getLength(), (sqlTypedMapping.getTemporalPrecision() != null) ? sqlTypedMapping.getTemporalPrecision() : sqlTypedMapping.getPrecision(), sqlTypedMapping.getScale());
        }
        else {
            castTarget = new CastTarget(expression.getExpressionType().getSingleJdbcMapping());
        }
        arguments.add(castTarget);
        this.castFunction().render(this, arguments, (ReturnableType<?>)castTarget.getJdbcMapping(), this);
    }
    
    protected void renderLiteral(final Literal literal, final boolean castParameter) {
        assert literal.getExpressionType().getJdbcTypeCount() == 1;
        final JdbcMapping jdbcMapping = literal.getJdbcMapping();
        final JdbcLiteralFormatter<Object> literalFormatter = jdbcMapping.getJdbcLiteralFormatter();
        if (literalFormatter == null) {
            this.parameterBinders.add(literal);
            final String marker = this.parameterMarkerStrategy.createMarker(this.parameterBinders.size(), literal.getJdbcMapping().getJdbcType());
            final LiteralAsParameter<Object> jdbcParameter = new LiteralAsParameter<Object>(literal, marker);
            if (castParameter) {
                this.renderCasted(jdbcParameter);
            }
            else {
                this.appendSql('?');
            }
        }
        else {
            literalFormatter.appendJdbcLiteral(this, literal.getLiteralValue(), this.dialect, this.getWrapperOptions());
        }
    }
    
    @Override
    public void visitFromClause(final FromClause fromClause) {
        if (fromClause == null || fromClause.getRoots().isEmpty()) {
            this.appendSql(this.getFromDualForSelectOnly());
        }
        else {
            this.appendSql(" from ");
            this.renderFromClauseSpaces(fromClause);
        }
    }
    
    protected void renderFromClauseSpaces(final FromClause fromClause) {
        try {
            this.clauseStack.push(Clause.FROM);
            String separator = "";
            for (final TableGroup root : fromClause.getRoots()) {
                separator = this.renderFromClauseRoot(root, separator);
            }
        }
        finally {
            this.clauseStack.pop();
        }
    }
    
    protected void renderFromClauseAfterUpdateSet(final UpdateStatement statement) {
    }
    
    protected void renderFromClauseExcludingDmlTargetReference(final UpdateStatement statement) {
        final FromClause fromClause = statement.getFromClause();
        if (hasNonTrivialFromClause(fromClause)) {
            this.appendSql(" from ");
            try {
                this.clauseStack.push(Clause.FROM);
                final List<TableGroup> roots = fromClause.getRoots();
                this.renderDmlTargetTableGroup(roots.get(0));
                for (int i = 1; i < roots.size(); ++i) {
                    final TableGroup root = roots.get(i);
                    this.renderFromClauseRoot(root, ",");
                }
            }
            finally {
                this.clauseStack.pop();
            }
        }
    }
    
    protected void renderFromClauseJoiningDmlTargetReference(final UpdateStatement statement) {
        final FromClause fromClause = statement.getFromClause();
        if (hasNonTrivialFromClause(fromClause)) {
            this.visitFromClause(fromClause);
            final TableGroup dmlTargetTableGroup = statement.getFromClause().getRoots().get(0);
            assert dmlTargetTableGroup.getPrimaryTableReference() == statement.getTargetTable();
            this.addAdditionalWherePredicate(this.createRowMatchingPredicate(dmlTargetTableGroup, statement.getTargetTable().getTableExpression(), statement.getTargetTable().getIdentificationVariable()));
        }
    }
    
    protected Predicate createRowMatchingPredicate(final TableGroup dmlTargetTableGroup, final String lhsAlias, final String rhsAlias) {
        final String rowIdExpression = this.dialect.rowId(null);
        if (rowIdExpression == null) {
            final EntityIdentifierMapping identifierMapping = dmlTargetTableGroup.getModelPart().asEntityMappingType().getIdentifierMapping();
            final int jdbcTypeCount = identifierMapping.getJdbcTypeCount();
            final List<ColumnReference> targetExpressions = new ArrayList<ColumnReference>(jdbcTypeCount);
            final List<ColumnReference> sourceExpressions = new ArrayList<ColumnReference>(jdbcTypeCount);
            identifierMapping.forEachSelectable(0, (selectionIndex, selectableMapping) -> {
                targetExpressions.add(new ColumnReference(lhsAlias, selectableMapping.getSelectionExpression(), selectableMapping.isFormula(), selectableMapping.getCustomReadExpression(), selectableMapping.getJdbcMapping()));
                sourceExpressions.add(new ColumnReference(rhsAlias, selectableMapping.getSelectionExpression(), selectableMapping.isFormula(), selectableMapping.getCustomReadExpression(), selectableMapping.getJdbcMapping()));
                return;
            });
            return new ComparisonPredicate((targetExpressions.size() == 1) ? ((Expression)targetExpressions.get(0)) : new SqlTuple(targetExpressions, identifierMapping), ComparisonOperator.EQUAL, (sourceExpressions.size() == 1) ? ((Expression)sourceExpressions.get(0)) : new SqlTuple(sourceExpressions, identifierMapping));
        }
        return new SelfRenderingPredicate(new SelfRenderingSqlFragmentExpression(lhsAlias + "." + rowIdExpression + "=" + rhsAlias + "." + rowIdExpression));
    }
    
    protected void renderDmlTargetTableGroup(final TableGroup tableGroup) {
        assert this.getStatementStack().getCurrent() instanceof UpdateStatement && this.getStatementStack().getCurrent().getTargetTable() == tableGroup.getPrimaryTableReference();
        this.appendSql(this.getDual());
        this.renderTableReferenceJoins(tableGroup);
        this.processNestedTableGroupJoins(tableGroup, null);
        this.processTableGroupJoins(tableGroup);
        final ModelPartContainer modelPart = tableGroup.getModelPart();
        if (modelPart instanceof AbstractEntityPersister) {
            final String[] querySpaces = (String[])((AbstractEntityPersister)modelPart).getQuerySpaces();
            for (int i = 0; i < querySpaces.length; ++i) {
                this.registerAffectedTable(querySpaces[i]);
            }
        }
    }
    
    private String renderFromClauseRoot(final TableGroup root, String separator) {
        if (root.isVirtual()) {
            for (final TableGroupJoin tableGroupJoin : root.getTableGroupJoins()) {
                this.addAdditionalWherePredicate(tableGroupJoin.getPredicate());
                separator = this.renderFromClauseRoot(tableGroupJoin.getJoinedGroup(), separator);
            }
            for (final TableGroupJoin tableGroupJoin : root.getNestedTableGroupJoins()) {
                this.addAdditionalWherePredicate(tableGroupJoin.getPredicate());
                separator = this.renderFromClauseRoot(tableGroupJoin.getJoinedGroup(), separator);
            }
        }
        else if (root.isInitialized()) {
            this.appendSql(separator);
            this.renderRootTableGroup(root, null);
            separator = ",";
        }
        return separator;
    }
    
    protected void renderRootTableGroup(final TableGroup tableGroup, final List<TableGroupJoin> tableGroupJoinCollector) {
        final LockMode effectiveLockMode = this.getEffectiveLockMode(tableGroup.getSourceAlias());
        final boolean usesLockHint = this.renderPrimaryTableReference(tableGroup, effectiveLockMode);
        if (tableGroup.isLateral() && !this.dialect.supportsLateral()) {
            this.addAdditionalWherePredicate(this.determineLateralEmulationPredicate(tableGroup));
        }
        this.renderTableReferenceJoins(tableGroup);
        this.processNestedTableGroupJoins(tableGroup, tableGroupJoinCollector);
        if (tableGroupJoinCollector != null) {
            tableGroupJoinCollector.addAll(tableGroup.getTableGroupJoins());
        }
        else {
            this.processTableGroupJoins(tableGroup);
        }
        final ModelPartContainer modelPart = tableGroup.getModelPart();
        if (modelPart instanceof AbstractEntityPersister) {
            final String[] querySpaces = (String[])((AbstractEntityPersister)modelPart).getQuerySpaces();
            for (int i = 0; i < querySpaces.length; ++i) {
                this.registerAffectedTable(querySpaces[i]);
            }
        }
        if (!usesLockHint && tableGroup.getSourceAlias() != null && LockMode.READ.lessThan(effectiveLockMode)) {
            if (this.forUpdate == null) {
                this.forUpdate = new ForUpdateClause(effectiveLockMode);
            }
            else {
                this.forUpdate.setLockMode(effectiveLockMode);
            }
            this.forUpdate.applyAliases(this.dialect.getLockRowIdentifier(effectiveLockMode), tableGroup);
        }
    }
    
    protected void renderTableGroup(final TableGroup tableGroup, final Predicate predicate, final List<TableGroupJoin> tableGroupJoinCollector) {
        int swappedJoinIndex = -1;
        boolean forceLeftJoin = false;
        boolean realTableGroup;
        if (tableGroup.isRealTableGroup()) {
            if (this.hasNestedTableGroupsToRender(tableGroup.getNestedTableGroupJoins())) {
                realTableGroup = true;
            }
            else {
                final int referenceJoinIndexForPredicateSwap = TableGroupHelper.findReferenceJoinForPredicateSwap(tableGroup, predicate);
                if (referenceJoinIndexForPredicateSwap == Integer.MAX_VALUE) {
                    realTableGroup = true;
                }
                else if (referenceJoinIndexForPredicateSwap == -1) {
                    realTableGroup = false;
                    forceLeftJoin = !tableGroup.canUseInnerJoins();
                }
                else {
                    realTableGroup = false;
                    forceLeftJoin = !tableGroup.canUseInnerJoins();
                    swappedJoinIndex = referenceJoinIndexForPredicateSwap;
                    final TableReferenceJoin tableReferenceJoin = tableGroup.getTableReferenceJoins().get(swappedJoinIndex);
                    this.renderNamedTableReference(tableReferenceJoin.getJoinedTableReference(), LockMode.NONE);
                    if (predicate != null) {
                        this.appendSql(" on ");
                        predicate.accept(this);
                    }
                    this.appendSql(' ');
                    if (tableGroup.canUseInnerJoins()) {
                        this.appendSql(tableReferenceJoin.getJoinType().getText());
                    }
                    else {
                        this.append("left ");
                    }
                    this.appendSql("join ");
                }
            }
        }
        else {
            realTableGroup = false;
        }
        if (realTableGroup) {
            this.appendSql('(');
        }
        final LockMode effectiveLockMode = this.getEffectiveLockMode(tableGroup.getSourceAlias());
        final boolean usesLockHint = this.renderPrimaryTableReference(tableGroup, effectiveLockMode);
        List<TableGroupJoin> tableGroupJoins;
        if (realTableGroup) {
            this.renderTableReferenceJoins(tableGroup);
            if (tableGroupJoinCollector == null) {
                tableGroupJoins = new ArrayList<TableGroupJoin>();
                this.processNestedTableGroupJoins(tableGroup, tableGroupJoins);
            }
            else {
                tableGroupJoins = null;
                this.processNestedTableGroupJoins(tableGroup, tableGroupJoinCollector);
            }
            this.appendSql(')');
        }
        else {
            tableGroupJoins = null;
        }
        if (predicate != null && swappedJoinIndex == -1) {
            this.appendSql(" on ");
            predicate.accept(this);
        }
        if (tableGroup.isLateral() && !this.dialect.supportsLateral()) {
            final Predicate lateralEmulationPredicate = this.determineLateralEmulationPredicate(tableGroup);
            if (lateralEmulationPredicate != null) {
                if (predicate == null) {
                    this.appendSql(" on ");
                }
                else {
                    this.appendSql(" and ");
                }
                lateralEmulationPredicate.accept(this);
            }
        }
        if (!realTableGroup) {
            this.renderTableReferenceJoins(tableGroup, swappedJoinIndex, forceLeftJoin);
            this.processNestedTableGroupJoins(tableGroup, tableGroupJoinCollector);
        }
        if (tableGroupJoinCollector != null) {
            tableGroupJoinCollector.addAll(tableGroup.getTableGroupJoins());
        }
        else {
            if (tableGroupJoins != null) {
                for (final TableGroupJoin tableGroupJoin : tableGroupJoins) {
                    this.processTableGroupJoin(tableGroupJoin, null);
                }
            }
            this.processTableGroupJoins(tableGroup);
        }
        final ModelPartContainer modelPart = tableGroup.getModelPart();
        if (modelPart instanceof AbstractEntityPersister) {
            final String[] querySpaces = (String[])((AbstractEntityPersister)modelPart).getQuerySpaces();
            for (int i = 0; i < querySpaces.length; ++i) {
                this.registerAffectedTable(querySpaces[i]);
            }
        }
        if (!usesLockHint && tableGroup.getSourceAlias() != null && LockMode.READ.lessThan(effectiveLockMode)) {
            if (this.forUpdate == null) {
                this.forUpdate = new ForUpdateClause(effectiveLockMode);
            }
            else {
                this.forUpdate.setLockMode(effectiveLockMode);
            }
            this.forUpdate.applyAliases(this.dialect.getLockRowIdentifier(effectiveLockMode), tableGroup);
        }
    }
    
    protected boolean needsLocking(final QuerySpec querySpec) {
        return querySpec.getFromClause().queryTableGroups(tableGroup -> {
            if (LockMode.READ.lessThan(this.getEffectiveLockMode(tableGroup.getSourceAlias(), querySpec.isRoot()))) {
                return true;
            }
            else {
                return null;
            }
        }) != null;
    }
    
    protected boolean hasNestedTableGroupsToRender(final List<TableGroupJoin> nestedTableGroupJoins) {
        for (final TableGroupJoin nestedTableGroupJoin : nestedTableGroupJoins) {
            final TableGroup joinedGroup = nestedTableGroupJoin.getJoinedGroup();
            if (!joinedGroup.isInitialized()) {
                continue;
            }
            if (!joinedGroup.isVirtual()) {
                return true;
            }
            if (this.hasNestedTableGroupsToRender(joinedGroup.getNestedTableGroupJoins())) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean renderPrimaryTableReference(final TableGroup tableGroup, final LockMode lockMode) {
        if (this.shouldInlineCte(tableGroup)) {
            this.inlineCteTableGroup(tableGroup, lockMode);
            return false;
        }
        final TableReference tableReference = tableGroup.getPrimaryTableReference();
        if (tableReference instanceof NamedTableReference) {
            return this.renderNamedTableReference((NamedTableReference)tableReference, lockMode);
        }
        final DerivedTableReference derivedTableReference = (DerivedTableReference)tableReference;
        if (derivedTableReference.isLateral()) {
            if (this.dialect.supportsLateral()) {
                this.appendSql("lateral ");
            }
            else if (tableReference instanceof QueryPartTableReference) {
                final QueryPartTableReference queryPartTableReference = (QueryPartTableReference)tableReference;
                final SelectStatement emulationStatement = this.stripToSelectClause(queryPartTableReference.getStatement());
                final QueryPart queryPart = queryPartTableReference.getStatement().getQueryPart();
                final QueryPart emulationQueryPart = emulationStatement.getQueryPart();
                List<String> columnNames;
                if (queryPart instanceof QuerySpec && this.needsLateralSortExpressionVirtualSelections((QuerySpec)queryPart)) {
                    columnNames = new ArrayList<String>(queryPartTableReference.getColumnNames());
                    final QuerySpec querySpec = (QuerySpec)queryPart;
                    final QuerySpec emulationQuerySpec = (QuerySpec)emulationQueryPart;
                    final List<SqlSelection> sqlSelections = emulationQuerySpec.getSelectClause().getSqlSelections();
                    final List<SortSpecification> sortSpecifications = queryPart.getSortSpecifications();
                    for (int i = 0; i < sortSpecifications.size(); ++i) {
                        final SortSpecification sortSpecification = sortSpecifications.get(i);
                        final int sortSelectionIndex = this.getSortSelectionIndex(querySpec, sortSpecification);
                        if (sortSelectionIndex == -1) {
                            columnNames.add("sort_col_" + i);
                            sqlSelections.add(new SqlSelectionImpl(sqlSelections.size(), sortSpecification.getSortExpression()));
                        }
                    }
                }
                else {
                    columnNames = queryPartTableReference.getColumnNames();
                }
                final QueryPartTableReference emulationTableReference = new QueryPartTableReference(emulationStatement, tableReference.getIdentificationVariable(), columnNames, false, this.sessionFactory);
                emulationTableReference.accept(this);
                return false;
            }
        }
        tableReference.accept(this);
        return false;
    }
    
    protected void inlineCteTableGroup(final TableGroup tableGroup, final LockMode lockMode) {
        final TableReference tableReference = tableGroup.getPrimaryTableReference();
        final CteStatement cteStatement = this.getCteStatement(tableReference.getTableId());
        final List<CteColumn> cteColumns = cteStatement.getCteTable().getCteColumns();
        final List<String> columnNames = new ArrayList<String>(cteColumns.size());
        for (final CteColumn cteColumn : cteColumns) {
            columnNames.add(cteColumn.getColumnExpression());
        }
        final SelectStatement cteDefinition = (SelectStatement)cteStatement.getCteDefinition();
        final QueryPartTableGroup queryPartTableGroup = new QueryPartTableGroup(tableGroup.getNavigablePath(), cteStatement.getCteTable().getTableGroupProducer(), cteDefinition, tableReference.getIdentificationVariable(), columnNames, this.isCorrelated(cteStatement), true, null);
        final Limit oldLimit = this.limit;
        this.limit = null;
        this.statementStack.push(cteDefinition);
        this.renderPrimaryTableReference(queryPartTableGroup, lockMode);
        if (queryPartTableGroup.isLateral() && !this.dialect.supportsLateral()) {
            this.addAdditionalWherePredicate(this.determineLateralEmulationPredicate(queryPartTableGroup));
        }
        this.limit = oldLimit;
        this.statementStack.pop();
    }
    
    protected boolean isCorrelated(final CteStatement cteStatement) {
        return this.statementStack.getCurrent() instanceof SelectStatement && !this.statementStack.getCurrent().getQueryPart().isRoot();
    }
    
    protected boolean renderNamedTableReference(final NamedTableReference tableReference, final LockMode lockMode) {
        this.appendSql(tableReference.getTableExpression());
        this.registerAffectedTable(tableReference);
        this.renderTableReferenceIdentificationVariable(tableReference);
        return false;
    }
    
    @Override
    public void visitValuesTableReference(final ValuesTableReference tableReference) {
        this.append('(');
        this.visitValuesList(tableReference.getValuesList());
        this.append(')');
        this.renderDerivedTableReference(tableReference);
    }
    
    @Override
    public void visitQueryPartTableReference(final QueryPartTableReference tableReference) {
        if (tableReference.getQueryPart().isRoot()) {
            this.appendSql('(');
            tableReference.getStatement().accept(this);
            this.appendSql(')');
        }
        else {
            tableReference.getStatement().accept(this);
        }
        this.renderDerivedTableReference(tableReference);
    }
    
    @Override
    public void visitFunctionTableReference(final FunctionTableReference tableReference) {
        tableReference.getFunctionExpression().accept(this);
        this.renderDerivedTableReference(tableReference);
    }
    
    protected void emulateQueryPartTableReferenceColumnAliasing(final QueryPartTableReference tableReference) {
        final boolean needsSelectAliases = this.needsSelectAliases;
        final List<String> columnAliases = this.columnAliases;
        this.needsSelectAliases = true;
        this.columnAliases = tableReference.getColumnNames();
        if (tableReference.getQueryPart().isRoot()) {
            this.appendSql('(');
            tableReference.getStatement().accept(this);
            this.appendSql(')');
        }
        else {
            tableReference.getStatement().accept(this);
        }
        this.needsSelectAliases = needsSelectAliases;
        this.columnAliases = columnAliases;
        this.renderTableReferenceIdentificationVariable(tableReference);
    }
    
    protected void emulateValuesTableReferenceColumnAliasing(final ValuesTableReference tableReference) {
        final List<Values> valuesList = tableReference.getValuesList();
        this.append('(');
        final Stack<Clause> clauseStack = this.getClauseStack();
        clauseStack.push(Clause.VALUES);
        try {
            clauseStack.push(Clause.SELECT);
            try {
                this.appendSql("select ");
                this.renderCommaSeparatedSelectExpression(valuesList.get(0).getExpressions(), tableReference.getColumnNames());
                this.appendSql(this.getFromDualForSelectOnly());
            }
            finally {
                clauseStack.pop();
            }
            for (int i = 1; i < valuesList.size(); ++i) {
                this.appendSql(" union all ");
                this.renderExpressionsAsSubquery(valuesList.get(i).getExpressions());
            }
        }
        finally {
            clauseStack.pop();
        }
        this.append(')');
        this.renderTableReferenceIdentificationVariable(tableReference);
    }
    
    protected void renderDerivedTableReference(final DerivedTableReference tableReference) {
        final String identificationVariable = tableReference.getIdentificationVariable();
        if (identificationVariable != null) {
            this.append(' ');
            this.append(tableReference.getIdentificationVariable());
            final List<String> columnNames = tableReference.getColumnNames();
            this.append('(');
            this.append(columnNames.get(0));
            for (int i = 1; i < columnNames.size(); ++i) {
                this.append(',');
                this.append(columnNames.get(i));
            }
            this.append(')');
        }
    }
    
    protected void renderTableReferenceIdentificationVariable(final TableReference tableReference) {
        final String identificationVariable = tableReference.getIdentificationVariable();
        if (identificationVariable != null) {
            this.append(' ');
            this.append(tableReference.getIdentificationVariable());
        }
    }
    
    protected void registerAffectedTable(final NamedTableReference tableReference) {
        tableReference.applyAffectedTableNames(this::registerAffectedTable);
    }
    
    protected void registerAffectedTable(final String tableExpression) {
        this.affectedTableNames.add(tableExpression);
    }
    
    protected void renderTableReferenceJoins(final TableGroup tableGroup) {
        this.renderTableReferenceJoins(tableGroup, -1, false);
    }
    
    protected void renderTableReferenceJoins(final TableGroup tableGroup, final int swappedJoinIndex, final boolean forceLeftJoin) {
        final List<TableReferenceJoin> joins = tableGroup.getTableReferenceJoins();
        if (joins == null || joins.isEmpty()) {
            return;
        }
        if (swappedJoinIndex != -1) {
            final TableReferenceJoin swappedJoin = joins.get(swappedJoinIndex);
            if (swappedJoin.getPredicate() != null && !swappedJoin.getPredicate().isEmpty()) {
                this.appendSql(" on ");
                swappedJoin.getPredicate().accept(this);
            }
        }
        for (int i = 0; i < joins.size(); ++i) {
            if (swappedJoinIndex != i) {
                final TableReferenceJoin tableJoin = joins.get(i);
                this.appendSql(' ');
                if (forceLeftJoin) {
                    this.append("left ");
                }
                else {
                    this.appendSql(tableJoin.getJoinType().getText());
                }
                this.appendSql("join ");
                this.renderNamedTableReference(tableJoin.getJoinedTableReference(), LockMode.NONE);
                if (tableJoin.getPredicate() != null && !tableJoin.getPredicate().isEmpty()) {
                    this.appendSql(" on ");
                    tableJoin.getPredicate().accept(this);
                }
            }
        }
    }
    
    protected void processTableGroupJoins(final TableGroup source) {
        source.visitTableGroupJoins(tableGroupJoin -> this.processTableGroupJoin(tableGroupJoin, null));
    }
    
    protected void processNestedTableGroupJoins(final TableGroup source, final List<TableGroupJoin> tableGroupJoinCollector) {
        source.visitNestedTableGroupJoins(tableGroupJoin -> this.processTableGroupJoin(tableGroupJoin, tableGroupJoinCollector));
    }
    
    protected void processTableGroupJoin(final TableGroupJoin tableGroupJoin, final List<TableGroupJoin> tableGroupJoinCollector) {
        final TableGroup joinedGroup = tableGroupJoin.getJoinedGroup();
        if (joinedGroup.isVirtual()) {
            this.processNestedTableGroupJoins(joinedGroup, tableGroupJoinCollector);
            if (tableGroupJoinCollector != null) {
                tableGroupJoinCollector.addAll(joinedGroup.getTableGroupJoins());
            }
            else {
                this.processTableGroupJoins(joinedGroup);
            }
        }
        else if (joinedGroup.isInitialized()) {
            this.renderTableGroupJoin(tableGroupJoin, tableGroupJoinCollector);
        }
        else if (joinedGroup instanceof LazyTableGroup) {
            this.processNestedTableGroupJoins(joinedGroup, tableGroupJoinCollector);
            if (tableGroupJoinCollector != null) {
                tableGroupJoinCollector.addAll(joinedGroup.getTableGroupJoins());
            }
            else {
                this.processTableGroupJoins(joinedGroup);
            }
        }
    }
    
    protected void renderTableGroupJoin(final TableGroupJoin tableGroupJoin, final List<TableGroupJoin> tableGroupJoinCollector) {
        this.appendSql(' ');
        this.appendSql(tableGroupJoin.getJoinType().getText());
        this.appendSql("join ");
        Predicate predicate;
        if (tableGroupJoin.getPredicate() == null) {
            if (tableGroupJoin.getJoinType() == SqlAstJoinType.CROSS) {
                predicate = null;
            }
            else {
                predicate = new BooleanExpressionPredicate(new QueryLiteral<Object>((Object)true, this.getBooleanType()));
            }
        }
        else {
            predicate = tableGroupJoin.getPredicate();
        }
        if (predicate != null && !predicate.isEmpty()) {
            this.renderTableGroup(tableGroupJoin.getJoinedGroup(), predicate, tableGroupJoinCollector);
        }
        else {
            this.renderTableGroup(tableGroupJoin.getJoinedGroup(), null, tableGroupJoinCollector);
        }
    }
    
    protected Predicate determineLateralEmulationPredicate(final TableGroup tableGroup) {
        if (!(tableGroup.getPrimaryTableReference() instanceof QueryPartTableReference)) {
            return null;
        }
        final QueryPartTableReference tableReference = (QueryPartTableReference)tableGroup.getPrimaryTableReference();
        final List<String> columnNames = tableReference.getColumnNames();
        final List<ColumnReference> columnReferences = new ArrayList<ColumnReference>(columnNames.size());
        final SelectStatement statement = tableReference.getStatement();
        for (final String columnName : columnNames) {
            columnReferences.add(new ColumnReference(tableReference, columnName, false, null, null));
        }
        if ((columnReferences.size() == 1 || this.supportsRowValueConstructorSyntax()) && this.supportsRowValueConstructorDistinctFromSyntax() && this.isFetchFirstRowOnly(statement.getQueryPart())) {
            return new ComparisonPredicate(new SqlTuple(columnReferences, tableGroup.getModelPart()), ComparisonOperator.NOT_DISTINCT_FROM, statement);
        }
        if (this.shouldEmulateLateralWithIntersect(statement.getQueryPart())) {
            final QuerySpec lhsReferencesQuery = new QuerySpec(false);
            for (final ColumnReference columnReference : columnReferences) {
                lhsReferencesQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(columnReference));
            }
            final List<QueryPart> queryParts = new ArrayList<QueryPart>(2);
            queryParts.add(lhsReferencesQuery);
            queryParts.add(statement.getQueryPart());
            return new ExistsPredicate(new SelectStatement(statement, new QueryGroup(false, SetOperator.INTERSECT, queryParts), Collections.emptyList()), false, this.getBooleanType());
        }
        if (this.supportsNestedSubqueryCorrelation()) {
            final QueryPartTableGroup subTableGroup = new QueryPartTableGroup(tableGroup.getNavigablePath(), (TableGroupProducer)tableGroup.getModelPart(), new SelectStatement(statement.getQueryPart()), "synth_", columnNames, false, true, this.sessionFactory);
            final List<ColumnReference> subColumnReferences = new ArrayList<ColumnReference>(columnNames.size());
            for (final String columnName2 : columnNames) {
                subColumnReferences.add(new ColumnReference(subTableGroup.getPrimaryTableReference(), columnName2, false, null, null));
            }
            final QuerySpec existsQuery = new QuerySpec(false, 1);
            existsQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(new QueryLiteral<Object>((Object)1, this.getIntegerType())));
            existsQuery.getFromClause().addRoot(subTableGroup);
            existsQuery.applyPredicate(new ComparisonPredicate(new SqlTuple(columnReferences, tableGroup.getModelPart()), ComparisonOperator.NOT_DISTINCT_FROM, new SqlTuple(subColumnReferences, tableGroup.getModelPart())));
            return new ExistsPredicate(new SelectStatement(statement, existsQuery, Collections.emptyList()), false, this.getBooleanType());
        }
        final QueryPart queryPart = statement.getQueryPart();
        if (queryPart instanceof QueryGroup) {
            throw new UnsupportedOperationException("Can't emulate lateral query group with limit/offset");
        }
        final QuerySpec querySpec = (QuerySpec)queryPart;
        final List<Expression> subExpressions = new ArrayList<Expression>(columnNames.size());
        for (final SqlSelection sqlSelection : querySpec.getSelectClause().getSqlSelections()) {
            final Expression selectionExpression = sqlSelection.getExpression();
            final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(selectionExpression);
            if (sqlTuple == null) {
                subExpressions.add(selectionExpression);
            }
            else {
                subExpressions.addAll(sqlTuple.getExpressions());
            }
        }
        final QuerySpec existsQuery2 = new QuerySpec(false, querySpec.getFromClause().getRoots().size());
        existsQuery2.getFromClause().getRoots().addAll(querySpec.getFromClause().getRoots());
        existsQuery2.applyPredicate(querySpec.getWhereClauseRestrictions());
        existsQuery2.setGroupByClauseExpressions(querySpec.getGroupByClauseExpressions());
        existsQuery2.setHavingClauseRestrictions(querySpec.getHavingClauseRestrictions());
        existsQuery2.getSelectClause().addSqlSelection(new SqlSelectionImpl(new QueryLiteral<Object>((Object)1, this.getIntegerType())));
        existsQuery2.applyPredicate(new ComparisonPredicate(new SqlTuple(columnReferences, tableGroup.getModelPart()), ComparisonOperator.NOT_DISTINCT_FROM, new SqlTuple(subExpressions, tableGroup.getModelPart())));
        final ExistsPredicate existsPredicate = new ExistsPredicate(new SelectStatement(statement, existsQuery2, Collections.emptyList()), false, this.getBooleanType());
        if (!queryPart.hasOffsetOrFetchClause()) {
            return existsPredicate;
        }
        final QuerySpec countQuery = new QuerySpec(querySpec.isRoot(), querySpec.getFromClause().getRoots().size());
        countQuery.getFromClause().getRoots().addAll(querySpec.getFromClause().getRoots());
        countQuery.applyPredicate(querySpec.getWhereClauseRestrictions());
        countQuery.setGroupByClauseExpressions(querySpec.getGroupByClauseExpressions());
        countQuery.setHavingClauseRestrictions(querySpec.getHavingClauseRestrictions());
        countQuery.getSelectClause().addSqlSelection(new SqlSelectionImpl(new SelfRenderingAggregateFunctionSqlAstExpression("count", (sqlAppender, sqlAstArguments, returnType, walker) -> sqlAppender.append("count(*)"), List.of(Star.INSTANCE), null, this.getIntegerType(), this.getIntegerType())));
        final List<SortSpecification> sortSpecifications = queryPart.getSortSpecifications();
        for (int i = 0; i < sortSpecifications.size(); ++i) {
            final SortSpecification sortSpecification = sortSpecifications.get(i);
            final int sortSelectionIndex = this.getSortSelectionIndex(querySpec, sortSpecification);
            ColumnReference currentRowColumnReference;
            Expression sortExpression;
            if (sortSelectionIndex == -1) {
                currentRowColumnReference = new ColumnReference((TableReference)tableReference, "sort_col_" + i, false, (String)null, (JdbcMapping)null);
                sortExpression = sortSpecification.getSortExpression();
            }
            else {
                currentRowColumnReference = columnReferences.get(sortSelectionIndex);
                sortExpression = querySpec.getSelectClause().getSqlSelections().get(sortSelectionIndex).getExpression();
            }
            final boolean isNullsFirst = this.isNullsFirst(sortSpecification);
            Predicate nullHandlingPredicate;
            if (isNullsFirst) {
                nullHandlingPredicate = new NullnessPredicate(sortExpression);
            }
            else {
                nullHandlingPredicate = new Junction(Junction.Nature.CONJUNCTION, (List<Predicate>)List.of(new NullnessPredicate(sortExpression), new NullnessPredicate(currentRowColumnReference)), this.getBooleanType());
            }
            ComparisonOperator comparisonOperator;
            if (sortSpecification.getSortOrder() == SortDirection.DESCENDING) {
                comparisonOperator = ComparisonOperator.GREATER_THAN_OR_EQUAL;
            }
            else {
                comparisonOperator = ComparisonOperator.LESS_THAN_OR_EQUAL;
            }
            countQuery.applyPredicate(new Junction(Junction.Nature.DISJUNCTION, List.of(nullHandlingPredicate, new ComparisonPredicate(sortExpression, comparisonOperator, currentRowColumnReference)), this.getBooleanType()));
        }
        Expression countLower;
        Expression countUpper;
        if (queryPart.getOffsetClauseExpression() == null) {
            countLower = new QueryLiteral<Object>((Object)1, this.getIntegerType());
            countUpper = queryPart.getFetchClauseExpression();
        }
        else {
            countLower = new BinaryArithmeticExpression(queryPart.getOffsetClauseExpression(), BinaryArithmeticOperator.ADD, new QueryLiteral<Object>((Object)1, this.getIntegerType()), this.getIntegerType());
            countUpper = new BinaryArithmeticExpression(queryPart.getOffsetClauseExpression(), BinaryArithmeticOperator.ADD, queryPart.getFetchClauseExpression(), this.getIntegerType());
        }
        return new Junction(Junction.Nature.CONJUNCTION, (List<Predicate>)List.of(existsPredicate, new BetweenPredicate(new SelectStatement(statement, countQuery, Collections.emptyList()), countLower, countUpper, false, this.getBooleanType())), this.getBooleanType());
    }
    
    protected boolean shouldEmulateLateralWithIntersect(final QueryPart queryPart) {
        return this.supportsIntersect();
    }
    
    private boolean isNullsFirst(final SortSpecification sortSpecification) {
        NullPrecedence nullPrecedence = sortSpecification.getNullPrecedence();
        if (nullPrecedence == null || nullPrecedence == NullPrecedence.NONE) {
            switch (this.dialect.getNullOrdering()) {
                case FIRST: {
                    nullPrecedence = NullPrecedence.FIRST;
                    break;
                }
                case LAST: {
                    nullPrecedence = NullPrecedence.LAST;
                    break;
                }
                case SMALLEST: {
                    nullPrecedence = ((sortSpecification.getSortOrder() == SortDirection.ASCENDING) ? NullPrecedence.FIRST : NullPrecedence.LAST);
                    break;
                }
                case GREATEST: {
                    nullPrecedence = ((sortSpecification.getSortOrder() == SortDirection.DESCENDING) ? NullPrecedence.FIRST : NullPrecedence.LAST);
                    break;
                }
            }
        }
        return nullPrecedence == NullPrecedence.FIRST;
    }
    
    private int getSortSelectionIndex(final QuerySpec querySpec, final SortSpecification sortSpecification) {
        final Expression sortExpression = sortSpecification.getSortExpression();
        if (sortExpression instanceof SqlSelectionExpression) {
            final SqlSelection selection = ((SqlSelectionExpression)sortExpression).getSelection();
            return selection.getValuesArrayPosition();
        }
        final List<SqlSelection> sqlSelections = querySpec.getSelectClause().getSqlSelections();
        for (int j = 0; j < sqlSelections.size(); ++j) {
            final SqlSelection sqlSelection = sqlSelections.get(j);
            if (sqlSelection.getExpression() == sortExpression) {
                return j;
            }
        }
        return -1;
    }
    
    private boolean isFetchFirstRowOnly(final QueryPart queryPart) {
        return queryPart.getFetchClauseType() == FetchClauseType.ROWS_ONLY && queryPart.getFetchClauseExpression() instanceof QueryLiteral && Integer.valueOf(1).equals(((QueryLiteral)queryPart.getFetchClauseExpression()).getLiteralValue());
    }
    
    private SelectStatement stripToSelectClause(final SelectStatement statement) {
        return new SelectStatement(statement, this.stripToSelectClause(statement.getQueryPart()), Collections.emptyList());
    }
    
    private QueryPart stripToSelectClause(final QueryPart queryPart) {
        if (queryPart instanceof QueryGroup) {
            return this.stripToSelectClause((QueryGroup)queryPart);
        }
        return this.stripToSelectClause((QuerySpec)queryPart);
    }
    
    private QueryGroup stripToSelectClause(final QueryGroup queryGroup) {
        final List<QueryPart> parts = new ArrayList<QueryPart>(queryGroup.getQueryParts().size());
        for (final QueryPart queryPart : queryGroup.getQueryParts()) {
            parts.add(this.stripToSelectClause(queryPart));
        }
        return new QueryGroup(queryGroup.isRoot(), queryGroup.getSetOperator(), parts);
    }
    
    private QuerySpec stripToSelectClause(final QuerySpec querySpec) {
        if (querySpec.getGroupByClauseExpressions() != null && !querySpec.getGroupByClauseExpressions().isEmpty()) {
            throw new UnsupportedOperationException("Can't emulate lateral join for query spec with group by clause");
        }
        if (querySpec.getHavingClauseRestrictions() != null && !querySpec.getHavingClauseRestrictions().isEmpty()) {
            throw new UnsupportedOperationException("Can't emulate lateral join for query spec with having clause");
        }
        final QuerySpec newQuerySpec = new QuerySpec(querySpec.isRoot(), querySpec.getFromClause().getRoots().size());
        for (final TableGroup root : querySpec.getFromClause().getRoots()) {
            newQuerySpec.getFromClause().addRoot(root);
        }
        for (final SqlSelection selection : querySpec.getSelectClause().getSqlSelections()) {
            if (AggregateFunctionChecker.hasAggregateFunctions(selection.getExpression())) {
                throw new UnsupportedOperationException("Can't emulate lateral join for query spec with aggregate function");
            }
            newQuerySpec.getSelectClause().addSqlSelection(selection);
        }
        return newQuerySpec;
    }
    
    private boolean needsLateralSortExpressionVirtualSelections(final QuerySpec querySpec) {
        return ((querySpec.getSelectClause().getSqlSelections().size() != 1 && !this.supportsRowValueConstructorSyntax()) || !this.supportsDistinctFromPredicate() || !this.isFetchFirstRowOnly(querySpec)) && !this.shouldEmulateLateralWithIntersect(querySpec) && !this.supportsNestedSubqueryCorrelation() && querySpec.hasOffsetOrFetchClause();
    }
    
    @Override
    public void visitTableGroup(final TableGroup tableGroup) {
        throw new UnsupportedOperationException("This should never be invoked as org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter.visitTableGroup should handle this");
    }
    
    @Override
    public void visitTableGroupJoin(final TableGroupJoin tableGroupJoin) {
        throw new UnsupportedOperationException("This should never be invoked as org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter.visitTableGroup should handle this");
    }
    
    @Override
    public void visitNamedTableReference(final NamedTableReference tableReference) {
    }
    
    @Override
    public void visitTableReferenceJoin(final TableReferenceJoin tableReferenceJoin) {
    }
    
    @Override
    public void visitColumnReference(final ColumnReference columnReference) {
        final String qualifier = this.determineColumnReferenceQualifier(columnReference);
        if (columnReference.isColumnExpressionFormula()) {
            String replacement;
            if (qualifier != null) {
                replacement = "$1" + qualifier + ".$3";
            }
            else {
                replacement = "$1$3";
            }
            this.appendSql(columnReference.getColumnExpression().replaceAll("(\\b)(" + columnReference.getQualifier() + "\\.)(\\b)", replacement));
        }
        else {
            columnReference.appendReadExpression(this, qualifier);
        }
    }
    
    @Override
    public void visitNestedColumnReference(final NestedColumnReference nestedColumnReference) {
        String readExpression;
        int start;
        int idx;
        for (readExpression = nestedColumnReference.getReadExpression(), start = 0; (idx = readExpression.indexOf("$PlaceHolder$", start)) != -1; start = idx + "$PlaceHolder$".length()) {
            this.append(readExpression, start, idx);
            nestedColumnReference.getBaseExpression().accept(this);
        }
        this.append(readExpression, start, readExpression.length());
    }
    
    @Override
    public void visitAggregateColumnWriteExpression(final AggregateColumnWriteExpression aggregateColumnWriteExpression) {
        aggregateColumnWriteExpression.appendWriteExpression(this, this, this.determineColumnReferenceQualifier(aggregateColumnWriteExpression.getColumnReference()));
    }
    
    protected String determineColumnReferenceQualifier(final ColumnReference columnReference) {
        final DmlTargetColumnQualifierSupport qualifierSupport = this.getDialect().getDmlTargetColumnQualifierSupport();
        final MutationStatement currentDmlStatement;
        final String dmlAlias;
        if (qualifierSupport == DmlTargetColumnQualifierSupport.TABLE_ALIAS || (currentDmlStatement = this.getCurrentDmlStatement()) == null || (dmlAlias = currentDmlStatement.getTargetTable().getIdentificationVariable()) == null || !dmlAlias.equals(columnReference.getQualifier())) {
            return columnReference.getQualifier();
        }
        if (qualifierSupport != DmlTargetColumnQualifierSupport.NONE || !this.queryPartStack.isEmpty()) {
            return this.getCurrentDmlStatement().getTargetTable().getTableExpression();
        }
        return null;
    }
    
    @Override
    public void visitExtractUnit(final ExtractUnit extractUnit) {
        this.appendSql(this.dialect.translateExtractField(extractUnit.getUnit()));
    }
    
    @Override
    public void visitDurationUnit(final DurationUnit unit) {
        this.appendSql(this.dialect.translateDurationField(unit.getUnit()));
    }
    
    @Override
    public void visitFormat(final Format format) {
        this.appendSql('\'');
        this.dialect.appendDatetimeFormat(this, format.getFormat());
        this.appendSql('\'');
    }
    
    @Override
    public void visitStar(final Star star) {
        this.appendSql('*');
    }
    
    @Override
    public void visitTrimSpecification(final TrimSpecification trimSpecification) {
        this.appendSql(' ');
        this.appendSql(trimSpecification.getSpecification().toSqlText());
        this.appendSql(' ');
    }
    
    @Override
    public void visitCastTarget(final CastTarget castTarget) {
        this.appendSql(getCastTypeName(castTarget, this.sessionFactory.getTypeConfiguration()));
    }
    
    @Deprecated(forRemoval = true)
    public static String getSqlTypeName(final SqlTypedMapping castTarget, final SessionFactoryImplementor factory) {
        return getSqlTypeName(castTarget, factory.getTypeConfiguration());
    }
    
    public static String getSqlTypeName(final SqlTypedMapping castTarget, final TypeConfiguration typeConfiguration) {
        if (castTarget.getColumnDefinition() != null) {
            return castTarget.getColumnDefinition();
        }
        final Size castTargetSize = castTarget.toSize();
        final DdlTypeRegistry ddlTypeRegistry = typeConfiguration.getDdlTypeRegistry();
        final BasicType<?> expressionType = (BasicType<?>)castTarget.getJdbcMapping();
        DdlType ddlType = ddlTypeRegistry.getDescriptor(expressionType.getJdbcType().getDdlTypeCode());
        if (ddlType == null) {
            ddlType = ddlTypeRegistry.getDescriptor(4);
        }
        return ddlType.getTypeName(castTargetSize, expressionType, ddlTypeRegistry);
    }
    
    @Deprecated(forRemoval = true)
    public static String getCastTypeName(final SqlTypedMapping castTarget, final SessionFactoryImplementor factory) {
        return getCastTypeName(castTarget, factory.getTypeConfiguration());
    }
    
    public static String getCastTypeName(final SqlTypedMapping castTarget, final TypeConfiguration typeConfiguration) {
        if (castTarget.getColumnDefinition() != null) {
            return castTarget.getColumnDefinition();
        }
        final Size castTargetSize = castTarget.toSize();
        final DdlTypeRegistry ddlTypeRegistry = typeConfiguration.getDdlTypeRegistry();
        final BasicType<?> expressionType = (BasicType<?>)castTarget.getJdbcMapping();
        DdlType ddlType = ddlTypeRegistry.getDescriptor(expressionType.getJdbcType().getDdlTypeCode());
        if (ddlType == null) {
            ddlType = ddlTypeRegistry.getDescriptor(4);
        }
        return ddlType.getCastTypeName(castTargetSize, expressionType, ddlTypeRegistry);
    }
    
    @Override
    public void visitDistinct(final Distinct distinct) {
        this.appendSql("distinct ");
        distinct.getExpression().accept(this);
    }
    
    @Override
    public void visitOverflow(final Overflow overflow) {
        overflow.getSeparatorExpression().accept(this);
        this.appendSql(" on overflow ");
        if (overflow.getFillerExpression() == null) {
            this.appendSql("error");
        }
        else {
            this.appendSql(" truncate ");
            overflow.getFillerExpression().accept(this);
            if (overflow.isWithCount()) {
                this.appendSql(" with count");
            }
            else {
                this.appendSql(" without count");
            }
        }
    }
    
    @Override
    public void visitParameter(final JdbcParameter jdbcParameter) {
        switch (this.getParameterRenderingMode()) {
            case NO_UNTYPED:
            case NO_PLAIN_PARAMETER: {
                this.renderCasted(jdbcParameter);
                break;
            }
            case INLINE_PARAMETERS:
            case INLINE_ALL_PARAMETERS: {
                this.renderExpressionAsLiteral(jdbcParameter, this.jdbcParameterBindings);
                break;
            }
            case WRAP_ALL_PARAMETERS: {
                this.renderWrappedParameter(jdbcParameter);
                break;
            }
            default: {
                this.visitParameterAsParameter(jdbcParameter);
                break;
            }
        }
    }
    
    protected void visitParameterAsParameter(final JdbcParameter jdbcParameter) {
        this.renderParameterAsParameter(jdbcParameter);
        this.parameterBinders.add(jdbcParameter.getParameterBinder());
        this.jdbcParameters.addParameter(jdbcParameter);
    }
    
    protected final void renderParameterAsParameter(final JdbcParameter jdbcParameter) {
        final JdbcType jdbcType = jdbcParameter.getExpressionType().getJdbcMapping(0).getJdbcType();
        assert jdbcType != null;
        this.renderParameterAsParameter(this.parameterBinders.size() + 1, jdbcParameter);
    }
    
    protected void renderWrappedParameter(final JdbcParameter jdbcParameter) {
        this.clauseStack.push(Clause.SELECT);
        try {
            this.appendSql("(select ");
            this.visitParameterAsParameter(jdbcParameter);
            this.appendSql(this.getFromDualForSelectOnly());
            this.appendSql(')');
        }
        finally {
            this.clauseStack.pop();
        }
    }
    
    protected void renderParameterAsParameter(final int position, final JdbcParameter jdbcParameter) {
        final JdbcType jdbcType = jdbcParameter.getExpressionType().getJdbcMapping(0).getJdbcType();
        assert jdbcType != null;
        final String parameterMarker = this.parameterMarkerStrategy.createMarker(position, jdbcType);
        jdbcType.appendWriteExpression(parameterMarker, this, this.dialect);
    }
    
    @Override
    public void render(final SqlAstNode sqlAstNode, final SqlAstNodeRenderingMode renderingMode) {
        final SqlAstNodeRenderingMode original = this.parameterRenderingMode;
        if (original != SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS && original != SqlAstNodeRenderingMode.WRAP_ALL_PARAMETERS) {
            this.parameterRenderingMode = renderingMode;
        }
        try {
            sqlAstNode.accept(this);
        }
        finally {
            this.parameterRenderingMode = original;
        }
    }
    
    protected void withParameterRenderingMode(final SqlAstNodeRenderingMode renderingMode, final Runnable runnable) {
        final SqlAstNodeRenderingMode original = this.parameterRenderingMode;
        if (original != SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS && original != SqlAstNodeRenderingMode.WRAP_ALL_PARAMETERS) {
            this.parameterRenderingMode = renderingMode;
        }
        try {
            runnable.run();
        }
        finally {
            this.parameterRenderingMode = original;
        }
    }
    
    @Override
    public void visitTuple(final SqlTuple tuple) {
        final boolean wrap = this.clauseStack.getCurrent() != Clause.VALUES;
        if (wrap) {
            this.appendSql('(');
        }
        this.renderCommaSeparated(tuple.getExpressions());
        if (wrap) {
            this.appendSql(')');
        }
    }
    
    protected final void renderCommaSeparated(final Iterable<? extends SqlAstNode> expressions) {
        String separator = "";
        for (final SqlAstNode expression : expressions) {
            this.appendSql(separator);
            expression.accept(this);
            separator = ",";
        }
    }
    
    protected final void renderCommaSeparatedSelectExpression(final Iterable<? extends SqlAstNode> expressions) {
        String separator = "";
        for (final SqlAstNode expression : expressions) {
            final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(expression);
            if (sqlTuple != null) {
                for (final Expression e : sqlTuple.getExpressions()) {
                    this.appendSql(separator);
                    this.renderSelectExpression(e);
                    separator = ",";
                }
            }
            else if (expression instanceof Expression) {
                this.appendSql(separator);
                this.renderSelectExpression((Expression)expression);
            }
            else {
                this.appendSql(separator);
                expression.accept(this);
            }
            separator = ",";
        }
    }
    
    protected final void renderCommaSeparatedSelectExpression(final Iterable<? extends SqlAstNode> expressions, final Iterable<String> aliases) {
        String separator = "";
        final Iterator<String> aliasIterator = aliases.iterator();
        for (final SqlAstNode expression : expressions) {
            final SqlTuple sqlTuple = SqlTupleContainer.getSqlTuple(expression);
            if (sqlTuple != null) {
                for (final Expression e : sqlTuple.getExpressions()) {
                    this.appendSql(separator);
                    this.renderSelectExpression(e);
                    separator = ",";
                }
            }
            else if (expression instanceof Expression) {
                this.appendSql(separator);
                this.renderSelectExpression((Expression)expression);
            }
            else {
                this.appendSql(separator);
                expression.accept(this);
            }
            separator = ",";
            this.append(' ');
            this.append(aliasIterator.next());
        }
    }
    
    @Override
    public void visitCollation(final Collation collation) {
        this.appendSql(collation.getCollation());
    }
    
    @Override
    public void visitSqlSelectionExpression(final SqlSelectionExpression expression) {
        if (this.dialect.supportsOrdinalSelectItemReference()) {
            this.appendSql(expression.getSelection().getJdbcResultSetIndex());
        }
        else {
            expression.getSelection().getExpression().accept(this);
        }
    }
    
    @Override
    public void visitEntityTypeLiteral(final EntityTypeLiteral expression) {
        this.appendSql(expression.getEntityTypeDescriptor().getDiscriminatorSQLValue());
    }
    
    @Override
    public void visitEmbeddableTypeLiteral(final EmbeddableTypeLiteral expression) {
        final BasicValueConverter valueConverter = expression.getJdbcMapping().getValueConverter();
        this.appendSql(DiscriminatorHelper.jdbcLiteral((valueConverter != null) ? valueConverter.toRelationalValue(expression.getEmbeddableClass()) : expression.getEmbeddableClass(), expression.getExpressionType().getSingleJdbcMapping().getJdbcLiteralFormatter(), this.getDialect()));
    }
    
    @Override
    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
        final BinaryArithmeticOperator operator = arithmeticExpression.getOperator();
        if (operator == BinaryArithmeticOperator.MODULO) {
            this.append("mod");
            this.appendSql('(');
            this.visitArithmeticOperand(arithmeticExpression.getLeftHandOperand());
            this.appendSql(',');
            this.visitArithmeticOperand(arithmeticExpression.getRightHandOperand());
            this.appendSql(')');
        }
        else {
            this.appendSql('(');
            this.visitArithmeticOperand(arithmeticExpression.getLeftHandOperand());
            this.appendSql(arithmeticExpression.getOperator().getOperatorSqlTextString());
            this.visitArithmeticOperand(arithmeticExpression.getRightHandOperand());
            this.appendSql(')');
        }
    }
    
    protected void visitArithmeticOperand(final Expression expression) {
        expression.accept(this);
    }
    
    @Override
    public void visitDuration(final Duration duration) {
        duration.getMagnitude().accept(this);
        if (!duration.getExpressionType().getJdbcMapping().getJdbcType().isInterval()) {
            this.appendSql(duration.getUnit().conversionFactor(TemporalUnit.NANOSECOND, this.dialect));
        }
    }
    
    @Override
    public void visitConversion(final Conversion conversion) {
        final Duration duration = conversion.getDuration();
        duration.getMagnitude().accept(this);
        this.appendSql(duration.getUnit().conversionFactor(conversion.getUnit(), this.dialect));
    }
    
    @Override
    public final void visitCaseSearchedExpression(final CaseSearchedExpression caseSearchedExpression) {
        this.visitCaseSearchedExpression(caseSearchedExpression, false);
    }
    
    protected void visitCaseSearchedExpression(final CaseSearchedExpression caseSearchedExpression, final boolean inSelect) {
        if (inSelect) {
            this.visitAnsiCaseSearchedExpression(caseSearchedExpression, this::renderSelectExpression);
        }
        else {
            this.visitAnsiCaseSearchedExpression(caseSearchedExpression, e -> e.accept(this));
        }
    }
    
    protected void visitAnsiCaseSearchedExpression(final CaseSearchedExpression caseSearchedExpression, final Consumer<Expression> resultRenderer) {
        this.appendSql("case");
        final SqlAstNodeRenderingMode original = this.parameterRenderingMode;
        for (final CaseSearchedExpression.WhenFragment whenFragment : caseSearchedExpression.getWhenFragments()) {
            if (original != SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS && original != SqlAstNodeRenderingMode.WRAP_ALL_PARAMETERS) {
                this.parameterRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
            }
            this.appendSql(" when ");
            whenFragment.getPredicate().accept(this);
            this.parameterRenderingMode = original;
            this.appendSql(" then ");
            resultRenderer.accept(whenFragment.getResult());
        }
        final Expression otherwise = caseSearchedExpression.getOtherwise();
        if (otherwise != null) {
            this.appendSql(" else ");
            resultRenderer.accept(otherwise);
        }
        this.appendSql(" end");
    }
    
    protected void visitDecodeCaseSearchedExpression(final CaseSearchedExpression caseSearchedExpression) {
        this.appendSql("decode( ");
        final SqlAstNodeRenderingMode original = this.parameterRenderingMode;
        final List<CaseSearchedExpression.WhenFragment> whenFragments = caseSearchedExpression.getWhenFragments();
        final int caseNumber = whenFragments.size();
        CaseSearchedExpression.WhenFragment firstWhenFragment = null;
        for (int i = 0; i < caseNumber; ++i) {
            final CaseSearchedExpression.WhenFragment whenFragment = whenFragments.get(i);
            final Predicate predicate = whenFragment.getPredicate();
            if (original != SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS && original != SqlAstNodeRenderingMode.WRAP_ALL_PARAMETERS) {
                this.parameterRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
            }
            if (i != 0) {
                this.appendSql(',');
                this.getLeftHandExpression(predicate).accept(this);
                this.parameterRenderingMode = original;
                this.appendSql(',');
                whenFragment.getResult().accept(this);
            }
            else {
                this.getLeftHandExpression(predicate).accept(this);
                firstWhenFragment = whenFragment;
            }
        }
        this.parameterRenderingMode = original;
        this.appendSql(',');
        firstWhenFragment.getResult().accept(this);
        final Expression otherwise = caseSearchedExpression.getOtherwise();
        if (otherwise != null) {
            this.appendSql(',');
            otherwise.accept(this);
        }
        this.appendSql(')');
    }
    
    @Override
    public final void visitCaseSimpleExpression(final CaseSimpleExpression caseSimpleExpression) {
        this.visitAnsiCaseSimpleExpression(caseSimpleExpression, e -> e.accept(this));
    }
    
    protected void visitCaseSimpleExpression(final CaseSimpleExpression caseSimpleExpression, final boolean inSelect) {
        if (inSelect) {
            this.visitAnsiCaseSimpleExpression(caseSimpleExpression, this::renderSelectExpression);
        }
        else {
            this.visitAnsiCaseSimpleExpression(caseSimpleExpression, e -> e.accept(this));
        }
    }
    
    protected void visitAnsiCaseSimpleExpression(final CaseSimpleExpression caseSimpleExpression, final Consumer<Expression> resultRenderer) {
        this.appendSql("case ");
        final SqlAstNodeRenderingMode original = this.parameterRenderingMode;
        if (original != SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS && original != SqlAstNodeRenderingMode.WRAP_ALL_PARAMETERS) {
            this.parameterRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
        }
        caseSimpleExpression.getFixture().accept(this);
        for (final CaseSimpleExpression.WhenFragment whenFragment : caseSimpleExpression.getWhenFragments()) {
            if (original != SqlAstNodeRenderingMode.INLINE_ALL_PARAMETERS && original != SqlAstNodeRenderingMode.WRAP_ALL_PARAMETERS) {
                this.parameterRenderingMode = SqlAstNodeRenderingMode.DEFAULT;
            }
            this.appendSql(" when ");
            whenFragment.getCheckValue().accept(this);
            this.parameterRenderingMode = original;
            this.appendSql(" then ");
            resultRenderer.accept(whenFragment.getResult());
        }
        this.parameterRenderingMode = original;
        final Expression otherwise = caseSimpleExpression.getOtherwise();
        if (otherwise != null) {
            this.appendSql(" else ");
            resultRenderer.accept(otherwise);
        }
        this.appendSql(" end");
    }
    
    protected boolean areAllResultsParameters(final CaseSearchedExpression caseSearchedExpression) {
        final List<CaseSearchedExpression.WhenFragment> whenFragments = caseSearchedExpression.getWhenFragments();
        final Expression firstResult = whenFragments.get(0).getResult();
        if (this.isParameter(firstResult)) {
            for (int i = 1; i < whenFragments.size(); ++i) {
                if (!this.isParameter(whenFragments.get(i).getResult())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    protected boolean areAllResultsParameters(final CaseSimpleExpression caseSimpleExpression) {
        final List<CaseSimpleExpression.WhenFragment> whenFragments = caseSimpleExpression.getWhenFragments();
        final Expression firstResult = whenFragments.get(0).getResult();
        if (this.isParameter(firstResult)) {
            for (int i = 1; i < whenFragments.size(); ++i) {
                if (!this.isParameter(whenFragments.get(i).getResult())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    @Override
    public void visitAny(final Any any) {
        this.appendSql("any");
        any.getSubquery().accept(this);
    }
    
    @Override
    public void visitEvery(final Every every) {
        this.appendSql("all");
        every.getSubquery().accept(this);
    }
    
    @Override
    public void visitSummarization(final Summarization every) {
    }
    
    @Override
    public void visitJdbcLiteral(final JdbcLiteral<?> jdbcLiteral) {
        this.visitLiteral(jdbcLiteral);
    }
    
    @Override
    public void visitQueryLiteral(final QueryLiteral<?> queryLiteral) {
        this.visitLiteral(queryLiteral);
    }
    
    @Override
    public <N extends Number> void visitUnparsedNumericLiteral(final UnparsedNumericLiteral<N> literal) {
        this.appendSql(literal.getUnparsedLiteralValue());
    }
    
    private void visitLiteral(final Literal literal) {
        if (literal.getLiteralValue() == null) {
            this.renderNull(literal);
        }
        else {
            this.renderLiteral(literal, false);
        }
    }
    
    protected void renderNull(final Literal literal) {
        if (this.getParameterRenderingMode() == SqlAstNodeRenderingMode.NO_UNTYPED) {
            this.renderCasted(literal);
        }
        else {
            this.appendSql("null");
        }
    }
    
    protected void renderAsLiteral(final JdbcParameter jdbcParameter, final Object literalValue) {
        if (literalValue == null) {
            this.renderNull(new QueryLiteral<Object>(null, (SqlExpressible)jdbcParameter.getExpressionType()));
        }
        else {
            assert jdbcParameter.getExpressionType().getJdbcTypeCount() == 1;
            final JdbcMapping jdbcMapping = jdbcParameter.getExpressionType().getSingleJdbcMapping();
            final JdbcLiteralFormatter<Object> literalFormatter = jdbcMapping.getJdbcLiteralFormatter();
            if (literalFormatter == null) {
                throw new IllegalArgumentException("Can't render parameter as literal, no literal formatter found");
            }
            literalFormatter.appendJdbcLiteral(this, literalValue, this.dialect, this.getWrapperOptions());
        }
    }
    
    @Override
    public void visitUnaryOperationExpression(final UnaryOperation unaryOperationExpression) {
        if (unaryOperationExpression.getOperator() == UnaryArithmeticOperator.UNARY_PLUS) {
            this.appendSql(UnaryArithmeticOperator.UNARY_PLUS.getOperatorChar());
        }
        else {
            this.appendSql(UnaryArithmeticOperator.UNARY_MINUS.getOperatorChar());
        }
        unaryOperationExpression.getOperand().accept(this);
    }
    
    @Override
    public void visitModifiedSubQueryExpression(final ModifiedSubQueryExpression expression) {
        final ModifiedSubQueryExpression.Modifier modifier = expression.getModifier();
        this.appendSql(modifier.getSqlName());
        this.appendSql(" ");
        expression.getSubQuery().accept(this);
    }
    
    @Override
    public void visitSelfRenderingPredicate(final SelfRenderingPredicate selfRenderingPredicate) {
        selfRenderingPredicate.getSelfRenderingExpression().renderToSql(this, this, this.getSessionFactory());
    }
    
    @Override
    public void visitSelfRenderingExpression(final SelfRenderingExpression expression) {
        expression.renderToSql(this, this, this.getSessionFactory());
    }
    
    @Override
    public void visitBooleanExpressionPredicate(final BooleanExpressionPredicate booleanExpressionPredicate) {
        booleanExpressionPredicate.getExpression().accept(this);
        this.appendSql('=');
        if (booleanExpressionPredicate.isNegated()) {
            this.dialect.appendBooleanValueString(this, false);
        }
        else {
            this.dialect.appendBooleanValueString(this, true);
        }
    }
    
    @Override
    public void visitBetweenPredicate(final BetweenPredicate betweenPredicate) {
        betweenPredicate.getExpression().accept(this);
        if (betweenPredicate.isNegated()) {
            this.appendSql(" not");
        }
        this.appendSql(" between ");
        betweenPredicate.getLowerBound().accept(this);
        this.appendSql(" and ");
        betweenPredicate.getUpperBound().accept(this);
    }
    
    @Override
    public void visitFilterPredicate(final FilterPredicate filterPredicate) {
        final List<FilterPredicate.FilterFragmentPredicate> filters = filterPredicate.getFragments();
        for (int i = 0; i < filters.size(); ++i) {
            final FilterPredicate.FilterFragmentPredicate filter = filters.get(i);
            this.visitFilterFragmentPredicate(filter);
            if (i + 1 < filters.size()) {
                this.appendSql(" and ");
            }
        }
    }
    
    @Override
    public void visitFilterFragmentPredicate(final FilterPredicate.FilterFragmentPredicate filter) {
        final String sqlFragment = filter.getSqlFragment();
        if (filter.getParameters() == null) {
            this.sqlBuffer.append(sqlFragment);
            return;
        }
        int lastEnd = 0;
        for (int p = 0; p < filter.getParameters().size(); ++p) {
            final FilterPredicate.FilterFragmentParameter parameter = filter.getParameters().get(p);
            lastEnd = this.processFilterParameter(parameter, sqlFragment, lastEnd);
        }
        if (lastEnd < sqlFragment.length()) {
            this.appendSql(sqlFragment.substring(lastEnd));
        }
    }
    
    private int processFilterParameter(final FilterPredicate.FilterFragmentParameter parameter, final String sqlFragment, final int startPosition) {
        final String marker = ":" + parameter.getFilterName() + "." + parameter.getParameterName();
        final int markerStart = sqlFragment.indexOf(marker, startPosition);
        this.appendSql(sqlFragment.substring(startPosition, markerStart));
        final Object value = parameter.getValue();
        final JdbcMapping valueMapping = parameter.getValueMapping();
        if (value instanceof Iterable && !valueMapping.getJavaTypeDescriptor().isInstance(value)) {
            this.processIterableFilterParameterValue(valueMapping, ((Iterable)value).iterator());
        }
        else {
            this.processSingularFilterParameterValue(valueMapping, value);
        }
        return markerStart + marker.length();
    }
    
    private void processSingularFilterParameterValue(final JdbcMapping valueMapping, final Object value) {
        this.visitParameterAsParameter(new FilterJdbcParameter(valueMapping, value));
    }
    
    private void processIterableFilterParameterValue(final JdbcMapping valueMapping, final Iterator<?> iterator) {
        while (iterator.hasNext()) {
            final Object element = iterator.next();
            this.processSingularFilterParameterValue(valueMapping, element);
            if (iterator.hasNext()) {
                this.appendSql(",");
            }
        }
    }
    
    @Override
    public void visitSqlFragmentPredicate(final SqlFragmentPredicate predicate) {
        assert StringHelper.isNotEmpty(predicate.getSqlFragment());
        this.appendSql(predicate.getSqlFragment());
    }
    
    @Override
    public void visitGroupedPredicate(final GroupedPredicate groupedPredicate) {
        if (groupedPredicate.isEmpty()) {
            return;
        }
        this.appendSql('(');
        groupedPredicate.getSubPredicate().accept(this);
        this.appendSql(')');
    }
    
    @Override
    public void visitInListPredicate(final InListPredicate inListPredicate) {
        final List<Expression> listExpressions = inListPredicate.getListExpressions();
        if (listExpressions.isEmpty()) {
            this.appendSql("1=" + (inListPredicate.isNegated() ? "1" : "0"));
            return;
        }
        Function<Expression, Expression> itemAccessor = Function.identity();
        final SqlTuple lhsTuple;
        if ((lhsTuple = SqlTupleContainer.getSqlTuple(inListPredicate.getTestExpression())) != null) {
            if (lhsTuple.getExpressions().size() == 1) {
                final Expression listExpression;
                itemAccessor = (Function<Expression, Expression>)(listExpression -> (Expression)SqlTupleContainer.getSqlTuple(listExpression).getExpressions().get(0));
            }
            else if (!this.supportsRowValueConstructorSyntaxInInList()) {
                final ComparisonOperator comparisonOperator = inListPredicate.isNegated() ? ComparisonOperator.NOT_EQUAL : ComparisonOperator.EQUAL;
                if (this.supportsRowValueConstructorSyntaxInInSubQuery() && this.dialect.supportsUnionAll()) {
                    inListPredicate.getTestExpression().accept(this);
                    if (inListPredicate.isNegated()) {
                        this.appendSql(" not");
                    }
                    this.appendSql(" in (");
                    String separator = "";
                    for (final Expression expression : listExpressions) {
                        this.appendSql(separator);
                        this.renderExpressionsAsSubquery(SqlTupleContainer.getSqlTuple(expression).getExpressions());
                        separator = " union all ";
                    }
                    this.appendSql(')');
                }
                else {
                    String separator = "";
                    this.appendSql('(');
                    for (final Expression expression : listExpressions) {
                        this.appendSql(separator);
                        this.emulateTupleComparison(lhsTuple.getExpressions(), SqlTupleContainer.getSqlTuple(expression).getExpressions(), comparisonOperator, true);
                        separator = " or ";
                    }
                    this.appendSql(')');
                }
                return;
            }
        }
        int bindValueCountWithPadding;
        final int bindValueCount = bindValueCountWithPadding = listExpressions.size();
        int inExprLimit = this.dialect.getInExpressionCountLimit();
        if (this.getSessionFactory().getSessionFactoryOptions().inClauseParameterPaddingEnabled()) {
            bindValueCountWithPadding = addPadding(bindValueCount, inExprLimit);
        }
        final boolean parenthesis = !inListPredicate.isNegated() && inExprLimit > 0 && listExpressions.size() > inExprLimit;
        if (parenthesis) {
            this.appendSql('(');
        }
        inListPredicate.getTestExpression().accept(this);
        if (inListPredicate.isNegated()) {
            this.appendSql(" not");
        }
        this.appendSql(" in (");
        String separator2 = "";
        final Iterator<Expression> iterator = listExpressions.iterator();
        Expression listExpression = null;
        for (int clauseItemNumber = 0, i = 0; i < bindValueCountWithPadding; ++i, ++clauseItemNumber) {
            if (inExprLimit > 0 && inExprLimit == clauseItemNumber) {
                clauseItemNumber = 0;
                this.appendInClauseSeparator(inListPredicate);
                separator2 = "";
            }
            if (iterator.hasNext()) {
                listExpression = itemAccessor.apply(iterator.next());
            }
            assert listExpression != null;
            this.appendSql(separator2);
            listExpression.accept(this);
            separator2 = ",";
            if (!(listExpression instanceof JdbcParameter) && !(listExpression instanceof SqmParameterInterpretation) && !(listExpression instanceof Literal)) {
                inExprLimit = 0;
                bindValueCountWithPadding = bindValueCount;
            }
        }
        this.appendSql(')');
        if (parenthesis) {
            this.appendSql(')');
        }
    }
    
    private void appendInClauseSeparator(final InListPredicate inListPredicate) {
        this.appendSql(')');
        this.appendSql(inListPredicate.isNegated() ? " and " : " or ");
        inListPredicate.getTestExpression().accept(this);
        if (inListPredicate.isNegated()) {
            this.appendSql(" not");
        }
        this.appendSql(" in ");
        this.appendSql('(');
    }
    
    private static int addPadding(final int bindValueCount, final int inExprLimit) {
        final int ceilingPowerOfTwo = MathHelper.ceilingPowerOfTwo(bindValueCount);
        if (inExprLimit <= 0 || ceilingPowerOfTwo <= inExprLimit) {
            return ceilingPowerOfTwo;
        }
        final int numberOfInClauses = MathHelper.divideRoundingUp(bindValueCount, inExprLimit);
        final int numberOfInClausesWithPadding = MathHelper.ceilingPowerOfTwo(numberOfInClauses);
        return numberOfInClausesWithPadding * inExprLimit;
    }
    
    @Override
    public void visitInArrayPredicate(final InArrayPredicate inArrayPredicate) {
        this.sqlBuffer.append("array_contains(");
        inArrayPredicate.getArrayParameter().accept(this);
        this.sqlBuffer.append(",");
        inArrayPredicate.getTestExpression().accept(this);
        this.sqlBuffer.append(')');
    }
    
    @Override
    public void visitInSubQueryPredicate(final InSubQueryPredicate inSubQueryPredicate) {
        final SqlTuple lhsTuple;
        if ((lhsTuple = SqlTupleContainer.getSqlTuple(inSubQueryPredicate.getTestExpression())) != null) {
            if (lhsTuple.getExpressions().size() == 1) {
                ((Expression)lhsTuple.getExpressions().get(0)).accept(this);
                if (inSubQueryPredicate.isNegated()) {
                    this.appendSql(" not");
                }
                this.appendSql(" in ");
                inSubQueryPredicate.getSubQuery().accept(this);
            }
            else if (!this.supportsRowValueConstructorSyntaxInInSubQuery()) {
                this.emulateSubQueryRelationalRestrictionPredicate(inSubQueryPredicate, inSubQueryPredicate.isNegated(), inSubQueryPredicate.getSubQuery(), lhsTuple, this::renderSelectTupleComparison, ComparisonOperator.EQUAL);
            }
            else {
                inSubQueryPredicate.getTestExpression().accept(this);
                if (inSubQueryPredicate.isNegated()) {
                    this.appendSql(" not");
                }
                this.appendSql(" in ");
                inSubQueryPredicate.getSubQuery().accept(this);
            }
        }
        else {
            inSubQueryPredicate.getTestExpression().accept(this);
            if (inSubQueryPredicate.isNegated()) {
                this.appendSql(" not");
            }
            this.appendSql(" in ");
            inSubQueryPredicate.getSubQuery().accept(this);
        }
    }
    
    protected <X extends Expression> void emulateSubQueryRelationalRestrictionPredicate(final Predicate predicate, final boolean negated, final SelectStatement selectStatement, final X lhsTuple, final SubQueryRelationalRestrictionEmulationRenderer<X> renderer, final ComparisonOperator tupleComparisonOperator) {
        final QueryPart queryPart = selectStatement.getQueryPart();
        if (queryPart instanceof QuerySpec && queryPart.getFetchClauseExpression() == null && queryPart.getOffsetClauseExpression() == null) {
            final QuerySpec subQuery = (QuerySpec)queryPart;
            if (negated) {
                this.appendSql("not ");
            }
            final QueryPart queryPartForRowNumbering = this.queryPartForRowNumbering;
            final int queryPartForRowNumberingClauseDepth = this.queryPartForRowNumberingClauseDepth;
            final boolean needsSelectAliases = this.needsSelectAliases;
            try {
                this.queryPartForRowNumbering = null;
                this.queryPartForRowNumberingClauseDepth = -1;
                this.needsSelectAliases = false;
                this.queryPartStack.push(subQuery);
                this.appendSql("exists (");
                if (!subQuery.getGroupByClauseExpressions().isEmpty() || subQuery.getHavingClauseRestrictions() != null) {
                    this.visitSelectClause(subQuery.getSelectClause());
                    this.visitFromClause(subQuery.getFromClause());
                    this.visitWhereClause(subQuery.getWhereClauseRestrictions());
                    this.visitGroupByClause(subQuery, SelectItemReferenceStrategy.EXPRESSION);
                    this.appendSql(" having ");
                    this.clauseStack.push(Clause.HAVING);
                    try {
                        renderer.renderComparison(subQuery.getSelectClause().getSqlSelections(), lhsTuple, tupleComparisonOperator);
                        final Predicate havingClauseRestrictions = subQuery.getHavingClauseRestrictions();
                        if (havingClauseRestrictions != null) {
                            this.appendSql(" and (");
                            havingClauseRestrictions.accept(this);
                            this.appendSql(')');
                        }
                    }
                    finally {
                        this.clauseStack.pop();
                    }
                }
                else {
                    this.appendSql("select 1");
                    this.visitFromClause(subQuery.getFromClause());
                    this.appendSql(" where ");
                    this.clauseStack.push(Clause.WHERE);
                    try {
                        renderer.renderComparison(subQuery.getSelectClause().getSqlSelections(), lhsTuple, tupleComparisonOperator);
                        final Predicate whereClauseRestrictions = subQuery.getWhereClauseRestrictions();
                        if (whereClauseRestrictions != null) {
                            this.appendSql(" and (");
                            whereClauseRestrictions.accept(this);
                            this.appendSql(')');
                        }
                    }
                    finally {
                        this.clauseStack.pop();
                    }
                }
                this.appendSql(')');
            }
            finally {
                this.queryPartStack.pop();
                this.queryPartForRowNumbering = queryPartForRowNumbering;
                this.queryPartForRowNumberingClauseDepth = queryPartForRowNumberingClauseDepth;
                this.needsSelectAliases = needsSelectAliases;
            }
            return;
        }
        throw new IllegalArgumentException("Can't emulate IN predicate with tuples and limit/offset or set operations: " + predicate);
    }
    
    protected void emulateQuantifiedTupleSubQueryPredicate(final Predicate predicate, final SelectStatement selectStatement, final SqlTuple lhsTuple, final ComparisonOperator tupleComparisonOperator) {
        final QueryPart queryPart = selectStatement.getQueryPart();
        if (queryPart instanceof QuerySpec && queryPart.getFetchClauseExpression() == null && queryPart.getOffsetClauseExpression() == null) {
            final QuerySpec subQuery = (QuerySpec)queryPart;
            lhsTuple.accept(this);
            this.appendSql(tupleComparisonOperator.sqlText());
            final QueryPart queryPartForRowNumbering = this.queryPartForRowNumbering;
            final int queryPartForRowNumberingClauseDepth = this.queryPartForRowNumberingClauseDepth;
            final boolean needsSelectAliases = this.needsSelectAliases;
            try {
                this.queryPartForRowNumbering = null;
                this.queryPartForRowNumberingClauseDepth = -1;
                this.needsSelectAliases = false;
                this.queryPartStack.push(subQuery);
                this.appendSql('(');
                this.visitSelectClause(subQuery.getSelectClause());
                this.visitFromClause(subQuery.getFromClause());
                this.visitWhereClause(subQuery.getWhereClauseRestrictions());
                this.visitGroupByClause(subQuery, this.dialect.getGroupBySelectItemReferenceStrategy());
                this.visitHavingClause(subQuery);
                this.appendSql(" order by ");
                final List<SqlSelection> sqlSelections = subQuery.getSelectClause().getSqlSelections();
                String order;
                if (tupleComparisonOperator == ComparisonOperator.LESS_THAN || tupleComparisonOperator == ComparisonOperator.LESS_THAN_OR_EQUAL) {
                    order = "";
                }
                else {
                    order = " desc";
                }
                this.appendSql('1');
                this.appendSql(order);
                for (int i = 1; i < sqlSelections.size(); ++i) {
                    this.appendSql(',');
                    this.appendSql(i + 1);
                    this.appendSql(order);
                }
                this.renderFetch(new QueryLiteral<Object>((Object)1, this.getIntegerType()), null, FetchClauseType.ROWS_ONLY);
                this.appendSql(')');
            }
            finally {
                this.queryPartStack.pop();
                this.queryPartForRowNumbering = queryPartForRowNumbering;
                this.queryPartForRowNumberingClauseDepth = queryPartForRowNumberingClauseDepth;
                this.needsSelectAliases = needsSelectAliases;
            }
            return;
        }
        throw new IllegalArgumentException("Can't emulate in predicate with tuples and limit/offset or set operations: " + predicate);
    }
    
    @Override
    public void visitExistsPredicate(final ExistsPredicate existsPredicate) {
        if (existsPredicate.isNegated()) {
            this.appendSql("not ");
        }
        this.appendSql("exists");
        existsPredicate.getExpression().accept(this);
    }
    
    @Override
    public void visitJunction(final Junction junction) {
        if (junction.isEmpty()) {
            return;
        }
        final Junction.Nature nature = junction.getNature();
        final String separator = (nature == Junction.Nature.CONJUNCTION) ? " and " : " or ";
        final List<Predicate> predicates = junction.getPredicates();
        this.visitJunctionPredicate(nature, predicates.get(0));
        for (int i = 1; i < predicates.size(); ++i) {
            this.appendSql(separator);
            this.visitJunctionPredicate(nature, predicates.get(i));
        }
    }
    
    private void visitJunctionPredicate(final Junction.Nature nature, final Predicate p) {
        if (p instanceof Junction) {
            final Junction junction = (Junction)p;
            if (nature == junction.getNature() || nature == Junction.Nature.DISJUNCTION) {
                p.accept(this);
            }
            else {
                this.appendSql('(');
                p.accept(this);
                this.appendSql(')');
            }
        }
        else {
            p.accept(this);
        }
    }
    
    @Override
    public void visitLikePredicate(final LikePredicate likePredicate) {
        if (likePredicate.isCaseSensitive()) {
            likePredicate.getMatchExpression().accept(this);
            if (likePredicate.isNegated()) {
                this.appendSql(" not");
            }
            this.appendSql(" like ");
            likePredicate.getPattern().accept(this);
            if (likePredicate.getEscapeCharacter() != null) {
                this.appendSql(" escape ");
                likePredicate.getEscapeCharacter().accept(this);
            }
        }
        else if (this.dialect.supportsCaseInsensitiveLike()) {
            likePredicate.getMatchExpression().accept(this);
            if (likePredicate.isNegated()) {
                this.appendSql(" not");
            }
            this.appendSql(' ');
            this.appendSql(this.dialect.getCaseInsensitiveLike());
            this.appendSql(' ');
            likePredicate.getPattern().accept(this);
            if (likePredicate.getEscapeCharacter() != null) {
                this.appendSql(" escape ");
                likePredicate.getEscapeCharacter().accept(this);
            }
        }
        else {
            this.renderCaseInsensitiveLikeEmulation(likePredicate.getMatchExpression(), likePredicate.getPattern(), likePredicate.getEscapeCharacter(), likePredicate.isNegated());
        }
    }
    
    protected void renderCaseInsensitiveLikeEmulation(final Expression lhs, final Expression rhs, final Expression escapeCharacter, final boolean negated) {
        this.appendSql(this.dialect.getLowercaseFunction());
        this.appendSql('(');
        lhs.accept(this);
        this.appendSql(')');
        if (negated) {
            this.appendSql(" not");
        }
        this.appendSql(" like ");
        this.appendSql(this.dialect.getLowercaseFunction());
        this.appendSql('(');
        rhs.accept(this);
        this.appendSql(')');
        if (escapeCharacter != null) {
            this.appendSql(" escape ");
            escapeCharacter.accept(this);
        }
    }
    
    protected void renderBackslashEscapedLikePattern(final Expression pattern, final Expression escapeCharacter, final boolean noBackslashEscapes) {
        boolean isExplicitEscape = false;
        if (escapeCharacter instanceof Literal) {
            final Object literalValue = ((Literal)escapeCharacter).getLiteralValue();
            isExplicitEscape = (literalValue != null && !literalValue.toString().equals(""));
        }
        if (isExplicitEscape) {
            pattern.accept(this);
        }
        else if (pattern instanceof Literal) {
            final Object literalValue = ((Literal)pattern).getLiteralValue();
            if (literalValue == null) {
                pattern.accept(this);
            }
            else {
                this.appendBackslashEscapedLikeLiteral(this, literalValue.toString(), noBackslashEscapes);
            }
        }
        else {
            this.appendSql("replace");
            this.appendSql('(');
            pattern.accept(this);
            if (noBackslashEscapes) {
                this.appendSql(",'\\','\\\\'");
            }
            else {
                this.appendSql(",'\\\\','\\\\\\\\'");
            }
            this.appendSql(')');
        }
    }
    
    protected void appendBackslashEscapedLikeLiteral(final SqlAppender appender, final String literal, final boolean noBackslashEscapes) {
        appender.appendSql('\'');
        for (int i = 0; i < literal.length(); ++i) {
            final char c = literal.charAt(i);
            switch (c) {
                case '\'': {
                    appender.appendSql('\'');
                    break;
                }
                case '\\': {
                    if (noBackslashEscapes) {
                        appender.appendSql('\\');
                        break;
                    }
                    appender.appendSql("\\\\\\");
                    break;
                }
            }
            appender.appendSql(c);
        }
        appender.appendSql('\'');
    }
    
    @Override
    public void visitNegatedPredicate(final NegatedPredicate negatedPredicate) {
        if (negatedPredicate.isEmpty()) {
            return;
        }
        this.appendSql("not(");
        negatedPredicate.getPredicate().accept(this);
        this.appendSql(')');
    }
    
    @Override
    public void visitNullnessPredicate(final NullnessPredicate nullnessPredicate) {
        final Expression expression = nullnessPredicate.getExpression();
        final String predicateValue = nullnessPredicate.isNegated() ? " is not null" : " is null";
        final SqlTuple tuple;
        if ((tuple = SqlTupleContainer.getSqlTuple(expression)) != null) {
            String separator = "";
            if (nullnessPredicate.isNegated() && expression.getExpressionType() instanceof AttributeMapping) {
                this.appendSql('(');
                for (final Expression exp : tuple.getExpressions()) {
                    this.appendSql(separator);
                    exp.accept(this);
                    this.appendSql(predicateValue);
                    separator = " or ";
                }
                this.appendSql(')');
            }
            else {
                for (final Expression exp : tuple.getExpressions()) {
                    this.appendSql(separator);
                    exp.accept(this);
                    this.appendSql(predicateValue);
                    separator = " and ";
                }
            }
            return;
        }
        expression.accept(this);
        this.appendSql(predicateValue);
    }
    
    @Override
    public void visitThruthnessPredicate(final ThruthnessPredicate thruthnessPredicate) {
        if (this.dialect.supportsIsTrue()) {
            thruthnessPredicate.getExpression().accept(this);
            this.appendSql(" is ");
            if (thruthnessPredicate.isNegated()) {
                this.appendSql("not ");
            }
            this.appendSql(thruthnessPredicate.getBooleanValue());
        }
        else {
            final String literalTrue = this.dialect.toBooleanValueString(true);
            final String literalFalse = this.dialect.toBooleanValueString(false);
            this.appendSql("(case ");
            thruthnessPredicate.getExpression().accept(this);
            this.appendSql(" when ");
            this.appendSql(thruthnessPredicate.getBooleanValue() ? literalTrue : literalFalse);
            this.appendSql(" then ");
            this.appendSql(thruthnessPredicate.isNegated() ? literalFalse : literalTrue);
            this.appendSql(" when ");
            this.appendSql(thruthnessPredicate.getBooleanValue() ? literalFalse : literalTrue);
            this.appendSql(" then ");
            this.appendSql(thruthnessPredicate.isNegated() ? literalTrue : literalFalse);
            this.appendSql(" else ");
            this.appendSql(thruthnessPredicate.isNegated() ? literalTrue : literalFalse);
            this.appendSql(" end = ");
            this.appendSql(literalTrue);
            this.appendSql(")");
        }
    }
    
    @Override
    public void visitRelationalPredicate(final ComparisonPredicate comparisonPredicate) {
        final SqlTuple lhsTuple;
        if ((lhsTuple = SqlTupleContainer.getSqlTuple(comparisonPredicate.getLeftHandExpression())) != null) {
            final Expression rhsExpression = comparisonPredicate.getRightHandExpression();
            SelectStatement subquery;
            boolean all;
            if (rhsExpression instanceof SelectStatement) {
                subquery = (SelectStatement)rhsExpression;
                all = true;
            }
            else if (rhsExpression instanceof Every) {
                subquery = ((Every)rhsExpression).getSubquery();
                all = true;
            }
            else if (rhsExpression instanceof Any) {
                subquery = ((Any)rhsExpression).getSubquery();
                all = false;
            }
            else {
                subquery = null;
                all = false;
            }
            final ComparisonOperator operator = comparisonPredicate.getOperator();
            if (lhsTuple.getExpressions().size() == 1) {
                if (subquery == null) {
                    this.renderComparison((Expression)lhsTuple.getExpressions().get(0), operator, (Expression)SqlTupleContainer.getSqlTuple(comparisonPredicate.getRightHandExpression()).getExpressions().get(0));
                }
                else {
                    this.renderComparison((Expression)lhsTuple.getExpressions().get(0), operator, rhsExpression);
                }
            }
            else if (subquery != null && !this.supportsRowValueConstructorSyntaxInQuantifiedPredicates()) {
                if (!this.needsTupleComparisonEmulation(operator) && all) {
                    switch (operator) {
                        case LESS_THAN_OR_EQUAL:
                        case GREATER_THAN_OR_EQUAL:
                        case LESS_THAN:
                        case GREATER_THAN: {
                            this.emulateQuantifiedTupleSubQueryPredicate(comparisonPredicate, subquery, lhsTuple, operator);
                            return;
                        }
                        case DISTINCT_FROM:
                        case NOT_DISTINCT_FROM:
                        case EQUAL:
                        case NOT_EQUAL: {
                            if (this.isFetchFirstRowOnly(subquery.getQueryPart())) {
                                this.renderComparison(lhsTuple, operator, subquery);
                                return;
                            }
                            break;
                        }
                    }
                }
                this.emulateSubQueryRelationalRestrictionPredicate(comparisonPredicate, all, subquery, lhsTuple, this::renderSelectTupleComparison, all ? operator.negated() : operator);
            }
            else if (this.needsTupleComparisonEmulation(operator)) {
                final SqlTuple rhsTuple = SqlTupleContainer.getSqlTuple(rhsExpression);
                assert rhsTuple != null;
                if ((operator == ComparisonOperator.EQUAL || operator == ComparisonOperator.NOT_EQUAL) && this.supportsRowValueConstructorSyntaxInInList()) {
                    comparisonPredicate.getLeftHandExpression().accept(this);
                    if (operator == ComparisonOperator.NOT_EQUAL) {
                        this.appendSql(" not");
                    }
                    this.appendSql(" in (");
                    rhsTuple.accept(this);
                    this.appendSql(')');
                }
                else {
                    this.emulateTupleComparison(lhsTuple.getExpressions(), rhsTuple.getExpressions(), operator, true);
                }
            }
            else {
                this.renderComparison(comparisonPredicate.getLeftHandExpression(), operator, rhsExpression);
            }
        }
        else {
            final SqlTuple rhsTuple;
            if ((rhsTuple = SqlTupleContainer.getSqlTuple(comparisonPredicate.getRightHandExpression())) != null) {
                final Expression lhsExpression = comparisonPredicate.getLeftHandExpression();
                if (!(lhsExpression instanceof SqlTupleContainer) && (!(lhsExpression instanceof SelectStatement) || !(((SelectStatement)lhsExpression).getQueryPart() instanceof QueryGroup))) {
                    throw new IllegalStateException("Unsupported tuple comparison combination. LHS is neither a tuple nor a tuple subquery but RHS is a tuple: " + comparisonPredicate);
                }
                if (rhsTuple.getExpressions().size() == 1) {
                    this.renderComparison(lhsExpression, comparisonPredicate.getOperator(), (Expression)rhsTuple.getExpressions().get(0));
                }
                else if (!this.needsTupleComparisonEmulation(comparisonPredicate.getOperator())) {
                    this.renderComparison(lhsExpression, comparisonPredicate.getOperator(), comparisonPredicate.getRightHandExpression());
                }
                else {
                    this.emulateSubQueryRelationalRestrictionPredicate(comparisonPredicate, false, (SelectStatement)lhsExpression, rhsTuple, this::renderSelectTupleComparison, comparisonPredicate.getOperator().invert());
                }
            }
            else {
                this.renderComparison(comparisonPredicate.getLeftHandExpression(), comparisonPredicate.getOperator(), comparisonPredicate.getRightHandExpression());
            }
        }
    }
    
    private boolean needsTupleComparisonEmulation(final ComparisonOperator operator) {
        if (!this.supportsRowValueConstructorSyntax()) {
            return true;
        }
        switch (operator) {
            case LESS_THAN_OR_EQUAL:
            case GREATER_THAN_OR_EQUAL:
            case LESS_THAN:
            case GREATER_THAN: {
                return !this.supportsRowValueConstructorGtLtSyntax();
            }
            case DISTINCT_FROM:
            case NOT_DISTINCT_FROM: {
                return !this.supportsRowValueConstructorDistinctFromSyntax();
            }
            default: {
                return false;
            }
        }
    }
    
    protected boolean supportsQuantifiedPredicates() {
        return true;
    }
    
    protected boolean supportsDistinctFromPredicate() {
        return this.dialect.supportsDistinctFromPredicate();
    }
    
    protected boolean supportsRowValueConstructorSyntax() {
        return true;
    }
    
    protected boolean supportsRowValueConstructorGtLtSyntax() {
        return this.supportsRowValueConstructorSyntax();
    }
    
    protected boolean supportsRowValueConstructorDistinctFromSyntax() {
        return this.supportsRowValueConstructorSyntax() && this.supportsDistinctFromPredicate();
    }
    
    protected boolean supportsRowValueConstructorSyntaxInSet() {
        return this.supportsRowValueConstructorSyntax();
    }
    
    protected boolean supportsRowValueConstructorSyntaxInQuantifiedPredicates() {
        return true;
    }
    
    protected boolean supportsRowValueConstructorSyntaxInInList() {
        return true;
    }
    
    protected boolean supportsRowValueConstructorSyntaxInInSubQuery() {
        return this.supportsRowValueConstructorSyntaxInInList();
    }
    
    protected boolean supportsJoinInMutationStatementSubquery() {
        return true;
    }
    
    @Deprecated(forRemoval = true)
    protected String getFromDual() {
        return " from " + this.getDual() + " d_";
    }
    
    protected String getDual() {
        return this.dialect.getDual();
    }
    
    protected String getFromDualForSelectOnly() {
        return this.dialect.getFromDualForSelectOnly();
    }
    
    private T translateTableMutation(final TableMutation<?> mutation) {
        mutation.accept(this);
        return (T)mutation.createMutationOperation(this.getSql(), this.parameterBinders);
    }
    
    @Override
    public void visitStandardTableInsert(final TableInsertStandard tableInsert) {
        this.getCurrentClauseStack().push(Clause.INSERT);
        try {
            this.renderInsertInto(tableInsert);
            if (tableInsert.getNumberOfReturningColumns() > 0) {
                Objects.requireNonNull(tableInsert);
                this.visitReturningColumns(tableInsert::getReturningColumns);
            }
        }
        finally {
            this.getCurrentClauseStack().pop();
        }
    }
    
    private void renderInsertInto(final TableInsertStandard tableInsert) {
        this.applySqlComment(tableInsert.getMutationComment());
        if (tableInsert.getNumberOfValueBindings() == 0) {
            this.renderInsertIntoNoColumns(tableInsert);
            return;
        }
        this.renderIntoIntoAndTable(tableInsert);
        tableInsert.forEachValueBinding((columnPosition, columnValueBinding) -> {
            if (columnPosition == 0) {
                this.sqlBuffer.append('(');
            }
            else {
                this.sqlBuffer.append(',');
            }
            this.sqlBuffer.append(columnValueBinding.getColumnReference().getColumnExpression());
            return;
        });
        this.getCurrentClauseStack().push(Clause.VALUES);
        try {
            this.sqlBuffer.append(") values (");
            tableInsert.forEachValueBinding((columnPosition, columnValueBinding) -> {
                if (columnPosition > 0) {
                    this.sqlBuffer.append(',');
                }
                columnValueBinding.getValueExpression().accept(this);
                return;
            });
        }
        finally {
            this.getCurrentClauseStack().pop();
        }
        this.sqlBuffer.append(")");
    }
    
    protected void renderIntoIntoAndTable(final TableInsertStandard tableInsert) {
        this.sqlBuffer.append("insert into ");
        this.appendSql(tableInsert.getMutatingTable().getTableName());
        this.registerAffectedTable(tableInsert.getMutatingTable().getTableName());
        this.sqlBuffer.append(' ');
    }
    
    protected void renderInsertIntoNoColumns(final TableInsertStandard tableInsert) {
        this.renderIntoIntoAndTable(tableInsert);
        this.sqlBuffer.append(this.dialect.getNoColumnsInsertString());
    }
    
    @Override
    public void visitCustomTableInsert(final TableInsertCustomSql tableInsert) {
        assert this.sqlBuffer.toString().isEmpty();
        this.sqlBuffer.append(tableInsert.getCustomSql());
        tableInsert.forEachParameter(this::applyParameter);
    }
    
    @Override
    public void visitStandardTableUpdate(final TableUpdateStandard tableUpdate) {
        this.getCurrentClauseStack().push(Clause.UPDATE);
        try {
            this.visitTableUpdate(tableUpdate);
            if (tableUpdate.getWhereFragment() != null) {
                this.sqlBuffer.append(" and (").append(tableUpdate.getWhereFragment()).append(")");
            }
            if (tableUpdate.getNumberOfReturningColumns() > 0) {
                Objects.requireNonNull(tableUpdate);
                this.visitReturningColumns(tableUpdate::getReturningColumns);
            }
        }
        finally {
            this.getCurrentClauseStack().pop();
        }
    }
    
    @Override
    public void visitOptionalTableUpdate(final OptionalTableUpdate tableUpdate) {
        this.getCurrentClauseStack().push(Clause.UPDATE);
        try {
            this.visitTableUpdate(tableUpdate);
        }
        finally {
            this.getCurrentClauseStack().pop();
        }
    }
    
    private void visitTableUpdate(final RestrictedTableMutation<? extends MutationOperation> tableUpdate) {
        this.applySqlComment(tableUpdate.getMutationComment());
        this.sqlBuffer.append("update ");
        this.appendSql(tableUpdate.getMutatingTable().getTableName());
        this.registerAffectedTable(tableUpdate.getMutatingTable().getTableName());
        this.getCurrentClauseStack().push(Clause.SET);
        try {
            this.sqlBuffer.append(" set");
            tableUpdate.forEachValueBinding((columnPosition, columnValueBinding) -> {
                if (columnPosition == 0) {
                    this.sqlBuffer.append(' ');
                }
                else {
                    this.sqlBuffer.append(',');
                }
                this.sqlBuffer.append(columnValueBinding.getColumnReference().getColumnExpression());
                this.sqlBuffer.append('=');
                columnValueBinding.getValueExpression().accept(this);
                return;
            });
        }
        finally {
            this.getCurrentClauseStack().pop();
        }
        this.getCurrentClauseStack().push(Clause.WHERE);
        try {
            this.sqlBuffer.append(" where");
            tableUpdate.forEachKeyBinding((position, columnValueBinding) -> {
                if (position == 0) {
                    this.sqlBuffer.append(' ');
                }
                else {
                    this.sqlBuffer.append(" and ");
                }
                this.sqlBuffer.append(columnValueBinding.getColumnReference().getColumnExpression());
                this.sqlBuffer.append('=');
                columnValueBinding.getValueExpression().accept(this);
                return;
            });
            if (tableUpdate.getNumberOfOptimisticLockBindings() > 0) {
                tableUpdate.forEachOptimisticLockBinding((position, columnValueBinding) -> {
                    this.sqlBuffer.append(" and ");
                    this.sqlBuffer.append(columnValueBinding.getColumnReference().getColumnExpression());
                    if (columnValueBinding.getValueExpression() == null) {
                        this.sqlBuffer.append(" is null");
                    }
                    else {
                        this.sqlBuffer.append("=");
                        columnValueBinding.getValueExpression().accept(this);
                    }
                });
            }
        }
        finally {
            this.getCurrentClauseStack().pop();
        }
    }
    
    private void applySqlComment(final String comment) {
        if (this.sessionFactory.getSessionFactoryOptions().isCommentsEnabled() && comment != null) {
            this.appendSql("/* ");
            this.appendSql(Dialect.escapeComment(comment));
            this.appendSql(" */");
        }
    }
    
    @Override
    public void visitCustomTableUpdate(final TableUpdateCustomSql tableUpdate) {
        assert this.sqlBuffer.toString().isEmpty();
        this.sqlBuffer.append(tableUpdate.getCustomSql());
        tableUpdate.forEachParameter(this::applyParameter);
    }
    
    @Override
    public void visitStandardTableDelete(final TableDeleteStandard tableDelete) {
        this.getCurrentClauseStack().push(Clause.DELETE);
        try {
            this.applySqlComment(tableDelete.getMutationComment());
            this.sqlBuffer.append("delete from ");
            this.appendSql(tableDelete.getMutatingTable().getTableName());
            this.registerAffectedTable(tableDelete.getMutatingTable().getTableName());
            this.getCurrentClauseStack().push(Clause.WHERE);
            try {
                this.sqlBuffer.append(" where ");
                tableDelete.forEachKeyBinding((columnPosition, columnValueBinding) -> {
                    this.sqlBuffer.append(columnValueBinding.getColumnReference().getColumnExpression());
                    this.sqlBuffer.append("=");
                    columnValueBinding.getValueExpression().accept(this);
                    if (columnPosition < tableDelete.getNumberOfKeyBindings() - 1) {
                        this.sqlBuffer.append(" and ");
                    }
                    return;
                });
                if (tableDelete.getNumberOfOptimisticLockBindings() > 0) {
                    this.sqlBuffer.append(" and ");
                    tableDelete.forEachOptimisticLockBinding((columnPosition, columnValueBinding) -> {
                        this.sqlBuffer.append(columnValueBinding.getColumnReference().getColumnExpression());
                        if (columnValueBinding.getValueExpression() == null) {
                            this.sqlBuffer.append(" is null");
                        }
                        else {
                            this.sqlBuffer.append("=");
                            columnValueBinding.getValueExpression().accept(this);
                        }
                        if (columnPosition < tableDelete.getNumberOfOptimisticLockBindings() - 1) {
                            this.sqlBuffer.append(" and ");
                        }
                        return;
                    });
                }
                if (tableDelete.getWhereFragment() != null) {
                    this.sqlBuffer.append(" and (").append(tableDelete.getWhereFragment()).append(")");
                }
            }
            finally {
                this.getCurrentClauseStack().pop();
            }
        }
        finally {
            this.getCurrentClauseStack().pop();
        }
    }
    
    @Override
    public void visitCustomTableDelete(final TableDeleteCustomSql tableDelete) {
        assert this.sqlBuffer.toString().isEmpty();
        this.sqlBuffer.append(tableDelete.getCustomSql());
        tableDelete.forEachParameter(this::applyParameter);
    }
    
    protected void applyParameter(final ColumnValueParameter parameter) {
        assert parameter != null;
        this.parameterBinders.add(parameter.getParameterBinder());
        this.jdbcParameters.addParameter(parameter);
    }
    
    @Override
    public void visitColumnWriteFragment(final ColumnWriteFragment columnWriteFragment) {
        if (CollectionHelper.isEmpty(columnWriteFragment.getParameters()) || ParameterMarkerStrategyStandard.isStandardRenderer(this.parameterMarkerStrategy)) {
            this.simpleColumnWriteFragmentRendering(columnWriteFragment);
            return;
        }
        final String sqlFragment = columnWriteFragment.getFragment();
        int lastEnd = 0;
        for (final ColumnValueParameter parameter : columnWriteFragment.getParameters()) {
            final int markerStart = sqlFragment.indexOf(63, lastEnd);
            this.appendSql(sqlFragment.substring(lastEnd, markerStart));
            this.visitParameterAsParameter(parameter);
            lastEnd = markerStart + 1;
        }
        if (lastEnd < sqlFragment.length()) {
            this.appendSql(sqlFragment.substring(lastEnd));
        }
    }
    
    protected void simpleColumnWriteFragmentRendering(final ColumnWriteFragment columnWriteFragment) {
        this.appendSql(columnWriteFragment.getFragment());
        for (final ColumnValueParameter parameter : columnWriteFragment.getParameters()) {
            this.parameterBinders.add(parameter.getParameterBinder());
            this.jdbcParameters.addParameter(parameter);
        }
    }
    
    private static class LazySessionWrapperOptions extends AbstractDelegatingWrapperOptions
    {
        private final SessionFactoryImplementor sessionFactory;
        private SessionImplementor session;
        
        public LazySessionWrapperOptions(final SessionFactoryImplementor sessionFactory) {
            this.sessionFactory = sessionFactory;
        }
        
        public void cleanup() {
            if (this.session != null) {
                this.session.close();
                this.session = null;
            }
        }
        
        @Override
        protected SessionImplementor delegate() {
            if (this.session == null) {
                this.session = this.sessionFactory.openTemporarySession();
            }
            return this.session;
        }
        
        @Override
        public SharedSessionContractImplementor getSession() {
            return this.delegate();
        }
        
        @Override
        public SessionFactoryImplementor getSessionFactory() {
            return this.sessionFactory;
        }
        
        @Override
        public boolean useStreamForLobBinding() {
            return this.sessionFactory.getFastSessionServices().useStreamForLobBinding();
        }
        
        @Override
        public int getPreferredSqlTypeCodeForBoolean() {
            return this.sessionFactory.getFastSessionServices().getPreferredSqlTypeCodeForBoolean();
        }
        
        @Override
        public TimeZone getJdbcTimeZone() {
            return this.sessionFactory.getSessionFactoryOptions().getJdbcTimeZone();
        }
    }
    
    private static class OffsetJdbcParameter extends AbstractJdbcParameter
    {
        public OffsetJdbcParameter(final BasicType<Integer> type) {
            super(type);
        }
        
        @Override
        public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParamBindings, final ExecutionContext executionContext) throws SQLException {
            this.getJdbcMapping().getJdbcValueBinder().bind(statement, executionContext.getQueryOptions().getLimit().getFirstRow(), startPosition, executionContext.getSession());
        }
    }
    
    private static class LimitJdbcParameter extends AbstractJdbcParameter
    {
        public LimitJdbcParameter(final BasicType<Integer> type) {
            super(type);
        }
        
        @Override
        public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParamBindings, final ExecutionContext executionContext) throws SQLException {
            this.getJdbcMapping().getJdbcValueBinder().bind(statement, executionContext.getQueryOptions().getLimit().getMaxRows(), startPosition, executionContext.getSession());
        }
    }
    
    private enum LockKind
    {
        NONE, 
        SHARE, 
        UPDATE;
    }
    
    private static class OffsetReceivingParameterBinder implements JdbcParameterBinder
    {
        private final JdbcParameter offsetParameter;
        private final JdbcParameter fetchParameter;
        private final int staticOffset;
        private Number dynamicOffset;
        
        public OffsetReceivingParameterBinder(final JdbcParameter offsetParameter, final JdbcParameter fetchParameter, final int staticOffset) {
            this.offsetParameter = offsetParameter;
            this.fetchParameter = fetchParameter;
            this.staticOffset = staticOffset;
        }
        
        @Override
        public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) throws SQLException {
            Number bindValue;
            if (this.fetchParameter instanceof LimitJdbcParameter) {
                bindValue = executionContext.getQueryOptions().getEffectiveLimit().getMaxRows();
            }
            else {
                final JdbcParameterBinding binding = jdbcParameterBindings.getBinding(this.fetchParameter);
                if (binding == null) {
                    throw new ExecutionException("JDBC parameter value not bound - " + this.fetchParameter);
                }
                bindValue = (Number)binding.getBindValue();
            }
            int offsetValue;
            if (this.offsetParameter instanceof OffsetJdbcParameter) {
                offsetValue = executionContext.getQueryOptions().getEffectiveLimit().getFirstRow();
            }
            else {
                offsetValue = this.dynamicOffset.intValue() + this.staticOffset;
                this.dynamicOffset = null;
            }
            this.fetchParameter.getExpressionType().getSingleJdbcMapping().getJdbcValueBinder().bind(statement, bindValue.intValue() + offsetValue, startPosition, executionContext.getSession());
        }
    }
    
    protected enum LockStrategy
    {
        CLAUSE, 
        FOLLOW_ON, 
        NONE;
    }
    
    protected static class ForUpdateClause
    {
        private LockMode lockMode;
        private int timeoutMillis;
        private Map<String, String[]> keyColumnNames;
        private Map<String, String> aliases;
        
        public ForUpdateClause(final LockMode lockMode) {
            this.timeoutMillis = -1;
            this.lockMode = lockMode;
        }
        
        public ForUpdateClause() {
            this.timeoutMillis = -1;
            this.lockMode = LockMode.NONE;
        }
        
        public void applyAliases(final RowLockStrategy lockIdentifier, final QuerySpec querySpec) {
            if (lockIdentifier != RowLockStrategy.NONE) {
                querySpec.getFromClause().visitTableGroups(tableGroup -> this.applyAliases(lockIdentifier, tableGroup));
            }
        }
        
        public void applyAliases(final RowLockStrategy lockIdentifier, final TableGroup tableGroup) {
            if (this.aliases != null && lockIdentifier != RowLockStrategy.NONE) {
                final String tableAlias = tableGroup.getPrimaryTableReference().getIdentificationVariable();
                if (this.aliases.containsKey(tableGroup.getSourceAlias())) {
                    this.addAlias(tableGroup.getSourceAlias(), tableAlias);
                    if (lockIdentifier == RowLockStrategy.COLUMN) {
                        this.addKeyColumnNames(tableGroup);
                    }
                }
            }
        }
        
        public LockMode getLockMode() {
            return this.lockMode;
        }
        
        public void setLockMode(final LockMode lockMode) {
            if (this.lockMode != LockMode.NONE && lockMode != this.lockMode) {
                throw new QueryException("Mixed LockModes");
            }
            this.lockMode = lockMode;
        }
        
        public void addKeyColumnNames(final TableGroup tableGroup) {
            final String[] keyColumnNames = this.determineKeyColumnNames(tableGroup.getModelPart());
            if (keyColumnNames == null) {
                throw new IllegalArgumentException("Can't lock table group: " + tableGroup);
            }
            this.addKeyColumnNames(tableGroup.getSourceAlias(), tableGroup.getPrimaryTableReference().getIdentificationVariable(), keyColumnNames);
        }
        
        private String[] determineKeyColumnNames(final ModelPart modelPart) {
            if (modelPart instanceof Loadable) {
                return ((Loadable)modelPart).getIdentifierColumnNames();
            }
            if (modelPart instanceof PluralAttributeMapping) {
                return ((PluralAttributeMapping)modelPart).getCollectionDescriptor().getKeyColumnAliases(null);
            }
            if (modelPart instanceof EntityAssociationMapping) {
                return this.determineKeyColumnNames(((EntityAssociationMapping)modelPart).getAssociatedEntityMappingType());
            }
            return null;
        }
        
        private void addKeyColumnNames(final String alias, final String tableAlias, final String[] keyColumnNames) {
            if (this.keyColumnNames == null) {
                this.keyColumnNames = new HashMap<String, String[]>();
            }
            this.keyColumnNames.put(tableAlias, keyColumnNames);
        }
        
        public boolean hasAlias(final String alias) {
            return this.aliases != null && this.aliases.containsKey(alias);
        }
        
        private void addAlias(final String alias, final String tableAlias) {
            if (this.aliases == null) {
                this.aliases = new HashMap<String, String>();
            }
            this.aliases.put(alias, tableAlias);
        }
        
        public int getTimeoutMillis() {
            return this.timeoutMillis;
        }
        
        public boolean hasAliases() {
            return this.aliases != null;
        }
        
        public void appendAliases(final SqlAppender appender) {
            if (this.aliases == null) {
                return;
            }
            if (this.keyColumnNames != null) {
                boolean first = true;
                for (final String tableAlias : this.aliases.values()) {
                    final String[] keyColumns = this.keyColumnNames.get(tableAlias);
                    if (keyColumns == null) {
                        throw new IllegalArgumentException("alias not found: " + tableAlias);
                    }
                    for (final String keyColumn : keyColumns) {
                        if (first) {
                            first = false;
                        }
                        else {
                            appender.appendSql(',');
                        }
                        appender.appendSql(tableAlias);
                        appender.appendSql('.');
                        appender.appendSql(keyColumn);
                    }
                }
            }
            else {
                boolean first = true;
                for (final String tableAlias : this.aliases.values()) {
                    if (first) {
                        first = false;
                    }
                    else {
                        appender.appendSql(',');
                    }
                    appender.appendSql(tableAlias);
                }
            }
        }
        
        public String getAliases() {
            if (this.aliases == null) {
                return null;
            }
            return this.aliases.toString();
        }
        
        public void merge(final LockOptions lockOptions) {
            if (lockOptions != null) {
                LockMode upgradeType = LockMode.NONE;
                if (lockOptions.getAliasLockCount() == 0) {
                    upgradeType = lockOptions.getLockMode();
                }
                else {
                    for (final Map.Entry<String, LockMode> entry : lockOptions.getAliasSpecificLocks()) {
                        final LockMode lockMode = entry.getValue();
                        if (LockMode.READ.lessThan(lockMode)) {
                            this.addAlias(entry.getKey(), null);
                            if (upgradeType != LockMode.NONE && lockMode != upgradeType) {
                                throw new QueryException("Mixed LockModes");
                            }
                            upgradeType = lockMode;
                        }
                    }
                }
                this.lockMode = upgradeType;
                this.timeoutMillis = lockOptions.getTimeOut();
            }
        }
    }
    
    protected interface SubQueryRelationalRestrictionEmulationRenderer<X extends Expression>
    {
        void renderComparison(final List<SqlSelection> p0, final X p1, final ComparisonOperator p2);
    }
}
