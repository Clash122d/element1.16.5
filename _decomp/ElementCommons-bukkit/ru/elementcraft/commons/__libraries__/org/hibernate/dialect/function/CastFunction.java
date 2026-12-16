// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingFunctionSqlAstExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.CastTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class CastFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final Dialect dialect;
    private final CastType booleanCastType;
    
    public CastFunction(final Dialect dialect, final int preferredSqlTypeCodeForBoolean) {
        super("cast", StandardArgumentsValidators.exactly(2), StandardFunctionReturnTypeResolvers.useArgType(2), StandardFunctionArgumentTypeResolvers.IMPLIED_RESULT_TYPE);
        this.dialect = dialect;
        this.booleanCastType = this.getBooleanCastType(preferredSqlTypeCodeForBoolean);
    }
    
    private CastType getBooleanCastType(final int preferredSqlTypeCodeForBoolean) {
        switch (preferredSqlTypeCodeForBoolean) {
            case -7:
            case -6:
            case 5: {
                return CastType.INTEGER_BOOLEAN;
            }
            default: {
                return CastType.BOOLEAN;
            }
        }
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final Expression source = (Expression)arguments.get(0);
        final JdbcMapping sourceMapping = source.getExpressionType().getSingleJdbcMapping();
        final CastType sourceType = this.getCastType(sourceMapping);
        final CastTarget castTarget = (CastTarget)arguments.get(1);
        final JdbcMapping targetJdbcMapping = castTarget.getExpressionType().getSingleJdbcMapping();
        final CastType targetType = this.getCastType(targetJdbcMapping);
        if (sourceType == CastType.OTHER && targetType == CastType.STRING && sourceMapping.getJdbcType().isArray()) {
            renderCastArrayToString(sqlAppender, (SqlAstNode)arguments.get(0), this.dialect, walker);
        }
        else {
            final String cast = this.dialect.castPattern(sourceType, targetType);
            new PatternRenderer(cast).render(sqlAppender, arguments, walker);
        }
    }
    
    public static void renderCastArrayToString(final SqlAppender sqlAppender, final SqlAstNode arrayArgument, final Dialect dialect, final SqlAstTranslator<?> walker) {
        final SessionFactoryImplementor sessionFactory = walker.getSessionFactory();
        final BasicType<?> stringType = sessionFactory.getTypeConfiguration().getBasicTypeForJavaType((Class<?>)String.class);
        final SqmFunctionRegistry functionRegistry = sessionFactory.getQueryEngine().getSqmFunctionRegistry();
        final SqmFunctionDescriptor concatDescriptor = functionRegistry.findFunctionDescriptor("concat");
        final SqmFunctionDescriptor arrayToStringDescriptor = functionRegistry.findFunctionDescriptor("array_to_string");
        final boolean caseWhen = dialect.isEmptyStringTreatedAsNull();
        if (caseWhen) {
            sqlAppender.append("case when ");
            arrayArgument.accept(walker);
            sqlAppender.append(" is null then null else ");
        }
        ((AbstractSqmSelfRenderingFunctionDescriptor)concatDescriptor).render(sqlAppender, (List<? extends SqlAstNode>)List.of(new QueryLiteral("[", stringType), new SelfRenderingFunctionSqlAstExpression("array_to_string", (FunctionRenderer)arrayToStringDescriptor, List.of(arrayArgument, new QueryLiteral<Object>(",", stringType), new QueryLiteral<Object>("null", stringType)), stringType, stringType), new QueryLiteral("]", stringType)), stringType, walker);
        if (caseWhen) {
            sqlAppender.append(" end");
        }
    }
    
    private CastType getCastType(final JdbcMapping sourceMapping) {
        final CastType castType = sourceMapping.getCastType();
        return (castType == CastType.BOOLEAN) ? this.booleanCastType : castType;
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(arg as Type)";
    }
}
