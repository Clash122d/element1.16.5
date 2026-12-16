// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.deprecation;

public abstract class DescriptorBasedDeprecationInfo extends DeprecationInfo
{
    @Override
    public boolean getPropagatesToOverrides() {
        return this.getForcePropagationToOverrides();
    }
    
    public boolean getForcePropagationToOverrides() {
        return false;
    }
}
