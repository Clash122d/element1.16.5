// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CompoundSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ParameterExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCollectionJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaInPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaWindowFrame;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaParameterExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSimpleCase;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchedCase;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaWindow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmWindowFrame;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmWindow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFormat;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionFactoryRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.io.InvalidObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmLikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmMemberOfPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmEmptinessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSearched;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSimple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCoalesce;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCoalesce;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollectionSize;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array.DdlTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.ValueBindJpaCriteriaParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.NamedSqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.Instant;
import java.sql.Time;
import java.sql.Timestamp;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TrimSpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralNull;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmBinaryArithmetic;
import java.time.temporal.Temporal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmByUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmToDuration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDurationUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmUnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmStar;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDistinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiationArgument;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmJpaCompoundSelection;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmSearchClauseSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteTableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBagJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSingularJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFkExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmJunctionPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSubQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SetOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.AvgFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.SumReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import java.util.Iterator;
import java.util.ServiceLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.spi.CriteriaBuilderExtension;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionReturnTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.ValueHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;

public class SqmCriteriaNodeBuilder implements NodeBuilder, SqmCreationContext, Serializable
{
    private static final CoreMessageLogger LOG;
    private final String uuid;
    private final String name;
    private final transient boolean jpaComplianceEnabled;
    private final transient QueryEngine queryEngine;
    private final transient Supplier<SessionFactoryImplementor> sessionFactory;
    private final transient ValueHandlingMode criteriaValueHandlingMode;
    private transient BasicType<Boolean> booleanType;
    private transient BasicType<Integer> integerType;
    private transient BasicType<Long> longType;
    private transient BasicType<Character> characterType;
    private transient FunctionReturnTypeResolver sumReturnTypeResolver;
    private transient FunctionReturnTypeResolver avgReturnTypeResolver;
    private final transient Map<Class<? extends HibernateCriteriaBuilder>, HibernateCriteriaBuilder> extensions;
    
    public SqmCriteriaNodeBuilder(final String uuid, final String name, final QueryEngine queryEngine, final boolean jpaComplianceEnabled, final ValueHandlingMode criteriaValueHandlingMode, final Supplier<SessionFactoryImplementor> sessionFactory) {
        this.sessionFactory = sessionFactory;
        this.queryEngine = queryEngine;
        this.uuid = uuid;
        this.name = name;
        this.jpaComplianceEnabled = jpaComplianceEnabled;
        this.criteriaValueHandlingMode = criteriaValueHandlingMode;
        this.extensions = new HashMap<Class<? extends HibernateCriteriaBuilder>, HibernateCriteriaBuilder>();
        for (final CriteriaBuilderExtension extension : ServiceLoader.load(CriteriaBuilderExtension.class)) {
            final HibernateCriteriaBuilder builder = extension.extend(this);
            this.extensions.put(extension.getRegistrationKey(), builder);
        }
    }
    
    @Override
    public JpaMetamodel getDomainModel() {
        return this.getSessionFactory().getJpaMetamodel();
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.getQueryEngine().getTypeConfiguration();
    }
    
