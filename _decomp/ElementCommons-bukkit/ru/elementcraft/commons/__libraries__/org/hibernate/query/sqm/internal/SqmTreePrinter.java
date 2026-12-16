// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiationArgument;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.AsWrapperSqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmHqlNumericLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFieldLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEnumLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmDynamicInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAnyDiscriminatorValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AnyDiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmSummarization;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmEvery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSearched;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCaseSimple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmBinaryArithmetic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFunctionPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmIndexAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmElementAggregateFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapEntryReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCollectionSize;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmOrderByClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBooleanExpressionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInSubQueryPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNegatedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmMemberOfPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmLikePredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmBetweenPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmTruthnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmNullnessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmEmptinessPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmComparisonPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmJunctionPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmGroupedPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmWindow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmStar;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDurationUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmOverflow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmDistinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTrimSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFormat;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmByUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmToDuration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmCoalesce;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmUnaryOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameterizedEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEmbeddableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmNamedParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmPositionalParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmIndexedCollectionAccessPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEntityValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmFkExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.NonAggregatedCompositeSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmAnyValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmEmbeddedValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBasicValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCteJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmDerivedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmQualifiedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralPartJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCteRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmDerivedRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmJpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmAssignment;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmSetClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictUpdateAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;

public class SqmTreePrinter implements SemanticQueryWalker<Object>
{
    private static final Logger log;
    private static final Logger LOGGER;
    private static final boolean DEBUG_ENABLED;
    private final StringBuffer buffer;
    private int depth;
    private boolean inJoinPredicate;
    
    public SqmTreePrinter() {
        this.buffer = new StringBuffer();
        this.depth = 2;
    }
    
    public static void logTree(final SqmQuerySpec sqmQuerySpec, final String header) {
        if (!SqmTreePrinter.DEBUG_ENABLED) {
            return;
        }
        final SqmTreePrinter treePrinter = new SqmTreePrinter();
        treePrinter.visitQuerySpec(sqmQuerySpec);
        final String title = (header != null) ? header : "SqmQuerySpec Tree";
        SqmTreePrinter.LOGGER.debugf("%s :%n%s", title, treePrinter.buffer.toString());
    }
    
    public static void logTree(final SqmStatement sqmStatement) {
        if (!SqmTreePrinter.DEBUG_ENABLED) {
            return;
        }
        final SqmTreePrinter printer = new SqmTreePrinter();
        if (sqmStatement instanceof SqmSelectStatement) {
            printer.visitSelectStatement((SqmSelectStatement<?>)sqmStatement);
        }
        else if (sqmStatement instanceof SqmDeleteStatement) {
            printer.visitDeleteStatement((SqmDeleteStatement<?>)sqmStatement);
        }
        else if (sqmStatement instanceof SqmUpdateStatement) {
            printer.visitUpdateStatement((SqmUpdateStatement<?>)sqmStatement);
        }
        else if (sqmStatement instanceof SqmInsertSelectStatement) {
            printer.visitInsertSelectStatement((SqmInsertSelectStatement<?>)sqmStatement);
        }
        SqmTreePrinter.LOGGER.debugf("SqmStatement Tree :%n%s", printer.buffer.toString());
    }
    
    private void processStanza(final String name, final Runnable continuation) {
        this.processStanza(name, false, continuation);
    }
    
    private void processStanza(final String name, final String description, final Runnable continuation) {
        this.processStanza(name, description, false, continuation);
    }
    
    private void processStanza(final String name, final boolean indentContinuation, final Runnable continuation) {
        this.logWithIndentation("-> [%s]", name);
        ++this.depth;
        try {
            if (indentContinuation) {
                ++this.depth;
            }
            continuation.run();
        }
        catch (final Exception e) {
            SqmTreePrinter.log.debugf(e, "Error processing stanza {%s}", name);
        }
        finally {
            if (indentContinuation) {
                --this.depth;
            }
        }
        --this.depth;
        this.logWithIndentation("<- [%s]", name);
    }
    
    private void processStanza(final String name, final String description, final boolean indentContinuation, final Runnable continuation) {
        final String stanzaLabel = (description == null) ? ("[" + name) : ("[" + name + "] - " + description);
        this.logWithIndentation("-> " + stanzaLabel);
        ++this.depth;
        try {
            if (indentContinuation) {
                ++this.depth;
            }
            continuation.run();
        }
        catch (final Exception e) {
            SqmTreePrinter.log.debugf(e, "Error processing stanza {%s}", name);
        }
        finally {
            if (indentContinuation) {
                --this.depth;
            }
        }
        --this.depth;
        this.logWithIndentation("<- " + stanzaLabel);
    }
    
