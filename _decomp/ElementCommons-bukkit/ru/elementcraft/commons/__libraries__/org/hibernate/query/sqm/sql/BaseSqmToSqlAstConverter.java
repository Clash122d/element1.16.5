// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteObject;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.AbstractJdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingSqlFragmentExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmInsertStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.MultipleBagFetchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.AsWrappedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.AsWrapperSqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.SelfRenderingPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ThruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmTruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.LikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmLikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.BetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmEmptinessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmMemberOfPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmJunctionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.GroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmGroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFieldLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.BasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicValuedCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameterizedEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAnyDiscriminatorValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEmbeddableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Summarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmSummarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Every;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEvery;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSearched;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSimpleExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSimple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmToDuration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.TimestampdiffFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.TimestampaddFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.EmbeddableValuedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpressionHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.UnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmUnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCoalesce;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Format;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFormat;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.TrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Overflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOverflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDistinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Over;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmStar;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Collation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValueMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmPositionalParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SqlTypedMappingImpl;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.SqlTypedMappingJdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AnyDiscriminatorSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EmbeddedSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmBinaryArithmetic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEnumLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmParameterInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmNamedParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.UnparsedNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmHqlNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorValueDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.BasicSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntityTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.InferredBasicValueResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BottomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EmbeddableTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.EntityTypeLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.NullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntityDiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CaseSearchedExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.OneToManyCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmMapEntryResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapEntryReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmIndexedCollectionAccessPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingAggregateFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollectionSize;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.EmbeddableFunctionTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmIndexAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmElementAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DiscriminatorPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFkExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.PluralValuedSimplePathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.AnyDiscriminatorPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AnyDiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.NonAggregatedCompositeValuedPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.NonAggregatedCompositeSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DiscriminatedAssociationPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.Conversion;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.DurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.EntityValuedPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ManyToManyCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleEntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityAssociationMapping;
import ru.elementcraft.commons.__libraries__.jakarta.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmSpecificPluralPartPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.CompositeSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFunctionPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmAnyValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEmbeddedValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SoftDeleteHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal.TableGroupJoinHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmMappingModelHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralPartJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCteJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmDerivedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleTableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCteRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.QueryPartTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.derived.AnonymousTupleType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmDerivedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.CorrelatedTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.CorrelatedPluralTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.PluralTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelatedRootJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlSelectionExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmJpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FetchClauseType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import java.util.AbstractMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAliasedNodeRef;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteTableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.SearchClauseSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.InterpretationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Literal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqlAstQueryPartProcessingStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.DynamicInstantiationNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiationArgument;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal.DynamicInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.Optimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.OptimizableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.BulkInsertionCapableIdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.CompositeNestedGeneratedValueGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictUpdateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseConstant;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.ConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqlAstProcessingStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmAliasedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.EmbeddableValuedPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralNull;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqmPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmAssignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmSetClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.VersionTypeSeedParameterSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.BasicValuedPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBasicValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserVersionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstTreeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqlAstQueryNodeProcessingStateImpl;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstQueryNodeProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstQueryPartProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.StandardEntityGraphTraversalStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import java.util.HashSet;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.StandardStack;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParametersImpl;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmByUnit;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityNameUse;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.OrderByFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.EntityGraphTraversalState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmJpaCriteriaParameterWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameters;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.BaseSemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;

public abstract class BaseSqmToSqlAstConverter<T extends Statement> extends BaseSemanticQueryWalker implements SqmTranslator<T>, DomainResultCreationState, JdbcTypeIndicators
{
    private static final Logger log;
    private final SqlAstCreationContext creationContext;
    private final boolean jpaQueryComplianceEnabled;
    private final SqmStatement<?> statement;
    private final QueryOptions queryOptions;
    private final LoadQueryInfluencers loadQueryInfluencers;
    private final Map<SqmParameter<?>, List<List<JdbcParameter>>> jdbcParamsBySqmParam;
    private final JdbcParameters jdbcParameters;
    private final DomainParameterXref domainParameterXref;
    private final QueryParameterBindings domainParameterBindings;
    private final Map<SqmParameter<?>, MappingModelExpressible<?>> sqmParameterMappingModelTypes;
    private final Map<JpaCriteriaParameter<?>, SqmJpaCriteriaParameterWrapper<?>> jpaCriteriaParamResolutions;
    private final List<DomainResult<?>> domainResults;
    private final EntityGraphTraversalState entityGraphTraversalState;
    private int fetchDepth;
    private String currentBagRole;
    private boolean resolvingCircularFetch;
    private boolean deduplicateSelectionItems;
    private ForeignKeyDescriptor.Nature currentlyResolvingForeignKeySide;
    private SqmStatement<?> currentSqmStatement;
    private Stack<SqmQueryPart> sqmQueryPartStack;
    private CteContainer cteContainer;
    private Map<String, String> cteNameMapping;
    private boolean containsCollectionFetches;
    private boolean trackSelectionsForGroup;
    private Map<NavigablePath, Map.Entry<Integer, List<SqlSelection>>> trackedFetchSelectionsForGroup;
    private List<Map.Entry<OrderByFragment, TableGroup>> orderByFragments;
    private final SqlAliasBaseManager sqlAliasBaseManager;
    private final Stack<SqlAstProcessingState> processingStateStack;
    private final Stack<FromClauseIndex> fromClauseIndexStack;
    private final Map<TableGroup, Map<String, EntityNameUse>> tableGroupEntityNameUses;
    private SqlAstProcessingState lastPoppedProcessingState;
    private FromClauseIndex lastPoppedFromClauseIndex;
    private SqmJoin<?, ?> currentlyProcessingJoin;
    protected Predicate additionalRestrictions;
    private final Stack<Clause> currentClauseStack;
    private final Stack<Supplier> inferrableTypeAccessStack;
    private final Stack<List> queryTransformers;
    private boolean inTypeInference;
    private boolean inImpliedResultTypeInference;
    private boolean inNestedContext;
    private Supplier<MappingModelExpressible<?>> functionImpliedResultTypeAccess;
    private SqmByUnit appliedByUnit;
    private Expression adjustedTimestamp;
    private SqmExpressible<?> adjustedTimestampType;
    private Expression adjustmentScale;
    private boolean negativeAdjustment;
    private final Set<AssociationKey> visitedAssociationKeys;
    private final HashMap<MetadataKey<?, ?>, Object> metadata;
    private final MappingMetamodel domainModel;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public BaseSqmToSqlAstConverter(final SqlAstCreationContext creationContext, final SqmStatement<?> statement, final QueryOptions queryOptions, final LoadQueryInfluencers loadQueryInfluencers, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final boolean deduplicateSelectionItems) {
        this.jdbcParamsBySqmParam = new IdentityHashMap<SqmParameter<?>, List<List<JdbcParameter>>>();
        this.jdbcParameters = new JdbcParametersImpl();
        this.sqmParameterMappingModelTypes = new LinkedHashMap<SqmParameter<?>, MappingModelExpressible<?>>();
        this.sqmQueryPartStack = new StandardStack<SqmQueryPart>(SqmQueryPart.class);
        this.trackedFetchSelectionsForGroup = Collections.emptyMap();
        this.sqlAliasBaseManager = new SqlAliasBaseManager();
        this.processingStateStack = new StandardStack<SqlAstProcessingState>(SqlAstProcessingState.class);
        this.fromClauseIndexStack = new StandardStack<FromClauseIndex>(FromClauseIndex.class);
        this.tableGroupEntityNameUses = new IdentityHashMap<TableGroup, Map<String, EntityNameUse>>();
        this.currentClauseStack = new StandardStack<Clause>(Clause.class);
        this.inferrableTypeAccessStack = new StandardStack<Supplier>(Supplier.class);
        this.queryTransformers = new StandardStack<List>(List.class);
        this.visitedAssociationKeys = new HashSet<AssociationKey>();
        this.metadata = new HashMap<MetadataKey<?, ?>, Object>();
        this.inferrableTypeAccessStack.push(() -> null);
        this.creationContext = creationContext;
        this.jpaQueryComplianceEnabled = creationContext.getSessionFactory().getSessionFactoryOptions().getJpaCompliance().isJpaQueryComplianceEnabled();
        this.statement = statement;
        this.currentSqmStatement = statement;
        this.deduplicateSelectionItems = deduplicateSelectionItems;
        if (statement instanceof SqmSelectStatement) {
            final SqmQueryPart<?> queryPart = ((SqmSelectStatement)statement).getQueryPart();
            this.domainResults = new ArrayList<DomainResult<?>>(queryPart.getFirstQuerySpec().getSelectClause().getSelections().size());
            if (queryPart instanceof SqmQueryGroup) {
                this.deduplicateSelectionItems = false;
            }
            final AppliedGraph appliedGraph = queryOptions.getAppliedGraph();
            if (appliedGraph != null && appliedGraph.getSemantic() != null && appliedGraph.getGraph() != null) {
                this.entityGraphTraversalState = new StandardEntityGraphTraversalStateImpl(appliedGraph.getSemantic(), appliedGraph.getGraph(), creationContext.getSessionFactory().getJpaMetamodel());
            }
            else {
                this.entityGraphTraversalState = null;
            }
        }
        else {
            this.domainResults = null;
            this.entityGraphTraversalState = null;
        }
        this.queryOptions = queryOptions;
        this.loadQueryInfluencers = loadQueryInfluencers;
        this.domainParameterXref = domainParameterXref;
        this.domainParameterBindings = domainParameterBindings;
        this.jpaCriteriaParamResolutions = domainParameterXref.getParameterResolutions().getJpaCriteriaParamResolutions();
        this.domainModel = creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
    }
    
    private static Boolean stackMatchHelper(final SqlAstProcessingState processingState, final SqlAstProcessingState c) {
        if (!(processingState instanceof SqlAstQueryPartProcessingState)) {
            return Boolean.FALSE;
        }
        if (processingState == c) {
            return null;
        }
        final QueryPart part = ((SqlAstQueryPartProcessingState)processingState).getInflightQueryPart();
        if (part instanceof QueryGroup && ((QueryGroup)part).getQueryParts().isEmpty()) {
            return null;
        }
        return Boolean.FALSE;
    }
    
    private static Boolean matchSqlAstWithQueryPart(final SqlAstProcessingState state, final QueryPart cteQueryPartLocal) {
        if (state instanceof SqlAstQueryPartProcessingState && ((SqlAstQueryPartProcessingState)state).getInflightQueryPart() == cteQueryPartLocal) {
            return Boolean.TRUE;
        }
        return null;
    }
    
    public Map<SqmParameter<?>, MappingModelExpressible<?>> getSqmParameterMappingModelExpressibleResolutions() {
        return this.sqmParameterMappingModelTypes;
    }
    
    protected Stack<SqlAstProcessingState> getProcessingStateStack() {
        return this.processingStateStack;
    }
    
    protected void pushProcessingState(final SqlAstProcessingState processingState) {
        this.pushProcessingState(processingState, new FromClauseIndex(this.getFromClauseIndex()));
    }
    
    protected void pushProcessingState(final SqlAstProcessingState processingState, final FromClauseIndex fromClauseIndex) {
        this.fromClauseIndexStack.push(fromClauseIndex);
        this.processingStateStack.push(processingState);
    }
    
    protected void popProcessingStateStack() {
        this.lastPoppedFromClauseIndex = this.fromClauseIndexStack.pop();
        this.lastPoppedProcessingState = this.processingStateStack.pop();
    }
    
    private SqlAstQueryNodeProcessingState currentQueryNodeProcessingState() {
        return this.getProcessingStateStack().getCurrent();
    }
    
    private QuerySpec currentQuerySpec() {
        return this.currentQueryPart().getLastQuerySpec();
    }
    
    private QueryPart currentQueryPart() {
        final SqlAstQueryPartProcessingState processingState = this.getProcessingStateStack().getCurrent();
        return processingState.getInflightQueryPart();
    }
    
    protected SqmAliasedNodeCollector currentSqlSelectionCollector() {
        return (SqmAliasedNodeCollector)this.getCurrentProcessingState().getSqlExpressionResolver();
    }
    
    protected SqmStatement<?> getStatement() {
        return this.statement;
    }
    
    @Override
    public Dialect getDialect() {
        return this.creationContext.getSessionFactory().getJdbcServices().getDialect();
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.creationContext.getSessionFactory().getTypeConfiguration();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.creationContext.getSessionFactory().getSessionFactoryOptions().getPreferredSqlTypeCodeForBoolean();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForDuration() {
        return this.creationContext.getSessionFactory().getSessionFactoryOptions().getPreferredSqlTypeCodeForDuration();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForUuid() {
        return this.creationContext.getSessionFactory().getSessionFactoryOptions().getPreferredSqlTypeCodeForUuid();
    }
    
    @Override
    public TableGroup findTableGroup(final NavigablePath navigablePath) {
        return this.getFromClauseAccess().findTableGroup(navigablePath);
    }
    
    @Override
    public TableGroup findTableGroupOnCurrentFromClause(final NavigablePath navigablePath) {
        return this.getFromClauseAccess().findTableGroupOnCurrentFromClause(navigablePath);
    }
    
    @Override
    public ModelPart resolveModelPart(final NavigablePath navigablePath) {
        return this.getFromClauseAccess().findTableGroup(navigablePath).getModelPart();
    }
    
    @Override
    public void registerTableGroup(final NavigablePath navigablePath, final TableGroup tableGroup) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SqlAstCreationContext getCreationContext() {
        return this.creationContext;
    }
    
    @Override
    public SqlAstProcessingState getCurrentProcessingState() {
        return this.processingStateStack.getCurrent();
    }
    
    @Override
    public SqlExpressionResolver getSqlExpressionResolver() {
        return this.getCurrentProcessingState().getSqlExpressionResolver();
    }
    
    @Override
    public SqlAliasBaseGenerator getSqlAliasBaseGenerator() {
        return this.sqlAliasBaseManager;
    }
    
    @Override
    public void registerLockMode(final String identificationVariable, final LockMode explicitLockMode) {
        throw new UnsupportedOperationException("Registering lock modes should only be done for result set mappings");
    }
    
    public QueryOptions getQueryOptions() {
        return this.queryOptions;
    }
    
    @Override
    public LoadQueryInfluencers getLoadQueryInfluencers() {
        return this.loadQueryInfluencers;
    }
    
    @Override
    public boolean applyOnlyLoadByKeyFilters() {
        return false;
    }
    
    public FromClauseIndex getFromClauseIndex() {
        return (FromClauseIndex)this.getFromClauseAccess();
    }
    
    @Override
    public FromClauseAccess getFromClauseAccess() {
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        if (fromClauseIndex == null) {
            return this.lastPoppedFromClauseIndex;
        }
        return fromClauseIndex;
    }
    
    @Override
    public Stack<Clause> getCurrentClauseStack() {
        return this.currentClauseStack;
    }
    
    @Override
    public Stack<SqmQueryPart> getSqmQueryPartStack() {
        return this.sqmQueryPartStack;
    }
    
    @Override
    public SqmTranslation<T> translate() {
        final SqmStatement<?> sqmStatement = this.getStatement();
        final T statement = sqmStatement.accept(this);
        this.pruneTableGroupJoins();
        return new StandardSqmTranslation<T>(statement, this.getJdbcParamsBySqmParam(), this.sqmParameterMappingModelTypes, this.lastPoppedProcessingState.getSqlExpressionResolver(), this.getFromClauseAccess());
    }
    
    @Override
    public UpdateStatement visitUpdateStatement(final SqmUpdateStatement<?> sqmStatement) {
        final CteContainer oldCteContainer = this.cteContainer;
        final CteContainer cteContainer = this.visitCteContainer(sqmStatement);
        final SqmStatement<?> oldSqmStatement = this.currentSqmStatement;
        this.currentSqmStatement = sqmStatement;
        final SqmRoot<?> sqmTarget = sqmStatement.getTarget();
        final String entityName = sqmTarget.getEntityName();
        final EntityPersister entityDescriptor = this.getCreationContext().getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        assert entityDescriptor != null;
        final FromClause fromClause2;
        final FromClause fromClause = fromClause2 = new FromClause(1);
        final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
        final Stack<Clause> currentClauseStack = this.getCurrentClauseStack();
        Objects.requireNonNull(currentClauseStack);
        final SqlAstQueryNodeProcessingStateImpl queryNodeProcessingState = new SqlAstQueryNodeProcessingStateImpl(fromClause2, currentProcessingState, this, (Supplier<Clause>)currentClauseStack::getCurrent);
        this.pushProcessingState(queryNodeProcessingState);
        try {
            this.consumeFromClauseRoot(sqmTarget);
            final TableGroup rootTableGroup = this.getFromClauseAccess().getTableGroup(sqmTarget.getNavigablePath());
            final List<Assignment> visitSetClause;
            final List<Assignment> assignments = visitSetClause = this.visitSetClause(sqmStatement.getSetClause());
            Objects.requireNonNull(visitSetClause);
            this.addVersionedAssignment((Consumer<Assignment>)visitSetClause::add, sqmStatement);
            Predicate suppliedPredicate = null;
            final SqmWhereClause whereClause = sqmStatement.getWhereClause();
            if (whereClause != null) {
                suppliedPredicate = this.visitWhereClause(whereClause.getPredicate());
            }
            return new UpdateStatement(cteContainer, (NamedTableReference)rootTableGroup.getPrimaryTableReference(), fromClause, assignments, SqlAstTreeHelper.combinePredicates(suppliedPredicate, SqlAstTreeHelper.combinePredicates(queryNodeProcessingState.getPredicate(), this.additionalRestrictions)), Collections.emptyList());
        }
        finally {
            this.popProcessingStateStack();
            this.currentSqmStatement = oldSqmStatement;
            this.cteContainer = oldCteContainer;
        }
    }
    
    public void addVersionedAssignment(final Consumer<Assignment> assignmentConsumer, final SqmUpdateStatement<?> sqmStatement) {
        if (!sqmStatement.isVersioned()) {
            return;
        }
        final EntityPersister persister = this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().findEntityDescriptor(sqmStatement.getTarget().getEntityName());
        if (!persister.isVersioned()) {
            throw new SemanticException("Increment option specified for update of non-versioned entity");
        }
        final BasicType<?> versionType = persister.getVersionType();
        if (versionType instanceof UserVersionType) {
            throw new SemanticException("User-defined version types not supported for increment option");
        }
        this.currentClauseStack.push(Clause.SET);
        final EntityVersionMapping versionMapping = persister.getVersionMapping();
        final List<ColumnReference> targetColumnReferences = BasicValuedPathInterpretation.from((SqmBasicValuedSimplePath<Object>)(SqmBasicValuedSimplePath)sqmStatement.getRoot().get(versionMapping.getPartName()), this, this.jpaQueryComplianceEnabled).getColumnReferences();
        this.currentClauseStack.pop();
        assert targetColumnReferences.size() == 1;
        final ColumnReference versionColumn = targetColumnReferences.get(0);
        Expression value;
        if (versionMapping.getJdbcMapping().getJdbcType().isTemporal()) {
            value = new VersionTypeSeedParameterSpecification(versionMapping);
        }
        else {
            value = new BinaryArithmeticExpression(versionColumn, BinaryArithmeticOperator.ADD, new QueryLiteral<Object>(persister.getVersionJavaType().next(persister.getVersionJavaType().seed(versionMapping.getLength(), (versionMapping.getTemporalPrecision() != null) ? versionMapping.getTemporalPrecision() : versionMapping.getPrecision(), versionMapping.getScale(), null), versionMapping.getLength(), (versionMapping.getTemporalPrecision() != null) ? versionMapping.getTemporalPrecision() : versionMapping.getPrecision(), versionMapping.getScale(), null), versionType), versionType);
        }
        assignmentConsumer.accept(new Assignment(versionColumn, value));
    }
    
    @Override
    public List<Assignment> visitSetClause(final SqmSetClause setClause) {
        final ArrayList<Assignment> assignments = new ArrayList<Assignment>(setClause.getAssignments().size());
        final SqmRoot<?> target = ((SqmDmlStatement)this.currentSqmStatement).getTarget();
        final String entityName = target.getEntityName();
        final EntityPersister entityDescriptor = this.getCreationContext().getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        final AggregateColumnAssignmentHandler aggregateColumnAssignmentHandler = AggregateColumnAssignmentHandler.forEntityDescriptor(entityDescriptor, setClause.getAssignments().size());
        for (final SqmAssignment<?> sqmAssignment : setClause.getAssignments()) {
            SqmPathInterpretation<?> assignedPathInterpretation;
            try {
                this.currentClauseStack.push(Clause.SET);
                assignedPathInterpretation = sqmAssignment.getTargetPath().accept(this);
            }
            finally {
                this.currentClauseStack.pop();
            }
            try {
                final Stack<Supplier> inferrableTypeAccessStack = this.inferrableTypeAccessStack;
                final SqmPathInterpretation<?> obj = assignedPathInterpretation;
                Objects.requireNonNull(obj);
                inferrableTypeAccessStack.push(obj::getExpressionType);
                this.currentClauseStack.push(Clause.SET_EXPRESSION);
                final SqmExpression<?> assignmentValue = sqmAssignment.getValue();
                final SqmParameter<?> assignmentValueParameter = this.getSqmParameter(assignmentValue);
                final Expression pathSqlExpression = assignedPathInterpretation.getSqlExpression();
                List<ColumnReference> targetColumnReferences;
                if (pathSqlExpression instanceof SqlTuple) {
                    targetColumnReferences = (List<ColumnReference>)((SqlTuple)pathSqlExpression).getExpressions();
                }
                else {
                    targetColumnReferences = pathSqlExpression.getColumnReference().getColumnReferences();
                }
                if (assignmentValueParameter != null) {
                    this.consumeSqmParameter(assignmentValueParameter, assignedPathInterpretation.getExpressionType(), (index, jdbcParameter) -> this.addAssignment(assignments, aggregateColumnAssignmentHandler, targetColumnReferences.get(index), jdbcParameter));
                }
                else if (assignmentValue instanceof SqmLiteralNull) {
                    for (final ColumnReference columnReference : targetColumnReferences) {
                        this.addAssignment(assignments, aggregateColumnAssignmentHandler, columnReference, new QueryLiteral<Object>(null, (SqlExpressible)columnReference.getExpressionType()));
                    }
                }
                else {
                    final Expression valueExpression = assignmentValue.accept(this);
                    final int valueExprJdbcCount = this.getKeyExpressible(valueExpression.getExpressionType()).getJdbcTypeCount();
                    final int assignedPathJdbcCount = this.getKeyExpressible(assignedPathInterpretation.getExpressionType()).getJdbcTypeCount();
                    if (valueExprJdbcCount != assignedPathJdbcCount) {
                        SqlTreeCreationLogger.LOGGER.debug("JDBC type count does not match in UPDATE assignment between the assigned-path and the assigned-value; this will likely lead to problems executing the query");
                    }
                    assert assignedPathJdbcCount == valueExprJdbcCount;
                    if (valueExpression instanceof SqlTuple) {
                        final List<? extends Expression> expressions = ((SqlTuple)valueExpression).getExpressions();
                        assert targetColumnReferences.size() == expressions.size();
                        for (int i = 0; i < targetColumnReferences.size(); ++i) {
                            final ColumnReference columnReference2 = targetColumnReferences.get(i);
                            this.addAssignment(assignments, aggregateColumnAssignmentHandler, columnReference2, (Expression)expressions.get(i));
                        }
                    }
                    else if (valueExpression instanceof EmbeddableValuedPathInterpretation) {
                        final List<? extends Expression> expressions = ((EmbeddableValuedPathInterpretation)valueExpression).getSqlTuple().getExpressions();
                        assert targetColumnReferences.size() == expressions.size();
                        for (int i = 0; i < targetColumnReferences.size(); ++i) {
                            final ColumnReference columnReference2 = targetColumnReferences.get(i);
                            this.addAssignment(assignments, aggregateColumnAssignmentHandler, columnReference2, (Expression)expressions.get(i));
                        }
                    }
                    else {
                        for (final ColumnReference columnReference3 : targetColumnReferences) {
                            this.addAssignment(assignments, aggregateColumnAssignmentHandler, columnReference3, valueExpression);
                        }
                    }
                }
            }
            finally {
                this.currentClauseStack.pop();
                this.inferrableTypeAccessStack.pop();
            }
        }
        if (aggregateColumnAssignmentHandler != null) {
            aggregateColumnAssignmentHandler.aggregateAssignments(assignments);
        }
        return assignments;
    }
    
    private void addAssignment(final List<Assignment> assignments, final AggregateColumnAssignmentHandler aggregateColumnAssignmentHandler, final ColumnReference columnReference, final Expression valueExpression) {
        if (aggregateColumnAssignmentHandler != null) {
            aggregateColumnAssignmentHandler.addAssignment(assignments.size(), columnReference);
        }
        assignments.add(new Assignment(columnReference, valueExpression));
    }
    
    @Override
    public DeleteStatement visitDeleteStatement(final SqmDeleteStatement<?> statement) {
        final CteContainer oldCteContainer = this.cteContainer;
        final CteContainer cteContainer = this.visitCteContainer(statement);
        final SqmStatement<?> oldSqmStatement = this.currentSqmStatement;
        this.currentSqmStatement = statement;
        final SqmRoot<?> sqmTarget = statement.getTarget();
        final String entityName = sqmTarget.getEntityName();
        final EntityPersister entityDescriptor = this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        assert entityDescriptor != null;
        final FromClause fromClause2;
        final FromClause fromClause = fromClause2 = new FromClause(1);
        final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
        final Stack<Clause> currentClauseStack = this.getCurrentClauseStack();
        Objects.requireNonNull(currentClauseStack);
        final SqlAstQueryNodeProcessingStateImpl queryNodeProcessingState = new SqlAstQueryNodeProcessingStateImpl(fromClause2, currentProcessingState, this, (Supplier<Clause>)currentClauseStack::getCurrent);
        this.pushProcessingState(queryNodeProcessingState);
        try {
            this.consumeFromClauseRoot(sqmTarget);
            final TableGroup rootTableGroup = this.getFromClauseAccess().getTableGroup(sqmTarget.getNavigablePath());
            Predicate suppliedPredicate = null;
            final SqmWhereClause whereClause = statement.getWhereClause();
            if (whereClause != null) {
                suppliedPredicate = this.visitWhereClause(whereClause.getPredicate());
            }
            return new DeleteStatement(cteContainer, (NamedTableReference)rootTableGroup.getPrimaryTableReference(), fromClause, SqlAstTreeHelper.combinePredicates(suppliedPredicate, SqlAstTreeHelper.combinePredicates(queryNodeProcessingState.getPredicate(), this.additionalRestrictions)), Collections.emptyList());
        }
        finally {
            this.popProcessingStateStack();
            this.currentSqmStatement = oldSqmStatement;
            this.cteContainer = oldCteContainer;
        }
    }
    
    @Override
    public InsertStatement visitInsertSelectStatement(final SqmInsertSelectStatement<?> sqmStatement) {
        final CteContainer oldCteContainer = this.cteContainer;
        final CteContainer cteContainer = this.visitCteContainer(sqmStatement);
        final SqmStatement<?> oldSqmStatement = this.currentSqmStatement;
        this.currentSqmStatement = sqmStatement;
        final String entityName = sqmStatement.getTarget().getEntityName();
        final EntityPersister entityDescriptor = this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        assert entityDescriptor != null;
        final SqmQueryPart<?> selectQueryPart = sqmStatement.getSelectQueryPart();
        final SqlAstProcessingState parentState = null;
        final Function<Object, SqmAliasedNodePositionTracker> expressionResolverDecorator = r -> new SqmAliasedNodePositionTracker(r, selectQueryPart.getFirstQuerySpec().getSelectClause().getSelections());
        final Stack<Clause> currentClauseStack = this.getCurrentClauseStack();
        Objects.requireNonNull(currentClauseStack);
        this.pushProcessingState(new SqlAstProcessingStateImpl(parentState, this, (Function<SqlExpressionResolver, SqlExpressionResolver>)expressionResolverDecorator, (Supplier<Clause>)currentClauseStack::getCurrent));
        this.currentClauseStack.push(Clause.INSERT);
        InsertSelectStatement insertStatement;
        AdditionalInsertValues additionalInsertValues;
        try {
            final NavigablePath rootPath = sqmStatement.getTarget().getNavigablePath();
            final TableGroup rootTableGroup = entityDescriptor.createRootTableGroup(true, rootPath, sqmStatement.getTarget().getExplicitAlias(), (SqlAliasBase)null, () -> predicate -> this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, predicate), (SqlAstCreationState)this);
            this.getFromClauseAccess().registerTableGroup(rootPath, rootTableGroup);
            insertStatement = new InsertSelectStatement(cteContainer, (NamedTableReference)rootTableGroup.getPrimaryTableReference(), Collections.emptyList());
            additionalInsertValues = this.visitInsertionTargetPaths((assigable, references) -> insertStatement.addTargetColumnReferences(references), sqmStatement, entityDescriptor, rootTableGroup);
            if (hasJoins(rootTableGroup)) {
                throw new SemanticException("Not expecting multiple table references for an SQM INSERT-SELECT");
            }
        }
        finally {
            this.popProcessingStateStack();
            this.currentClauseStack.pop();
        }
        insertStatement.setSourceSelectStatement(this.visitQueryPart(selectQueryPart));
        insertStatement.getSourceSelectStatement().visitQuerySpecs(querySpec -> {
            final boolean appliedRowNumber = additionalInsertValues.applySelections(querySpec, this.creationContext.getSessionFactory());
            if (!BaseSqmToSqlAstConverter.$assertionsDisabled && appliedRowNumber) {
                throw new AssertionError();
            }
            else {
                return;
            }
        });
        insertStatement.setConflictClause(this.visitConflictClause(sqmStatement.getConflictClause()));
        this.currentSqmStatement = oldSqmStatement;
        this.cteContainer = oldCteContainer;
        return insertStatement;
    }
    
    private static boolean hasJoins(final TableGroup rootTableGroup) {
        return !rootTableGroup.getTableReferenceJoins().isEmpty() || hasJoins(rootTableGroup.getTableGroupJoins()) || hasJoins(rootTableGroup.getNestedTableGroupJoins());
    }
    
    private static boolean hasJoins(final List<TableGroupJoin> tableGroupJoins) {
        for (final TableGroupJoin tableGroupJoin : tableGroupJoins) {
            final TableGroup joinedGroup = tableGroupJoin.getJoinedGroup();
            if (!joinedGroup.isInitialized()) {
                continue;
            }
            return !joinedGroup.isVirtual() || hasJoins(joinedGroup);
        }
        return false;
    }
    
    @Override
    public InsertStatement visitInsertValuesStatement(final SqmInsertValuesStatement<?> sqmStatement) {
        final CteContainer oldCteContainer = this.cteContainer;
        final CteContainer cteContainer = this.visitCteContainer(sqmStatement);
        final SqmStatement<?> oldSqmStatement = this.currentSqmStatement;
        this.currentSqmStatement = sqmStatement;
        final String entityName = sqmStatement.getTarget().getEntityName();
        final EntityPersister entityDescriptor = this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        assert entityDescriptor != null;
        final SqlAstProcessingState parentState = null;
        final Stack<Clause> currentClauseStack = this.getCurrentClauseStack();
        Objects.requireNonNull(currentClauseStack);
        this.pushProcessingState(new SqlAstProcessingStateImpl(parentState, this, (Supplier<Clause>)currentClauseStack::getCurrent));
        try {
            final NavigablePath rootPath = sqmStatement.getTarget().getNavigablePath();
            final TableGroup rootTableGroup = entityDescriptor.createRootTableGroup(true, rootPath, sqmStatement.getTarget().getExplicitAlias(), (SqlAliasBase)null, () -> predicate -> this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, predicate), (SqlAstCreationState)this);
            this.getFromClauseAccess().registerTableGroup(rootPath, rootTableGroup);
            final InsertSelectStatement insertStatement = new InsertSelectStatement(cteContainer, (NamedTableReference)rootTableGroup.getPrimaryTableReference(), Collections.emptyList());
            final AdditionalInsertValues additionalInsertValues = this.visitInsertionTargetPaths((assigable, references) -> insertStatement.addTargetColumnReferences(references), sqmStatement, entityDescriptor, rootTableGroup);
            if (hasJoins(rootTableGroup)) {
                throw new HibernateException("Not expecting multiple table references for an SQM INSERT-SELECT");
            }
            for (final SqmValues sqmValues : sqmStatement.getValuesList()) {
                final Values values = this.visitValues(sqmValues);
                additionalInsertValues.applyValues(values);
                insertStatement.getValuesList().add(values);
            }
            insertStatement.setConflictClause(this.visitConflictClause(sqmStatement.getConflictClause()));
            return insertStatement;
        }
        finally {
            this.popProcessingStateStack();
            this.currentSqmStatement = oldSqmStatement;
            this.cteContainer = oldCteContainer;
        }
    }
    
    @Override
    public ConflictClause visitConflictClause(final SqmConflictClause<?> sqmConflictClause) {
        if (sqmConflictClause == null) {
            return null;
        }
        final List<SqmPath<?>> constraintAttributes = sqmConflictClause.getConstraintPaths();
        final List<String> constraintColumnNames = new ArrayList<String>(constraintAttributes.size());
        for (final SqmPath<?> constraintAttribute : constraintAttributes) {
            final Assignable assignable = constraintAttribute.accept(this);
            for (final ColumnReference columnReference : assignable.getColumnReferences()) {
                constraintColumnNames.add(columnReference.getSelectableName());
            }
        }
        final SqmConflictUpdateAction<?> updateAction = sqmConflictClause.getConflictAction();
        List<Assignment> assignments;
        Predicate predicate;
        if (updateAction == null) {
            assignments = Collections.emptyList();
            predicate = null;
        }
        else {
            final SqmRoot<?> excludedRoot = sqmConflictClause.getExcludedRoot();
            final EntityPersister entityDescriptor = this.resolveEntityPersister(excludedRoot.getModel());
            final TableGroup tableGroup = entityDescriptor.createRootTableGroup(true, excludedRoot.getNavigablePath(), excludedRoot.getExplicitAlias(), (SqlAliasBase)new SqlAliasBaseConstant("excluded"), () -> null, (SqlAstCreationState)this);
            this.registerSqmFromTableGroup(excludedRoot, tableGroup);
            assignments = this.visitSetClause(updateAction.getSetClause());
            final SqmWhereClause whereClause = updateAction.getWhereClause();
            predicate = ((whereClause == null) ? null : this.visitWhereClause(whereClause.getPredicate()));
        }
        return new ConflictClause(sqmConflictClause.getConstraintName(), constraintColumnNames, assignments, predicate);
    }
    
    public AdditionalInsertValues visitInsertionTargetPaths(final BiConsumer<Assignable, List<ColumnReference>> targetColumnReferenceConsumer, final SqmInsertStatement<?> sqmStatement, final EntityPersister entityDescriptor, final TableGroup rootTableGroup) {
        final List<SqmPath<?>> targetPaths = sqmStatement.getInsertionTargetPaths();
        final EntityDiscriminatorMapping discriminatorMapping = entityDescriptor.getDiscriminatorMapping();
        Expression versionExpression = null;
        Expression discriminatorExpression = null;
        BasicEntityIdentifierMapping identifierMapping = null;
        Generator identifierGenerator = entityDescriptor.getGenerator();
        final String identifierPropertyName = (identifierGenerator != null) ? entityDescriptor.getIdentifierPropertyName() : null;
        String versionAttributeName;
        boolean needsVersionInsert;
        if (entityDescriptor.isVersioned()) {
            versionAttributeName = entityDescriptor.getVersionMapping().getVersionAttribute().getAttributeName();
            needsVersionInsert = true;
        }
        else {
            versionAttributeName = null;
            needsVersionInsert = false;
        }
        for (int i = 0; i < targetPaths.size(); ++i) {
            final SqmPath<?> path = targetPaths.get(i);
            final String localName = path.getNavigablePath().getLocalName();
            if (localName.equals(identifierPropertyName)) {
                identifierGenerator = null;
            }
            else if (localName.equals(versionAttributeName)) {
                needsVersionInsert = false;
            }
            final Assignable assignable = path.accept(this);
            targetColumnReferenceConsumer.accept(assignable, assignable.getColumnReferences());
        }
        if (needsVersionInsert) {
            final BasicValuedPathInterpretation<?> versionPath = BasicValuedPathInterpretation.from((SqmBasicValuedSimplePath<?>)(SqmBasicValuedSimplePath)sqmStatement.getTarget().get(versionAttributeName), this, this.jpaQueryComplianceEnabled);
            final List<ColumnReference> targetColumnReferences = versionPath.getColumnReferences();
            assert targetColumnReferences.size() == 1;
            targetColumnReferenceConsumer.accept(versionPath, targetColumnReferences);
            versionExpression = new VersionTypeSeedParameterSpecification(entityDescriptor.getVersionMapping());
        }
        if (discriminatorMapping != null && discriminatorMapping.hasPhysicalColumn()) {
            final BasicValuedPathInterpretation<?> discriminatorPath = new BasicValuedPathInterpretation<Object>(new ColumnReference(rootTableGroup.resolveTableReference(discriminatorMapping.getContainingTableExpression()), discriminatorMapping), rootTableGroup.getNavigablePath().append(discriminatorMapping.getPartName()), discriminatorMapping, rootTableGroup);
            targetColumnReferenceConsumer.accept(discriminatorPath, discriminatorPath.getColumnReferences());
            discriminatorExpression = new QueryLiteral<Object>(entityDescriptor.getDiscriminatorValue(), discriminatorMapping);
        }
        if ((identifierGenerator != null && identifierGenerator.generatedOnExecution()) || identifierGenerator instanceof CompositeNestedGeneratedValueGenerator) {
            identifierGenerator = null;
        }
        else if (identifierGenerator != null) {
            final Optimizer optimizer;
            final boolean addIdColumn = sqmStatement instanceof SqmInsertValuesStatement || (identifierGenerator instanceof BulkInsertionCapableIdentifierGenerator && (((!(identifierGenerator instanceof OptimizableGenerator) || (optimizer = ((OptimizableGenerator)identifierGenerator).getOptimizer()) == null || optimizer.getIncrementSize() <= 1) && ((BulkInsertionCapableIdentifierGenerator)identifierGenerator).supportsBulkInsertionIdentifierGeneration()) || this.creationContext.getSessionFactory().getJdbcServices().getDialect().supportsWindowFunctions()));
            identifierMapping = (BasicEntityIdentifierMapping)entityDescriptor.getIdentifierMapping();
            if (addIdColumn) {
                final BasicValuedPathInterpretation<?> identifierPath = new BasicValuedPathInterpretation<Object>(new ColumnReference(rootTableGroup.resolveTableReference(identifierMapping.getContainingTableExpression()), identifierMapping), rootTableGroup.getNavigablePath().append(identifierMapping.getPartName()), identifierMapping, rootTableGroup);
                targetColumnReferenceConsumer.accept(identifierPath, identifierPath.getColumnReferences());
            }
        }
        return new AdditionalInsertValues(versionExpression, discriminatorExpression, identifierGenerator, identifierMapping);
    }
    
