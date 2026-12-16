// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class AuthorityInformationAccess extends ASN1Object
{
    private AccessDescription[] descriptions;
    
    private static AccessDescription[] copy(final AccessDescription[] array) {
        final AccessDescription[] array2 = new AccessDescription[array.length];
        System.arraycopy(array, 0, array2, 0, array.length);
        return array2;
    }
    
    public static AuthorityInformationAccess getInstance(final Object o) {
        if (o instanceof AuthorityInformationAccess) {
            return (AuthorityInformationAccess)o;
        }
        if (o != null) {
            return new AuthorityInformationAccess(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public static AuthorityInformationAccess fromExtensions(final Extensions extensions) {
        return getInstance(Extensions.getExtensionParsedValue(extensions, Extension.authorityInfoAccess));
    }
    
    private AuthorityInformationAccess(final ASN1Sequence asn1Sequence) {
        if (asn1Sequence.size() < 1) {
            throw new IllegalArgumentException("sequence may not be empty");
        }
        this.descriptions = new AccessDescription[asn1Sequence.size()];
        for (int i = 0; i != asn1Sequence.size(); ++i) {
            this.descriptions[i] = AccessDescription.getInstance(asn1Sequence.getObjectAt(i));
        }
    }
    
    public AuthorityInformationAccess(final AccessDescription accessDescription) {
        this.descriptions = new AccessDescription[] { accessDescription };
    }
    
    public AuthorityInformationAccess(final AccessDescription[] array) {
        this.descriptions = copy(array);
    }
    
    public AuthorityInformationAccess(final ASN1ObjectIdentifier asn1ObjectIdentifier, final GeneralName generalName) {
        this(new AccessDescription(asn1ObjectIdentifier, generalName));
    }
    
    public AccessDescription[] getAccessDescriptions() {
        return copy(this.descriptions);
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(this.descriptions);
    }
    
    @Override
    public String toString() {
        return "AuthorityInformationAccess: Oid(" + this.descriptions[0].getAccessMethod().getId() + ")";
    }
}
