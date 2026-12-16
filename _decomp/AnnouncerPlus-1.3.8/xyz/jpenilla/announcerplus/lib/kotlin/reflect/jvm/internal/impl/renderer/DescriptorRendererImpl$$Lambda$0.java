// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DescriptorRendererImpl$$Lambda$0 implements Function0
{
    private final DescriptorRendererImpl arg$0;
    
    public DescriptorRendererImpl$$Lambda$0(final DescriptorRendererImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return functionTypeAnnotationsRenderer_delegate$lambda$1(this.arg$0);
    }
}
