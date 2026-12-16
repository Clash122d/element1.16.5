// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRendererImpl$$Lambda$4 implements Function1
{
    private final DescriptorRendererImpl arg$0;
    
    public DescriptorRendererImpl$$Lambda$4(final DescriptorRendererImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return renderSuperTypes$lambda$34(this.arg$0, (KotlinType)o);
    }
}
