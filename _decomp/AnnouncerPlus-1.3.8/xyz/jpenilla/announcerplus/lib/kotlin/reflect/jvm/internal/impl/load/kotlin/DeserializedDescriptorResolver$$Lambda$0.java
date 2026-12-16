// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DeserializedDescriptorResolver$$Lambda$0 implements Function0
{
    public static final DeserializedDescriptorResolver$$Lambda$0 INSTANCE;
    
    public DeserializedDescriptorResolver$$Lambda$0() {
    }
    
    static {
        INSTANCE = new DeserializedDescriptorResolver$$Lambda$0();
    }
    
    @Override
    public Object invoke() {
        return createKotlinPackagePartScope$lambda$2();
    }
}
