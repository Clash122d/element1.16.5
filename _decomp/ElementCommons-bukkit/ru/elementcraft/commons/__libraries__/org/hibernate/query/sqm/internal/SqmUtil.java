// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import java.util.LinkedHashSet;
import java.sql.Timestamp;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntitySqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryTypeMismatchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmJpaCriteriaParameterWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import java.util.Set;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.ParameterCollector;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ConvertedBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.BasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmParameterMappingModelResolutionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.JdbcParameterBySqmParameterAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAliasedNodeRef;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSingularJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmQualifiedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityAssociationMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalSelectQueryException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;

public class SqmUtil
{
    private SqmUtil() {
    }
    
    public static boolean isSelect(final SqmStatement<?> sqm) {
        return sqm instanceof SqmSelectStatement;
    }
    
    public static boolean isMutation(final SqmStatement<?> sqm) {
        return sqm instanceof SqmDmlStatement;
    }
    
    public static void verifyIsSelectStatement(final SqmStatement<?> sqm, final String hqlString) {
        if (!isSelect(sqm)) {
            throw new IllegalSelectQueryException(String.format(Locale.ROOT, "Expecting a SELECT Query [%s], but found %s", SqmSelectStatement.class.getName(), sqm.getClass().getName()), hqlString);
        }
    }
    
    public static void verifyIsNonSelectStatement(final SqmStatement<?> sqm, final String hqlString) {
        if (!isMutation(sqm)) {
            throw expectingNonSelect(sqm, hqlString);
        }
    }
    
    public static IllegalQueryOperationException expectingNonSelect(final SqmStatement<?> sqm, final String hqlString) {
        return new IllegalQueryOperationException(String.format(Locale.ROOT, "Expecting a non-SELECT Query [%s], but found %s", SqmDmlStatement.class.getName(), sqm.getClass().getName()), hqlString, null);
    }
    
    public static ModelPartContainer getTargetMappingIfNeeded(final SqmPath<?> sqmPath, final ModelPartContainer modelPartContainer, final SqmToSqlAstConverter sqlAstCreationState) {
        if (sqlAstCreationState.getCurrentClauseStack().getCurrent() != Clause.FROM && modelPartContainer.getPartMappingType() != modelPartContainer && sqmPath.getLhs() instanceof SqmFrom) {
            ModelPart modelPart;
            if (modelPartContainer instanceof PluralAttributeMapping) {
                modelPart = getCollectionPart((PluralAttributeMapping)modelPartContainer, NullnessUtil.castNonNull(sqmPath.getNavigablePath().getParent()));
            }
            else {
                modelPart = modelPartContainer;
            }
            if (modelPart instanceof EntityAssociationMapping) {
                final EntityAssociationMapping association = (EntityAssociationMapping)modelPart;
                if (shouldRenderTargetSide(sqmPath, association, sqlAstCreationState)) {
                    return association.getAssociatedEntityMappingType();
                }
            }
        }
        return modelPartContainer;
    }
    
    private static boolean shouldRenderTargetSide(final SqmPath<?> sqmPath, final EntityAssociationMapping association, final SqmToSqlAstConverter sqlAstCreationState) {
        if (!association.getTargetKeyPropertyNames().contains(sqmPath.getReferencedPathSource().getPathName())) {
            return false;
        }
        final Clause clause = sqlAstCreationState.getCurrentClauseStack().getCurrent();
        return clause == Clause.GROUP || clause == Clause.ORDER || !isFkOptimizationAllowed(sqmPath.getLhs(), association) || clauseContainsPath(Clause.GROUP, sqmPath, sqlAstCreationState) || clauseContainsPath(Clause.ORDER, sqmPath, sqlAstCreationState);
    }
    
    private static boolean clauseContainsPath(final Clause clauseToCheck, final SqmPath<?> sqmPath, final SqmToSqlAstConverter sqlAstCreationState) {
        final Stack<SqmQueryPart> queryPartStack = sqlAstCreationState.getSqmQueryPartStack();
        final NavigablePath navigablePath = sqmPath.getNavigablePath();
        final Boolean found = queryPartStack.findCurrentFirst(queryPart -> {
            final SqmQuerySpec<?> spec = queryPart.getFirstQuerySpec();
            if (clauseToCheck == Clause.GROUP && spec.groupByClauseContains(navigablePath, sqlAstCreationState)) {
                return true;
            }
            else if (clauseToCheck == Clause.ORDER && spec.orderByClauseContains(navigablePath, sqlAstCreationState)) {
                return true;
            }
            else {
                return null;
            }
        });
        return Boolean.TRUE.equals(found);
    }
    
    private static CollectionPart getCollectionPart(final PluralAttributeMapping attribute, final NavigablePath path) {
        final CollectionPart.Nature nature = CollectionPart.Nature.fromNameExact(path.getLocalName());
        if (nature != null) {
            switch (nature) {
                case ELEMENT: {
                    return attribute.getElementDescriptor();
                }
                case INDEX: {
                    return attribute.getIndexDescriptor();
                }
                case ID: {
                    return attribute.getIdentifierDescriptor();
                }
            }
        }
        return null;
    }
    
