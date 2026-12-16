// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Binding;

public interface ProvisionListener
{
     <T> void onProvision(final ProvisionInvocation<T> p0);
    
    public abstract static class ProvisionInvocation<T>
    {
        public abstract Binding<T> getBinding();
        
        public abstract T provision();
    }
}
