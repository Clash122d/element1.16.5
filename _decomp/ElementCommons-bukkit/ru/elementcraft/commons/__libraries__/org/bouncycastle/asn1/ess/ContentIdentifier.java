// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ess;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class ContentIdentifier extends ASN1Object
{
    ASN1OctetString value;
    
    public static ContentIdentifier getInstance(final Object o) {
        if (o instanceof ContentIdentifier) {
            return (ContentIdentifier)o;
        }
        if (o != null) {
            return new ContentIdentifier(ASN1OctetString.getInstance(o));
        }
        return null;
    }
    
    private ContentIdentifier(final ASN1OctetString value) {
        this.value = value;
    }
    
    public ContentIdentifier(final byte[] array) {
        this(new DEROctetString(array));
    }
    
    public ASN1OctetString getValue() {
        return this.value;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.value;
    }
}
