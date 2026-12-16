// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.AbstractSqmPathInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Star;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class CountFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final Dialect dialect;
    private final SqlAstNodeRenderingMode defaultArgumentRenderingMode;
    private final String countFunctionName;
    private final String concatOperator;
    private final String concatArgumentCastType;
    private final boolean castDistinctStringConcat;
    private final String distinctArgumentCastType;
    
    public CountFunction(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqlAstNodeRenderingMode defaultArgumentRenderingMode, final String concatOperator) {
        this(dialect, typeConfiguration, defaultArgumentRenderingMode, concatOperator, null, false);
    }
    
    public CountFunction(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqlAstNodeRenderingMode defaultArgumentRenderingMode, final String concatOperator, final String concatArgumentCastType, final boolean castDistinctStringConcat) {
        this(dialect, typeConfiguration, defaultArgumentRenderingMode, "count", concatOperator, concatArgumentCastType, castDistinctStringConcat, concatArgumentCastType);
    }
    
    public CountFunction(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqlAstNodeRenderingMode defaultArgumentRenderingMode, final String countFunctionName, final String concatOperator, final String concatArgumentCastType, final boolean castDistinctStringConcat) {
        this(dialect, typeConfiguration, defaultArgumentRenderingMode, countFunctionName, concatOperator, concatArgumentCastType, castDistinctStringConcat, concatArgumentCastType);
    }
    
    public CountFunction(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqlAstNodeRenderingMode defaultArgumentRenderingMode, final String countFunctionName, final String concatOperator, final String concatArgumentCastType, final boolean castDistinctStringConcat, final String distinctArgumentCastType) {
        super("count", FunctionKind.AGGREGATE, StandardArgumentsValidators.exactly(1), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.LONG)), null);
        this.dialect = dialect;
        this.defaultArgumentRenderingMode = defaultArgumentRenderingMode;
        this.countFunctionName = countFunctionName;
        this.concatOperator = concatOperator;
        this.concatArgumentCastType = concatArgumentCastType;
        this.castDistinctStringConcat = castDistinctStringConcat;
        this.distinctArgumentCastType = distinctArgumentCastType;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, null, returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        final boolean caseWrapper = filter != null && !translator.supportsFilterClause();
        final SqlAstNode arg = (SqlAstNode)sqlAstArguments.get(0);
        sqlAppender.appendSql(this.countFunctionName);
        sqlAppender.appendSql('(');
        if (arg instanceof Distinct) {
            sqlAppender.appendSql("distinct ");
            final Expression distinctArg = ((Distinct)arg).getExpression();
            final SqlTuple tuple;
            if ((tuple = SqlTupleContainer.getSqlTuple(distinctArg)) != null) {
                final List<? extends Expression> expressions = tuple.getExpressions();
                if (expressions.size() == 1) {
                    this.renderSimpleArgument(sqlAppender, filter, translator, caseWrapper, (SqlAstNode)expressions.get(0));
                }
                else if (!this.dialect.supportsTupleDistinctCounts()) {
                    final AbstractSqmSelfRenderingFunctionDescriptor chr = (AbstractSqmSelfRenderingFunctionDescriptor)translator.getSessionFactory().getQueryEngine().getSqmFunctionRegistry().findFunctionDescriptor("chr");
                    final List<Expression> chrArguments = (List<Expression>)List.of(new QueryLiteral(0, translator.getSessionFactory().getTypeConfiguration().getBasicTypeForJavaType(Integer.class)));
                    if (caseWrapper) {
                        translator.getCurrentClauseStack().push(Clause.WHERE);
                        sqlAppender.appendSql("case when ");
                        filter.accept(translator);
                        sqlAppender.appendSql(" then ");
                        translator.getCurrentClauseStack().pop();
                    }
                    if (this.castDistinctStringConcat) {
                        sqlAppender.appendSql("cast(");
                    }
                    sqlAppender.appendSql("coalesce(nullif(coalesce(");
                    boolean needsConcat = this.renderCastedArgument(sqlAppender, translator, (Expression)expressions.get(0));
                    int argumentNumber = 1;
                    for (int i = 1; i < expressions.size(); ++i, ++argumentNumber) {
                        if (needsConcat) {
                            sqlAppender.appendSql(this.concatOperator);
                            sqlAppender.appendSql("''");
                        }
                        sqlAppender.appendSql(',');
                        chr.render(sqlAppender, chrArguments, returnType, translator);
                        sqlAppender.appendSql("),''),");
                        chr.render(sqlAppender, chrArguments, returnType, translator);
                        sqlAppender.appendSql(this.concatOperator);
                        sqlAppender.appendSql("'");
                        sqlAppender.appendSql(argumentNumber);
                        sqlAppender.appendSql("')");
                        sqlAppender.appendSql(this.concatOperator);
                        chr.render(sqlAppender, chrArguments, returnType, translator);
                        sqlAppender.appendSql(this.concatOperator);
                        sqlAppender.appendSql("coalesce(nullif(coalesce(");
                        needsConcat = this.renderCastedArgument(sqlAppender, translator, (Expression)expressions.get(i));
                    }
                    if (needsConcat) {
                        sqlAppender.appendSql(this.concatOperator);
                        sqlAppender.appendSql("''");
                    }
                    sqlAppender.appendSql(',');
                    chr.render(sqlAppender, chrArguments, returnType, translator);
                    sqlAppender.appendSql("),''),");
                    chr.render(sqlAppender, chrArguments, returnType, translator);
                    sqlAppender.appendSql(this.concatOperator);
                    sqlAppender.appendSql("'");
                    sqlAppender.appendSql(argumentNumber);
                    sqlAppender.appendSql("')");
                    if (this.castDistinctStringConcat) {
                        sqlAppender.appendSql(" as ");
                        sqlAppender.appendSql(this.distinctArgumentCastType);
                        sqlAppender.appendSql(')');
                    }
                    if (caseWrapper) {
                        sqlAppender.appendSql(" else null end");
                    }
                }
                else {
                    this.renderTupleCountSupported(sqlAppender, filter, translator, caseWrapper, tuple, expressions, this.dialect.requiresParensForTupleDistinctCounts());
                }
            }
            else {
                this.renderSimpleArgument(sqlAppender, filter, translator, caseWrapper, distinctArg);
            }
        }
        else if (this.canReplaceWithStar(arg, translator)) {
            this.renderSimpleArgument(sqlAppender, filter, translator, caseWrapper, Star.INSTANCE);
        }
        else {
            final SqlTuple tuple;
            if ((tuple = SqlTupleContainer.getSqlTuple(arg)) != null) {
                final List<? extends Expression> expressions2 = tuple.getExpressions();
                if (expressions2.size() == 1) {
                    this.renderSimpleArgument(sqlAppender, filter, translator, caseWrapper, (SqlAstNode)expressions2.get(0));
                }
                else if (!this.dialect.supportsTupleCounts()) {
                    sqlAppender.appendSql("case when ");
                    if (caseWrapper) {
                        translator.getCurrentClauseStack().push(Clause.WHERE);
                        filter.accept(translator);
                        translator.getCurrentClauseStack().pop();
                        sqlAppender.appendSql(" and ");
                    }
                    translator.render((SqlAstNode)expressions2.get(0), this.defaultArgumentRenderingMode);
                    sqlAppender.appendSql(" is not null");
                    for (int j = 1; j < expressions2.size(); ++j) {
                        sqlAppender.appendSql(" and ");
                        translator.render((SqlAstNode)expressions2.get(j), this.defaultArgumentRenderingMode);
                        sqlAppender.appendSql(" is not null");
                    }
                    sqlAppender.appendSql(" then 1 else null end");
                }
                else {
                    this.renderTupleCountSupported(sqlAppender, filter, translator, caseWrapper, tuple, expressions2, this.dialect.requiresParensForTupleCounts());
                }
            }
            else {
                this.renderSimpleArgument(sqlAppender, filter, translator, caseWrapper, arg);
            }
        }
        sqlAppender.appendSql(')');
        if (filter != null && !caseWrapper) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql(" filter (where ");
            filter.accept(translator);
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
    }
    
    private void renderTupleCountSupported(final SqlAppender sqlAppender, final Predicate filter, final SqlAstTranslator<?> translator, final boolean caseWrapper, final SqlTuple tuple, final List<? extends Expression> expressions, final boolean requiresParenthesis) {
        if (caseWrapper) {
            if (requiresParenthesis) {
                sqlAppender.appendSql('(');
                this.renderSimpleArgument(sqlAppender, filter, translator, true, Star.INSTANCE);
                sqlAppender.appendSql(',');
                this.renderCommaSeparatedList(sqlAppender, translator, expressions);
                sqlAppender.appendSql(')');
            }
            else {
                this.renderSimpleArgument(sqlAppender, filter, translator, true, Star.INSTANCE);
                sqlAppender.appendSql(',');
                this.renderCommaSeparatedList(sqlAppender, translator, expressions);
            }
        }
        else if (requiresParenthesis) {
            translator.render(tuple, this.defaultArgumentRenderingMode);
        }
        else {
            this.renderCommaSeparatedList(sqlAppender, translator, expressions);
        }
    }
    
    private void renderCommaSeparatedList(final SqlAppender sqlAppender, final SqlAstTranslator<?> translator, final List<? extends Expression> expressions) {
        translator.render((SqlAstNode)expressions.get(0), this.defaultArgumentRenderingMode);
        for (int i = 1; i < expressions.size(); ++i) {
            sqlAppender.appendSql(',');
            translator.render((SqlAstNode)expressions.get(i), this.defaultArgumentRenderingMode);
        }
    }
    
    private void renderSimpleArgument(final SqlAppender sqlAppender, final Predicate filter, final SqlAstTranslator<?> translator, final boolean caseWrapper, final SqlAstNode realArg) {
        if (caseWrapper) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql("case when ");
            filter.accept(translator);
            translator.getCurrentClauseStack().pop();
            sqlAppender.appendSql(" then ");
            if (realArg instanceof Star) {
                sqlAppender.appendSql("1");
            }
            else {
                translator.render(realArg, this.defaultArgumentRenderingMode);
            }
            sqlAppender.appendSql(" else null end");
        }
        else {
            translator.render(realArg, this.defaultArgumentRenderingMode);
        }
    }
    
    private boolean renderCastedArgument(final SqlAppender sqlAppender, final SqlAstTranslator<?> translator, final Expression realArg) {
        if (this.concatArgumentCastType == null) {
            translator.render(realArg, this.defaultArgumentRenderingMode);
            return true;
        }
        final JdbcMapping sourceMapping = realArg.getExpressionType().getSingleJdbcMapping();
        final CastType sourceType = sourceMapping.getCastType();
        if (sourceType == CastType.STRING) {
            translator.render(realArg, this.defaultArgumentRenderingMode);
            return false;
        }
        if (sourceType == CastType.OTHER && sourceMapping.getJdbcType().isArray()) {
            CastFunction.renderCastArrayToString(sqlAppender, realArg, this.dialect, translator);
            return false;
        }
        final String cast = this.dialect.castPattern(sourceType, CastType.STRING);
        new PatternRenderer(cast.replace("?2", this.concatArgumentCastType)).render(sqlAppender, Collections.singletonList(realArg), translator);
        return false;
    }
    
    private boolean canReplaceWithStar(final SqlAstNode arg, final SqlAstTranslator<?> translator) {
        if (arg instanceof AbstractSqmPathInterpretation) {
            final AbstractSqmPathInterpretation<?> pathInterpretation = (AbstractSqmPathInterpretation<?>)arg;
            final TableGroup tableGroup = pathInterpretation.getTableGroup();
            final Expression sqlExpression = pathInterpretation.getSqlExpression();
            final JdbcMappingContainer expressionType = sqlExpression.getExpressionType();
            final boolean isNonNullable = expressionType instanceof EntityIdentifierMapping;
            if (isNonNullable && tableGroup.canUseInnerJoins() && !this.hasJoinsAlteringNullability(tableGroup)) {
                final QuerySpec querySpec = (QuerySpec)translator.getCurrentQueryPart();
                for (final TableGroup root : querySpec.getFromClause().getRoots()) {
                    final Boolean result = this.hasNeighbouringJoinsAlteringNullability(root, tableGroup);
                    if (result != null) {
                        return !result;
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    private Boolean hasNeighbouringJoinsAlteringNullability(final TableGroup tableGroup, final TableGroup targetTableGroup) {
        if (tableGroup == targetTableGroup) {
            return Boolean.FALSE;
        }
        final List<TableGroupJoin> tableGroupJoins = tableGroup.getTableGroupJoins();
        int tableGroupIndex = -1;
        for (int i = 0; i < tableGroupJoins.size(); ++i) {
            final TableGroupJoin tableGroupJoin = tableGroupJoins.get(i);
            final Boolean result = this.hasNeighbouringJoinsAlteringNullability(tableGroupJoin.getJoinedGroup(), targetTableGroup);
            if (result == Boolean.TRUE) {
                return Boolean.TRUE;
            }
            if (result != null) {
                tableGroupIndex = i;
                break;
            }
        }
        if (tableGroupIndex != -1) {
            for (int i = 0; i < tableGroupJoins.size(); ++i) {
                if (i != tableGroupIndex) {
                    final TableGroupJoin tableGroupJoin = tableGroupJoins.get(i);
                    if (this.hasJoinsAlteringNullability(tableGroupJoin)) {
                        return Boolean.TRUE;
                    }
                }
            }
            return Boolean.FALSE;
        }
        return null;
    }
    
    private boolean hasJoinsAlteringNullability(final TableGroup tableGroup) {
        for (final TableGroupJoin tableGroupJoin : tableGroup.getTableGroupJoins()) {
            switch (tableGroupJoin.getJoinType()) {
                case INNER:
                case LEFT:
                case CROSS: {
                    if (this.hasJoinsAlteringNullability(tableGroupJoin.getJoinedGroup())) {
                        return true;
                    }
                    continue;
                }
                default: {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean hasJoinsAlteringNullability(final TableGroupJoin neighbourJoin) {
        switch (neighbourJoin.getJoinType()) {
            case INNER:
            case LEFT:
            case CROSS: {
                return this.hasJoinsAlteringNullability(neighbourJoin.getJoinedGroup());
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public String getArgumentListSignature() {
        return "([distinct ]{arg|*})";
    }
}
