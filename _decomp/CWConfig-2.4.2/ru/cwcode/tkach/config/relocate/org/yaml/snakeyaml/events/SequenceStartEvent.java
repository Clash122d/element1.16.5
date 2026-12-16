// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.events;

import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.DumperOptions;
import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.Mark;

public final class SequenceStartEvent extends CollectionStartEvent
{
    public SequenceStartEvent(final String anchor, final String tag, final boolean implicit, final Mark startMark, final Mark endMark, final DumperOptions.FlowStyle flowStyle) {
        super(anchor, tag, implicit, startMark, endMark, flowStyle);
    }
    
    @Override
    public ID getEventId() {
        return ID.SequenceStart;
    }
}
