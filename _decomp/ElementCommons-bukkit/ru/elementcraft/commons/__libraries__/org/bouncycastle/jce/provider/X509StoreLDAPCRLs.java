// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.StoreException;
import java.util.HashSet;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.X509CRLStoreSelector;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Selector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.X509LDAPCertStoreParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.X509StoreParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.util.LDAPStoreHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.X509StoreSpi;

public class X509StoreLDAPCRLs extends X509StoreSpi
{
    private LDAPStoreHelper helper;
    
    @Override
    public void engineInit(final X509StoreParameters x509StoreParameters) {
        if (!(x509StoreParameters instanceof X509LDAPCertStoreParameters)) {
            throw new IllegalArgumentException("Initialization parameters must be an instance of " + X509LDAPCertStoreParameters.class.getName() + ".");
        }
        this.helper = new LDAPStoreHelper((X509LDAPCertStoreParameters)x509StoreParameters);
    }
    
    @Override
    public Collection engineGetMatches(final Selector selector) throws StoreException {
        if (!(selector instanceof X509CRLStoreSelector)) {
            return Collections.EMPTY_SET;
        }
        final X509CRLStoreSelector x509CRLStoreSelector = (X509CRLStoreSelector)selector;
        final HashSet set = new HashSet();
        if (x509CRLStoreSelector.isDeltaCRLIndicatorEnabled()) {
            set.addAll(this.helper.getDeltaCertificateRevocationLists(x509CRLStoreSelector));
        }
        else {
            set.addAll(this.helper.getDeltaCertificateRevocationLists(x509CRLStoreSelector));
            set.addAll(this.helper.getAttributeAuthorityRevocationLists(x509CRLStoreSelector));
            set.addAll(this.helper.getAttributeCertificateRevocationLists(x509CRLStoreSelector));
            set.addAll(this.helper.getAuthorityRevocationLists(x509CRLStoreSelector));
            set.addAll(this.helper.getCertificateRevocationLists(x509CRLStoreSelector));
        }
        return set;
    }
}
