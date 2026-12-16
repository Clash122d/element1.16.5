// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.IndirectPriorityQueue;

public interface FloatIndirectPriorityQueue extends IndirectPriorityQueue<Float>
{
    FloatComparator comparator();
}
