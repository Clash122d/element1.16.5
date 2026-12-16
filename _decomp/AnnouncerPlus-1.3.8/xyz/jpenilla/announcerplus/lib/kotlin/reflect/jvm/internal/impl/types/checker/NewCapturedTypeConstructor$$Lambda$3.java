// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class NewCapturedTypeConstructor$$Lambda$3 implements Function0
{
    private final NewCapturedTypeConstructor arg$0;
    private final KotlinTypeRefiner arg$1;
    
    public NewCapturedTypeConstructor$$Lambda$3(final NewCapturedTypeConstructor arg$0, final KotlinTypeRefiner arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return refine$lambda$6$lambda$5(this.arg$0, this.arg$1);
    }
}
