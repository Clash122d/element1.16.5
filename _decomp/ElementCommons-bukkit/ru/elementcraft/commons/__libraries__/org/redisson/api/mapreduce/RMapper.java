// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce;

import java.io.Serializable;

public interface RMapper<KIn, VIn, KOut, VOut> extends Serializable
{
    void map(final KIn p0, final VIn p1, final RCollector<KOut, VOut> p2);
}
