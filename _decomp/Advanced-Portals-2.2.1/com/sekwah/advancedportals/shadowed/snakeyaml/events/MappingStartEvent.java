// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.snakeyaml.events;

import com.sekwah.advancedportals.shadowed.snakeyaml.DumperOptions;
import com.sekwah.advancedportals.shadowed.snakeyaml.error.Mark;

public final class MappingStartEvent extends CollectionStartEvent
{
    public MappingStartEvent(final String anchor, final String tag, final boolean implicit, final Mark startMark, final Mark endMark, final DumperOptions.FlowStyle flowStyle) {
        super(anchor, tag, implicit, startMark, endMark, flowStyle);
    }
    
    @Override
    public ID getEventId() {
        return ID.MappingStart;
    }
}
