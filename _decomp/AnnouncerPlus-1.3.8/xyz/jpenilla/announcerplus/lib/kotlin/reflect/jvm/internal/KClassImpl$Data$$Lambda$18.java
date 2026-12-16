// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KClassImpl$Data$$Lambda$18 implements Function0
{
    private final KotlinType arg$0;
    private final KClassImpl.Data arg$1;
    private final KClassImpl arg$2;
    
    public KClassImpl$Data$$Lambda$18(final KotlinType arg$0, final KClassImpl.Data arg$2, final KClassImpl arg$3) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
    }
    
    @Override
    public Object invoke() {
        return supertypes_delegate$lambda$18$lambda$15$lambda$14(this.arg$0, this.arg$1, this.arg$2);
    }
}
