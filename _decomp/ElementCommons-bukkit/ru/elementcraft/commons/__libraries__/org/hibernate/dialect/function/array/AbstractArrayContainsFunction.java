// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionReturnTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public abstract class AbstractArrayContainsFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    protected static final DeprecationLogger LOG;
    protected final boolean nullable;
    
    public AbstractArrayContainsFunction(final boolean nullable, final TypeConfiguration typeConfiguration) {
        super("array_contains" + (nullable ? "_nullable" : ""), StandardArgumentsValidators.composite(StandardArgumentsValidators.exactly(2), ArrayContainsArgumentValidator.INSTANCE), StandardFunctionReturnTypeResolvers.invariant(typeConfiguration.standardBasicTypeForJavaType(Boolean.class)), ArrayContainsArgumentTypeResolver.INSTANCE);
        this.nullable = nullable;
    }
    
    @Override
    public String getArgumentListSignature() {
        return "(ARRAY haystackArray, OBJECT needleElementOrArray)";
    }
    
    static {
        LOG = Logger.getMessageLogger(DeprecationLogger.class, AbstractArrayContainsFunction.class.getName());
    }
}
