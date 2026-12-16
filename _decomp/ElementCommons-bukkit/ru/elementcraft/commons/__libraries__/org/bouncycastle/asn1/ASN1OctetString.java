// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Strings;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.encoders.Hex;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.IOException;

public abstract class ASN1OctetString extends ASN1Primitive implements ASN1OctetStringParser
{
    byte[] string;
    
    public static ASN1OctetString getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        if (b) {
            if (!asn1TaggedObject.isExplicit()) {
                throw new IllegalArgumentException("object implicit - explicit expected.");
            }
            return getInstance(asn1TaggedObject.getObject());
        }
        else {
            final ASN1Primitive object = asn1TaggedObject.getObject();
            if (asn1TaggedObject.isExplicit()) {
                final ASN1OctetString instance = getInstance(object);
                if (asn1TaggedObject instanceof BERTaggedObject) {
                    return new BEROctetString(new ASN1OctetString[] { instance });
                }
                return (ASN1OctetString)new BEROctetString(new ASN1OctetString[] { instance }).toDLObject();
            }
            else if (object instanceof ASN1OctetString) {
                final ASN1OctetString asn1OctetString = (ASN1OctetString)object;
                if (asn1TaggedObject instanceof BERTaggedObject) {
                    return asn1OctetString;
                }
                return (ASN1OctetString)asn1OctetString.toDLObject();
            }
            else {
                if (!(object instanceof ASN1Sequence)) {
                    throw new IllegalArgumentException("unknown object in getInstance: " + asn1TaggedObject.getClass().getName());
                }
                final ASN1Sequence asn1Sequence = (ASN1Sequence)object;
                if (asn1TaggedObject instanceof BERTaggedObject) {
                    return BEROctetString.fromSequence(asn1Sequence);
                }
                return (ASN1OctetString)BEROctetString.fromSequence(asn1Sequence).toDLObject();
            }
        }
    }
    
    public static ASN1OctetString getInstance(final Object o) {
        if (o == null || o instanceof ASN1OctetString) {
            return (ASN1OctetString)o;
        }
        if (o instanceof byte[]) {
            try {
                return getInstance(ASN1Primitive.fromByteArray((byte[])o));
            }
            catch (final IOException ex) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + ex.getMessage());
            }
        }
        if (o instanceof ASN1Encodable) {
            final ASN1Primitive asn1Primitive = ((ASN1Encodable)o).toASN1Primitive();
            if (asn1Primitive instanceof ASN1OctetString) {
                return (ASN1OctetString)asn1Primitive;
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + o.getClass().getName());
    }
    
    public ASN1OctetString(final byte[] string) {
        if (string == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.string = string;
    }
    
    public InputStream getOctetStream() {
        return new ByteArrayInputStream(this.string);
    }
    
    public ASN1OctetStringParser parser() {
        return this;
    }
    
    public byte[] getOctets() {
        return this.string;
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.getOctets());
    }
    
    @Override
    boolean asn1Equals(final ASN1Primitive asn1Primitive) {
        return asn1Primitive instanceof ASN1OctetString && Arrays.areEqual(this.string, ((ASN1OctetString)asn1Primitive).string);
    }
    
    public ASN1Primitive getLoadedObject() {
        return this.toASN1Primitive();
    }
    
    @Override
    ASN1Primitive toDERObject() {
        return new DEROctetString(this.string);
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return new DEROctetString(this.string);
    }
    
    @Override
    abstract void encode(final ASN1OutputStream p0, final boolean p1) throws IOException;
    
    @Override
    public String toString() {
        return "#" + Strings.fromByteArray(Hex.encode(this.string));
    }
}
