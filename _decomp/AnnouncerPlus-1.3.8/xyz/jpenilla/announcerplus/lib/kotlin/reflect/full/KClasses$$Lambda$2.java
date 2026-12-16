// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.full;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DFS;

class KClasses$$Lambda$2 implements Neighbors
{
    private final KProperty1 arg$0;
    
    public KClasses$$Lambda$2(final KProperty1 arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Iterable getNeighbors(final Object o) {
        return isSubclassOf$lambda$17(this.arg$0, (KClass)o);
    }
}
