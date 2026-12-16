// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.IndirectPriorityQueue;

public interface IntIndirectPriorityQueue extends IndirectPriorityQueue<Integer>
{
    IntComparator comparator();
}