    @Override
    public Values visitValues(final SqmValues sqmValues) {
        List<SqmPath<?>> insertionTargetPaths;
        if (this.currentSqmStatement instanceof SqmInsertStatement) {
            insertionTargetPaths = ((SqmInsertStatement)this.currentSqmStatement).getInsertionTargetPaths();
        }
        else {
            insertionTargetPaths = null;
        }
        final List<SqmExpression<?>> expressions = sqmValues.getExpressions();
        final ArrayList<Expression> valuesExpressions = new ArrayList<Expression>(expressions.size());
        for (int i = 0; i < expressions.size(); ++i) {
            valuesExpressions.add((insertionTargetPaths == null) ? expressions.get(i).accept(this) : this.visitWithInferredType(expressions.get(i), insertionTargetPaths.get(i)));
        }
        return new Values(valuesExpressions);
    }
    
    @Override
    public SelectStatement visitSelectStatement(final SqmSelectStatement<?> statement) {
        final CteContainer oldCteContainer = this.cteContainer;
        final CteContainer cteContainer = this.visitCteContainer(statement);
        final SqmStatement<?> oldSqmStatement = this.currentSqmStatement;
        this.currentSqmStatement = statement;
        final QueryPart queryPart = this.visitQueryPart(statement.getQueryPart());
        final List<DomainResult<?>> domainResults = queryPart.isRoot() ? this.domainResults : Collections.emptyList();
        try {
            return new SelectStatement(cteContainer, queryPart, domainResults);
        }
        finally {
            this.currentSqmStatement = oldSqmStatement;
            this.cteContainer = oldCteContainer;
        }
    }
    
    @Override
    public DynamicInstantiation<?> visitDynamicInstantiation(final SqmDynamicInstantiation<?> sqmDynamicInstantiation) {
        final SqmDynamicInstantiationTarget<?> instantiationTarget = sqmDynamicInstantiation.getInstantiationTarget();
        final DynamicInstantiationNature instantiationNature = instantiationTarget.getNature();
        final JavaType<Object> targetTypeDescriptor = this.interpretInstantiationTarget(instantiationTarget);
        final DynamicInstantiation<?> dynamicInstantiation = new DynamicInstantiation<Object>(instantiationNature, targetTypeDescriptor);
        for (final SqmDynamicInstantiationArgument<?> sqmArgument : sqmDynamicInstantiation.getArguments()) {
            final SqmSelectableNode<?> selectableNode = sqmArgument.getSelectableNode();
            if (selectableNode instanceof SqmPath) {
                this.prepareForSelection((SqmPath)selectableNode);
            }
            final DomainResultProducer<?> argumentResultProducer = sqmArgument.accept(this);
            dynamicInstantiation.addArgument(sqmArgument.getAlias(), argumentResultProducer, this);
        }
        dynamicInstantiation.complete();
        return dynamicInstantiation;
    }
    
    private <X> JavaType<X> interpretInstantiationTarget(final SqmDynamicInstantiationTarget<?> instantiationTarget) {
        Class<X> targetJavaType;
        if (instantiationTarget.getNature() == DynamicInstantiationNature.LIST) {
            targetJavaType = (Class<X>)List.class;
        }
        else if (instantiationTarget.getNature() == DynamicInstantiationNature.MAP) {
            targetJavaType = (Class<X>)Map.class;
        }
        else {
            targetJavaType = instantiationTarget.getJavaType();
        }
        return this.getCreationContext().getMappingMetamodel().getTypeConfiguration().getJavaTypeRegistry().getDescriptor(targetJavaType);
    }
    
    @Override
    public CteStatement visitCteStatement(final SqmCteStatement<?> sqmCteStatement) {
        final SqmCteTable<?> sqmCteTable = sqmCteStatement.getCteTable();
        final String cteName = this.getCteName(sqmCteTable);
        final SqmSelectQuery<?> selectStatement = sqmCteStatement.getCteDefinition();
        final SqmQueryPart<?> queryPart = selectStatement.getQueryPart();
        final Literal cycleLiteral = this.getLiteral(sqmCteStatement.getCycleLiteral());
        final Literal noCycleLiteral = this.getLiteral(sqmCteStatement.getNoCycleLiteral());
        final JdbcMapping cycleMarkType = (cycleLiteral == null) ? null : cycleLiteral.getJdbcMapping();
        final BasicType<String> stringType = this.creationContext.getSessionFactory().getTypeConfiguration().getBasicTypeForJavaType(String.class);
        if (queryPart instanceof SqmQueryGroup && queryPart.getSortSpecifications().isEmpty() && queryPart.getFetchExpression() == null && queryPart.getOffsetExpression() == null) {
            final SqmQueryGroup<?> queryGroup = (SqmQueryGroup)queryPart;
            switch (queryGroup.getSetOperator()) {
                case UNION:
                case UNION_ALL: {
                    if (queryGroup.getQueryParts().size() == 2) {
                        final CteContainer oldCteContainer = this.cteContainer;
                        final CteContainer subCteContainer = this.visitCteContainer(selectStatement);
                        try {
                            final SqmQueryPart<?> firstPart = queryGroup.getQueryParts().get(0);
                            final SqmQueryPart<?> secondPart = queryGroup.getQueryParts().get(1);
                            final List<QueryPart> newQueryParts = new ArrayList<QueryPart>(2);
                            final QueryGroup queryPart2;
                            final QueryGroup group = queryPart2 = new QueryGroup(this.getProcessingStateStack().isEmpty(), queryGroup.getSetOperator(), newQueryParts);
                            final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
                            final Function<SqlExpressionResolver, DelegatingSqmAliasedNodeCollector> expressionResolverDecorator = DelegatingSqmAliasedNodeCollector::new;
                            final Stack<Clause> currentClauseStack = this.currentClauseStack;
                            Objects.requireNonNull(currentClauseStack);
                            final SqlAstQueryPartProcessingStateImpl processingState = new SqlAstQueryPartProcessingStateImpl(queryPart2, currentProcessingState, this, (Function<SqlExpressionResolver, SqlExpressionResolver>)expressionResolverDecorator, (Supplier<Clause>)currentClauseStack::getCurrent, this.deduplicateSelectionItems);
                            final DelegatingSqmAliasedNodeCollector collector = (DelegatingSqmAliasedNodeCollector)processingState.getSqlExpressionResolver();
                            this.sqmQueryPartStack.push(queryGroup);
                            this.pushProcessingState(processingState);
                            try {
                                newQueryParts.add(this.visitQueryPart(firstPart));
                                collector.setSqmAliasedNodeCollector((SqmAliasedNodeCollector)this.lastPoppedProcessingState.getSqlExpressionResolver());
                                final CteTable cteTable = new CteTable(cteName, sqmCteTable.resolveTableGroupProducer(cteName, newQueryParts.get(0).getFirstQuerySpec().getSelectClause().getSqlSelections(), this.lastPoppedFromClauseIndex));
                                final CteStatement cteStatement = new CteStatement(cteTable, new SelectStatement(subCteContainer, group, Collections.emptyList()), sqmCteStatement.getMaterialization(), sqmCteStatement.getSearchClauseKind(), this.visitSearchBySpecifications(cteTable, sqmCteStatement.getSearchBySpecifications()), this.createCteColumn(sqmCteStatement.getSearchAttributeName(), stringType), this.visitCycleColumns(cteTable, sqmCteStatement.getCycleAttributes()), this.createCteColumn(sqmCteStatement.getCycleMarkAttributeName(), cycleMarkType), this.createCteColumn(sqmCteStatement.getCyclePathAttributeName(), stringType), cycleLiteral, noCycleLiteral);
                                oldCteContainer.addCteStatement(cteStatement);
                                newQueryParts.add(this.visitQueryPart(secondPart));
                                return cteStatement;
                            }
                            finally {
                                this.popProcessingStateStack();
                                this.sqmQueryPartStack.pop();
                            }
                        }
                        finally {
                            this.cteContainer = oldCteContainer;
                        }
                        break;
                    }
                    break;
                }
            }
        }
        SelectStatement statement;
        if (selectStatement instanceof SqmSubQuery) {
            statement = this.visitSubQueryExpression((SqmSubQuery)selectStatement);
        }
        else {
            statement = this.visitSelectStatement((SqmSelectStatement)selectStatement);
        }
        final CteTable cteTable2 = new CteTable(cteName, sqmCteTable.resolveTableGroupProducer(cteName, statement.getQuerySpec().getSelectClause().getSqlSelections(), this.lastPoppedFromClauseIndex));
        final CteStatement cteStatement2 = new CteStatement(cteTable2, statement, sqmCteStatement.getMaterialization(), sqmCteStatement.getSearchClauseKind(), this.visitSearchBySpecifications(cteTable2, sqmCteStatement.getSearchBySpecifications()), this.createCteColumn(sqmCteStatement.getSearchAttributeName(), stringType), this.visitCycleColumns(cteTable2, sqmCteStatement.getCycleAttributes()), this.createCteColumn(sqmCteStatement.getCycleMarkAttributeName(), cycleMarkType), this.createCteColumn(sqmCteStatement.getCyclePathAttributeName(), stringType), cycleLiteral, noCycleLiteral);
        this.cteContainer.addCteStatement(cteStatement2);
        return cteStatement2;
    }
    
    private String getCteName(final SqmCteTable<?> sqmCteTable) {
        final String name = sqmCteTable.getName();
        if (this.cteNameMapping == null) {
            this.cteNameMapping = new HashMap<String, String>();
        }
        final String key = sqmCteTable.getCteName();
        final String generatedCteName = this.cteNameMapping.get(key);
        if (generatedCteName != null) {
            return generatedCteName;
        }
        final String cteName = (name != null) ? this.generateCteName(name) : this.generateCteName("cte" + this.cteNameMapping.size());
        this.cteNameMapping.put(key, cteName);
        return cteName;
    }
    
    private String generateCteName(final String baseName) {
        String name = baseName;
        final int maxTries = 5;
        for (int i = 0; i < maxTries; ++i) {
            if (!this.cteNameMapping.containsKey(name)) {
                return name;
            }
            name = baseName + "_" + i;
        }
        throw new InterpretationException(String.format("Couldn't generate CTE name for base name [%s] after %d tries", baseName, maxTries));
    }
    
    private Literal getLiteral(final SqmLiteral<?> value) {
        return (value == null) ? null : ((Literal)this.visitLiteral(value));
    }
    
    protected List<SearchClauseSpecification> visitSearchBySpecifications(final CteTable cteTable, final List<JpaSearchOrder> searchBySpecifications) {
        if (searchBySpecifications == null || searchBySpecifications.isEmpty()) {
            return null;
        }
        final int size = searchBySpecifications.size();
        final List<SearchClauseSpecification> searchClauseSpecifications = new ArrayList<SearchClauseSpecification>(size);
        for (int i = 0; i < size; ++i) {
            final JpaSearchOrder specification = searchBySpecifications.get(i);
            this.forEachCteColumn(cteTable, (SqmCteTableColumn)specification.getAttribute(), cteColumn -> searchClauseSpecifications.add(new SearchClauseSpecification(cteColumn, specification.getSortOrder(), specification.getNullPrecedence())));
        }
        return searchClauseSpecifications;
    }
    
    protected CteColumn createCteColumn(final String cteColumn, final JdbcMapping jdbcMapping) {
        if (cteColumn == null) {
            return null;
        }
        return new CteColumn(cteColumn, jdbcMapping);
    }
    
    protected void forEachCteColumn(final CteTable cteTable, final SqmCteTableColumn cteColumn, final Consumer<CteColumn> consumer) {
        final List<CteColumn> cteColumns = cteTable.getCteColumns();
        for (int size = cteColumns.size(), i = 0; i < size; ++i) {
            final CteColumn column = cteColumns.get(i);
            final String columnName = column.getColumnExpression();
            final String sqmName = cteColumn.getName();
            if (columnName.regionMatches(0, sqmName, 0, sqmName.length()) && (columnName.length() == sqmName.length() || columnName.charAt(sqmName.length()) == '_')) {
                consumer.accept(column);
            }
        }
    }
    
    protected List<CteColumn> visitCycleColumns(final CteTable cteTable, final List<JpaCteCriteriaAttribute> cycleColumns) {
        if (cycleColumns == null || cycleColumns.isEmpty()) {
            return null;
        }
        final int size = cycleColumns.size();
        final List<CteColumn> columns = new ArrayList<CteColumn>(size);
        for (int i = 0; i < size; ++i) {
            final SqmCteTableColumn cteColumn = cycleColumns.get(i);
            final List<CteColumn> obj = columns;
            Objects.requireNonNull((ArrayList)obj);
            this.forEachCteColumn(cteTable, cteColumn, (Consumer<CteColumn>)obj::add);
        }
        return columns;
    }
    
    @Override
    public CteContainer visitCteContainer(final SqmCteContainer consumer) {
        final Collection<SqmCteStatement<?>> sqmCteStatements = consumer.getCteStatements();
        this.cteContainer = new CteContainerImpl(this.cteContainer);
        if (!sqmCteStatements.isEmpty()) {
            this.currentClauseStack.push(Clause.WITH);
            for (final SqmCteStatement<?> sqmCteStatement : sqmCteStatements) {
                this.visitCteStatement(sqmCteStatement);
            }
            this.currentClauseStack.pop();
            this.lastPoppedFromClauseIndex = null;
            this.lastPoppedProcessingState = null;
        }
        return this.cteContainer;
    }
    
    @Override
    public QueryPart visitQueryPart(final SqmQueryPart<?> queryPart) {
        return (QueryPart)super.visitQueryPart(queryPart);
    }
    
    @Override
    public QueryGroup visitQueryGroup(final SqmQueryGroup<?> queryGroup) {
        final List<? extends SqmQueryPart<?>> queryParts = queryGroup.getQueryParts();
        final int size = queryParts.size();
        final List<QueryPart> newQueryParts = new ArrayList<QueryPart>(size);
        final QueryGroup group = new QueryGroup(this.getProcessingStateStack().isEmpty(), queryGroup.getSetOperator(), newQueryParts);
        final Map<NavigablePath, Map.Entry<Integer, List<SqlSelection>>> originalTrackedFetchSelectionsForGroup = this.trackedFetchSelectionsForGroup;
        if (queryGroup.getOrderByClause() != null && queryGroup.getOrderByClause().hasPositionalSortItem()) {
            this.trackSelectionsForGroup = true;
            Map<NavigablePath, Map.Entry<Integer, List<SqlSelection>>> trackedFetchSelectionsForGroup = null;
            for (final SqmSortSpecification sortSpecification : queryGroup.getOrderByClause().getSortSpecifications()) {
                if (sortSpecification.getExpression() instanceof SqmAliasedNodeRef) {
                    final SqmAliasedNodeRef nodeRef = (SqmAliasedNodeRef)sortSpecification.getExpression();
                    if (nodeRef.getNavigablePath() == null) {
                        continue;
                    }
                    if (trackedFetchSelectionsForGroup == null) {
                        trackedFetchSelectionsForGroup = new HashMap<NavigablePath, Map.Entry<Integer, List<SqlSelection>>>();
                    }
                    trackedFetchSelectionsForGroup.put(nodeRef.getNavigablePath(), new AbstractMap.SimpleEntry<Integer, List<SqlSelection>>(nodeRef.getPosition() - 1, new ArrayList<SqlSelection>()));
                }
            }
            this.trackedFetchSelectionsForGroup = ((trackedFetchSelectionsForGroup == null) ? Collections.emptyMap() : trackedFetchSelectionsForGroup);
        }
        final QueryGroup queryPart = group;
        final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
        final Function<SqlExpressionResolver, DelegatingSqmAliasedNodeCollector> expressionResolverDecorator = DelegatingSqmAliasedNodeCollector::new;
        final Stack<Clause> currentClauseStack = this.currentClauseStack;
        Objects.requireNonNull(currentClauseStack);
        final SqlAstQueryPartProcessingStateImpl processingState = new SqlAstQueryPartProcessingStateImpl(queryPart, currentProcessingState, this, (Function<SqlExpressionResolver, SqlExpressionResolver>)expressionResolverDecorator, (Supplier<Clause>)currentClauseStack::getCurrent, this.deduplicateSelectionItems);
        final DelegatingSqmAliasedNodeCollector collector = (DelegatingSqmAliasedNodeCollector)processingState.getSqlExpressionResolver();
        this.sqmQueryPartStack.push(queryGroup);
        this.pushProcessingState(processingState);
        FromClauseIndex firstQueryPartIndex = null;
        SqlAstProcessingState firstPoppedProcessingState = null;
        try {
            newQueryParts.add(this.visitQueryPart((SqmQueryPart<?>)queryParts.get(0)));
            firstQueryPartIndex = this.lastPoppedFromClauseIndex;
            firstPoppedProcessingState = this.lastPoppedProcessingState;
            collector.setSqmAliasedNodeCollector((SqmAliasedNodeCollector)this.lastPoppedProcessingState.getSqlExpressionResolver());
            this.visitOrderByOffsetAndFetch(queryGroup, group);
            this.trackSelectionsForGroup = false;
            this.trackedFetchSelectionsForGroup = originalTrackedFetchSelectionsForGroup;
            for (int i = 1; i < size; ++i) {
                newQueryParts.add(this.visitQueryPart((SqmQueryPart<?>)queryParts.get(i)));
            }
            return group;
        }
        finally {
            this.popProcessingStateStack();
            this.sqmQueryPartStack.pop();
            this.lastPoppedFromClauseIndex = firstQueryPartIndex;
            this.lastPoppedProcessingState = firstPoppedProcessingState;
        }
    }
    
