// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider;

import java.security.cert.CertStoreException;
import java.security.cert.CRL;
import java.security.cert.CertStore;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.StoreException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Selector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Store;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.security.cert.X509CRL;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PKIXCRLStoreSelector;

abstract class PKIXCRLUtil
{
    static Set findCRLs(final PKIXCRLStoreSelector pkixcrlStoreSelector, final Date when, final List list, final List list2) throws AnnotatedException {
        final HashSet set = new HashSet();
        try {
            findCRLs(set, pkixcrlStoreSelector, list2);
            findCRLs(set, pkixcrlStoreSelector, list);
        }
        catch (final AnnotatedException ex) {
            throw new AnnotatedException("Exception obtaining complete CRLs.", ex);
        }
        final HashSet set2 = new HashSet();
        for (final X509CRL x509CRL : set) {
            if (x509CRL.getNextUpdate().after(when)) {
                final X509Certificate certificateChecking = pkixcrlStoreSelector.getCertificateChecking();
                if (null != certificateChecking && !x509CRL.getThisUpdate().before(certificateChecking.getNotAfter())) {
                    continue;
                }
                set2.add(x509CRL);
            }
        }
        return set2;
    }
    
    private static void findCRLs(final HashSet set, final PKIXCRLStoreSelector pkixcrlStoreSelector, final List list) throws AnnotatedException {
        Object o = null;
        boolean b = false;
        for (final Object next : list) {
            if (next instanceof Store) {
                final Store store = (Store)next;
                try {
                    set.addAll(store.getMatches(pkixcrlStoreSelector));
                    b = true;
                }
                catch (final StoreException ex) {
                    o = new AnnotatedException("Exception searching in X.509 CRL store.", ex);
                }
            }
            else {
                final CertStore certStore = (CertStore)next;
                try {
                    set.addAll(PKIXCRLStoreSelector.getCRLs(pkixcrlStoreSelector, certStore));
                    b = true;
                }
                catch (final CertStoreException ex2) {
                    o = new AnnotatedException("Exception searching in X.509 CRL store.", ex2);
                }
            }
        }
        if (!b && o != null) {
            throw o;
        }
    }
}
