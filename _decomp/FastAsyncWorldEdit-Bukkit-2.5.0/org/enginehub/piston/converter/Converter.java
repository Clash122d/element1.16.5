// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import org.enginehub.piston.inject.InjectedValueAccess;

@FunctionalInterface
public interface Converter<T>
{
    ConversionResult<T> convert(final String p0, final InjectedValueAccess p1);
}
