// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class EveryAnyEmulation extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final boolean every;
    private final QueryLiteral<Boolean> trueLiteral;
    private final QueryLiteral<Boolean> falseLiteral;
    
    public EveryAnyEmulation(final TypeConfiguration typeConfiguration, final boolean every, final boolean supportsPredicateAsExpression) {
        super(every ? "every" : "any", FunctionKind.AGGREGATE, new ArgumentTypesValidator(StandardArgumentsValidators.exactly(1), new FunctionParameterType[] { FunctionParameterType.BOOLEAN }), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.BOOLEAN)), StandardFunctionArgumentTypeResolvers.invariant(typeConfiguration, FunctionParameterType.BOOLEAN));
        this.every = every;
        if (supportsPredicateAsExpression) {
            this.trueLiteral = null;
            this.falseLiteral = null;
        }
        else {
            final BasicType<Boolean> booleanBasicType = typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.BOOLEAN);
            this.trueLiteral = new QueryLiteral<Boolean>(true, booleanBasicType);
            this.falseLiteral = new QueryLiteral<Boolean>(false, booleanBasicType);
        }
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        if (this.trueLiteral != null) {
            sqlAppender.appendSql("case when ");
        }
        sqlAppender.appendSql("(sum(case when ");
        if (filter != null) {
            walker.getCurrentClauseStack().push(Clause.WHERE);
            filter.accept(walker);
            walker.getCurrentClauseStack().pop();
            sqlAppender.appendSql(" then case when ");
            ((SqlAstNode)sqlAstArguments.get(0)).accept(walker);
            if (this.every) {
                sqlAppender.appendSql(" then 0 else 1 end else null end)=0)");
            }
            else {
                sqlAppender.appendSql(" then 1 else 0 end else null end)>0)");
            }
        }
        else {
            ((SqlAstNode)sqlAstArguments.get(0)).accept(walker);
            if (this.every) {
                sqlAppender.appendSql(" then 0 else 1 end)=0)");
            }
            else {
                sqlAppender.appendSql(" then 1 else 0 end)>0)");
            }
        }
        if (this.trueLiteral != null) {
            sqlAppender.appendSql(" then ");
            walker.visitQueryLiteral(this.trueLiteral);
            sqlAppender.appendSql(" else ");
            walker.visitQueryLiteral(this.falseLiteral);
            sqlAppender.appendSql(" end");
        }
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, null, returnType, walker);
    }
}
