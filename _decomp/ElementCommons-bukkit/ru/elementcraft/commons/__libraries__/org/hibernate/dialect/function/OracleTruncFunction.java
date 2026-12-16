// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.FunctionRenderer;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class OracleTruncFunction extends TruncFunction
{
    private final DateTruncEmulation dateTruncEmulation;
    
    public OracleTruncFunction(final TypeConfiguration typeConfiguration) {
        super("trunc(?1)", "trunc(?1,?2)", DatetimeTrunc.TRUNC, null, typeConfiguration);
        this.dateTruncEmulation = new DateTruncEmulation("to_date", typeConfiguration);
    }
    
    @Override
    protected <T> SelfRenderingSqmFunction<T> generateSqmFunctionExpression(final List<? extends SqmTypedNode<?>> arguments, final ReturnableType<T> impliedResultType, final QueryEngine queryEngine) {
        final List<SqmTypedNode<?>> args = new ArrayList<SqmTypedNode<?>>(arguments);
        FunctionRenderer renderer;
        ArgumentsValidator argumentsValidator;
        if (arguments.size() == 2 && arguments.get(1) instanceof SqmExtractUnit) {
            renderer = this.datetimeRenderingSupport;
            argumentsValidator = TruncArgumentsValidator.DATETIME_VALIDATOR;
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
                    return this.dateTruncEmulation.generateSqmFunctionExpression(arguments, impliedResultType, queryEngine);
                }
                default: {
                    throw new UnsupportedOperationException("Temporal unit not supported [" + temporalUnit);
                }
            }
            args.set(1, new SqmLiteral<Object>(pattern, (SqmExpressible<? super Object>)queryEngine.getTypeConfiguration().getBasicTypeForJavaType(String.class), queryEngine.getCriteriaBuilder()));
        }
        else {
            renderer = this.numericRenderingSupport;
            argumentsValidator = TruncArgumentsValidator.NUMERIC_VALIDATOR;
        }
        return new SelfRenderingSqmFunction<T>(this, renderer, args, impliedResultType, argumentsValidator, this.getReturnTypeResolver(), queryEngine.getCriteriaBuilder(), this.getName());
    }
}
