// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;

class NotFoundClasses$$Lambda$1 implements Function1
{
    private final NotFoundClasses arg$0;
    
    public NotFoundClasses$$Lambda$1(final NotFoundClasses arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return classes$lambda$2(this.arg$0, (NotFoundClasses.ClassRequest)o);
    }
}
