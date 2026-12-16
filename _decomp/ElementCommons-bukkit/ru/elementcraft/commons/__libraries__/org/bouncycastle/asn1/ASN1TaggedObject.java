// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1TaggedObject extends ASN1Primitive implements ASN1TaggedObjectParser
{
    final int tagNo;
    final boolean explicit;
    final ASN1Encodable obj;
    
    public static ASN1TaggedObject getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        if (b) {
            return getInstance(asn1TaggedObject.getObject());
        }
        throw new IllegalArgumentException("implicitly tagged tagged object");
    }
    
    public static ASN1TaggedObject getInstance(final Object o) {
        if (o == null || o instanceof ASN1TaggedObject) {
            return (ASN1TaggedObject)o;
        }
        if (o instanceof byte[]) {
            try {
                return getInstance(ASN1Primitive.fromByteArray((byte[])o));
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + ex.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + o.getClass().getName());
    }
    
    public ASN1TaggedObject(final boolean b, final int tagNo, final ASN1Encodable obj) {
        if (null == obj) {
            throw new NullPointerException("'obj' cannot be null");
        }
        this.tagNo = tagNo;
        this.explicit = (b || obj instanceof ASN1Choice);
        this.obj = obj;
    }
    
    @Override
    boolean asn1Equals(final ASN1Primitive asn1Primitive) {
        if (!(asn1Primitive instanceof ASN1TaggedObject)) {
            return false;
        }
        final ASN1TaggedObject asn1TaggedObject = (ASN1TaggedObject)asn1Primitive;
        if (this.tagNo != asn1TaggedObject.tagNo || this.explicit != asn1TaggedObject.explicit) {
            return false;
        }
        final ASN1Primitive asn1Primitive2 = this.obj.toASN1Primitive();
        final ASN1Primitive asn1Primitive3 = asn1TaggedObject.obj.toASN1Primitive();
        return asn1Primitive2 == asn1Primitive3 || asn1Primitive2.asn1Equals(asn1Primitive3);
    }
    
    @Override
    public int hashCode() {
        return this.tagNo ^ (this.explicit ? 15 : 240) ^ this.obj.toASN1Primitive().hashCode();
    }
    
    public int getTagNo() {
        return this.tagNo;
    }
    
    public boolean isExplicit() {
        return this.explicit;
    }
    
    public ASN1Primitive getObject() {
        return this.obj.toASN1Primitive();
    }
    
    public ASN1Encodable getObjectParser(final int i, final boolean b) throws IOException {
        switch (i) {
            case 17: {
                return ASN1Set.getInstance(this, b).parser();
            }
            case 16: {
                return ASN1Sequence.getInstance(this, b).parser();
            }
            case 4: {
                return ASN1OctetString.getInstance(this, b).parser();
            }
            default: {
                if (b) {
                    return this.getObject();
                }
                throw new ASN1Exception("implicit tagging not implemented for tag: " + i);
            }
        }
    }
    
    public ASN1Primitive getLoadedObject() {
        return this.toASN1Primitive();
    }
    
    @Override
    ASN1Primitive toDERObject() {
        return new DERTaggedObject(this.explicit, this.tagNo, this.obj);
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return new DLTaggedObject(this.explicit, this.tagNo, this.obj);
    }
    
    @Override
    abstract void encode(final ASN1OutputStream p0, final boolean p1) throws IOException;
    
    @Override
    public String toString() {
        return "[" + this.tagNo + "]" + this.obj;
    }
}
