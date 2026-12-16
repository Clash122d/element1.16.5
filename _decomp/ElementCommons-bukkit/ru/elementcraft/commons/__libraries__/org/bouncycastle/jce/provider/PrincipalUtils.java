// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500NameStyle;
import java.security.cert.X509CRL;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.interfaces.BCX509Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.X509AttributeCertificate;
import javax.security.auth.x500.X500Principal;
import java.security.cert.X509Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import java.security.cert.TrustAnchor;

class PrincipalUtils
{
    static X500Name getCA(final TrustAnchor trustAnchor) {
        return getX500Name(notNull(trustAnchor).getCA());
    }
    
    static X500Name getEncodedIssuerPrincipal(final Object o) {
        if (o instanceof X509Certificate) {
            return getIssuerPrincipal((X509Certificate)o);
        }
        return getX500Name((X500Principal)((X509AttributeCertificate)o).getIssuer().getPrincipals()[0]);
    }
    
    static X500Name getIssuerPrincipal(final X509Certificate x509Certificate) {
        if (x509Certificate instanceof BCX509Certificate) {
            return notNull(((BCX509Certificate)x509Certificate).getIssuerX500Name());
        }
        return getX500Name(notNull(x509Certificate).getIssuerX500Principal());
    }
    
    static X500Name getIssuerPrincipal(final X509CRL x509CRL) {
        return getX500Name(notNull(x509CRL).getIssuerX500Principal());
    }
    
    static X500Name getSubjectPrincipal(final X509Certificate x509Certificate) {
        if (x509Certificate instanceof BCX509Certificate) {
            return notNull(((BCX509Certificate)x509Certificate).getSubjectX500Name());
        }
        return getX500Name(notNull(x509Certificate).getSubjectX500Principal());
    }
    
    static X500Name getX500Name(final X500Principal x500Principal) {
        return notNull(X500Name.getInstance(getEncoded(x500Principal)));
    }
    
    static X500Name getX500Name(final X500NameStyle x500NameStyle, final X500Principal x500Principal) {
        return notNull(X500Name.getInstance(x500NameStyle, getEncoded(x500Principal)));
    }
    
    private static byte[] getEncoded(final X500Principal x500Principal) {
        return notNull(notNull(x500Principal).getEncoded());
    }
    
    private static byte[] notNull(final byte[] array) {
        if (null == array) {
            throw new IllegalStateException();
        }
        return array;
    }
    
    private static TrustAnchor notNull(final TrustAnchor trustAnchor) {
        if (null == trustAnchor) {
            throw new IllegalStateException();
        }
        return trustAnchor;
    }
    
    private static X509Certificate notNull(final X509Certificate x509Certificate) {
        if (null == x509Certificate) {
            throw new IllegalStateException();
        }
        return x509Certificate;
    }
    
    private static X509CRL notNull(final X509CRL x509CRL) {
        if (null == x509CRL) {
            throw new IllegalStateException();
        }
        return x509CRL;
    }
    
    private static X500Name notNull(final X500Name x500Name) {
        if (null == x500Name) {
            throw new IllegalStateException();
        }
        return x500Name;
    }
    
    private static X500Principal notNull(final X500Principal x500Principal) {
        if (null == x500Principal) {
            throw new IllegalStateException();
        }
        return x500Principal;
    }
}
