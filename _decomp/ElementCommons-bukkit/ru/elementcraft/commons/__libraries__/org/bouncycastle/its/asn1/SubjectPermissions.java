// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.its.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Choice;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class SubjectPermissions extends ASN1Object implements ASN1Choice
{
    public static SubjectPermissions getInstance(final Object o) {
        if (o instanceof SubjectPermissions) {
            return (SubjectPermissions)o;
        }
        if (o != null) {
            return null;
        }
        return null;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return null;
    }
}
