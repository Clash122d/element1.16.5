// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.mapreduce;

import java.io.Serializable;

public interface RCollectionMapper<VIn, KOut, VOut> extends Serializable
{
    void map(final VIn p0, final RCollector<KOut, VOut> p1);
}
