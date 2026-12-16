// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;

public interface FetchOptions extends FetchTimingAccess, FetchStyleAccess
{
    default FetchOptions valueOf(final FetchTiming fetchTiming, final FetchStyle fetchStyle) {
        return new FetchOptionsImpl(fetchTiming, fetchStyle);
    }
}
