// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class PredefinedEnhancementInfoKt$$Lambda$1 implements Function1
{
    private final SignatureBuildingComponents arg$0;
    
    public PredefinedEnhancementInfoKt$$Lambda$1(final SignatureBuildingComponents arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$43$lambda$42$lambda$3$lambda$2(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder)o);
    }
}
