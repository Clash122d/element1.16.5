// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1External extends ASN1Primitive
{
    protected ASN1ObjectIdentifier directReference;
    protected ASN1Integer indirectReference;
    protected ASN1Primitive dataValueDescriptor;
    protected int encoding;
    protected ASN1Primitive externalContent;
    
    public ASN1External(final ASN1EncodableVector asn1EncodableVector) {
        int n = 0;
        ASN1Primitive dataValueDescriptor = this.getObjFromVector(asn1EncodableVector, n);
        if (dataValueDescriptor instanceof ASN1ObjectIdentifier) {
            this.directReference = (ASN1ObjectIdentifier)dataValueDescriptor;
            ++n;
            dataValueDescriptor = this.getObjFromVector(asn1EncodableVector, n);
        }
        if (dataValueDescriptor instanceof ASN1Integer) {
            this.indirectReference = (ASN1Integer)dataValueDescriptor;
            ++n;
            dataValueDescriptor = this.getObjFromVector(asn1EncodableVector, n);
        }
        if (!(dataValueDescriptor instanceof ASN1TaggedObject)) {
            this.dataValueDescriptor = dataValueDescriptor;
            ++n;
            dataValueDescriptor = this.getObjFromVector(asn1EncodableVector, n);
        }
        if (asn1EncodableVector.size() != n + 1) {
            throw new IllegalArgumentException("input vector too large");
        }
        if (!(dataValueDescriptor instanceof ASN1TaggedObject)) {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        final ASN1TaggedObject asn1TaggedObject = (ASN1TaggedObject)dataValueDescriptor;
        this.setEncoding(asn1TaggedObject.getTagNo());
        this.externalContent = asn1TaggedObject.getObject();
    }
    
    private ASN1Primitive getObjFromVector(final ASN1EncodableVector asn1EncodableVector, final int n) {
        if (asn1EncodableVector.size() <= n) {
            throw new IllegalArgumentException("too few objects in input vector");
        }
        return asn1EncodableVector.get(n).toASN1Primitive();
    }
    
    public ASN1External(final ASN1ObjectIdentifier asn1ObjectIdentifier, final ASN1Integer asn1Integer, final ASN1Primitive asn1Primitive, final DERTaggedObject derTaggedObject) {
        this(asn1ObjectIdentifier, asn1Integer, asn1Primitive, derTaggedObject.getTagNo(), derTaggedObject.toASN1Primitive());
    }
    
    public ASN1External(final ASN1ObjectIdentifier directReference, final ASN1Integer indirectReference, final ASN1Primitive dataValueDescriptor, final int encoding, final ASN1Primitive asn1Primitive) {
        this.setDirectReference(directReference);
        this.setIndirectReference(indirectReference);
        this.setDataValueDescriptor(dataValueDescriptor);
        this.setEncoding(encoding);
        this.setExternalContent(asn1Primitive.toASN1Primitive());
    }
    
    @Override
    ASN1Primitive toDERObject() {
        return new DERExternal(this.directReference, this.indirectReference, this.dataValueDescriptor, this.encoding, this.externalContent);
    }
    
    @Override
    ASN1Primitive toDLObject() {
        return new DLExternal(this.directReference, this.indirectReference, this.dataValueDescriptor, this.encoding, this.externalContent);
    }
    
    @Override
    public int hashCode() {
        int hashCode = 0;
        if (this.directReference != null) {
            hashCode = this.directReference.hashCode();
        }
        if (this.indirectReference != null) {
            hashCode ^= this.indirectReference.hashCode();
        }
        if (this.dataValueDescriptor != null) {
            hashCode ^= this.dataValueDescriptor.hashCode();
        }
        return hashCode ^ this.externalContent.hashCode();
    }
    
    @Override
    boolean isConstructed() {
        return true;
    }
    
    @Override
    int encodedLength() throws IOException {
        return this.getEncoded().length;
    }
    
    @Override
    boolean asn1Equals(final ASN1Primitive asn1Primitive) {
        if (!(asn1Primitive instanceof ASN1External)) {
            return false;
        }
        if (this == asn1Primitive) {
            return true;
        }
        final ASN1External asn1External = (ASN1External)asn1Primitive;
        return (this.directReference == null || (asn1External.directReference != null && asn1External.directReference.equals(this.directReference))) && (this.indirectReference == null || (asn1External.indirectReference != null && asn1External.indirectReference.equals(this.indirectReference))) && (this.dataValueDescriptor == null || (asn1External.dataValueDescriptor != null && asn1External.dataValueDescriptor.equals(this.dataValueDescriptor))) && this.externalContent.equals(asn1External.externalContent);
    }
    
    public ASN1Primitive getDataValueDescriptor() {
        return this.dataValueDescriptor;
    }
    
    public ASN1ObjectIdentifier getDirectReference() {
        return this.directReference;
    }
    
    public int getEncoding() {
        return this.encoding;
    }
    
    public ASN1Primitive getExternalContent() {
        return this.externalContent;
    }
    
    public ASN1Integer getIndirectReference() {
        return this.indirectReference;
    }
    
    private void setDataValueDescriptor(final ASN1Primitive dataValueDescriptor) {
        this.dataValueDescriptor = dataValueDescriptor;
    }
    
    private void setDirectReference(final ASN1ObjectIdentifier directReference) {
        this.directReference = directReference;
    }
    
    private void setEncoding(final int n) {
        if (n < 0 || n > 2) {
            throw new IllegalArgumentException("invalid encoding value: " + n);
        }
        this.encoding = n;
    }
    
    private void setExternalContent(final ASN1Primitive externalContent) {
        this.externalContent = externalContent;
    }
    
    private void setIndirectReference(final ASN1Integer indirectReference) {
        this.indirectReference = indirectReference;
    }
}
