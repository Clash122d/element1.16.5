// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.style;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.RDN;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500NameStyle;

public class BCStrictStyle extends BCStyle
{
    public static final X500NameStyle INSTANCE;
    
    @Override
    public boolean areEqual(final X500Name x500Name, final X500Name x500Name2) {
        final RDN[] rdNs = x500Name.getRDNs();
        final RDN[] rdNs2 = x500Name2.getRDNs();
        if (rdNs.length != rdNs2.length) {
            return false;
        }
        for (int i = 0; i != rdNs.length; ++i) {
            if (!this.rdnAreEqual(rdNs[i], rdNs2[i])) {
                return false;
            }
        }
        return true;
    }
    
    static {
        INSTANCE = new BCStrictStyle();
    }
}
