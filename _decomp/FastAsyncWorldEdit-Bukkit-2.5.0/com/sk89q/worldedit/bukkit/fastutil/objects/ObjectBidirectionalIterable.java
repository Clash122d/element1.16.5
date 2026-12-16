// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.objects;

import java.util.Iterator;

public interface ObjectBidirectionalIterable<K> extends ObjectIterable<K>
{
    ObjectBidirectionalIterator<K> iterator();
}
