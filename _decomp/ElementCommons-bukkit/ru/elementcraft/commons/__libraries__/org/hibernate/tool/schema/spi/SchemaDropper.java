// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SchemaDropper
{
    void doDrop(final Metadata p0, final ExecutionOptions p1, final ContributableMatcher p2, final SourceDescriptor p3, final TargetDescriptor p4);
    
    DelayedDropAction buildDelayedAction(final Metadata p0, final ExecutionOptions p1, final ContributableMatcher p2, final SourceDescriptor p3);
}
