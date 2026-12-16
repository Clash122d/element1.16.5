// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class BuiltinMethodsWithSpecialGenericSignature$$Lambda$2 implements Function1
{
    public static final BuiltinMethodsWithSpecialGenericSignature$$Lambda$2 INSTANCE;
    
    public BuiltinMethodsWithSpecialGenericSignature$$Lambda$2() {
    }
    
    static {
        INSTANCE = new BuiltinMethodsWithSpecialGenericSignature$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getSpecialSignatureInfo$lambda$3((CallableMemberDescriptor)o);
    }
}
