// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.events;

import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.Mark;

public final class MappingEndEvent extends CollectionEndEvent
{
    public MappingEndEvent(final Mark startMark, final Mark endMark) {
        super(startMark, endMark);
    }
    
    @Override
    public ID getEventId() {
        return ID.MappingEnd;
    }
}
