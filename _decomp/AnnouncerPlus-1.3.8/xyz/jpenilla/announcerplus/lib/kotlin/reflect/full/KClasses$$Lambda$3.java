// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.full;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class KClasses$$Lambda$3 implements Function1
{
    private final KClass arg$0;
    
    public KClasses$$Lambda$3(final KClass arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return isSubclassOf$lambda$18(this.arg$0, (KClass)o);
    }
}
