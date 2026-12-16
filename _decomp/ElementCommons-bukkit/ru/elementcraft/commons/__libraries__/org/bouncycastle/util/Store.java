// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.util;

import java.util.Collection;

public interface Store<T>
{
    Collection<T> getMatches(final Selector<T> p0) throws StoreException;
}
