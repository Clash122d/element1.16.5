// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CRLHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.CertificateList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.CollectionStore;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Store;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.OriginatorInfo;

public class OriginatorInformation
{
    private OriginatorInfo originatorInfo;
    
    OriginatorInformation(final OriginatorInfo originatorInfo) {
        this.originatorInfo = originatorInfo;
    }
    
    public Store getCertificates() {
        final ASN1Set certificates = this.originatorInfo.getCertificates();
        if (certificates != null) {
            final ArrayList list = new ArrayList(certificates.size());
            final Enumeration objects = certificates.getObjects();
            while (objects.hasMoreElements()) {
                final ASN1Primitive asn1Primitive = objects.nextElement().toASN1Primitive();
                if (asn1Primitive instanceof ASN1Sequence) {
                    list.add((Object)new X509CertificateHolder(Certificate.getInstance(asn1Primitive)));
                }
            }
            return new CollectionStore(list);
        }
        return new CollectionStore(new ArrayList());
    }
    
    public Store getCRLs() {
        final ASN1Set crLs = this.originatorInfo.getCRLs();
        if (crLs != null) {
            final ArrayList list = new ArrayList(crLs.size());
            final Enumeration objects = crLs.getObjects();
            while (objects.hasMoreElements()) {
                final ASN1Primitive asn1Primitive = objects.nextElement().toASN1Primitive();
                if (asn1Primitive instanceof ASN1Sequence) {
                    list.add((Object)new X509CRLHolder(CertificateList.getInstance(asn1Primitive)));
                }
            }
            return new CollectionStore(list);
        }
        return new CollectionStore(new ArrayList());
    }
    
    public OriginatorInfo toASN1Structure() {
        return this.originatorInfo;
    }
}
