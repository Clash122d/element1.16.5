// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstNodeRenderingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class CastingConcatFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final Dialect dialect;
    private final String concatOperator;
    private final String concatArgumentCastType;
    private final boolean needsCastWrapper;
    private final SqlAstNodeRenderingMode argumentRenderingMode;
    
    public CastingConcatFunction(final Dialect dialect, final String concatOperator, final boolean needsCastWrapper, final SqlAstNodeRenderingMode argumentRenderingMode, final TypeConfiguration typeConfiguration) {
        super("concat", StandardArgumentsValidators.min(1), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING)), StandardFunctionArgumentTypeResolvers.impliedOrInvariant(typeConfiguration, FunctionParameterType.STRING));
        this.dialect = dialect;
        this.concatOperator = concatOperator;
        this.needsCastWrapper = needsCastWrapper;
        this.argumentRenderingMode = argumentRenderingMode;
        this.concatArgumentCastType = typeConfiguration.getDdlTypeRegistry().getDescriptor(12).getCastTypeName(Size.nil(), typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.STRING), typeConfiguration.getDdlTypeRegistry());
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        if (this.needsCastWrapper) {
            sqlAppender.appendSql("cast(");
        }
        else {
            sqlAppender.appendSql('(');
        }
        this.renderAsString(sqlAppender, walker, (Expression)sqlAstArguments.get(0));
        for (int i = 1; i < sqlAstArguments.size(); ++i) {
            sqlAppender.appendSql(this.concatOperator);
            this.renderAsString(sqlAppender, walker, (Expression)sqlAstArguments.get(i));
        }
        if (this.needsCastWrapper) {
            sqlAppender.appendSql(" as ");
            sqlAppender.appendSql(this.concatArgumentCastType);
        }
        sqlAppender.appendSql(')');
    }
    
    private void renderAsString(final SqlAppender sqlAppender, final SqlAstTranslator<?> translator, final Expression expression) {
        final JdbcMapping sourceMapping = expression.getExpressionType().getSingleJdbcMapping();
        final CastType sourceType = sourceMapping.getCastType();
        if (sourceType == CastType.STRING) {
            translator.render(expression, this.argumentRenderingMode);
        }
        else if (sourceType == CastType.OTHER && sourceMapping.getJdbcType().isArray()) {
            CastFunction.renderCastArrayToString(sqlAppender, expression, this.dialect, translator);
        }
        else {
            final String cast = this.dialect.castPattern(sourceType, CastType.STRING);
            new PatternRenderer(cast.replace("?2", this.concatArgumentCastType), this.argumentRenderingMode).render(sqlAppender, Collections.singletonList(expression), translator);
        }
    }
}
