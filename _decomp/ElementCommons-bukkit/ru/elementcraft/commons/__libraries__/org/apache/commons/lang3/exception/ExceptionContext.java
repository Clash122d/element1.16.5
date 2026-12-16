// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.tuple.Pair;
import java.util.List;

public interface ExceptionContext
{
    ExceptionContext addContextValue(final String p0, final Object p1);
    
    List<Pair<String, Object>> getContextEntries();
    
    Set<String> getContextLabels();
    
    List<Object> getContextValues(final String p0);
    
    Object getFirstContextValue(final String p0);
    
    String getFormattedExceptionMessage(final String p0);
    
    ExceptionContext setContextValue(final String p0, final Object p1);
}
