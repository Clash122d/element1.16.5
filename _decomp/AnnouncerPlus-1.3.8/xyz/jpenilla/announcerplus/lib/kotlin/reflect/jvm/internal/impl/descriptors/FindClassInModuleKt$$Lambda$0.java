// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class FindClassInModuleKt$$Lambda$0 implements Function1
{
    public static final FindClassInModuleKt$$Lambda$0 INSTANCE;
    
    public FindClassInModuleKt$$Lambda$0() {
    }
    
    static {
        INSTANCE = new FindClassInModuleKt$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return findNonGenericClassAcrossDependencies$lambda$1((ClassId)o);
    }
}
