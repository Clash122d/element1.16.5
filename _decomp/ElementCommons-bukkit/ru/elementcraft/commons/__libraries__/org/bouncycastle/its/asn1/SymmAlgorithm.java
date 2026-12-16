// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Enumerated;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class SymmAlgorithm extends ASN1Object
{
    public static SymmAlgorithm aes128Ccm;
    private ASN1Enumerated symmAlgorithm;
    
    private SymmAlgorithm(final ASN1Enumerated symmAlgorithm) {
        this.symmAlgorithm = symmAlgorithm;
    }
    
    public SymmAlgorithm(final int n) {
        this.symmAlgorithm = new ASN1Enumerated(n);
    }
    
    public SymmAlgorithm getInstance(final Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof SymmAlgorithm) {
            return (SymmAlgorithm)o;
        }
        return new SymmAlgorithm(ASN1Enumerated.getInstance(o));
    }
    
    public ASN1Enumerated getSymmAlgorithm() {
        return this.symmAlgorithm;
    }
    
    public void setSymmAlgorithm(final ASN1Enumerated symmAlgorithm) {
        this.symmAlgorithm = symmAlgorithm;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.symmAlgorithm.toASN1Primitive();
    }
    
    static {
        SymmAlgorithm.aes128Ccm = new SymmAlgorithm(new ASN1Enumerated(0));
    }
}
