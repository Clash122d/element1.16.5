// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Distinct;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class OracleArrayAggEmulation extends AbstractSqmSelfRenderingFunctionDescriptor
{
    public static final String FUNCTION_NAME = "array_agg";
    
    public OracleArrayAggEmulation() {
        super("array_agg", FunctionKind.ORDERED_SET_AGGREGATE, StandardArgumentsValidators.exactly(1), JsonArrayViaElementArgumentReturnTypeResolver.INSTANCE, StandardFunctionArgumentTypeResolvers.NULL);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, null, Collections.emptyList(), returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, filter, Collections.emptyList(), returnType, walker);
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final ReturnableType<?> returnType, final SqlAstTranslator<?> translator) {
        if (!(returnType instanceof BasicPluralType)) {
            throw new SemanticException("Oracle array_agg emulation requires a basic plural return type, but resolved return type was: " + returnType);
        }
        final BasicPluralType<?, ?> pluralType = (BasicPluralType)returnType;
        final boolean returnJson = pluralType.getJdbcType().getDefaultSqlTypeCode() == 3001;
        if (returnJson) {
            sqlAppender.append("json_arrayagg(");
        }
        else {
            final String arrayTypeName = DdlTypeHelper.getTypeName(returnType, translator.getSessionFactory().getTypeConfiguration());
            sqlAppender.append(arrayTypeName);
            sqlAppender.append("_from_json(json_arrayagg(");
        }
        final SqlAstNode firstArg = (SqlAstNode)sqlAstArguments.get(0);
        Expression arg;
        if (firstArg instanceof Distinct) {
            sqlAppender.appendSql("distinct ");
            arg = ((Distinct)firstArg).getExpression();
        }
        else {
            arg = (Expression)firstArg;
        }
        arg.accept(translator);
        if (withinGroup != null && !withinGroup.isEmpty()) {
            translator.getCurrentClauseStack().push(Clause.WITHIN_GROUP);
            sqlAppender.appendSql(" order by ");
            withinGroup.get(0).accept(translator);
            for (int i = 1; i < withinGroup.size(); ++i) {
                sqlAppender.appendSql(',');
                withinGroup.get(i).accept(translator);
            }
            translator.getCurrentClauseStack().pop();
        }
        sqlAppender.appendSql(" null on null returning ");
        sqlAppender.appendSql(translator.getSessionFactory().getTypeConfiguration().getDdlTypeRegistry().getTypeName(3001, translator.getSessionFactory().getJdbcServices().getDialect()));
        sqlAppender.appendSql(')');
        if (filter != null) {
            translator.getCurrentClauseStack().push(Clause.WHERE);
            sqlAppender.appendSql(" filter (where ");
            filter.accept(translator);
            sqlAppender.appendSql(')');
            translator.getCurrentClauseStack().pop();
        }
        if (!returnJson) {
            sqlAppender.appendSql(')');
        }
    }
}
