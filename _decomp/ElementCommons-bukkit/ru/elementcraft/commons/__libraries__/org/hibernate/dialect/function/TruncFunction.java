// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentTypesValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExtractUnit;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SelfRenderingSqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.internal.PatternRenderer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmFunctionDescriptor;

public class TruncFunction extends AbstractSqmFunctionDescriptor
{
    protected final TruncRenderingSupport numericRenderingSupport;
    protected final TruncRenderingSupport datetimeRenderingSupport;
    private final DatetimeTrunc datetimeTrunc;
    private final DateTruncEmulation dateTruncEmulation;
    
    public TruncFunction(final String truncPattern, final String twoArgTruncPattern, final DatetimeTrunc datetimeTrunc, final String toDateFunction, final TypeConfiguration typeConfiguration) {
        super("trunc", new TruncArgumentsValidator(), StandardFunctionReturnTypeResolvers.useArgType(1), StandardFunctionArgumentTypeResolvers.byArgument(StandardFunctionArgumentTypeResolvers.IMPLIED_RESULT_TYPE, StandardFunctionArgumentTypeResolvers.NULL));
        this.numericRenderingSupport = new TruncRenderingSupport(new PatternRenderer(truncPattern), (twoArgTruncPattern != null) ? new PatternRenderer(twoArgTruncPattern) : null);
        this.datetimeTrunc = datetimeTrunc;
        TruncRenderingSupport renderingSupport = null;
        DateTruncEmulation emulation = null;
        if (datetimeTrunc != null) {
            if (datetimeTrunc.getPattern() != null) {
                renderingSupport = new TruncRenderingSupport(new PatternRenderer(datetimeTrunc.getPattern()), null);
            }
            else {
                emulation = new DateTruncEmulation(toDateFunction, typeConfiguration);
            }
        }
        this.datetimeRenderingSupport = renderingSupport;
        this.dateTruncEmulation = emulation;
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final NodeBuilder nodeBuilder = queryEngine.getCriteriaBuilder();
        final List<SqmTypedNode<?>> args = new ArrayList<SqmTypedNode<?>>(arguments);
        FunctionRenderer renderingSupport;
        ArgumentsValidator argumentsValidator;
        if (arguments.size() == 2 && arguments.get(1) instanceof SqmExtractUnit) {
            renderingSupport = this.datetimeRenderingSupport;
            argumentsValidator = TruncArgumentsValidator.DATETIME_VALIDATOR;
            if (this.datetimeTrunc == null) {
                throw new UnsupportedOperationException("Datetime truncation is not supported for this database");
            }
            if (this.datetimeTrunc.getPattern() == null) {
                return this.dateTruncEmulation.generateSqmFunctionExpression(arguments, impliedResultType, queryEngine);
            }
            if (this.datetimeTrunc == DatetimeTrunc.TRUNC) {
                final TemporalUnit temporalUnit = ((SqmExtractUnit)arguments.get(1)).getUnit();
                String pattern = null;
                switch (temporalUnit) {
                    case YEAR: {
                        pattern = "YYYY";
                        break;
                    }
                    case MONTH: {
                        pattern = "MM";
                        break;
                    }
                    case WEEK: {
                        pattern = "IW";
                        break;
                    }
                    case DAY: {
                        pattern = "DD";
                        break;
                    }
                    case HOUR: {
                        pattern = "HH";
                        break;
                    }
                    case MINUTE: {
                        pattern = "MI";
                        break;
                    }
                    case SECOND: {
                        pattern = "SS";
                        break;
                    }
                    default: {
                        throw new UnsupportedOperationException("Temporal unit not supported [" + temporalUnit);
                    }
                }
                args.set(1, new SqmLiteral<Object>(pattern, (SqmExpressible<? super Object>)nodeBuilder.getTypeConfiguration().getBasicTypeForJavaType(String.class), nodeBuilder));
            }
        }
        else {
            renderingSupport = this.numericRenderingSupport;
            argumentsValidator = TruncArgumentsValidator.NUMERIC_VALIDATOR;
        }
        return new SelfRenderingSqmFunction<T>(this, renderingSupport, args, impliedResultType, argumentsValidator, this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
    
    public enum DatetimeTrunc
    {
        DATE_TRUNC("date_trunc('?2',?1)"), 
        DATETRUNC("datetrunc(?2,?1)"), 
        TRUNC("trunc(?1,?2)"), 
        FORMAT((String)null);
        
        private final String pattern;
        
        private DatetimeTrunc(final String pattern) {
            this.pattern = pattern;
        }
        
        public String getPattern() {
            return this.pattern;
        }
    }
    
    protected static class TruncRenderingSupport implements FunctionRenderer
    {
        private final PatternRenderer truncPattern;
        private final PatternRenderer twoArgTruncPattern;
        
        public TruncRenderingSupport(final PatternRenderer truncPattern, final PatternRenderer twoArgTruncPattern) {
            this.truncPattern = truncPattern;
            this.twoArgTruncPattern = twoArgTruncPattern;
        }
        
        @Override
        public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
            PatternRenderer pattern;
            if (this.twoArgTruncPattern != null && sqlAstArguments.size() == 2) {
                pattern = this.twoArgTruncPattern;
            }
            else {
                pattern = this.truncPattern;
            }
            pattern.render(sqlAppender, sqlAstArguments, walker);
        }
    }
    
    protected static class TruncArgumentsValidator implements ArgumentsValidator
    {
        protected static final ArgumentTypesValidator DATETIME_VALIDATOR;
        protected static final ArgumentTypesValidator NUMERIC_VALIDATOR;
        
        @Override
        public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
            if (arguments.size() == 2 && arguments.get(1) instanceof SqmExtractUnit) {
                TruncArgumentsValidator.DATETIME_VALIDATOR.validate(arguments, functionName, typeConfiguration);
            }
            else {
                TruncArgumentsValidator.NUMERIC_VALIDATOR.validate(arguments, functionName, typeConfiguration);
            }
        }
        
        static {
            DATETIME_VALIDATOR = new ArgumentTypesValidator(StandardArgumentsValidators.exactly(2), new FunctionParameterType[] { FunctionParameterType.TEMPORAL, FunctionParameterType.TEMPORAL_UNIT });
            NUMERIC_VALIDATOR = new ArgumentTypesValidator(StandardArgumentsValidators.between(1, 2), new FunctionParameterType[] { FunctionParameterType.NUMERIC, FunctionParameterType.NUMERIC });
        }
    }
}
