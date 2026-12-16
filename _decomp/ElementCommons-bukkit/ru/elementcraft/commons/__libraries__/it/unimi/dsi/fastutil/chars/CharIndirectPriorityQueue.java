// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.IndirectPriorityQueue;

public interface CharIndirectPriorityQueue extends IndirectPriorityQueue<Character>
{
    CharComparator comparator();
}
