// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KTypeImpl$$Lambda$3 implements Function0
{
    private final KTypeImpl arg$0;
    private final int arg$1;
    private final Lazy arg$2;
    
    public KTypeImpl$$Lambda$3(final KTypeImpl arg$0, final int arg$2, final Lazy arg$3) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
    }
    
    @Override
    public Object invoke() {
        return arguments_delegate$lambda$5$lambda$4$lambda$3(this.arg$0, this.arg$1, this.arg$2);
    }
}
