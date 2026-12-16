// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;

class AbstractTypeConstructor$$Lambda$2 implements Function1
{
    private final AbstractTypeConstructor arg$0;
    
    public AbstractTypeConstructor$$Lambda$2(final AbstractTypeConstructor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return supertypes$lambda$7(this.arg$0, (AbstractTypeConstructor.Supertypes)o);
    }
}
