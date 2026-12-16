// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.interfaces;

import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface PKCS12BagAttributeCarrier
{
    void setBagAttribute(final ASN1ObjectIdentifier p0, final ASN1Encodable p1);
    
    ASN1Encodable getBagAttribute(final ASN1ObjectIdentifier p0);
    
    Enumeration getBagAttributeKeys();
}
