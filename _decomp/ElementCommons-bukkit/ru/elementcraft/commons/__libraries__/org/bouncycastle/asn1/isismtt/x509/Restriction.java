// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.isismtt.x509;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.DirectoryString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class Restriction extends ASN1Object
{
    private DirectoryString restriction;
    
    public static Restriction getInstance(final Object o) {
        if (o instanceof Restriction) {
            return (Restriction)o;
        }
        if (o != null) {
            return new Restriction(DirectoryString.getInstance(o));
        }
        return null;
    }
    
    private Restriction(final DirectoryString restriction) {
        this.restriction = restriction;
    }
    
    public Restriction(final String s) {
        this.restriction = new DirectoryString(s);
    }
    
    public DirectoryString getRestriction() {
        return this.restriction;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return this.restriction.toASN1Primitive();
    }
}
