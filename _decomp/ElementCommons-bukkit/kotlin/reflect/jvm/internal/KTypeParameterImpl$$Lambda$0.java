// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

class KTypeParameterImpl$$Lambda$0 implements Function0
{
    private final KTypeParameterImpl arg$0;
    
    public KTypeParameterImpl$$Lambda$0(final KTypeParameterImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return upperBounds_delegate$lambda$1(this.arg$0);
    }
}
