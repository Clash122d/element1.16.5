// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import kotlin.jvm.functions.Function1;

class OverridingUtilsKt$$Lambda$1 implements Function1
{
    private final SmartSet arg$0;
    
    public OverridingUtilsKt$$Lambda$1(final SmartSet arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return selectMostSpecificInEachOverridableGroup$lambda$2(this.arg$0, o);
    }
}
