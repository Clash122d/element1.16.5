// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.factory;

public interface Factory<P>
{
     <C extends P> C newInstance(final Class<C> p0);
}
