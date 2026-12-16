// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;

class GivenFunctionsMemberScope$$Lambda$0 implements Function0
{
    private final GivenFunctionsMemberScope arg$0;
    
    public GivenFunctionsMemberScope$$Lambda$0(final GivenFunctionsMemberScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return allDescriptors_delegate$lambda$0(this.arg$0);
    }
}
