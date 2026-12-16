// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class NewCapturedTypeConstructor$$Lambda$2 implements Function0
{
    private final List arg$0;
    
    public NewCapturedTypeConstructor$$Lambda$2(final List arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return initializeSupertypes$lambda$3(this.arg$0);
    }
}
