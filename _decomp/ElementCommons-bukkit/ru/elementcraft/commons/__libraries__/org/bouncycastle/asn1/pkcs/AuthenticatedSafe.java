// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DLSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.BERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class AuthenticatedSafe extends ASN1Object
{
    private ContentInfo[] info;
    private boolean isBer;
    
    private AuthenticatedSafe(final ASN1Sequence asn1Sequence) {
        this.isBer = true;
        this.info = new ContentInfo[asn1Sequence.size()];
        for (int i = 0; i != this.info.length; ++i) {
            this.info[i] = ContentInfo.getInstance(asn1Sequence.getObjectAt(i));
        }
        this.isBer = (asn1Sequence instanceof BERSequence);
    }
    
    public static AuthenticatedSafe getInstance(final Object o) {
        if (o instanceof AuthenticatedSafe) {
            return (AuthenticatedSafe)o;
        }
        if (o != null) {
            return new AuthenticatedSafe(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public AuthenticatedSafe(final ContentInfo[] array) {
        this.isBer = true;
        this.info = this.copy(array);
    }
    
    public ContentInfo[] getContentInfo() {
        return this.copy(this.info);
    }
    
    private ContentInfo[] copy(final ContentInfo[] array) {
        final ContentInfo[] array2 = new ContentInfo[array.length];
        System.arraycopy(array, 0, array2, 0, array2.length);
        return array2;
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        if (this.isBer) {
            return new BERSequence(this.info);
        }
        return new DLSequence(this.info);
    }
}