    @Deprecated(forRemoval = true, since = "6.6.1")
    public static boolean isFkOptimizationAllowed(final SqmPath<?> sqmPath) {
        if (!(sqmPath instanceof SqmJoin)) {
            return false;
        }
        final SqmJoin<?, ?> sqmJoin = (SqmJoin)sqmPath;
        switch (sqmJoin.getSqmJoinType()) {
            case LEFT: {
                final EntityAssociationMapping associationMapping = resolveAssociationMapping(sqmJoin);
                if (associationMapping != null && isFiltered(associationMapping)) {
                    return false;
                }
                return !(sqmJoin instanceof SqmQualifiedJoin) || ((SqmQualifiedJoin)sqmJoin).getJoinPredicate() == null;
            }
            case INNER: {
                return !(sqmJoin instanceof SqmQualifiedJoin) || ((SqmQualifiedJoin)sqmJoin).getJoinPredicate() == null;
            }
            default: {
                return false;
            }
        }
    }
    
    public static boolean isFkOptimizationAllowed(final SqmPath<?> sqmPath, final EntityAssociationMapping associationMapping) {
        if (!associationMapping.isFkOptimizationAllowed() || !(sqmPath instanceof SqmJoin) || !hasJoinTable(associationMapping)) {
            return false;
        }
        final SqmJoin<?, ?> sqmJoin = (SqmJoin)sqmPath;
        switch (sqmJoin.getSqmJoinType()) {
            case LEFT: {
                if (isFiltered(associationMapping)) {
                    return false;
                }
                return !(sqmJoin instanceof SqmQualifiedJoin) || ((SqmQualifiedJoin)sqmJoin).getJoinPredicate() == null;
            }
            case INNER: {
                return !(sqmJoin instanceof SqmQualifiedJoin) || ((SqmQualifiedJoin)sqmJoin).getJoinPredicate() == null;
            }
            default: {
                return false;
            }
        }
    }
    
    private static boolean hasJoinTable(final EntityAssociationMapping associationMapping) {
        if (associationMapping instanceof CollectionPart) {
            return !((CollectionPart)associationMapping).getCollectionAttribute().getCollectionDescriptor().isOneToMany();
        }
        return associationMapping instanceof ToOneAttributeMapping && ((ToOneAttributeMapping)associationMapping).hasJoinTable();
    }
    
    private static boolean isFiltered(final EntityAssociationMapping associationMapping) {
        final EntityMappingType entityMappingType = associationMapping.getAssociatedEntityMappingType();
        return !associationMapping.isFkOptimizationAllowed() || entityMappingType.getIdentifierMappingForJoin() != entityMappingType.getIdentifierMapping();
    }
    
    private static EntityAssociationMapping resolveAssociationMapping(final SqmJoin<?, ?> sqmJoin) {
        if (sqmJoin instanceof SqmSingularJoin) {
            final SqmSingularJoin<?, ?> singularJoin = (SqmSingularJoin)sqmJoin;
            if (singularJoin.getAttribute().getSqmPathType() instanceof EntityDomainType) {
                return resolveAssociationMapping(singularJoin);
            }
        }
        return null;
    }
    
    private static EntityAssociationMapping resolveAssociationMapping(SqmSingularJoin<?, ?> sqmJoin) {
        SingularPersistentAttribute<?, ?> attribute = sqmJoin.getAttribute();
        ManagedDomainType<?> declaringType = attribute.getDeclaringType();
        if (declaringType.getPersistenceType() != Type.PersistenceType.ENTITY) {
            final StringBuilder pathBuilder = new StringBuilder();
            do {
                if (pathBuilder.length() > 0) {
                    pathBuilder.insert(0, '.');
                }
                pathBuilder.insert(0, attribute.getName());
                final SqmFrom<?, ?> lhs = sqmJoin.getLhs();
                if (!(lhs instanceof SqmSingularJoin)) {
                    return null;
                }
                sqmJoin = (SqmSingularJoin)lhs;
                attribute = sqmJoin.getAttribute();
                declaringType = attribute.getDeclaringType();
            } while (declaringType.getPersistenceType() != Type.PersistenceType.ENTITY);
            pathBuilder.insert(0, '.');
            pathBuilder.insert(0, attribute.getName());
            final EntityPersister entityDescriptor = sqmJoin.nodeBuilder().getSessionFactory().getMappingMetamodel().getEntityDescriptor(((EntityDomainType)declaringType).getHibernateEntityName());
            return (EntityAssociationMapping)entityDescriptor.findByPath(pathBuilder.toString());
        }
        final EntityPersister entityDescriptor2 = sqmJoin.nodeBuilder().getSessionFactory().getMappingMetamodel().getEntityDescriptor(((EntityDomainType)declaringType).getHibernateEntityName());
        return (EntityAssociationMapping)entityDescriptor2.findAttributeMapping(attribute.getName());
    }
    
    public static List<NavigablePath> getWhereClauseNavigablePaths(final SqmQuerySpec<?> querySpec) {
        final SqmWhereClause where = querySpec.getWhereClause();
        if (where == null || where.getPredicate() == null) {
            return Collections.emptyList();
        }
        return collectNavigablePaths((List<SqmExpression<?>>)List.of(where.getPredicate()));
    }
    
