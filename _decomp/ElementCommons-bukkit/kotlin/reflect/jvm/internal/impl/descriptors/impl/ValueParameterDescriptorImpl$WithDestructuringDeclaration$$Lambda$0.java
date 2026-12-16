// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;

class ValueParameterDescriptorImpl$WithDestructuringDeclaration$$Lambda$0 implements Function0
{
    private final ValueParameterDescriptorImpl.WithDestructuringDeclaration arg$0;
    
    public ValueParameterDescriptorImpl$WithDestructuringDeclaration$$Lambda$0(final ValueParameterDescriptorImpl.WithDestructuringDeclaration arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return copy$lambda$0(this.arg$0);
    }
}