    private void logWithIndentation(final Object line) {
        this.pad(this.depth);
        this.buffer.append(line).append(System.lineSeparator());
    }
    
    private void pad(final int depth) {
        for (int i = 0; i < depth; ++i) {
            this.buffer.append("  ");
        }
    }
    
    private void logWithIndentation(final String pattern, final Object arg1) {
        this.logWithIndentation((Object)String.format(pattern, arg1));
    }
    
    private void logWithIndentation(final String pattern, final Object arg1, final Object arg2) {
        this.logWithIndentation((Object)String.format(pattern, arg1, arg2));
    }
    
    private void logWithIndentation(final String pattern, final Object... args) {
        this.logWithIndentation((Object)String.format(pattern, args));
    }
    
    private void logIndented(final String line) {
        ++this.depth;
        this.logWithIndentation((Object)line);
        --this.depth;
    }
    
    private void logIndented(final String pattern, final Object arg) {
        ++this.depth;
        this.logWithIndentation((Object)String.format(Locale.ROOT, pattern, arg));
        --this.depth;
    }
    
    private void logIndented(final String pattern, final Object arg1, final Object arg2) {
        ++this.depth;
        this.logWithIndentation((Object)String.format(Locale.ROOT, pattern, arg1, arg2));
        --this.depth;
    }
    
    private void logIndented(final String pattern, final Object... args) {
        ++this.depth;
        this.logWithIndentation((Object)String.format(Locale.ROOT, pattern, args));
        --this.depth;
    }
    
    @Override
    public Object visitDeleteStatement(final SqmDeleteStatement<?> statement) {
        if (SqmTreePrinter.DEBUG_ENABLED) {
            this.processStanza("delete", () -> {
                this.logWithIndentation("[target = %s]", statement.getTarget().getNavigablePath());
                this.visitWhereClause(statement.getWhereClause());
                return;
            });
        }
        return null;
    }
    
    @Override
    public Object visitInsertSelectStatement(final SqmInsertSelectStatement<?> statement) {
        if (SqmTreePrinter.DEBUG_ENABLED) {
            this.processStanza("insert", () -> {
                this.logWithIndentation("[target = %s]", statement.getTarget().getNavigablePath());
                this.processStanza("into", () -> statement.getInsertionTargetPaths().forEach(sqmPath -> sqmPath.accept(this)));
                statement.getSelectQueryPart().accept((SemanticQueryWalker)this);
                return;
            });
        }
        return null;
    }
    
    @Override
    public Object visitInsertValuesStatement(final SqmInsertValuesStatement<?> statement) {
        if (SqmTreePrinter.DEBUG_ENABLED) {
            this.processStanza("insert", () -> {
                this.logWithIndentation("[target = %s]", statement.getTarget().getNavigablePath());
                this.processStanza("into", () -> statement.getInsertionTargetPaths().forEach(sqmPath -> sqmPath.accept(this)));
                if (statement.getConflictClause() != null) {
                    this.processStanza("on conflict", () -> statement.getConflictClause().accept(this));
                }
                return;
            });
        }
        return null;
    }
    
    @Override
    public Object visitConflictClause(final SqmConflictClause<?> sqmConflictClause) {
        if (sqmConflictClause.getConstraintName() != null) {
            this.logWithIndentation("[constraintName = %s]", sqmConflictClause.getConstraintName());
        }
        else {
            this.processStanza("constraint attributes", () -> sqmConflictClause.getConstraintPaths().forEach(sqmPath -> sqmPath.accept(this)));
        }
        final SqmConflictUpdateAction<?> updateAction = sqmConflictClause.getConflictAction();
        if (updateAction == null) {
            this.logWithIndentation((Object)"do nothing");
        }
        else {
            this.logWithIndentation((Object)"do update ");
            this.visitSetClause(updateAction.getSetClause());
            this.visitWhereClause(updateAction.getWhereClause());
        }
        return null;
    }
    
    @Override
    public Object visitSelectStatement(final SqmSelectStatement<?> statement) {
        if (SqmTreePrinter.DEBUG_ENABLED) {
            this.processStanza("select", () -> statement.getQueryPart().accept((SemanticQueryWalker)this));
        }
        return null;
    }
    
