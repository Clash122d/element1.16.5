// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.full;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KClasses$$Lambda$0 implements Function0
{
    private final KClass arg$0;
    
    public KClasses$$Lambda$0(final KClass arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return _get_defaultType_$lambda$2(this.arg$0);
    }
}
