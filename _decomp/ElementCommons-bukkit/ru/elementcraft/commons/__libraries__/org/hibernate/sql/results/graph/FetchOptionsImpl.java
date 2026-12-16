// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;

class FetchOptionsImpl implements FetchOptions
{
    private final FetchTiming fetchTiming;
    private final FetchStyle fetchStyle;
    
    FetchOptionsImpl(final FetchTiming fetchTiming, final FetchStyle fetchStyle) {
        this.fetchTiming = fetchTiming;
        this.fetchStyle = fetchStyle;
    }
    
    @Override
    public FetchStyle getStyle() {
        return this.fetchStyle;
    }
    
    @Override
    public FetchTiming getTiming() {
        return this.fetchTiming;
    }
}
