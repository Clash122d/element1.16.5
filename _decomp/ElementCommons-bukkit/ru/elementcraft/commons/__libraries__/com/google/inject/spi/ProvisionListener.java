// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public interface ProvisionListener
{
     <T> void onProvision(final ProvisionInvocation<T> provision);
    
    public abstract static class ProvisionInvocation<T>
    {
        public abstract Binding<T> getBinding();
        
        public abstract T provision();
    }
}
