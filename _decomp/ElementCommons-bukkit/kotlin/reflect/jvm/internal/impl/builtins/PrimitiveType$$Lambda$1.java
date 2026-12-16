// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.functions.Function0;

class PrimitiveType$$Lambda$1 implements Function0
{
    private final PrimitiveType arg$0;
    
    public PrimitiveType$$Lambda$1(final PrimitiveType arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return arrayTypeFqName_delegate$lambda$1(this.arg$0);
    }
}
