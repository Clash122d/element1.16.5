// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

class DescriptorEquivalenceForOverrides$$Lambda$2 implements TypeConstructorEquality
{
    private final boolean arg$0;
    private final CallableDescriptor arg$1;
    private final CallableDescriptor arg$2;
    
    public DescriptorEquivalenceForOverrides$$Lambda$2(final boolean arg$0, final CallableDescriptor arg$2, final CallableDescriptor arg$3) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
    }
    
    @Override
    public boolean equals(final TypeConstructor typeConstructor, final TypeConstructor typeConstructor2) {
        return areCallableDescriptorsEquivalent$lambda$3(this.arg$0, this.arg$1, this.arg$2, typeConstructor, typeConstructor2);
    }
}
