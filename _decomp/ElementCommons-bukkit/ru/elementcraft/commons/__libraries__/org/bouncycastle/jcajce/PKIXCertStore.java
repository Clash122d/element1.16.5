// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.StoreException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Selector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Store;
import java.security.cert.Certificate;

public interface PKIXCertStore<T extends Certificate> extends Store<T>
{
    Collection<T> getMatches(final Selector<T> p0) throws StoreException;
}
