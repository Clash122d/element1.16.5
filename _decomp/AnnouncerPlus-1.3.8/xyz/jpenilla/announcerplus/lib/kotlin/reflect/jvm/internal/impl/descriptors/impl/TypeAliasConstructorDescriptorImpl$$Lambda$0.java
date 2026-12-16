// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class TypeAliasConstructorDescriptorImpl$$Lambda$0 implements Function0
{
    private final TypeAliasConstructorDescriptorImpl arg$0;
    private final ClassConstructorDescriptor arg$1;
    
    public TypeAliasConstructorDescriptorImpl$$Lambda$0(final TypeAliasConstructorDescriptorImpl arg$0, final ClassConstructorDescriptor arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return withDispatchReceiver_delegate$lambda$2(this.arg$0, this.arg$1);
    }
}
