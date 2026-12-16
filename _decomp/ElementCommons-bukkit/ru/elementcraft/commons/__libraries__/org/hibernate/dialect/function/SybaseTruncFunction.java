// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class SybaseTruncFunction extends TruncFunction
{
    private final SybaseDateTruncEmulation dateTruncEmulation;
    
    public SybaseTruncFunction(final TypeConfiguration typeConfiguration) {
        super("sign(?1)*floor(abs(?1))", "sign(?1)*floor(abs(?1)*power(10,?2))/power(10,?2)", null, null, typeConfiguration);
        this.dateTruncEmulation = new SybaseDateTruncEmulation("convert", typeConfiguration);
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final List<SqmTypedNode<?>> args = new ArrayList<SqmTypedNode<?>>(arguments);
        if (arguments.size() == 2 && arguments.get(1) instanceof SqmExtractUnit) {
            return this.dateTruncEmulation.generateSqmFunctionExpression(arguments, impliedResultType, queryEngine);
        }
        return new SelfRenderingSqmFunction<T>(this, this.numericRenderingSupport, args, impliedResultType, TruncArgumentsValidator.NUMERIC_VALIDATOR, this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
    
    private static class SybaseDateTruncEmulation extends DateTruncEmulation
    {
        public SybaseDateTruncEmulation(final String toDateFunction, final TypeConfiguration typeConfiguration) {
            super(toDateFunction, typeConfiguration);
        }
        
        @Override
        public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
            sqlAppender.appendSql(this.toDateFunction);
            sqlAppender.append('(');
            sqlAppender.append("datetime,substring(convert(varchar,");
            ((SqlAstNode)sqlAstArguments.get(0)).accept(walker);
            sqlAppender.append(",140),1,26");
            if (sqlAstArguments.size() > 1) {
                sqlAppender.append("-len(");
                ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
                sqlAppender.append("))+");
                ((SqlAstNode)sqlAstArguments.get(1)).accept(walker);
            }
            else {
                sqlAppender.append(')');
            }
            sqlAppender.append(",140)");
        }
        
        @Override
        protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
            final TemporalUnit temporalUnit = ((SqmExtractUnit)arguments.get(1)).getUnit();
            String literal = null;
            switch (temporalUnit) {
                case YEAR: {
                    literal = "-01-01T00:00:00.000000";
                    break;
                }
                case MONTH: {
                    literal = "-01T00:00:00.000000";
                    break;
                }
                case DAY: {
                    literal = "T00:00:00.000000";
                    break;
                }
                case HOUR: {
                    literal = ":00:00.000000";
                    break;
                }
                case MINUTE: {
                    literal = ":00.000000";
                    break;
                }
                case SECOND: {
                    literal = ".000000";
                    break;
                }
                default: {
                    throw new UnsupportedOperationException("Temporal unit not supported [" + temporalUnit);
                }
            }
            final NodeBuilder nodeBuilder = queryEngine.getCriteriaBuilder();
            return new SelfRenderingSqmFunction<T>(this, this, Arrays.asList((SqmTypedNode)arguments.get(0), new SqmLiteral(literal, queryEngine.getTypeConfiguration().getBasicTypeForJavaType(String.class), nodeBuilder)), impliedResultType, null, this.getReturnTypeResolver(), nodeBuilder, this.getName());
        }
    }
}
