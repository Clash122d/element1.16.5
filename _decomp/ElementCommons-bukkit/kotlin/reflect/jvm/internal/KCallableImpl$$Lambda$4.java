// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

class KCallableImpl$$Lambda$4 implements Function0
{
    private final KCallableImpl arg$0;
    
    public KCallableImpl$$Lambda$4(final KCallableImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return _absentArguments$lambda$14(this.arg$0);
    }
}
