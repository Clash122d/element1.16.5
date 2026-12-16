// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.function.Supplier;

public class FailedConversionMapper
{
    public static <X extends Throwable> X mapOnto(final Supplier<X> newThrowable, final FailedConversion<?> conversion) {
        final X error = newThrowable.get();
        error.initCause(conversion.getError());
        conversion.getOtherFailures().forEach(f -> error.addSuppressed(f.getError()));
        return error;
    }
    
    private FailedConversionMapper() {
    }
}
