// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import org.enginehub.piston.util.ValueProvider;

public interface InjectedValueStore extends InjectedValueAccess
{
     <T> void injectValue(final Key<T> p0, final ValueProvider<InjectedValueAccess, T> p1);
}