    @Override
    public QuerySpec visitQuerySpec(final SqmQuerySpec<?> sqmQuerySpec) {
        final boolean topLevel = this.getProcessingStateStack().isEmpty();
        final QuerySpec sqlQuerySpec = new QuerySpec(topLevel, sqmQuerySpec.getFromClause().getNumberOfRoots());
        final SqmSelectClause selectClause = sqmQuerySpec.getSelectClause();
        final Predicate originalAdditionalRestrictions = this.additionalRestrictions;
        this.additionalRestrictions = null;
        final boolean oldInNestedContext = this.inNestedContext;
        this.inNestedContext = false;
        final boolean trackAliasedNodePositions = this.trackSelectionsForGroup || (sqmQuerySpec.getOrderByClause() != null && sqmQuerySpec.getOrderByClause().hasPositionalSortItem()) || sqmQuerySpec.hasPositionalGroupItem() || (this.statement.getQuerySource() == SqmQuerySource.CRITERIA && (sqmQuerySpec.getOrderByClause() != null || !sqmQuerySpec.getGroupByClauseExpressions().isEmpty()));
        SqlAstQueryPartProcessingStateImpl processingState;
        if (trackAliasedNodePositions) {
            final QuerySpec queryPart = sqlQuerySpec;
            final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
            final Function<Object, SqmAliasedNodePositionTracker> expressionResolverDecorator = r -> new SqmAliasedNodePositionTracker(r, selectClause.getSelections());
            final Stack<Clause> currentClauseStack = this.currentClauseStack;
            Objects.requireNonNull(currentClauseStack);
            processingState = new SqlAstQueryPartProcessingStateImpl(queryPart, currentProcessingState, this, (Function<SqlExpressionResolver, SqlExpressionResolver>)expressionResolverDecorator, (Supplier<Clause>)currentClauseStack::getCurrent, this.deduplicateSelectionItems);
        }
        else {
            final QuerySpec queryPart2 = sqlQuerySpec;
            final SqlAstProcessingState currentProcessingState2 = this.getCurrentProcessingState();
            final Stack<Clause> currentClauseStack2 = this.currentClauseStack;
            Objects.requireNonNull(currentClauseStack2);
            processingState = new SqlAstQueryPartProcessingStateImpl(queryPart2, currentProcessingState2, this, (Supplier<Clause>)currentClauseStack2::getCurrent, this.deduplicateSelectionItems);
        }
        final boolean originalDeduplicateSelectionItems = this.deduplicateSelectionItems;
        this.sqmQueryPartStack.push(sqmQuerySpec);
        this.deduplicateSelectionItems = false;
        this.pushProcessingState(processingState);
        this.queryTransformers.push(new ArrayList());
        try {
            this.visitFromClause(sqmQuerySpec.getFromClause());
            this.visitSelectClause(selectClause);
            final SqmWhereClause whereClause = sqmQuerySpec.getWhereClause();
            if (whereClause != null) {
                sqlQuerySpec.applyPredicate(this.visitWhereClause(whereClause.getPredicate()));
            }
            sqlQuerySpec.setGroupByClauseExpressions(this.visitGroupByClause(sqmQuerySpec.getGroupByClauseExpressions()));
            if (sqmQuerySpec.getHavingClausePredicate() != null) {
                sqlQuerySpec.setHavingClauseRestrictions(this.visitHavingClause(sqmQuerySpec.getHavingClausePredicate()));
            }
            this.visitOrderByOffsetAndFetch(sqmQuerySpec, sqlQuerySpec);
            if (topLevel && this.statement instanceof SqmSelectStatement && this.orderByFragments != null) {
                final Map.Entry<SqmFrom<?, ?>, Boolean> entry;
                this.orderByFragments.forEach(entry -> entry.getKey().apply(sqlQuerySpec, entry.getValue(), this));
                this.orderByFragments = null;
            }
            final Iterator<Map.Entry<SqmFrom<?, ?>, Boolean>> iterator = processingState.getFromRegistrations().entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<SqmFrom<?, ?>, Boolean> entry = iterator.next();
                if (entry.getValue() == Boolean.TRUE) {
                    this.downgradeTreatUses(this.getFromClauseIndex().getTableGroup(entry.getKey().getNavigablePath()));
                }
            }
            QuerySpec finalQuerySpec = sqlQuerySpec;
            for (final QueryTransformer transformer : this.queryTransformers.getCurrent()) {
                finalQuerySpec = transformer.transform(this.cteContainer, finalQuerySpec, this);
            }
            return finalQuerySpec;
        }
        finally {
            if (this.additionalRestrictions != null) {
                sqlQuerySpec.applyPredicate(this.additionalRestrictions);
            }
            this.additionalRestrictions = originalAdditionalRestrictions;
            this.inNestedContext = oldInNestedContext;
            this.popProcessingStateStack();
            this.queryTransformers.pop();
            this.sqmQueryPartStack.pop();
            this.deduplicateSelectionItems = originalDeduplicateSelectionItems;
        }
    }
    
    private void downgradeTreatUses(final TableGroup tableGroup) {
        final Map<String, EntityNameUse> entityNameUses = this.tableGroupEntityNameUses.get(tableGroup);
        if (entityNameUses != null) {
            for (final Map.Entry<String, EntityNameUse> entry : entityNameUses.entrySet()) {
                if (entry.getValue().getKind() == EntityNameUse.UseKind.TREAT) {
                    entry.setValue(EntityNameUse.EXPRESSION);
                }
            }
        }
    }
    
    protected void visitOrderByOffsetAndFetch(final SqmQueryPart<?> sqmQueryPart, final QueryPart sqlQueryPart) {
        if (sqmQueryPart.getOrderByClause() != null) {
            this.currentClauseStack.push(Clause.ORDER);
            this.inferrableTypeAccessStack.push(() -> null);
            try {
                for (final SqmSortSpecification sortSpecification : sqmQueryPart.getOrderByClause().getSortSpecifications()) {
                    final SortSpecification specification = this.visitSortSpecification(sortSpecification);
                    if (specification != null) {
                        sqlQueryPart.addSortSpecification(specification);
                    }
                }
            }
            finally {
                this.inferrableTypeAccessStack.pop();
                this.currentClauseStack.pop();
            }
        }
        if (!this.containsCollectionFetches || !this.currentClauseStack.isEmpty()) {
            this.inferrableTypeAccessStack.push(() -> this.getTypeConfiguration().getBasicTypeForJavaType(Integer.class));
            sqlQueryPart.setOffsetClauseExpression(this.visitOffsetExpression(sqmQueryPart.getOffsetExpression()));
            if (sqmQueryPart.getFetchClauseType() == FetchClauseType.PERCENT_ONLY || sqmQueryPart.getFetchClauseType() == FetchClauseType.PERCENT_WITH_TIES) {
                this.inferrableTypeAccessStack.pop();
                this.inferrableTypeAccessStack.push(() -> this.getTypeConfiguration().getBasicTypeForJavaType(Double.class));
            }
            sqlQueryPart.setFetchClauseExpression(this.visitFetchExpression(sqmQueryPart.getFetchExpression()), sqmQueryPart.getFetchClauseType());
            this.inferrableTypeAccessStack.pop();
        }
    }
    
    private TableGroup findTableGroupByPath(final NavigablePath navigablePath) {
        return this.getFromClauseAccess().getTableGroup(navigablePath);
    }
    
    @Override
    public SelectClause visitSelectClause(final SqmSelectClause selectClause) {
        this.currentClauseStack.push(Clause.SELECT);
        try {
            final SelectClause sqlSelectClause = this.currentQuerySpec().getSelectClause();
            if (selectClause == null) {
                final SqmFrom<?, ?> implicitSelection = this.determineImplicitSelection((SqmQuerySpec)this.getCurrentSqmQueryPart());
                this.visitSelection(0, new SqmSelection<Object>(implicitSelection, implicitSelection.nodeBuilder()));
            }
            else {
                final List<SqmSelection<?>> selections = selectClause.getSelections();
                for (int i = 0; i < selections.size(); ++i) {
                    this.visitSelection(i, selections.get(i));
                }
                sqlSelectClause.makeDistinct(selectClause.isDistinct());
            }
            return sqlSelectClause;
        }
        finally {
            this.currentClauseStack.pop();
        }
    }
    
    protected SqmFrom<?, ?> determineImplicitSelection(final SqmQuerySpec<?> querySpec) {
        return querySpec.getFromClause().getRoots().get(0);
    }
    
    @Override
    public Void visitSelection(final SqmSelection<?> sqmSelection) {
        return this.visitSelection(this.getCurrentSqmQueryPart().getFirstQuerySpec().getSelectClause().getSelections().indexOf(sqmSelection), sqmSelection);
    }
    
    public Void visitSelection(final int index, final SqmSelection<?> sqmSelection) {
        final boolean contributesToTopLevelSelectClause = this.currentClauseStack.depth() == 1 && this.currentClauseStack.getCurrent() == Clause.SELECT;
        final boolean inferTargetPath = this.statement instanceof SqmInsertSelectStatement && contributesToTopLevelSelectClause;
        if (inferTargetPath) {
            final SqmPath<?> path = (SqmPath<?>)((SqmInsertSelectStatement)this.statement).getInsertionTargetPaths().get(index);
            this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(path));
        }
        final SqmSelectableNode<?> selectionNode = sqmSelection.getSelectableNode();
        List<Map.Entry<String, DomainResultProducer<?>>> resultProducers;
        if (selectionNode instanceof SqmJpaCompoundSelection) {
            final SqmJpaCompoundSelection<?> selectableNode = (SqmJpaCompoundSelection)selectionNode;
            resultProducers = new ArrayList<Map.Entry<String, DomainResultProducer<?>>>(selectableNode.getSelectionItems().size());
            for (final SqmSelectableNode<?> selectionItem : selectableNode.getSelectionItems()) {
                if (selectionItem instanceof SqmPath) {
                    this.prepareForSelection((SqmPath)selectionItem);
                }
                resultProducers.add(new AbstractMap.SimpleEntry<String, DomainResultProducer<?>>(selectionItem.getAlias(), (DomainResultProducer<?>)selectionItem.accept(this)));
            }
        }
        else {
            if (selectionNode instanceof SqmPath) {
                this.prepareForSelection((SqmPath)selectionNode);
            }
            resultProducers = (List<Map.Entry<String, DomainResultProducer<?>>>)Collections.singletonList(new AbstractMap.SimpleEntry(sqmSelection.getAlias(), selectionNode.accept(this)));
        }
        final Stack<SqlAstProcessingState> processingStateStack = this.getProcessingStateStack();
        final boolean needsDomainResults = this.domainResults != null && contributesToTopLevelSelectClause;
        boolean collectDomainResults;
        if (processingStateStack.depth() == 1) {
            collectDomainResults = needsDomainResults;
        }
        else {
            final SqlAstProcessingState current = processingStateStack.getCurrent();
            collectDomainResults = (needsDomainResults && processingStateStack.findCurrentFirstWithParameter(current, BaseSqmToSqlAstConverter::stackMatchHelper) == null);
        }
        if (collectDomainResults) {
            resultProducers.forEach(entry -> {
                if (!(entry.getValue() instanceof DynamicInstantiation)) {
                    this.currentSqlSelectionCollector().next();
                }
                this.domainResults.add(entry.getValue().createDomainResult(entry.getKey(), this));
                return;
            });
        }
        else if (needsDomainResults) {
            resultProducers.forEach(entry -> {
                if (!(entry.getValue() instanceof DynamicInstantiation)) {
                    this.currentSqlSelectionCollector().next();
                }
                entry.getValue().createDomainResult(entry.getKey(), this);
                return;
            });
        }
        else {
            resultProducers.forEach(entry -> {
                if (!(entry.getValue() instanceof DynamicInstantiation)) {
                    this.currentSqlSelectionCollector().next();
                }
                entry.getValue().applySqlSelections(this);
                return;
            });
        }
        if (inferTargetPath) {
            this.inferrableTypeAccessStack.pop();
        }
        return null;
    }
    
    protected Expression resolveGroupOrOrderByExpression(final SqmExpression<?> groupByClauseExpression) {
        int sqmPosition;
        NavigablePath path;
        if (groupByClauseExpression instanceof SqmAliasedNodeRef) {
            final SqmAliasedNodeRef aliasedNodeRef = (SqmAliasedNodeRef)groupByClauseExpression;
            final int aliasedNodeOrdinal = aliasedNodeRef.getPosition();
            sqmPosition = aliasedNodeOrdinal - 1;
            path = aliasedNodeRef.getNavigablePath();
        }
        else if (this.statement.getQuerySource() == SqmQuerySource.CRITERIA && this.currentClauseStack.getCurrent() != Clause.OVER) {
            final SqmQuerySpec<?> querySpec = this.getCurrentSqmQueryPart().getFirstQuerySpec();
            sqmPosition = this.indexOfExpression(querySpec.getSelectClause().getSelections(), groupByClauseExpression);
            path = null;
        }
        else {
            sqmPosition = -1;
            path = null;
        }
        if (sqmPosition == -1) {
            return groupByClauseExpression.accept(this);
        }
        List<SqlSelection> selections;
        if (path == null) {
            selections = this.currentSqlSelectionCollector().getSelections(sqmPosition);
        }
        else {
            selections = (List)this.trackedFetchSelectionsForGroup.get(path).getValue();
        }
        assert selections != null : String.format(Locale.ROOT, "No SqlSelections for SQM position `%s`", sqmPosition);
        final List<Expression> expressions = new ArrayList<Expression>(selections.size());
        int i = 0;
    Label_0201:
        while (i < selections.size()) {
            final SqlSelection selection = selections.get(i);
            while (true) {
                for (int j = 0; j < i; ++j) {
                    if (selections.get(j) == selection) {
                        ++i;
                        continue Label_0201;
                    }
                }
                if (this.getCurrentSqmQueryPart() instanceof SqmQueryGroup) {
                    expressions.add(new SqlSelectionExpression(new SqlSelectionImpl(selection.getJdbcResultSetIndex(), selection.getValuesArrayPosition(), new QueryLiteral<Object>((Object)selection.getValuesArrayPosition(), this.basicType(Integer.class)), false)));
                    continue;
                }
                expressions.add(new SqlSelectionExpression(selection));
                continue;
            }
        }
        if (expressions.size() == 1) {
            return expressions.get(0);
        }
        return new SqlTuple(expressions, null);
    }
    
    private int indexOfExpression(final List<? extends SqmAliasedNode<?>> selections, final SqmExpression<?> node) {
        final int result = this.indexOfExpression(0, selections, node);
        if (result < 0) {
            return -1;
        }
        return result;
    }
    
    private int indexOfExpression(int offset, final List<? extends SqmAliasedNode<?>> selections, final SqmExpression<?> node) {
        for (int i = 0; i < selections.size(); ++i) {
            final SqmSelectableNode<?> selectableNode = ((SqmAliasedNode)selections.get(i)).getSelectableNode();
            if (selectableNode instanceof SqmDynamicInstantiation) {
                final int subResult = this.indexOfExpression(offset + i, ((SqmDynamicInstantiation)selectableNode).getArguments(), node);
                if (subResult >= 0) {
                    return subResult;
                }
                offset = -subResult - i;
            }
            else if (selectableNode instanceof SqmJpaCompoundSelection) {
                final List<SqmSelectableNode<?>> selectionItems = ((SqmJpaCompoundSelection)selectableNode).getSelectionItems();
                for (int j = 0; j < selectionItems.size(); ++j) {
                    if (selectionItems.get(j) == node) {
                        return offset + i + j;
                    }
                }
                offset += selectionItems.size();
            }
            else if (selectableNode == node) {
                return offset + i;
            }
        }
        return -(offset + selections.size());
    }
    
    @Override
    public List<Expression> visitGroupByClause(final List<SqmExpression<?>> groupByClauseExpressions) {
        if (!groupByClauseExpressions.isEmpty()) {
            this.currentClauseStack.push(Clause.GROUP);
            this.inferrableTypeAccessStack.push(() -> null);
            try {
                final List<Expression> expressions = new ArrayList<Expression>(groupByClauseExpressions.size());
                for (final SqmExpression<?> groupByClauseExpression : groupByClauseExpressions) {
                    expressions.add(this.resolveGroupOrOrderByExpression(groupByClauseExpression));
                }
                return expressions;
            }
            finally {
                this.inferrableTypeAccessStack.pop();
                this.currentClauseStack.pop();
            }
        }
        return Collections.emptyList();
    }
    
    @Override
    public Predicate visitWhereClause(final SqmWhereClause whereClause) {
        if (whereClause == null) {
            return null;
        }
        return this.visitWhereClause(whereClause.getPredicate());
    }
    
    private Predicate visitWhereClause(final SqmPredicate sqmPredicate) {
        this.currentClauseStack.push(Clause.WHERE);
        this.inferrableTypeAccessStack.push(() -> null);
        try {
            return SqlAstTreeHelper.combinePredicates((sqmPredicate != null) ? sqmPredicate.accept(this) : null, this.consumeConjunctTreatTypeRestrictions());
        }
        finally {
            this.inferrableTypeAccessStack.pop();
            this.currentClauseStack.pop();
        }
    }
    
    @Override
    public Predicate visitHavingClause(final SqmPredicate sqmPredicate) {
        this.currentClauseStack.push(Clause.HAVING);
        this.inferrableTypeAccessStack.push(() -> null);
        try {
            return SqlAstTreeHelper.combinePredicates((sqmPredicate != null) ? sqmPredicate.accept(this) : null, this.consumeConjunctTreatTypeRestrictions());
        }
        finally {
            this.inferrableTypeAccessStack.pop();
            this.currentClauseStack.pop();
        }
    }
    
    @Override
    public Void visitOrderByClause(final SqmOrderByClause orderByClause) {
        super.visitOrderByClause(orderByClause);
        return null;
    }
    
    @Override
    public SortSpecification visitSortSpecification(final SqmSortSpecification sortSpecification) {
        final Expression expression = this.resolveGroupOrOrderByExpression(sortSpecification.getSortExpression());
        if (expression == null) {
            return null;
        }
        return new SortSpecification(expression, sortSpecification.getSortDirection(), sortSpecification.getNullPrecedence(), sortSpecification.isIgnoreCase());
    }
    
    @Override
    public Expression visitOffsetExpression(final SqmExpression<?> expression) {
        if (expression == null) {
            return null;
        }
        this.currentClauseStack.push(Clause.OFFSET);
        try {
            return expression.accept(this);
        }
        finally {
            this.currentClauseStack.pop();
        }
    }
    
    @Override
    public Expression visitFetchExpression(final SqmExpression<?> expression) {
        if (expression == null) {
            return null;
        }
        this.currentClauseStack.push(Clause.FETCH);
        try {
            return expression.accept(this);
        }
        finally {
            this.currentClauseStack.pop();
        }
    }
    
    @Override
    public Void visitFromClause(final SqmFromClause sqmFromClause) {
        this.currentClauseStack.push(Clause.FROM);
        try {
            sqmFromClause.visitRoots(this::consumeFromClauseCorrelatedRoot);
            sqmFromClause.visitRoots(this::consumeFromClauseRoot);
        }
        finally {
            this.currentClauseStack.pop();
        }
        return null;
    }
    
    protected void consumeFromClauseCorrelatedRoot(final SqmRoot<?> sqmRoot) {
        BaseSqmToSqlAstConverter.log.tracef("Resolving SqmRoot [%s] to TableGroup", sqmRoot);
        final FromClauseIndex fromClauseIndex = this.getFromClauseIndex();
        if (fromClauseIndex.isResolved(sqmRoot)) {
            BaseSqmToSqlAstConverter.log.tracef("Already resolved SqmRoot [%s] to TableGroup", sqmRoot);
        }
        if (!sqmRoot.isCorrelated()) {
            return;
        }
        final QuerySpec currentQuerySpec = this.currentQuerySpec();
        final SessionFactoryImplementor sessionFactory = this.creationContext.getSessionFactory();
        if (!sqmRoot.containsOnlyInnerJoins()) {
            final EntityPersister entityDescriptor = this.resolveEntityPersister(sqmRoot.getModel());
            final TableGroup parentTableGroup = fromClauseIndex.findTableGroup(sqmRoot.getCorrelationParent().getNavigablePath());
            final TableGroup tableGroup = entityDescriptor.createRootTableGroup(true, sqmRoot.getNavigablePath(), sqmRoot.getExplicitAlias(), (SqlAliasBase)null, () -> predicate -> {}, (SqlAstCreationState)this);
            final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
            final NavigablePath navigablePath = sqmRoot.getNavigablePath().append(identifierMapping.getNavigableRole().getNavigableName());
            final int jdbcTypeCount = identifierMapping.getJdbcTypeCount();
            if (jdbcTypeCount == 1) {
                identifierMapping.forEachSelectable((index, selectable) -> {
                    final Predicate additionalRestrictions = this.additionalRestrictions;
                    new ComparisonPredicate(new ColumnReference(parentTableGroup.resolveTableReference(navigablePath, selectable.getContainingTableExpression()), selectable), ComparisonOperator.EQUAL, new ColumnReference(tableGroup.resolveTableReference(navigablePath, selectable.getContainingTableExpression()), selectable));
                    final ComparisonPredicate incomingRestriction;
                    this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(additionalRestrictions, incomingRestriction);
                    return;
                });
            }
            else {
                final List<Expression> lhs = new ArrayList<Expression>(jdbcTypeCount);
                final List<Expression> rhs = new ArrayList<Expression>(jdbcTypeCount);
                identifierMapping.forEachSelectable((index, selectable) -> {
                    lhs.add(new ColumnReference(parentTableGroup.resolveTableReference(navigablePath, selectable.getContainingTableExpression()), selectable));
                    rhs.add(new ColumnReference(tableGroup.resolveTableReference(navigablePath, selectable.getContainingTableExpression()), selectable));
                    return;
                });
                this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, new ComparisonPredicate(new SqlTuple(lhs, identifierMapping), ComparisonOperator.EQUAL, new SqlTuple(rhs, identifierMapping)));
            }
            BaseSqmToSqlAstConverter.log.tracef("Resolved SqmRoot [%s] to new TableGroup [%s]", sqmRoot, tableGroup);
            fromClauseIndex.register(sqmRoot, tableGroup);
            currentQuerySpec.getFromClause().addRoot(tableGroup);
            this.consumeJoins(sqmRoot, fromClauseIndex, tableGroup);
            return;
        }
        SqmFrom<?, ?> from;
        if (sqmRoot instanceof SqmCorrelatedRootJoin) {
            assert sqmRoot.getSqmJoins().size() == 1;
            assert sqmRoot.getSqmJoins().get(0).isCorrelated();
            from = sqmRoot.getSqmJoins().get(0);
        }
        else {
            from = sqmRoot;
        }
        final TableGroup parentTableGroup = fromClauseIndex.findTableGroup(from.getCorrelationParent().getNavigablePath());
        if (parentTableGroup == null) {
            throw new InterpretationException("Access to from node '" + from.getCorrelationParent() + "' is not possible in from-clause subqueries, unless the 'lateral' keyword is used for the subquery!");
        }
        final SqlAliasBase sqlAliasBase = this.sqlAliasBaseManager.createSqlAliasBase(parentTableGroup.getGroupAlias());
        TableGroup tableGroup;
        if (parentTableGroup instanceof PluralTableGroup) {
            final PluralTableGroup pluralTableGroup = (PluralTableGroup)parentTableGroup;
            final CorrelatedPluralTableGroup correlatedPluralTableGroup = new CorrelatedPluralTableGroup(parentTableGroup, sqlAliasBase, currentQuerySpec, predicate -> this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, predicate), sessionFactory);
            final TableGroup elementTableGroup = pluralTableGroup.getElementTableGroup();
            if (elementTableGroup != null) {
                final TableGroup correlatedElementTableGroup = new CorrelatedTableGroup(elementTableGroup, sqlAliasBase, currentQuerySpec, predicate -> this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, predicate), sessionFactory);
                final TableGroupJoin tableGroupJoin = new TableGroupJoin(elementTableGroup.getNavigablePath(), SqlAstJoinType.INNER, correlatedElementTableGroup);
                correlatedPluralTableGroup.registerElementTableGroup(tableGroupJoin);
            }
            final TableGroup indexTableGroup = pluralTableGroup.getIndexTableGroup();
            if (indexTableGroup != null) {
                final TableGroup correlatedIndexTableGroup = new CorrelatedTableGroup(indexTableGroup, sqlAliasBase, currentQuerySpec, predicate -> this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, predicate), sessionFactory);
                final TableGroupJoin tableGroupJoin2 = new TableGroupJoin(indexTableGroup.getNavigablePath(), SqlAstJoinType.INNER, correlatedIndexTableGroup);
                correlatedPluralTableGroup.registerIndexTableGroup(tableGroupJoin2);
            }
            tableGroup = correlatedPluralTableGroup;
        }
        else {
            tableGroup = new CorrelatedTableGroup(parentTableGroup, sqlAliasBase, currentQuerySpec, predicate -> this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, predicate), sessionFactory);
        }
        fromClauseIndex.register(from, tableGroup);
        this.registerPluralTableGroupParts(tableGroup);
        BaseSqmToSqlAstConverter.log.tracef("Resolved SqmRoot [%s] to correlated TableGroup [%s]", sqmRoot, tableGroup);
        this.consumeExplicitJoins(from, tableGroup);
    }
    
    @Override
    protected void consumeFromClauseRoot(final SqmRoot<?> sqmRoot) {
        BaseSqmToSqlAstConverter.log.tracef("Resolving SqmRoot [%s] to TableGroup", sqmRoot);
        final FromClauseIndex fromClauseIndex = this.getFromClauseIndex();
        if (fromClauseIndex.isResolved(sqmRoot)) {
            BaseSqmToSqlAstConverter.log.tracef("Already resolved SqmRoot [%s] to TableGroup", sqmRoot);
        }
        if (sqmRoot.isCorrelated()) {
            return;
        }
        final SqlAstQueryNodeProcessingState currentQueryNodeProcessingState = this.currentQueryNodeProcessingState();
        TableGroup tableGroup;
        if (sqmRoot instanceof SqmDerivedRoot) {
            final SqmDerivedRoot<?> derivedRoot = (SqmDerivedRoot)sqmRoot;
            this.fromClauseIndexStack.push(new FromClauseIndex(null));
            final SelectStatement statement = derivedRoot.getQueryPart().accept(this);
            this.fromClauseIndexStack.pop();
            final AnonymousTupleType<?> tupleType = (AnonymousTupleType)sqmRoot.getNodeType();
            final List<SqlSelection> sqlSelections = statement.getQueryPart().getFirstQuerySpec().getSelectClause().getSqlSelections();
            final AnonymousTupleTableGroupProducer tableGroupProducer = tupleType.resolveTableGroupProducer(derivedRoot.getExplicitAlias(), sqlSelections, this.lastPoppedFromClauseIndex);
            final List<String> columnNames = tupleType.determineColumnNames();
            final SqlAliasBase sqlAliasBase = this.getSqlAliasBaseGenerator().createSqlAliasBase((derivedRoot.getExplicitAlias() == null) ? "derived" : derivedRoot.getExplicitAlias());
            final String identifierVariable = sqlAliasBase.generateNewAlias();
            tableGroup = new QueryPartTableGroup(derivedRoot.getNavigablePath(), tableGroupProducer, statement, identifierVariable, columnNames, tableGroupProducer.getCompatibleTableExpressions(), false, true, this.creationContext.getSessionFactory());
        }
        else if (sqmRoot instanceof SqmCteRoot) {
            final SqmCteRoot<?> cteRoot = (SqmCteRoot)sqmRoot;
            tableGroup = this.createCteTableGroup(this.getCteName(cteRoot.getCte().getCteTable()), cteRoot.getNavigablePath(), cteRoot.getExplicitAlias(), true);
        }
        else {
            final EntityPersister entityDescriptor = this.resolveEntityPersister(sqmRoot.getModel());
            tableGroup = entityDescriptor.createRootTableGroup(true, sqmRoot.getNavigablePath(), sqmRoot.getExplicitAlias(), (SqlAliasBase)null, () -> predicate -> this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, predicate), (SqlAstCreationState)this);
            final EntityPersister entityPersister = entityDescriptor;
            final SqlAstQueryNodeProcessingState obj = currentQueryNodeProcessingState;
            Objects.requireNonNull(obj);
            entityPersister.applyBaseRestrictions(obj::applyPredicate, tableGroup, true, this.getLoadQueryInfluencers().getEnabledFilters(), false, null, this);
        }
        BaseSqmToSqlAstConverter.log.tracef("Resolved SqmRoot [%s] to new TableGroup [%s]", sqmRoot, tableGroup);
        this.registerSqmFromTableGroup(sqmRoot, tableGroup);
        currentQueryNodeProcessingState.getFromClause().addRoot(tableGroup);
        this.consumeJoins(sqmRoot, fromClauseIndex, tableGroup);
    }
    
    private void registerSqmFromTableGroup(final SqmFrom<?, ?> sqmFrom, final TableGroup tableGroup) {
        this.getFromClauseIndex().register(sqmFrom, tableGroup);
        for (final SqmFrom<?, ?> sqmTreat : sqmFrom.getSqmTreats()) {
            this.getFromClauseAccess().registerTableGroup(sqmTreat.getNavigablePath(), tableGroup);
        }
    }
    
    private TableGroup createCteTableGroup(final String cteName, final NavigablePath navigablePath, final String explicitAlias, final boolean canUseInnerJoins) {
        final SqlAliasBase sqlAliasBase = this.getSqlAliasBaseGenerator().createSqlAliasBase((explicitAlias == null) ? cteName : explicitAlias);
        final String identifierVariable = sqlAliasBase.generateNewAlias();
        final CteStatement cteStatement = this.cteContainer.getCteStatement(cteName);
        if (cteStatement == null) {
            throw new InterpretationException("Could not find CTE for name '" + cteName + "'!");
        }
        final QueryPart cteQueryPart = ((SelectStatement)cteStatement.getCteDefinition()).getQueryPart();
        if (cteQueryPart instanceof QueryGroup && Boolean.TRUE == this.processingStateStack.findCurrentFirstWithParameter(cteQueryPart, BaseSqmToSqlAstConverter::matchSqlAstWithQueryPart)) {
            cteStatement.setRecursive();
        }
        final AnonymousTupleTableGroupProducer tableGroupProducer = cteStatement.getCteTable().getTableGroupProducer();
        return new CteTableGroup(canUseInnerJoins, navigablePath, sqlAliasBase, tableGroupProducer, new NamedTableReference(cteName, identifierVariable), tableGroupProducer.getCompatibleTableExpressions());
    }
    
    private void consumeJoins(final SqmRoot<?> sqmRoot, final FromClauseIndex fromClauseIndex, final TableGroup tableGroup) {
        if (sqmRoot.getOrderedJoins() == null) {
            this.consumeExplicitJoins(sqmRoot, tableGroup);
        }
        else {
            if (BaseSqmToSqlAstConverter.log.isTraceEnabled()) {
                BaseSqmToSqlAstConverter.log.tracef("Visiting explicit joins for `%s`", sqmRoot.getNavigablePath());
            }
            TableGroup lastTableGroup = tableGroup;
            for (final SqmJoin<?, ?> join : sqmRoot.getOrderedJoins()) {
                TableGroup ownerTableGroup;
                if (join.getLhs() == null) {
                    ownerTableGroup = tableGroup;
                }
                else if (join.getLhs() instanceof SqmCorrelation) {
                    ownerTableGroup = fromClauseIndex.findTableGroup(((SqmCorrelation)join.getLhs()).getCorrelatedRoot().getNavigablePath());
                }
                else {
                    ownerTableGroup = fromClauseIndex.findTableGroup(join.getLhs().getNavigablePath());
                }
                assert ownerTableGroup != null;
                final TableGroup actualTableGroup = this.getActualTableGroup(ownerTableGroup, join);
                lastTableGroup = this.consumeExplicitJoin(join, lastTableGroup, actualTableGroup, false);
            }
        }
    }
    
    private EntityPersister resolveEntityPersister(final EntityDomainType<?> entityDomainType) {
        return this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityDomainType.getHibernateEntityName());
    }
    
    private void registerEntityNameProjectionUsage(final SqmPath<?> projectedPath, final TableGroup tableGroup) {
        if (projectedPath instanceof SqmTreatedPath) {
            final ManagedDomainType<?> treatedType = ((SqmTreatedPath)projectedPath).getTreatTarget();
            this.registerEntityNameUsage(tableGroup, EntityNameUse.TREAT, treatedType.getTypeName(), true);
            if (projectedPath instanceof SqmFrom) {
                ((SqlAstQueryPartProcessingState)this.getCurrentProcessingState()).registerFromUsage((SqmFrom<?, ?>)((SqmTreatedPath)projectedPath).getWrappedPath(), false);
            }
        }
        else if (projectedPath.getNodeType().getSqmPathType() instanceof EntityDomainType) {
            final ManagedDomainType<?> treatedType = (EntityDomainType)projectedPath.getNodeType().getSqmPathType();
            this.registerEntityNameUsage(tableGroup, EntityNameUse.PROJECTION, treatedType.getTypeName(), true);
            if (projectedPath instanceof SqmFrom) {
                ((SqlAstQueryPartProcessingState)this.getCurrentProcessingState()).registerFromUsage((SqmFrom)projectedPath, true);
            }
        }
    }
    
    private void registerPathAttributeEntityNameUsage(final SqmPath<?> sqmPath, final TableGroup tableGroup) {
        final SqmPath<?> parentPath = sqmPath.getLhs();
        final SqlAstProcessingState processingState = this.getCurrentProcessingState();
        if (processingState instanceof SqlAstQueryPartProcessingState) {
            if (parentPath instanceof SqmFrom) {
                ((SqlAstQueryPartProcessingState)processingState).registerFromUsage((SqmFrom)parentPath, true);
            }
            if (sqmPath instanceof SqmFrom) {
                ((SqlAstQueryPartProcessingState)processingState).registerFromUsage((SqmFrom)sqmPath, true);
            }
        }
        final SqmPathSource<?> resolvedModel;
        if (!(sqmPath instanceof SqmTreatedPath) && tableGroup.getModelPart().getPartMappingType() instanceof EntityMappingType && (resolvedModel = sqmPath.getResolvedModel()) instanceof PersistentAttribute) {
            final String attributeName = resolvedModel.getPathName();
            final EntityMappingType entityType = (EntityMappingType)tableGroup.getModelPart().getPartMappingType();
            EntityMappingType parentType;
            if (parentPath instanceof SqmTreatedPath) {
                final ManagedDomainType<?> treatTarget = ((SqmTreatedPath)parentPath).getTreatTarget();
                if (treatTarget.getPersistenceType() == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY) {
                    parentType = this.creationContext.getMappingMetamodel().getEntityDescriptor(treatTarget.getTypeName());
                    final ModelPart subPart = parentType.findSubPart(attributeName);
                    EntityNameUse entityNameUse;
                    if (subPart.asBasicValuedModelPart() != null) {
                        entityNameUse = EntityNameUse.OPTIONAL_TREAT;
                    }
                    else {
                        entityNameUse = EntityNameUse.BASE_TREAT;
                    }
                    this.registerEntityNameUsage(tableGroup, entityNameUse, treatTarget.getTypeName());
                }
                else {
                    parentType = entityType;
                }
            }
            else {
                parentType = entityType;
            }
            final AttributeMapping attributeMapping = parentType.findAttributeMapping(attributeName);
            if (attributeMapping == null) {
                if (attributeName.equals(parentType.getIdentifierMapping().getAttributeName())) {
                    if (parentType.getIdentifierMapping() instanceof EmbeddableValuedModelPart) {
                        this.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, parentType.getRootEntityDescriptor().getEntityName());
                    }
                    final EntityDiscriminatorMapping discriminator = parentType.getDiscriminatorMapping();
                    String entityName;
                    if (discriminator != null && discriminator.hasPhysicalColumn() && !parentType.getSubMappingTypes().isEmpty()) {
                        entityName = parentType.getRootEntityDescriptor().getEntityName();
                    }
                    else {
                        entityName = parentType.getEntityName();
                    }
                    this.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, entityName);
                }
                else {
                    for (final EntityMappingType subMappingType : parentType.getSubMappingTypes()) {
                        if (subMappingType.findDeclaredAttributeMapping(attributeName) != null) {
                            this.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, subMappingType.getEntityName());
                        }
                    }
                }
            }
            else {
                this.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, attributeMapping.findContainingEntityMapping().getEntityName());
            }
        }
    }
    
    @Override
    public boolean supportsEntityNameUsage() {
        return true;
    }
    
    @Override
    public void registerEntityNameUsage(final TableGroup tableGroup, final EntityNameUse entityNameUse, final String treatTargetTypeName) {
        this.registerEntityNameUsage(tableGroup, entityNameUse, treatTargetTypeName, entityNameUse.getKind() == EntityNameUse.UseKind.PROJECTION);
    }
    
    private void registerEntityNameUsage(final TableGroup tableGroup, final EntityNameUse entityNameUse, final String treatTargetTypeName, final boolean projection) {
        AbstractEntityPersister persister;
        if (tableGroup.getModelPart() instanceof EmbeddableValuedModelPart) {
            persister = null;
            final EmbeddableDomainType<?> embeddableDomainType = this.creationContext.getSessionFactory().getRuntimeMetamodels().getJpaMetamodel().embeddable(treatTargetTypeName);
            if (embeddableDomainType == null || !embeddableDomainType.isPolymorphic()) {
                return;
            }
        }
        else {
            persister = (AbstractEntityPersister)this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().findEntityDescriptor(treatTargetTypeName);
            if (persister == null || !persister.isPolymorphic()) {
                return;
            }
        }
        TableGroup actualTableGroup;
        EntityNameUse finalEntityNameUse;
        if (tableGroup instanceof CorrelatedTableGroup) {
            actualTableGroup = ((CorrelatedTableGroup)tableGroup).getCorrelatedTableGroup();
            finalEntityNameUse = ((entityNameUse == EntityNameUse.EXPRESSION) ? entityNameUse : EntityNameUse.PROJECTION);
        }
        else {
            if (tableGroup instanceof PluralTableGroup) {
                actualTableGroup = ((PluralTableGroup)tableGroup).getElementTableGroup();
            }
            else {
                actualTableGroup = tableGroup;
            }
            finalEntityNameUse = ((entityNameUse == EntityNameUse.EXPRESSION || entityNameUse == EntityNameUse.PROJECTION || this.contextAllowsTreatOrFilterEntityNameUse()) ? entityNameUse : EntityNameUse.EXPRESSION);
        }
        final Map<String, EntityNameUse> entityNameUses = this.tableGroupEntityNameUses.computeIfAbsent(actualTableGroup, tg -> new HashMap(1));
        entityNameUses.compute(treatTargetTypeName, (s, existingUse) -> finalEntityNameUse.stronger(existingUse));
        if (persister == null) {
            return;
        }
        final EntityNameUse.UseKind useKind = finalEntityNameUse.getKind();
        if (actualTableGroup.isInitialized() || (useKind == EntityNameUse.UseKind.TREAT && actualTableGroup.canUseInnerJoins() && !((EntityMappingType)actualTableGroup.getModelPart().getPartMappingType()).isTypeOrSuperType(persister))) {
            actualTableGroup.resolveTableReference(null, persister.getTableName());
        }
        if (projection) {
            EntityMappingType superMappingType = persister;
            while ((superMappingType = superMappingType.getSuperMappingType()) != null) {
                entityNameUses.putIfAbsent(superMappingType.getEntityName(), EntityNameUse.PROJECTION);
                actualTableGroup.resolveTableReference(null, ((AbstractEntityPersister)superMappingType.getEntityPersister()).getTableName());
            }
        }
        if (useKind == EntityNameUse.UseKind.TREAT) {
            for (final EntityMappingType subType : persister.getSubMappingTypes()) {
                entityNameUses.compute(subType.getEntityName(), (s, existingUse) -> finalEntityNameUse.stronger(existingUse));
            }
        }
        else if (useKind == EntityNameUse.UseKind.PROJECTION) {
            for (final EntityMappingType subType : persister.getSubMappingTypes()) {
                entityNameUses.compute(subType.getEntityName(), (s, existingUse) -> finalEntityNameUse.stronger(existingUse));
                actualTableGroup.resolveTableReference(null, subType.getEntityPersister().getMappedTableDetails().getTableName());
            }
        }
    }
    
    private boolean contextAllowsTreatOrFilterEntityNameUse() {
        final Clause currentClause = this.getCurrentClauseStack().getCurrent();
        switch (currentClause) {
            case SET:
            case FROM:
            case GROUP:
            case HAVING:
            case WHERE: {
                return !this.inNestedContext;
            }
            default: {
                return false;
            }
        }
    }
    
    protected void registerTypeUsage(final DiscriminatorSqmPath<?> path) {
        this.registerTypeUsage(this.getFromClauseAccess().getTableGroup(path.getNavigablePath().getParent()));
    }
    
    protected void registerTypeUsage(final TableGroup tableGroup) {
        final MappingType partMappingType = tableGroup.getModelPart().getPartMappingType();
        if (partMappingType instanceof EntityMappingType) {
            final EntityMappingType mappingType = (EntityMappingType)partMappingType;
            final AbstractEntityPersister persister = (AbstractEntityPersister)mappingType.getEntityPersister();
            if (persister.getDiscriminatorMapping().hasPhysicalColumn()) {
                return;
            }
            if (this.getCurrentClauseStack().getCurrent() != Clause.WHERE && this.getCurrentClauseStack().getCurrent() != Clause.HAVING) {
                this.registerEntityNameUsage(tableGroup, EntityNameUse.PROJECTION, persister.getEntityName(), true);
            }
            else {
                for (int subclassTableSpan = persister.getSubclassTableSpan(), i = 0; i < subclassTableSpan; ++i) {
                    tableGroup.resolveTableReference(null, persister.getSubclassTableName(i));
                }
            }
        }
    }
    
    protected void pruneTableGroupJoins() {
        for (final Map.Entry<TableGroup, Map<String, EntityNameUse>> entry : this.tableGroupEntityNameUses.entrySet()) {
            final TableGroup tableGroup = entry.getKey();
            if (tableGroup.isInitialized()) {
                final Map<String, EntityNameUse> entityNameUses = entry.getValue();
                final ModelPartContainer modelPart = tableGroup.getModelPart();
                MappingType partMappingType;
                if (modelPart instanceof PluralAttributeMapping) {
                    partMappingType = ((PluralAttributeMapping)modelPart).getElementDescriptor().getPartMappingType();
                }
                else {
                    partMappingType = modelPart.getPartMappingType();
                }
                if (!(partMappingType instanceof EntityPersister)) {
                    continue;
                }
                ((EntityPersister)partMappingType).pruneForSubclasses(tableGroup, entityNameUses);
            }
        }
    }
    
    protected void consumeExplicitJoins(final SqmFrom<?, ?> sqmFrom, final TableGroup lhsTableGroup) {
        if (BaseSqmToSqlAstConverter.log.isTraceEnabled()) {
            BaseSqmToSqlAstConverter.log.tracef("Visiting explicit joins for `%s`", sqmFrom.getNavigablePath());
        }
        sqmFrom.visitSqmJoins(sqmJoin -> {
            final TableGroup actualTableGroup2 = this.getActualTableGroup(lhsTableGroup, sqmJoin);
            this.registerPathAttributeEntityNameUsage(sqmJoin, actualTableGroup2);
            this.consumeExplicitJoin(sqmJoin, actualTableGroup2, actualTableGroup2, true);
            return;
        });
        final List<SqmFrom<?, ?>> sqmTreats = sqmFrom.getSqmTreats();
        if (!sqmTreats.isEmpty()) {
            final SqlAstQueryPartProcessingState queryPartProcessingState = (SqlAstQueryPartProcessingState)this.getCurrentProcessingState();
            queryPartProcessingState.registerTreatedFrom(sqmFrom);
            if (lhsTableGroup.hasRealJoins()) {
                queryPartProcessingState.registerFromUsage(sqmFrom, true);
            }
            for (final SqmFrom<?, ?> sqmTreat : sqmTreats) {
                final TableGroup actualTableGroup = this.getActualTableGroup(lhsTableGroup, sqmTreat);
                this.registerEntityNameUsage(actualTableGroup, EntityNameUse.BASE_TREAT, ((SqmTreatedPath)sqmTreat).getTreatTarget().getTypeName());
                this.consumeExplicitJoins(sqmTreat, actualTableGroup);
            }
        }
    }
    
    protected TableGroup consumeExplicitJoin(final SqmJoin<?, ?> sqmJoin, final TableGroup lhsTableGroup, final TableGroup ownerTableGroup, final boolean transitive) {
        if (sqmJoin instanceof SqmAttributeJoin) {
            return this.consumeAttributeJoin((SqmAttributeJoin)sqmJoin, lhsTableGroup, ownerTableGroup, transitive);
        }
        if (sqmJoin instanceof SqmCrossJoin) {
            return this.consumeCrossJoin((SqmCrossJoin)sqmJoin, lhsTableGroup, transitive);
        }
        if (sqmJoin instanceof SqmEntityJoin) {
            return this.consumeEntityJoin((SqmEntityJoin)sqmJoin, lhsTableGroup, transitive);
        }
        if (sqmJoin instanceof SqmDerivedJoin) {
            return this.consumeDerivedJoin((SqmDerivedJoin)sqmJoin, lhsTableGroup, transitive);
        }
        if (sqmJoin instanceof SqmCteJoin) {
            return this.consumeCteJoin((SqmCteJoin)sqmJoin, lhsTableGroup, transitive);
        }
        if (sqmJoin instanceof SqmPluralPartJoin) {
            return this.consumePluralPartJoin((SqmPluralPartJoin)sqmJoin, ownerTableGroup, transitive);
        }
        throw new InterpretationException("Could not resolve SqmJoin [" + sqmJoin.getNavigablePath() + "] to TableGroupJoin");
    }
    
    private TableGroup getActualTableGroup(final TableGroup lhsTableGroup, final SqmPath<?> path) {
        if (lhsTableGroup instanceof PluralTableGroup && !(path instanceof SqmPluralPartJoin) && CollectionPart.Nature.fromNameExact(path.getNavigablePath().getLocalName()) == null) {
            final TableGroup elementTableGroup = ((PluralTableGroup)lhsTableGroup).getElementTableGroup();
            if (elementTableGroup != null) {
                return elementTableGroup;
            }
        }
        return lhsTableGroup;
    }
    
    private TableGroup consumeAttributeJoin(final SqmAttributeJoin<?, ?> sqmJoin, final TableGroup lhsTableGroup, final TableGroup ownerTableGroup, final boolean transitive) {
        final SqmPathSource<?> pathSource = sqmJoin.getReferencedPathSource();
        final SqmJoinType sqmJoinType = sqmJoin.getSqmJoinType();
        final NavigablePath sqmJoinNavigablePath = sqmJoin.getNavigablePath();
        final ModelPart modelPart = ownerTableGroup.getModelPart().findSubPart(pathSource.getPathName(), SqmMappingModelHelper.resolveExplicitTreatTarget(sqmJoin, this));
        TableGroupJoin joinedTableGroupJoin;
        TableGroup joinedTableGroup;
        if (pathSource instanceof PluralPersistentAttribute) {
            assert modelPart instanceof PluralAttributeMapping;
            final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)modelPart;
            if (sqmJoin.isFetched()) {
                this.containsCollectionFetches = true;
            }
            joinedTableGroupJoin = pluralAttributeMapping.createTableGroupJoin(sqmJoinNavigablePath, ownerTableGroup, sqmJoin.getExplicitAlias(), null, sqmJoinType.getCorrespondingSqlJoinType(), sqmJoin.isFetched(), sqmJoin.getJoinPredicate() != null, this);
            joinedTableGroup = joinedTableGroupJoin.getJoinedGroup();
        }
        else {
            assert modelPart instanceof TableGroupJoinProducer;
            joinedTableGroupJoin = ((TableGroupJoinProducer)modelPart).createTableGroupJoin(sqmJoinNavigablePath, ownerTableGroup, sqmJoin.getExplicitAlias(), null, sqmJoinType.getCorrespondingSqlJoinType(), sqmJoin.isFetched(), sqmJoin.getJoinPredicate() != null, this);
            joinedTableGroup = joinedTableGroupJoin.getJoinedGroup();
            if (sqmJoin.getJoinPredicate() != null || (sqmJoinType != SqmJoinType.INNER && sqmJoinType != SqmJoinType.LEFT)) {
                joinedTableGroup.getPrimaryTableReference();
            }
        }
        lhsTableGroup.addTableGroupJoin(joinedTableGroupJoin);
        this.registerSqmFromTableGroup(sqmJoin, joinedTableGroup);
        this.registerPluralTableGroupParts(joinedTableGroup);
        if (sqmJoin.isFetched()) {
            this.registerEntityNameProjectionUsage(sqmJoin, this.getActualTableGroup(joinedTableGroup, sqmJoin));
        }
        this.registerPathAttributeEntityNameUsage(sqmJoin, ownerTableGroup);
        if (!sqmJoin.hasTreats() && sqmJoin.getNodeType().getSqmPathType() instanceof EntityDomainType) {
            final EntityDomainType<?> entityDomainType = (EntityDomainType)sqmJoin.getNodeType().getSqmPathType();
            final TableGroup elementTableGroup = (joinedTableGroup instanceof PluralTableGroup) ? ((PluralTableGroup)joinedTableGroup).getElementTableGroup() : joinedTableGroup;
            final EntityValuedModelPart entityModelPart = (EntityValuedModelPart)elementTableGroup.getModelPart();
            final EntityPersister entityDescriptor = entityModelPart.getEntityMappingType().getEntityPersister();
            if (entityDescriptor.getSuperMappingType() != null) {
                this.registerEntityNameUsage(elementTableGroup, EntityNameUse.TREAT, entityDomainType.getHibernateEntityName());
            }
        }
        TableGroupJoin joinForPredicate;
        if (sqmJoin.getJoinPredicate() != null) {
            if (sqmJoin.isFetched()) {
                QueryLogging.QUERY_MESSAGE_LOGGER.debugf("Join fetch [%s] is restricted", sqmJoinNavigablePath);
            }
            final SqmJoin<?, ?> oldJoin = this.currentlyProcessingJoin;
            this.currentlyProcessingJoin = sqmJoin;
            final Predicate predicate = this.visitNestedTopLevelPredicate(sqmJoin.getJoinPredicate());
            joinForPredicate = TableGroupJoinHelper.determineJoinForPredicateApply(joinedTableGroupJoin);
            if (joinForPredicate.getJoinedGroup().isInitialized()) {
                joinForPredicate.applyPredicate(predicate);
            }
            else {
                joinedTableGroupJoin.applyPredicate(predicate);
            }
            this.currentlyProcessingJoin = oldJoin;
        }
        else {
            joinForPredicate = TableGroupJoinHelper.determineJoinForPredicateApply(joinedTableGroupJoin);
        }
        if (sqmJoin.getLhs() instanceof SqmTreatedPath) {
            final SqmTreatedPath<?, ?> treatedPath = (SqmTreatedPath)sqmJoin.getLhs();
            final ManagedDomainType<?> treatTarget = treatedPath.getTreatTarget();
            if (treatTarget.getPersistenceType() == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY) {
                joinForPredicate.applyPredicate(this.createTreatTypeRestriction(treatedPath.getWrappedPath(), (EntityDomainType)treatTarget));
            }
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin, joinedTableGroup);
        }
        return joinedTableGroup;
    }
    
    private TableGroup consumeCrossJoin(final SqmCrossJoin<?> sqmJoin, final TableGroup lhsTableGroup, final boolean transitive) {
        final EntityPersister entityDescriptor = this.resolveEntityPersister(sqmJoin.getReferencedPathSource());
        final TableGroup tableGroup = entityDescriptor.createRootTableGroup(true, sqmJoin.getNavigablePath(), sqmJoin.getExplicitAlias(), (SqlAliasBase)null, () -> predicate -> this.additionalRestrictions = SqlAstTreeHelper.combinePredicates(this.additionalRestrictions, predicate), (SqlAstCreationState)this);
        final TableGroupJoin tableGroupJoin = new TableGroupJoin(sqmJoin.getNavigablePath(), SqlAstJoinType.CROSS, tableGroup);
        lhsTableGroup.addTableGroupJoin(tableGroupJoin);
        this.registerSqmFromTableGroup(sqmJoin, tableGroup);
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin, tableGroupJoin.getJoinedGroup());
        }
        return tableGroup;
    }
    
    private TableGroup consumeEntityJoin(final SqmEntityJoin<?> sqmJoin, final TableGroup lhsTableGroup, final boolean transitive) {
        final EntityPersister entityDescriptor = this.resolveEntityPersister(sqmJoin.getReferencedPathSource());
        final SqlAstJoinType correspondingSqlJoinType = sqmJoin.getSqmJoinType().getCorrespondingSqlJoinType();
        final TableGroup tableGroup = entityDescriptor.createRootTableGroup(correspondingSqlJoinType == SqlAstJoinType.INNER || correspondingSqlJoinType == SqlAstJoinType.CROSS, sqmJoin.getNavigablePath(), sqmJoin.getExplicitAlias(), (SqlAliasBase)null, () -> p -> {}, (SqlAstCreationState)this);
        this.registerSqmFromTableGroup(sqmJoin, tableGroup);
        if (entityDescriptor.isInherited() && !sqmJoin.hasTreats()) {
            this.registerEntityNameUsage(tableGroup, EntityNameUse.TREAT, entityDescriptor.getEntityName());
        }
        final TableGroupJoin tableGroupJoin = new TableGroupJoin(sqmJoin.getNavigablePath(), correspondingSqlJoinType, tableGroup, null);
        lhsTableGroup.addTableGroupJoin(tableGroupJoin);
        final EntityPersister entityPersister = entityDescriptor;
        final TableGroupJoin obj = tableGroupJoin;
        Objects.requireNonNull(obj);
        entityPersister.applyBaseRestrictions(obj::applyPredicate, tableGroup, true, this.getLoadQueryInfluencers().getEnabledFilters(), false, null, this);
        final SoftDeleteMapping softDeleteMapping = entityDescriptor.getSoftDeleteMapping();
        if (softDeleteMapping != null) {
            final Predicate softDeleteRestriction = SoftDeleteHelper.createNonSoftDeletedRestriction(tableGroup.resolveTableReference(softDeleteMapping.getTableName()), softDeleteMapping);
            tableGroupJoin.applyPredicate(softDeleteRestriction);
        }
        if (sqmJoin.getJoinPredicate() != null) {
            final SqmJoin<?, ?> oldJoin = this.currentlyProcessingJoin;
            this.currentlyProcessingJoin = sqmJoin;
            tableGroupJoin.applyPredicate(this.visitNestedTopLevelPredicate(sqmJoin.getJoinPredicate()));
            this.currentlyProcessingJoin = oldJoin;
        }
        else if (correspondingSqlJoinType != SqlAstJoinType.CROSS) {
            throw new SemanticException("Entity join did not specify a join condition [" + sqmJoin + "] (specify a join condition with 'on' or use 'cross join')");
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin, tableGroupJoin.getJoinedGroup());
        }
        return tableGroup;
    }
    
    private TableGroup consumeDerivedJoin(final SqmDerivedJoin<?> sqmJoin, final TableGroup parentTableGroup, final boolean transitive) {
        if (!sqmJoin.isLateral()) {
            this.fromClauseIndexStack.push(new FromClauseIndex(null));
        }
        final SelectStatement statement = sqmJoin.getQueryPart().accept(this);
        if (!sqmJoin.isLateral()) {
            this.fromClauseIndexStack.pop();
        }
        final AnonymousTupleType<?> tupleType = (AnonymousTupleType)sqmJoin.getNodeType();
        final List<SqlSelection> sqlSelections = statement.getQueryPart().getFirstQuerySpec().getSelectClause().getSqlSelections();
        final AnonymousTupleTableGroupProducer tableGroupProducer = tupleType.resolveTableGroupProducer(sqmJoin.getExplicitAlias(), sqlSelections, this.lastPoppedFromClauseIndex);
        final List<String> columnNames = tupleType.determineColumnNames();
        final SqlAliasBase sqlAliasBase = this.getSqlAliasBaseGenerator().createSqlAliasBase((sqmJoin.getExplicitAlias() == null) ? "derived" : sqmJoin.getExplicitAlias());
        final String identifierVariable = sqlAliasBase.generateNewAlias();
        final QueryPartTableGroup queryPartTableGroup = new QueryPartTableGroup(sqmJoin.getNavigablePath(), tableGroupProducer, statement, identifierVariable, columnNames, tableGroupProducer.getCompatibleTableExpressions(), sqmJoin.isLateral(), false, this.creationContext.getSessionFactory());
        this.getFromClauseIndex().register(sqmJoin, queryPartTableGroup);
        final TableGroupJoin tableGroupJoin = new TableGroupJoin(queryPartTableGroup.getNavigablePath(), sqmJoin.getSqmJoinType().getCorrespondingSqlJoinType(), queryPartTableGroup, null);
        parentTableGroup.addTableGroupJoin(tableGroupJoin);
        if (sqmJoin.getJoinPredicate() != null) {
            final SqmJoin<?, ?> oldJoin = this.currentlyProcessingJoin;
            this.currentlyProcessingJoin = sqmJoin;
            tableGroupJoin.applyPredicate(this.visitNestedTopLevelPredicate(sqmJoin.getJoinPredicate()));
            this.currentlyProcessingJoin = oldJoin;
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin, queryPartTableGroup);
        }
        return queryPartTableGroup;
    }
    
    private TableGroup consumeCteJoin(final SqmCteJoin<?> sqmJoin, final TableGroup parentTableGroup, final boolean transitive) {
        final SqlAstJoinType correspondingSqlJoinType = sqmJoin.getSqmJoinType().getCorrespondingSqlJoinType();
        final TableGroup tableGroup = this.createCteTableGroup(this.getCteName(sqmJoin.getCte().getCteTable()), sqmJoin.getNavigablePath(), sqmJoin.getExplicitAlias(), correspondingSqlJoinType == SqlAstJoinType.INNER || correspondingSqlJoinType == SqlAstJoinType.CROSS);
        this.getFromClauseIndex().register(sqmJoin, tableGroup);
        final TableGroupJoin tableGroupJoin = new TableGroupJoin(tableGroup.getNavigablePath(), correspondingSqlJoinType, tableGroup, null);
        parentTableGroup.addTableGroupJoin(tableGroupJoin);
        if (sqmJoin.getJoinPredicate() != null) {
            final SqmJoin<?, ?> oldJoin = this.currentlyProcessingJoin;
            this.currentlyProcessingJoin = sqmJoin;
            tableGroupJoin.applyPredicate(this.visitNestedTopLevelPredicate(sqmJoin.getJoinPredicate()));
            this.currentlyProcessingJoin = oldJoin;
        }
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin, tableGroup);
        }
        return tableGroup;
    }
    
    private TableGroup consumePluralPartJoin(final SqmPluralPartJoin<?, ?> sqmJoin, final TableGroup lhsTableGroup, final boolean transitive) {
        final PluralTableGroup pluralTableGroup = (PluralTableGroup)lhsTableGroup;
        final TableGroup tableGroup = this.getPluralPartTableGroup(pluralTableGroup, sqmJoin.getReferencedPathSource());
        this.getFromClauseIndex().register(sqmJoin, tableGroup);
        assert sqmJoin.getJoinPredicate() == null;
        if (transitive) {
            this.consumeExplicitJoins(sqmJoin, tableGroup);
        }
        return tableGroup;
    }
    
    private TableGroup getPluralPartTableGroup(final PluralTableGroup pluralTableGroup, final SqmPathSource<?> pathSource) {
        final CollectionPart.Nature nature = CollectionPart.Nature.fromNameExact(pathSource.getPathName());
        if (nature != null) {
            switch (nature) {
                case INDEX: {
                    return pluralTableGroup.getIndexTableGroup();
                }
                case ELEMENT: {
                    return pluralTableGroup.getElementTableGroup();
                }
            }
        }
        throw new UnsupportedOperationException("Unsupported plural part join nature: " + nature);
    }
    
    private <X> X prepareReusablePath(final SqmPath<?> sqmPath, final Supplier<X> supplier) {
        return this.prepareReusablePath(sqmPath, this.fromClauseIndexStack.getCurrent(), supplier, false);
    }
    
    private <X> X prepareReusablePath(final SqmPath<?> sqmPath, final FromClauseIndex fromClauseIndex, final Supplier<X> supplier, final boolean allowLeftJoins) {
        final Consumer<TableGroup> implicitJoinChecker = tg -> {};
        this.prepareReusablePath(fromClauseIndex, sqmPath, implicitJoinChecker);
        if (sqmPath instanceof SqmEntityValuedSimplePath || sqmPath instanceof SqmEmbeddedValuedSimplePath || sqmPath instanceof SqmAnyValuedSimplePath) {
            final TableGroup existingTableGroup = fromClauseIndex.findTableGroupForGetOrCreate(sqmPath.getNavigablePath(), allowLeftJoins);
            if (existingTableGroup == null) {
                final TableGroup createdTableGroup = this.createTableGroup(this.getActualTableGroup(fromClauseIndex.getTableGroup(sqmPath.getLhs().getNavigablePath()), sqmPath), sqmPath, allowLeftJoins);
                if (createdTableGroup != null && sqmPath instanceof SqmTreatedPath) {
                    fromClauseIndex.register(sqmPath, createdTableGroup);
                }
            }
        }
        return supplier.get();
    }
    
    private TableGroup prepareReusablePath(final FromClauseIndex fromClauseIndex, final JpaPath<?> path, final Consumer<TableGroup> implicitJoinChecker) {
        final SqmPath<?> sqmPath = (SqmPath)path;
        SqmPath<?> parentPath;
        boolean treated;
        if (sqmPath instanceof SqmTreatedPath) {
            parentPath = ((SqmTreatedPath)sqmPath).getWrappedPath();
            treated = true;
        }
        else {
            parentPath = sqmPath.getLhs();
            treated = false;
        }
        if (parentPath == null) {
            if (sqmPath instanceof SqmFunctionPath) {
                final SqmFunctionPath<?> functionPath = (SqmFunctionPath)sqmPath;
                if (functionPath.getReferencedPathSource() instanceof CompositeSqmPathSource) {
                    return (TableGroup)this.visitFunctionPath(functionPath);
                }
            }
            return null;
        }
        final TableGroup parentTableGroup = this.getActualTableGroup(fromClauseIndex.findTableGroupForGetOrCreate(parentPath.getNavigablePath()), sqmPath);
        if (parentTableGroup != null) {
            if (treated) {
                fromClauseIndex.register(sqmPath, parentTableGroup);
            }
            this.upgradeToInnerJoinIfNeeded(parentTableGroup, sqmPath, parentPath, fromClauseIndex);
            this.registerPathAttributeEntityNameUsage(sqmPath, parentTableGroup);
            return parentTableGroup;
        }
        final TableGroup createdParentTableGroup = this.prepareReusablePath(fromClauseIndex, parentPath, implicitJoinChecker);
        if (createdParentTableGroup == null) {
            throw new SqlTreeCreationException("Could not locate TableGroup - " + parentPath.getNavigablePath());
        }
        TableGroup newTableGroup;
        if (parentPath instanceof SqmTreatedPath) {
            fromClauseIndex.register(parentPath, createdParentTableGroup);
            newTableGroup = createdParentTableGroup;
        }
        else if (createdParentTableGroup instanceof PluralTableGroup) {
            final CollectionPart.Nature nature = CollectionPart.Nature.fromName(parentPath.getNavigablePath().getLocalName());
            assert nature != null;
            newTableGroup = ((PluralTableGroup)createdParentTableGroup).getTableGroup(nature);
        }
        else {
            newTableGroup = this.getActualTableGroup(this.createTableGroup(createdParentTableGroup, parentPath, false), sqmPath);
        }
        if (newTableGroup != null) {
            implicitJoinChecker.accept(newTableGroup);
            this.registerPathAttributeEntityNameUsage(sqmPath, newTableGroup);
            if (treated) {
                fromClauseIndex.register(sqmPath, newTableGroup);
            }
        }
        return newTableGroup;
    }
    
    private void upgradeToInnerJoinIfNeeded(final TableGroup parentTableGroup, final SqmPath<?> sqmPath, final SqmPath<?> parentPath, final FromClauseIndex fromClauseIndex) {
        if (this.getCurrentClauseStack().getCurrent() != Clause.SELECT && parentPath instanceof SqmSimplePath && CollectionPart.Nature.fromName(parentPath.getNavigablePath().getLocalName()) == null && parentPath.getParentPath() != null && parentTableGroup.getModelPart() instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)parentTableGroup.getModelPart();
            final String partName = sqmPath.getResolvedModel().getPathName();
            final ModelPart pathPart;
            if (!toOneAttributeMapping.isFkOptimizationAllowed() || !((pathPart = toOneAttributeMapping.findSubPart(partName)) instanceof ValuedModelPart) || !toOneAttributeMapping.getForeignKeyDescriptor().isKeyPart((ValuedModelPart)pathPart)) {
                final NavigablePath parentParentPath = parentPath.getParentPath().getNavigablePath();
                final TableGroup parentParentTableGroup = fromClauseIndex.findTableGroup(parentParentPath);
                final TableGroupJoin tableGroupJoin = parentParentTableGroup.findTableGroupJoin(parentTableGroup);
                if (tableGroupJoin != null) {
                    tableGroupJoin.setJoinType(SqlAstJoinType.INNER);
                }
            }
        }
    }
    
    private void prepareForSelection(final SqmPath<?> selectionPath) {
        SqmPath<?> path;
        if (selectionPath instanceof AbstractSqmSpecificPluralPartPath) {
            path = selectionPath.getLhs().getLhs();
        }
        else {
            path = selectionPath;
        }
        final FromClauseIndex fromClauseIndex = this.getFromClauseIndex();
        final TableGroup tableGroup = fromClauseIndex.findTableGroupForGetOrCreate(path.getNavigablePath());
        if (tableGroup == null) {
            this.prepareReusablePath(path, () -> null);
            if (path.getLhs() != null && !(path instanceof SqmEntityValuedSimplePath) && !(path instanceof SqmEmbeddedValuedSimplePath) && !(path instanceof SqmAnyValuedSimplePath) && !(path instanceof SqmTreatedPath)) {
                final TableGroup createdTableGroup = this.createTableGroup(this.getActualTableGroup(fromClauseIndex.getTableGroup(path.getLhs().getNavigablePath()), path), path, false);
                if (createdTableGroup != null) {
                    this.registerEntityNameProjectionUsage(path, createdTableGroup);
                }
            }
            else {
                this.registerEntityNameProjectionUsage(path, fromClauseIndex.findTableGroup(path.getNavigablePath()));
            }
        }
        else {
            this.registerEntityNameProjectionUsage(path, tableGroup);
            if (path instanceof SqmSimplePath && CollectionPart.Nature.fromName(path.getNavigablePath().getLocalName()) == null) {
                fromClauseIndex.findTableGroup(path.getNavigablePath().getParent()).findTableGroupJoin(tableGroup).setJoinType(SqlAstJoinType.INNER);
            }
        }
    }
    
    private TableGroup createTableGroup(final TableGroup parentTableGroup, final SqmPath<?> joinedPath, final boolean allowLeftJoins) {
        final SqmPath<?> lhsPath = joinedPath.getLhs();
        final FromClauseIndex fromClauseIndex = this.getFromClauseIndex();
        final ModelPart subPart = parentTableGroup.getModelPart().findSubPart(joinedPath.getReferencedPathSource().getPathName(), (lhsPath instanceof SqmTreatedPath && ((SqmTreatedPath)lhsPath).getTreatTarget().getPersistenceType() == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY) ? this.resolveEntityPersister((EntityDomainType)((SqmTreatedPath)lhsPath).getTreatTarget()) : null);
        TableGroup tableGroup;
        if (subPart instanceof TableGroupJoinProducer) {
            final TableGroupJoinProducer joinProducer = (TableGroupJoinProducer)subPart;
            if (fromClauseIndex.findTableGroupOnCurrentFromClause(parentTableGroup.getNavigablePath()) == null && !this.isRecursiveCte(parentTableGroup)) {
                final SqlAstQueryNodeProcessingState queryNodeProcessingState = this.currentQueryNodeProcessingState();
                final TableGroupJoinProducer tableGroupJoinProducer = joinProducer;
                final NavigablePath navigablePath = joinedPath.getNavigablePath();
                final String s = null;
                final SqlAliasBase sqlAliasBase = null;
                final SqlAstJoinType sqlAstJoinType2 = null;
                final boolean b = false;
                final SqlAstQueryNodeProcessingState obj = queryNodeProcessingState;
                Objects.requireNonNull(obj);
                tableGroup = tableGroupJoinProducer.createRootTableGroupJoin(navigablePath, parentTableGroup, s, sqlAliasBase, sqlAstJoinType2, b, obj::applyPredicate, this);
                queryNodeProcessingState.getFromClause().addRoot(tableGroup);
            }
            else {
                TableGroupJoin compatibleLeftJoin;
                SqlAstJoinType sqlAstJoinType;
                if (this.isMappedByOrNotFoundToOne(joinProducer)) {
                    compatibleLeftJoin = parentTableGroup.findCompatibleJoin(joinProducer, SqlAstJoinType.LEFT);
                    sqlAstJoinType = SqlAstJoinType.LEFT;
                }
                else {
                    compatibleLeftJoin = null;
                    sqlAstJoinType = null;
                }
                final TableGroup compatibleTableGroup = (compatibleLeftJoin != null) ? compatibleLeftJoin.getJoinedGroup() : parentTableGroup.findCompatibleJoinedGroup(joinProducer, SqlAstJoinType.INNER);
                if (compatibleTableGroup == null) {
                    final TableGroupJoin tableGroupJoin = joinProducer.createTableGroupJoin(joinedPath.getNavigablePath(), parentTableGroup, null, null, allowLeftJoins ? sqlAstJoinType : null, false, false, this);
                    final boolean nested = this.currentlyProcessingJoin != null;
                    if (nested) {
                        parentTableGroup.addNestedTableGroupJoin(tableGroupJoin);
                    }
                    else {
                        parentTableGroup.addTableGroupJoin(tableGroupJoin);
                    }
                    tableGroup = tableGroupJoin.getJoinedGroup();
                }
                else {
                    tableGroup = compatibleTableGroup;
                    fromClauseIndex.registerTableGroup(tableGroup.getNavigablePath(), tableGroup);
                    if (compatibleLeftJoin != null && !allowLeftJoins) {
                        compatibleLeftJoin.setJoinType(SqlAstJoinType.INNER);
                    }
                }
            }
            fromClauseIndex.register(joinedPath, tableGroup);
            this.registerPluralTableGroupParts(joinedPath.getNavigablePath(), tableGroup);
        }
        else {
            tableGroup = null;
        }
        return tableGroup;
    }
    
    private boolean isMappedByOrNotFoundToOne(final TableGroupJoinProducer joinProducer) {
        if (joinProducer instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping toOne = (ToOneAttributeMapping)joinProducer;
            return toOne.hasNotFoundAction() || (toOne.getReferencedPropertyName() != null && toOne.getSideNature() == ForeignKeyDescriptor.Nature.TARGET);
        }
        return false;
    }
    
    private boolean isRecursiveCte(final TableGroup tableGroup) {
        if (tableGroup instanceof CteTableGroup) {
            final CteTableGroup cteTableGroup = (CteTableGroup)tableGroup;
            return this.cteContainer.getCteStatement(cteTableGroup.getPrimaryTableReference().getTableId()).isRecursive();
        }
        return false;
    }
    
    private void registerPluralTableGroupParts(final TableGroup tableGroup) {
        this.registerPluralTableGroupParts(null, tableGroup);
    }
    
    private void registerPluralTableGroupParts(final NavigablePath navigablePath, final TableGroup tableGroup) {
        if (tableGroup instanceof PluralTableGroup) {
            final PluralTableGroup pluralTableGroup = (PluralTableGroup)tableGroup;
            if (pluralTableGroup.getElementTableGroup() != null) {
                this.getFromClauseAccess().registerTableGroup((navigablePath == null || navigablePath == tableGroup.getNavigablePath()) ? pluralTableGroup.getElementTableGroup().getNavigablePath() : navigablePath.append(CollectionPart.Nature.ELEMENT.getName()), pluralTableGroup.getElementTableGroup());
            }
            if (pluralTableGroup.getIndexTableGroup() != null) {
                this.getFromClauseAccess().registerTableGroup((navigablePath == null || navigablePath == tableGroup.getNavigablePath()) ? pluralTableGroup.getIndexTableGroup().getNavigablePath() : navigablePath.append(CollectionPart.Nature.INDEX.getName()), pluralTableGroup.getIndexTableGroup());
            }
        }
    }
    
    @Nullable
    @Override
    public SqlAstJoinType getCurrentlyProcessingJoinType() {
        return (this.currentlyProcessingJoin == null) ? null : this.currentlyProcessingJoin.getSqmJoinType().getCorrespondingSqlJoinType();
    }
    
    @Override
    public Expression visitRootPath(final SqmRoot<?> sqmRoot) {
        final TableGroup resolved = this.getFromClauseAccess().findTableGroup(sqmRoot.getNavigablePath());
        if (resolved != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmRoot [%s] resolved to existing TableGroup [%s]", sqmRoot, resolved);
            return this.visitTableGroup(resolved, sqmRoot);
        }
        throw new InterpretationException("SqmRoot not yet resolved to TableGroup");
    }
    
    @Override
    public Object visitRootDerived(final SqmDerivedRoot<?> sqmRoot) {
        final TableGroup resolved = this.getFromClauseAccess().findTableGroup(sqmRoot.getNavigablePath());
        if (resolved != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmDerivedRoot [%s] resolved to existing TableGroup [%s]", sqmRoot, resolved);
            return this.visitTableGroup(resolved, sqmRoot);
        }
        throw new InterpretationException("SqmDerivedRoot not yet resolved to TableGroup");
    }
    
    @Override
    public Object visitRootCte(final SqmCteRoot<?> sqmRoot) {
        final TableGroup resolved = this.getFromClauseAccess().findTableGroup(sqmRoot.getNavigablePath());
        if (resolved != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmCteRoot [%s] resolved to existing TableGroup [%s]", sqmRoot, resolved);
            return this.visitTableGroup(resolved, sqmRoot);
        }
        throw new InterpretationException("SqmCteRoot not yet resolved to TableGroup");
    }
    
    @Override
    public Expression visitQualifiedAttributeJoin(final SqmAttributeJoin<?, ?> sqmJoin) {
        final TableGroup existing = this.getFromClauseAccess().findTableGroup(sqmJoin.getNavigablePath());
        if (existing != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmAttributeJoin [%s] resolved to existing TableGroup [%s]", sqmJoin, existing);
            return this.visitTableGroup(existing, sqmJoin);
        }
        throw new InterpretationException("SqmAttributeJoin not yet resolved to TableGroup");
    }
    
    @Override
    public Expression visitQualifiedDerivedJoin(final SqmDerivedJoin<?> sqmJoin) {
        final TableGroup existing = this.getFromClauseAccess().findTableGroup(sqmJoin.getNavigablePath());
        if (existing != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmDerivedJoin [%s] resolved to existing TableGroup [%s]", sqmJoin, existing);
            return this.visitTableGroup(existing, sqmJoin);
        }
        throw new InterpretationException("SqmDerivedJoin not yet resolved to TableGroup");
    }
    
    @Override
    public Object visitQualifiedCteJoin(final SqmCteJoin<?> sqmJoin) {
        final TableGroup existing = this.getFromClauseAccess().findTableGroup(sqmJoin.getNavigablePath());
        if (existing != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmCteJoin [%s] resolved to existing TableGroup [%s]", sqmJoin, existing);
            return this.visitTableGroup(existing, sqmJoin);
        }
        throw new InterpretationException("SqmCteJoin not yet resolved to TableGroup");
    }
    
    @Override
    public Expression visitCrossJoin(final SqmCrossJoin<?> sqmJoin) {
        final TableGroup existing = this.getFromClauseAccess().findTableGroup(sqmJoin.getNavigablePath());
        if (existing != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmCrossJoin [%s] resolved to existing TableGroup [%s]", sqmJoin, existing);
            return this.visitTableGroup(existing, sqmJoin);
        }
        throw new InterpretationException("SqmCrossJoin not yet resolved to TableGroup");
    }
    
    @Override
    public Object visitPluralPartJoin(final SqmPluralPartJoin<?, ?> sqmJoin) {
        final TableGroup existing = this.getFromClauseAccess().findTableGroup(sqmJoin.getNavigablePath());
        if (existing != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmPluralPartJoin [%s] resolved to existing TableGroup [%s]", sqmJoin, existing);
            return this.visitTableGroup(existing, sqmJoin);
        }
        throw new InterpretationException("SqmPluralPartJoin not yet resolved to TableGroup");
    }
    
    @Override
    public Expression visitQualifiedEntityJoin(final SqmEntityJoin<?> sqmJoin) {
        final TableGroup existing = this.getFromClauseAccess().findTableGroup(sqmJoin.getNavigablePath());
        if (existing != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmEntityJoin [%s] resolved to existing TableGroup [%s]", sqmJoin, existing);
            return this.visitTableGroup(existing, sqmJoin);
        }
        throw new InterpretationException("SqmEntityJoin not yet resolved to TableGroup");
    }
    
    private Expression visitTableGroup(final TableGroup tableGroup, final SqmPath<?> path) {
        final ModelPartContainer tableGroupModelPart = tableGroup.getModelPart();
        ModelPart actualModelPart;
        NavigablePath navigablePath;
        if (tableGroupModelPart instanceof PluralAttributeMapping) {
            actualModelPart = ((PluralAttributeMapping)tableGroupModelPart).getElementDescriptor();
            navigablePath = tableGroup.getNavigablePath().append(actualModelPart.getPartName());
        }
        else {
            actualModelPart = tableGroupModelPart;
            navigablePath = tableGroup.getNavigablePath();
        }
        Expression result;
        if (actualModelPart instanceof EntityValuedModelPart) {
            final EntityValuedModelPart entityValuedModelPart = (EntityValuedModelPart)actualModelPart;
            final EntityValuedModelPart inferredEntityMapping = (EntityValuedModelPart)this.getInferredValueMapping();
            ModelPart resultModelPart;
            EntityValuedModelPart interpretationModelPart;
            TableGroup tableGroupToUse;
            if (inferredEntityMapping == null) {
                if (entityValuedModelPart instanceof EntityAssociationMapping && SqmUtil.isFkOptimizationAllowed(path, (EntityAssociationMapping)entityValuedModelPart)) {
                    final EntityAssociationMapping associationMapping = (EntityAssociationMapping)entityValuedModelPart;
                    final ModelPart targetPart = associationMapping.getForeignKeyDescriptor().getPart(associationMapping.getSideNature());
                    if (entityValuedModelPart.getPartMappingType() == associationMapping.getPartMappingType()) {
                        resultModelPart = targetPart;
                    }
                    else {
                        resultModelPart = entityValuedModelPart.findSubPart(targetPart.getPartName(), null);
                    }
                }
                else if (entityValuedModelPart instanceof AnonymousTupleEntityValuedModelPart) {
                    resultModelPart = ((AnonymousTupleEntityValuedModelPart)entityValuedModelPart).getForeignKeyPart();
                }
                else {
                    resultModelPart = entityValuedModelPart.getEntityMappingType().getIdentifierMapping();
                }
                interpretationModelPart = entityValuedModelPart;
                tableGroupToUse = null;
            }
            else if (inferredEntityMapping instanceof ToOneAttributeMapping) {
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)inferredEntityMapping;
                final ModelPart targetPart = toOneAttributeMapping.getForeignKeyDescriptor().getPart(toOneAttributeMapping.getSideNature().inverse());
                if (entityValuedModelPart.getPartMappingType() == toOneAttributeMapping.getPartMappingType()) {
                    resultModelPart = targetPart;
                }
                else {
                    resultModelPart = entityValuedModelPart.findSubPart(targetPart.getPartName(), null);
                }
                interpretationModelPart = toOneAttributeMapping;
                tableGroupToUse = null;
            }
            else if (inferredEntityMapping instanceof EntityCollectionPart) {
                final EntityCollectionPart collectionPart = (EntityCollectionPart)inferredEntityMapping;
                if (tableGroup.getModelPart() instanceof CollectionPart) {
                    tableGroupToUse = this.findTableGroup(tableGroup.getNavigablePath().getParent());
                }
                else {
                    tableGroupToUse = tableGroup;
                }
                if (collectionPart.getCardinality() == EntityCollectionPart.Cardinality.ONE_TO_MANY) {
                    resultModelPart = collectionPart.getAssociatedEntityMappingType().getIdentifierMapping();
                }
                else {
                    assert collectionPart.getCardinality() == EntityCollectionPart.Cardinality.MANY_TO_MANY;
                    final ManyToManyCollectionPart manyToManyPart = (ManyToManyCollectionPart)collectionPart;
                    if (entityValuedModelPart == collectionPart) {
                        resultModelPart = manyToManyPart.getForeignKeyDescriptor().getKeyPart();
                    }
                    else if (entityValuedModelPart instanceof EntityAssociationMapping) {
                        final EntityAssociationMapping tableGroupAssociation = (EntityAssociationMapping)entityValuedModelPart;
                        final ModelPart pathTargetPart = tableGroupAssociation.getForeignKeyDescriptor().getPart(tableGroupAssociation.getSideNature().inverse());
                        final ModelPart inferredTargetPart = manyToManyPart.getForeignKeyDescriptor().getPart(ForeignKeyDescriptor.Nature.TARGET);
                        if (pathTargetPart == inferredTargetPart || tableGroupAssociation.isReferenceToPrimaryKey()) {
                            resultModelPart = tableGroupAssociation.getForeignKeyDescriptor().getKeyPart();
                        }
                        else {
                            resultModelPart = collectionPart.getAssociatedEntityMappingType().getIdentifierMapping();
                        }
                    }
                    else if (entityValuedModelPart instanceof AnonymousTupleEntityValuedModelPart) {
                        resultModelPart = ((AnonymousTupleEntityValuedModelPart)entityValuedModelPart).getForeignKeyPart();
                    }
                    else {
                        assert entityValuedModelPart instanceof EntityMappingType;
                        if (collectionPart.getCardinality() == EntityCollectionPart.Cardinality.ONE_TO_MANY) {
                            resultModelPart = collectionPart.getAssociatedEntityMappingType().getIdentifierMapping();
                        }
                        else {
                            resultModelPart = manyToManyPart.getForeignKeyDescriptor().getPart(manyToManyPart.getSideNature().inverse());
                        }
                    }
                }
                interpretationModelPart = inferredEntityMapping;
            }
            else if (entityValuedModelPart instanceof AnonymousTupleEntityValuedModelPart) {
                resultModelPart = ((AnonymousTupleEntityValuedModelPart)entityValuedModelPart).getForeignKeyPart();
                interpretationModelPart = inferredEntityMapping;
                tableGroupToUse = null;
            }
            else {
                assert inferredEntityMapping instanceof EntityMappingType;
                resultModelPart = ((EntityMappingType)inferredEntityMapping).getIdentifierMapping();
                interpretationModelPart = inferredEntityMapping;
                tableGroupToUse = null;
            }
            EntityMappingType treatedMapping;
            if (path instanceof SqmTreatedPath && ((SqmTreatedPath)path).getTreatTarget().getPersistenceType() == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY) {
                final ManagedDomainType<?> treatTarget = ((SqmTreatedPath)path).getTreatTarget();
                treatedMapping = this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().findEntityDescriptor(treatTarget.getTypeName());
            }
            else {
                treatedMapping = interpretationModelPart.getEntityMappingType();
            }
            result = EntityValuedPathInterpretation.from(navigablePath, (tableGroupToUse == null) ? tableGroup : tableGroupToUse, resultModelPart, interpretationModelPart, treatedMapping, this);
        }
        else if (actualModelPart instanceof EmbeddableValuedModelPart) {
            final EmbeddableValuedModelPart mapping = (EmbeddableValuedModelPart)actualModelPart;
            result = new EmbeddableValuedPathInterpretation<Object>(mapping.toSqlExpression(this.findTableGroup(navigablePath.getParent()), this.currentClauseStack.getCurrent(), this, this.getSqlAstCreationState()), navigablePath, mapping, tableGroup);
        }
        else {
            final BasicValuedModelPart mapping2 = actualModelPart.asBasicValuedModelPart();
            if (mapping2 != null) {
                final TableReference tableReference = tableGroup.resolveTableReference(navigablePath.append(actualModelPart.getPartName()), mapping2, mapping2.getContainingTableExpression());
                final Expression expression = this.getSqlExpressionResolver().resolveSqlExpression(tableReference, mapping2);
                ColumnReference columnReference;
                if (expression instanceof ColumnReference) {
                    columnReference = (ColumnReference)expression;
                }
                else {
                    if (!(expression instanceof SqlSelectionExpression)) {
                        throw new UnsupportedOperationException("Unsupported basic-valued path expression : " + expression);
                    }
                    final Expression selectedExpression = ((SqlSelectionExpression)expression).getSelection().getExpression();
                    assert selectedExpression instanceof ColumnReference;
                    columnReference = (ColumnReference)selectedExpression;
                }
                result = new BasicValuedPathInterpretation<Object>(columnReference, navigablePath, mapping2, tableGroup);
            }
            else {
                if (actualModelPart instanceof AnonymousTupleTableGroupProducer) {
                    throw new SemanticException("The derived SqmFrom" + ((AnonymousTupleType)path.getReferencedPathSource()).getComponentNames() + " can not be used in a context where the expression needs to be expanded to identifying parts, because a derived model part does not have identifying parts. Replace uses of the root with paths instead e.g. `derivedRoot.get(\"alias1\")` or `derivedRoot.alias1`");
                }
                throw new SemanticException("The SqmFrom node [" + path + "] can not be used in a context where the expression needs to be expanded to identifying parts, because the model part [" + actualModelPart + "] does not have identifying parts.");
            }
        }
        return this.withTreatRestriction(result, path);
    }
    
    @Override
    public Expression visitBasicValuedPath(final SqmBasicValuedSimplePath<?> sqmPath) {
        Expression result;
        final BasicValuedPathInterpretation<?> path = (BasicValuedPathInterpretation<?>)(result = this.prepareReusablePath(sqmPath, () -> BasicValuedPathInterpretation.from((SqmBasicValuedSimplePath<Object>)sqmPath, this, this.jpaQueryComplianceEnabled)));
        if (TypeConfiguration.isDuration(sqmPath.getNodeType())) {
            final Expression scaledExpression = this.applyScale(this.toSqlExpression(path));
            if (this.adjustedTimestamp != null) {
                if (this.appliedByUnit != null) {
                    throw new IllegalStateException();
                }
                result = this.timestampadd().expression((ReturnableType)this.adjustedTimestampType, new DurationUnit(TemporalUnit.SECOND, this.basicType(Long.class)), scaledExpression, this.adjustedTimestamp);
            }
            else if (this.appliedByUnit != null) {
                final JdbcMappingContainer durationType = scaledExpression.getExpressionType();
                Duration duration;
                if (durationType.getSingleJdbcMapping().getJdbcType().isInterval()) {
                    duration = new Duration(this.extractEpoch(scaledExpression), TemporalUnit.SECOND, (BasicValuedMapping)durationType);
                }
                else {
                    duration = new Duration(scaledExpression, TemporalUnit.NANOSECOND, (BasicValuedMapping)durationType);
                }
                final TemporalUnit appliedUnit = this.appliedByUnit.getUnit().getUnit();
                final BasicValuedMapping scalarType = (BasicValuedMapping)this.appliedByUnit.getNodeType();
                result = new Conversion(duration, appliedUnit, scalarType);
            }
            else {
                result = scaledExpression;
            }
        }
        return this.withTreatRestriction(result, sqmPath);
    }
    
    private Expression extractEpoch(final Expression intervalExpression) {
        final BasicType<Integer> intType = this.getTypeConfiguration().getBasicTypeForJavaType(Integer.class);
        final PatternRenderer patternRenderer = new PatternRenderer(this.creationContext.getSessionFactory().getJdbcServices().getDialect().extractPattern(TemporalUnit.EPOCH));
        return new SelfRenderingFunctionSqlAstExpression("extract", (sqlAppender, sqlAstArguments, returnType, walker) -> patternRenderer.render(sqlAppender, sqlAstArguments, walker), Arrays.asList(new ExtractUnit(TemporalUnit.EPOCH, intType), intervalExpression), intType, intType);
    }
    
    @Override
    public Expression visitEmbeddableValuedPath(final SqmEmbeddedValuedSimplePath<?> sqmPath) {
        return this.withTreatRestriction(this.prepareReusablePath(sqmPath, () -> EmbeddableValuedPathInterpretation.from((SqmEmbeddedValuedSimplePath<Object>)sqmPath, this, this.jpaQueryComplianceEnabled)), sqmPath);
    }
    
    @Override
    public Expression visitAnyValuedValuedPath(final SqmAnyValuedSimplePath<?> sqmPath) {
        return this.withTreatRestriction(this.prepareReusablePath(sqmPath, () -> DiscriminatedAssociationPathInterpretation.from((SqmAnyValuedSimplePath<Object>)sqmPath, this)), sqmPath);
    }
    
    @Override
    public Expression visitNonAggregatedCompositeValuedPath(final NonAggregatedCompositeSimplePath<?> sqmPath) {
        return this.withTreatRestriction(this.prepareReusablePath(sqmPath, () -> NonAggregatedCompositeValuedPathInterpretation.from((NonAggregatedCompositeSimplePath<Object>)sqmPath, this, this)), sqmPath);
    }
    
    @Override
    public Expression visitEntityValuedPath(final SqmEntityValuedSimplePath<?> sqmPath) {
        return this.withTreatRestriction(this.prepareReusablePath(sqmPath, () -> EntityValuedPathInterpretation.from((SqmEntityValuedSimplePath<Object>)sqmPath, this.getInferredValueMapping(), this)), sqmPath);
    }
    
    @Override
    public Expression visitAnyDiscriminatorTypeExpression(final AnyDiscriminatorSqmPath<?> sqmPath) {
        return this.withTreatRestriction(this.prepareReusablePath(sqmPath, () -> AnyDiscriminatorPathInterpretation.from(sqmPath, this)), sqmPath);
    }
    
    @Override
    public Expression visitPluralValuedPath(final SqmPluralValuedSimplePath<?> sqmPath) {
        return this.withTreatRestriction(this.prepareReusablePath(sqmPath, () -> PluralValuedSimplePathInterpretation.from(sqmPath, this)), sqmPath);
    }
    
    @Override
    public Object visitFkExpression(final SqmFkExpression<?> fkExpression) {
        final SqmPath<?> lhs = fkExpression.getToOnePath().getLhs();
        this.prepareReusablePath(lhs, () -> null);
        final TableGroup tableGroup = this.getFromClauseIndex().findTableGroup(lhs.getNavigablePath());
        final ModelPart subPart = tableGroup.getModelPart().findSubPart(fkExpression.getToOnePath().getModel().getPathName(), null);
        assert subPart instanceof ToOneAttributeMapping;
        final ToOneAttributeMapping toOneMapping = (ToOneAttributeMapping)subPart;
        final ForeignKeyDescriptor fkDescriptor = toOneMapping.getForeignKeyDescriptor();
        final TableReference tableReference = tableGroup.resolveTableReference(toOneMapping.getContainingTableExpression());
        final ModelPart fkKeyPart = fkDescriptor.getPart(toOneMapping.getSideNature());
        final BasicValuedModelPart basicFkPart = fkKeyPart.asBasicValuedModelPart();
        if (basicFkPart != null) {
            return this.getSqlExpressionResolver().resolveSqlExpression(tableReference, basicFkPart);
        }
        assert fkKeyPart instanceof EmbeddableValuedModelPart;
        final EmbeddableValuedModelPart compositeFkPart = (EmbeddableValuedModelPart)fkKeyPart;
        final int count = compositeFkPart.getJdbcTypeCount();
        final ArrayList<Expression> tupleElements = new ArrayList<Expression>(count);
        for (int i = 0; i < count; ++i) {
            tupleElements.add(this.getSqlExpressionResolver().resolveSqlExpression(tableReference, compositeFkPart.getSelectable(i)));
        }
        return new SqlTuple(tupleElements, compositeFkPart);
    }
    
    @Override
    public Object visitDiscriminatorPath(final DiscriminatorSqmPath<?> sqmPath) {
        return this.prepareReusablePath(sqmPath, () -> {
            this.registerTypeUsage(sqmPath);
            return DiscriminatorPathInterpretation.from(sqmPath, this);
        });
    }
    
    protected Expression createMinOrMaxIndexOrElement(final AbstractSqmSpecificPluralPartPath<?> pluralPartPath, final boolean index, final String functionName) {
        if (this.creationContext.getSessionFactory().getJdbcServices().getDialect().supportsLateral()) {
            return this.createLateralJoinExpression(pluralPartPath, index, functionName);
        }
        return this.createCorrelatedAggregateSubQuery(pluralPartPath, index, functionName);
    }
    
    @Override
    public Expression visitElementAggregateFunction(final SqmElementAggregateFunction<?> path) {
        return this.createMinOrMaxIndexOrElement(path, false, path.getFunctionName());
    }
    
    @Override
    public Expression visitIndexAggregateFunction(final SqmIndexAggregateFunction<?> path) {
        return this.createMinOrMaxIndexOrElement(path, true, path.getFunctionName());
    }
    
    @Override
    public Expression visitFunctionPath(final SqmFunctionPath<?> functionPath) {
        final NavigablePath navigablePath = functionPath.getNavigablePath();
        TableGroup tableGroup = this.getFromClauseAccess().findTableGroup(navigablePath);
        if (tableGroup == null) {
            final Expression functionExpression = functionPath.getFunction().accept(this);
            final JdbcType jdbcType = functionExpression.getExpressionType().getSingleJdbcMapping().getJdbcType();
            if (!(jdbcType instanceof AggregateJdbcType)) {
                return functionExpression;
            }
            tableGroup = new EmbeddableFunctionTableGroup(navigablePath, ((AggregateJdbcType)jdbcType).getEmbeddableMappingType(), functionExpression);
            this.getFromClauseAccess().registerTableGroup(navigablePath, tableGroup);
        }
        return tableGroup;
    }
    
    @Override
    public Expression visitCorrelation(final SqmCorrelation<?, ?> correlation) {
        final TableGroup resolved = this.getFromClauseAccess().findTableGroup(correlation.getNavigablePath());
        if (resolved != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmCorrelation [%s] resolved to existing TableGroup [%s]", correlation, resolved);
            return this.visitTableGroup(resolved, correlation);
        }
        throw new InterpretationException("SqmCorrelation not yet resolved to TableGroup");
    }
    
    @Override
    public Expression visitTreatedPath(final SqmTreatedPath<?, ?> sqmTreatedPath) {
        this.prepareReusablePath(sqmTreatedPath, () -> null);
        final TableGroup resolved = this.getFromClauseAccess().findTableGroup(sqmTreatedPath.getNavigablePath());
        if (resolved != null) {
            BaseSqmToSqlAstConverter.log.tracef("SqmTreatedPath [%s] resolved to existing TableGroup [%s]", sqmTreatedPath, resolved);
            return this.visitTableGroup(resolved, sqmTreatedPath);
        }
        throw new InterpretationException("SqmTreatedPath not yet resolved to TableGroup");
    }
    
    @Override
    public Expression visitPluralAttributeSizeFunction(final SqmCollectionSize function) {
        final SqmPath<?> pluralPath = function.getPluralPath();
        this.prepareReusablePath(pluralPath, () -> null);
        final TableGroup parentTableGroup = this.getFromClauseAccess().getTableGroup(pluralPath.getNavigablePath().getParent());
        assert parentTableGroup != null;
        final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)parentTableGroup.getModelPart().findSubPart(pluralPath.getNavigablePath().getLocalName(), null);
        assert pluralAttributeMapping != null;
        final QuerySpec queryPart;
        final QuerySpec subQuerySpec = queryPart = new QuerySpec(false);
        final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
        final Stack<Clause> currentClauseStack = this.currentClauseStack;
        Objects.requireNonNull(currentClauseStack);
        this.pushProcessingState(new SqlAstQueryPartProcessingStateImpl(queryPart, currentProcessingState, this, (Supplier<Clause>)currentClauseStack::getCurrent, false));
        try {
            final TableGroup tableGroup = pluralAttributeMapping.createRootTableGroup(true, pluralPath.getNavigablePath(), null, null, () -> {
                Objects.requireNonNull(subQuerySpec);
                return subQuerySpec::applyPredicate;
            }, this);
            final PluralAttributeMapping pluralAttributeMapping2 = pluralAttributeMapping;
            final QuerySpec obj = subQuerySpec;
            Objects.requireNonNull(obj);
            pluralAttributeMapping2.applyBaseRestrictions(obj::applyPredicate, tableGroup, true, this.getLoadQueryInfluencers().getEnabledFilters(), false, null, this);
            this.getFromClauseAccess().registerTableGroup(pluralPath.getNavigablePath(), tableGroup);
            this.registerPluralTableGroupParts(tableGroup);
            subQuerySpec.getFromClause().addRoot(tableGroup);
            final AbstractSqmSelfRenderingFunctionDescriptor functionDescriptor = this.resolveFunction("count");
            final BasicType<Integer> integerType = this.creationContext.getMappingMetamodel().getTypeConfiguration().getBasicTypeForJavaType(Integer.class);
            final Expression expression = new SelfRenderingAggregateFunctionSqlAstExpression(functionDescriptor.getName(), functionDescriptor, Collections.singletonList(Star.INSTANCE), null, integerType, integerType);
            subQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(expression));
            subQuerySpec.applyPredicate(pluralAttributeMapping.getKeyDescriptor().generateJoinPredicate(parentTableGroup, tableGroup, this));
        }
        finally {
            this.popProcessingStateStack();
        }
        return new SelectStatement(subQuerySpec);
    }
    
    @Override
    public Object visitIndexedPluralAccessPath(final SqmIndexedCollectionAccessPath<?> path) {
        return path.getLhs().accept(this);
    }
    
    @Override
    public Object visitMapEntryFunction(final SqmMapEntryReference<?, ?> entryRef) {
        final SqmPath<?> mapPath = entryRef.getMapPath();
        this.prepareReusablePath(mapPath, () -> null);
        final NavigablePath mapNavigablePath = mapPath.getNavigablePath();
        final TableGroup tableGroup = this.getFromClauseAccess().resolveTableGroup(mapNavigablePath, navigablePath -> {
            final TableGroup parentTableGroup = this.getFromClauseAccess().getTableGroup(mapNavigablePath.getParent());
            final PluralAttributeMapping mapAttribute = (PluralAttributeMapping)parentTableGroup.getModelPart().findSubPart(mapNavigablePath.getLocalName(), null);
            final TableGroupJoin tableGroupJoin = mapAttribute.createTableGroupJoin(mapNavigablePath, parentTableGroup, null, null, SqlAstJoinType.INNER, false, false, this);
            parentTableGroup.addTableGroupJoin(tableGroupJoin);
            return tableGroupJoin.getJoinedGroup();
        });
        final PluralAttributeMapping mapDescriptor = (PluralAttributeMapping)tableGroup.getModelPart();
        final CollectionPart indexDescriptor = mapDescriptor.getIndexDescriptor();
        final NavigablePath indexNavigablePath = mapNavigablePath.append(indexDescriptor.getPartName());
        final DomainResult<Object> indexResult = indexDescriptor.createDomainResult(indexNavigablePath, tableGroup, null, this);
        this.registerProjectionUsageFromDescriptor(tableGroup, indexDescriptor);
        final CollectionPart valueDescriptor = mapDescriptor.getElementDescriptor();
        final NavigablePath valueNavigablePath = mapNavigablePath.append(valueDescriptor.getPartName());
        final DomainResult<Object> valueResult = valueDescriptor.createDomainResult(valueNavigablePath, tableGroup, null, this);
        this.registerProjectionUsageFromDescriptor(tableGroup, valueDescriptor);
        return new DomainResultProducer<Map.Entry<Object, Object>>() {
            @Override
            public DomainResult<Map.Entry<Object, Object>> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
                final JavaType<Map.Entry<Object, Object>> mapEntryDescriptor = BaseSqmToSqlAstConverter.this.getTypeConfiguration().getJavaTypeRegistry().resolveDescriptor(Map.Entry.class);
                return new SqmMapEntryResult<Object, Object, Map.Entry<Object, Object>>(indexResult, valueResult, resultVariable, mapEntryDescriptor);
            }
            
            @Override
            public void applySqlSelections(final DomainResultCreationState creationState) {
                throw new UnsupportedOperationException();
            }
        };
    }
    
    private void registerProjectionUsageFromDescriptor(final TableGroup tableGroup, final CollectionPart descriptor) {
        if (descriptor instanceof EntityCollectionPart) {
            final EntityCollectionPart entityCollectionPart = (EntityCollectionPart)descriptor;
            final EntityMappingType entityMappingType = entityCollectionPart.getEntityMappingType();
            this.registerEntityNameUsage(tableGroup, EntityNameUse.PROJECTION, entityMappingType.getEntityName(), true);
        }
    }
    
    protected Expression createCorrelatedAggregateSubQuery(final AbstractSqmSpecificPluralPartPath<?> pluralPartPath, final boolean index, final String function) {
        this.prepareReusablePath(pluralPartPath.getLhs(), () -> null);
        final FromClauseAccess parentFromClauseAccess = this.getFromClauseAccess();
        final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)this.determineValueMapping(pluralPartPath.getPluralDomainPath());
        final QuerySpec queryPart;
        final QuerySpec subQuerySpec = queryPart = new QuerySpec(false);
        final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
        final Stack<Clause> currentClauseStack = this.currentClauseStack;
        Objects.requireNonNull(currentClauseStack);
        this.pushProcessingState(new SqlAstQueryPartProcessingStateImpl(queryPart, currentProcessingState, this, (Supplier<Clause>)currentClauseStack::getCurrent, false));
        try {
            final TableGroup tableGroup = pluralAttributeMapping.createRootTableGroup(true, pluralPartPath.getNavigablePath(), null, null, () -> {
                Objects.requireNonNull(subQuerySpec);
                return subQuerySpec::applyPredicate;
            }, this);
            final PluralAttributeMapping pluralAttributeMapping2 = pluralAttributeMapping;
            final QuerySpec obj = subQuerySpec;
            Objects.requireNonNull(obj);
            pluralAttributeMapping2.applyBaseRestrictions(obj::applyPredicate, tableGroup, true, this.getLoadQueryInfluencers().getEnabledFilters(), false, null, this);
            this.getFromClauseAccess().registerTableGroup(pluralPartPath.getNavigablePath(), tableGroup);
            this.registerPluralTableGroupParts(tableGroup);
            subQuerySpec.getFromClause().addRoot(tableGroup);
            final AbstractSqmSelfRenderingFunctionDescriptor functionDescriptor = this.resolveFunction(function);
            final CollectionPart collectionPart = index ? pluralAttributeMapping.getIndexDescriptor() : pluralAttributeMapping.getElementDescriptor();
            ModelPart modelPart;
            if (collectionPart instanceof OneToManyCollectionPart) {
                final OneToManyCollectionPart toManyPart = (OneToManyCollectionPart)collectionPart;
                modelPart = toManyPart.getAssociatedEntityMappingType().getIdentifierMapping();
            }
            else if (collectionPart instanceof ManyToManyCollectionPart) {
                modelPart = ((ManyToManyCollectionPart)collectionPart).getKeyTargetMatchPart();
            }
            else {
                modelPart = collectionPart;
            }
            final List<Expression> arguments = new ArrayList<Expression>(1);
            final NavigablePath navigablePath = pluralPartPath.getNavigablePath();
            final int jdbcTypeCount = modelPart.getJdbcTypeCount();
            List<Expression> tupleElements;
            if (jdbcTypeCount == 1) {
                tupleElements = arguments;
            }
            else {
                tupleElements = new ArrayList<Expression>(jdbcTypeCount);
            }
            modelPart.forEachSelectable((selectionIndex, selectionMapping) -> tupleElements.add(new ColumnReference(tableGroup.resolveTableReference(navigablePath, (ValuedModelPart)modelPart, selectionMapping.getContainingTableExpression()), selectionMapping)));
            if (jdbcTypeCount != 1) {
                arguments.add(new SqlTuple(tupleElements, modelPart));
            }
            final Expression expression = new SelfRenderingAggregateFunctionSqlAstExpression(functionDescriptor.getName(), functionDescriptor, arguments, null, (ReturnableType<?>)functionDescriptor.getReturnTypeResolver().resolveFunctionReturnType(() -> null, (List<? extends SqlAstNode>)arguments).getJdbcMapping(), modelPart);
            subQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(expression));
            final NavigablePath parent = pluralPartPath.getPluralDomainPath().getNavigablePath().getParent();
            subQuerySpec.applyPredicate(pluralAttributeMapping.getKeyDescriptor().generateJoinPredicate(parentFromClauseAccess.findTableGroup(parent), tableGroup, this));
        }
        finally {
            this.popProcessingStateStack();
        }
        return new SelectStatement(subQuerySpec);
    }
    
    private AbstractSqmSelfRenderingFunctionDescriptor resolveFunction(final String function) {
        return (AbstractSqmSelfRenderingFunctionDescriptor)this.creationContext.getSessionFactory().getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor(function);
    }
    
    protected Expression createLateralJoinExpression(final AbstractSqmSpecificPluralPartPath<?> pluralPartPath, final boolean index, final String functionName) {
        this.prepareReusablePath(pluralPartPath.getLhs(), () -> null);
        final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)this.determineValueMapping(pluralPartPath.getPluralDomainPath());
        final FromClauseAccess parentFromClauseAccess = this.getFromClauseAccess();
        final TableGroup parentTableGroup = parentFromClauseAccess.findTableGroup(pluralPartPath.getNavigablePath().getParent());
        final CollectionPart collectionPart = index ? pluralAttributeMapping.getIndexDescriptor() : pluralAttributeMapping.getElementDescriptor();
        ModelPart modelPart;
        if (collectionPart instanceof OneToManyCollectionPart) {
            final OneToManyCollectionPart toManyPart = (OneToManyCollectionPart)collectionPart;
            modelPart = toManyPart.getAssociatedEntityMappingType().getIdentifierMapping();
        }
        else if (collectionPart instanceof ManyToManyCollectionPart) {
            modelPart = ((ManyToManyCollectionPart)collectionPart).getKeyTargetMatchPart();
        }
        else {
            modelPart = collectionPart;
        }
        final int jdbcTypeCount = modelPart.getJdbcTypeCount();
        final String pathName = functionName + (index ? "_index" : "_element");
        final String identifierVariable = parentTableGroup.getPrimaryTableReference().getIdentificationVariable() + "_" + pathName;
        final NavigablePath queryPath = new NavigablePath(parentTableGroup.getNavigablePath(), pathName, identifierVariable);
        TableGroup lateralTableGroup = parentFromClauseAccess.findTableGroup(queryPath);
        List<ColumnReference> resultColumnReferences = null;
        if (lateralTableGroup == null) {
            final QuerySpec queryPart;
            final QuerySpec subQuerySpec = queryPart = new QuerySpec(false);
            final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
            final Stack<Clause> currentClauseStack = this.currentClauseStack;
            Objects.requireNonNull(currentClauseStack);
            this.pushProcessingState(new SqlAstQueryPartProcessingStateImpl(queryPart, currentProcessingState, this, (Supplier<Clause>)currentClauseStack::getCurrent, false));
            try {
                final TableGroup tableGroup = pluralAttributeMapping.createRootTableGroup(true, pluralPartPath.getNavigablePath(), null, null, () -> {
                    Objects.requireNonNull(subQuerySpec);
                    return subQuerySpec::applyPredicate;
                }, this);
                final PluralAttributeMapping pluralAttributeMapping2 = pluralAttributeMapping;
                final QuerySpec obj = subQuerySpec;
                Objects.requireNonNull(obj);
                pluralAttributeMapping2.applyBaseRestrictions(obj::applyPredicate, tableGroup, true, this.getLoadQueryInfluencers().getEnabledFilters(), false, null, this);
                this.getFromClauseAccess().registerTableGroup(pluralPartPath.getNavigablePath(), tableGroup);
                this.registerPluralTableGroupParts(tableGroup);
                subQuerySpec.getFromClause().addRoot(tableGroup);
                final List<String> columnNames = new ArrayList<String>(jdbcTypeCount);
                resultColumnReferences = new ArrayList<ColumnReference>(jdbcTypeCount);
                final NavigablePath navigablePath = pluralPartPath.getNavigablePath();
                final Boolean max = functionName.equalsIgnoreCase("max") ? Boolean.TRUE : (functionName.equalsIgnoreCase("min") ? Boolean.FALSE : null);
                final AbstractSqmSelfRenderingFunctionDescriptor functionDescriptor = this.resolveFunction(functionName);
                final List<ColumnReference> subQueryColumns = new ArrayList<ColumnReference>(jdbcTypeCount);
                modelPart.forEachSelectable((selectionIndex, selectionMapping) -> {
                    final ColumnReference columnReference = new ColumnReference(tableGroup.resolveTableReference(navigablePath, (ValuedModelPart)modelPart, selectionMapping.getContainingTableExpression()), selectionMapping);
                    String columnName;
                    if (selectionMapping.isFormula()) {
                        columnName = "col" + columnNames.size();
                    }
                    else {
                        columnName = selectionMapping.getSelectionExpression();
                    }
                    columnNames.add(columnName);
                    subQueryColumns.add(columnReference);
                    if (max != null) {
                        new SortSpecification(columnReference, max ? SortDirection.DESCENDING : SortDirection.ASCENDING);
                        final SortSpecification specification;
                        subQuerySpec.addSortSpecification(specification);
                    }
                    return;
                });
                if (max != null) {
                    for (int i = 0; i < subQueryColumns.size(); ++i) {
                        subQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(i, subQueryColumns.get(i)));
                        resultColumnReferences.add(new ColumnReference(identifierVariable, columnNames.get(i), false, null, subQueryColumns.get(i).getJdbcMapping()));
                    }
                    subQuerySpec.setFetchClauseExpression(new QueryLiteral<Object>((Object)1, this.basicType(Integer.class)), FetchClauseType.ROWS_ONLY);
                }
                else {
                    List<? extends SqlAstNode> arguments;
                    if (jdbcTypeCount == 1) {
                        arguments = subQueryColumns;
                    }
                    else {
                        arguments = Collections.singletonList(new SqlTuple(subQueryColumns, modelPart));
                    }
                    final Expression expression = new SelfRenderingAggregateFunctionSqlAstExpression(functionDescriptor.getName(), functionDescriptor, arguments, null, (ReturnableType<?>)functionDescriptor.getReturnTypeResolver().resolveFunctionReturnType(() -> null, arguments).getJdbcMapping(), modelPart);
                    subQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(expression));
                    resultColumnReferences.add(new ColumnReference(identifierVariable, columnNames.get(0), false, null, expression.getExpressionType().getSingleJdbcMapping()));
                }
                subQuerySpec.applyPredicate(pluralAttributeMapping.getKeyDescriptor().generateJoinPredicate(parentFromClauseAccess.findTableGroup(pluralPartPath.getPluralDomainPath().getNavigablePath().getParent()), tableGroup, this));
                final BasicValuedModelPart basicPart = modelPart.asBasicValuedModelPart();
                Set<String> compatibleTableExpressions;
                if (basicPart != null) {
                    compatibleTableExpressions = Collections.singleton(basicPart.getContainingTableExpression());
                }
                else if (modelPart instanceof EmbeddableValuedModelPart) {
                    compatibleTableExpressions = Collections.singleton(((EmbeddableValuedModelPart)modelPart).getContainingTableExpression());
                }
                else {
                    compatibleTableExpressions = Collections.emptySet();
                }
                lateralTableGroup = new QueryPartTableGroup(queryPath, null, new SelectStatement(subQuerySpec), identifierVariable, columnNames, compatibleTableExpressions, true, false, this.creationContext.getSessionFactory());
                if (this.currentlyProcessingJoin == null) {
                    parentTableGroup.addTableGroupJoin(new TableGroupJoin(lateralTableGroup.getNavigablePath(), SqlAstJoinType.LEFT, lateralTableGroup));
                }
                else {
                    TableGroup targetTableGroup;
                    if (this.currentlyProcessingJoin.getLhs() == null) {
                        targetTableGroup = parentFromClauseAccess.getTableGroup(this.currentlyProcessingJoin.findRoot().getNavigablePath());
                    }
                    else {
                        targetTableGroup = parentFromClauseAccess.getTableGroup(this.currentlyProcessingJoin.getLhs().getNavigablePath());
                    }
                    targetTableGroup.prependTableGroupJoin(this.currentlyProcessingJoin.getNavigablePath(), new TableGroupJoin(lateralTableGroup.getNavigablePath(), SqlAstJoinType.LEFT, lateralTableGroup));
                }
                parentFromClauseAccess.registerTableGroup(lateralTableGroup.getNavigablePath(), lateralTableGroup);
                if (jdbcTypeCount == 1) {
                    return new SelfRenderingFunctionSqlAstExpression(pathName, (sqlAppender, sqlAstArguments, returnType, walker) -> sqlAstArguments.get(0).accept(walker), resultColumnReferences, (ReturnableType<?>)resultColumnReferences.get(0).getJdbcMapping(), resultColumnReferences.get(0).getJdbcMapping());
                }
                return new SqlTuple(resultColumnReferences, modelPart);
            }
            finally {
                this.popProcessingStateStack();
            }
        }
        final QueryPartTableReference tableReference = (QueryPartTableReference)lateralTableGroup.getPrimaryTableReference();
        if (jdbcTypeCount == 1) {
            final List<SqlSelection> sqlSelections = tableReference.getQueryPart().getFirstQuerySpec().getSelectClause().getSqlSelections();
            return new SelfRenderingFunctionSqlAstExpression(pathName, (sqlAppender, sqlAstArguments, returnType, walker) -> sqlAstArguments.get(0).accept(walker), Collections.singletonList(new ColumnReference(identifierVariable, tableReference.getColumnNames().get(0), false, null, sqlSelections.get(0).getExpressionType().getSingleJdbcMapping())), (ReturnableType<?>)sqlSelections.get(0).getExpressionType().getSingleJdbcMapping(), sqlSelections.get(0).getExpressionType());
        }
        final List<ColumnReference> resultColumnReferences2 = new ArrayList<ColumnReference>(jdbcTypeCount);
        modelPart.forEachSelectable((selectionIndex, selectionMapping) -> resultColumnReferences.add(new ColumnReference(identifierVariable, tableReference.getColumnNames().get(selectionIndex), false, null, selectionMapping.getJdbcMapping())));
        return new SqlTuple(resultColumnReferences2, modelPart);
    }
    
    private Expression withTreatRestriction(final Expression expression, final SqmPath<?> path) {
        SqmPath<?> lhs;
        if (path instanceof SqmTreatedPath) {
            lhs = path;
        }
        else {
            lhs = path.getLhs();
        }
        if (lhs instanceof SqmTreatedPath) {
            final SqmTreatedPath<?, ?> treatedPath = (SqmTreatedPath)lhs;
            final ManagedDomainType<?> treatTarget = treatedPath.getTreatTarget();
            final Class<?> treatTargetJavaType = treatTarget.getJavaType();
            final SqmPath<?> wrappedPath = treatedPath.getWrappedPath();
            final Class<?> originalJavaType = wrappedPath.getJavaType();
            if (treatTargetJavaType.isAssignableFrom(originalJavaType)) {
                return expression;
            }
            if (treatTarget instanceof EmbeddableDomainType) {
                final TableGroup tableGroup = this.getFromClauseIndex().findTableGroup(wrappedPath.getNavigablePath());
                this.registerEntityNameUsage(tableGroup, EntityNameUse.TREAT, treatTarget.getTypeName(), false);
                return expression;
            }
            if (!(expression.getExpressionType() instanceof BasicValuedMapping)) {
                if (lhs instanceof SqmRoot) {
                    final TableGroup tableGroup = this.getFromClauseIndex().findTableGroup(wrappedPath.getNavigablePath());
                    this.registerEntityNameUsage(tableGroup, EntityNameUse.TREAT, treatTarget.getTypeName(), false);
                }
                return expression;
            }
            final BasicValuedPathInterpretation<?> basicPath = (BasicValuedPathInterpretation<?>)expression;
            final TableGroup tableGroup2 = basicPath.getTableGroup();
            final TableGroup elementTableGroup = (tableGroup2 instanceof PluralTableGroup) ? ((PluralTableGroup)tableGroup2).getElementTableGroup() : tableGroup2;
            final AbstractEntityPersister persister = (AbstractEntityPersister)elementTableGroup.getModelPart().getPartMappingType();
            if (persister.isSharedColumn(basicPath.getColumnReference().getColumnExpression())) {
                return this.createCaseExpression(wrappedPath, (EntityDomainType)treatTarget, expression);
            }
        }
        return expression;
    }
    
    private Expression createCaseExpression(final SqmPath<?> lhs, final EntityDomainType<?> treatTarget, final Expression expression) {
        final Predicate treatTypeRestriction = this.createTreatTypeRestriction(lhs, treatTarget);
        if (treatTypeRestriction == null) {
            return expression;
        }
        final BasicValuedMapping mappingModelExpressible = (BasicValuedMapping)expression.getExpressionType();
        final List<CaseSearchedExpression.WhenFragment> whenFragments = new ArrayList<CaseSearchedExpression.WhenFragment>(1);
        whenFragments.add(new CaseSearchedExpression.WhenFragment(treatTypeRestriction, expression));
        return new CaseSearchedExpression(mappingModelExpressible, whenFragments, null);
    }
    
    private Predicate consumeConjunctTreatTypeRestrictions() {
        return this.consumeConjunctTreatTypeRestrictions(this.tableGroupEntityNameUses);
    }
    
    private Predicate consumeConjunctTreatTypeRestrictions(final Map<TableGroup, Map<String, EntityNameUse>> conjunctTreatUsages) {
        if (conjunctTreatUsages == null || conjunctTreatUsages.isEmpty()) {
            return null;
        }
        Predicate predicate = null;
        for (final Map.Entry<TableGroup, Map<String, EntityNameUse>> entry : conjunctTreatUsages.entrySet()) {
            final TableGroup tableGroup = entry.getKey();
            final ModelPartContainer modelPart = tableGroup.getModelPart();
            EntityMappingType entityMapping;
            EmbeddableMappingType embeddableMapping;
            if (modelPart instanceof PluralAttributeMapping) {
                entityMapping = (EntityMappingType)((PluralAttributeMapping)modelPart).getElementDescriptor().getPartMappingType();
                embeddableMapping = null;
            }
            else if (modelPart instanceof EntityValuedModelPart) {
                entityMapping = ((EntityValuedModelPart)modelPart).getEntityMappingType();
                embeddableMapping = null;
            }
            else {
                if (!(modelPart instanceof EmbeddableValuedModelPart)) {
                    throw new IllegalStateException("Unrecognized model part for treated table group: " + tableGroup);
                }
                embeddableMapping = ((EmbeddableValuedModelPart)modelPart).getEmbeddableTypeDescriptor();
                entityMapping = null;
            }
            Set<String> typeNames;
            DiscriminatorPathInterpretation<?> typeExpression;
            if (entityMapping != null) {
                typeNames = this.determineEntityNamesForTreatTypeRestriction(entityMapping, entry.getValue());
                if (typeNames.isEmpty()) {
                    continue;
                }
                typeExpression = new DiscriminatorPathInterpretation<Object>(tableGroup.getNavigablePath().append("{discriminator}"), entityMapping, tableGroup, this);
                this.registerTypeUsage(tableGroup);
            }
            else {
                assert embeddableMapping != null;
                typeNames = this.determineEmbeddableNamesForTreatTypeRestriction(embeddableMapping, entry.getValue());
                if (typeNames.isEmpty()) {
                    continue;
                }
                typeExpression = new DiscriminatorPathInterpretation<Object>(tableGroup.getNavigablePath().append("{discriminator}"), embeddableMapping.getDiscriminatorMapping(), tableGroup, this);
            }
            final TableGroupJoin join = this.getParentTableGroupJoin(tableGroup);
            final boolean allowNulls = join != null && (join.getJoinType() == SqlAstJoinType.LEFT || join.getJoinType() == SqlAstJoinType.FULL);
            predicate = SqlAstTreeHelper.combinePredicates(predicate, this.createTreatTypeRestriction(typeExpression, typeNames, allowNulls, entityMapping != null));
        }
        return predicate;
    }
    
    private TableGroupJoin getParentTableGroupJoin(final TableGroup tableGroup) {
        final NavigablePath parentNavigablePath = tableGroup.getNavigablePath().getParent();
        if (parentNavigablePath != null) {
            final TableGroup parentTableGroup = this.getFromClauseIndex().findTableGroup(parentNavigablePath);
            if (parentTableGroup instanceof PluralTableGroup) {
                return this.getParentTableGroupJoin(parentTableGroup);
            }
            if (parentTableGroup != null) {
                return parentTableGroup.findTableGroupJoin(tableGroup);
            }
        }
        return null;
    }
    
    private Set<String> determineEntityNamesForTreatTypeRestriction(EntityMappingType partMappingType, final Map<String, EntityNameUse> entityNameUses) {
        final Set<String> entityNameUsesSet = new HashSet<String>(entityNameUses.size());
        for (final Map.Entry<String, EntityNameUse> entry : entityNameUses.entrySet()) {
            if (entry.getValue() == EntityNameUse.PROJECTION) {
                continue;
            }
            entityNameUsesSet.add(entry.getKey());
        }
        if (entityNameUsesSet.containsAll(partMappingType.getSubclassEntityNames())) {
            return Collections.emptySet();
        }
        if (entityNameUses.containsValue(EntityNameUse.FILTER)) {
            return Collections.emptySet();
        }
        String baseEntityNameToAdd;
        if (entityNameUsesSet.contains(partMappingType.getEntityName())) {
            if (!partMappingType.isAbstract()) {
                baseEntityNameToAdd = partMappingType.getEntityName();
            }
            else {
                baseEntityNameToAdd = null;
            }
            if (entityNameUses.size() == 1) {
                return Collections.emptySet();
            }
        }
        else {
            baseEntityNameToAdd = null;
        }
        final Set<String> entityNames = new HashSet<String>(entityNameUsesSet.size());
        for (final Map.Entry<String, EntityNameUse> entityNameUse : entityNameUses.entrySet()) {
            if (entityNameUse.getValue() == EntityNameUse.TREAT) {
                final String entityName = entityNameUse.getKey();
                final EntityPersister entityDescriptor = this.creationContext.getMappingMetamodel().findEntityDescriptor(entityName);
                if (!entityDescriptor.isAbstract()) {
                    entityNames.add(entityDescriptor.getEntityName());
                }
                for (final EntityMappingType subMappingType : entityDescriptor.getSubMappingTypes()) {
                    if (!subMappingType.isAbstract()) {
                        entityNames.add(subMappingType.getEntityName());
                    }
                }
            }
        }
        do {
            entityNames.remove(partMappingType.getEntityName());
            partMappingType = partMappingType.getSuperMappingType();
        } while (partMappingType != null);
        if (!entityNames.isEmpty() && baseEntityNameToAdd != null) {
            entityNames.add(baseEntityNameToAdd);
        }
        return entityNames;
    }
    
    private Set<String> determineEmbeddableNamesForTreatTypeRestriction(final EmbeddableMappingType embeddableMappingType, final Map<String, EntityNameUse> entityNameUses) {
        final EmbeddableDomainType<?> embeddableDomainType = this.creationContext.getSessionFactory().getRuntimeMetamodels().getJpaMetamodel().embeddable(embeddableMappingType.getJavaType().getJavaTypeClass());
        final Set<String> entityNameUsesSet = new HashSet<String>(entityNameUses.keySet());
        for (ManagedDomainType<?> superType = embeddableDomainType; superType != null; superType = superType.getSuperType()) {
            entityNameUsesSet.remove(superType.getTypeName());
        }
        return entityNameUsesSet;
    }
    
    private Predicate createTreatTypeRestriction(final SqmPath<?> lhs, final EntityDomainType<?> treatTarget) {
        final AbstractEntityPersister entityDescriptor = (AbstractEntityPersister)this.domainModel.findEntityDescriptor(treatTarget.getHibernateEntityName());
        if (entityDescriptor.isPolymorphic() && lhs.getNodeType() != treatTarget) {
            final Set<String> subclassEntityNames = entityDescriptor.getSubclassEntityNames();
            return this.createTreatTypeRestriction(lhs, subclassEntityNames);
        }
        return null;
    }
    
    private Predicate createTreatTypeRestriction(final SqmPath<?> lhs, final Set<String> subclassEntityNames) {
        final EntityDiscriminatorSqmPath discriminatorSqmPath = (EntityDiscriminatorSqmPath)lhs.type();
        this.registerTypeUsage(discriminatorSqmPath);
        return this.createTreatTypeRestriction(DiscriminatorPathInterpretation.from(discriminatorSqmPath, this), subclassEntityNames, false, true);
    }
    
    private Predicate createTreatTypeRestriction(final SqmPathInterpretation<?> typeExpression, final Set<String> subtypeNames, final boolean allowNulls, final boolean entity) {
        Predicate discriminatorPredicate;
        if (subtypeNames.size() == 1) {
            discriminatorPredicate = new ComparisonPredicate(typeExpression, ComparisonOperator.EQUAL, this.getTypeLiteral(typeExpression, subtypeNames.iterator().next(), entity));
        }
        else {
            final List<Expression> typeLiterals = new ArrayList<Expression>(subtypeNames.size());
            for (final String subtypeName : subtypeNames) {
                typeLiterals.add(this.getTypeLiteral(typeExpression, subtypeName, entity));
            }
            discriminatorPredicate = new InListPredicate(typeExpression, typeLiterals);
        }
        if (allowNulls) {
            return new Junction(Junction.Nature.DISJUNCTION, List.of(discriminatorPredicate, new NullnessPredicate(typeExpression)), this.getBooleanType());
        }
        return discriminatorPredicate;
    }
    
    private Expression getTypeLiteral(final SqmPathInterpretation<?> typeExpression, final String typeName, final boolean entity) {
        if (entity) {
            return new EntityTypeLiteral(this.domainModel.findEntityDescriptor(typeName));
        }
        final EmbeddableDomainType<?> embeddable = this.creationContext.getSessionFactory().getRuntimeMetamodels().getJpaMetamodel().embeddable(typeName);
        return new EmbeddableTypeLiteral(embeddable, (BasicType<?>)typeExpression.getExpressionType().getSingleJdbcMapping());
    }
    
    private MappingModelExpressible<?> resolveInferredType() {
        final Supplier<MappingModelExpressible<?>> inferableTypeAccess = this.inferrableTypeAccessStack.getCurrent();
        if (this.inTypeInference || inferableTypeAccess == null) {
            return null;
        }
        this.inTypeInference = true;
        final MappingModelExpressible<?> inferredType = inferableTypeAccess.get();
        this.inTypeInference = false;
        return inferredType;
    }
    
    @Override
    public boolean isInTypeInference() {
        return this.inImpliedResultTypeInference || this.inTypeInference;
    }
    
    @Override
    public MappingModelExpressible<?> resolveFunctionImpliedReturnType() {
        if (this.inImpliedResultTypeInference || this.inTypeInference || this.functionImpliedResultTypeAccess == null) {
            return null;
        }
        this.inImpliedResultTypeInference = true;
        final MappingModelExpressible<?> inferredType = this.functionImpliedResultTypeAccess.get();
        this.inImpliedResultTypeInference = false;
        return inferredType;
    }
    
    @Override
    public Expression visitLiteral(final SqmLiteral<?> literal) {
        if (literal instanceof SqmLiteralNull) {
            MappingModelExpressible<?> mappingModelExpressible = this.resolveInferredType();
            if (mappingModelExpressible == null) {
                mappingModelExpressible = this.determineCurrentExpressible(literal);
            }
            if (mappingModelExpressible instanceof BasicValuedMapping) {
                return new QueryLiteral<Object>(null, (SqlExpressible)mappingModelExpressible);
            }
            if (mappingModelExpressible instanceof EntityMappingType) {
                mappingModelExpressible = null;
            }
            final MappingModelExpressible<?> keyExpressible = this.getKeyExpressible(mappingModelExpressible);
            if (keyExpressible == null) {
                return new QueryLiteral<Object>(null, BottomType.INSTANCE);
            }
            final List<Expression> expressions = new ArrayList<Expression>(keyExpressible.getJdbcTypeCount());
            if (keyExpressible instanceof ModelPart) {
                ((ModelPart)keyExpressible).forEachSelectable((index, selectableMapping) -> {
                    new QueryLiteral(null, (selectableMapping instanceof BasicValuedMapping) ? selectableMapping : ((BasicValuedMapping)selectableMapping.getJdbcMapping()));
                    final QueryLiteral queryLiteral;
                    expressions.add(queryLiteral);
                    return;
                });
            }
            else {
                keyExpressible.forEachJdbcType((index, jdbcMapping) -> expressions.add(new QueryLiteral(null, (SqlExpressible)jdbcMapping)));
            }
            return new SqlTuple(expressions, mappingModelExpressible);
        }
        else {
            final MappingModelExpressible<?> inferableExpressible = this.getInferredValueMapping();
            if (inferableExpressible instanceof DiscriminatorMapping) {
                final MappingMetamodelImplementor mappingMetamodel = this.creationContext.getSessionFactory().getMappingMetamodel();
                final Object literalValue = literal.getLiteralValue();
                EntityPersister entityDescriptor;
                if (literalValue instanceof Class) {
                    entityDescriptor = mappingMetamodel.findEntityDescriptor((Class<?>)literalValue);
                }
                else {
                    final DiscriminatorMapping discriminatorMapping = (DiscriminatorMapping)inferableExpressible;
                    final DiscriminatorConverter<?, Object> valueConverter = (DiscriminatorConverter<?, Object>)discriminatorMapping.getValueConverter();
                    DiscriminatorValueDetails discriminatorDetails;
                    if (valueConverter.getDomainJavaType().isInstance(literalValue)) {
                        discriminatorDetails = valueConverter.getDetailsForDiscriminatorValue(literalValue);
                    }
                    else if (valueConverter.getRelationalJavaType().isInstance(literalValue)) {
                        discriminatorDetails = valueConverter.getDetailsForRelationalForm(literalValue);
                    }
                    else {
                        final Object relationalForm = valueConverter.getRelationalJavaType().wrap(literalValue, this.creationContext.getSessionFactory().getWrapperOptions());
                        discriminatorDetails = valueConverter.getDetailsForRelationalForm(relationalForm);
                    }
                    entityDescriptor = discriminatorDetails.getIndicatedEntity().getEntityPersister();
                }
                return new EntityTypeLiteral(entityDescriptor);
            }
            if (inferableExpressible instanceof BasicValuedMapping) {
                final BasicValuedMapping basicValuedMapping = (BasicValuedMapping)inferableExpressible;
                final BasicValueConverter valueConverter2 = basicValuedMapping.getJdbcMapping().getValueConverter();
                if (valueConverter2 != null) {
                    return new QueryLiteral<Object>(this.sqlLiteralValue(valueConverter2, literal.getLiteralValue()), basicValuedMapping);
                }
            }
            final MappingMetamodelImplementor mappingMetamodel2 = this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
            Function<NavigablePath, TableGroup> tableGroupLocator;
            if (this.getFromClauseAccess() == null) {
                tableGroupLocator = null;
            }
            else {
                final FromClauseAccess fromClauseAccess = this.getFromClauseAccess();
                Objects.requireNonNull(fromClauseAccess);
                tableGroupLocator = fromClauseAccess::findTableGroup;
            }
            final MappingModelExpressible<?> localExpressible = SqmMappingModelHelper.resolveMappingModelExpressible(literal, mappingMetamodel2, tableGroupLocator);
            MappingModelExpressible<?> expressible;
            if (localExpressible == null) {
                expressible = this.getElementExpressible(inferableExpressible);
            }
            else {
                final MappingModelExpressible<?> elementExpressible = this.getElementExpressible(localExpressible);
                if (elementExpressible instanceof BasicType) {
                    expressible = InferredBasicValueResolver.resolveSqlTypeIndicators(this, (BasicType)elementExpressible, literal.getJavaTypeDescriptor());
                }
                else {
                    expressible = elementExpressible;
                }
            }
            if (expressible instanceof EntityIdentifierMapping && literal.getNodeType() instanceof EntityTypeImpl) {
                return new QueryLiteral<Object>(((EntityIdentifierMapping)expressible).getIdentifier(literal.getLiteralValue()), (SqlExpressible)expressible);
            }
            if (expressible instanceof BasicValuedMapping) {
                return new QueryLiteral<Object>(literal.getLiteralValue(), (SqlExpressible)expressible);
            }
            final List<Expression> expressions;
            if (expressible instanceof EmbeddableValuedModelPart) {
                final EmbeddableValuedModelPart embeddableValuedModelPart = (EmbeddableValuedModelPart)expressible;
                final List<Expression> list = new ArrayList<Expression>(embeddableValuedModelPart.getJdbcTypeCount());
                embeddableValuedModelPart.forEachJdbcValue(literal.getLiteralValue(), list, null, (selectionIndex, expressions, noop, value, jdbcMapping) -> expressions.add(new QueryLiteral(value, (SqlExpressible)jdbcMapping)), null);
                return new SqlTuple(list, expressible);
            }
            if (!(expressible instanceof EntityValuedModelPart)) {
                return new QueryLiteral<Object>(literal.getLiteralValue(), this.creationContext.getSessionFactory().getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(((BasicSqmPathSource)literal.getNodeType()).getSqmPathType().getJavaType().getName()));
            }
            final EntityValuedModelPart entityValuedModelPart = (EntityValuedModelPart)expressible;
            Object associationKey;
            ModelPart associationKeyPart;
            if (entityValuedModelPart instanceof EntityAssociationMapping) {
                final EntityAssociationMapping association = (EntityAssociationMapping)entityValuedModelPart;
                final ForeignKeyDescriptor foreignKeyDescriptor = association.getForeignKeyDescriptor();
                if (association.getSideNature() == ForeignKeyDescriptor.Nature.TARGET) {
                    associationKey = association.getAssociatedEntityMappingType().getIdentifierMapping().getIdentifier(literal.getLiteralValue());
                    associationKeyPart = association.getAssociatedEntityMappingType().getIdentifierMapping();
                }
                else {
                    associationKey = foreignKeyDescriptor.getAssociationKeyFromSide(literal.getLiteralValue(), association.getSideNature().inverse(), null);
                    associationKeyPart = foreignKeyDescriptor.getPart(association.getSideNature());
                }
            }
            else {
                final EntityIdentifierMapping identifierMapping = (EntityIdentifierMapping)(associationKeyPart = entityValuedModelPart.getEntityMappingType().getIdentifierMapping());
                associationKey = identifierMapping.getIdentifier(literal.getLiteralValue());
            }
            if (associationKeyPart instanceof BasicValuedMapping) {
                return new QueryLiteral<Object>(associationKey, (SqlExpressible)associationKeyPart);
            }
            final List<Expression> list2 = new ArrayList<Expression>(associationKeyPart.getJdbcTypeCount());
            associationKeyPart.forEachJdbcValue(associationKey, list2, null, (selectionIndex, expressions, noop, value, jdbcMapping) -> expressions.add(new QueryLiteral(value, (SqlExpressible)jdbcMapping)), null);
            return new SqlTuple(list2, associationKeyPart);
        }
    }
    
    private <D> Object sqlLiteralValue(final BasicValueConverter<D, ?> valueConverter, final D value) {
        if (value == null || valueConverter.getDomainJavaType().isInstance(value)) {
            return valueConverter.toRelationalValue(value);
        }
        if (valueConverter.getRelationalJavaType().isInstance(value)) {
            return value;
        }
        if (Character.class.isAssignableFrom(valueConverter.getRelationalJavaType().getJavaTypeClass()) && value instanceof CharSequence && ((CharSequence)value).length() == 1) {
            return ((CharSequence)value).charAt(0);
        }
        if (Number.class.isAssignableFrom(valueConverter.getRelationalJavaType().getJavaTypeClass()) && value instanceof Number) {
            final JavaType<?> relationalJavaType = valueConverter.getRelationalJavaType();
            final SessionFactoryImplementor sessionFactory = this.creationContext.getSessionFactory();
            Objects.requireNonNull(sessionFactory);
            return relationalJavaType.coerce(value, sessionFactory::getTypeConfiguration);
        }
        throw new SemanticException(String.format(Locale.ROOT, "Literal type '%s' did not match domain type '%s' nor converted type '%s'", value.getClass(), valueConverter.getDomainJavaType().getJavaTypeClass().getName(), valueConverter.getRelationalJavaType().getJavaTypeClass().getName()));
    }
    
    @Override
    public <N extends Number> Expression visitHqlNumericLiteral(final SqmHqlNumericLiteral<N> numericLiteral) {
        final BasicValuedMapping inferredExpressible = (BasicValuedMapping)this.getInferredValueMapping();
        BasicValuedMapping expressible;
        if (inferredExpressible == null) {
            expressible = (BasicValuedMapping)this.determineCurrentExpressible(numericLiteral);
        }
        else {
            expressible = inferredExpressible;
        }
        final JdbcMapping jdbcMapping = expressible.getJdbcMapping();
        if (jdbcMapping.getValueConverter() != null) {
            return this.handleConvertedUnparsedNumericLiteral(numericLiteral, expressible);
        }
        return new UnparsedNumericLiteral<Object>(numericLiteral.getUnparsedLiteralValue(), numericLiteral.getTypeCategory(), jdbcMapping);
    }
    
    private <N extends Number> Expression handleConvertedUnparsedNumericLiteral(final SqmHqlNumericLiteral<N> numericLiteral, final BasicValuedMapping expressible) {
        final BasicValueConverter valueConverter = expressible.getJdbcMapping().getValueConverter();
        assert valueConverter != null;
        final Number parsedValue = numericLiteral.getTypeCategory().parseLiteralValue(numericLiteral.getUnparsedLiteralValue());
        Object sqlLiteralValue;
        if (valueConverter.getDomainJavaType().isInstance(parsedValue)) {
            sqlLiteralValue = valueConverter.toRelationalValue(parsedValue);
        }
        else if (valueConverter.getRelationalJavaType().isInstance(parsedValue)) {
            sqlLiteralValue = parsedValue;
        }
        else {
            if (!Number.class.isAssignableFrom(valueConverter.getRelationalJavaType().getJavaTypeClass())) {
                throw new SemanticException(String.format(Locale.ROOT, "Literal type '%s' did not match domain type '%s' nor converted type '%s'", parsedValue.getClass(), valueConverter.getDomainJavaType().getJavaTypeClass().getName(), valueConverter.getRelationalJavaType().getJavaTypeClass().getName()));
            }
            final JavaType relationalJavaType = valueConverter.getRelationalJavaType();
            final Number value = parsedValue;
            final SessionFactoryImplementor sessionFactory = this.creationContext.getSessionFactory();
            Objects.requireNonNull(sessionFactory);
            sqlLiteralValue = relationalJavaType.coerce(value, sessionFactory::getTypeConfiguration);
        }
        return new QueryLiteral<Object>(sqlLiteralValue, expressible);
    }
    
    private MappingModelExpressible<?> getKeyExpressible(final JdbcMappingContainer mappingModelExpressible) {
        if (mappingModelExpressible instanceof EntityAssociationMapping) {
            return ((EntityAssociationMapping)mappingModelExpressible).getKeyTargetMatchPart();
        }
        return (MappingModelExpressible)mappingModelExpressible;
    }
    
    private MappingModelExpressible<?> getElementExpressible(final MappingModelExpressible<?> mappingModelExpressible) {
        if (mappingModelExpressible instanceof PluralAttributeMapping) {
            return ((PluralAttributeMapping)mappingModelExpressible).getElementDescriptor();
        }
        return mappingModelExpressible;
    }
    
    @Override
    public Map<SqmParameter<?>, List<List<JdbcParameter>>> getJdbcParamsBySqmParam() {
        return this.jdbcParamsBySqmParam;
    }
    
    @Override
    public Expression visitNamedParameterExpression(final SqmNamedParameter<?> expression) {
        return this.consumeSqmParameter(expression);
    }
    
    protected Expression consumeSqmParameter(final SqmParameter<?> sqmParameter, final MappingModelExpressible<?> valueMapping, final BiConsumer<Integer, JdbcParameter> jdbcParameterConsumer) {
        final List<JdbcParameter> jdbcParametersForSqm = new ArrayList<JdbcParameter>();
        this.resolveSqmParameter(sqmParameter, valueMapping, (index, jdbcParameter) -> {
            jdbcParameterConsumer.accept(index, jdbcParameter);
            jdbcParametersForSqm.add(jdbcParameter);
            return;
        });
        this.jdbcParameters.addParameters(jdbcParametersForSqm);
        this.jdbcParamsBySqmParam.computeIfAbsent(sqmParameter, k -> new ArrayList(1)).add(jdbcParametersForSqm);
        final QueryParameterImplementor<?> queryParameter = this.domainParameterXref.getQueryParameter(sqmParameter);
        final QueryParameterBinding binding = this.domainParameterBindings.getBinding(queryParameter);
        if (binding.setType(valueMapping)) {
            this.replaceJdbcParametersType(sqmParameter, this.domainParameterXref.getSqmParameters(queryParameter), valueMapping);
        }
        return new SqmParameterInterpretation(jdbcParametersForSqm, valueMapping);
    }
    
    private void replaceJdbcParametersType(final SqmParameter<?> sourceSqmParameter, final List<SqmParameter<?>> sqmParameters, final MappingModelExpressible<?> valueMapping) {
        final JdbcMapping jdbcMapping = valueMapping.getSingleJdbcMapping();
        for (final SqmParameter<?> sqmParameter : sqmParameters) {
            if (sqmParameter == sourceSqmParameter) {
                continue;
            }
            this.sqmParameterMappingModelTypes.put(sqmParameter, valueMapping);
            final List<List<JdbcParameter>> jdbcParamsForSqmParameter = this.jdbcParamsBySqmParam.get(sqmParameter);
            if (jdbcParamsForSqmParameter == null) {
                continue;
            }
            for (final List<JdbcParameter> parameters : jdbcParamsForSqmParameter) {
                assert parameters.size() == 1;
                final JdbcParameter jdbcParameter = parameters.get(0);
                if (((SqlExpressible)jdbcParameter).getJdbcMapping() == jdbcMapping) {
                    continue;
                }
                final JdbcParameter newJdbcParameter = new JdbcParameterImpl(jdbcMapping);
                parameters.set(0, newJdbcParameter);
                this.jdbcParameters.getJdbcParameters().remove(jdbcParameter);
                this.jdbcParameters.getJdbcParameters().add(newJdbcParameter);
            }
        }
    }
    
    protected Expression consumeSqmParameter(final SqmParameter<?> sqmParameter) {
        if (!sqmParameter.allowMultiValuedBinding()) {
            return this.consumeSingleSqmParameter(sqmParameter);
        }
        final QueryParameterImplementor<?> domainParam = this.domainParameterXref.getQueryParameter(sqmParameter);
        final QueryParameterBinding<?> domainParamBinding = this.domainParameterBindings.getBinding(domainParam);
        if (!domainParamBinding.isMultiValued()) {
            return this.consumeSingleSqmParameter(sqmParameter);
        }
        final Collection<?> bindValues = domainParamBinding.getBindValues();
        final List<Expression> expressions = new ArrayList<Expression>(bindValues.size());
        boolean first = true;
        for (final Object bindValue : bindValues) {
            SqmParameter<?> sqmParamToConsume;
            if (first) {
                sqmParamToConsume = sqmParameter;
                first = false;
            }
            else {
                sqmParamToConsume = sqmParameter.copy();
                this.domainParameterXref.addExpansion(domainParam, sqmParameter, sqmParamToConsume);
            }
            expressions.add(this.consumeSingleSqmParameter(sqmParamToConsume));
        }
        return new SqlTuple(expressions, null);
    }
    
    protected Expression consumeSingleSqmParameter(final SqmParameter<?> sqmParameter) {
        return this.consumeSqmParameter(sqmParameter, this.determineValueMapping(sqmParameter), (integer, jdbcParameter) -> {});
    }
    
    @Override
    public MappingModelExpressible<?> determineValueMapping(final SqmExpression<?> sqmExpression) {
        return this.determineValueMapping(sqmExpression, this.fromClauseIndexStack.getCurrent());
    }
    
    private MappingModelExpressible<?> determineValueMapping(final SqmExpression<?> sqmExpression, final FromClauseIndex fromClauseIndex) {
        if (sqmExpression instanceof SqmParameter) {
            return this.determineValueMapping((SqmParameter)sqmExpression);
        }
        if (sqmExpression instanceof SqmPath) {
            BaseSqmToSqlAstConverter.log.debugf("Determining mapping-model type for SqmPath : %s ", sqmExpression);
            final MappingMetamodel domainModel = this.domainModel;
            Objects.requireNonNull(fromClauseIndex);
            final MappingModelExpressible<?> mappingModelExpressible = SqmMappingModelHelper.resolveMappingModelExpressible(sqmExpression, domainModel, fromClauseIndex::findTableGroup);
            if (mappingModelExpressible != null) {
                return mappingModelExpressible;
            }
        }
        if (sqmExpression instanceof SqmBooleanExpressionPredicate) {
            final SqmBooleanExpressionPredicate expressionPredicate = (SqmBooleanExpressionPredicate)sqmExpression;
            return this.determineValueMapping(expressionPredicate.getBooleanExpression(), fromClauseIndex);
        }
        if (sqmExpression instanceof SqmEnumLiteral) {
            final MappingModelExpressible<?> mappingModelExpressible = this.resolveInferredType();
            if (mappingModelExpressible != null) {
                return mappingModelExpressible;
            }
        }
        if (sqmExpression instanceof SqmSubQuery) {
            final SqmSubQuery<?> subQuery = (SqmSubQuery)sqmExpression;
            final SqmSelectClause selectClause = subQuery.getQuerySpec().getSelectClause();
            if (selectClause.getSelections().size() == 1) {
                final SqmSelection<?> subQuerySelection = selectClause.getSelections().get(0);
                final SqmSelectableNode<?> selectableNode = subQuerySelection.getSelectableNode();
                if (selectableNode instanceof SqmExpression) {
                    return this.determineValueMapping((SqmExpression)selectableNode, fromClauseIndex);
                }
                final SqmExpressible<?> selectionNodeType = subQuerySelection.getNodeType();
                if (selectionNodeType != null) {
                    final MappingModelExpressible<?> expressible = this.domainModel.resolveMappingExpressible(selectionNodeType, this::findTableGroupByPath);
                    if (expressible != null) {
                        return expressible;
                    }
                    try {
                        final MappingModelExpressible<?> mappingModelExpressible2 = this.resolveInferredType();
                        if (mappingModelExpressible2 != null) {
                            return mappingModelExpressible2;
                        }
                    }
                    catch (final Exception ignore) {
                        return null;
                    }
                }
            }
        }
        if (sqmExpression instanceof SelfRenderingSqmFunction) {
            return this.domainModel.resolveMappingExpressible(((SelfRenderingSqmFunction)sqmExpression).resolveResultType(this), this::findTableGroupByPath);
        }
        if (sqmExpression instanceof SqmBinaryArithmetic) {
            final SqmBinaryArithmetic<?> binaryArithmetic = (SqmBinaryArithmetic)sqmExpression;
            if (binaryArithmetic.getNodeType() == null) {
                final MappingModelExpressible<?> lhs = this.determineValueMapping(binaryArithmetic.getLeftHandOperand());
                final MappingModelExpressible<?> rhs = this.determineValueMapping(binaryArithmetic.getRightHandOperand());
                return (MappingModelExpressible)this.getTypeConfiguration().resolveArithmeticType((lhs == null) ? null : ((SqmExpressible)lhs.getSingleJdbcMapping()), (rhs == null) ? null : ((SqmExpressible)rhs.getSingleJdbcMapping()));
            }
        }
        BaseSqmToSqlAstConverter.log.debugf("Determining mapping-model type for generalized SqmExpression : %s", sqmExpression);
        final SqmExpressible<?> nodeType = sqmExpression.getNodeType();
        if (nodeType == null) {
            return null;
        }
        if (nodeType instanceof EmbeddedSqmPathSource && sqmExpression instanceof SqmBinaryArithmetic) {
            final SqmBinaryArithmetic<?> binaryArithmetic2 = (SqmBinaryArithmetic)sqmExpression;
            if (binaryArithmetic2.getLeftHandOperand().getNodeType() == nodeType) {
                return this.determineValueMapping(binaryArithmetic2.getLeftHandOperand(), fromClauseIndex);
            }
            if (binaryArithmetic2.getRightHandOperand().getNodeType() == nodeType) {
                return this.determineValueMapping(binaryArithmetic2.getRightHandOperand(), fromClauseIndex);
            }
        }
        final MappingMetamodel domainModel2 = this.domainModel;
        final SqmExpressible<?> sqmExpressible = nodeType;
        Objects.requireNonNull(fromClauseIndex);
        final MappingModelExpressible<?> valueMapping = domainModel2.resolveMappingExpressible(sqmExpressible, fromClauseIndex::getTableGroup);
        if (valueMapping == null) {
            final MappingModelExpressible<?> mappingModelExpressible3 = this.resolveInferredType();
            if (mappingModelExpressible3 != null) {
                return mappingModelExpressible3;
            }
        }
        if (valueMapping != null) {
            return valueMapping;
        }
        if (sqmExpression instanceof SqmLiteral) {
            return null;
        }
        throw new ConversionException("Could not determine ValueMapping for SqmExpression: " + sqmExpression);
    }
    
    protected MappingModelExpressible<?> getInferredValueMapping() {
        final MappingModelExpressible<?> inferredMapping = this.resolveInferredType();
        if (inferredMapping != null) {
            if (inferredMapping instanceof PluralAttributeMapping) {
                return ((PluralAttributeMapping)inferredMapping).getElementDescriptor();
            }
            if (!(inferredMapping instanceof JavaObjectType)) {
                return inferredMapping;
            }
        }
        return null;
    }
    
    protected MappingModelExpressible<?> determineValueMapping(final SqmParameter<?> sqmParameter) {
        BaseSqmToSqlAstConverter.log.debugf("Determining mapping-model type for SqmParameter : %s", sqmParameter);
        final QueryParameterImplementor<?> queryParameter = this.domainParameterXref.getQueryParameter(sqmParameter);
        final QueryParameterBinding<?> binding = this.domainParameterBindings.getBinding(queryParameter);
        BindableType<?> paramType = binding.getBindType();
        final boolean bindingTypeExplicit = binding.getExplicitTemporalPrecision() != null;
        if (paramType == null) {
            paramType = queryParameter.getHibernateType();
            if (paramType == null) {
                paramType = sqmParameter.getAnticipatedType();
            }
        }
        if (paramType == null) {
            final MappingModelExpressible<?> inferredValueMapping = this.getInferredValueMapping();
            if (inferredValueMapping != null) {
                return this.resolveInferredValueMappingForParameter(inferredValueMapping);
            }
            return this.basicType(Object.class);
        }
        else {
            if (paramType instanceof MappingModelExpressible) {
                final MappingModelExpressible<?> paramModelType = (MappingModelExpressible)paramType;
                final MappingModelExpressible<?> inferredValueMapping2 = this.getInferredValueMapping();
                if (inferredValueMapping2 instanceof ModelPart) {
                    final JdbcMapping paramJdbcMapping = paramModelType.getSingleJdbcMapping();
                    final JdbcMapping inferredJdbcMapping = inferredValueMapping2.getSingleJdbcMapping();
                    if ((inferredJdbcMapping.getMappedJavaType() == paramJdbcMapping.getMappedJavaType() || inferredJdbcMapping.getMappedJavaType().isWider(paramJdbcMapping.getMappedJavaType())) && (!bindingTypeExplicit || canUseInferredType(paramJdbcMapping, inferredJdbcMapping))) {
                        return this.resolveInferredValueMappingForParameter(inferredValueMapping2);
                    }
                }
                return paramModelType;
            }
            if (sqmParameter.getAnticipatedType() == null) {
                final MappingModelExpressible<?> inferredValueMapping = this.getInferredValueMapping();
                if (inferredValueMapping != null) {
                    return this.resolveInferredValueMappingForParameter(inferredValueMapping);
                }
            }
            else if (paramType instanceof EntityDomainType) {
                final MappingModelExpressible<?> inferredValueMapping = this.getInferredValueMapping();
                if (inferredValueMapping != null) {
                    return this.resolveInferredValueMappingForParameter(inferredValueMapping);
                }
            }
            final SqmExpressible<?> paramSqmType = paramType.resolveExpressible(this.creationContext.getSessionFactory());
            if (paramSqmType instanceof SqmPath) {
                final MappingModelExpressible<?> modelPart = this.determineValueMapping((SqmPath)paramSqmType);
                if (modelPart instanceof PluralAttributeMapping) {
                    return this.resolveInferredValueMappingForParameter(((PluralAttributeMapping)modelPart).getElementDescriptor());
                }
                return modelPart;
            }
            else {
                if (paramSqmType instanceof BasicValuedMapping) {
                    return (BasicValuedMapping)paramSqmType;
                }
                if (paramSqmType instanceof CompositeSqmPathSource || paramSqmType instanceof EmbeddableDomainType) {
                    final MappingModelExpressible<?> inferredValueMapping2 = this.getInferredValueMapping();
                    if (inferredValueMapping2 != null) {
                        return this.resolveInferredValueMappingForParameter(inferredValueMapping2);
                    }
                    throw new UnsupportedOperationException("Support for embedded-valued parameters not yet implemented");
                }
                else {
                    if (paramSqmType instanceof AnyDiscriminatorSqmPathSource) {
                        return ((AnyDiscriminatorSqmPathSource)paramSqmType).getSqmPathType();
                    }
                    if (paramSqmType instanceof SqmPathSource || paramSqmType instanceof BasicDomainType) {
                        final MappingModelExpressible<?> inferredMapping = this.resolveInferredType();
                        if (inferredMapping != null) {
                            if (inferredMapping instanceof PluralAttributeMapping) {
                                return this.resolveInferredValueMappingForParameter(((PluralAttributeMapping)inferredMapping).getElementDescriptor());
                            }
                            if (!(inferredMapping instanceof JavaObjectType)) {
                                return this.resolveInferredValueMappingForParameter(inferredMapping);
                            }
                        }
                        final Class<?> parameterJavaType = paramSqmType.getExpressibleJavaType().getJavaTypeClass();
                        final BasicType<?> basicTypeForJavaType = this.getTypeConfiguration().getBasicTypeForJavaType(parameterJavaType);
                        if (basicTypeForJavaType == null) {
                            if (paramSqmType instanceof EntityDomainType) {
                                return this.resolveEntityPersister((EntityDomainType)paramSqmType);
                            }
                            if (paramSqmType instanceof SingularAttribute) {
                                final ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type<?> type = ((SingularAttribute)paramSqmType).getType();
                                if (type instanceof EntityDomainType) {
                                    return this.resolveEntityPersister((EntityDomainType)type);
                                }
                            }
                            if (inferredMapping != null) {
                                return inferredMapping;
                            }
                        }
                        return basicTypeForJavaType;
                    }
                    throw new ConversionException("Could not determine ValueMapping for SqmParameter: " + sqmParameter);
                }
            }
        }
    }
    
    private static boolean canUseInferredType(final JdbcMapping bindJdbcMapping, final JdbcMapping inferredJdbcMapping) {
        final JdbcType bindJdbcType = bindJdbcMapping.getJdbcType();
        final JdbcType inferredJdbcType = inferredJdbcMapping.getJdbcType();
        return bindJdbcType == inferredJdbcType || (bindJdbcType instanceof ArrayJdbcType && inferredJdbcType instanceof ArrayJdbcType && ((ArrayJdbcType)bindJdbcType).getElementJdbcType() == ((ArrayJdbcType)inferredJdbcType).getElementJdbcType());
    }
    
    private MappingModelExpressible<?> resolveInferredValueMappingForParameter(MappingModelExpressible<?> inferredValueMapping) {
        if (inferredValueMapping instanceof PluralAttributeMapping) {
            inferredValueMapping = ((PluralAttributeMapping)inferredValueMapping).getElementDescriptor();
        }
        if (inferredValueMapping instanceof EntityCollectionPart) {
            return ((EntityCollectionPart)inferredValueMapping).getAssociatedEntityMappingType();
        }
        return inferredValueMapping;
    }
    
    private void resolveSqmParameter(final SqmParameter<?> expression, final MappingModelExpressible<?> valueMapping, final BiConsumer<Integer, JdbcParameter> jdbcParameterConsumer) {
        this.sqmParameterMappingModelTypes.put(expression, valueMapping);
        Bindable bindable;
        if (valueMapping instanceof EntityAssociationMapping) {
            final EntityAssociationMapping mapping = (EntityAssociationMapping)valueMapping;
            bindable = mapping.getForeignKeyDescriptor().getPart(mapping.getSideNature());
        }
        else if (valueMapping instanceof EntityMappingType) {
            bindable = ((EntityMappingType)valueMapping).getIdentifierMapping();
        }
        else {
            bindable = valueMapping;
        }
        if (bindable instanceof SelectableMappings) {
            ((SelectableMappings)bindable).forEachSelectable((index, selectableMapping) -> jdbcParameterConsumer.accept(index, new SqlTypedMappingJdbcParameter(selectableMapping)));
        }
        else if (bindable instanceof SelectableMapping) {
            jdbcParameterConsumer.accept(0, new SqlTypedMappingJdbcParameter((SqlTypedMapping)bindable));
        }
        else {
            SqlTypedMapping sqlTypedMapping = null;
            if (bindable instanceof BasicType) {
                final int sqlTypeCode = ((BasicType)bindable).getJdbcType().getDdlTypeCode();
                if (sqlTypeCode == 2 || sqlTypeCode == 3) {
                    final QueryParameterBinding<?> binding = this.domainParameterBindings.getBinding(this.domainParameterXref.getQueryParameter(expression));
                    Object bindValue;
                    if (binding.isMultiValued()) {
                        final Collection<?> bindValues = binding.getBindValues();
                        bindValue = (bindValues.isEmpty() ? null : bindValues.iterator().next());
                    }
                    else {
                        bindValue = binding.getBindValue();
                    }
                    if (bindValue != null) {
                        if (bindValue instanceof BigInteger) {
                            final int precision = bindValue.toString().length() - ((((BigInteger)bindValue).signum() < 0) ? 1 : 0);
                            sqlTypedMapping = new SqlTypedMappingImpl(null, null, precision, 0, null, ((BasicType)bindable).getJdbcMapping());
                        }
                        else if (bindValue instanceof BigDecimal) {
                            final BigDecimal bigDecimal = (BigDecimal)bindValue;
                            sqlTypedMapping = new SqlTypedMappingImpl(null, null, bigDecimal.precision(), bigDecimal.scale(), null, ((BasicType)bindable).getJdbcMapping());
                        }
                    }
                }
            }
            if (sqlTypedMapping == null) {
                if (bindable == null) {
                    throw new ConversionException("Could not determine neither the SqlTypedMapping nor the Bindable value for SqmParameter: " + expression);
                }
                bindable.forEachJdbcType((index, jdbcMapping) -> jdbcParameterConsumer.accept(index, new JdbcParameterImpl(jdbcMapping)));
            }
            else {
                jdbcParameterConsumer.accept(0, new SqlTypedMappingJdbcParameter(sqlTypedMapping));
            }
        }
    }
    
    @Override
    public Object visitPositionalParameterExpression(final SqmPositionalParameter<?> expression) {
        return this.consumeSqmParameter(expression);
    }
    
    @Override
    public Object visitJpaCriteriaParameter(final JpaCriteriaParameter<?> expression) {
        return this.consumeSqmParameter(this.getSqmParameter(expression));
    }
    
    private SqmParameter<?> getSqmParameter(final SqmExpression<?> parameter) {
        if (parameter instanceof JpaCriteriaParameter) {
            return this.getSqmParameter((JpaCriteriaParameter)parameter);
        }
        if (parameter instanceof SqmParameter) {
            return (SqmParameter)parameter;
        }
        return null;
    }
    
    private SqmParameter<?> getSqmParameter(final JpaCriteriaParameter<?> expression) {
        if (this.jpaCriteriaParamResolutions == null) {
            throw new IllegalStateException("No JpaCriteriaParameter resolutions registered");
        }
        final SqmJpaCriteriaParameterWrapper<?> supplier = this.jpaCriteriaParamResolutions.get(expression);
        if (supplier == null) {
            throw new IllegalStateException("Criteria parameter [" + expression + "] not known to be a parameter of the processing tree");
        }
        return supplier;
    }
    
    @Override
    public Object visitTuple(final SqmTuple<?> sqmTuple) {
        final List<SqmExpression<?>> groupedExpressions = sqmTuple.getGroupedExpressions();
        final int size = groupedExpressions.size();
        final List<Expression> expressions = new ArrayList<Expression>(size);
        final MappingModelExpressible<?> mappingModelExpressible = this.resolveInferredType();
        EmbeddableMappingType embeddableMappingType;
        if (mappingModelExpressible instanceof ValueMapping) {
            embeddableMappingType = (EmbeddableMappingType)((ValueMapping)mappingModelExpressible).getMappedType();
        }
        else {
            embeddableMappingType = null;
        }
        if (embeddableMappingType == null) {
            try {
                this.inferrableTypeAccessStack.push(() -> null);
                for (int i = 0; i < size; ++i) {
                    expressions.add(groupedExpressions.get(i).accept(this));
                }
            }
            finally {
                this.inferrableTypeAccessStack.pop();
            }
        }
        else {
            for (int i = 0; i < size; ++i) {
                final AttributeMapping attributeMapping = embeddableMappingType.getAttributeMapping(i);
                this.inferrableTypeAccessStack.push(() -> attributeMapping);
                try {
                    expressions.add(groupedExpressions.get(i).accept(this));
                }
                finally {
                    this.inferrableTypeAccessStack.pop();
                }
            }
        }
        MappingModelExpressible<?> valueMapping;
        if (mappingModelExpressible != null) {
            valueMapping = mappingModelExpressible;
        }
        else {
            final SqmExpressible<?> expressible = sqmTuple.getExpressible();
            if (expressible instanceof MappingModelExpressible) {
                valueMapping = (MappingModelExpressible)expressible;
            }
            else {
                valueMapping = null;
            }
        }
        return new SqlTuple(expressions, valueMapping);
    }
    
    @Override
    public Object visitCollation(final SqmCollation sqmCollation) {
        return new Collation(sqmCollation.getLiteralValue());
    }
    
    @Override
    public Expression visitFunction(final SqmFunction<?> sqmFunction) {
        final boolean oldInNestedContext = this.inNestedContext;
        this.inNestedContext = true;
        final Supplier<MappingModelExpressible<?>> oldFunctionImpliedResultTypeAccess = this.functionImpliedResultTypeAccess;
        this.functionImpliedResultTypeAccess = this.inferrableTypeAccessStack.getCurrent();
        this.inferrableTypeAccessStack.push(() -> null);
        try {
            return sqmFunction.convertToSqlAst(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
            this.functionImpliedResultTypeAccess = oldFunctionImpliedResultTypeAccess;
            this.inNestedContext = oldInNestedContext;
        }
    }
    
    @Override
    public void registerQueryTransformer(final QueryTransformer transformer) {
        this.queryTransformers.getCurrent().add(transformer);
    }
    
    @Override
    public Star visitStar(final SqmStar sqmStar) {
        return new Star();
    }
    
    @Override
    public Object visitOver(final SqmOver<?> over) {
        this.currentClauseStack.push(Clause.OVER);
        final Expression expression = over.getExpression().accept(this);
        final List<Expression> partitions = new ArrayList<Expression>(over.getWindow().getPartitions().size());
        for (final SqmExpression<?> partition : over.getWindow().getPartitions()) {
            partitions.add(partition.accept(this));
        }
        final List<SortSpecification> orderList = new ArrayList<SortSpecification>(over.getWindow().getOrderList().size());
        for (final SqmSortSpecification sortSpecification : over.getWindow().getOrderList()) {
            orderList.add(this.visitSortSpecification(sortSpecification));
        }
        final Over<Object> overExpression = new Over<Object>(expression, partitions, orderList, over.getWindow().getMode(), over.getWindow().getStartKind(), (over.getWindow().getStartExpression() == null) ? null : over.getWindow().getStartExpression().accept(this), over.getWindow().getEndKind(), (over.getWindow().getEndExpression() == null) ? null : over.getWindow().getEndExpression().accept(this), over.getWindow().getExclusion());
        this.currentClauseStack.pop();
        return overExpression;
    }
    
    @Override
    public Object visitDistinct(final SqmDistinct<?> sqmDistinct) {
        return new Distinct(sqmDistinct.getExpression().accept(this));
    }
    
    @Override
    public Object visitOverflow(final SqmOverflow<?> sqmOverflow) {
        return new Overflow(sqmOverflow.getSeparatorExpression().accept(this), (sqmOverflow.getFillerExpression() == null) ? null : sqmOverflow.getFillerExpression().accept(this), sqmOverflow.isWithCount());
    }
    
    @Override
    public Object visitTrimSpecification(final SqmTrimSpecification specification) {
        return new TrimSpecification(specification.getSpecification());
    }
    
    @Override
    public Object visitCastTarget(final SqmCastTarget<?> target) {
        BasicValuedMapping targetType = (BasicValuedMapping)target.getType();
        if (targetType instanceof BasicType) {
            targetType = InferredBasicValueResolver.resolveSqlTypeIndicators(this, (BasicType<?>)targetType, target.getNodeJavaType());
        }
        return new CastTarget(targetType.getJdbcMapping(), target.getLength(), target.getPrecision(), target.getScale());
    }
    
    @Override
    public Object visitExtractUnit(final SqmExtractUnit<?> unit) {
        return new ExtractUnit(unit.getUnit(), (BasicValuedMapping)unit.getType());
    }
    
    @Override
    public Object visitDurationUnit(final SqmDurationUnit<?> unit) {
        return new DurationUnit(unit.getUnit(), (BasicValuedMapping)unit.getType());
    }
    
    @Override
    public Object visitFormat(final SqmFormat sqmFormat) {
        return new Format(sqmFormat.getLiteralValue());
    }
    
    @Override
    public Object visitCoalesce(final SqmCoalesce<?> sqmCoalesce) {
        final SessionFactoryImplementor sessionFactory = this.creationContext.getSessionFactory();
        final QueryEngine queryEngine = sessionFactory.getQueryEngine();
        return queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("coalesce").generateSqmExpression(sqmCoalesce.getArguments(), (ReturnableType<Object>)null, queryEngine).accept(this);
    }
    
    @Override
    public Object visitUnaryOperationExpression(final SqmUnaryOperation<?> expression) {
        return new UnaryOperation(this.interpret(expression.getOperation()), this.toSqlExpression(expression.getOperand().accept(this)), this.getExpressionType(expression));
    }
    
    private UnaryArithmeticOperator interpret(final UnaryArithmeticOperator operator) {
        return operator;
    }
    
    @Override
    public Object visitBinaryArithmeticExpression(final SqmBinaryArithmetic<?> expression) {
        final SqmExpression<?> leftOperand = expression.getLeftHandOperand();
        final SqmExpression<?> rightOperand = expression.getRightHandOperand();
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(rightOperand, fromClauseIndex));
        final MappingModelExpressible<?> leftOperandType = this.determineValueMapping(leftOperand);
        this.inferrableTypeAccessStack.pop();
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(leftOperand, fromClauseIndex));
        final MappingModelExpressible<?> rightOperandType = this.determineValueMapping(rightOperand);
        this.inferrableTypeAccessStack.pop();
        final boolean durationToRight = TypeConfiguration.isDuration(rightOperand.getNodeType());
        final TypeConfiguration typeConfiguration = this.getCreationContext().getMappingMetamodel().getTypeConfiguration();
        final TemporalType temporalTypeToLeft = TypeConfiguration.getSqlTemporalType(leftOperandType);
        final TemporalType temporalTypeToRight = TypeConfiguration.getSqlTemporalType(rightOperandType);
        final boolean temporalTypeSomewhereToLeft = this.adjustedTimestamp != null || temporalTypeToLeft != null;
        if (temporalTypeToLeft != null && durationToRight && (this.adjustmentScale != null || this.negativeAdjustment)) {
            throw new SemanticException("Scalar multiplication of temporal value");
        }
        if (durationToRight && temporalTypeSomewhereToLeft) {
            return this.transformDurationArithmetic(expression);
        }
        if (temporalTypeToLeft != null && temporalTypeToRight != null) {
            return this.transformDatetimeArithmetic(expression);
        }
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(rightOperand, fromClauseIndex));
        final Expression lhs = this.toSqlExpression(leftOperand.accept(this));
        this.inferrableTypeAccessStack.pop();
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(leftOperand, fromClauseIndex));
        final Expression rhs = this.toSqlExpression(rightOperand.accept(this));
        this.inferrableTypeAccessStack.pop();
        if (durationToRight && this.appliedByUnit != null) {
            return new BinaryArithmeticExpression(lhs, expression.getOperator(), rhs, (BasicValuedMapping)this.appliedByUnit.getNodeType());
        }
        return new BinaryArithmeticExpression(lhs, expression.getOperator(), rhs, this.getExpressionType(expression));
    }
    
    private BasicValuedMapping getExpressionType(final SqmExpression<?> expression) {
        final SqmExpressible<?> nodeType = expression.getNodeType();
        if (nodeType == null) {
            return JavaObjectType.INSTANCE;
        }
        if (nodeType instanceof BasicValuedMapping) {
            return (BasicValuedMapping)nodeType;
        }
        if (nodeType.getSqmType() instanceof BasicValuedMapping) {
            return (BasicValuedMapping)nodeType.getSqmType();
        }
        return this.getTypeConfiguration().getBasicTypeForJavaType(nodeType.getExpressibleJavaType().getJavaTypeClass());
    }
    
    private Expression toSqlExpression(final Object value) {
        return (Expression)value;
    }
    
    private Object transformDurationArithmetic(final SqmBinaryArithmetic<?> expression) {
        final BinaryArithmeticOperator operator = expression.getOperator();
        final SqmExpression<?> lhs = SqmExpressionHelper.getActualExpression(expression.getLeftHandOperand());
        final SqmExpression<?> rhs = SqmExpressionHelper.getActualExpression(expression.getRightHandOperand());
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        switch (operator) {
            case ADD:
            case SUBTRACT: {
                final Expression timestamp = this.adjustedTimestamp;
                final SqmExpressible<?> timestampType = this.adjustedTimestampType;
                this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(rhs, fromClauseIndex));
                this.adjustedTimestamp = this.toSqlExpression(lhs.accept(this));
                this.inferrableTypeAccessStack.pop();
                final JdbcMappingContainer type = this.adjustedTimestamp.getExpressionType();
                if (type instanceof SqmExpressible) {
                    this.adjustedTimestampType = (SqmExpressible)type;
                }
                else if (type instanceof ValueMapping) {
                    this.adjustedTimestampType = (SqmExpressible)((ValueMapping)type).getMappedType();
                }
                else {
                    this.adjustedTimestampType = lhs.getNodeType();
                }
                if (operator == BinaryArithmeticOperator.SUBTRACT) {
                    this.negativeAdjustment = !this.negativeAdjustment;
                }
                try {
                    this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(lhs, fromClauseIndex));
                    final Object result = rhs.accept(this);
                    if (result instanceof SqlTupleContainer) {
                        return result;
                    }
                    NavigablePath baseNavigablePath;
                    Object offset;
                    if (lhs != expression.getLeftHandOperand()) {
                        final SqmPath<?> temporalPath = (SqmPath)expression.getLeftHandOperand();
                        baseNavigablePath = temporalPath.getNavigablePath().getParent();
                        offset = temporalPath.get("zoneOffset").accept(this);
                    }
                    else {
                        if (rhs == expression.getRightHandOperand()) {
                            return result;
                        }
                        final SqmPath<?> temporalPath = (SqmPath)expression.getRightHandOperand();
                        baseNavigablePath = temporalPath.getNavigablePath().getParent();
                        offset = temporalPath.get("zoneOffset").accept(this);
                    }
                    final EmbeddableValuedModelPart valueMapping = (EmbeddableValuedModelPart)this.determineValueMapping(expression);
                    return new EmbeddableValuedExpression(baseNavigablePath, valueMapping, new SqlTuple(List.of(result, offset), valueMapping));
                }
                finally {
                    this.inferrableTypeAccessStack.pop();
                    if (operator == BinaryArithmeticOperator.SUBTRACT) {
                        this.negativeAdjustment = !this.negativeAdjustment;
                    }
                    this.adjustedTimestamp = timestamp;
                    this.adjustedTimestampType = timestampType;
                }
            }
            case MULTIPLY: {
                this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(rhs, fromClauseIndex));
                final Expression duration = this.toSqlExpression(lhs.accept(this));
                this.inferrableTypeAccessStack.pop();
                final Expression scale = this.adjustmentScale;
                final boolean negate = this.negativeAdjustment;
                this.adjustmentScale = this.applyScale(duration);
                this.negativeAdjustment = false;
                try {
                    this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(lhs, fromClauseIndex));
                    return rhs.accept(this);
                }
                finally {
                    this.inferrableTypeAccessStack.pop();
                    this.adjustmentScale = scale;
                    this.negativeAdjustment = negate;
                }
                break;
            }
        }
        throw new SemanticException("Illegal operator for a duration " + operator);
    }
    
    private Object transformDatetimeArithmetic(final SqmBinaryArithmetic<?> expression) {
        final BinaryArithmeticOperator operator = expression.getOperator();
        if (operator != BinaryArithmeticOperator.SUBTRACT) {
            throw new SemanticException("Illegal operator for temporal type: " + operator);
        }
        final SqmExpression<?> lhs = SqmExpressionHelper.getActualExpression(expression.getLeftHandOperand());
        final SqmExpression<?> rhs = SqmExpressionHelper.getActualExpression(expression.getRightHandOperand());
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(rhs, fromClauseIndex));
        final Expression left = getActualExpression(this.cleanly(() -> this.toSqlExpression(lhs.accept(this))));
        this.inferrableTypeAccessStack.pop();
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(lhs, fromClauseIndex));
        final Expression right = getActualExpression(this.cleanly(() -> this.toSqlExpression(rhs.accept(this))));
        this.inferrableTypeAccessStack.pop();
        final TemporalUnit baseUnit = TemporalUnit.NATIVE;
        final BasicType<Long> diffResultType = this.basicType(Long.class);
        if (this.adjustedTimestamp != null) {
            if (this.appliedByUnit != null) {
                throw new IllegalStateException();
            }
            final DurationUnit unit = new DurationUnit(baseUnit, diffResultType);
            final BasicValuedMapping durationType = (BasicValuedMapping)expression.getNodeType();
            final Expression scaledMagnitude = this.applyScale(this.timestampdiff().expression((ReturnableType)expression.getNodeType(), durationType.getJdbcMapping().getJdbcType().isInterval() ? null : unit, right, left));
            return this.timestampadd().expression((ReturnableType)this.adjustedTimestampType, unit, scaledMagnitude, this.adjustedTimestamp);
        }
        else {
            if (this.appliedByUnit != null) {
                final DurationUnit unit = this.appliedByUnit.getUnit().accept(this);
                return this.applyScale(this.timestampdiff().expression(null, unit, right, left));
            }
            final DurationUnit unit = new DurationUnit(baseUnit, diffResultType);
            final BasicValuedMapping durationType = (BasicValuedMapping)expression.getNodeType();
            final Expression scaledMagnitude = this.applyScale(this.timestampdiff().expression((ReturnableType)expression.getNodeType(), durationType.getJdbcMapping().getJdbcType().isInterval() ? null : unit, right, left));
            return new Duration(scaledMagnitude, baseUnit, durationType);
        }
    }
    
    private static Expression getActualExpression(final Expression expression) {
        if (expression.getExpressionType() instanceof EmbeddableValuedModelPart) {
            final EmbeddableValuedModelPart embeddableValuedModelPart = (EmbeddableValuedModelPart)expression.getExpressionType();
            if (JavaTypeHelper.isTemporal(embeddableValuedModelPart.getJavaType())) {
                return (Expression)((SqlTupleContainer)expression).getSqlTuple().getExpressions().get(0);
            }
        }
        return expression;
    }
    
    private <J> BasicType<J> basicType(final Class<J> javaType) {
        return this.creationContext.getMappingMetamodel().getTypeConfiguration().getBasicTypeForJavaType(javaType);
    }
    
    private TimestampaddFunction timestampadd() {
        return (TimestampaddFunction)this.getCreationContext().getSessionFactory().getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor("timestampadd");
    }
    
    private TimestampdiffFunction timestampdiff() {
        return (TimestampdiffFunction)this.getCreationContext().getSessionFactory().getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor("timestampdiff");
    }
    
    private <X> X cleanly(final Supplier<X> supplier) {
        final SqmByUnit byUnit = this.appliedByUnit;
        final Expression timestamp = this.adjustedTimestamp;
        final SqmExpressible<?> timestampType = this.adjustedTimestampType;
        final Expression scale = this.adjustmentScale;
        final boolean negate = this.negativeAdjustment;
        this.adjustmentScale = null;
        this.negativeAdjustment = false;
        this.appliedByUnit = null;
        this.adjustedTimestamp = null;
        this.adjustedTimestampType = null;
        try {
            return supplier.get();
        }
        finally {
            this.appliedByUnit = byUnit;
            this.adjustedTimestamp = timestamp;
            this.adjustedTimestampType = timestampType;
            this.adjustmentScale = scale;
            this.negativeAdjustment = negate;
        }
    }
    
    Expression applyScale(Expression magnitude) {
        boolean negate = this.negativeAdjustment;
        if (magnitude instanceof UnaryOperation) {
            final UnaryOperation unary = (UnaryOperation)magnitude;
            if (unary.getOperator() == UnaryArithmeticOperator.UNARY_MINUS) {
                negate = !negate;
            }
            magnitude = unary.getOperand();
        }
        if (this.adjustmentScale != null) {
            if (!isOne(this.adjustmentScale)) {
                if (isOne(magnitude)) {
                    magnitude = this.adjustmentScale;
                }
                else {
                    final BasicValuedMapping magnitudeType = (BasicValuedMapping)magnitude.getExpressionType();
                    BasicValuedMapping expressionType;
                    if (magnitudeType.getJdbcMapping().getJdbcType().isInterval()) {
                        expressionType = magnitudeType;
                    }
                    else {
                        expressionType = this.widestNumeric((BasicValuedMapping)this.adjustmentScale.getExpressionType(), magnitudeType);
                    }
                    magnitude = new BinaryArithmeticExpression(this.adjustmentScale, BinaryArithmeticOperator.MULTIPLY, magnitude, expressionType);
                }
            }
        }
        if (negate) {
            magnitude = new UnaryOperation(UnaryArithmeticOperator.UNARY_MINUS, magnitude, (BasicValuedMapping)magnitude.getExpressionType());
        }
        return magnitude;
    }
    
    static boolean isOne(final Expression scale) {
        return scale instanceof QueryLiteral && ((QueryLiteral)scale).getLiteralValue().longValue() == 1L;
    }
    
    @Override
    public Object visitToDuration(final SqmToDuration<?> toDuration) {
        this.inferrableTypeAccessStack.push(() -> null);
        final Expression magnitude = this.toSqlExpression(toDuration.getMagnitude().accept(this));
        this.inferrableTypeAccessStack.pop();
        final DurationUnit unit = toDuration.getUnit().accept(this);
        final Expression scaledMagnitude = this.applyScale(magnitude);
        if (this.adjustedTimestamp != null) {
            if (this.appliedByUnit != null) {
                throw new IllegalStateException();
            }
            return this.timestampadd().expression((ReturnableType)this.adjustedTimestampType, unit, scaledMagnitude, this.adjustedTimestamp);
        }
        else {
            final BasicValuedMapping durationType = (BasicValuedMapping)toDuration.getNodeType();
            Duration duration;
            if (scaledMagnitude.getExpressionType().getSingleJdbcMapping().getJdbcType().isInterval()) {
                duration = new Duration(this.extractEpoch(scaledMagnitude), TemporalUnit.SECOND, durationType);
            }
            else {
                duration = new Duration(scaledMagnitude, unit.getUnit(), durationType);
            }
            if (this.appliedByUnit != null) {
                final TemporalUnit appliedUnit = this.appliedByUnit.getUnit().getUnit();
                final BasicValuedMapping scalarType = (BasicValuedMapping)this.appliedByUnit.getNodeType();
                return new Conversion(duration, appliedUnit, scalarType);
            }
            return duration;
        }
    }
    
    @Override
    public Object visitByUnit(final SqmByUnit byUnit) {
        final SqmByUnit outer = this.appliedByUnit;
        this.appliedByUnit = byUnit;
        try {
            return byUnit.getDuration().accept(this);
        }
        finally {
            this.appliedByUnit = outer;
        }
    }
    
    private BasicValuedMapping widestNumeric(final BasicValuedMapping lhs, final BasicValuedMapping rhs) {
        final CastType lhsCastType = lhs.getJdbcMapping().getJdbcType().getCastType();
        final CastType rhsCastType = rhs.getJdbcMapping().getJdbcType().getCastType();
        if (lhsCastType == CastType.FIXED) {
            return lhs;
        }
        if (rhsCastType == CastType.FIXED) {
            return rhs;
        }
        if (lhsCastType == CastType.DOUBLE) {
            return lhs;
        }
        if (rhsCastType == CastType.DOUBLE) {
            return rhs;
        }
        if (lhsCastType == CastType.FLOAT) {
            return lhs;
        }
        if (rhsCastType == CastType.FLOAT) {
            return rhs;
        }
        return lhs;
    }
    
    @Override
    public Object visitModifiedSubQueryExpression(final SqmModifiedSubQueryExpression<?> expr) {
        return new ModifiedSubQueryExpression(this.visitSubQueryExpression(expr.getSubQuery()), this.convert(expr.getModifier()));
    }
    
    private ModifiedSubQueryExpression.Modifier convert(final SqmModifiedSubQueryExpression.Modifier modifier) {
        if (modifier == SqmModifiedSubQueryExpression.Modifier.ALL) {
            return ModifiedSubQueryExpression.Modifier.ALL;
        }
        if (modifier == SqmModifiedSubQueryExpression.Modifier.ANY) {
            return ModifiedSubQueryExpression.Modifier.ANY;
        }
        if (modifier == SqmModifiedSubQueryExpression.Modifier.SOME) {
            return ModifiedSubQueryExpression.Modifier.SOME;
        }
        throw new IllegalStateException("Unrecognized SqmModifiedSubQueryExpression.Modifier : " + modifier);
    }
    
    @Override
    public SelectStatement visitSubQueryExpression(final SqmSubQuery<?> sqmSubQuery) {
        final SqmJoin<?, ?> oldJoin = this.currentlyProcessingJoin;
        final CteContainer oldCteContainer = this.cteContainer;
        this.currentlyProcessingJoin = null;
        final CteContainer cteContainer = this.visitCteContainer(sqmSubQuery);
        final QueryPart queryPart = this.visitQueryPart(sqmSubQuery.getQueryPart());
        this.currentlyProcessingJoin = oldJoin;
        this.cteContainer = oldCteContainer;
        return new SelectStatement(cteContainer, queryPart, Collections.emptyList());
    }
    
    @Override
    public CaseSimpleExpression visitSimpleCaseExpression(final SqmCaseSimple<?, ?> expression) {
        final List<CaseSimpleExpression.WhenFragment> whenFragments = new ArrayList<CaseSimpleExpression.WhenFragment>(expression.getWhenFragments().size());
        final Supplier<MappingModelExpressible<?>> inferenceSupplier = this.inferrableTypeAccessStack.getCurrent();
        final boolean oldInNestedContext = this.inNestedContext;
        this.inNestedContext = true;
        this.inferrableTypeAccessStack.push(() -> {
            expression.getWhenFragments().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final SqmCaseSimple.WhenFragment<?, ?> whenFragment2 = iterator2.next();
                final MappingModelExpressible<?> resolved2 = this.determineCurrentExpressible(whenFragment2.getCheckValue());
                if (resolved2 != null) {
                    return resolved2;
                }
            }
            return null;
        });
        final Expression fixture = expression.getFixture().accept(this);
        final MappingModelExpressible<?> fixtureType = (MappingModelExpressible<?>)fixture.getExpressionType();
        this.inferrableTypeAccessStack.pop();
        MappingModelExpressible<?> resolved = this.determineCurrentExpressible(expression);
        Expression otherwise = null;
        MappingModelExpressible<?> alreadyKnown = null;
        for (final SqmCaseSimple.WhenFragment<?, ?> whenFragment : expression.getWhenFragments()) {
            this.inferrableTypeAccessStack.push(() -> fixtureType);
            final Expression checkValue = whenFragment.getCheckValue().accept(this);
            this.inferrableTypeAccessStack.pop();
            alreadyKnown = resolved;
            this.inferrableTypeAccessStack.push(() -> (alreadyKnown == null && inferenceSupplier != null) ? inferenceSupplier.get() : alreadyKnown);
            final Expression resultExpression = whenFragment.getResult().accept(this);
            this.inferrableTypeAccessStack.pop();
            resolved = (MappingModelExpressible)highestPrecedence(resolved, resultExpression.getExpressionType());
            whenFragments.add(new CaseSimpleExpression.WhenFragment(checkValue, resultExpression));
        }
        if (expression.getOtherwise() != null) {
            final MappingModelExpressible<?> alreadyKnown2 = resolved;
            this.inferrableTypeAccessStack.push(() -> (alreadyKnown == null && inferenceSupplier != null) ? inferenceSupplier.get() : alreadyKnown);
            otherwise = expression.getOtherwise().accept(this);
            this.inferrableTypeAccessStack.pop();
            resolved = (MappingModelExpressible)highestPrecedence(resolved, otherwise.getExpressionType());
        }
        this.inNestedContext = oldInNestedContext;
        return new CaseSimpleExpression(resolved, fixture, whenFragments, otherwise);
    }
    
    @Override
    public CaseSearchedExpression visitSearchedCaseExpression(final SqmCaseSearched<?> expression) {
        final List<CaseSearchedExpression.WhenFragment> whenFragments = new ArrayList<CaseSearchedExpression.WhenFragment>(expression.getWhenFragments().size());
        final Supplier<MappingModelExpressible<?>> inferenceSupplier = this.inferrableTypeAccessStack.getCurrent();
        final boolean oldInNestedContext = this.inNestedContext;
        this.inNestedContext = true;
        MappingModelExpressible<?> resolved = this.determineCurrentExpressible(expression);
        Expression otherwise = null;
        MappingModelExpressible<?> alreadyKnown = null;
        for (final SqmCaseSearched.WhenFragment<?> whenFragment : expression.getWhenFragments()) {
            final Predicate whenPredicate = this.visitNestedTopLevelPredicate(whenFragment.getPredicate());
            alreadyKnown = resolved;
            this.inferrableTypeAccessStack.push(() -> (alreadyKnown == null && inferenceSupplier != null) ? inferenceSupplier.get() : alreadyKnown);
            final Expression resultExpression = whenFragment.getResult().accept(this);
            this.inferrableTypeAccessStack.pop();
            resolved = (MappingModelExpressible)highestPrecedence(resolved, resultExpression.getExpressionType());
            whenFragments.add(new CaseSearchedExpression.WhenFragment(whenPredicate, resultExpression));
        }
        if (expression.getOtherwise() != null) {
            final MappingModelExpressible<?> alreadyKnown2 = resolved;
            this.inferrableTypeAccessStack.push(() -> (alreadyKnown == null && inferenceSupplier != null) ? inferenceSupplier.get() : alreadyKnown);
            otherwise = expression.getOtherwise().accept(this);
            this.inferrableTypeAccessStack.pop();
            resolved = (MappingModelExpressible)highestPrecedence(resolved, otherwise.getExpressionType());
        }
        this.inNestedContext = oldInNestedContext;
        return new CaseSearchedExpression(resolved, whenFragments, otherwise);
    }
    
    private MappingModelExpressible<?> determineCurrentExpressible(final SqmTypedNode<?> expression) {
        final MappingMetamodelImplementor mappingMetamodel = this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel();
        final SqmExpressible<?> nodeType = expression.getNodeType();
        final FromClauseIndex fromClauseIndex = this.getFromClauseIndex();
        Objects.requireNonNull(fromClauseIndex);
        return mappingMetamodel.resolveMappingExpressible(nodeType, fromClauseIndex::findTableGroup);
    }
    
    private <X> X visitWithInferredType(final SqmExpression<?> expression, final SqmExpression<?> inferred) {
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(inferred, fromClauseIndex));
        try {
            return expression.accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
    }
    
    @Override
    public Object visitWithInferredType(final SqmVisitableNode node, final Supplier<MappingModelExpressible<?>> inferredTypeAccess) {
        this.inferrableTypeAccessStack.push(inferredTypeAccess);
        try {
            return node.accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
    }
    
    @Override
    public Object visitAny(final SqmAny<?> sqmAny) {
        return new Any(this.visitSubQueryExpression(sqmAny.getSubquery()), null);
    }
    
    @Override
    public Object visitEvery(final SqmEvery<?> sqmEvery) {
        return new Every(this.visitSubQueryExpression(sqmEvery.getSubquery()), null);
    }
    
    @Override
    public Object visitSummarization(final SqmSummarization<?> sqmSummarization) {
        final List<SqmExpression<?>> groupingExpressions = sqmSummarization.getGroupings();
        final int size = groupingExpressions.size();
        final List<Expression> expressions = new ArrayList<Expression>(size);
        for (int i = 0; i < size; ++i) {
            expressions.add(groupingExpressions.get(i).accept(this));
        }
        return new Summarization(this.getSummarizationKind(sqmSummarization.getKind()), expressions);
    }
    
    private Summarization.Kind getSummarizationKind(final SqmSummarization.Kind kind) {
        switch (kind) {
            case CUBE: {
                return Summarization.Kind.CUBE;
            }
            case ROLLUP: {
                return Summarization.Kind.ROLLUP;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported summarization: " + kind);
            }
        }
    }
    
    @Override
    public Expression visitEntityTypeLiteralExpression(final SqmLiteralEntityType<?> sqmExpression) {
        final EntityDomainType<?> nodeType = sqmExpression.getNodeType();
        final EntityPersister mappingDescriptor = this.creationContext.getSessionFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(nodeType.getHibernateEntityName());
        return new EntityTypeLiteral(mappingDescriptor);
    }
    
    @Override
    public Object visitEmbeddableTypeLiteralExpression(final SqmLiteralEmbeddableType<?> expression) {
        final BasicType<?> basicType = (BasicType)expression.getNodeType();
        return new EmbeddableTypeLiteral(expression.getEmbeddableDomainType(), basicType);
    }
    
    @Override
    public Expression visitAnyDiscriminatorTypeValueExpression(final SqmAnyDiscriminatorValue<?> expression) {
        final BasicType<?> domainType = expression.getDomainType();
        return new QueryLiteral<Object>(domainType.convertToRelationalValue(expression.getEntityValue().getJavaType()), domainType);
    }
    
    @Override
    public Expression visitParameterizedEntityTypeExpression(final SqmParameterizedEntityType<?> sqmExpression) {
        assert this.resolveInferredType() instanceof EntityDiscriminatorMapping;
        return (Expression)sqmExpression.getDiscriminatorSource().accept(this);
    }
    
    @Override
    public Object visitEnumLiteral(final SqmEnumLiteral<?> sqmEnumLiteral) {
        final MappingModelExpressible<?> inferred = this.resolveInferredType();
        SqlExpressible inferredType;
        if (inferred instanceof PluralAttributeMapping) {
            final CollectionPart elementDescriptor = ((PluralAttributeMapping)inferred).getElementDescriptor();
            if (elementDescriptor instanceof BasicValuedCollectionPart) {
                inferredType = (BasicValuedCollectionPart)elementDescriptor;
            }
            else {
                inferredType = null;
            }
        }
        else if (inferred instanceof BasicValuedMapping) {
            inferredType = (BasicValuedMapping)inferred;
        }
        else {
            inferredType = null;
        }
        if (inferredType != null) {
            return new QueryLiteral(inferredType.getJdbcMapping().convertToRelationalValue(sqmEnumLiteral.getEnumValue()), inferredType);
        }
        return queryLiteral(sqmEnumLiteral, this.getTypeConfiguration());
    }
    
    private static <T extends Enum<T>> QueryLiteral<T> queryLiteral(final SqmEnumLiteral<T> sqmEnumLiteral, final TypeConfiguration typeConfiguration) {
        return new QueryLiteral<T>(sqmEnumLiteral.getEnumValue(), new BasicTypeImpl<Object>(sqmEnumLiteral.getExpressibleJavaType(), typeConfiguration.getJdbcTypeRegistry().getDescriptor(5)));
    }
    
    @Override
    public Object visitFieldLiteral(final SqmFieldLiteral<?> sqmFieldLiteral) {
        final BasicValuedMapping valueMapping = (BasicValuedMapping)this.determineValueMapping(sqmFieldLiteral);
        final Object value = sqmFieldLiteral.getValue();
        final BasicValueConverter converter = valueMapping.getJdbcMapping().getValueConverter();
        return new QueryLiteral((converter != null) ? this.sqlLiteralValue(converter, value) : value, valueMapping);
    }
    
    @Override
    public Predicate visitNestedTopLevelPredicate(final SqmPredicate predicate) {
        Map<TableGroup, Map<String, EntityNameUse>> originalConjunctTableGroupTreatUsages;
        if (this.tableGroupEntityNameUses.isEmpty()) {
            originalConjunctTableGroupTreatUsages = null;
        }
        else {
            originalConjunctTableGroupTreatUsages = new IdentityHashMap<TableGroup, Map<String, EntityNameUse>>(this.tableGroupEntityNameUses);
        }
        this.tableGroupEntityNameUses.clear();
        this.inferrableTypeAccessStack.push(this::getBooleanType);
        final Predicate result = predicate.accept(this);
        this.inferrableTypeAccessStack.pop();
        final Predicate finalPredicate = SqlAstTreeHelper.combinePredicates(result, this.consumeConjunctTreatTypeRestrictions());
        if (originalConjunctTableGroupTreatUsages != null) {
            for (final Map.Entry<TableGroup, Map<String, EntityNameUse>> entry : originalConjunctTableGroupTreatUsages.entrySet()) {
                final Map<String, EntityNameUse> entityNameUses = this.tableGroupEntityNameUses.putIfAbsent(entry.getKey(), entry.getValue());
                if (entityNameUses != null && entityNameUses != entry.getValue()) {
                    for (final Map.Entry<String, EntityNameUse> useEntry : entry.getValue().entrySet()) {
                        final EntityNameUse currentUseKind = entityNameUses.get(useEntry.getKey());
                        if (currentUseKind == null) {
                            entityNameUses.put(useEntry.getKey(), useEntry.getValue());
                        }
                        else {
                            entityNameUses.put(useEntry.getKey(), useEntry.getValue().stronger(currentUseKind));
                        }
                    }
                }
            }
        }
        return finalPredicate;
    }
    
    @Override
    public GroupedPredicate visitGroupedPredicate(final SqmGroupedPredicate predicate) {
        return new GroupedPredicate(predicate.getSubPredicate().accept(this));
    }
    
    @Override
    public Junction visitJunctionPredicate(final SqmJunctionPredicate predicate) {
        if (predicate.getOperator() == ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate.BooleanOperator.AND) {
            final List<Predicate> predicates = new ArrayList<Predicate>(predicate.getPredicates().size());
            for (final SqmPredicate subPredicate : predicate.getPredicates()) {
                predicates.add(subPredicate.accept(this));
            }
            return new Junction(Junction.Nature.CONJUNCTION, predicates, this.getBooleanType());
        }
        final Junction disjunction = new Junction(Junction.Nature.DISJUNCTION, new ArrayList<Predicate>(predicate.getPredicates().size()), this.getBooleanType());
        final Map<TableGroup, Map<String, EntityNameUse>> previousTableGroupEntityNameUses = new IdentityHashMap<TableGroup, Map<String, EntityNameUse>>(this.tableGroupEntityNameUses);
        Map<TableGroup, Map<String, EntityNameUse>>[] disjunctEntityNameUsesArray = null;
        Map<TableGroup, Map<String, EntityNameUse>> entityNameUsesToPropagate = null;
        List<TableGroup> treatedTableGroups = null;
        List<TableGroup> filteredTableGroups = null;
        final List<SqmPredicate> predicates2 = predicate.getPredicates();
        for (int i = 0; i < predicates2.size(); ++i) {
            this.tableGroupEntityNameUses.clear();
            disjunction.add(predicates2.get(i).accept(this));
            if (!this.tableGroupEntityNameUses.isEmpty()) {
                if (disjunctEntityNameUsesArray == null) {
                    disjunctEntityNameUsesArray = new Map[predicate.getPredicates().size()];
                    entityNameUsesToPropagate = new IdentityHashMap<TableGroup, Map<String, EntityNameUse>>(previousTableGroupEntityNameUses);
                }
                if (i == 0) {
                    for (final Map.Entry<TableGroup, Map<String, EntityNameUse>> entry : this.tableGroupEntityNameUses.entrySet()) {
                        if (entry.getValue().containsValue(EntityNameUse.TREAT) || entry.getValue().containsValue(EntityNameUse.OPTIONAL_TREAT)) {
                            if (treatedTableGroups == null) {
                                treatedTableGroups = new ArrayList<TableGroup>(1);
                            }
                            treatedTableGroups.add(entry.getKey());
                        }
                        if (entry.getValue().containsValue(EntityNameUse.FILTER)) {
                            if (filteredTableGroups == null) {
                                filteredTableGroups = new ArrayList<TableGroup>(1);
                            }
                            filteredTableGroups.add(entry.getKey());
                        }
                    }
                }
                List<TableGroup> missingTableGroupFilters;
                if (filteredTableGroups == null || i == 0) {
                    missingTableGroupFilters = Collections.emptyList();
                }
                else {
                    missingTableGroupFilters = new ArrayList<TableGroup>(filteredTableGroups);
                }
                List<TableGroup> missingTableGroupTreats;
                if (treatedTableGroups == null || i == 0) {
                    missingTableGroupTreats = Collections.emptyList();
                }
                else {
                    missingTableGroupTreats = new ArrayList<TableGroup>(treatedTableGroups);
                }
                final Iterator<Map.Entry<TableGroup, Map<String, EntityNameUse>>> iterator = this.tableGroupEntityNameUses.entrySet().iterator();
                while (iterator.hasNext()) {
                    final Map.Entry<TableGroup, Map<String, EntityNameUse>> entry2 = iterator.next();
                    final TableGroup tableGroup = entry2.getKey();
                    final Map<String, EntityNameUse> entityNameUses = entityNameUsesToPropagate.computeIfAbsent(tableGroup, k -> new HashMap());
                    if (this.getFromClauseAccess().findTableGroup(tableGroup.getNavigablePath()) == null) {
                        previousTableGroupEntityNameUses.put(tableGroup, entry2.getValue());
                        if (treatedTableGroups != null) {
                            treatedTableGroups.remove(tableGroup);
                        }
                        if (filteredTableGroups != null) {
                            filteredTableGroups.remove(tableGroup);
                        }
                        iterator.remove();
                    }
                    else {
                        boolean downgradeTreatUses;
                        boolean downgradeFilterUses;
                        if (i == 0) {
                            downgradeTreatUses = false;
                            downgradeFilterUses = false;
                        }
                        else {
                            downgradeTreatUses = !missingTableGroupTreats.contains(tableGroup);
                            downgradeFilterUses = !missingTableGroupFilters.contains(tableGroup);
                        }
                        for (final Map.Entry<String, EntityNameUse> useEntry : entry2.getValue().entrySet()) {
                            final EntityNameUse.UseKind useKind = useEntry.getValue().getKind();
                            final EntityNameUse currentUseKind = entityNameUses.get(useEntry.getKey());
                            EntityNameUse unionEntityNameUse;
                            if (useKind == EntityNameUse.UseKind.TREAT) {
                                if (downgradeTreatUses) {
                                    unionEntityNameUse = EntityNameUse.EXPRESSION;
                                }
                                else {
                                    unionEntityNameUse = useEntry.getValue();
                                    missingTableGroupTreats.remove(tableGroup);
                                }
                            }
                            else if (useKind == EntityNameUse.UseKind.FILTER) {
                                if (downgradeFilterUses) {
                                    unionEntityNameUse = EntityNameUse.EXPRESSION;
                                }
                                else {
                                    unionEntityNameUse = useEntry.getValue();
                                    missingTableGroupFilters.remove(tableGroup);
                                }
                            }
                            else {
                                unionEntityNameUse = useEntry.getValue();
                            }
                            if (currentUseKind == null) {
                                entityNameUses.put(useEntry.getKey(), unionEntityNameUse);
                            }
                            else {
                                entityNameUses.put(useEntry.getKey(), unionEntityNameUse.stronger(currentUseKind));
                            }
                        }
                    }
                }
                for (final TableGroup missingTableGroupTreat : missingTableGroupTreats) {
                    treatedTableGroups.remove(missingTableGroupTreat);
                    final Map<String, EntityNameUse> entityNameUses = entityNameUsesToPropagate.get(missingTableGroupTreat);
                    for (final Map.Entry<String, EntityNameUse> entry3 : entityNameUses.entrySet()) {
                        if (entry3.getValue().getKind() == EntityNameUse.UseKind.TREAT) {
                            entry3.setValue(EntityNameUse.EXPRESSION);
                        }
                    }
                }
                for (final TableGroup missingTableGroupFilter : missingTableGroupFilters) {
                    filteredTableGroups.remove(missingTableGroupFilter);
                    final Map<String, EntityNameUse> entityNameUses = entityNameUsesToPropagate.get(missingTableGroupFilter);
                    for (final Map.Entry<String, EntityNameUse> entry3 : entityNameUses.entrySet()) {
                        if (entry3.getValue() == EntityNameUse.FILTER) {
                            entry3.setValue(EntityNameUse.EXPRESSION);
                        }
                    }
                }
                disjunctEntityNameUsesArray[i] = new IdentityHashMap<TableGroup, Map<String, EntityNameUse>>(this.tableGroupEntityNameUses);
            }
            else {
                if (treatedTableGroups != null) {
                    treatedTableGroups = null;
                    for (final Map<String, EntityNameUse> entityNameUses2 : entityNameUsesToPropagate.values()) {
                        for (final Map.Entry<String, EntityNameUse> entry4 : entityNameUses2.entrySet()) {
                            if (entry4.getValue().getKind() == EntityNameUse.UseKind.TREAT) {
                                entry4.setValue(EntityNameUse.EXPRESSION);
                            }
                        }
                    }
                }
                if (filteredTableGroups != null) {
                    filteredTableGroups = null;
                    for (final Map<String, EntityNameUse> entityNameUses2 : entityNameUsesToPropagate.values()) {
                        for (final Map.Entry<String, EntityNameUse> entry4 : entityNameUses2.entrySet()) {
                            if (entry4.getValue() == EntityNameUse.FILTER) {
                                entry4.setValue(EntityNameUse.EXPRESSION);
                            }
                        }
                    }
                }
            }
        }
        if (disjunctEntityNameUsesArray == null) {
            this.tableGroupEntityNameUses.putAll(previousTableGroupEntityNameUses);
            return disjunction;
        }
        if (!this.tableGroupEntityNameUses.isEmpty()) {
            final Iterator<Map.Entry<TableGroup, Map<String, EntityNameUse>>> iterator2 = this.tableGroupEntityNameUses.entrySet().iterator();
            while (iterator2.hasNext()) {
                final Map.Entry<TableGroup, Map<String, EntityNameUse>> entry5 = iterator2.next();
                final Map<String, EntityNameUse> intersected = new HashMap<String, EntityNameUse>(entry5.getValue());
                entry5.setValue(intersected);
                boolean remove = false;
                for (final Map<TableGroup, Map<String, EntityNameUse>> conjunctTreatUsages : disjunctEntityNameUsesArray) {
                    final Map<String, EntityNameUse> entityNames;
                    if (conjunctTreatUsages == null || (entityNames = conjunctTreatUsages.get(entry5.getKey())) == null) {
                        remove = true;
                        break;
                    }
                    final Iterator<Map.Entry<String, EntityNameUse>> intersectedIter = intersected.entrySet().iterator();
                    while (intersectedIter.hasNext()) {
                        final Map.Entry<String, EntityNameUse> intersectedEntry = intersectedIter.next();
                        final EntityNameUse intersectedUseKind = intersectedEntry.getValue();
                        final EntityNameUse useKind2 = entityNames.get(intersectedEntry.getKey());
                        if (useKind2 == null) {
                            intersectedIter.remove();
                        }
                        else {
                            intersectedEntry.setValue(intersectedUseKind.weaker(useKind2));
                        }
                    }
                    if (intersected.isEmpty()) {
                        remove = true;
                        break;
                    }
                    entityNames.keySet().removeAll(intersected.keySet());
                    if (entityNames.isEmpty()) {
                        conjunctTreatUsages.remove(entry5.getKey());
                    }
                }
                if (remove) {
                    entityNameUsesToPropagate.remove(entry5.getKey());
                    iterator2.remove();
                }
            }
        }
        else {
            entityNameUsesToPropagate.clear();
        }
        for (int i = 0; i < disjunctEntityNameUsesArray.length; ++i) {
            final Map<TableGroup, Map<String, EntityNameUse>> conjunctTreatUsages2 = disjunctEntityNameUsesArray[i];
            if (conjunctTreatUsages2 != null && !conjunctTreatUsages2.isEmpty()) {
                disjunction.getPredicates().set(i, SqlAstTreeHelper.combinePredicates(this.consumeConjunctTreatTypeRestrictions(conjunctTreatUsages2), disjunction.getPredicates().get(i)));
            }
        }
        this.tableGroupEntityNameUses.clear();
        this.tableGroupEntityNameUses.putAll(previousTableGroupEntityNameUses);
        final Iterator<Map.Entry<TableGroup, Map<String, EntityNameUse>>> iterator14 = entityNameUsesToPropagate.entrySet().iterator();
        while (iterator14.hasNext()) {
            final Map.Entry<TableGroup, Map<String, EntityNameUse>> entry5 = iterator14.next();
            final Map<String, EntityNameUse> entityNameUses2 = this.tableGroupEntityNameUses.putIfAbsent(entry5.getKey(), entry5.getValue());
            if (entityNameUses2 != null && entityNameUses2 != entry5.getValue()) {
                for (final Map.Entry<String, EntityNameUse> useEntry2 : entry5.getValue().entrySet()) {
                    final EntityNameUse currentEntityNameUse = entityNameUses2.get(useEntry2.getKey());
                    if (currentEntityNameUse == null) {
                        entityNameUses2.put(useEntry2.getKey(), useEntry2.getValue());
                    }
                    else {
                        entityNameUses2.put(useEntry2.getKey(), useEntry2.getValue().stronger(currentEntityNameUse));
                    }
                }
            }
        }
        return disjunction;
    }
    
    @Override
    public Predicate visitMemberOfPredicate(final SqmMemberOfPredicate predicate) {
        final SqmPath<?> pluralPath = predicate.getPluralPath();
        this.prepareReusablePath(pluralPath, () -> null);
        final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)this.determineValueMapping(pluralPath);
        this.inferrableTypeAccessStack.push(() -> pluralAttributeMapping);
        Expression lhs;
        try {
            lhs = predicate.getLeftHandExpression().accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
        final FromClauseAccess parentFromClauseAccess = this.getFromClauseAccess();
        final QuerySpec queryPart;
        final QuerySpec subQuerySpec = queryPart = new QuerySpec(false);
        final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
        final Stack<Clause> currentClauseStack = this.currentClauseStack;
        Objects.requireNonNull(currentClauseStack);
        this.pushProcessingState(new SqlAstQueryPartProcessingStateImpl(queryPart, currentProcessingState, this, (Supplier<Clause>)currentClauseStack::getCurrent, false));
        try {
            final TableGroup tableGroup = pluralAttributeMapping.createRootTableGroup(true, pluralPath.getNavigablePath(), null, null, () -> {
                Objects.requireNonNull(subQuerySpec);
                return subQuerySpec::applyPredicate;
            }, this);
            final PluralAttributeMapping pluralAttributeMapping2 = pluralAttributeMapping;
            final QuerySpec obj = subQuerySpec;
            Objects.requireNonNull(obj);
            pluralAttributeMapping2.applyBaseRestrictions(obj::applyPredicate, tableGroup, true, this.getLoadQueryInfluencers().getEnabledFilters(), false, null, this);
            this.getFromClauseAccess().registerTableGroup(pluralPath.getNavigablePath(), tableGroup);
            this.registerPluralTableGroupParts(tableGroup);
            subQuerySpec.getFromClause().addRoot(tableGroup);
            pluralAttributeMapping.getElementDescriptor().getInclusionCheckPart().applySqlSelections(pluralPath.getNavigablePath(), tableGroup, this);
            subQuerySpec.applyPredicate(pluralAttributeMapping.getKeyDescriptor().generateJoinPredicate(parentFromClauseAccess.findTableGroup(pluralPath.getNavigablePath().getParent()), tableGroup, this));
        }
        finally {
            this.popProcessingStateStack();
        }
        return new InSubQueryPredicate(lhs, new SelectStatement(subQuerySpec), predicate.isNegated(), this.getBooleanType());
    }
    
    @Override
    public NegatedPredicate visitNegatedPredicate(final SqmNegatedPredicate predicate) {
        return new NegatedPredicate(predicate.getWrappedPredicate().accept(this));
    }
    
    @Override
    public ComparisonPredicate visitComparisonPredicate(final SqmComparisonPredicate predicate) {
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(predicate.getRightHandExpression(), fromClauseIndex));
        Expression lhs;
        try {
            lhs = predicate.getLeftHandExpression().accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(predicate.getLeftHandExpression(), fromClauseIndex));
        Expression rhs;
        try {
            rhs = predicate.getRightHandExpression().accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
        final ComparisonOperator sqmOperator = predicate.isNegated() ? predicate.getSqmOperator().negated() : predicate.getSqmOperator();
        this.handleTypeComparison(lhs, rhs, sqmOperator == ComparisonOperator.EQUAL);
        return new ComparisonPredicate(lhs, sqmOperator, rhs, this.getBooleanType());
    }
    
    private void handleTypeComparison(final Expression lhs, final Expression rhs, final boolean inclusive) {
        DiscriminatorPathInterpretation<?> typeExpression;
        EntityTypeLiteral literalExpression;
        if (lhs instanceof DiscriminatorPathInterpretation) {
            typeExpression = (DiscriminatorPathInterpretation)lhs;
            literalExpression = ((rhs instanceof EntityTypeLiteral) ? ((EntityTypeLiteral)rhs) : null);
        }
        else {
            if (!(rhs instanceof DiscriminatorPathInterpretation)) {
                return;
            }
            typeExpression = (DiscriminatorPathInterpretation)rhs;
            literalExpression = ((lhs instanceof EntityTypeLiteral) ? ((EntityTypeLiteral)lhs) : null);
        }
        this.handleTypeComparison(typeExpression, (literalExpression != null) ? Collections.singletonList(literalExpression) : null, inclusive);
    }
    
    private void handleTypeComparison(final DiscriminatorPathInterpretation<?> typeExpression, final List<EntityTypeLiteral> literalExpressions, final boolean inclusive) {
        final TableGroup tableGroup = this.getFromClauseIndex().getTableGroup(typeExpression.getNavigablePath().getParent());
        final MappingType partMappingType = tableGroup.getModelPart().getPartMappingType();
        if (!(partMappingType instanceof EntityMappingType)) {
            return;
        }
        final EntityMappingType entityMappingType = (EntityMappingType)partMappingType;
        if (entityMappingType.getDiscriminatorMapping().hasPhysicalColumn()) {
            this.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, entityMappingType.getRootEntityDescriptor().getEntityName());
        }
        else if (literalExpressions == null) {
            this.registerEntityNameUsage(tableGroup, EntityNameUse.FILTER, entityMappingType.getEntityName());
            for (final EntityMappingType subMappingType : entityMappingType.getSubMappingTypes()) {
                this.registerEntityNameUsage(tableGroup, EntityNameUse.FILTER, subMappingType.getEntityName());
            }
        }
        else if (inclusive) {
            for (final EntityTypeLiteral literalExpr : literalExpressions) {
                this.registerEntityNameUsage(tableGroup, EntityNameUse.FILTER, literalExpr.getEntityTypeDescriptor().getEntityName());
            }
        }
        else {
            final Set<String> excludedEntityNames = new HashSet<String>(entityMappingType.getSubMappingTypes().size());
            for (final EntityTypeLiteral literalExpr2 : literalExpressions) {
                excludedEntityNames.add(literalExpr2.getEntityTypeDescriptor().getEntityName());
            }
            if (!excludedEntityNames.contains(entityMappingType.getEntityName())) {
                this.registerEntityNameUsage(tableGroup, EntityNameUse.FILTER, entityMappingType.getEntityName());
            }
            for (final EntityMappingType subMappingType2 : entityMappingType.getSubMappingTypes()) {
                if (!excludedEntityNames.contains(subMappingType2.getEntityName())) {
                    this.registerEntityNameUsage(tableGroup, EntityNameUse.FILTER, subMappingType2.getEntityName());
                }
            }
        }
    }
    
    @Override
    public Object visitIsEmptyPredicate(final SqmEmptinessPredicate predicate) {
        this.prepareReusablePath(predicate.getPluralPath(), () -> null);
        final QuerySpec subQuerySpec = new QuerySpec(false, 1);
        final FromClauseAccess parentFromClauseAccess = this.getFromClauseAccess();
        final QuerySpec queryPart = subQuerySpec;
        final SqlAstProcessingState currentProcessingState = this.getCurrentProcessingState();
        final Stack<Clause> currentClauseStack = this.currentClauseStack;
        Objects.requireNonNull(currentClauseStack);
        final SqlAstQueryPartProcessingStateImpl subQueryState = new SqlAstQueryPartProcessingStateImpl(queryPart, currentProcessingState, this, (Supplier<Clause>)currentClauseStack::getCurrent, true);
        this.pushProcessingState(subQueryState);
        try {
            final SqmPluralValuedSimplePath<?> sqmPluralPath = predicate.getPluralPath();
            final NavigablePath pluralPathNavPath = sqmPluralPath.getNavigablePath();
            final NavigablePath parentNavPath = pluralPathNavPath.getParent();
            assert parentNavPath != null;
            final TableGroup parentTableGroup = parentFromClauseAccess.getTableGroup(parentNavPath);
            final SqlAliasBase sqlAliasBase = this.sqlAliasBaseManager.createSqlAliasBase(parentTableGroup.getGroupAlias());
            final TableGroup correlatedTableGroup = parentTableGroup;
            final SqlAliasBase sqlAliasBase2 = sqlAliasBase;
            final QuerySpec querySpec = subQuerySpec;
            final QuerySpec obj = subQuerySpec;
            Objects.requireNonNull(obj);
            final TableGroup tableGroup = new CorrelatedTableGroup(correlatedTableGroup, sqlAliasBase2, querySpec, obj::applyPredicate, this.creationContext.getSessionFactory());
            subQueryState.getSqlAstCreationState().getFromClauseAccess().registerTableGroup(parentNavPath, tableGroup);
            this.registerPluralTableGroupParts(tableGroup);
            final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)this.visitPluralValuedPath(sqmPluralPath).getExpressionType();
            tableGroup.addTableGroupJoin(pluralAttributeMapping.createTableGroupJoin(pluralPathNavPath, tableGroup, sqmPluralPath.getExplicitAlias(), null, SqlAstJoinType.INNER, false, false, this));
            final ForeignKeyDescriptor collectionKeyDescriptor = pluralAttributeMapping.getKeyDescriptor();
            final int jdbcTypeCount = collectionKeyDescriptor.getJdbcTypeCount();
            assert jdbcTypeCount > 0;
            final JdbcLiteral<Integer> jdbcLiteral = new JdbcLiteral<Integer>(1, this.basicType(Integer.class));
            subQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(jdbcLiteral));
            return new ExistsPredicate(subQuerySpec, !predicate.isNegated(), this.getBooleanType());
        }
        finally {
            this.popProcessingStateStack();
        }
    }
    
    @Override
    public BetweenPredicate visitBetweenPredicate(final SqmBetweenPredicate predicate) {
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        this.inferrableTypeAccessStack.push(() -> NullnessHelper.coalesceSuppliedValues(() -> this.determineValueMapping(predicate.getLowerBound(), fromClauseIndex), () -> this.determineValueMapping(predicate.getUpperBound(), fromClauseIndex)));
        Expression expression;
        try {
            expression = predicate.getExpression().accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
        this.inferrableTypeAccessStack.push(() -> NullnessHelper.coalesceSuppliedValues(() -> this.determineValueMapping(predicate.getExpression(), fromClauseIndex), () -> this.determineValueMapping(predicate.getUpperBound(), fromClauseIndex)));
        Expression lowerBound;
        try {
            lowerBound = predicate.getLowerBound().accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
        this.inferrableTypeAccessStack.push(() -> NullnessHelper.coalesceSuppliedValues(() -> this.determineValueMapping(predicate.getExpression(), fromClauseIndex), () -> this.determineValueMapping(predicate.getLowerBound(), fromClauseIndex)));
        Expression upperBound;
        try {
            upperBound = predicate.getUpperBound().accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
        return new BetweenPredicate(expression, lowerBound, upperBound, predicate.isNegated(), this.getBooleanType());
    }
    
    @Override
    public LikePredicate visitLikePredicate(final SqmLikePredicate predicate) {
        return new LikePredicate(this.visitWithInferredType(predicate.getMatchExpression(), predicate.getPattern()), this.visitWithInferredType(predicate.getPattern(), predicate.getMatchExpression()), (predicate.getEscapeCharacter() == null) ? null : ((Expression)this.visitWithInferredType((SqmVisitableNode)predicate.getEscapeCharacter(), () -> this.basicType(Character.class))), predicate.isNegated(), predicate.isCaseSensitive(), this.getBooleanType());
    }
    
    @Override
    public NullnessPredicate visitIsNullPredicate(final SqmNullnessPredicate predicate) {
        final SqmExpression<?> sqmExpression = predicate.getExpression();
        Expression expression;
        if (sqmExpression instanceof SqmEntityValuedSimplePath) {
            final SqmEntityValuedSimplePath<?> entityValuedPath = (SqmEntityValuedSimplePath)sqmExpression;
            this.inferrableTypeAccessStack.push(() -> this.basicType(Object.class));
            expression = this.withTreatRestriction(this.prepareReusablePath(entityValuedPath, this.fromClauseIndexStack.getCurrent(), () -> EntityValuedPathInterpretation.from((SqmEntityValuedSimplePath<Object>)entityValuedPath, this.getInferredValueMapping(), this), true), entityValuedPath);
            this.inferrableTypeAccessStack.pop();
        }
        else {
            expression = (Expression)this.visitWithInferredType((SqmVisitableNode)predicate.getExpression(), () -> this.basicType(Object.class));
        }
        return new NullnessPredicate(expression, predicate.isNegated(), this.getBooleanType());
    }
    
    @Override
    public Object visitIsTruePredicate(final SqmTruthnessPredicate predicate) {
        return new ThruthnessPredicate((Expression)this.visitWithInferredType((SqmVisitableNode)predicate.getExpression(), () -> this.basicType(Boolean.class)), predicate.getBooleanValue(), predicate.isNegated(), this.getBooleanType());
    }
    
    @Override
    public Predicate visitInListPredicate(final SqmInListPredicate<?> predicate) {
        if (predicate.getListExpressions().size() == 1) {
            final SqmExpression<?> sqmExpression = (SqmExpression<?>)predicate.getListExpressions().get(0);
            if (sqmExpression instanceof SqmParameter) {
                final SqmParameter<?> sqmParameter = (SqmParameter)sqmExpression;
                if (sqmParameter.allowMultiValuedBinding()) {
                    final InListPredicate specialCase = this.processInListWithSingleParameter(predicate, sqmParameter);
                    if (specialCase != null) {
                        this.handleTypeComparison(specialCase);
                        return specialCase;
                    }
                }
            }
        }
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        this.inferrableTypeAccessStack.push(() -> {
            predicate.getListExpressions().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final SqmExpression<?> listExpression = iterator2.next();
                final MappingModelExpressible<?> mapping = this.determineValueMapping(listExpression, fromClauseIndex);
                if (mapping != null) {
                    return mapping;
                }
            }
            return null;
        });
        Expression testExpression;
        try {
            testExpression = predicate.getTestExpression().accept(this);
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
        final InListPredicate inPredicate = new InListPredicate(testExpression, predicate.isNegated(), this.getBooleanType());
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(predicate.getTestExpression(), fromClauseIndex));
        try {
            for (final SqmExpression<?> expression : predicate.getListExpressions()) {
                inPredicate.addExpression(expression.accept(this));
            }
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
        this.handleTypeComparison(inPredicate);
        return inPredicate;
    }
    
    private void handleTypeComparison(final InListPredicate inPredicate) {
        final Expression testExpression = inPredicate.getTestExpression();
        if (testExpression instanceof DiscriminatorPathInterpretation) {
            final DiscriminatorPathInterpretation<?> typeExpression = (DiscriminatorPathInterpretation<?>)testExpression;
            boolean containsNonLiteral = false;
            for (final Expression listExpression : inPredicate.getListExpressions()) {
                if (!(listExpression instanceof EntityTypeLiteral)) {
                    containsNonLiteral = true;
                    break;
                }
            }
            this.handleTypeComparison(typeExpression, (List<EntityTypeLiteral>)(containsNonLiteral ? null : inPredicate.getListExpressions()), !inPredicate.isNegated());
        }
    }
    
    private InListPredicate processInListWithSingleParameter(final SqmInListPredicate<?> sqmPredicate, final SqmParameter<?> sqmParameter) {
        assert sqmParameter.allowMultiValuedBinding();
        if (sqmParameter instanceof JpaCriteriaParameter) {
            return this.processInSingleCriteriaParameter(sqmPredicate, (JpaCriteriaParameter)sqmParameter);
        }
        return this.processInSingleHqlParameter(sqmPredicate, sqmParameter);
    }
    
    private InListPredicate processInSingleHqlParameter(final SqmInListPredicate<?> sqmPredicate, final SqmParameter<?> sqmParameter) {
        final QueryParameterImplementor<?> domainParam = this.domainParameterXref.getQueryParameter(sqmParameter);
        final QueryParameterBinding<?> domainParamBinding = this.domainParameterBindings.getBinding(domainParam);
        if (!domainParamBinding.isMultiValued()) {
            return null;
        }
        return this.processInSingleParameter(sqmPredicate, sqmParameter, domainParam, domainParamBinding);
    }
    
    private InListPredicate processInSingleCriteriaParameter(final SqmInListPredicate<?> sqmPredicate, final JpaCriteriaParameter<?> jpaCriteriaParameter) {
        assert jpaCriteriaParameter.allowsMultiValuedBinding();
        final QueryParameterBinding<?> domainParamBinding = this.domainParameterBindings.getBinding(jpaCriteriaParameter);
        if (!domainParamBinding.isMultiValued()) {
            return null;
        }
        final SqmJpaCriteriaParameterWrapper<?> sqmWrapper = this.jpaCriteriaParamResolutions.get(jpaCriteriaParameter);
        return this.processInSingleParameter(sqmPredicate, sqmWrapper, jpaCriteriaParameter, domainParamBinding);
    }
    
    private InListPredicate processInSingleParameter(final SqmInListPredicate<?> sqmPredicate, final SqmParameter<?> sqmParameter, final QueryParameterImplementor<?> domainParam, final QueryParameterBinding<?> domainParamBinding) {
        final Iterator<?> iterator = domainParamBinding.getBindValues().iterator();
        final InListPredicate inListPredicate = new InListPredicate(sqmPredicate.getTestExpression().accept(this), sqmPredicate.isNegated(), this.getBooleanType());
        final FromClauseIndex fromClauseIndex = this.fromClauseIndexStack.getCurrent();
        if (!iterator.hasNext()) {
            domainParamBinding.setType(this.determineValueMapping(sqmPredicate.getTestExpression(), fromClauseIndex));
            return inListPredicate;
        }
        this.inferrableTypeAccessStack.push(() -> this.determineValueMapping(sqmPredicate.getTestExpression(), fromClauseIndex));
        try {
            inListPredicate.addExpression(this.consumeSingleSqmParameter(sqmParameter));
            iterator.next();
            while (iterator.hasNext()) {
                iterator.next();
                final SqmParameter<?> sqmParamToConsume = sqmParameter.copy();
                this.domainParameterXref.addExpansion(domainParam, sqmParameter, sqmParamToConsume);
                inListPredicate.addExpression(this.consumeSingleSqmParameter(sqmParamToConsume));
            }
            return inListPredicate;
        }
        finally {
            this.inferrableTypeAccessStack.pop();
        }
    }
    
    @Override
    public InSubQueryPredicate visitInSubQueryPredicate(final SqmInSubQueryPredicate<?> predicate) {
        return new InSubQueryPredicate(this.visitWithInferredType(predicate.getTestExpression(), predicate.getSubQueryExpression()), this.visitWithInferredType(predicate.getSubQueryExpression(), predicate.getTestExpression()), predicate.isNegated(), this.getBooleanType());
    }
    
    private JdbcMappingContainer getBooleanType() {
        return this.getTypeConfiguration().getBasicTypeForJavaType(Boolean.class);
    }
    
    @Override
    public Object visitBooleanExpressionPredicate(final SqmBooleanExpressionPredicate predicate) {
        this.inferrableTypeAccessStack.push(this::getBooleanType);
        final Expression booleanExpression = predicate.getBooleanExpression().accept(this);
        this.inferrableTypeAccessStack.pop();
        if (booleanExpression instanceof SelfRenderingExpression) {
            final Predicate sqlPredicate = new SelfRenderingPredicate((SelfRenderingExpression)booleanExpression);
            if (predicate.isNegated()) {
                return new NegatedPredicate(sqlPredicate);
            }
            return sqlPredicate;
        }
        else {
            final JdbcMapping jdbcMapping = booleanExpression.getExpressionType().getJdbcMapping(0);
            if (jdbcMapping.getValueConverter() != null) {
                return new ComparisonPredicate(booleanExpression, ComparisonOperator.EQUAL, new JdbcLiteral<Object>(jdbcMapping.convertToRelationalValue(!predicate.isNegated()), jdbcMapping));
            }
            return new BooleanExpressionPredicate(booleanExpression, predicate.isNegated(), this.getBooleanType());
        }
    }
    
    @Override
    public Object visitExistsPredicate(final SqmExistsPredicate predicate) {
        this.inferrableTypeAccessStack.push(() -> null);
        final SelectStatement selectStatement = predicate.getExpression().accept(this);
        this.inferrableTypeAccessStack.pop();
        return new ExistsPredicate(selectStatement, predicate.isNegated(), this.getBooleanType());
    }
    
    @Override
    public SqlAstCreationState getSqlAstCreationState() {
        return this;
    }
    
    @Override
    public Object visitFullyQualifiedClass(final Class<?> namedClass) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object visitAsWrapperExpression(final AsWrapperSqmExpression<?> sqmExpression) {
        return new AsWrappedExpression(sqmExpression.getExpression().accept(this), (BasicType<Object>)sqmExpression.getNodeType());
    }
    
    @Override
    public Fetch visitIdentifierFetch(final EntityResultGraphNode fetchParent) {
        final EntityIdentifierMapping identifierMapping = fetchParent.getReferencedMappingContainer().getIdentifierMapping();
        return this.createFetch(fetchParent, (Fetchable)identifierMapping, false);
    }
    
    private Fetch createFetch(final FetchParent fetchParent, final Fetchable fetchable, final Boolean isKeyFetchable) {
        if (!fetchable.isSelectable()) {
            return null;
        }
        final NavigablePath resolvedNavigablePath = fetchParent.resolveNavigablePath(fetchable);
        final Map.Entry<Integer, List<SqlSelection>> sqlSelectionsToTrack = this.trackedFetchSelectionsForGroup.get(resolvedNavigablePath);
        int sqlSelectionStartIndexForFetch;
        if (sqlSelectionsToTrack != null) {
            final List<SqlSelection> selections = this.currentSqlSelectionCollector().getSelections(sqlSelectionsToTrack.getKey());
            sqlSelectionStartIndexForFetch = selections.size();
        }
        else {
            sqlSelectionStartIndexForFetch = -1;
        }
        FetchTiming fetchTiming = fetchable.getMappedFetchOptions().getTiming();
        boolean joined = false;
        final Integer maxDepth = this.getCreationContext().getMaximumFetchDepth();
        final FromClauseIndex fromClauseIndex = this.getFromClauseIndex();
        final SqmAttributeJoin<?, ?> fetchedJoin = fromClauseIndex.findFetchedJoinByPath(resolvedNavigablePath);
        boolean explicitFetch = false;
        EntityGraphTraversalState.TraversalResult traversalResult = null;
        TableGroup joinedTableGroup = null;
        NavigablePath fetchablePath;
        String alias;
        if (fetchedJoin != null) {
            fetchablePath = fetchedJoin.getNavigablePath();
            assert fromClauseIndex.getTableGroup(fetchedJoin.getNavigablePath()) != null;
            if (fetchedJoin.isFetched()) {
                fetchTiming = FetchTiming.IMMEDIATE;
            }
            joined = true;
            alias = fetchedJoin.getExplicitAlias();
            explicitFetch = true;
            if (this.entityGraphTraversalState != null) {
                traversalResult = this.entityGraphTraversalState.traverse(fetchParent, fetchable, isKeyFetchable);
            }
        }
        else {
            fetchablePath = resolvedNavigablePath;
            alias = null;
            if (!(fetchable instanceof CollectionPart)) {
                if (this.entityGraphTraversalState != null) {
                    traversalResult = this.entityGraphTraversalState.traverse(fetchParent, fetchable, isKeyFetchable);
                    final EntityGraphTraversalState.FetchStrategy fetchStrategy = traversalResult.getFetchStrategy();
                    if (fetchStrategy != null) {
                        fetchTiming = fetchStrategy.getFetchTiming();
                        joined = fetchStrategy.isJoined();
                        if (this.shouldExplicitFetch(maxDepth, fetchable)) {
                            explicitFetch = true;
                        }
                    }
                }
                else if (this.getLoadQueryInfluencers().hasEnabledFetchProfiles()) {
                    final String fetchableRole = fetchable.getNavigableRole().getFullPath();
                    for (final String enabledFetchProfileName : this.getLoadQueryInfluencers().getEnabledFetchProfileNames()) {
                        final FetchProfile enabledFetchProfile = this.getCreationContext().getSessionFactory().getFetchProfile(enabledFetchProfileName);
                        final ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.Fetch profileFetch = enabledFetchProfile.getFetchByRole(fetchableRole);
                        if (profileFetch != null) {
                            fetchTiming = profileFetch.getTiming();
                            joined = (joined || profileFetch.getMethod() == FetchStyle.JOIN);
                            if (this.shouldExplicitFetch(maxDepth, fetchable)) {
                                explicitFetch = true;
                            }
                            if (this.currentBagRole == null || !(fetchable instanceof PluralAttributeMapping)) {
                                continue;
                            }
                            final CollectionClassification collectionClassification = ((PluralAttributeMapping)fetchable).getMappedType().getCollectionSemantics().getCollectionClassification();
                            if (collectionClassification != CollectionClassification.BAG) {
                                continue;
                            }
                            joined = false;
                        }
                    }
                }
            }
            if (maxDepth != null && this.fetchDepth >= maxDepth) {
                joined = false;
            }
            if (joined && fetchable instanceof TableGroupJoinProducer) {
                joinedTableGroup = fromClauseIndex.resolveTableGroup(fetchablePath, np -> {
                    final TableGroup lhs = fromClauseIndex.getTableGroup(fetchParent.getNavigablePath());
                    final TableGroupJoinProducer joinProducer = (TableGroupJoinProducer)fetchable;
                    final TableGroup compatibleTableGroup = lhs.findCompatibleJoinedGroup(joinProducer, joinProducer.getDefaultSqlAstJoinType(lhs));
                    final SqmQueryPart<?> queryPart = this.getCurrentSqmQueryPart();
                    TableGroup tableGroup;
                    if (compatibleTableGroup == null || (queryPart != null && queryPart.getFirstQuerySpec().whereClauseContains(compatibleTableGroup.getNavigablePath(), this))) {
                        final TableGroupJoin tableGroupJoin = joinProducer.createTableGroupJoin(fetchablePath, lhs, alias, null, null, true, false, this);
                        lhs.addTableGroupJoin(tableGroupJoin);
                        tableGroup = tableGroupJoin.getJoinedGroup();
                    }
                    else {
                        tableGroup = compatibleTableGroup;
                    }
                    return tableGroup;
                });
            }
        }
        final boolean incrementFetchDepth = fetchable.incrementFetchDepth();
        try {
            if (incrementFetchDepth) {
                ++this.fetchDepth;
            }
            if (!explicitFetch && !this.isResolvingCircularFetch()) {
                final Fetch biDirectionalFetch = fetchable.resolveCircularFetch(fetchablePath, fetchParent, fetchTiming, this);
                if (biDirectionalFetch != null) {
                    return biDirectionalFetch;
                }
            }
            final Fetch fetch = this.buildFetch(fetchablePath, fetchParent, fetchable, fetchTiming, joined, alias);
            if (sqlSelectionsToTrack != null) {
                final List<SqlSelection> selections2 = this.currentSqlSelectionCollector().getSelections(sqlSelectionsToTrack.getKey());
                sqlSelectionsToTrack.getValue().addAll(selections2.subList(sqlSelectionStartIndexForFetch, selections2.size()));
            }
            if (fetch != null && fetch.getTiming() == FetchTiming.IMMEDIATE && fetchable instanceof TableGroupJoinProducer) {
                if (joinedTableGroup != null) {
                    final TableGroup actualTableGroup = (joinedTableGroup instanceof PluralTableGroup) ? ((PluralTableGroup)joinedTableGroup).getElementTableGroup() : joinedTableGroup;
                    final MappingType mappingType = (actualTableGroup == null) ? null : actualTableGroup.getModelPart().getPartMappingType();
                    if (mappingType instanceof EntityMappingType) {
                        final EntityMappingType entityMappingType = (EntityMappingType)mappingType;
                        this.registerEntityNameUsage(actualTableGroup, EntityNameUse.PROJECTION, entityMappingType.getEntityName(), true);
                        if (entityMappingType.getSuperMappingType() != null) {
                            this.getCurrentClauseStack().push(Clause.FROM);
                            this.registerEntityNameUsage(actualTableGroup, EntityNameUse.TREAT, entityMappingType.getEntityName());
                            this.getCurrentClauseStack().pop();
                        }
                    }
                }
                if (fetchable instanceof PluralAttributeMapping) {
                    final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)fetchable;
                    final CollectionClassification collectionClassification2 = pluralAttributeMapping.getMappedType().getCollectionSemantics().getCollectionClassification();
                    if (collectionClassification2 == CollectionClassification.BAG) {
                        if (this.currentBagRole != null) {
                            throw new MultipleBagFetchException(Arrays.asList(this.currentBagRole, fetchable.getNavigableRole().getNavigableName()));
                        }
                        this.currentBagRole = fetchable.getNavigableRole().getNavigableName();
                    }
                }
            }
            return fetch;
        }
        finally {
            if (incrementFetchDepth) {
                --this.fetchDepth;
            }
            if (this.entityGraphTraversalState != null && traversalResult != null) {
                this.entityGraphTraversalState.backtrack(traversalResult);
            }
        }
    }
    
    @Override
    public <R> R withNestedFetchParent(final FetchParent fetchParent, final Function<FetchParent, R> action) {
        final SqlAstQueryPartProcessingStateImpl processingState = (SqlAstQueryPartProcessingStateImpl)this.getCurrentProcessingState();
        final FetchParent nestingFetchParent = processingState.getNestingFetchParent();
        processingState.setNestingFetchParent(fetchParent);
        final R result = action.apply(fetchParent);
        processingState.setNestingFetchParent(nestingFetchParent);
        return result;
    }
    
    @Override
    public ImmutableFetchList visitFetches(final FetchParent fetchParent) {
        final FetchableContainer referencedMappingContainer = fetchParent.getReferencedMappingContainer();
        final int keySize = referencedMappingContainer.getNumberOfKeyFetchables();
        final int size = referencedMappingContainer.getNumberOfFetchables();
        final ImmutableFetchList.Builder fetches = new ImmutableFetchList.Builder(referencedMappingContainer);
        for (int i = 0; i < keySize; ++i) {
            final Fetch fetch = this.createFetch(fetchParent, referencedMappingContainer.getKeyFetchable(i), true);
            if (fetch != null) {
                fetches.add(fetch);
            }
        }
        for (int i = 0; i < size; ++i) {
            final Fetch fetch = this.createFetch(fetchParent, referencedMappingContainer.getFetchable(i), false);
            if (fetch != null) {
                fetches.add(fetch);
            }
        }
        return fetches.build();
    }
    
    private boolean shouldExplicitFetch(final Integer maxDepth, final Fetchable fetchable) {
        if (maxDepth == null) {
            if (fetchable instanceof ToOneAttributeMapping) {
                return !this.isAssociationKeyVisited(((ToOneAttributeMapping)fetchable).getForeignKeyDescriptor().getAssociationKey());
            }
            if (fetchable instanceof PluralAttributeMapping) {
                return !this.isAssociationKeyVisited(((PluralAttributeMapping)fetchable).getKeyDescriptor().getAssociationKey());
            }
        }
        return true;
    }
    
    private Fetch buildFetch(final NavigablePath fetchablePath, final FetchParent fetchParent, final Fetchable fetchable, final FetchTiming fetchTiming, final boolean joined, final String alias) {
        try {
            return fetchParent.generateFetchableFetch(fetchable, fetchablePath, fetchTiming, joined, alias, this);
        }
        catch (final RuntimeException e) {
            throw new HibernateException(String.format(Locale.ROOT, "Could not generate fetch : %s -> %s", fetchParent.getNavigablePath(), fetchable.getFetchableName()), e);
        }
    }
    
    private void applyOrdering(final TableGroup tableGroup, final PluralAttributeMapping pluralAttributeMapping) {
        if (pluralAttributeMapping.getOrderByFragment() != null) {
            this.applyOrdering(tableGroup, pluralAttributeMapping.getOrderByFragment());
        }
        if (pluralAttributeMapping.getManyToManyOrderByFragment() != null) {
            this.applyOrdering(tableGroup, pluralAttributeMapping.getManyToManyOrderByFragment());
        }
    }
    
    @Override
    public void applyOrdering(final TableGroup tableGroup, final OrderByFragment orderByFragment) {
        if (this.currentQuerySpec().isRoot()) {
            if (this.orderByFragments == null) {
                this.orderByFragments = new ArrayList<Map.Entry<OrderByFragment, TableGroup>>();
            }
            this.orderByFragments.add(new AbstractMap.SimpleEntry<OrderByFragment, TableGroup>(orderByFragment, tableGroup));
        }
    }
    
    @Override
    public <S, M> M resolveMetadata(final S source, final Function<S, M> producer) {
        return (M)this.metadata.computeIfAbsent(new MetadataKey<Object, Object>(source, (Function<Object, Object>)producer), k -> producer.apply(source));
    }
    
    @Override
    public boolean isResolvingCircularFetch() {
        return this.resolvingCircularFetch;
    }
    
    @Override
    public void setResolvingCircularFetch(final boolean resolvingCircularFetch) {
        this.resolvingCircularFetch = resolvingCircularFetch;
    }
    
    @Override
    public ForeignKeyDescriptor.Nature getCurrentlyResolvingForeignKeyPart() {
        return this.currentlyResolvingForeignKeySide;
    }
    
    @Override
    public void setCurrentlyResolvingForeignKeyPart(final ForeignKeyDescriptor.Nature currentlyResolvingForeignKeySide) {
        this.currentlyResolvingForeignKeySide = currentlyResolvingForeignKeySide;
    }
    
    @Override
    public List<Expression> expandSelfRenderingFunctionMultiValueParameter(final SqmParameter<?> sqmParameter) {
        assert sqmParameter.allowMultiValuedBinding();
        final QueryParameterImplementor<?> domainParam = this.domainParameterXref.getQueryParameter(sqmParameter);
        final QueryParameterBinding<?> domainParamBinding = this.domainParameterBindings.getBinding(domainParam);
        final Collection<?> bindValues = domainParamBinding.getBindValues();
        final int bindValuesSize = bindValues.size();
        final List<Expression> result = new ArrayList<Expression>(bindValuesSize);
        boolean first = true;
        for (int i = 0; i < bindValuesSize; ++i) {
            SqmParameter<?> sqmParamToConsume;
            if (first) {
                sqmParamToConsume = sqmParameter;
                first = false;
            }
            else {
                sqmParamToConsume = sqmParameter.copy();
                this.domainParameterXref.addExpansion(domainParam, sqmParameter, sqmParamToConsume);
            }
            final Expression expression = this.consumeSingleSqmParameter(sqmParamToConsume);
            result.add(expression);
        }
        return result;
    }
    
    private static JdbcMappingContainer highestPrecedence(final JdbcMappingContainer type1, final JdbcMappingContainer type2) {
        if (type1 == null) {
            return type2;
        }
        if (type2 == null) {
            return type1;
        }
        if (type1 instanceof ModelPart) {
            return type1;
        }
        if (type2 instanceof ModelPart) {
            return type2;
        }
        return type1;
    }
    
    @Override
    public boolean registerVisitedAssociationKey(final AssociationKey associationKey) {
        return this.visitedAssociationKeys.add(associationKey);
    }
    
    @Override
    public void removeVisitedAssociationKey(final AssociationKey associationKey) {
        this.visitedAssociationKeys.remove(associationKey);
    }
    
    @Override
    public boolean isAssociationKeyVisited(final AssociationKey associationKey) {
        return this.visitedAssociationKeys.contains(associationKey);
    }
    
    @Override
    public boolean isRegisteringVisitedAssociationKeys() {
        return this.creationContext.getMaximumFetchDepth() == null && (this.entityGraphTraversalState != null || this.getLoadQueryInfluencers().hasEnabledFetchProfiles());
    }
    
    static {
        log = Logger.getLogger(BaseSqmToSqlAstConverter.class);
    }
    
    public static class AdditionalInsertValues
    {
        private final Expression versionExpression;
        private final Expression discriminatorExpression;
        private final Generator identifierGenerator;
        private final BasicEntityIdentifierMapping identifierMapping;
        private Expression identifierGeneratorParameter;
        private SqlSelection versionSelection;
        private SqlSelection discriminatorSelection;
        private SqlSelection identifierSelection;
        
        public AdditionalInsertValues(final Expression versionExpression, final Expression discriminatorExpression, final Generator identifierGenerator, final BasicEntityIdentifierMapping identifierMapping) {
            this.versionExpression = versionExpression;
            this.discriminatorExpression = discriminatorExpression;
            this.identifierGenerator = identifierGenerator;
            this.identifierMapping = identifierMapping;
        }
        
        public void applyValues(final Values values) {
            final List<Expression> expressions = values.getExpressions();
            if (this.versionExpression != null) {
                expressions.add(this.versionExpression);
            }
            if (this.discriminatorExpression != null) {
                expressions.add(this.discriminatorExpression);
            }
            if (this.identifierGenerator != null && !this.identifierGenerator.generatedOnExecution()) {
                if (this.identifierGeneratorParameter == null) {
                    this.identifierGeneratorParameter = new IdGeneratorParameter(this.identifierMapping, (BeforeExecutionGenerator)this.identifierGenerator);
                }
                expressions.add(this.identifierGeneratorParameter);
            }
        }
        
        public boolean applySelections(final QuerySpec querySpec, final SessionFactoryImplementor sessionFactory) {
            final SelectClause selectClause = querySpec.getSelectClause();
            if (this.versionExpression != null) {
                if (this.versionSelection == null) {
                    this.versionSelection = new SqlSelectionImpl(this.versionExpression);
                }
                selectClause.addSqlSelection(this.versionSelection);
            }
            if (this.discriminatorExpression != null) {
                if (this.discriminatorSelection == null) {
                    this.discriminatorSelection = new SqlSelectionImpl(this.discriminatorExpression);
                }
                selectClause.addSqlSelection(this.discriminatorSelection);
            }
            if (this.identifierGenerator != null) {
                if (this.identifierSelection == null) {
                    if (!(this.identifierGenerator instanceof BulkInsertionCapableIdentifierGenerator)) {
                        throw new SemanticException("SQM INSERT-SELECT without bulk insertion capable identifier generator: " + this.identifierGenerator);
                    }
                    if (this.identifierGenerator instanceof OptimizableGenerator) {
                        final Optimizer optimizer = ((OptimizableGenerator)this.identifierGenerator).getOptimizer();
                        if ((optimizer != null && optimizer.getIncrementSize() > 1) || !((BulkInsertionCapableIdentifierGenerator)this.identifierGenerator).supportsBulkInsertionIdentifierGeneration()) {
                            if (!sessionFactory.getJdbcServices().getDialect().supportsWindowFunctions()) {
                                return false;
                            }
                            selectClause.addSqlSelection(this.identifierSelection = new SqlSelectionImpl(SqmInsertStrategyHelper.createRowNumberingExpression(querySpec, sessionFactory)));
                            return true;
                        }
                    }
                    final String fragment = ((BulkInsertionCapableIdentifierGenerator)this.identifierGenerator).determineBulkInsertionIdentifierGenerationSelectFragment(sessionFactory.getSqlStringGenerationContext());
                    this.identifierSelection = new SqlSelectionImpl(new SelfRenderingSqlFragmentExpression(fragment));
                }
                selectClause.addSqlSelection(this.identifierSelection);
            }
            return this.requiresRowNumberIntermediate();
        }
        
        public boolean requiresRowNumberIntermediate() {
            return this.identifierSelection != null && !(this.identifierSelection.getExpression() instanceof SelfRenderingSqlFragmentExpression);
        }
    }
    
    private static class IdGeneratorParameter extends AbstractJdbcParameter
    {
        private final BeforeExecutionGenerator generator;
        
        public IdGeneratorParameter(final BasicEntityIdentifierMapping identifierMapping, final BeforeExecutionGenerator generator) {
            super(identifierMapping.getJdbcMapping());
            this.generator = generator;
        }
        
        @Override
        public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParamBindings, final ExecutionContext executionContext) throws SQLException {
            this.getJdbcMapping().getJdbcValueBinder().bind(statement, this.generator.generate(executionContext.getSession(), null, null, EventType.INSERT), startPosition, executionContext.getSession());
        }
    }
    
    static class MetadataKey<S, M>
    {
        private final S source;
        private final Function<S, M> producer;
        
        public MetadataKey(final S source, final Function<S, M> producer) {
            this.source = source;
            this.producer = producer;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final MetadataKey<?, ?> that = (MetadataKey<?, ?>)o;
            return this.source.equals(that.source) && this.producer.equals(that.producer);
        }
        
        @Override
        public int hashCode() {
            int result = this.source.hashCode();
            result = 31 * result + this.producer.hashCode();
            return result;
        }
    }
    
    protected static class DelegatingSqmAliasedNodeCollector implements SqlExpressionResolver, SqmAliasedNodeCollector
    {
        private final SqlExpressionResolver delegate;
        private SqmAliasedNodeCollector sqmAliasedNodeCollector;
        
        public DelegatingSqmAliasedNodeCollector(final SqlExpressionResolver delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public void next() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public List<SqlSelection> getSelections(final int position) {
            return this.sqmAliasedNodeCollector.getSelections(position);
        }
        
        @Override
        public Expression resolveSqlExpression(final ColumnReferenceKey key, final Function<SqlAstProcessingState, Expression> creator) {
            return this.delegate.resolveSqlExpression(key, creator);
        }
        
        @Override
        public SqlSelection resolveSqlSelection(final Expression expression, final JavaType<?> javaType, final FetchParent fetchParent, final TypeConfiguration typeConfiguration) {
            return this.delegate.resolveSqlSelection(expression, javaType, fetchParent, typeConfiguration);
        }
        
        public void setSqmAliasedNodeCollector(final SqmAliasedNodeCollector sqmAliasedNodeCollector) {
            this.sqmAliasedNodeCollector = sqmAliasedNodeCollector;
        }
    }
    
    protected static class SqmAliasedNodePositionTracker implements SqlExpressionResolver, SqmAliasedNodeCollector
    {
        private final SqlExpressionResolver delegate;
        private final List<SqlSelection>[] sqlSelectionsForSqmSelection;
        private int index;
        
        public SqmAliasedNodePositionTracker(final SqlExpressionResolver delegate, final List<? extends SqmAliasedNode<?>> selections) {
            this.index = -1;
            this.delegate = delegate;
            this.sqlSelectionsForSqmSelection = new List[countIndividualSelections(selections)];
        }
        
        private static int countIndividualSelections(final List<? extends SqmAliasedNode<?>> selections) {
            int offset = 0;
            for (int i = 0; i < selections.size(); ++i) {
                final SqmSelectableNode<?> selectableNode = ((SqmAliasedNode)selections.get(i)).getSelectableNode();
                if (selectableNode instanceof SqmDynamicInstantiation) {
                    offset += countIndividualSelections(((SqmDynamicInstantiation)selectableNode).getArguments());
                }
                else if (selectableNode instanceof SqmJpaCompoundSelection) {
                    for (final SqmSelectableNode<?> node : ((SqmJpaCompoundSelection)selectableNode).getSelectionItems()) {
                        if (node instanceof SqmDynamicInstantiation) {
                            offset += countIndividualSelections(((SqmDynamicInstantiation)node).getArguments());
                        }
                        else {
                            ++offset;
                        }
                    }
                }
                else {
                    ++offset;
                }
            }
            return offset;
        }
        
        @Override
        public void next() {
            ++this.index;
        }
        
        @Override
        public List<SqlSelection> getSelections(final int position) {
            return this.sqlSelectionsForSqmSelection[position];
        }
        
        @Override
        public Expression resolveSqlExpression(final ColumnReferenceKey key, final Function<SqlAstProcessingState, Expression> creator) {
            return this.delegate.resolveSqlExpression(key, creator);
        }
        
        @Override
        public SqlSelection resolveSqlSelection(final Expression expression, final JavaType<?> javaType, final FetchParent fetchParent, final TypeConfiguration typeConfiguration) {
            final SqlSelection selection = this.delegate.resolveSqlSelection(expression, javaType, fetchParent, typeConfiguration);
            List<SqlSelection> sqlSelectionList = this.sqlSelectionsForSqmSelection[this.index];
            if (sqlSelectionList == null) {
                sqlSelectionList = (this.sqlSelectionsForSqmSelection[this.index] = new ArrayList<SqlSelection>());
            }
            sqlSelectionList.add(selection);
            return selection;
        }
    }
    
    private static class CteContainerImpl implements CteContainer
    {
        private final CteContainer parent;
        private final Map<String, CteStatement> cteStatements;
        private final Map<String, CteObject> cteObjects;
        
        public CteContainerImpl(final CteContainer parent) {
            this.parent = parent;
            this.cteStatements = new LinkedHashMap<String, CteStatement>();
            this.cteObjects = new LinkedHashMap<String, CteObject>();
        }
        
        @Override
        public Map<String, CteStatement> getCteStatements() {
            return this.cteStatements;
        }
        
        @Override
        public CteStatement getCteStatement(final String cteLabel) {
            final CteStatement cteStatement = this.cteStatements.get(cteLabel);
            if (cteStatement == null && this.parent != null) {
                return this.parent.getCteStatement(cteLabel);
            }
            return cteStatement;
        }
        
        @Override
        public void addCteStatement(final CteStatement cteStatement) {
            if (this.cteStatements.putIfAbsent(cteStatement.getCteTable().getTableExpression(), cteStatement) != null) {
                throw new IllegalArgumentException("A CTE with the label " + cteStatement.getCteTable().getTableExpression() + " already exists");
            }
        }
        
        @Override
        public Map<String, CteObject> getCteObjects() {
            return this.cteObjects;
        }
        
        @Override
        public CteObject getCteObject(final String cteObjectName) {
            final CteObject cteObject = this.cteObjects.get(cteObjectName);
            if (cteObject == null && this.parent != null) {
                return this.parent.getCteObject(cteObjectName);
            }
            return cteObject;
        }
        
        @Override
        public void addCteObject(final CteObject cteObject) {
            if (this.cteObjects.putIfAbsent(cteObject.getName(), cteObject) != null) {
                throw new IllegalArgumentException("A CTE object with the name " + cteObject.getName() + " already exists");
            }
        }
    }
    
    @Internal
    public interface SqmAliasedNodeCollector
    {
        void next();
        
        List<SqlSelection> getSelections(final int p0);
    }
}
