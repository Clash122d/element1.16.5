// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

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
