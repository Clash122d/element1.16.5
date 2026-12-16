// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.Map;

public interface MapSemantics<MKV extends Map<K, V>, K, V> extends CollectionSemantics<MKV, V>
{
    Iterator<K> getKeyIterator(final MKV p0);
    
    void visitKeys(final MKV p0, final Consumer<? super K> p1);
    
    void visitEntries(final MKV p0, final BiConsumer<? super K, ? super V> p1);
}