    @Override
    public Object visitCteStatement(final SqmCteStatement sqmCteStatement) {
        if (SqmTreePrinter.DEBUG_ENABLED) {
            this.logIndented("cte");
        }
        return null;
    }
    
    @Override
    public Object visitCteContainer(final SqmCteContainer consumer) {
        return null;
    }
    
    @Override
    public Object visitUpdateStatement(final SqmUpdateStatement<?> statement) {
        if (SqmTreePrinter.DEBUG_ENABLED) {
            this.processStanza(statement.isVersioned() ? "update versioned" : "update", () -> {
                this.logWithIndentation("[target = %s]", statement.getTarget().getNavigablePath());
                this.visitSetClause(statement.getSetClause());
                this.visitWhereClause(statement.getWhereClause());
                return;
            });
        }
        return null;
    }
    
    @Override
    public Object visitSetClause(final SqmSetClause setClause) {
        this.processStanza("set", () -> setClause.getAssignments().forEach(this::visitAssignment));
        return null;
    }
    
    @Override
    public Object visitAssignment(final SqmAssignment<?> assignment) {
        this.processStanza("assignment", () -> {
            this.logWithIndentation((Object)"=");
            ++this.depth;
            this.logWithIndentation("[%s]", assignment.getTargetPath().getNavigablePath());
            assignment.getValue().accept((SemanticQueryWalker)this);
            --this.depth;
            return;
        });
        return null;
    }
    
