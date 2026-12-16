// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.jvm.functions.Function0;

class LazyWrappedType$$Lambda$0 implements Function0
{
    private final KotlinTypeRefiner arg$0;
    private final LazyWrappedType arg$1;
    
    public LazyWrappedType$$Lambda$0(final KotlinTypeRefiner arg$0, final LazyWrappedType arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return refine$lambda$0(this.arg$0, this.arg$1);
    }
}
