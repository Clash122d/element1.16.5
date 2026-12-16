// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Selector;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.X509CollectionStoreParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.X509StoreParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.CollectionStore;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.X509StoreSpi;

public class X509StoreAttrCertCollection extends X509StoreSpi
{
    private CollectionStore _store;
    
    @Override
    public void engineInit(final X509StoreParameters x509StoreParameters) {
        if (!(x509StoreParameters instanceof X509CollectionStoreParameters)) {
            throw new IllegalArgumentException(x509StoreParameters.toString());
        }
        this._store = new CollectionStore(((X509CollectionStoreParameters)x509StoreParameters).getCollection());
    }
    
    @Override
    public Collection engineGetMatches(final Selector selector) {
        return this._store.getMatches(selector);
    }
}
