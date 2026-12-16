// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Choice;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class HashedData extends ASN1Object implements ASN1Choice
{
    private ASN1OctetString hashData;
    
    public HashedData(final byte[] array) {
        this.hashData = new DEROctetString(array);
    }
    
    private HashedData(final ASN1OctetString hashData) {
        this.hashData = hashData;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.hashData;
    }
    
    public ASN1OctetString getHashData() {
        return this.hashData;
    }
    
    public void setHashData(final ASN1OctetString hashData) {
        this.hashData = hashData;
    }
}