    @Override
    public boolean isJpaQueryComplianceEnabled() {
        return this.jpaComplianceEnabled;
    }
    
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory.get();
    }
    
    @Override
    public BasicType<Boolean> getBooleanType() {
        final BasicType<Boolean> booleanType = this.booleanType;
        if (booleanType == null) {
            return this.booleanType = this.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.BOOLEAN);
        }
        return booleanType;
    }
    
    @Override
    public BasicType<Integer> getIntegerType() {
        final BasicType<Integer> integerType = this.integerType;
        if (integerType == null) {
            return this.integerType = this.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.INTEGER);
        }
        return integerType;
    }
    
    @Override
    public BasicType<Long> getLongType() {
        final BasicType<Long> longType = this.longType;
        if (longType == null) {
            return this.longType = this.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.LONG);
        }
        return longType;
    }
    
    @Override
    public BasicType<Character> getCharacterType() {
        final BasicType<Character> characterType = this.characterType;
        if (characterType == null) {
            return this.characterType = this.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.CHARACTER);
        }
        return characterType;
    }
    
    public FunctionReturnTypeResolver getSumReturnTypeResolver() {
        final FunctionReturnTypeResolver resolver = this.sumReturnTypeResolver;
        if (resolver == null) {
            return this.sumReturnTypeResolver = new SumReturnTypeResolver(this.getTypeConfiguration());
        }
        return resolver;
    }
    
    public FunctionReturnTypeResolver getAvgReturnTypeResolver() {
        final FunctionReturnTypeResolver resolver = this.avgReturnTypeResolver;
        if (resolver == null) {
            return this.avgReturnTypeResolver = new AvgFunction.ReturnTypeResolver(this.getTypeConfiguration());
        }
        return resolver;
    }
    
    @Override
    public QueryEngine getQueryEngine() {
        return this.queryEngine;
    }
    
    @Override
    public JpaMetamodelImplementor getJpaMetamodel() {
        return this.getSessionFactory().getJpaMetamodel();
    }
    
    @Override
    public SqmSelectStatement<Object> createQuery() {
        return new SqmSelectStatement<Object>(Object.class, this);
    }
    
    @Override
    public <T> SqmSelectStatement<T> createQuery(final Class<T> resultClass) {
        return new SqmSelectStatement<T>(resultClass, this);
    }
    
    @Override
    public <T> SqmSelectStatement<T> createQuery(final String hql, final Class<T> resultClass) {
        final SqmStatement<T> statement = this.sessionFactory.get().getQueryEngine().getHqlTranslator().translate(hql, resultClass);
        if (statement instanceof SqmSelectStatement) {
            return new SqmSelectStatement<T>((SqmSelectStatement)statement);
        }
        throw new IllegalArgumentException("Not a 'select' statement");
    }
    
    @Override
    public SqmSelectStatement<Tuple> createTupleQuery() {
        return new SqmSelectStatement<Tuple>(Tuple.class, this);
    }
    
    @Override
    public <T> SqmUpdateStatement<T> createCriteriaUpdate(final Class<T> targetEntity) {
        return new SqmUpdateStatement<T>(targetEntity, this);
    }
    
    @Override
    public <T> SqmDeleteStatement<T> createCriteriaDelete(final Class<T> targetEntity) {
        return new SqmDeleteStatement<T>(targetEntity, this);
    }
    
    @Override
    public <T> SqmInsertValuesStatement<T> createCriteriaInsertValues(final Class<T> targetEntity) {
        return new SqmInsertValuesStatement<T>(targetEntity, this);
    }
    
    @Override
    public <T> SqmInsertSelectStatement<T> createCriteriaInsertSelect(final Class<T> targetEntity) {
        return new SqmInsertSelectStatement<T>(targetEntity, this);
    }
    
    @Override
    public SqmValues values(final Expression<?>... expressions) {
        return this.values((List<? extends Expression<?>>)Arrays.asList(expressions));
    }
    
    @Override
    public SqmValues values(final List<? extends Expression<?>> expressions) {
        return new SqmValues((List<SqmExpression<?>>)expressions);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> union(final boolean all, final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.setOperation(all ? SetOperator.UNION_ALL : SetOperator.UNION, query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> intersect(final boolean all, final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.setOperation(all ? SetOperator.INTERSECT_ALL : SetOperator.INTERSECT, query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> except(final boolean all, final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.setOperation(all ? SetOperator.EXCEPT_ALL : SetOperator.EXCEPT, query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> union(final boolean all, final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.setOperation(all ? SetOperator.UNION_ALL : SetOperator.UNION, query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> intersect(final boolean all, final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.setOperation(all ? SetOperator.INTERSECT_ALL : SetOperator.INTERSECT, query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> except(final boolean all, final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.setOperation(all ? SetOperator.EXCEPT_ALL : SetOperator.EXCEPT, query1, queries);
    }
    
    private <T> JpaCriteriaQuery<T> setOperation(final SetOperator operator, final CriteriaQuery<? extends T> criteriaQuery, final CriteriaQuery<?>... queries) {
        final Class<T> resultType = (Class<T>)criteriaQuery.getResultType();
        final List<SqmQueryPart<T>> queryParts = new ArrayList<SqmQueryPart<T>>(queries.length + 1);
        final Map<String, SqmCteStatement<?>> cteStatements = new LinkedHashMap<String, SqmCteStatement<?>>();
        final SqmSelectStatement<T> selectStatement = (SqmSelectStatement)criteriaQuery;
        this.collectQueryPartsAndCtes(selectStatement, queryParts, cteStatements);
        for (final CriteriaQuery<?> query : queries) {
            if (query.getResultType() != resultType) {
                throw new IllegalArgumentException("Result type of all operands must match");
            }
            this.collectQueryPartsAndCtes((SqmSelectQuery)query, queryParts, cteStatements);
        }
        return new SqmSelectStatement<T>(new SqmQueryGroup<T>(this, operator, queryParts), resultType, cteStatements, selectStatement.getQuerySource(), this);
    }
    
    private <T> JpaSubQuery<T> setOperation(final SetOperator operator, final Subquery<? extends T> subquery, final Subquery<?>... queries) {
        final Class<T> resultType = (Class<T>)subquery.getResultType();
        final SqmQuery<T> parent = (SqmQuery)subquery.getParent();
        final List<SqmQueryPart<T>> queryParts = new ArrayList<SqmQueryPart<T>>(queries.length + 1);
        final Map<String, SqmCteStatement<?>> cteStatements = new LinkedHashMap<String, SqmCteStatement<?>>();
        this.collectQueryPartsAndCtes((SqmSelectQuery)subquery, queryParts, cteStatements);
        for (final Subquery<?> query : queries) {
            if (query.getResultType() != resultType) {
                throw new IllegalArgumentException("Result type of all operands must match");
            }
            if (query.getParent() != parent) {
                throw new IllegalArgumentException("Subquery parent of all operands must match");
            }
            this.collectQueryPartsAndCtes((SqmSelectQuery)query, queryParts, cteStatements);
        }
        return new SqmSubQuery<T>(parent, new SqmQueryGroup<T>(this, operator, queryParts), resultType, cteStatements, this);
    }
    
    private <T> void collectQueryPartsAndCtes(final SqmSelectQuery<T> query, final List<SqmQueryPart<T>> queryParts, final Map<String, SqmCteStatement<?>> cteStatements) {
        queryParts.add(query.getQueryPart());
        for (final SqmCteStatement<?> cteStatement : query.getCteStatements()) {
            final String name = cteStatement.getCteTable().getCteName();
            final SqmCteStatement<?> old = cteStatements.put(name, cteStatement);
            if (old != null && old != cteStatement) {
                throw new IllegalArgumentException(String.format("Different CTE with same name [%s] found in different set operands!", name));
            }
        }
    }
    
    @Override
    public <X, T> SqmExpression<X> cast(final JpaExpression<T> expression, final Class<X> castTargetJavaType) {
        final BasicType<X> type = this.getTypeConfiguration().standardBasicTypeForJavaType(castTargetJavaType);
        return this.getFunctionDescriptor("cast").generateSqmExpression(Arrays.asList((SqmTypedNode)expression, new SqmCastTarget(type, this)), type, this.queryEngine);
    }
    
    @Override
    public SqmPredicate wrap(final Expression<Boolean> expression) {
        return (expression instanceof SqmPredicate) ? ((SqmPredicate)expression) : new SqmBooleanExpressionPredicate((SqmExpression)expression, this);
    }
    
    @SafeVarargs
    @Override
    public final SqmPredicate wrap(final Expression<Boolean>... expressions) {
        if (expressions.length == 1) {
            return this.wrap(expressions[0]);
        }
        final List<SqmPredicate> predicates = new ArrayList<SqmPredicate>(expressions.length);
        for (final Expression<Boolean> expression : expressions) {
            predicates.add(this.wrap(expression));
        }
        return new SqmJunctionPredicate(Predicate.BooleanOperator.AND, predicates, this);
    }
    
    @Override
    public <T extends HibernateCriteriaBuilder> T unwrap(final Class<T> clazz) {
        return (T)this.extensions.get(clazz);
    }
    
    @Override
    public <P, F> SqmExpression<F> fk(final Path<P> path) {
        if (path.getModel().getBindableType() != Bindable.BindableType.SINGULAR_ATTRIBUTE || !(path instanceof SqmEntityValuedSimplePath)) {
            throw new FunctionArgumentException("Path '" + path + "' does not refer to a single-valued association");
        }
        return new SqmFkExpression<F>((SqmEntityValuedSimplePath)path, this);
    }
    
    @Override
    public <X, T extends X> SqmPath<T> treat(final Path<X> path, final Class<T> type) {
        return ((SqmPath)path).treatAs(type);
    }
    
    @Override
    public <X, T extends X> SqmRoot<T> treat(final Root<X> root, final Class<T> type) {
        return (SqmRoot<T>)((SqmRoot)root).treatAs(type);
    }
    
    @Override
    public <X, T, V extends T> SqmSingularJoin<X, V> treat(final Join<X, T> join, final Class<V> type) {
        return (SqmSingularJoin<X, V>)((SqmSingularJoin)join).treatAs(type);
    }
    
    @Override
    public <X, T, E extends T> SqmBagJoin<X, E> treat(final CollectionJoin<X, T> join, final Class<E> type) {
        return (SqmBagJoin<X, E>)((SqmBagJoin)join).treatAs(type);
    }
    
    @Override
    public <X, T, E extends T> SqmSetJoin<X, E> treat(final SetJoin<X, T> join, final Class<E> type) {
        return (SqmSetJoin<X, E>)((SqmSetJoin)join).treatAs(type);
    }
    
    @Override
    public <X, T, E extends T> SqmListJoin<X, E> treat(final ListJoin<X, T> join, final Class<E> type) {
        return (SqmListJoin<X, E>)((SqmListJoin)join).treatAs(type);
    }
    
    @Override
    public <X, K, T, V extends T> SqmMapJoin<X, K, V> treat(final MapJoin<X, K, T> join, final Class<V> type) {
        return (SqmMapJoin<X, K, V>)((SqmMapJoin)join).treatAs(type);
    }
    
    @Override
    public SqmSortSpecification sort(final JpaExpression<?> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return new SqmSortSpecification((SqmExpression)sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public SqmSortSpecification sort(final JpaExpression<?> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final boolean ignoreCase) {
        return new SqmSortSpecification((SqmExpression)sortExpression, sortOrder, nullPrecedence, ignoreCase);
    }
    
    @Override
    public SqmSortSpecification sort(final JpaExpression<?> sortExpression, final SortDirection sortOrder) {
        return new SqmSortSpecification((SqmExpression)sortExpression, sortOrder);
    }
    
    @Override
    public SqmSortSpecification sort(final JpaExpression<?> sortExpression) {
        return new SqmSortSpecification((SqmExpression)sortExpression);
    }
    
    @Override
    public SqmSortSpecification asc(final Expression<?> x) {
        return new SqmSortSpecification((SqmExpression)x, SortDirection.ASCENDING);
    }
    
    @Override
    public SqmSortSpecification desc(final Expression<?> x) {
        return new SqmSortSpecification((SqmExpression)x, SortDirection.DESCENDING);
    }
    
    @Override
    public JpaOrder asc(final Expression<?> x, final boolean nullsFirst) {
        return new SqmSortSpecification((SqmExpression)x, SortDirection.ASCENDING, nullsFirst ? NullPrecedence.FIRST : NullPrecedence.LAST);
    }
    
    @Override
    public JpaOrder desc(final Expression<?> x, final boolean nullsFirst) {
        return new SqmSortSpecification((SqmExpression)x, SortDirection.DESCENDING, nullsFirst ? NullPrecedence.FIRST : NullPrecedence.LAST);
    }
    
    @Override
    public JpaSearchOrder search(final JpaCteCriteriaAttribute sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return new SqmSearchClauseSpecification((SqmCteTableColumn)sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public JpaSearchOrder search(final JpaCteCriteriaAttribute sortExpression, final SortDirection sortOrder) {
        return new SqmSearchClauseSpecification((SqmCteTableColumn)sortExpression, sortOrder, NullPrecedence.NONE);
    }
    
    @Override
    public JpaSearchOrder search(final JpaCteCriteriaAttribute sortExpression) {
        return new SqmSearchClauseSpecification((SqmCteTableColumn)sortExpression, SortDirection.ASCENDING, NullPrecedence.NONE);
    }
    
    @Override
    public JpaSearchOrder asc(final JpaCteCriteriaAttribute x) {
        return new SqmSearchClauseSpecification((SqmCteTableColumn)x, SortDirection.ASCENDING, NullPrecedence.NONE);
    }
    
    @Override
    public JpaSearchOrder desc(final JpaCteCriteriaAttribute x) {
        return new SqmSearchClauseSpecification((SqmCteTableColumn)x, SortDirection.DESCENDING, NullPrecedence.NONE);
    }
    
    @Override
    public JpaSearchOrder asc(final JpaCteCriteriaAttribute x, final boolean nullsFirst) {
        return new SqmSearchClauseSpecification((SqmCteTableColumn)x, SortDirection.ASCENDING, nullsFirst ? NullPrecedence.FIRST : NullPrecedence.LAST);
    }
    
    @Override
    public JpaSearchOrder desc(final JpaCteCriteriaAttribute x, final boolean nullsFirst) {
        return new SqmSearchClauseSpecification((SqmCteTableColumn)x, SortDirection.DESCENDING, nullsFirst ? NullPrecedence.FIRST : NullPrecedence.LAST);
    }
    
    @Override
    public JpaCompoundSelection<Tuple> tuple(final Selection<?>[] selections) {
        return this.tuple((List<? extends JpaSelection<?>>)Arrays.asList(selections));
    }
    
    @Override
    public JpaCompoundSelection<Tuple> tuple(final List<? extends JpaSelection<?>> selections) {
        this.checkMultiselect(selections);
        return new SqmJpaCompoundSelection<Tuple>((List<SqmSelectableNode<?>>)selections, this.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Tuple.class), this);
    }
    
    @Override
    public <R> SqmTuple<R> tuple(final Class<R> tupleType, final SqmExpression<?>... expressions) {
        return this.tuple(tupleType, Arrays.asList((SqmExpression<?>[])expressions));
    }
    
    @Override
    public <R> SqmTuple<R> tuple(final Class<R> tupleType, final List<? extends SqmExpression<?>> expressions) {
        final SqmExpressible<R> expressibleType = (tupleType == null || tupleType == Object[].class) ? ((DomainType)this.getTypeConfiguration().resolveTupleType(expressions)) : this.getDomainModel().embeddable(tupleType);
        return this.tuple(expressibleType, expressions);
    }
    
    @Override
    public <R> SqmTuple<R> tuple(final SqmExpressible<R> tupleType, final SqmExpression<?>... expressions) {
        return this.tuple(tupleType, Arrays.asList((SqmExpression<?>[])expressions));
    }
    
    @Override
    public <R> SqmTuple<R> tuple(SqmExpressible<R> tupleType, final List<? extends SqmExpression<?>> sqmExpressions) {
        if (tupleType == null) {
            tupleType = (DomainType)this.getTypeConfiguration().resolveTupleType(sqmExpressions);
        }
        return new SqmTuple<R>(new ArrayList<SqmExpression<?>>(sqmExpressions), tupleType, this);
    }
    
    @Override
    public JpaCompoundSelection<Object[]> array(final Selection<?>[] selections) {
        return this.array((List<? extends JpaSelection<?>>)Arrays.asList(selections));
    }
    
    @Override
    public JpaCompoundSelection<Object[]> array(final List<? extends JpaSelection<?>> selections) {
        return this.array(Object[].class, selections);
    }
    
    @Override
    public <Y> JpaCompoundSelection<Y> array(final Class<Y> resultClass, final Selection<?>[] selections) {
        return this.array(resultClass, Arrays.asList((JpaSelection<?>[])selections));
    }
    
    @Override
    public <Y> JpaCompoundSelection<Y> array(final Class<Y> resultClass, final List<? extends JpaSelection<?>> selections) {
        this.checkMultiselect(selections);
        final JavaType<Y> javaType = this.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(resultClass);
        return new SqmJpaCompoundSelection<Y>((List<SqmSelectableNode<?>>)selections, javaType, this);
    }
    
    @Override
    public <Y> JpaCompoundSelection<Y> construct(final Class<Y> resultClass, final Selection<?>[] arguments) {
        return this.construct(resultClass, Arrays.asList((JpaSelection<?>[])arguments));
    }
    
    @Override
    public <Y> JpaCompoundSelection<Y> construct(final Class<Y> resultClass, final List<? extends JpaSelection<?>> arguments) {
        this.checkMultiselect(arguments);
        SqmDynamicInstantiation<Y> instantiation;
        if (List.class.equals(resultClass)) {
            instantiation = SqmDynamicInstantiation.forListInstantiation(this);
        }
        else if (Map.class.equals(resultClass)) {
            instantiation = SqmDynamicInstantiation.forMapInstantiation(this);
        }
        else {
            instantiation = SqmDynamicInstantiation.forClassInstantiation(resultClass, this);
        }
        for (final Selection<?> argument : arguments) {
            final SqmSelectableNode<?> arg = (SqmSelectableNode)argument;
            instantiation.addArgument(new SqmDynamicInstantiationArgument<Object>(arg, argument.getAlias(), this));
        }
        return instantiation;
    }
    
    void checkMultiselect(final List<? extends JpaSelection<?>> selections) {
        final HashSet<String> aliases = new HashSet<String>(CollectionHelper.determineProperSizing(selections.size()));
        for (final JpaSelection<?> selection : selections) {
            if (selection.isCompoundSelection()) {
                if (selection.getJavaType().isArray()) {
                    throw new IllegalArgumentException("Selection items in a multi-select cannot contain compound array-valued elements");
                }
                if (Tuple.class.isAssignableFrom(selection.getJavaType())) {
                    throw new IllegalArgumentException("Selection items in a multi-select cannot contain compound tuple-valued elements");
                }
            }
            if (StringHelper.isNotEmpty(selection.getAlias())) {
                final boolean added = aliases.add(selection.getAlias());
                if (!added) {
                    throw new IllegalArgumentException("Multi-select expressions defined duplicate alias : " + selection.getAlias());
                }
                continue;
            }
        }
    }
    
    @Override
    public <N extends Number> SqmExpression<Double> avg(final Expression<N> argument) {
        return (SqmExpression<Double>)this.getFunctionDescriptor("avg").generateSqmExpression((SqmTypedNode)argument, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> sum(final Expression<N> argument) {
        final SqmTypedNode<N> typedNode = (SqmTypedNode)argument;
        return (SqmExpression<N>)this.getFunctionDescriptor("sum").generateSqmExpression(typedNode, (ReturnableType<Object>)(ReturnableType)typedNode.getExpressible().getSqmType(), this.queryEngine);
    }
    
    @Override
    public SqmExpression<Long> sumAsLong(final Expression<Integer> argument) {
        return (SqmExpression<Long>)this.getFunctionDescriptor("sum").generateSqmExpression((SqmTypedNode)argument, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmExpression<Double> sumAsDouble(final Expression<Float> argument) {
        return (SqmExpression<Double>)this.getFunctionDescriptor("sum").generateSqmExpression((SqmTypedNode)argument, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> max(final Expression<N> argument) {
        return (SqmExpression<N>)this.getFunctionDescriptor("max").generateSqmExpression((SqmTypedNode)argument, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> min(final Expression<N> argument) {
        return (SqmExpression<N>)this.getFunctionDescriptor("min").generateSqmExpression((SqmTypedNode)argument, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <X extends Comparable<? super X>> SqmExpression<X> greatest(final Expression<X> argument) {
        return (SqmExpression<X>)this.queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("max").generateSqmExpression((SqmTypedNode)argument, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <X extends Comparable<? super X>> SqmExpression<X> least(final Expression<X> argument) {
        return (SqmExpression<X>)this.queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("min").generateSqmExpression((SqmTypedNode)argument, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmExpression<Long> count(final Expression<?> argument) {
        return (SqmExpression<Long>)this.getFunctionDescriptor("count").generateSqmExpression((SqmTypedNode)argument, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmExpression<Long> countDistinct(final Expression<?> argument) {
        return (SqmExpression<Long>)this.getFunctionDescriptor("count").generateSqmExpression(new SqmDistinct<Object>((SqmExpression)argument, this), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmExpression<Long> count() {
        return (SqmExpression<Long>)this.getFunctionDescriptor("count").generateSqmExpression(new SqmStar(this), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public JpaExpression<Integer> sign(final Expression<? extends Number> x) {
        return (JpaExpression<Integer>)this.getFunctionDescriptor("sign").generateSqmExpression((SqmExpression)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> ceiling(final Expression<N> x) {
        return (JpaExpression<N>)this.getFunctionDescriptor("ceiling").generateSqmExpression((SqmExpression)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> floor(final Expression<N> x) {
        return (JpaExpression<N>)this.getFunctionDescriptor("floor").generateSqmExpression((SqmExpression)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public JpaExpression<Double> exp(final Expression<? extends Number> x) {
        return (JpaExpression<Double>)this.getFunctionDescriptor("exp").generateSqmExpression((SqmExpression)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public JpaExpression<Double> ln(final Expression<? extends Number> x) {
        return (JpaExpression<Double>)this.getFunctionDescriptor("ln").generateSqmExpression((SqmExpression)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public JpaExpression<Double> power(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return (JpaExpression<Double>)this.getFunctionDescriptor("power").generateSqmExpression(Arrays.asList((SqmExpression)x, (SqmExpression)y), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public JpaExpression<Double> power(final Expression<? extends Number> x, final Number y) {
        return (JpaExpression<Double>)this.getFunctionDescriptor("power").generateSqmExpression(Arrays.asList((SqmExpression)x, this.value(y)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T extends Number> JpaExpression<T> round(final Expression<T> x, final Integer n) {
        return (JpaExpression<T>)this.getFunctionDescriptor("round").generateSqmExpression(Arrays.asList((SqmExpression)x, this.value(n)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T extends Number> JpaExpression<T> truncate(final Expression<T> x, final Integer n) {
        return (JpaExpression<T>)this.getFunctionDescriptor("truncate").generateSqmExpression(Arrays.asList((SqmExpression)x, this.value(n)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> neg(final Expression<N> x) {
        final SqmExpression<N> sqmExpression = (SqmExpression)x;
        return new SqmUnaryOperation<N>(UnaryArithmeticOperator.UNARY_MINUS, sqmExpression);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> abs(final Expression<N> x) {
        return (SqmExpression<N>)this.getFunctionDescriptor("abs").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public JpaExpression<Duration> duration(final long magnitude, final TemporalUnit unit) {
        return new SqmToDuration<Duration>(this.literal(Long.valueOf(magnitude)), new SqmDurationUnit<Object>(unit, this.getLongType(), this), this.getTypeConfiguration().standardBasicTypeForJavaType(Duration.class), this);
    }
    
    @Override
    public JpaExpression<Long> durationByUnit(final TemporalUnit unit, final Expression<Duration> duration) {
        return new SqmByUnit(new SqmDurationUnit<Object>(unit, this.getLongType(), this), (SqmExpression)duration, this.getLongType(), this);
    }
    
    @Override
    public JpaExpression<Duration> durationSum(final Expression<Duration> x, final Expression<Duration> y) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.ADD, (SqmExpression)x, (SqmExpression)y);
    }
    
    @Override
    public JpaExpression<Duration> durationSum(final Expression<Duration> x, final Duration y) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.ADD, (SqmExpression)x, this.value((Object)y));
    }
    
    @Override
    public JpaExpression<Duration> durationDiff(final Expression<Duration> x, final Expression<Duration> y) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)x, (SqmExpression)y);
    }
    
    @Override
    public JpaExpression<Duration> durationDiff(final Expression<Duration> x, final Duration y) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)x, this.value((Object)y));
    }
    
    @Override
    public JpaExpression<Duration> durationScaled(final Expression<? extends Number> number, final Expression<Duration> duration) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.MULTIPLY, (SqmExpression)number, (SqmExpression)duration);
    }
    
    @Override
    public JpaExpression<Duration> durationScaled(final Number number, final Expression<Duration> duration) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.MULTIPLY, this.value((Object)number), (SqmExpression)duration);
    }
    
    @Override
    public JpaExpression<Duration> durationScaled(final Expression<? extends Number> number, final Duration duration) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.MULTIPLY, (SqmExpression)number, this.value((Object)duration));
    }
    
    @Override
    public <T extends Temporal> JpaExpression<Duration> durationBetween(final Expression<T> x, final Expression<T> y) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)x, (SqmExpression)y);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<Duration> durationBetween(final Expression<T> x, final T y) {
        return (JpaExpression<Duration>)this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)x, this.value((Object)y));
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> addDuration(final Expression<T> datetime, final Expression<Duration> duration) {
        return (JpaExpression<T>)this.createSqmArithmeticNode(BinaryArithmeticOperator.ADD, (SqmExpression)datetime, (SqmExpression)duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> addDuration(final Expression<T> datetime, final Duration duration) {
        return (JpaExpression<T>)this.createSqmArithmeticNode(BinaryArithmeticOperator.ADD, (SqmExpression)datetime, this.value((Object)duration));
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> addDuration(final T datetime, final Expression<Duration> duration) {
        return (JpaExpression<T>)this.createSqmArithmeticNode(BinaryArithmeticOperator.ADD, this.value((Object)datetime), (SqmExpression)duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> subtractDuration(final Expression<T> datetime, final Expression<Duration> duration) {
        return (JpaExpression<T>)this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)datetime, (SqmExpression)duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> subtractDuration(final Expression<T> datetime, final Duration duration) {
        return (JpaExpression<T>)this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)datetime, this.value((Object)duration));
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> subtractDuration(final T datetime, final Expression<Duration> duration) {
        return (JpaExpression<T>)this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, this.value((Object)datetime), (SqmExpression)duration);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> sum(final Expression<? extends N> x, final Expression<? extends N> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.ADD, (SqmExpression)x, (SqmExpression)y);
    }
    
    private <N> SqmExpression<N> createSqmArithmeticNode(final BinaryArithmeticOperator operator, final SqmExpression<?> leftHandExpression, final SqmExpression<?> rightHandExpression) {
        return new SqmBinaryArithmetic<N>(operator, leftHandExpression, rightHandExpression, (SqmExpressible<N>)this.getTypeConfiguration().resolveArithmeticType(leftHandExpression.getNodeType(), rightHandExpression.getNodeType(), operator), this);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> sum(final Expression<? extends N> x, final N y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.ADD, (SqmExpression)x, this.value((Object)y));
    }
    
    @Override
    public <N extends Number> SqmExpression<N> sum(final N x, final Expression<? extends N> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.ADD, this.value((Object)x), (SqmExpression)y);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> prod(final Expression<? extends N> x, final Expression<? extends N> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.MULTIPLY, (SqmExpression)x, (SqmExpression)y);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> prod(final Expression<? extends N> x, final N y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.MULTIPLY, (SqmExpression)x, this.value((Object)y));
    }
    
    @Override
    public <N extends Number> SqmExpression<N> prod(final N x, final Expression<? extends N> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.MULTIPLY, this.value((Object)x), (SqmExpression)y);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> diff(final Expression<? extends N> x, final Expression<? extends N> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)x, (SqmExpression)y);
    }
    
    @Override
    public <N extends Number> SqmExpression<N> diff(final Expression<? extends N> x, final N y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, (SqmExpression)x, this.value((Object)y));
    }
    
    @Override
    public <N extends Number> SqmExpression<N> diff(final N x, final Expression<? extends N> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.SUBTRACT, this.value((Object)x), (SqmExpression)y);
    }
    
    @Override
    public SqmExpression<Number> quot(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.QUOT, (SqmExpression)x, (SqmExpression)y);
    }
    
    @Override
    public SqmExpression<Number> quot(final Expression<? extends Number> x, final Number y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.QUOT, (SqmExpression)x, this.value((Object)y));
    }
    
    @Override
    public SqmExpression<Number> quot(final Number x, final Expression<? extends Number> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.QUOT, this.value((Object)x), (SqmExpression)y);
    }
    
    @Override
    public SqmExpression<Integer> mod(final Expression<Integer> x, final Expression<Integer> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.MODULO, (SqmExpression)x, (SqmExpression)y);
    }
    
    @Override
    public SqmExpression<Integer> mod(final Expression<Integer> x, final Integer y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.MODULO, (SqmExpression)x, this.value((Object)y));
    }
    
    @Override
    public SqmExpression<Integer> mod(final Integer x, final Expression<Integer> y) {
        return this.createSqmArithmeticNode(BinaryArithmeticOperator.MODULO, this.value((Object)x), (SqmExpression)y);
    }
    
    @Override
    public SqmExpression<Double> sqrt(final Expression<? extends Number> x) {
        return (SqmExpression<Double>)this.getFunctionDescriptor("sqrt").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmExpression<Long> toLong(final Expression<? extends Number> number) {
        return ((SqmExpression)number).asLong();
    }
    
    @Override
    public SqmExpression<Integer> toInteger(final Expression<? extends Number> number) {
        return ((SqmExpression)number).asInteger();
    }
    
    @Override
    public SqmExpression<Float> toFloat(final Expression<? extends Number> number) {
        return ((SqmExpression)number).asFloat();
    }
    
    @Override
    public SqmExpression<Double> toDouble(final Expression<? extends Number> number) {
        return ((SqmExpression)number).asDouble();
    }
    
    @Override
    public SqmExpression<BigDecimal> toBigDecimal(final Expression<? extends Number> number) {
        return ((SqmExpression)number).asBigDecimal();
    }
    
    @Override
    public SqmExpression<BigInteger> toBigInteger(final Expression<? extends Number> number) {
        return ((SqmExpression)number).asBigInteger();
    }
    
    @Override
    public SqmExpression<String> toString(final Expression<Character> character) {
        return ((SqmExpression)character).asString();
    }
    
    public <T> SqmLiteral<T> literal(final T value, final SqmExpression<? extends T> typeInferenceSource) {
        if (value == null) {
            return new SqmLiteralNull<T>(this);
        }
        final SqmExpressible<T> expressible = resolveInferredType(value, typeInferenceSource, this.getTypeConfiguration());
        if (expressible.getExpressibleJavaType().isInstance(value)) {
            return new SqmLiteral<T>(value, expressible, this);
        }
        final T coercedValue = expressible.getExpressibleJavaType().coerce(value, this::getTypeConfiguration);
        if (expressible.getExpressibleJavaType().isInstance(coercedValue)) {
            return new SqmLiteral<T>(coercedValue, expressible, this);
        }
        return this.literal(value);
    }
    
    private static <T> SqmExpressible<T> resolveInferredType(final T value, final SqmExpression<? extends T> typeInferenceSource, final TypeConfiguration typeConfiguration) {
        if (typeInferenceSource != null) {
            return (SqmExpressible<T>)typeInferenceSource.getNodeType();
        }
        if (value == null) {
            return null;
        }
        final Class type = value.getClass();
        final BasicType<T> result = typeConfiguration.getBasicTypeForJavaType((Class<T>)type);
        if (result == null && value instanceof Enum) {
            final EnumJavaType javaType = new EnumJavaType(type);
            final JdbcType jdbcType = javaType.getRecommendedJdbcType(typeConfiguration.getCurrentBaseSqlTypeIndicators());
            return (SqmExpressible<T>)typeConfiguration.getBasicTypeRegistry().resolve((JavaType<Object>)javaType, jdbcType);
        }
        return result;
    }
    
    @Override
    public <T> SqmLiteral<T> literal(final T value) {
        if (value != null) {
            final BindableType<? super T> valueParamType = this.getParameterBindType(value);
            final SqmExpressible<? super T> sqmExpressible = (valueParamType == null) ? null : valueParamType.resolveExpressible(this.getSessionFactory());
            return new SqmLiteral<T>(value, sqmExpressible, this);
        }
        if (this.jpaComplianceEnabled) {
            throw new IllegalArgumentException("literal value cannot be null");
        }
        return new SqmLiteralNull<T>(this);
    }
    
    private MappingMetamodelImplementor getMappingMetamodel() {
        return this.getSessionFactory().getMappingMetamodel();
    }
    
    @Override
    public <T> List<? extends SqmExpression<T>> literals(final T[] values) {
        if (values == null || values.length == 0) {
            return Collections.emptyList();
        }
        final List<SqmLiteral<T>> literals = new ArrayList<SqmLiteral<T>>();
        for (final T value : values) {
            literals.add(this.literal(value));
        }
        return literals;
    }
    
    @Override
    public <T> List<? extends SqmExpression<T>> literals(final List<T> values) {
        if (values == null || values.isEmpty()) {
            return Collections.emptyList();
        }
        final List<SqmLiteral<T>> literals = new ArrayList<SqmLiteral<T>>();
        for (final T value : values) {
            literals.add(this.literal(value));
        }
        return literals;
    }
    
    @Override
    public <T> SqmExpression<T> nullLiteral(final Class<T> resultClass) {
        if (resultClass.isEnum()) {
            return new SqmLiteralNull<T>(this);
        }
        final BasicType<T> basicTypeForJavaType = this.getTypeConfiguration().getBasicTypeForJavaType(resultClass);
        final SqmExpressible<T> sqmExpressible = (SqmExpressible<T>)((basicTypeForJavaType == null) ? this.getDomainModel().managedType(resultClass) : basicTypeForJavaType);
        return new SqmLiteralNull<T>(sqmExpressible, this);
    }
    
    @Override
    public <T> JpaCriteriaParameter<T> parameter(final Class<T> paramClass) {
        return this.parameter(paramClass, (String)null);
    }
    
    @Override
    public <T> JpaCriteriaParameter<T> parameter(final Class<T> paramClass, final String name) {
        final BasicType<T> basicType = this.getTypeConfiguration().getBasicTypeForJavaType(paramClass);
        final boolean notBasic = basicType == null;
        final BindableType<T> parameterType = (BindableType<T>)((notBasic && Collection.class.isAssignableFrom(paramClass)) ? new MultiValueParameterType<T>((Class<Object>)Collection.class) : basicType);
        return new JpaCriteriaParameter<T>(name, parameterType, notBasic, this);
    }
    
    @Override
    public SqmExpression<String> concat(final Expression<String> x, final Expression<String> y) {
        final SqmExpression<String> xSqmExpression = (SqmExpression)x;
        final SqmExpression<String> ySqmExpression = (SqmExpression)y;
        return (SqmExpression<String>)this.getFunctionDescriptor("concat").generateSqmExpression(Arrays.asList(xSqmExpression, ySqmExpression), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmExpression<String> concat(final Expression<String> x, final String y) {
        final SqmExpression<String> xSqmExpression = (SqmExpression)x;
        final SqmExpression<String> ySqmExpression = this.value(y, xSqmExpression);
        return (SqmExpression<String>)this.getFunctionDescriptor("concat").generateSqmExpression(Arrays.asList(xSqmExpression, ySqmExpression), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmExpression<String> concat(final String x, final Expression<String> y) {
        final SqmExpression<String> ySqmExpression = (SqmExpression)y;
        final SqmExpression<String> xSqmExpression = this.value(x, ySqmExpression);
        return (SqmExpression<String>)this.getFunctionDescriptor("concat").generateSqmExpression(Arrays.asList(xSqmExpression, ySqmExpression), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmExpression<String> concat(final String x, final String y) {
        final SqmExpression<String> xSqmExpression = this.value(x);
        final SqmExpression<String> ySqmExpression = this.value(y, xSqmExpression);
        return (SqmExpression<String>)this.getFunctionDescriptor("concat").generateSqmExpression(Arrays.asList(xSqmExpression, ySqmExpression), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<String> substring(final Expression<String> source, final Expression<Integer> from) {
        return this.createSubstringNode((SqmExpression)source, (SqmExpression)from, null);
    }
    
    private SqmFunction<String> createSubstringNode(final SqmExpression<String> source, final SqmExpression<Integer> from, final SqmExpression<Integer> len) {
        return (SqmFunction<String>)this.getFunctionDescriptor("substring").generateSqmExpression((len == null) ? Arrays.asList(source, from) : Arrays.asList(source, from, len), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<String> substring(final Expression<String> source, final int from) {
        return this.createSubstringNode((SqmExpression)source, this.value(Integer.valueOf(from)), null);
    }
    
    @Override
    public SqmFunction<String> substring(final Expression<String> source, final Expression<Integer> from, final Expression<Integer> len) {
        return this.createSubstringNode((SqmExpression)source, (SqmExpression)from, (SqmExpression)len);
    }
    
    @Override
    public SqmFunction<String> substring(final Expression<String> source, final int from, final int len) {
        return this.createSubstringNode((SqmExpression)source, this.value(Integer.valueOf(from)), this.value(Integer.valueOf(len)));
    }
    
    @Override
    public SqmFunction<String> trim(final Expression<String> source) {
        return this.createTrimNode(null, null, (SqmExpression)source);
    }
    
    private SqmFunction<String> createTrimNode(TrimSpec trimSpecification, SqmExpression<Character> trimCharacter, final SqmExpression<String> source) {
        if (trimSpecification == null) {
            trimSpecification = TrimSpec.BOTH;
        }
        if (trimCharacter == null) {
            trimCharacter = new SqmLiteral<Character>(' ', this.getTypeConfiguration().standardBasicTypeForJavaType(Character.class), this);
        }
        final ArrayList<SqmTypedNode<?>> arguments = new ArrayList<SqmTypedNode<?>>(3);
        arguments.add(new SqmTrimSpecification(trimSpecification, this));
        arguments.add(trimCharacter);
        arguments.add(source);
        return (SqmFunction<String>)this.getFunctionDescriptor("trim").generateSqmExpression(arguments, (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<String> trim(final CriteriaBuilder.Trimspec ts, final Expression<String> source) {
        return this.createTrimNode(TrimSpec.fromCriteriaTrimSpec(ts), null, (SqmExpression)source);
    }
    
    @Override
    public SqmFunction<String> trim(final Expression<Character> trimChar, final Expression<String> source) {
        return this.createTrimNode(null, (SqmExpression)trimChar, (SqmExpression)source);
    }
    
    @Override
    public SqmFunction<String> trim(final CriteriaBuilder.Trimspec ts, final Expression<Character> trimChar, final Expression<String> source) {
        return this.createTrimNode(TrimSpec.fromCriteriaTrimSpec(ts), (SqmExpression)trimChar, (SqmExpression)source);
    }
    
    @Override
    public SqmFunction<String> trim(final char trimChar, final Expression<String> source) {
        return this.createTrimNode(null, this.literal(Character.valueOf(trimChar)), (SqmExpression)source);
    }
    
    @Override
    public SqmFunction<String> trim(final CriteriaBuilder.Trimspec ts, final char trimChar, final Expression<String> source) {
        return this.createTrimNode(TrimSpec.fromCriteriaTrimSpec(ts), this.literal(Character.valueOf(trimChar)), (SqmExpression)source);
    }
    
    @Override
    public SqmFunction<String> lower(final Expression<String> x) {
        return (SqmFunction<String>)this.getFunctionDescriptor("lower").generateSqmExpression((SqmExpression)x, (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<String> upper(final Expression<String> x) {
        return (SqmFunction<String>)this.getFunctionDescriptor("upper").generateSqmExpression((SqmExpression)x, (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<Integer> length(final Expression<String> argument) {
        return (SqmFunction<Integer>)this.getFunctionDescriptor("length").generateSqmExpression((SqmExpression)argument, (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<Integer> locate(final Expression<String> source, final Expression<String> pattern) {
        return this.createLocateFunctionNode((SqmExpression)source, (SqmExpression)pattern, null);
    }
    
    private SqmFunction<Integer> createLocateFunctionNode(final SqmExpression<String> source, final SqmExpression<String> pattern, final SqmExpression<Integer> startPosition) {
        List<SqmTypedNode<?>> arguments;
        if (startPosition == null) {
            arguments = (List<SqmTypedNode<?>>)Arrays.asList(pattern, source);
        }
        else {
            arguments = (List<SqmTypedNode<?>>)Arrays.asList(pattern, source, startPosition);
        }
        return (SqmFunction<Integer>)this.getFunctionDescriptor("locate").generateSqmExpression(arguments, (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<Integer> locate(final Expression<String> source, final String pattern) {
        return this.createLocateFunctionNode((SqmExpression)source, this.value(pattern), null);
    }
    
    @Override
    public SqmFunction<Integer> locate(final Expression<String> source, final Expression<String> pattern, final Expression<Integer> startPosition) {
        return this.createLocateFunctionNode((SqmExpression)source, (SqmExpression)pattern, (SqmExpression)startPosition);
    }
    
    @Override
    public SqmFunction<Integer> locate(final Expression<String> source, final String pattern, final int startPosition) {
        return this.createLocateFunctionNode((SqmExpression)source, this.value(pattern), this.value(Integer.valueOf(startPosition)));
    }
    
    @Override
    public SqmFunction<Date> currentDate() {
        return (SqmFunction<Date>)this.getFunctionDescriptor("current_date").generateSqmExpression((ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Timestamp> currentTimestamp() {
        return (SqmFunction<Timestamp>)this.getFunctionDescriptor("current_timestamp").generateSqmExpression((ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Time> currentTime() {
        return (SqmFunction<Time>)this.getFunctionDescriptor("current_time").generateSqmExpression((ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Instant> currentInstant() {
        return this.getFunctionDescriptor("current_timestamp").generateSqmExpression(this.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.INSTANT), this.queryEngine);
    }
    
    @Override
    public JpaExpression<LocalDate> localDate() {
        return (JpaExpression<LocalDate>)this.getFunctionDescriptor("local_date").generateSqmExpression((ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public JpaExpression<LocalDateTime> localDateTime() {
        return (JpaExpression<LocalDateTime>)this.getFunctionDescriptor("local_datetime").generateSqmExpression((ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public JpaExpression<LocalTime> localTime() {
        return (JpaExpression<LocalTime>)this.getFunctionDescriptor("local_time").generateSqmExpression((ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmFunction<T> function(final String name, final Class<T> type, final Expression<?>[] args) {
        final BasicType<T> resultType = this.getTypeConfiguration().standardBasicTypeForJavaType(type);
        return this.getFunctionTemplate(name, resultType).generateSqmExpression(expressionList(args), resultType, this.getQueryEngine());
    }
    
    private <T> SqmFunctionDescriptor getFunctionTemplate(final String name, final BasicType<T> resultType) {
        final SqmFunctionDescriptor functionTemplate = this.getFunctionDescriptor(name);
        if (functionTemplate == null) {
            return new NamedSqmFunctionDescriptor(name, true, null, StandardFunctionReturnTypeResolvers.invariant(resultType), null);
        }
        return functionTemplate;
    }
    
    private static List<SqmExpression<?>> expressionList(final Expression<?>[] jpaExpressions) {
        if (jpaExpressions == null || jpaExpressions.length == 0) {
            return Collections.emptyList();
        }
        final ArrayList<SqmExpression<?>> sqmExpressions = new ArrayList<SqmExpression<?>>();
        for (final Expression<?> jpaExpression : jpaExpressions) {
            sqmExpressions.add((SqmExpression)jpaExpression);
        }
        return sqmExpressions;
    }
    
    @Override
    public <Y> SqmModifiedSubQueryExpression<Y> all(final Subquery<Y> subquery) {
        return new SqmModifiedSubQueryExpression<Y>((SqmSubQuery)subquery, SqmModifiedSubQueryExpression.Modifier.ALL, this);
    }
    
    @Override
    public <Y> SqmModifiedSubQueryExpression<Y> some(final Subquery<Y> subquery) {
        return new SqmModifiedSubQueryExpression<Y>((SqmSubQuery)subquery, SqmModifiedSubQueryExpression.Modifier.SOME, this);
    }
    
    @Override
    public <Y> SqmModifiedSubQueryExpression<Y> any(final Subquery<Y> subquery) {
        return new SqmModifiedSubQueryExpression<Y>((SqmSubQuery)subquery, SqmModifiedSubQueryExpression.Modifier.ANY, this);
    }
    
    @Override
    public <K, M extends Map<K, ?>> SqmExpression<Set<K>> keys(final M map) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <K, L extends List<?>> SqmExpression<Set<K>> indexes(final L list) {
        throw new UnsupportedOperationException();
    }
    
    public <T> SqmExpression<T> value(final T value, final SqmExpression<? extends T> typeInferenceSource) {
        if (value instanceof SqmExpression) {
            return (SqmExpression)value;
        }
        return (SqmExpression<T>)(this.inlineValue(value) ? this.literal(value, typeInferenceSource) : this.valueParameter(value, typeInferenceSource));
    }
    
    private <E> SqmExpression<? extends Collection<?>> collectionValue(final Collection<E> value, final SqmExpression<E> typeInferenceSource) {
        return this.inlineValue(value) ? this.collectionLiteral(value.toArray()) : this.collectionValueParameter(value, typeInferenceSource);
    }
    
    @Override
    public <T> SqmExpression<T> value(final T value) {
        if (value instanceof Duration) {
            final Duration duration = (Duration)value;
            final JpaExpression<Duration> expression = (duration.getNano() == 0) ? this.duration(duration.getSeconds(), TemporalUnit.SECOND) : this.duration(duration.getNano() + duration.getSeconds() * 1000000000L, TemporalUnit.NANOSECOND);
            return (SqmExpression)expression;
        }
        if (value instanceof SqmExpression) {
            return (SqmExpression)value;
        }
        return (SqmExpression<T>)(this.inlineValue(value) ? this.literal(value) : this.valueParameter(value));
    }
    
    private <T> boolean isInstance(final BindableType<T> bindableType, final T value) {
        if (bindableType instanceof SqmExpressible) {
            final SqmExpressible<?> expressible = (SqmExpressible)bindableType;
            return expressible.getExpressibleJavaType().isInstance(value);
        }
        return bindableType.getBindableJavaType().isInstance(value) || bindableType.resolveExpressible(this.getSessionFactory()).getExpressibleJavaType().isInstance(value);
    }
    
    private static <T> BindableType<T> resolveInferredParameterType(final T value, final SqmExpression<? extends T> typeInferenceSource, final TypeConfiguration typeConfiguration) {
        if (typeInferenceSource != null) {
            if (typeInferenceSource instanceof BindableType) {
                return (BindableType)typeInferenceSource;
            }
            final SqmExpressible<?> nodeType = getNodeType(typeInferenceSource);
            if (nodeType != null) {
                return (BindableType<T>)nodeType;
            }
        }
        return (BindableType<T>)((value == null) ? null : typeConfiguration.getBasicTypeForJavaType(value.getClass()));
    }
    
    private static SqmExpressible<?> getNodeType(final SqmExpression<?> expression) {
        if (expression instanceof SqmPath) {
            final SqmPathSource<?> pathSource = ((SqmPath)expression).getResolvedModel();
            return (pathSource instanceof SingularPersistentAttribute) ? ((SingularPersistentAttribute)pathSource).getPathSource() : pathSource;
        }
        return expression.getNodeType();
    }
    
    private <T> ValueBindJpaCriteriaParameter<T> valueParameter(final T value, final SqmExpression<? extends T> typeInferenceSource) {
        final BindableType<T> bindableType = resolveInferredParameterType(value, typeInferenceSource, this.getTypeConfiguration());
        if (bindableType == null || this.isInstance(bindableType, value)) {
            return new ValueBindJpaCriteriaParameter<T>(bindableType, value, this);
        }
        final T coercedValue = bindableType.resolveExpressible(this.getSessionFactory()).getExpressibleJavaType().coerce(value, this::getTypeConfiguration);
        if (this.isInstance(bindableType, coercedValue)) {
            return new ValueBindJpaCriteriaParameter<T>(bindableType, coercedValue, this);
        }
        return new ValueBindJpaCriteriaParameter<T>(this.getParameterBindType(value), value, this);
    }
    
    private <E> ValueBindJpaCriteriaParameter<? extends Collection<E>> collectionValueParameter(final Collection<E> value, final SqmExpression<E> elementTypeInferenceSource) {
        BindableType<E> bindableType = null;
        if (elementTypeInferenceSource != null) {
            if (elementTypeInferenceSource instanceof BindableType) {
                bindableType = (BindableType)elementTypeInferenceSource;
            }
            else if (elementTypeInferenceSource.getNodeType() != null) {
                bindableType = elementTypeInferenceSource.getNodeType();
            }
        }
        DomainType<E> elementType = null;
        if (bindableType != null) {
            final SqmExpressible<E> sqmExpressible = bindableType.resolveExpressible(this.getSessionFactory());
            elementType = sqmExpressible.getSqmType();
        }
        if (elementType == null) {
            throw new UnsupportedOperationException("Can't infer collection type based on element expression: " + elementTypeInferenceSource);
        }
        final BasicType<?> collectionType = DdlTypeHelper.resolveListType(elementType, this.getTypeConfiguration());
        return new ValueBindJpaCriteriaParameter<Collection<E>>((BindableType<? super Collection<E>>)collectionType, (Collection<E>)value, (NodeBuilder)this);
    }
    
    private <T> ValueBindJpaCriteriaParameter<T> valueParameter(final T value) {
        return new ValueBindJpaCriteriaParameter<T>(this.getParameterBindType(value), value, this);
    }
    
    private <T> BindableType<? super T> getParameterBindType(final T value) {
        return this.getMappingMetamodel().resolveParameterBindType(value);
    }
    
    private <T> boolean inlineValue(final T value) {
        return this.criteriaValueHandlingMode == ValueHandlingMode.INLINE;
    }
    
    @Override
    public <V, M extends Map<?, V>> Expression<Collection<V>> values(final M map) {
        return this.value(((Map<K, V>)map).values());
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<Integer> size(final Expression<C> collection) {
        return new SqmCollectionSize((SqmPath)collection, this);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<Integer> size(final C collection) {
        return new SqmLiteral<Integer>(collection.size(), this.getIntegerType(), this);
    }
    
    @Override
    public <T> SqmCoalesce<T> coalesce() {
        return new SqmCoalesce<T>(this);
    }
    
    @Override
    public <Y> JpaCoalesce<Y> coalesce(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        final SqmExpressible<Y> sqmExpressible = (SqmExpressible<Y>)QueryHelper.highestPrecedenceType(((SqmExpression)x).getExpressible(), ((SqmExpression)y).getExpressible());
        return new SqmCoalesce(sqmExpressible, 2, this).value((Expression)x).value(y);
    }
    
    @Override
    public <Y> JpaCoalesce<Y> coalesce(final Expression<? extends Y> x, final Y y) {
        return this.coalesce(x, (Expression<? extends Y>)this.value(y, (SqmExpression)x));
    }
    
    @Override
    public <Y> SqmExpression<Y> nullif(final Expression<Y> x, final Expression<?> y) {
        return this.createNullifFunctionNode((SqmExpression)x, (SqmExpression<Y>)(SqmExpression)y);
    }
    
    @Override
    public <Y> SqmExpression<Y> nullif(final Expression<Y> x, final Y y) {
        return this.createNullifFunctionNode((SqmExpression)x, (SqmExpression<Y>)this.value((Y)y, (SqmExpression)x));
    }
    
    private <Y> SqmExpression<Y> createNullifFunctionNode(final SqmExpression<Y> first, final SqmExpression<Y> second) {
        final DomainType<? extends Y> type = (DomainType<? extends Y>)QueryHelper.highestPrecedenceType(first.getExpressible(), second.getExpressible()).getSqmType();
        final ReturnableType<Y> resultType = (ReturnableType)type;
        return this.getFunctionDescriptor("nullif").generateSqmExpression(Arrays.asList(first, second), resultType, this.getQueryEngine());
    }
    
    private SqmFunctionDescriptor getFunctionDescriptor(final String name) {
        return this.queryEngine.getSqmFunctionRegistry().findFunctionDescriptor(name);
    }
    
    @Override
    public <C, R> SqmCaseSimple<C, R> selectCase(final Expression<? extends C> expression) {
        return new SqmCaseSimple<C, R>((SqmExpression)expression, this);
    }
    
    @Override
    public <R> SqmCaseSearched<R> selectCase() {
        return new SqmCaseSearched<R>(this);
    }
    
    @Override
    public <M extends Map<?, ?>> SqmExpression<Integer> mapSize(final JpaExpression<M> mapExpression) {
        return new SqmCollectionSize((SqmPath)mapExpression, this);
    }
    
    @Override
    public <M extends Map<?, ?>> SqmExpression<Integer> mapSize(final M map) {
        return new SqmLiteral<Integer>(map.size(), this.getIntegerType(), this);
    }
    
    @Override
    public SqmPredicate and(final Expression<Boolean> x, final Expression<Boolean> y) {
        return new SqmJunctionPredicate(Predicate.BooleanOperator.AND, this.wrap(x), this.wrap(y), this);
    }
    
    @Override
    public SqmPredicate and(final Predicate... restrictions) {
        if (restrictions == null || restrictions.length == 0) {
            return this.conjunction();
        }
        final List<SqmPredicate> predicates = new ArrayList<SqmPredicate>(restrictions.length);
        for (final Predicate expression : restrictions) {
            predicates.add((SqmPredicate)expression);
        }
        return new SqmJunctionPredicate(Predicate.BooleanOperator.AND, predicates, this);
    }
    
    @Override
    public SqmPredicate or(final Expression<Boolean> x, final Expression<Boolean> y) {
        return new SqmJunctionPredicate(Predicate.BooleanOperator.OR, this.wrap(x), this.wrap(y), this);
    }
    
    @Override
    public SqmPredicate or(final Predicate... restrictions) {
        if (restrictions == null || restrictions.length == 0) {
            return this.disjunction();
        }
        final List<SqmPredicate> predicates = new ArrayList<SqmPredicate>(restrictions.length);
        for (final Predicate expression : restrictions) {
            predicates.add((SqmPredicate)expression);
        }
        return new SqmJunctionPredicate(Predicate.BooleanOperator.OR, predicates, this);
    }
    
    @Override
    public SqmPredicate not(final Expression<Boolean> restriction) {
        return this.wrap(restriction).not();
    }
    
    @Override
    public SqmPredicate conjunction() {
        return new SqmComparisonPredicate(new SqmLiteral<Object>((Object)1, this.getIntegerType(), this), ComparisonOperator.EQUAL, new SqmLiteral<Object>((Object)1, this.getIntegerType(), this), this);
    }
    
    @Override
    public SqmPredicate disjunction() {
        return new SqmComparisonPredicate(new SqmLiteral<Object>((Object)1, this.getIntegerType(), this), ComparisonOperator.NOT_EQUAL, new SqmLiteral<Object>((Object)1, this.getIntegerType(), this), this);
    }
    
    @Override
    public SqmPredicate isTrue(final Expression<Boolean> x) {
        return this.wrap(x);
    }
    
    @Override
    public SqmPredicate isFalse(final Expression<Boolean> x) {
        return this.wrap(x).not();
    }
    
    @Override
    public SqmPredicate isNull(final Expression<?> x) {
        return new SqmNullnessPredicate((SqmExpression)x, this);
    }
    
    @Override
    public SqmPredicate isNotNull(final Expression<?> x) {
        return new SqmNullnessPredicate((SqmExpression)x, this).not();
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate between(final Expression<? extends Y> value, final Expression<? extends Y> lower, final Expression<? extends Y> upper) {
        return new SqmBetweenPredicate((SqmExpression)value, (SqmExpression)lower, (SqmExpression)upper, false, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate between(final Expression<? extends Y> value, final Y lower, final Y upper) {
        final SqmExpression<? extends Y> valueExpression = (SqmExpression)value;
        final SqmExpression<?> lowerExpr = this.value((Object)lower, valueExpression);
        final SqmExpression<?> upperExpr = this.value((Object)upper, valueExpression);
        return new SqmBetweenPredicate(valueExpression, lowerExpr, upperExpr, false, this);
    }
    
    @Override
    public SqmPredicate equal(final Expression<?> x, final Expression<?> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.EQUAL, (SqmExpression)y, this);
    }
    
    @Override
    public SqmPredicate equal(final Expression<?> x, final Object y) {
        final SqmExpression<?> yExpr = this.value(y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.EQUAL, yExpr, this);
    }
    
    @Override
    public SqmPredicate notEqual(final Expression<?> x, final Expression<?> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.NOT_EQUAL, (SqmExpression)y, this);
    }
    
    @Override
    public SqmPredicate notEqual(final Expression<?> x, final Object y) {
        final SqmExpression<?> yExpr = this.value(y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.NOT_EQUAL, yExpr, this);
    }
    
    @Override
    public SqmPredicate distinctFrom(final Expression<?> x, final Expression<?> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.DISTINCT_FROM, (SqmExpression)y, this);
    }
    
    @Override
    public SqmPredicate distinctFrom(final Expression<?> x, final Object y) {
        final SqmExpression<?> yExpr = this.value(y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.DISTINCT_FROM, yExpr, this);
    }
    
    @Override
    public SqmPredicate notDistinctFrom(final Expression<?> x, final Expression<?> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.NOT_DISTINCT_FROM, (SqmExpression)y, this);
    }
    
    @Override
    public SqmPredicate notDistinctFrom(final Expression<?> x, final Object y) {
        final SqmExpression<?> yExpr = this.value(y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.NOT_DISTINCT_FROM, yExpr, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate greaterThan(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.GREATER_THAN, (SqmExpression)y, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate greaterThan(final Expression<? extends Y> x, final Y y) {
        final SqmExpression<?> yExpr = this.value((Object)y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.GREATER_THAN, yExpr, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate greaterThanOrEqualTo(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.GREATER_THAN_OR_EQUAL, (SqmExpression)y, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate greaterThanOrEqualTo(final Expression<? extends Y> x, final Y y) {
        final SqmExpression<?> yExpr = this.value((Object)y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.GREATER_THAN_OR_EQUAL, yExpr, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate lessThan(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.LESS_THAN, (SqmExpression)y, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate lessThan(final Expression<? extends Y> x, final Y y) {
        final SqmExpression<?> yExpr = this.value((Object)y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.LESS_THAN, yExpr, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate lessThanOrEqualTo(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.LESS_THAN_OR_EQUAL, (SqmExpression)y, this);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> SqmPredicate lessThanOrEqualTo(final Expression<? extends Y> x, final Y y) {
        final SqmExpression<?> yExpr = this.value((Object)y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.LESS_THAN_OR_EQUAL, yExpr, this);
    }
    
    @Override
    public SqmPredicate gt(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.GREATER_THAN, (SqmExpression)y, this);
    }
    
    @Override
    public SqmPredicate gt(final Expression<? extends Number> x, final Number y) {
        final SqmExpression<?> yExpr = this.value((Object)y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.GREATER_THAN, yExpr, this);
    }
    
    @Override
    public SqmPredicate ge(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.GREATER_THAN_OR_EQUAL, (SqmExpression)y, this);
    }
    
    @Override
    public SqmPredicate ge(final Expression<? extends Number> x, final Number y) {
        final SqmExpression<?> yExpr = this.value((Object)y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.GREATER_THAN_OR_EQUAL, yExpr, this);
    }
    
    @Override
    public SqmPredicate lt(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.LESS_THAN, (SqmExpression)y, this);
    }
    
    @Override
    public SqmPredicate lt(final Expression<? extends Number> x, final Number y) {
        final SqmExpression<?> yExpr = this.value((Object)y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.LESS_THAN, yExpr, this);
    }
    
    @Override
    public SqmPredicate le(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.LESS_THAN_OR_EQUAL, (SqmExpression)y, this);
    }
    
    @Override
    public SqmPredicate le(final Expression<? extends Number> x, final Number y) {
        final SqmExpression<?> yExpr = this.value((Object)y, (SqmExpression)x);
        return new SqmComparisonPredicate((SqmExpression)x, ComparisonOperator.LESS_THAN_OR_EQUAL, yExpr, this);
    }
    
    @Override
    public <C extends Collection<?>> SqmPredicate isEmpty(final Expression<C> collection) {
        return new SqmEmptinessPredicate((SqmPluralValuedSimplePath)collection, false, this);
    }
    
    @Override
    public <C extends Collection<?>> SqmPredicate isNotEmpty(final Expression<C> collection) {
        return new SqmEmptinessPredicate((SqmPluralValuedSimplePath)collection, true, this);
    }
    
    @Override
    public <E, C extends Collection<E>> SqmPredicate isMember(final Expression<E> elem, final Expression<C> collection) {
        return this.createSqmMemberOfPredicate((SqmExpression)elem, (SqmPath)collection, false, this);
    }
    
    @Override
    public <E, C extends Collection<E>> SqmPredicate isMember(final E elem, final Expression<C> collection) {
        return this.createSqmMemberOfPredicate(this.value(elem), (SqmPath)collection, false, this);
    }
    
    @Override
    public <E, C extends Collection<E>> SqmPredicate isNotMember(final Expression<E> elem, final Expression<C> collection) {
        return this.createSqmMemberOfPredicate((SqmExpression)elem, (SqmPath)collection, true, this);
    }
    
    @Override
    public <E, C extends Collection<E>> SqmPredicate isNotMember(final E elem, final Expression<C> collection) {
        return this.createSqmMemberOfPredicate(this.value(elem), (SqmPath)collection, true, this);
    }
    
    private SqmMemberOfPredicate createSqmMemberOfPredicate(final SqmExpression<?> elem, final SqmPath<?> collection, final boolean negated, final NodeBuilder nodeBuilder) {
        if (collection instanceof SqmPluralValuedSimplePath) {
            return new SqmMemberOfPredicate(elem, (SqmPluralValuedSimplePath)collection, negated, this);
        }
        throw new SemanticException("Operand of 'member of' operator must be a plural path");
    }
    
    @Override
    public SqmPredicate like(final Expression<String> searchString, final Expression<String> pattern) {
        return new SqmLikePredicate((SqmExpression)searchString, (SqmExpression)pattern, this);
    }
    
    @Override
    public SqmPredicate like(final Expression<String> searchString, final String pattern) {
        return new SqmLikePredicate((SqmExpression)searchString, this.value(pattern, (SqmExpression)searchString), this);
    }
    
    @Override
    public SqmPredicate like(final Expression<String> searchString, final Expression<String> pattern, final Expression<Character> escapeChar) {
        return new SqmLikePredicate((SqmExpression)searchString, (SqmExpression)pattern, (SqmExpression)escapeChar, this);
    }
    
    @Override
    public SqmPredicate like(final Expression<String> searchString, final Expression<String> pattern, final char escapeChar) {
        return new SqmLikePredicate((SqmExpression)searchString, (SqmExpression)pattern, this.literal(Character.valueOf(escapeChar)), this);
    }
    
    @Override
    public SqmPredicate like(final Expression<String> searchString, final String pattern, final Expression<Character> escapeChar) {
        return new SqmLikePredicate((SqmExpression)searchString, this.value(pattern, (SqmExpression)searchString), (SqmExpression)escapeChar, this);
    }
    
    @Override
    public SqmPredicate like(final Expression<String> searchString, final String pattern, final char escapeChar) {
        return new SqmLikePredicate((SqmExpression)searchString, this.value(pattern, (SqmExpression)searchString), this.literal(Character.valueOf(escapeChar)), this);
    }
    
    @Override
    public SqmPredicate ilike(final Expression<String> searchString, final Expression<String> pattern) {
        return new SqmLikePredicate((SqmExpression)searchString, (SqmExpression)pattern, false, false, this);
    }
    
    @Override
    public SqmPredicate ilike(final Expression<String> searchString, final String pattern) {
        return new SqmLikePredicate((SqmExpression)searchString, this.value(pattern, (SqmExpression)searchString), false, false, this);
    }
    
    @Override
    public SqmPredicate ilike(final Expression<String> searchString, final Expression<String> pattern, final Expression<Character> escapeChar) {
        return new SqmLikePredicate((SqmExpression)searchString, (SqmExpression)pattern, (SqmExpression)escapeChar, false, false, this);
    }
    
    @Override
    public SqmPredicate ilike(final Expression<String> searchString, final Expression<String> pattern, final char escapeChar) {
        return new SqmLikePredicate((SqmExpression)searchString, (SqmExpression)pattern, this.literal(Character.valueOf(escapeChar)), false, false, this);
    }
    
    @Override
    public SqmPredicate ilike(final Expression<String> searchString, final String pattern, final Expression<Character> escapeChar) {
        return new SqmLikePredicate((SqmExpression)searchString, this.value(pattern, (SqmExpression)searchString), (SqmExpression)escapeChar, false, false, this);
    }
    
    @Override
    public SqmPredicate ilike(final Expression<String> searchString, final String pattern, final char escapeChar) {
        return new SqmLikePredicate((SqmExpression)searchString, this.value(pattern, (SqmExpression)searchString), this.literal(Character.valueOf(escapeChar)), false, false, this);
    }
    
    @Override
    public SqmPredicate notLike(final Expression<String> x, final Expression<String> pattern) {
        return this.not((Expression<Boolean>)this.like(x, pattern));
    }
    
    @Override
    public SqmPredicate notLike(final Expression<String> x, final String pattern) {
        return this.not((Expression<Boolean>)this.like(x, pattern));
    }
    
    @Override
    public SqmPredicate notLike(final Expression<String> x, final Expression<String> pattern, final Expression<Character> escapeChar) {
        return this.not((Expression<Boolean>)this.like(x, pattern, escapeChar));
    }
    
    @Override
    public SqmPredicate notLike(final Expression<String> x, final Expression<String> pattern, final char escapeChar) {
        return this.not((Expression<Boolean>)this.like(x, pattern, escapeChar));
    }
    
    @Override
    public SqmPredicate notLike(final Expression<String> x, final String pattern, final Expression<Character> escapeChar) {
        return this.not((Expression<Boolean>)this.like(x, pattern, escapeChar));
    }
    
    @Override
    public SqmPredicate notLike(final Expression<String> x, final String pattern, final char escapeChar) {
        return this.not((Expression<Boolean>)this.like(x, pattern, escapeChar));
    }
    
    @Override
    public SqmPredicate notIlike(final Expression<String> x, final Expression<String> pattern) {
        return this.not((Expression<Boolean>)this.ilike(x, pattern));
    }
    
    @Override
    public SqmPredicate notIlike(final Expression<String> x, final String pattern) {
        return this.not((Expression<Boolean>)this.ilike(x, pattern));
    }
    
    @Override
    public SqmPredicate notIlike(final Expression<String> x, final Expression<String> pattern, final Expression<Character> escapeChar) {
        return this.not((Expression<Boolean>)this.ilike(x, pattern, escapeChar));
    }
    
    @Override
    public SqmPredicate notIlike(final Expression<String> x, final Expression<String> pattern, final char escapeChar) {
        return this.not((Expression<Boolean>)this.ilike(x, pattern, escapeChar));
    }
    
    @Override
    public SqmPredicate notIlike(final Expression<String> x, final String pattern, final Expression<Character> escapeChar) {
        return this.not((Expression<Boolean>)this.ilike(x, pattern, escapeChar));
    }
    
    @Override
    public SqmPredicate notIlike(final Expression<String> x, final String pattern, final char escapeChar) {
        return this.not((Expression<Boolean>)this.ilike(x, pattern, escapeChar));
    }
    
    @Override
    public <T> SqmInPredicate<T> in(final Expression<? extends T> expression) {
        return new SqmInListPredicate<T>((SqmExpression)expression, this);
    }
    
    @Override
    public <T> SqmInPredicate<T> in(final Expression<? extends T> expression, final Expression<? extends T>... values) {
        final List<SqmExpression<T>> listExpressions = new ArrayList<SqmExpression<T>>(values.length);
        for (final Expression<? extends T> value : values) {
            listExpressions.add((SqmExpression)value);
        }
        return new SqmInListPredicate<T>((SqmExpression)expression, listExpressions, this);
    }
    
    @Override
    public <T> SqmInPredicate<T> in(final Expression<? extends T> expression, final T... values) {
        final SqmExpression<T> sqmExpression = (SqmExpression)expression;
        final List<SqmExpression<T>> listExpressions = new ArrayList<SqmExpression<T>>(values.length);
        for (final T value : values) {
            listExpressions.add(this.value(value, (SqmExpression<? extends T>)sqmExpression));
        }
        return new SqmInListPredicate<T>(sqmExpression, listExpressions, this);
    }
    
    @Override
    public <T> SqmInPredicate<T> in(final Expression<? extends T> expression, final Collection<T> values) {
        final SqmExpression<T> sqmExpression = (SqmExpression)expression;
        final List<SqmExpression<T>> listExpressions = new ArrayList<SqmExpression<T>>(values.size());
        for (final T value : values) {
            listExpressions.add(this.value(value, (SqmExpression<? extends T>)sqmExpression));
        }
        return new SqmInListPredicate<T>(sqmExpression, listExpressions, this);
    }
    
    @Override
    public <T> SqmInPredicate<T> in(final Expression<? extends T> expression, final SqmSubQuery<T> subQuery) {
        return new SqmInSubQueryPredicate<T>((SqmExpression)expression, subQuery, this);
    }
    
    @Override
    public SqmPredicate exists(final Subquery<?> subQuery) {
        return new SqmExistsPredicate((SqmExpression)subQuery, this);
    }
    
    @Override
    public <M extends Map<?, ?>> SqmPredicate isMapEmpty(final JpaExpression<M> mapExpression) {
        return new SqmEmptinessPredicate((SqmPluralValuedSimplePath)mapExpression, false, this);
    }
    
    @Override
    public <M extends Map<?, ?>> SqmPredicate isMapNotEmpty(final JpaExpression<M> mapExpression) {
        return new SqmEmptinessPredicate((SqmPluralValuedSimplePath)mapExpression, true, this);
    }
    
    private Object readResolve() throws InvalidObjectException {
        SqmCriteriaNodeBuilder.LOG.trace("Resolving serialized SqmCriteriaNodeBuilder");
        return locateSessionFactoryOnDeserialization(this.uuid, this.name).getCriteriaBuilder();
    }
    
    private static SessionFactory locateSessionFactoryOnDeserialization(final String uuid, final String name) throws InvalidObjectException {
        final SessionFactory uuidResult = SessionFactoryRegistry.INSTANCE.getSessionFactory(uuid);
        if (uuidResult != null) {
            SqmCriteriaNodeBuilder.LOG.debugf("Resolved SessionFactory by UUID [%s]", uuid);
            return uuidResult;
        }
        if (name != null) {
            final SessionFactory namedResult = SessionFactoryRegistry.INSTANCE.getNamedSessionFactory(name);
            if (namedResult != null) {
                SqmCriteriaNodeBuilder.LOG.debugf("Resolved SessionFactory by name [%s]", name);
                return namedResult;
            }
        }
        throw new InvalidObjectException("Could not find a SessionFactory [uuid=" + uuid + ",name=" + name);
    }
    
    @Override
    public <T> SqmFunction<T> sql(final String pattern, final Class<T> type, final Expression<?>... arguments) {
        final List<SqmExpression<?>> sqmArguments = new ArrayList<SqmExpression<?>>(expressionList(arguments));
        sqmArguments.add(0, this.literal(pattern));
        return this.getFunctionDescriptor("sql").generateSqmExpression(sqmArguments, this.getTypeConfiguration().standardBasicTypeForJavaType(type), this.queryEngine);
    }
    
    @Override
    public SqmFunction<String> format(final Expression<? extends TemporalAccessor> datetime, final String pattern) {
        final SqmFormat sqmFormat = new SqmFormat(pattern, null, this);
        return (SqmFunction<String>)this.getFunctionDescriptor("format").generateSqmExpression(Arrays.asList((SqmExpression)datetime, sqmFormat), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    private <T> SqmFunction<T> extract(final Expression<? extends TemporalAccessor> datetime, final TemporalUnit temporalUnit, final Class<T> type) {
        return (SqmFunction<T>)this.getFunctionDescriptor("extract").generateSqmExpression(Arrays.asList(new SqmExtractUnit(temporalUnit, this.getTypeConfiguration().standardBasicTypeForJavaType(type), this), (SqmTypedNode)datetime), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Integer> year(final Expression<? extends TemporalAccessor> datetime) {
        return this.extract(datetime, TemporalUnit.YEAR, Integer.class);
    }
    
    @Override
    public SqmFunction<Integer> month(final Expression<? extends TemporalAccessor> datetime) {
        return this.extract(datetime, TemporalUnit.MONTH, Integer.class);
    }
    
    @Override
    public SqmFunction<Integer> day(final Expression<? extends TemporalAccessor> datetime) {
        return this.extract(datetime, TemporalUnit.DAY, Integer.class);
    }
    
    @Override
    public SqmFunction<Integer> hour(final Expression<? extends TemporalAccessor> datetime) {
        return this.extract(datetime, TemporalUnit.HOUR, Integer.class);
    }
    
    @Override
    public SqmFunction<Integer> minute(final Expression<? extends TemporalAccessor> datetime) {
        return this.extract(datetime, TemporalUnit.MINUTE, Integer.class);
    }
    
    @Override
    public SqmFunction<Float> second(final Expression<? extends TemporalAccessor> datetime) {
        return this.extract(datetime, TemporalUnit.SECOND, Float.class);
    }
    
    @Override
    public <T extends TemporalAccessor> SqmFunction<T> truncate(final Expression<T> datetime, final TemporalUnit temporalUnit) {
        return (SqmFunction<T>)this.getFunctionDescriptor("trunc").generateSqmExpression(Arrays.asList((SqmTypedNode)datetime, new SqmExtractUnit(temporalUnit, this.getIntegerType(), this)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final String replacement, final int start) {
        return this.overlay(string, replacement, (Expression<Integer>)this.value(Integer.valueOf(start)), (Expression<Integer>)null);
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final int start) {
        return this.overlay(string, replacement, (Expression<Integer>)this.value(Integer.valueOf(start)), (Expression<Integer>)null);
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final String replacement, final Expression<Integer> start) {
        return this.overlay(string, (Expression<String>)this.value(replacement), start, (Expression<Integer>)null);
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final Expression<Integer> start) {
        return this.overlay(string, replacement, start, (Expression<Integer>)null);
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final String replacement, final int start, final int length) {
        return this.overlay(string, (Expression<String>)this.value(replacement), (Expression<Integer>)this.value(Integer.valueOf(start)), (Expression<Integer>)this.value(Integer.valueOf(length)));
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final int start, final int length) {
        return this.overlay(string, replacement, (Expression<Integer>)this.value(Integer.valueOf(start)), (Expression<Integer>)this.value(Integer.valueOf(length)));
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final String replacement, final Expression<Integer> start, final int length) {
        return this.overlay(string, (Expression<String>)this.value(replacement), start, (Expression<Integer>)this.value(Integer.valueOf(length)));
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final Expression<Integer> start, final int length) {
        return this.overlay(string, replacement, start, (Expression<Integer>)this.value(Integer.valueOf(length)));
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final String replacement, final int start, final Expression<Integer> length) {
        return this.overlay(string, (Expression<String>)this.value(replacement), (Expression<Integer>)this.value(Integer.valueOf(start)), length);
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final int start, final Expression<Integer> length) {
        return this.overlay(string, replacement, (Expression<Integer>)this.value(Integer.valueOf(start)), length);
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final String replacement, final Expression<Integer> start, final Expression<Integer> length) {
        return this.overlay(string, (Expression<String>)this.value(replacement), start, length);
    }
    
    @Override
    public SqmFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final Expression<Integer> start, final Expression<Integer> length) {
        final SqmExpression<String> sqmString = (SqmExpression)string;
        final SqmExpression<String> sqmReplacement = (SqmExpression)replacement;
        final SqmExpression<Integer> sqmStart = (SqmExpression)start;
        return (SqmFunction<String>)this.getFunctionDescriptor("overlay").generateSqmExpression((length == null) ? Arrays.asList(sqmString, sqmReplacement, sqmStart) : Arrays.asList(sqmString, sqmReplacement, sqmStart, (SqmExpression)length), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<String> pad(final Expression<String> x, final int length) {
        return this.pad((CriteriaBuilder.Trimspec)null, x, (Expression<Integer>)this.value(Integer.valueOf(length)), (Expression<Character>)null);
    }
    
    @Override
    public SqmFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final int length) {
        return this.pad(ts, x, (Expression<Integer>)this.value(Integer.valueOf(length)), (Expression<Character>)null);
    }
    
    @Override
    public SqmFunction<String> pad(final Expression<String> x, final Expression<Integer> length) {
        return this.pad((CriteriaBuilder.Trimspec)null, x, length, (Expression<Character>)null);
    }
    
    @Override
    public SqmFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final Expression<Integer> length) {
        return this.pad(ts, x, length, (Expression<Character>)null);
    }
    
    @Override
    public SqmFunction<String> pad(final Expression<String> x, final int length, final char padChar) {
        return this.pad((CriteriaBuilder.Trimspec)null, x, (Expression<Integer>)this.value(Integer.valueOf(length)), (Expression<Character>)this.value(Character.valueOf(padChar)));
    }
    
    @Override
    public SqmFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final int length, final char padChar) {
        return this.pad(ts, x, (Expression<Integer>)this.value(Integer.valueOf(length)), (Expression<Character>)this.value(Character.valueOf(padChar)));
    }
    
    @Override
    public SqmFunction<String> pad(final Expression<String> x, final int length, final Expression<Character> padChar) {
        return this.pad((CriteriaBuilder.Trimspec)null, x, (Expression<Integer>)this.value(Integer.valueOf(length)), padChar);
    }
    
    @Override
    public SqmFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final int length, final Expression<Character> padChar) {
        return this.pad(ts, x, (Expression<Integer>)this.value(Integer.valueOf(length)), padChar);
    }
    
    @Override
    public SqmFunction<String> pad(final Expression<String> x, final Expression<Integer> length, final char padChar) {
        return this.pad((CriteriaBuilder.Trimspec)null, x, length, (Expression<Character>)this.value(Character.valueOf(padChar)));
    }
    
    @Override
    public SqmFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final Expression<Integer> length, final char padChar) {
        return this.pad(ts, x, length, (Expression<Character>)this.value(Character.valueOf(padChar)));
    }
    
    @Override
    public SqmFunction<String> pad(final Expression<String> x, final Expression<Integer> length, final Expression<Character> padChar) {
        return this.pad((CriteriaBuilder.Trimspec)null, x, length, padChar);
    }
    
    @Override
    public SqmFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final Expression<Integer> length, final Expression<Character> padChar) {
        final SqmExpression<String> source = (SqmExpression)x;
        final SqmExpression<Integer> sqmLength = (SqmExpression)length;
        final SqmTrimSpecification padSpec = new SqmTrimSpecification((ts == null) ? TrimSpec.TRAILING : TrimSpec.fromCriteriaTrimSpec(ts), this);
        return (SqmFunction<String>)this.getFunctionDescriptor("pad").generateSqmExpression((padChar != null) ? Arrays.asList(source, sqmLength, padSpec, (SqmExpression)padChar) : Arrays.asList(source, sqmLength, padSpec), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public JpaFunction<String> repeat(final Expression<String> x, final Expression<Integer> times) {
        return (JpaFunction<String>)this.getFunctionDescriptor("repeat").generateSqmExpression(Arrays.asList((SqmExpression)x, (SqmExpression)times), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public JpaFunction<String> repeat(final Expression<String> x, final int times) {
        return this.repeat(x, this.value(Integer.valueOf(times)));
    }
    
    @Override
    public JpaFunction<String> repeat(final String x, final Expression<Integer> times) {
        return this.repeat(this.value(x), times);
    }
    
    @Override
    public SqmFunction<String> left(final Expression<String> x, final int length) {
        return this.left(x, (Expression<Integer>)this.value(Integer.valueOf(length)));
    }
    
    @Override
    public SqmFunction<String> left(final Expression<String> x, final Expression<Integer> length) {
        return (SqmFunction<String>)this.getFunctionDescriptor("left").generateSqmExpression(Arrays.asList((SqmExpression)x, (SqmExpression)length), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<String> right(final Expression<String> x, final int length) {
        return this.right(x, (Expression<Integer>)this.value(Integer.valueOf(length)));
    }
    
    @Override
    public SqmFunction<String> right(final Expression<String> x, final Expression<Integer> length) {
        return (SqmFunction<String>)this.getFunctionDescriptor("right").generateSqmExpression(Arrays.asList((SqmExpression)x, (SqmExpression)length), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<String> replace(final Expression<String> x, final String pattern, final String replacement) {
        final SqmExpression<String> sqmPattern = this.value(pattern);
        return this.replace(x, (Expression<String>)sqmPattern, (Expression<String>)this.value(replacement, sqmPattern));
    }
    
    @Override
    public SqmFunction<String> replace(final Expression<String> x, final String pattern, final Expression<String> replacement) {
        return this.replace(x, (Expression<String>)this.value(pattern), replacement);
    }
    
    @Override
    public SqmFunction<String> replace(final Expression<String> x, final Expression<String> pattern, final String replacement) {
        return this.replace(x, pattern, (Expression<String>)this.value(replacement));
    }
    
    @Override
    public SqmFunction<String> replace(final Expression<String> x, final Expression<String> pattern, final Expression<String> replacement) {
        return (SqmFunction<String>)this.getFunctionDescriptor("replace").generateSqmExpression(Arrays.asList((SqmExpression)x, (SqmExpression)pattern, (SqmExpression)replacement), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<String> collate(final Expression<String> x, final String collation) {
        final SqmCollation sqmCollation = new SqmCollation(collation, null, this);
        return (SqmFunction<String>)this.getFunctionDescriptor("collate").generateSqmExpression(Arrays.asList((SqmExpression)x, sqmCollation), (ReturnableType<Object>)null, this.getQueryEngine());
    }
    
    @Override
    public SqmFunction<Double> log10(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("log10").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> log(final Number b, final Expression<? extends Number> x) {
        return this.log((Expression<? extends Number>)this.value(b), x);
    }
    
    @Override
    public SqmFunction<Double> log(final Expression<? extends Number> b, final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("log").generateSqmExpression(Arrays.asList((SqmTypedNode)b, (SqmTypedNode)x), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> pi() {
        return (SqmFunction<Double>)this.getFunctionDescriptor("pi").generateSqmExpression((ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> sin(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("sin").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> cos(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("cos").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> tan(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("tan").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> asin(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("asin").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> acos(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("acos").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> atan(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("atan").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> atan2(final Number y, final Expression<? extends Number> x) {
        return this.atan2((Expression<? extends Number>)this.value(y), x);
    }
    
    @Override
    public SqmFunction<Double> atan2(final Expression<? extends Number> y, final Number x) {
        return this.atan2(y, (Expression<? extends Number>)this.value(x));
    }
    
    @Override
    public SqmFunction<Double> atan2(final Expression<? extends Number> y, final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("atan2").generateSqmExpression(Arrays.asList((SqmTypedNode)y, (SqmTypedNode)x), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> sinh(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("sinh").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> cosh(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("cosh").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> tanh(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("tanh").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> degrees(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("degrees").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmFunction<Double> radians(final Expression<? extends Number> x) {
        return (SqmFunction<Double>)this.getFunctionDescriptor("radians").generateSqmExpression((SqmTypedNode)x, (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmWindow createWindow() {
        return new SqmWindow(this);
    }
    
    @Override
    public SqmWindowFrame frameUnboundedPreceding() {
        return new SqmWindowFrame(this, FrameKind.UNBOUNDED_PRECEDING);
    }
    
    @Override
    public SqmWindowFrame frameBetweenPreceding(final int offset) {
        return new SqmWindowFrame(this, FrameKind.OFFSET_PRECEDING, this.literal(Integer.valueOf(offset)));
    }
    
    @Override
    public SqmWindowFrame frameBetweenPreceding(final Expression<?> offset) {
        return new SqmWindowFrame(this, FrameKind.OFFSET_PRECEDING, (SqmExpression)offset);
    }
    
    @Override
    public SqmWindowFrame frameCurrentRow() {
        return new SqmWindowFrame(this, FrameKind.CURRENT_ROW);
    }
    
    @Override
    public SqmWindowFrame frameBetweenFollowing(final int offset) {
        return new SqmWindowFrame(this, FrameKind.OFFSET_FOLLOWING, this.literal(Integer.valueOf(offset)));
    }
    
    @Override
    public SqmWindowFrame frameBetweenFollowing(final Expression<?> offset) {
        return new SqmWindowFrame(this, FrameKind.OFFSET_FOLLOWING, (SqmExpression)offset);
    }
    
    @Override
    public SqmWindowFrame frameUnboundedFollowing() {
        return new SqmWindowFrame(this, FrameKind.UNBOUNDED_FOLLOWING);
    }
    
    @Override
    public <T> SqmExpression<T> windowFunction(final String name, final Class<T> type, final JpaWindow window, final Expression<?>... args) {
        final SqmExpression<T> function = (SqmExpression<T>)this.getFunctionDescriptor(name).generateSqmExpression(expressionList(args), (ReturnableType<Object>)null, this.queryEngine);
        return new SqmOver<T>(function, (SqmWindow)window);
    }
    
    @Override
    public SqmExpression<Long> rowNumber(final JpaWindow window) {
        return this.windowFunction("row_number", Long.class, window, (Expression<?>[])new Expression[0]);
    }
    
    @Override
    public <T> SqmExpression<T> firstValue(final Expression<T> argument, final JpaWindow window) {
        return this.windowFunction("first_value", (Class<T>)argument.getJavaType(), window, (Expression<?>[])new Expression[] { argument });
    }
    
    @Override
    public <T> SqmExpression<T> lastValue(final Expression<T> argument, final JpaWindow window) {
        return this.windowFunction("last_value", (Class<T>)argument.getJavaType(), window, (Expression<?>[])new Expression[] { argument });
    }
    
    @Override
    public <T> SqmExpression<T> nthValue(final Expression<T> argument, final int n, final JpaWindow window) {
        return this.nthValue(argument, (Expression<Integer>)this.literal(Integer.valueOf(n)), window);
    }
    
    @Override
    public <T> SqmExpression<T> nthValue(final Expression<T> argument, final Expression<Integer> n, final JpaWindow window) {
        return this.windowFunction("nth_value", (Class<T>)argument.getJavaType(), window, (Expression<?>[])new Expression[] { argument, n });
    }
    
    @Override
    public SqmExpression<Long> rank(final JpaWindow window) {
        return this.windowFunction("rank", Long.class, window, (Expression<?>[])new Expression[0]);
    }
    
    @Override
    public SqmExpression<Long> denseRank(final JpaWindow window) {
        return this.windowFunction("dense_rank", Long.class, window, (Expression<?>[])new Expression[0]);
    }
    
    @Override
    public SqmExpression<Double> percentRank(final JpaWindow window) {
        return this.windowFunction("percent_rank", Double.class, window, (Expression<?>[])new Expression[0]);
    }
    
    @Override
    public SqmExpression<Double> cumeDist(final JpaWindow window) {
        return this.windowFunction("cume_dist", Double.class, window, (Expression<?>[])new Expression[0]);
    }
    
    @Override
    public <T> SqmExpression<T> functionAggregate(final String name, final Class<T> type, final JpaPredicate filter, final Expression<?>... args) {
        return this.functionAggregate(name, type, filter, (JpaWindow)null, args);
    }
    
    @Override
    public <T> SqmExpression<T> functionAggregate(final String name, final Class<T> type, final JpaWindow window, final Expression<?>... args) {
        return this.functionAggregate(name, type, (JpaPredicate)null, window, args);
    }
    
    @Override
    public <T> SqmExpression<T> functionAggregate(final String name, final Class<T> type, final JpaPredicate filter, final JpaWindow window, final Expression<?>... args) {
        final SqmPredicate sqmFilter = (filter != null) ? ((SqmPredicate)filter) : null;
        final SqmExpression<T> function = (SqmExpression<T>)this.getFunctionDescriptor(name).generateAggregateSqmExpression(expressionList(args), sqmFilter, (ReturnableType<Object>)null, this.queryEngine);
        if (window == null) {
            return function;
        }
        return new SqmOver<T>(function, (SqmWindow)window);
    }
    
    @Override
    public <N extends Number> SqmExpression<Number> sum(final Expression<N> argument, final JpaPredicate filter) {
        return this.sum(argument, filter, (JpaWindow)null);
    }
    
    @Override
    public <N extends Number> SqmExpression<Number> sum(final Expression<N> argument, final JpaWindow window) {
        return this.sum(argument, (JpaPredicate)null, window);
    }
    
    @Override
    public <N extends Number> SqmExpression<Number> sum(final Expression<N> argument, final JpaPredicate filter, final JpaWindow window) {
        return this.functionAggregate("sum", Number.class, filter, window, (Expression<?>[])new Expression[] { argument });
    }
    
    @Override
    public <N extends Number> SqmExpression<Double> avg(final Expression<N> argument, final JpaPredicate filter) {
        return this.avg(argument, filter, (JpaWindow)null);
    }
    
    @Override
    public <N extends Number> SqmExpression<Double> avg(final Expression<N> argument, final JpaWindow window) {
        return this.avg(argument, (JpaPredicate)null, window);
    }
    
    @Override
    public <N extends Number> SqmExpression<Double> avg(final Expression<N> argument, final JpaPredicate filter, final JpaWindow window) {
        return this.functionAggregate("avg", Double.class, filter, window, (Expression<?>[])new Expression[] { argument });
    }
    
    @Override
    public SqmExpression<Long> count(final Expression<?> argument, final JpaPredicate filter) {
        return this.count(argument, filter, (JpaWindow)null);
    }
    
    @Override
    public SqmExpression<Long> count(final Expression<?> argument, final JpaWindow window) {
        return this.count(argument, (JpaPredicate)null, window);
    }
    
    @Override
    public SqmExpression<Long> count(final Expression<?> argument, final JpaPredicate filter, final JpaWindow window) {
        return this.functionAggregate("count", Long.class, filter, window, (Expression<?>[])new Expression[] { argument });
    }
    
    @Override
    public <T> SqmExpression<T> functionWithinGroup(final String name, final Class<T> type, final JpaOrder order, final Expression<?>... args) {
        return this.functionWithinGroup(name, type, order, (JpaPredicate)null, (JpaWindow)null, args);
    }
    
    @Override
    public <T> SqmExpression<T> functionWithinGroup(final String name, final Class<T> type, final JpaOrder order, final JpaPredicate filter, final Expression<?>... args) {
        return this.functionWithinGroup(name, type, order, filter, (JpaWindow)null, args);
    }
    
    @Override
    public <T> SqmExpression<T> functionWithinGroup(final String name, final Class<T> type, final JpaOrder order, final JpaWindow window, final Expression<?>... args) {
        return this.functionWithinGroup(name, type, order, (JpaPredicate)null, window, args);
    }
    
    @Override
    public <T> SqmExpression<T> functionWithinGroup(final String name, final Class<T> type, final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<?>... args) {
        final SqmOrderByClause withinGroupClause = new SqmOrderByClause();
        if (order != null) {
            withinGroupClause.addSortSpecification((SqmSortSpecification)order);
        }
        final SqmPredicate sqmFilter = (filter != null) ? ((SqmPredicate)filter) : null;
        final SqmExpression<T> function = (SqmExpression<T>)this.getFunctionDescriptor(name).generateOrderedSetAggregateSqmExpression(expressionList(args), sqmFilter, withinGroupClause, (ReturnableType<Object>)null, this.queryEngine);
        if (window == null) {
            return function;
        }
        return new SqmOver<T>(function, (SqmWindow)window);
    }
    
    @Override
    public SqmExpression<String> listagg(final JpaOrder order, final Expression<String> argument, final String separator) {
        return this.listagg(order, (JpaPredicate)null, (JpaWindow)null, argument, separator);
    }
    
    @Override
    public SqmExpression<String> listagg(final JpaOrder order, final Expression<String> argument, final Expression<String> separator) {
        return this.listagg(order, (JpaPredicate)null, (JpaWindow)null, argument, separator);
    }
    
    @Override
    public SqmExpression<String> listagg(final JpaOrder order, final JpaPredicate filter, final Expression<String> argument, final String separator) {
        return this.listagg(order, filter, (JpaWindow)null, argument, separator);
    }
    
    @Override
    public SqmExpression<String> listagg(final JpaOrder order, final JpaPredicate filter, final Expression<String> argument, final Expression<String> separator) {
        return this.listagg(order, filter, (JpaWindow)null, argument, separator);
    }
    
    @Override
    public SqmExpression<String> listagg(final JpaOrder order, final JpaWindow window, final Expression<String> argument, final String separator) {
        return this.listagg(order, (JpaPredicate)null, window, argument, separator);
    }
    
    @Override
    public SqmExpression<String> listagg(final JpaOrder order, final JpaWindow window, final Expression<String> argument, final Expression<String> separator) {
        return this.listagg(order, (JpaPredicate)null, window, argument, separator);
    }
    
    @Override
    public SqmExpression<String> listagg(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<String> argument, final String separator) {
        return this.listagg(order, filter, window, argument, (Expression<String>)this.literal(separator));
    }
    
    @Override
    public SqmExpression<String> listagg(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<String> argument, final Expression<String> separator) {
        return this.functionWithinGroup("listagg", String.class, order, filter, window, (Expression<?>[])new Expression[] { argument, separator });
    }
    
    @Override
    public <T> SqmExpression<T> mode(final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.mode((JpaPredicate)null, (JpaWindow)null, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> mode(final JpaPredicate filter, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.mode(filter, (JpaWindow)null, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> mode(final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.mode((JpaPredicate)null, window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> mode(final JpaPredicate filter, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.functionWithinGroup("mode", (Class<T>)sortExpression.getJavaType(), (JpaOrder)this.sort((JpaExpression<?>)(SqmExpression)sortExpression, sortOrder, nullPrecedence), filter, window, (Expression<?>[])new Expression[0]);
    }
    
    @Override
    public <T> SqmExpression<T> percentileCont(final Expression<? extends Number> argument, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.percentileCont(argument, (JpaPredicate)null, (JpaWindow)null, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> percentileCont(final Expression<? extends Number> argument, final JpaPredicate filter, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.percentileCont(argument, filter, (JpaWindow)null, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> percentileCont(final Expression<? extends Number> argument, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.percentileCont(argument, (JpaPredicate)null, window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> percentileCont(final Expression<? extends Number> argument, final JpaPredicate filter, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.functionWithinGroup("percentile_cont", (Class<T>)sortExpression.getJavaType(), (JpaOrder)this.sort((JpaExpression<?>)(SqmExpression)sortExpression, sortOrder, nullPrecedence), filter, window, (Expression<?>[])new Expression[] { argument });
    }
    
    @Override
    public <T> SqmExpression<T> percentileDisc(final Expression<? extends Number> argument, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.percentileDisc(argument, (JpaPredicate)null, (JpaWindow)null, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> percentileDisc(final Expression<? extends Number> argument, final JpaPredicate filter, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.percentileDisc(argument, filter, (JpaWindow)null, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> percentileDisc(final Expression<? extends Number> argument, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.percentileDisc(argument, (JpaPredicate)null, window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> SqmExpression<T> percentileDisc(final Expression<? extends Number> argument, final JpaPredicate filter, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.functionWithinGroup("percentile_disc", (Class<T>)sortExpression.getJavaType(), (JpaOrder)this.sort((JpaExpression<?>)(SqmExpression)sortExpression, sortOrder, nullPrecedence), filter, window, (Expression<?>[])new Expression[] { argument });
    }
    
    @Override
    public SqmExpression<Long> rank(final JpaOrder order, final Expression<?>... arguments) {
        return this.functionWithinGroup("rank", Long.class, order, (JpaPredicate)null, (JpaWindow)null, arguments);
    }
    
    @Override
    public SqmExpression<Long> rank(final JpaOrder order, final JpaPredicate filter, final Expression<?>... arguments) {
        return this.functionWithinGroup("rank", Long.class, order, filter, (JpaWindow)null, arguments);
    }
    
    @Override
    public SqmExpression<Long> rank(final JpaOrder order, final JpaWindow window, final Expression<?>... arguments) {
        return this.functionWithinGroup("rank", Long.class, order, (JpaPredicate)null, window, arguments);
    }
    
    @Override
    public SqmExpression<Long> rank(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<?>... arguments) {
        return this.functionWithinGroup("rank", Long.class, order, filter, window, arguments);
    }
    
    @Override
    public SqmExpression<Double> percentRank(final JpaOrder order, final Expression<?>... arguments) {
        return this.percentRank(order, (JpaPredicate)null, (JpaWindow)null, arguments);
    }
    
    @Override
    public SqmExpression<Double> percentRank(final JpaOrder order, final JpaPredicate filter, final Expression<?>... arguments) {
        return this.percentRank(order, filter, (JpaWindow)null, arguments);
    }
    
    @Override
    public SqmExpression<Double> percentRank(final JpaOrder order, final JpaWindow window, final Expression<?>... arguments) {
        return this.percentRank(order, (JpaPredicate)null, window, arguments);
    }
    
    @Override
    public SqmExpression<Double> percentRank(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<?>... arguments) {
        return this.functionWithinGroup("percent_rank", Double.class, order, filter, window, arguments);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayAgg(final JpaOrder order, final Expression<? extends T> argument) {
        return this.arrayAgg(order, (JpaPredicate)null, (JpaWindow)null, argument);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayAgg(final JpaOrder order, final JpaPredicate filter, final Expression<? extends T> argument) {
        return this.arrayAgg(order, filter, (JpaWindow)null, argument);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayAgg(final JpaOrder order, final JpaWindow window, final Expression<? extends T> argument) {
        return this.arrayAgg(order, (JpaPredicate)null, window, argument);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayAgg(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<? extends T> argument) {
        return this.functionWithinGroup("array_agg", (Class<T[]>)null, order, filter, window, (Expression<?>[])new Expression[] { argument });
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayLiteral(final T... elements) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array").generateSqmExpression(this.literals(elements), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<Integer> arrayPosition(final Expression<T[]> arrayExpression, final T element) {
        return (SqmExpression<Integer>)this.getFunctionDescriptor("array_position").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<Integer> arrayPosition(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return (SqmExpression<Integer>)this.getFunctionDescriptor("array_position").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<int[]> arrayPositions(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return (SqmExpression<int[]>)this.getFunctionDescriptor("array_positions").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<int[]> arrayPositions(final Expression<T[]> arrayExpression, final T element) {
        return (SqmExpression<int[]>)this.getFunctionDescriptor("array_positions").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<List<Integer>> arrayPositionsList(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return (SqmExpression<List<Integer>>)this.getFunctionDescriptor("array_positions_list").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<List<Integer>> arrayPositionsList(final Expression<T[]> arrayExpression, final T element) {
        return (SqmExpression<List<Integer>>)this.getFunctionDescriptor("array_positions_list").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<Integer> arrayLength(final Expression<T[]> arrayExpression) {
        return (SqmExpression<Integer>)this.getFunctionDescriptor("array_length").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayConcat(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_concat").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression1, (SqmExpression)arrayExpression2), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayConcat(final Expression<T[]> arrayExpression1, final T[] array2) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_concat").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression1, this.value(array2, (SqmExpression)arrayExpression1)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayConcat(final T[] array1, final Expression<T[]> arrayExpression2) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_concat").generateSqmExpression(Arrays.asList(this.value(array1, (SqmExpression)arrayExpression2), (SqmExpression)arrayExpression2), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayAppend(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_append").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayAppend(final Expression<T[]> arrayExpression, final T element) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_append").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayPrepend(final Expression<T> elementExpression, final Expression<T[]> arrayExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_prepend").generateSqmExpression(Arrays.asList((SqmExpression)elementExpression, (SqmExpression)arrayExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayPrepend(final T element, final Expression<T[]> arrayExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_prepend").generateSqmExpression(Arrays.asList(this.value(element), (SqmExpression)arrayExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmPredicate arrayContains(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayContains(final Expression<T[]> arrayExpression, final T element) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayContains(final T[] array, final Expression<T> elementExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains").generateSqmExpression(Arrays.asList(this.value(array), (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayContainsNullable(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains_nullable").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayContainsNullable(final Expression<T[]> arrayExpression, final T element) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains_nullable").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayContainsNullable(final T[] array, final Expression<T> elementExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains_nullable").generateSqmExpression(Arrays.asList(this.value(array), (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIncludes(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)subArrayExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIncludes(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(subArray, (SqmExpression)arrayExpression)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIncludes(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes").generateSqmExpression(Arrays.asList(this.value(array, (SqmExpression)subArrayExpression), (SqmExpression)subArrayExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIncludesNullable(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes_nullable").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)subArrayExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIncludesNullable(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes_nullable").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(subArray, (SqmExpression)arrayExpression)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIncludesNullable(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes_nullable").generateSqmExpression(Arrays.asList(this.value(array, (SqmExpression)subArrayExpression), (SqmExpression)subArrayExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIntersects(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression1, (SqmExpression)arrayExpression2), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIntersects(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression1, this.value(array2, (SqmExpression)arrayExpression1)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIntersects(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects").generateSqmExpression(Arrays.asList(this.value(array1, (SqmExpression)arrayExpression2), (SqmExpression)arrayExpression2), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIntersectsNullable(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects_nullable").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression1, (SqmExpression)arrayExpression2), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIntersectsNullable(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects_nullable").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression1, this.value(array2, (SqmExpression)arrayExpression1)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmPredicate arrayIntersectsNullable(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects_nullable").generateSqmExpression(Arrays.asList(this.value(array1, (SqmExpression)arrayExpression2), (SqmExpression)arrayExpression2), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <T> SqmExpression<T> arrayGet(final Expression<T[]> arrayExpression, final Expression<Integer> indexExpression) {
        return (SqmExpression<T>)this.getFunctionDescriptor("array_get").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)indexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T> arrayGet(final Expression<T[]> arrayExpression, final Integer index) {
        return (SqmExpression<T>)this.getFunctionDescriptor("array_get").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(index)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arraySet(final Expression<T[]> arrayExpression, final Expression<Integer> indexExpression, final Expression<T> elementExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_set").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)indexExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arraySet(final Expression<T[]> arrayExpression, final Expression<Integer> indexExpression, final T element) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_set").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)indexExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arraySet(final Expression<T[]> arrayExpression, final Integer index, final Expression<T> elementExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_set").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(index), (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arraySet(final Expression<T[]> arrayExpression, final Integer index, final T element) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_set").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(index), this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayRemove(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_remove").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayRemove(final Expression<T[]> arrayExpression, final T element) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_remove").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayRemoveIndex(final Expression<T[]> arrayExpression, final Expression<Integer> indexExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_remove_index").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)indexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayRemoveIndex(final Expression<T[]> arrayExpression, final Integer index) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_remove_index").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(index)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arraySlice(final Expression<T[]> arrayExpression, final Expression<Integer> lowerIndexExpression, final Expression<Integer> upperIndexExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_slice").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)lowerIndexExpression, (SqmExpression)upperIndexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arraySlice(final Expression<T[]> arrayExpression, final Expression<Integer> lowerIndexExpression, final Integer upperIndex) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_slice").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)lowerIndexExpression, this.value(upperIndex)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arraySlice(final Expression<T[]> arrayExpression, final Integer lowerIndex, final Expression<Integer> upperIndexExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_slice").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(lowerIndex), (SqmExpression)upperIndexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arraySlice(final Expression<T[]> arrayExpression, final Integer lowerIndex, final Integer upperIndex) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_slice").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(lowerIndex), this.value(upperIndex)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayReplace(final Expression<T[]> arrayExpression, final Expression<T> oldElementExpression, final Expression<T> newElementExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_replace").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)oldElementExpression, (SqmExpression)newElementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayReplace(final Expression<T[]> arrayExpression, final Expression<T> oldElementExpression, final T newElement) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_replace").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)oldElementExpression, this.value(newElement)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayReplace(final Expression<T[]> arrayExpression, final T oldElement, final Expression<T> newElementExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_replace").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(oldElement), (SqmExpression)newElementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayReplace(final Expression<T[]> arrayExpression, final T oldElement, final T newElement) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_replace").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(oldElement), this.value(newElement)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayTrim(final Expression<T[]> arrayExpression, final Expression<Integer> elementCountExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_trim").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)elementCountExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayTrim(final Expression<T[]> arrayExpression, final Integer elementCount) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_trim").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(elementCount)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayFill(final Expression<T> elementExpression, final Expression<Integer> elementCountExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_fill").generateSqmExpression(Arrays.asList((SqmExpression)elementExpression, (SqmExpression)elementCountExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayFill(final Expression<T> elementExpression, final Integer elementCount) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_fill").generateSqmExpression(Arrays.asList((SqmExpression)elementExpression, this.value(elementCount)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayFill(final T element, final Expression<Integer> elementCountExpression) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_fill").generateSqmExpression(Arrays.asList(this.value(element), (SqmExpression)elementCountExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<T[]> arrayFill(final T element, final Integer elementCount) {
        return (SqmExpression<T[]>)this.getFunctionDescriptor("array_fill").generateSqmExpression(Arrays.asList(this.value(element), this.value(elementCount)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmExpression<String> arrayToString(final Expression<? extends Object[]> arrayExpression, final Expression<String> separatorExpression) {
        return (SqmExpression<String>)this.getFunctionDescriptor("array_to_string").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, (SqmExpression)separatorExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmExpression<String> arrayToString(final Expression<? extends Object[]> arrayExpression, final String separator) {
        return (SqmExpression<String>)this.getFunctionDescriptor("array_to_string").generateSqmExpression(Arrays.asList((SqmExpression)arrayExpression, this.value(separator)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<E>> SqmExpression<C> collectionLiteral(final E... elements) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_list").generateSqmExpression(this.literals(elements), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E> SqmExpression<Integer> collectionPosition(final Expression<? extends Collection<? extends E>> collectionExpression, final E element) {
        return (SqmExpression<Integer>)this.getFunctionDescriptor("array_position").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E> SqmExpression<Integer> collectionPosition(final Expression<? extends Collection<? extends E>> collectionExpression, final Expression<E> elementExpression) {
        return (SqmExpression<Integer>)this.getFunctionDescriptor("array_position").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<int[]> collectionPositions(final Expression<? extends Collection<? super T>> collectionExpression, final Expression<T> elementExpression) {
        return (SqmExpression<int[]>)this.getFunctionDescriptor("array_positions").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<int[]> collectionPositions(final Expression<? extends Collection<? super T>> collectionExpression, final T element) {
        return (SqmExpression<int[]>)this.getFunctionDescriptor("array_positions").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<List<Integer>> collectionPositionsList(final Expression<? extends Collection<? super T>> collectionExpression, final Expression<T> elementExpression) {
        return (SqmExpression<List<Integer>>)this.getFunctionDescriptor("array_positions_list").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<List<Integer>> collectionPositionsList(final Expression<? extends Collection<? super T>> collectionExpression, final T element) {
        return (SqmExpression<List<Integer>>)this.getFunctionDescriptor("array_positions_list").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public SqmExpression<Integer> collectionLength(final Expression<? extends Collection<?>> collectionExpression) {
        return (SqmExpression<Integer>)this.getFunctionDescriptor("array_length").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionConcat(final Expression<C> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_concat").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression1, (SqmExpression)collectionExpression2), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionConcat(final Expression<C> collectionExpression1, final Collection<? extends E> collection2) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_concat").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression1, this.value(collection2, (SqmExpression)collectionExpression1)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionConcat(final C collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_concat").generateSqmExpression(Arrays.asList(this.value(collection1, (SqmExpression)collectionExpression2), (SqmExpression)collectionExpression2), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionAppend(final Expression<C> collectionExpression, final Expression<? extends E> elementExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_append").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionAppend(final Expression<C> collectionExpression, final E element) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_append").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionPrepend(final Expression<? extends E> elementExpression, final Expression<C> collectionExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_prepend").generateSqmExpression(Arrays.asList((SqmExpression)elementExpression, (SqmExpression)collectionExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionPrepend(final E element, final Expression<C> collectionExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_prepend").generateSqmExpression(Arrays.asList(this.value(element), (SqmExpression)collectionExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E> SqmPredicate collectionContains(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends E> elementExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionContains(final Expression<? extends Collection<E>> collectionExpression, final E element) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionContains(final Collection<E> collection, final Expression<E> elementExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains").generateSqmExpression(Arrays.asList(this.collectionValue(collection, (SqmExpression)elementExpression), (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionContainsNullable(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends E> elementExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains_nullable").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionContainsNullable(final Expression<? extends Collection<E>> collectionExpression, final E element) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains_nullable").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionContainsNullable(final Collection<E> collection, final Expression<E> elementExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_contains_nullable").generateSqmExpression(Arrays.asList(this.collectionValue(collection, (SqmExpression)elementExpression), (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIncludes(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)subCollectionExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIncludes(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(subCollection, (SqmExpression)collectionExpression)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIncludes(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes").generateSqmExpression(Arrays.asList(this.value(collection, (SqmExpression)subCollectionExpression), (SqmExpression)subCollectionExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIncludesNullable(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes_nullable").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)subCollectionExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIncludesNullable(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes_nullable").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(subCollection, (SqmExpression)collectionExpression)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIncludesNullable(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_includes_nullable").generateSqmExpression(Arrays.asList(this.value(collection, (SqmExpression)subCollectionExpression), (SqmExpression)subCollectionExpression), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIntersects(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression1, (SqmExpression)collectionExpression2), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIntersects(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression1, this.value(collection2, (SqmExpression)collectionExpression1)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIntersects(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects").generateSqmExpression(Arrays.asList(this.value(collection1, (SqmExpression)collectionExpression2), (SqmExpression)collectionExpression2), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIntersectsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects_nullable").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression1, (SqmExpression)collectionExpression2), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIntersectsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects_nullable").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression1, this.value(collection2, (SqmExpression)collectionExpression1)), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmPredicate collectionIntersectsNullable(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.isTrue((Expression<Boolean>)this.getFunctionDescriptor("array_intersects_nullable").generateSqmExpression(Arrays.asList(this.value(collection1, (SqmExpression)collectionExpression2), (SqmExpression)collectionExpression2), (ReturnableType<Object>)null, this.queryEngine));
    }
    
    @Override
    public <E> SqmExpression<E> collectionGet(final Expression<? extends Collection<E>> collectionExpression, final Expression<Integer> indexExpression) {
        return (SqmExpression<E>)this.getFunctionDescriptor("array_get").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)indexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E> SqmExpression<E> collectionGet(final Expression<? extends Collection<E>> collectionExpression, final Integer index) {
        return (SqmExpression<E>)this.getFunctionDescriptor("array_get").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(index)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionSet(final Expression<C> collectionExpression, final Expression<Integer> indexExpression, final Expression<? extends E> elementExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_set").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)indexExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionSet(final Expression<C> collectionExpression, final Expression<Integer> indexExpression, final E element) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_set").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)indexExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionSet(final Expression<C> collectionExpression, final Integer index, final Expression<? extends E> elementExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_set").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(index), (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionSet(final Expression<C> collectionExpression, final Integer index, final E element) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_set").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(index), this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionRemove(final Expression<C> collectionExpression, final Expression<? extends E> elementExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_remove").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)elementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionRemove(final Expression<C> collectionExpression, final E element) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_remove").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(element)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<C> collectionRemoveIndex(final Expression<C> collectionExpression, final Expression<Integer> indexExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_remove_index").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)indexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<C> collectionRemoveIndex(final Expression<C> collectionExpression, final Integer index) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_remove_index").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(index)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<C> collectionSlice(final Expression<C> collectionExpression, final Expression<Integer> lowerIndexExpression, final Expression<Integer> upperIndexExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_slice").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)lowerIndexExpression, (SqmExpression)upperIndexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<C> collectionSlice(final Expression<C> collectionExpression, final Expression<Integer> lowerIndexExpression, final Integer upperIndex) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_slice").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)lowerIndexExpression, this.value(upperIndex)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<C> collectionSlice(final Expression<C> collectionExpression, final Integer lowerIndex, final Expression<Integer> upperIndexExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_slice").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(lowerIndex), (SqmExpression)upperIndexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<C> collectionSlice(final Expression<C> collectionExpression, final Integer lowerIndex, final Integer upperIndex) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_slice").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(lowerIndex), this.value(upperIndex)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionReplace(final Expression<C> collectionExpression, final Expression<? extends E> oldElementExpression, final Expression<? extends E> newElementExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_replace").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)oldElementExpression, (SqmExpression)newElementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionReplace(final Expression<C> collectionExpression, final Expression<? extends E> oldElementExpression, final E newElement) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_replace").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)oldElementExpression, this.value(newElement)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionReplace(final Expression<C> collectionExpression, final E oldElement, final Expression<? extends E> newElementExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_replace").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(oldElement), (SqmExpression)newElementExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <E, C extends Collection<? super E>> SqmExpression<C> collectionReplace(final Expression<C> collectionExpression, final E oldElement, final E newElement) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_replace").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(oldElement), this.value(newElement)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<C> collectionTrim(final Expression<C> collectionExpression, final Expression<Integer> indexExpression) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_trim").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)indexExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <C extends Collection<?>> SqmExpression<C> collectionTrim(final Expression<C> collectionExpression, final Integer index) {
        return (SqmExpression<C>)this.getFunctionDescriptor("array_trim").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(index)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<Collection<T>> collectionFill(final Expression<T> elementExpression, final Expression<Integer> elementCountExpression) {
        return (SqmExpression<Collection<T>>)this.getFunctionDescriptor("array_fill_list").generateSqmExpression(Arrays.asList((SqmExpression)elementExpression, (SqmExpression)elementCountExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<Collection<T>> collectionFill(final Expression<T> elementExpression, final Integer elementCount) {
        return (SqmExpression<Collection<T>>)this.getFunctionDescriptor("array_fill_list").generateSqmExpression(Arrays.asList((SqmExpression)elementExpression, this.value(elementCount)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<Collection<T>> collectionFill(final T element, final Expression<Integer> elementCountExpression) {
        return (SqmExpression<Collection<T>>)this.getFunctionDescriptor("array_fill_list").generateSqmExpression(Arrays.asList(this.value(element), (SqmExpression)elementCountExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<Collection<T>> collectionFill(final T element, final Integer elementCount) {
        return (SqmExpression<Collection<T>>)this.getFunctionDescriptor("array_fill_list").generateSqmExpression(Arrays.asList(this.value(element), this.value(elementCount)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<String> collectionToString(final Expression<? extends Collection<?>> collectionExpression, final Expression<String> separatorExpression) {
        return (SqmExpression<String>)this.getFunctionDescriptor("array_to_string").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, (SqmExpression)separatorExpression), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    @Override
    public <T> SqmExpression<String> collectionToString(final Expression<? extends Collection<?>> collectionExpression, final String separator) {
        return (SqmExpression<String>)this.getFunctionDescriptor("array_to_string").generateSqmExpression(Arrays.asList((SqmExpression)collectionExpression, this.value(separator)), (ReturnableType<Object>)null, this.queryEngine);
    }
    
    static {
        LOG = CoreLogging.messageLogger(SqmCriteriaNodeBuilder.class);
    }
    
    class MultiValueParameterType<T> implements SqmExpressible<T>
    {
        private final JavaType<T> javaType;
        
        public MultiValueParameterType(final Class<T> type) {
            this.javaType = SqmCriteriaNodeBuilder.this.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(type);
        }
        
        @Override
        public JavaType<T> getExpressibleJavaType() {
            return this.javaType;
        }
        
        @Override
        public Class<T> getBindableJavaType() {
            return this.javaType.getJavaTypeClass();
        }
        
        @Override
        public DomainType<T> getSqmType() {
            return null;
        }
    }
}