    public static List<NavigablePath> getGroupByNavigablePaths(final SqmQuerySpec<?> querySpec) {
        final List<SqmExpression<?>> expressions = querySpec.getGroupByClauseExpressions();
        if (expressions.isEmpty()) {
            return Collections.emptyList();
        }
        return collectNavigablePaths(expressions);
    }
    
    public static List<NavigablePath> getOrderByNavigablePaths(final SqmQuerySpec<?> querySpec) {
        final SqmOrderByClause order = querySpec.getOrderByClause();
        if (order == null || order.getSortSpecifications().isEmpty()) {
            return Collections.emptyList();
        }
        final List<SqmExpression<?>> expressions = order.getSortSpecifications().stream().map((Function<? super Object, ?>)SqmSortSpecification::getSortExpression).collect((Collector<? super Object, ?, List<SqmExpression<?>>>)Collectors.toList());
        return collectNavigablePaths(expressions);
    }
    
    private static List<NavigablePath> collectNavigablePaths(final List<SqmExpression<?>> expressions) {
        final List<NavigablePath> navigablePaths = (List<NavigablePath>)CollectionHelper.arrayList(expressions.size());
        final SqmPathVisitor pathVisitor = new SqmPathVisitor(path -> navigablePaths.add(path.getNavigablePath()));
        for (final SqmExpression<?> expression : expressions) {
            if (expression instanceof SqmAliasedNodeRef) {
                final NavigablePath navigablePath = ((SqmAliasedNodeRef)expression).getNavigablePath();
                if (navigablePath == null) {
                    continue;
                }
                navigablePaths.add(navigablePath);
            }
            else {
                expression.accept((SemanticQueryWalker<Object>)pathVisitor);
            }
        }
        return navigablePaths;
    }
    
    public static <T, A> SqmAttributeJoin<T, A> findCompatibleFetchJoin(final SqmFrom<?, T> sqmFrom, final SqmPathSource<A> pathSource, final SqmJoinType requestedJoinType) {
        for (final SqmJoin<T, ?> join : sqmFrom.getSqmJoins()) {
            if (join.getModel() == pathSource) {
                final SqmAttributeJoin<T, ?> attributeJoin = (SqmAttributeJoin)join;
                if (!attributeJoin.isFetched()) {
                    continue;
                }
                final SqmJoinType joinType = join.getSqmJoinType();
                if (joinType != requestedJoinType) {
                    throw new IllegalStateException(String.format("Requested join fetch with association [%s] with '%s' join type, but found existing join fetch with '%s' join type.", pathSource.getPathName(), requestedJoinType, joinType));
                }
                return (SqmAttributeJoin<T, A>)attributeJoin;
            }
        }
        return null;
    }
    
    public static Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> generateJdbcParamsXref(final DomainParameterXref domainParameterXref, final JdbcParameterBySqmParameterAccess jdbcParameterBySqmParameterAccess) {
        if (domainParameterXref == null || !domainParameterXref.hasParameters()) {
            return Collections.emptyMap();
        }
        final int queryParameterCount = domainParameterXref.getQueryParameterCount();
        final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> result = new IdentityHashMap<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>>(queryParameterCount);
        for (final Map.Entry<QueryParameterImplementor<?>, List<SqmParameter<?>>> entry : domainParameterXref.getQueryParameters().entrySet()) {
            final QueryParameterImplementor<?> queryParam = entry.getKey();
            final List<SqmParameter<?>> sqmParams = entry.getValue();
            final Map<SqmParameter<?>, List<JdbcParametersList>> sqmParamMap = result.computeIfAbsent(queryParam, qp -> new IdentityHashMap(sqmParams.size()));
            for (final SqmParameter<?> sqmParam : sqmParams) {
                final List<List<JdbcParameter>> lists = jdbcParameterBySqmParameterAccess.getJdbcParamsBySqmParam().get(sqmParam);
                sqmParamMap.put(sqmParam, convert(lists));
                final List<SqmParameter<?>> expansions = domainParameterXref.getExpansions(sqmParam);
                if (!expansions.isEmpty()) {
                    for (final SqmParameter<?> expansion : expansions) {
                        final List<List<JdbcParameter>> innerList = jdbcParameterBySqmParameterAccess.getJdbcParamsBySqmParam().get(expansion);
                        sqmParamMap.put(expansion, convert(innerList));
                        result.put(queryParam, sqmParamMap);
                    }
                }
            }
        }
        return result;
    }
    
    private static List<JdbcParametersList> convert(final List<List<JdbcParameter>> lists) {
        if (lists == null) {
            return null;
        }
        final List<JdbcParametersList> output = new ArrayList<JdbcParametersList>(lists.size());
        for (final List<JdbcParameter> element : lists) {
            output.add(JdbcParametersList.fromList(element));
        }
        return output;
    }
    
