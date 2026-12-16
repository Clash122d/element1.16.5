// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.dane;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;

public class DANEEntryFactory
{
    private final DANEEntrySelectorFactory selectorFactory;
    
    public DANEEntryFactory(final DigestCalculator digestCalculator) {
        this.selectorFactory = new DANEEntrySelectorFactory(digestCalculator);
    }
    
    public DANEEntry createEntry(final String s, final X509CertificateHolder x509CertificateHolder) throws DANEException {
        return this.createEntry(s, 3, x509CertificateHolder);
    }
    
    public DANEEntry createEntry(final String s, final int i, final X509CertificateHolder x509CertificateHolder) throws DANEException {
        if (i < 0 || i > 3) {
            throw new DANEException("unknown certificate usage: " + i);
        }
        return new DANEEntry(this.selectorFactory.createSelector(s).getDomainName(), new byte[] { (byte)i, 0, 0 }, x509CertificateHolder);
    }
}
