// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.sequence;

import java.util.List;

@FunctionalInterface
public interface ReplacementsHandler<T>
{
    void handleReplacement(final int p0, final List<T> p1, final List<T> p2);
}