    public static JdbcParameterBindings createJdbcParameterBindings(final QueryParameterBindings domainParamBindings, final DomainParameterXref domainParameterXref, final Map<QueryParameterImplementor<?>, Map<SqmParameter<?>, List<JdbcParametersList>>> jdbcParamXref, final MappingMetamodel domainModel, final Function<NavigablePath, TableGroup> tableGroupLocator, final SqmParameterMappingModelResolutionAccess mappingModelResolutionAccess, final SharedSessionContractImplementor session) {
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(domainParameterXref.getSqmParameterCount());
        for (final Map.Entry<QueryParameterImplementor<?>, List<SqmParameter<?>>> entry : domainParameterXref.getQueryParameters().entrySet()) {
            final QueryParameterImplementor<?> queryParam = entry.getKey();
            final List<SqmParameter<?>> sqmParameters = entry.getValue();
            final QueryParameterBinding<?> domainParamBinding = domainParamBindings.getBinding(queryParam);
            final Map<SqmParameter<?>, List<JdbcParametersList>> jdbcParamMap = jdbcParamXref.get(queryParam);
            for (final SqmParameter<?> sqmParameter : sqmParameters) {
                final MappingModelExpressible resolvedMappingModelType = mappingModelResolutionAccess.getResolvedMappingModelType(sqmParameter);
                if (resolvedMappingModelType != null) {
                    domainParamBinding.setType(resolvedMappingModelType);
                }
                final Bindable parameterType = determineParameterType(domainParamBinding, queryParam, sqmParameters, mappingModelResolutionAccess, session.getFactory());
                final List<JdbcParametersList> jdbcParamsBinds = jdbcParamMap.get(sqmParameter);
                if (jdbcParamsBinds == null) {
                    continue;
                }
                if (!domainParamBinding.isBound()) {
                    for (int i = 0; i < jdbcParamsBinds.size(); ++i) {
                        final JdbcParametersList jdbcParams = jdbcParamsBinds.get(i);
                        final JdbcMapping jdbcMapping;
                        parameterType.forEachJdbcType((position, jdbcMapping) -> jdbcParameterBindings.addBinding(jdbcParams.get(position), new JdbcParameterBindingImpl(jdbcMapping, null)));
                    }
                }
                else if (domainParamBinding.isMultiValued()) {
                    final Collection<?> bindValues = domainParamBinding.getBindValues();
                    final Iterator<?> valueItr = bindValues.iterator();
                    final Object firstValue = valueItr.next();
                    for (int j = 0; j < jdbcParamsBinds.size(); ++j) {
                        final JdbcParametersList jdbcParams2 = jdbcParamsBinds.get(j);
                        createValueBindings(jdbcParameterBindings, queryParam, domainParamBinding, parameterType, jdbcParams2, firstValue, tableGroupLocator, session);
                    }
                    final List<SqmParameter<?>> expansions = domainParameterXref.getExpansions(sqmParameter);
                    final int expansionCount = bindValues.size() - 1;
                    final int parameterUseCount = jdbcParamsBinds.size();
                    assert expansions.size() == expansionCount * parameterUseCount;
                    int expansionPosition = 0;
                    while (valueItr.hasNext()) {
                        final Object expandedValue = valueItr.next();
                        for (int k = 0; k < parameterUseCount; ++k) {
                            final SqmParameter<?> expansionSqmParam = expansions.get(expansionPosition + k * expansionCount);
                            final List<JdbcParametersList> jdbcParamBinds = jdbcParamMap.get(expansionSqmParam);
                            for (int l = 0; l < jdbcParamBinds.size(); ++l) {
                                final JdbcParametersList expansionJdbcParams = jdbcParamBinds.get(l);
                                createValueBindings(jdbcParameterBindings, queryParam, domainParamBinding, parameterType, expansionJdbcParams, expandedValue, tableGroupLocator, session);
                            }
                        }
                        ++expansionPosition;
                    }
                }
                else {
                    JdbcMapping jdbcMapping;
                    if (domainParamBinding.getType() instanceof JdbcMapping) {
                        jdbcMapping = (JdbcMapping)domainParamBinding.getType();
                    }
                    else if (domainParamBinding.getBindType() instanceof BasicValuedMapping) {
                        jdbcMapping = ((BasicValuedMapping)domainParamBinding.getType()).getJdbcMapping();
                    }
                    else {
                        jdbcMapping = null;
                    }
                    final BasicValueConverter valueConverter = (jdbcMapping == null) ? null : jdbcMapping.getValueConverter();
                    if (valueConverter != null) {
                        final Object convertedValue = valueConverter.toRelationalValue(domainParamBinding.getBindValue());
                        for (int j = 0; j < jdbcParamsBinds.size(); ++j) {
                            final JdbcParametersList jdbcParams2 = jdbcParamsBinds.get(j);
                            assert jdbcParams2.size() == 1;
                            final JdbcParameter jdbcParameter = jdbcParams2.get(0);
                            jdbcParameterBindings.addBinding(jdbcParameter, new JdbcParameterBindingImpl(jdbcMapping, convertedValue));
                        }
                    }
                    else {
                        final Object bindValue = domainParamBinding.getBindValue();
                        if (bindValue == null) {
                            for (int j = 0; j < jdbcParamsBinds.size(); ++j) {
                                final JdbcParametersList jdbcParams2 = jdbcParamsBinds.get(j);
                                for (int m = 0; m < jdbcParams2.size(); ++m) {
                                    final JdbcParameter jdbcParameter2 = jdbcParams2.get(m);
                                    jdbcParameterBindings.addBinding(jdbcParameter2, new JdbcParameterBindingImpl(jdbcMapping, bindValue));
                                }
                            }
                        }
                        else {
                            for (int j = 0; j < jdbcParamsBinds.size(); ++j) {
                                final JdbcParametersList jdbcParams2 = jdbcParamsBinds.get(j);
                                createValueBindings(jdbcParameterBindings, queryParam, domainParamBinding, parameterType, jdbcParams2, bindValue, tableGroupLocator, session);
                            }
                        }
                    }
                }
            }
        }
        return jdbcParameterBindings;
    }
    