    @Override
    public Object visitQueryGroup(final SqmQueryGroup<?> queryGroup) {
        this.processStanza("query-group", () -> {
            queryGroup.getQueryParts().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final SqmQueryPart<?> queryPart = iterator.next();
                if (queryPart instanceof SqmQuerySpec) {
                    this.visitQuerySpec((SqmQuerySpec)queryPart);
                }
                else {
                    this.visitQueryGroup((SqmQueryGroup)queryPart);
                }
            }
            return;
        });
        return null;
    }
    
    @Override
    public Object visitQuerySpec(final SqmQuerySpec<?> querySpec) {
        this.processStanza("query-spec", () -> {
            this.visitSelectClause(querySpec.getSelectClause());
            this.visitFromClause(querySpec.getFromClause());
            this.visitWhereClause(querySpec.getWhereClause());
            this.visitGroupByClause(querySpec.getGroupByClauseExpressions());
            this.visitHavingClause(querySpec.getHavingClausePredicate());
            this.visitOrderByClause(querySpec.getOrderByClause());
            this.visitOffsetExpression(querySpec.getOffsetExpression());
            this.visitFetchExpression(querySpec.getFetchExpression());
            return;
        });
        return null;
    }
    
    @Override
    public Object visitGroupByClause(final List<SqmExpression<?>> groupByClauseExpressions) {
        if (groupByClauseExpressions != null && !groupByClauseExpressions.isEmpty()) {
            this.processStanza("group-by", () -> groupByClauseExpressions.forEach(e -> e.accept(this)));
        }
        return null;
    }
    
    @Override
    public Object visitHavingClause(final SqmPredicate predicate) {
        if (predicate != null) {
            this.processStanza("having", () -> predicate.accept((SemanticQueryWalker<Object>)this));
        }
        return null;
    }
    
    @Override
    public Object visitJpaCompoundSelection(final SqmJpaCompoundSelection<?> selection) {
        this.processStanza("JpaCompoundSelection", () -> {
            selection.getSelectionItems().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final SqmSelectableNode<?> selectionItem = iterator.next();
                selectionItem.accept((SemanticQueryWalker<Object>)this);
            }
            return;
        });
        return null;
    }
    
    @Override
    public Object visitFromClause(final SqmFromClause fromClause) {
        this.processStanza("from", () -> fromClause.visitRoots(this::visitRootPath));
        return null;
    }
    
    @Override
    public Object visitRootPath(final SqmRoot sqmRoot) {
        this.processStanza("root", "`" + sqmRoot.getNavigablePath(), () -> this.processJoins(sqmRoot));
        return null;
    }
    
    @Override
    public Object visitRootDerived(final SqmDerivedRoot<?> sqmRoot) {
        this.processStanza("derived", "`" + sqmRoot.getNavigablePath(), () -> this.processJoins(sqmRoot));
        return null;
    }
    
    @Override
    public Object visitRootCte(final SqmCteRoot<?> sqmRoot) {
        this.processStanza("cte", "`" + sqmRoot.getNavigablePath(), () -> this.processJoins(sqmRoot));
        return null;
    }
    
    private void processJoins(final SqmFrom<?, ?> sqmFrom) {
        if (!sqmFrom.hasJoins()) {
            return;
        }
        this.processStanza("joins", () -> sqmFrom.visitSqmJoins(sqmJoin -> sqmJoin.accept(this)));
    }
    
    @Override
    public Object visitCrossJoin(final SqmCrossJoin joinedFromElement) {
        this.processStanza("cross", "`" + joinedFromElement.getNavigablePath(), () -> this.processJoins(joinedFromElement));
        return null;
    }
    
    @Override
    public Object visitPluralPartJoin(final SqmPluralPartJoin<?, ?> joinedFromElement) {
        this.processStanza("plural-part", "`" + joinedFromElement.getNavigablePath(), () -> this.processJoins(joinedFromElement));
        return null;
    }
    
    private void processJoinPredicate(final SqmQualifiedJoin<?, ?> joinedFromElement) {
        if (joinedFromElement.getJoinPredicate() != null) {
            final boolean oldInJoinPredicate = this.inJoinPredicate;
            this.inJoinPredicate = true;
            this.processStanza("on", () -> joinedFromElement.getJoinPredicate().accept((SemanticQueryWalker<Object>)this));
            this.inJoinPredicate = oldInJoinPredicate;
        }
    }
    
    @Override
    public Object visitQualifiedEntityJoin(final SqmEntityJoin joinedFromElement) {
        if (this.inJoinPredicate) {
            this.logWithIndentation("-> [joined-path] - `%s`", joinedFromElement.getNavigablePath());
        }
        else {
            this.processStanza("entity", "`" + joinedFromElement.getNavigablePath(), () -> {
                this.processJoinPredicate(joinedFromElement);
                this.processJoins(joinedFromElement);
                return;
            });
        }
        return null;
    }
    
    @Override
    public Object visitQualifiedAttributeJoin(final SqmAttributeJoin joinedFromElement) {
        if (this.inJoinPredicate) {
            this.logWithIndentation("-> [joined-path] - `%s`", joinedFromElement.getNavigablePath());
        }
        else {
            this.processStanza("attribute", "`" + joinedFromElement.getNavigablePath(), () -> {
                this.logIndented("[fetched = " + joinedFromElement.isFetched());
                this.processJoinPredicate(joinedFromElement);
                this.processJoins(joinedFromElement);
                return;
            });
        }
        return null;
    }
    
    @Override
    public Object visitQualifiedDerivedJoin(final SqmDerivedJoin<?> joinedFromElement) {
        if (this.inJoinPredicate) {
            this.logWithIndentation("-> [joined-path] - `%s`", joinedFromElement.getNavigablePath());
        }
        else {
            this.processStanza("derived", "`" + joinedFromElement.getNavigablePath(), () -> {
                this.processJoinPredicate(joinedFromElement);
                this.processJoins(joinedFromElement);
                return;
            });
        }
        return null;
    }
    
    @Override
    public Object visitQualifiedCteJoin(final SqmCteJoin<?> joinedFromElement) {
        if (this.inJoinPredicate) {
            this.logWithIndentation("-> [joined-path] - `%s`", joinedFromElement.getNavigablePath());
        }
        else {
            this.processStanza("cte", "`" + joinedFromElement.getNavigablePath(), () -> {
                this.processJoinPredicate(joinedFromElement);
                this.processJoins(joinedFromElement);
                return;
            });
        }
        return null;
    }
    
    @Override
    public Object visitBasicValuedPath(final SqmBasicValuedSimplePath path) {
        this.logWithIndentation("-> [basic-path] - `%s`", path.getNavigablePath());
        return null;
    }
    
    @Override
    public Object visitEmbeddableValuedPath(final SqmEmbeddedValuedSimplePath path) {
        this.logWithIndentation("-> [embedded-path] - `%s`", path.getNavigablePath());
        return null;
    }
    
    @Override
    public Object visitAnyValuedValuedPath(final SqmAnyValuedSimplePath<?> path) {
        this.logWithIndentation("-> [any-path] - `%s`", path.getNavigablePath());
        return null;
    }
    
    @Override
    public Object visitNonAggregatedCompositeValuedPath(final NonAggregatedCompositeSimplePath<?> path) {
        this.logWithIndentation("-> [non-aggregated-composite-path] - `%s`", path.getNavigablePath());
        return null;
    }
    
    @Override
    public Object visitFkExpression(final SqmFkExpression<?> fkExpression) {
        this.logWithIndentation("-> [fk-ref] - `%s`", fkExpression.getToOnePath().getNavigablePath());
        return null;
    }
    
    @Override
    public Object visitDiscriminatorPath(final DiscriminatorSqmPath<?> sqmPath) {
        this.logWithIndentation("-> [discriminator-path] - `%s`", sqmPath.getNavigablePath());
        return null;
    }
    
    @Override
    public Object visitEntityValuedPath(final SqmEntityValuedSimplePath path) {
        this.logWithIndentation("-> [entity-path] - `%s`", path.getNavigablePath());
        return null;
    }
    
    @Override
    public Object visitPluralValuedPath(final SqmPluralValuedSimplePath path) {
        this.logWithIndentation("-> [plural-path] - `%s`", path.getNavigablePath());
        return null;
    }
    
    @Override
    public Object visitIndexedPluralAccessPath(final SqmIndexedCollectionAccessPath<?> path) {
        return null;
    }
    
    @Override
    public Object visitTreatedPath(final SqmTreatedPath sqmTreatedPath) {
        return null;
    }
    
    @Override
    public Object visitCorrelation(final SqmCorrelation<?, ?> correlation) {
        return null;
    }
    
    @Override
    public Object visitSelectClause(final SqmSelectClause selectClause) {
        this.processStanza(selectClause.isDistinct() ? "select(distinct)" : "select", () -> selectClause.getSelections().forEach(this::visitSelection));
        return null;
    }
    
    @Override
    public Object visitSelection(final SqmSelection selection) {
        this.processStanza((selection.getAlias() == null) ? "selection" : ("selection(" + selection.getAlias()), () -> selection.getSelectableNode().accept((SemanticQueryWalker)this));
        return null;
    }
    
    @Override
    public Object visitValues(final SqmValues values) {
        return null;
    }
    
    @Override
    public Object visitPositionalParameterExpression(final SqmPositionalParameter expression) {
        this.logWithIndentation("?%s", expression.getPosition());
        return null;
    }
    
    @Override
    public Object visitNamedParameterExpression(final SqmNamedParameter expression) {
        this.logWithIndentation(":%s", expression.getName());
        return null;
    }
    
    @Override
    public Object visitJpaCriteriaParameter(final JpaCriteriaParameter expression) {
        return null;
    }
    
    @Override
    public Object visitEntityTypeLiteralExpression(final SqmLiteralEntityType expression) {
        return null;
    }
    
    @Override
    public Object visitEmbeddableTypeLiteralExpression(final SqmLiteralEmbeddableType<?> expression) {
        return null;
    }
    
    @Override
    public Object visitParameterizedEntityTypeExpression(final SqmParameterizedEntityType expression) {
        return null;
    }
    
    @Override
    public Object visitUnaryOperationExpression(final SqmUnaryOperation expression) {
        return null;
    }
    
    @Override
    public Object visitFunction(final SqmFunction<?> tSqmFunction) {
        return null;
    }
    
    @Override
    public Object visitCoalesce(final SqmCoalesce<?> sqmCoalesce) {
        return null;
    }
    
    @Override
    public Object visitToDuration(final SqmToDuration<?> toDuration) {
        return null;
    }
    
    @Override
    public Object visitByUnit(final SqmByUnit sqmByUnit) {
        return null;
    }
    
    @Override
    public Object visitExtractUnit(final SqmExtractUnit<?> extractUnit) {
        return null;
    }
    
    @Override
    public Object visitFormat(final SqmFormat sqmFormat) {
        return null;
    }
    
    @Override
    public Object visitCastTarget(final SqmCastTarget<?> sqmCastTarget) {
        return null;
    }
    
    @Override
    public Object visitTrimSpecification(final SqmTrimSpecification trimSpecification) {
        return null;
    }
    
    @Override
    public Object visitDistinct(final SqmDistinct<?> distinct) {
        return null;
    }
    
    @Override
    public Object visitOverflow(final SqmOverflow<?> sqmOverflow) {
        return null;
    }
    
    @Override
    public Object visitDurationUnit(final SqmDurationUnit<?> durationUnit) {
        return null;
    }
    
    @Override
    public Object visitStar(final SqmStar sqmStar) {
        return null;
    }
    
    @Override
    public Object visitOver(final SqmOver<?> over) {
        return null;
    }
    
    @Override
    public Object visitWindow(final SqmWindow window) {
        return null;
    }
    
    @Override
    public Object visitWhereClause(final SqmWhereClause whereClause) {
        if (whereClause != null && whereClause.getPredicate() != null) {
            this.processStanza("where", () -> whereClause.getPredicate().accept((SemanticQueryWalker<Object>)this));
        }
        return null;
    }
    
    @Override
    public Object visitGroupedPredicate(final SqmGroupedPredicate predicate) {
        this.processStanza("grouped", () -> {
            ++this.depth;
            predicate.getSubPredicate().accept((SemanticQueryWalker<Object>)this);
            --this.depth;
            return;
        });
        return null;
    }
    
    @Override
    public Object visitJunctionPredicate(final SqmJunctionPredicate predicate) {
        this.processStanza((predicate.getOperator() == Predicate.BooleanOperator.AND) ? "and" : "or", () -> {
            predicate.getPredicates().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final SqmPredicate subPredicate = iterator.next();
                subPredicate.accept((SemanticQueryWalker<Object>)this);
            }
            return;
        });
        return null;
    }
    
    @Override
    public Object visitComparisonPredicate(final SqmComparisonPredicate predicate) {
        this.processStanza(predicate.isNegated() ? predicate.getSqmOperator().negated().name() : predicate.getSqmOperator().name(), () -> {
            ++this.depth;
            try {
                predicate.getLeftHandExpression().accept((SemanticQueryWalker<Object>)this);
                predicate.getRightHandExpression().accept((SemanticQueryWalker<Object>)this);
            }
            finally {
                --this.depth;
            }
            return;
        });
        return null;
    }
    
    @Override
    public Object visitIsEmptyPredicate(final SqmEmptinessPredicate predicate) {
        this.processStanza(predicate.isNegated() ? "is-not-empty" : "is-empty", () -> {
            ++this.depth;
            predicate.getPluralPath().accept((SemanticQueryWalker<Object>)this);
            --this.depth;
            return;
        });
        return null;
    }
    
    @Override
    public Object visitIsNullPredicate(final SqmNullnessPredicate predicate) {
        this.processStanza(predicate.isNegated() ? "is-not-null" : "is-null", true, () -> predicate.getExpression().accept((SemanticQueryWalker<Object>)this));
        return null;
    }
    
    @Override
    public Object visitIsTruePredicate(final SqmTruthnessPredicate predicate) {
        this.processStanza((predicate.isNegated() ? "is-not-" : "is-") + predicate.getBooleanValue(), true, () -> predicate.getExpression().accept((SemanticQueryWalker<Object>)this));
        return null;
    }
    
    @Override
    public Object visitBetweenPredicate(final SqmBetweenPredicate predicate) {
        this.processStanza(predicate.isNegated() ? "is-not-between" : "is-between", () -> {
            predicate.getExpression().accept((SemanticQueryWalker<Object>)this);
            predicate.getLowerBound().accept((SemanticQueryWalker<Object>)this);
            predicate.getUpperBound().accept((SemanticQueryWalker<Object>)this);
            return;
        });
        return null;
    }
    
    @Override
    public Object visitLikePredicate(final SqmLikePredicate predicate) {
        final String likeType = predicate.isCaseSensitive() ? "like" : "ilike";
        this.processStanza((predicate.isNegated() ? "is-not-" : "is-") + likeType, () -> {
            predicate.getPattern().accept((SemanticQueryWalker<Object>)this);
            predicate.getMatchExpression().accept((SemanticQueryWalker<Object>)this);
            if (predicate.getEscapeCharacter() != null) {
                predicate.getEscapeCharacter().accept((SemanticQueryWalker<Object>)this);
            }
            return;
        });
        return null;
    }
    
    @Override
    public Object visitMemberOfPredicate(final SqmMemberOfPredicate predicate) {
        return null;
    }
    
    @Override
    public Object visitNegatedPredicate(final SqmNegatedPredicate predicate) {
        return null;
    }
    
    @Override
    public Object visitInListPredicate(final SqmInListPredicate predicate) {
        return null;
    }
    
    @Override
    public Object visitInSubQueryPredicate(final SqmInSubQueryPredicate predicate) {
        return null;
    }
    
    @Override
    public Object visitBooleanExpressionPredicate(final SqmBooleanExpressionPredicate predicate) {
        return null;
    }
    
    @Override
    public Object visitExistsPredicate(final SqmExistsPredicate sqmExistsPredicate) {
        return null;
    }
    
    @Override
    public Object visitOrderByClause(final SqmOrderByClause orderByClause) {
        return null;
    }
    
    @Override
    public Object visitSortSpecification(final SqmSortSpecification sortSpecification) {
        return null;
    }
    
    @Override
    public Object visitOffsetExpression(final SqmExpression expression) {
        return null;
    }
    
    @Override
    public Object visitFetchExpression(final SqmExpression expression) {
        return null;
    }
    
    @Override
    public Object visitPluralAttributeSizeFunction(final SqmCollectionSize function) {
        return null;
    }
    
    @Override
    public Object visitMapEntryFunction(final SqmMapEntryReference<?, ?> function) {
        return null;
    }
    
    @Override
    public Object visitElementAggregateFunction(final SqmElementAggregateFunction binding) {
        return null;
    }
    
    @Override
    public Object visitIndexAggregateFunction(final SqmIndexAggregateFunction path) {
        return null;
    }
    
    @Override
    public Object visitFunctionPath(final SqmFunctionPath<?> functionPath) {
        return null;
    }
    
    @Override
    public Object visitLiteral(final SqmLiteral literal) {
        return null;
    }
    
    @Override
    public Object visitTuple(final SqmTuple sqmTuple) {
        return null;
    }
    
    @Override
    public Object visitCollation(final SqmCollation sqmCollate) {
        return null;
    }
    
    @Override
    public Object visitBinaryArithmeticExpression(final SqmBinaryArithmetic expression) {
        return null;
    }
    
    @Override
    public Object visitSubQueryExpression(final SqmSubQuery expression) {
        return null;
    }
    
    @Override
    public Object visitSimpleCaseExpression(final SqmCaseSimple expression) {
        return null;
    }
    
    @Override
    public Object visitSearchedCaseExpression(final SqmCaseSearched expression) {
        return null;
    }
    
    @Override
    public Object visitAny(final SqmAny<?> sqmAny) {
        return null;
    }
    
    @Override
    public Object visitEvery(final SqmEvery<?> sqmEvery) {
        return null;
    }
    
    @Override
    public Object visitSummarization(final SqmSummarization<?> sqmSummarization) {
        return null;
    }
    
    @Override
    public Object visitAnyDiscriminatorTypeExpression(final AnyDiscriminatorSqmPath<?> expression) {
        return null;
    }
    
    @Override
    public Object visitAnyDiscriminatorTypeValueExpression(final SqmAnyDiscriminatorValue<?> expression) {
        return null;
    }
    
    @Override
    public Object visitDynamicInstantiation(final SqmDynamicInstantiation sqmDynamicInstantiation) {
        this.processStanza("dynamic-instantiation (" + sqmDynamicInstantiation.getInstantiationTarget().getJavaType(), () -> this.processStanza("arguments", () -> sqmDynamicInstantiation.getArguments().forEach(argument -> this.processStanza("argument (" + argument.getAlias(), () -> {
            ++this.depth;
            argument.getSelectableNode().accept((SemanticQueryWalker)this);
            --this.depth;
        }))));
        return null;
    }
    
    @Override
    public Object visitEnumLiteral(final SqmEnumLiteral<?> sqmEnumLiteral) {
        return null;
    }
    
    @Override
    public Object visitFieldLiteral(final SqmFieldLiteral<?> sqmFieldLiteral) {
        return null;
    }
    
    @Override
    public <N extends Number> Object visitHqlNumericLiteral(final SqmHqlNumericLiteral<N> numericLiteral) {
        return null;
    }
    
    @Override
    public Object visitFullyQualifiedClass(final Class namedClass) {
        return null;
    }
    
    @Override
    public Object visitAsWrapperExpression(final AsWrapperSqmExpression expression) {
        return null;
    }
    
    @Override
    public Object visitModifiedSubQueryExpression(final SqmModifiedSubQueryExpression expression) {
        return null;
    }
    
    static {
        log = Logger.getLogger(SqmTreePrinter.class);
        LOGGER = QueryLogging.subLogger("sqm.ast");
        DEBUG_ENABLED = SqmTreePrinter.LOGGER.isDebugEnabled();
    }
}
