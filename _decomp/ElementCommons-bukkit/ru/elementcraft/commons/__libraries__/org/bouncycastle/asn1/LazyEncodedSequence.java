// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.util.Iterator;
import java.util.Enumeration;
import java.io.IOException;

class LazyEncodedSequence extends ASN1Sequence
{
    private byte[] encoded;
    
    LazyEncodedSequence(final byte[] encoded) throws IOException {
        this.encoded = encoded;
    }
    
    @Override
    public synchronized ASN1Encodable getObjectAt(final int n) {
        this.force();
        return super.getObjectAt(n);
    }
    
    @Override
    public synchronized Enumeration getObjects() {
        if (null != this.encoded) {
            return new LazyConstructionEnumeration(this.encoded);
        }
        return super.getObjects();
    }
    
    @Override
    public synchronized int hashCode() {
        this.force();
        return super.hashCode();
    }
    
    @Override
    public synchronized Iterator<ASN1Encodable> iterator() {
        this.force();
        return super.iterator();
    }
    
    @Override
    public synchronized int size() {
        this.force();
        return super.size();
    }
    
    @Override
    public synchronized ASN1Encodable[] toArray() {
        this.force();
        return super.toArray();
    }
    
    @Override
    ASN1Encodable[] toArrayInternal() {
        this.force();
        return super.toArrayInternal();
    }
    
    @Override
    synchronized int encodedLength() throws IOException {
        if (null != this.encoded) {
            return 1 + StreamUtil.calculateBodyLength(this.encoded.length) + this.encoded.length;
        }
        return super.toDLObject().encodedLength();
    }
    
    @Override
    synchronized void encode(final ASN1OutputStream asn1OutputStream, final boolean b) throws IOException {
        if (null != this.encoded) {
            asn1OutputStream.writeEncoded(b, 48, this.encoded);
        }
        else {
            super.toDLObject().encode(asn1OutputStream, b);
        }
    }
    
    @Override
    synchronized ASN1Primitive toDERObject() {
        this.force();
        return super.toDERObject();
    }
    
    @Override
    synchronized ASN1Primitive toDLObject() {
        this.force();
        return super.toDLObject();
    }
    
    private void force() {
        if (null != this.encoded) {
            final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
            final LazyConstructionEnumeration lazyConstructionEnumeration = new LazyConstructionEnumeration(this.encoded);
            while (lazyConstructionEnumeration.hasMoreElements()) {
                asn1EncodableVector.add((ASN1Encodable)lazyConstructionEnumeration.nextElement());
            }
            this.elements = asn1EncodableVector.takeElements();
            this.encoded = null;
        }
    }
}
