// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SchemaTruncator
{
    void doTruncate(final Metadata p0, final ExecutionOptions p1, final ContributableMatcher p2, final TargetDescriptor p3);
}
