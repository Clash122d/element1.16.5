// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class SignatureBuildingComponents$$Lambda$0 implements Function1
{
    public static final SignatureBuildingComponents$$Lambda$0 INSTANCE;
    
    public SignatureBuildingComponents$$Lambda$0() {
    }
    
    static {
        INSTANCE = new SignatureBuildingComponents$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return jvmDescriptor$lambda$2((String)o);
    }
}
