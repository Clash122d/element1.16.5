// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.List;
import java.io.Serializable;

public final class GenericErrorDetail extends InternalErrorDetail<GenericErrorDetail> implements Serializable
{
    public GenericErrorDetail(final ErrorId errorId, final String message, final List<Object> sources, final Throwable cause) {
        super(errorId, Preconditions.checkNotNull(message, (Object)"message"), sources, cause);
    }
    
    public void formatDetail(final List<ErrorDetail<?>> mergeableErrors, final Formatter formatter) {
        Preconditions.checkArgument(mergeableErrors.isEmpty(), (Object)"Unexpected mergeable errors");
        final List<Object> dependencies = this.getSources();
        for (final Object source : Lists.reverse(dependencies)) {
            formatter.format("  ", new Object[0]);
            new SourceFormatter(source, formatter, false).format();
        }
    }
    
    @Override
    public GenericErrorDetail withSources(final List<Object> newSources) {
        return new GenericErrorDetail(this.errorId, this.getMessage(), newSources, this.getCause());
    }
}
