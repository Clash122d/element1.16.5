// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CRLHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.CertificateList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.CRLBag;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.CertBag;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.Attribute;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.SafeBag;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class PKCS12SafeBag
{
    public static final ASN1ObjectIdentifier friendlyNameAttribute;
    public static final ASN1ObjectIdentifier localKeyIdAttribute;
    private SafeBag safeBag;
    
    public PKCS12SafeBag(final SafeBag safeBag) {
        this.safeBag = safeBag;
    }
    
    public SafeBag toASN1Structure() {
        return this.safeBag;
    }
    
    public ASN1ObjectIdentifier getType() {
        return this.safeBag.getBagId();
    }
    
    public Attribute[] getAttributes() {
        final ASN1Set bagAttributes = this.safeBag.getBagAttributes();
        if (bagAttributes == null) {
            return null;
        }
        final Attribute[] array = new Attribute[bagAttributes.size()];
        for (int i = 0; i != bagAttributes.size(); ++i) {
            array[i] = Attribute.getInstance(bagAttributes.getObjectAt(i));
        }
        return array;
    }
    
    public Object getBagValue() {
        if (this.getType().equals(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag)) {
            return new PKCS8EncryptedPrivateKeyInfo(EncryptedPrivateKeyInfo.getInstance(this.safeBag.getBagValue()));
        }
        if (this.getType().equals(PKCSObjectIdentifiers.certBag)) {
            return new X509CertificateHolder(Certificate.getInstance(ASN1OctetString.getInstance(CertBag.getInstance(this.safeBag.getBagValue()).getCertValue()).getOctets()));
        }
        if (this.getType().equals(PKCSObjectIdentifiers.keyBag)) {
            return PrivateKeyInfo.getInstance(this.safeBag.getBagValue());
        }
        if (this.getType().equals(PKCSObjectIdentifiers.crlBag)) {
            return new X509CRLHolder(CertificateList.getInstance(ASN1OctetString.getInstance(CRLBag.getInstance(this.safeBag.getBagValue()).getCrlValue()).getOctets()));
        }
        return this.safeBag.getBagValue();
    }
    
    static {
        friendlyNameAttribute = PKCSObjectIdentifiers.pkcs_9_at_friendlyName;
        localKeyIdAttribute = PKCSObjectIdentifiers.pkcs_9_at_localKeyId;
    }
}