    private static void createValueBindings(final JdbcParameterBindings jdbcParameterBindings, final QueryParameterImplementor<?> domainParam, final QueryParameterBinding<?> domainParamBinding, Bindable parameterType, final JdbcParametersList jdbcParams, Object bindValue, final Function<NavigablePath, TableGroup> tableGroupLocator, final SharedSessionContractImplementor session) {
        if (parameterType == null) {
            throw new SqlTreeCreationException("Unable to interpret mapping-model type for Query parameter : " + domainParam);
        }
        if (parameterType instanceof PluralAttributeMapping) {
            parameterType = ((PluralAttributeMapping)parameterType).getElementDescriptor();
        }
        if (parameterType instanceof EntityIdentifierMapping) {
            final EntityIdentifierMapping identifierMapping = (EntityIdentifierMapping)parameterType;
            final EntityMappingType entityMapping = identifierMapping.findContainingEntityMapping();
            if (entityMapping.getRepresentationStrategy().getInstantiator().isInstance(bindValue, session.getFactory())) {
                bindValue = identifierMapping.getIdentifierIfNotUnsaved(bindValue, session);
            }
        }
        else if (parameterType instanceof EntityMappingType) {
            final EntityIdentifierMapping identifierMapping = ((EntityMappingType)parameterType).getIdentifierMapping();
            final EntityMappingType entityMapping = identifierMapping.findContainingEntityMapping();
            parameterType = identifierMapping;
            if (entityMapping.getRepresentationStrategy().getInstantiator().isInstance(bindValue, session.getFactory())) {
                bindValue = identifierMapping.getIdentifierIfNotUnsaved(bindValue, session);
            }
        }
        else if (parameterType instanceof EntityAssociationMapping) {
            final EntityAssociationMapping association = (EntityAssociationMapping)parameterType;
            if (association.getSideNature() == ForeignKeyDescriptor.Nature.TARGET) {
                bindValue = association.getAssociatedEntityMappingType().getIdentifierMapping().getIdentifier(bindValue);
                parameterType = association.getAssociatedEntityMappingType().getIdentifierMapping();
            }
            else {
                bindValue = association.getForeignKeyDescriptor().getAssociationKeyFromSide(bindValue, association.getSideNature().inverse(), session);
                parameterType = association.getForeignKeyDescriptor();
            }
        }
        else if (parameterType instanceof JavaObjectType) {
            parameterType = domainParamBinding.getType();
        }
        final int offset = jdbcParameterBindings.registerParametersForEachJdbcValue(bindValue, parameterType, jdbcParams, session);
        assert offset == jdbcParams.size();
    }
    
    public static Bindable determineParameterType(final QueryParameterBinding<?> binding, final QueryParameterImplementor<?> parameter, final List<SqmParameter<?>> sqmParameters, final SqmParameterMappingModelResolutionAccess mappingModelResolutionAccess, final SessionFactoryImplementor sessionFactory) {
        final Bindable tryOne = asBindable(binding.getBindType());
        if (tryOne != null) {
            return tryOne;
        }
        final Bindable tryTwo = asBindable(parameter.getHibernateType());
        if (tryTwo != null) {
            return tryTwo;
        }
        if (binding.getType() != null) {
            return binding.getType();
        }
        for (int i = 0; i < sqmParameters.size(); ++i) {
            final MappingModelExpressible<?> mappingModelType = mappingModelResolutionAccess.getResolvedMappingModelType(sqmParameters.get(i));
            if (mappingModelType != null) {
                return mappingModelType;
            }
        }
        final TypeConfiguration typeConfiguration = sessionFactory.getTypeConfiguration();
        return typeConfiguration.standardBasicTypeForJavaType(parameter.getParameterType());
    }
    
