// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.factory;

import java.util.Collection;

public interface SingletonStore<P>
{
     <C extends P> C getSingleton(final Class<C> p0);
    
    Collection<P> retrieveAllOfType();
    
     <C extends P> Collection<C> retrieveAllOfType(final Class<C> p0);
}
