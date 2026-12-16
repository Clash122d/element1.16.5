// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;

public class DLTaggedObject extends ASN1TaggedObject
{
    public DLTaggedObject(final boolean b, final int n, final ASN1Encodable asn1Encodable) {
        super(b, n, asn1Encodable);
    }
    
    @Override
    boolean isConstructed() {
        return this.explicit || this.obj.toASN1Primitive().toDLObject().isConstructed();
    }
    
    @Override
    int encodedLength() throws IOException {
        final int encodedLength = this.obj.toASN1Primitive().toDLObject().encodedLength();
        if (this.explicit) {
            return StreamUtil.calculateTagLength(this.tagNo) + StreamUtil.calculateBodyLength(encodedLength) + encodedLength;
        }
        return StreamUtil.calculateTagLength(this.tagNo) + (encodedLength - 1);
    }
    
    @Override
    void encode(final ASN1OutputStream asn1OutputStream, final boolean b) throws IOException {
        final ASN1Primitive dlObject = this.obj.toASN1Primitive().toDLObject();
        int n = 128;
        if (this.explicit || dlObject.isConstructed()) {
            n |= 0x20;
        }
        asn1OutputStream.writeTag(b, n, this.tagNo);
        if (this.explicit) {
            asn1OutputStream.writeLength(dlObject.encodedLength());
        }
        asn1OutputStream.getDLSubStream().writePrimitive(dlObject, this.explicit);
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return this;
    }
}