    private static Bindable asBindable(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof BasicTypeImpl) {
            return (BasicTypeImpl)o;
        }
        if (o instanceof ConvertedBasicTypeImpl) {
            return (ConvertedBasicTypeImpl)o;
        }
        if (o instanceof Bindable) {
            return (Bindable)o;
        }
        return null;
    }
    
    public static SqmStatement.ParameterResolutions resolveParameters(final SqmStatement<?> statement) {
        if (statement.getQuerySource() == SqmQuerySource.CRITERIA) {
            final CriteriaParameterCollector obj;
            final CriteriaParameterCollector parameterCollector = obj = new CriteriaParameterCollector();
            Objects.requireNonNull(obj);
            ParameterCollector.collectParameters(statement, (Consumer<SqmParameter<?>>)obj::process);
            return parameterCollector.makeResolution();
        }
        return new SqmStatement.ParameterResolutions() {
            @Override
            public Set<SqmParameter<?>> getSqmParameters() {
                return statement.getSqmParameters();
            }
            
            @Override
            public Map<JpaCriteriaParameter<?>, SqmJpaCriteriaParameterWrapper<?>> getJpaCriteriaParamResolutions() {
                return Collections.emptyMap();
            }
        };
    }
    
    static JpaOrder sortSpecification(final SqmSelectStatement<?> sqm, final Order<?> order) {
        final List<SqmSelectableNode<?>> items = sqm.getQuerySpec().getSelectClause().getSelectionItems();
        final int element = order.getElement();
        if (element < 1) {
            throw new IllegalQueryOperationException("Cannot order by element " + element + " (the first select item is element 1)");
        }
        if (element > items.size()) {
            throw new IllegalQueryOperationException("Cannot order by element " + element + " (there are only " + items.size() + " select items)");
        }
        final SqmSelectableNode<?> selected = items.get(element - 1);
        final NodeBuilder builder = sqm.nodeBuilder();
        if (order.getEntityClass() == null) {
            return new SqmSortSpecification(new SqmAliasedNodeRef(element, builder.getIntegerType(), builder), order.getDirection(), order.getNullPrecedence(), order.isCaseInsensitive());
        }
        if (items.size() != 1) {
            throw new IllegalQueryOperationException("Query has multiple items in the select list");
        }
        if (!(selected instanceof SqmRoot)) {
            throw new IllegalQueryOperationException("Select item was not an entity type");
        }
        final SqmFrom<?, ?> root = (SqmFrom)selected;
        if (!order.getEntityClass().isAssignableFrom(root.getJavaType())) {
            throw new IllegalQueryOperationException("Select item was of wrong entity type");
        }
        final StringTokenizer tokens = new StringTokenizer(order.getAttributeName(), ".");
        SqmPath<?> path = root;
        while (tokens.hasMoreTokens()) {
            path = path.get(tokens.nextToken());
        }
        return builder.sort((JpaExpression<?>)path, order.getDirection(), order.getNullPrecedence(), order.isCaseInsensitive());
    }
    
    public static boolean isSelectionAssignableToResultType(final SqmSelection<?> selection, final Class<?> expectedResultType) {
        if (expectedResultType == null) {
            return true;
        }
        if (selection != null && selection.getSelectableNode() instanceof SqmParameter) {
            final SqmParameter<?> sqmParameter = (SqmParameter)selection.getSelectableNode();
            final Class<?> anticipatedClass = (sqmParameter.getAnticipatedType() != null) ? sqmParameter.getAnticipatedType().getBindableJavaType() : null;
            return anticipatedClass != null && expectedResultType.isAssignableFrom(anticipatedClass);
        }
        if (selection == null || (!isHqlTuple(selection) && selection.getSelectableNode().isCompoundSelection())) {
            return false;
        }
        final JavaType<?> nodeJavaType = selection.getNodeJavaType();
        return nodeJavaType != null && expectedResultType.isAssignableFrom(nodeJavaType.getJavaTypeClass());
    }
    
    public static boolean isHqlTuple(final SqmSelection<?> selection) {
        return selection != null && selection.getSelectableNode() instanceof SqmTuple;
    }
    
    public static Class<?> resolveExpressibleJavaTypeClass(final SqmExpression<?> expression) {
        final SqmExpressible<?> expressible = expression.getExpressible();
        return (expressible == null || expressible.getExpressibleJavaType() == null) ? null : expressible.getExpressibleJavaType().getJavaTypeClass();
    }
    
    public static void validateQueryReturnType(final SqmQueryPart<?> queryPart, final Class<?> expectedResultType) {
        if (expectedResultType != null && !isResultTypeAlwaysAllowed(expectedResultType)) {
            checkQueryReturnType(queryPart, expectedResultType);
        }
    }
    
    public static void checkQueryReturnType(final SqmQueryPart<?> queryPart, final Class<?> expectedResultType) {
        if (queryPart instanceof SqmQuerySpec) {
            checkQueryReturnType((SqmQuerySpec)queryPart, expectedResultType);
        }
        else {
            final SqmQueryGroup<?> queryGroup = (SqmQueryGroup)queryPart;
            for (final SqmQueryPart<?> sqmQueryPart : queryGroup.getQueryParts()) {
                checkQueryReturnType(sqmQueryPart, expectedResultType);
            }
        }
    }
    
    private static void checkQueryReturnType(final SqmQuerySpec<?> querySpec, final Class<?> expectedResultClass) {
        final SessionFactoryImplementor sessionFactory = querySpec.nodeBuilder().getSessionFactory();
        final List<SqmSelection<?>> selections = querySpec.getSelectClause().getSelections();
        if (selections == null || selections.isEmpty()) {
            final List<SqmRoot<?>> sqmRoots = querySpec.getFromClause().getRoots();
            if (sqmRoots == null || sqmRoots.isEmpty()) {
                throw new IllegalArgumentException("Criteria did not define any query roots");
            }
            if (sqmRoots.size() != 1) {
                throw new IllegalArgumentException("Criteria has multiple query roots");
            }
            verifySingularSelectionType(expectedResultClass, sessionFactory, sqmRoots.get(0));
        }
        else if (selections.size() == 1) {
            final SqmSelection<?> sqmSelection = selections.get(0);
            final SqmSelectableNode<?> selectableNode = sqmSelection.getSelectableNode();
            if (selectableNode.isCompoundSelection()) {
                final Class<?> expectedSelectItemType = expectedResultClass.isArray() ? expectedResultClass.getComponentType() : expectedResultClass;
                for (final JpaSelection<?> selection : selectableNode.getSelectionItems()) {
                    verifySelectionType(expectedSelectItemType, sessionFactory, (SqmSelectableNode)selection);
                }
            }
            else {
                verifySingularSelectionType(expectedResultClass, sessionFactory, sqmSelection.getSelectableNode());
            }
        }
        else if (expectedResultClass.isArray()) {
            final Class<?> componentType = expectedResultClass.getComponentType();
            for (final SqmSelection<?> selection2 : selections) {
                verifySelectionType(componentType, sessionFactory, selection2.getSelectableNode());
            }
        }
    }
    
    private static void verifySingularSelectionType(final Class<?> expectedResultClass, final SessionFactoryImplementor sessionFactory, final SqmSelectableNode<?> selectableNode) {
        try {
            verifySelectionType(expectedResultClass, sessionFactory, selectableNode);
        }
        catch (final QueryTypeMismatchException mismatchException) {
            final JavaType<?> javaTypeDescriptor = selectableNode.getJavaTypeDescriptor();
            if (javaTypeDescriptor != null) {
                final Class<?> selectedJavaType = javaTypeDescriptor.getJavaTypeClass();
                if (!hasMatchingConstructor(expectedResultClass, selectedJavaType)) {
                    throw mismatchException;
                }
            }
        }
    }
    
    private static <T> boolean hasMatchingConstructor(final Class<T> expectedResultClass, final Class<?> selectedJavaType) {
        try {
            expectedResultClass.getDeclaredConstructor(selectedJavaType);
            return true;
        }
        catch (final NoSuchMethodException e) {
            return false;
        }
    }
    
    private static <T> void verifySelectionType(final Class<T> expectedResultClass, final SessionFactoryImplementor sessionFactory, final SqmSelectableNode<?> selection) {
        if (selection instanceof SqmParameter) {
            final SqmParameter<?> sqmParameter = (SqmParameter)selection;
            final SqmExpressible<?> nodeType = sqmParameter.getExpressible();
            if (nodeType == null || nodeType.getExpressibleJavaType() == null) {
                return;
            }
        }
        if (!sessionFactory.getSessionFactoryOptions().getJpaCompliance().isJpaQueryComplianceEnabled()) {
            verifyResultType(expectedResultClass, selection.getExpressible());
        }
    }
    
    public static boolean isResultTypeAlwaysAllowed(final Class<?> expectedResultClass) {
        return expectedResultClass == null || expectedResultClass == Object.class || expectedResultClass == Object[].class || expectedResultClass == List.class || expectedResultClass == Map.class || expectedResultClass == Tuple.class;
    }
    
    protected static void verifyResultType(final Class<?> resultClass, final SqmExpressible<?> selectionExpressible) {
        if (selectionExpressible == null) {
            return;
        }
        final JavaType<?> selectionExpressibleJavaType = selectionExpressible.getExpressibleJavaType();
        if (selectionExpressibleJavaType == null) {
            return;
        }
        final Class<?> selectionExpressibleJavaTypeClass = selectionExpressibleJavaType.getJavaTypeClass();
        if (selectionExpressibleJavaTypeClass == Object.class) {}
        if (selectionExpressibleJavaTypeClass != Object.class) {
            if (resultClass.isAssignableFrom(selectionExpressibleJavaTypeClass)) {
                return;
            }
            if (selectionExpressibleJavaType instanceof PrimitiveJavaType) {
                final PrimitiveJavaType<?> primitiveJavaType = (PrimitiveJavaType)selectionExpressibleJavaType;
                if (primitiveJavaType.getPrimitiveClass() == resultClass) {
                    return;
                }
            }
            if (isMatchingDateType(selectionExpressibleJavaTypeClass, resultClass, selectionExpressible)) {
                return;
            }
            if (isEntityIdType(selectionExpressible, resultClass)) {
                return;
            }
            throwQueryTypeMismatchException(resultClass, selectionExpressible);
        }
    }
    
    private static boolean isEntityIdType(final SqmExpressible<?> selectionExpressible, final Class<?> resultClass) {
        if (selectionExpressible instanceof IdentifiableDomainType) {
            final IdentifiableDomainType<?> identifiableDomainType = (IdentifiableDomainType)selectionExpressible;
            final SimpleDomainType<?> idType = identifiableDomainType.getIdType();
            return resultClass.isAssignableFrom(idType.getBindableJavaType());
        }
        if (selectionExpressible instanceof EntitySqmPathSource) {
            final EntitySqmPathSource<?> entityPath = (EntitySqmPathSource)selectionExpressible;
            final EntityDomainType<?> entityType = entityPath.getSqmPathType();
            final SimpleDomainType<?> idType2 = entityType.getIdType();
            return resultClass.isAssignableFrom(idType2.getBindableJavaType());
        }
        return false;
    }
    
    private static boolean isMatchingDateType(final Class<?> javaTypeClass, final Class<?> resultClass, final SqmExpressible<?> sqmExpressible) {
        return javaTypeClass == Date.class && isMatchingDateJdbcType(resultClass, getJdbcType(sqmExpressible));
    }
    
    private static JdbcType getJdbcType(final SqmExpressible<?> sqmExpressible) {
        if (sqmExpressible instanceof BasicDomainType) {
            return ((BasicDomainType)sqmExpressible).getJdbcType();
        }
        if (sqmExpressible instanceof SqmPathSource) {
            final SqmPathSource<?> pathSource = (SqmPathSource)sqmExpressible;
            final DomainType<?> domainType = pathSource.getSqmPathType();
            if (domainType instanceof BasicDomainType) {
                return ((BasicDomainType)domainType).getJdbcType();
            }
        }
        return null;
    }
    
    private static boolean isMatchingDateJdbcType(final Class<?> resultClass, final JdbcType jdbcType) {
        if (jdbcType == null) {
            return false;
        }
        switch (jdbcType.getDefaultSqlTypeCode()) {
            case 91: {
                return resultClass.isAssignableFrom(java.sql.Date.class);
            }
            case 92: {
                return resultClass.isAssignableFrom(Time.class);
            }
            case 93: {
                return resultClass.isAssignableFrom(Timestamp.class);
            }
            default: {
                return false;
            }
        }
    }
    
    private static void throwQueryTypeMismatchException(final Class<?> resultClass, final SqmExpressible<?> sqmExpressible) {
        throw new QueryTypeMismatchException(String.format("Specified result type [%s] did not match Query selection type [%s] - multiple selections: use Tuple or array", resultClass.getName(), sqmExpressible.getTypeName()));
    }
    
    private static class CriteriaParameterCollector
    {
        private Set<SqmParameter<?>> sqmParameters;
        private Map<JpaCriteriaParameter<?>, List<SqmJpaCriteriaParameterWrapper<?>>> jpaCriteriaParamResolutions;
        
        public void process(final SqmParameter<?> parameter) {
            if (this.sqmParameters == null) {
                this.sqmParameters = new LinkedHashSet<SqmParameter<?>>();
            }
            if (parameter instanceof SqmJpaCriteriaParameterWrapper) {
                if (this.jpaCriteriaParamResolutions == null) {
                    this.jpaCriteriaParamResolutions = new IdentityHashMap<JpaCriteriaParameter<?>, List<SqmJpaCriteriaParameterWrapper<?>>>();
                }
                final SqmJpaCriteriaParameterWrapper<?> wrapper = (SqmJpaCriteriaParameterWrapper)parameter;
                final JpaCriteriaParameter<?> criteriaParameter = wrapper.getJpaCriteriaParameter();
                final List<SqmJpaCriteriaParameterWrapper<?>> sqmParametersForCriteriaParameter = this.jpaCriteriaParamResolutions.computeIfAbsent(criteriaParameter, jcp -> new ArrayList());
                sqmParametersForCriteriaParameter.add(wrapper);
                this.sqmParameters.add(wrapper);
            }
            else {
                if (parameter instanceof JpaCriteriaParameter) {
                    throw new UnsupportedOperationException();
                }
                this.sqmParameters.add(parameter);
            }
        }
        
        private SqmStatement.ParameterResolutions makeResolution() {
            return new ParameterResolutionsImpl((this.sqmParameters == null) ? Collections.emptySet() : this.sqmParameters, (this.jpaCriteriaParamResolutions == null) ? Collections.emptyMap() : this.jpaCriteriaParamResolutions);
        }
    }
    
    private static class ParameterResolutionsImpl implements SqmStatement.ParameterResolutions
    {
        private final Set<SqmParameter<?>> sqmParameters;
        private final Map<JpaCriteriaParameter<?>, SqmJpaCriteriaParameterWrapper<?>> jpaCriteriaParamResolutions;
        
        public ParameterResolutionsImpl(final Set<SqmParameter<?>> sqmParameters, final Map<JpaCriteriaParameter<?>, List<SqmJpaCriteriaParameterWrapper<?>>> jpaCriteriaParamResolutions) {
            this.sqmParameters = sqmParameters;
            if (jpaCriteriaParamResolutions == null || jpaCriteriaParamResolutions.isEmpty()) {
                this.jpaCriteriaParamResolutions = Collections.emptyMap();
            }
            else {
                this.jpaCriteriaParamResolutions = new IdentityHashMap<JpaCriteriaParameter<?>, SqmJpaCriteriaParameterWrapper<?>>(CollectionHelper.determineProperSizing(jpaCriteriaParamResolutions));
                for (final Map.Entry<JpaCriteriaParameter<?>, List<SqmJpaCriteriaParameterWrapper<?>>> entry : jpaCriteriaParamResolutions.entrySet()) {
                    final Iterator<SqmJpaCriteriaParameterWrapper<?>> itr = entry.getValue().iterator();
                    if (!itr.hasNext()) {
                        throw new IllegalStateException("SqmJpaCriteriaParameterWrapper references for JpaCriteriaParameter [" + entry.getKey() + "] already exhausted");
                    }
                    this.jpaCriteriaParamResolutions.put(entry.getKey(), itr.next());
                }
            }
        }
        
        @Override
        public Set<SqmParameter<?>> getSqmParameters() {
            return this.sqmParameters;
        }
        
        @Override
        public Map<JpaCriteriaParameter<?>, SqmJpaCriteriaParameterWrapper<?>> getJpaCriteriaParamResolutions() {
            return this.jpaCriteriaParamResolutions;
        }
    }
}
