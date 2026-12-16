// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.cmp;

import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cmp.RevDetails;

public class RevocationDetails
{
    private RevDetails revDetails;
    
    public RevocationDetails(final RevDetails revDetails) {
        this.revDetails = revDetails;
    }
    
    public X500Name getSubject() {
        return this.revDetails.getCertDetails().getSubject();
    }
    
    public X500Name getIssuer() {
        return this.revDetails.getCertDetails().getIssuer();
    }
    
    public BigInteger getSerialNumber() {
        return this.revDetails.getCertDetails().getSerialNumber().getValue();
    }
    
    public RevDetails toASN1Structure() {
        return this.revDetails;
    }
}
