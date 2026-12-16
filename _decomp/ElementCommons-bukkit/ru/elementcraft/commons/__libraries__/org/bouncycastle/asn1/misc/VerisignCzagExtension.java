// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERIA5String;

public class VerisignCzagExtension extends DERIA5String
{
    public VerisignCzagExtension(final DERIA5String deria5String) {
        super(deria5String.getString());
    }
    
    @Override
    public String toString() {
        return "VerisignCzagExtension: " + this.getString();
    }
}
