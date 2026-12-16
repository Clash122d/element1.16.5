// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmldsig11;

import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    private static final QName _ECKeyValue_QNAME;
    private static final QName _Prime_QNAME;
    private static final QName _GnB_QNAME;
    private static final QName _TnB_QNAME;
    private static final QName _PnB_QNAME;
    private static final QName _OCSPResponse_QNAME;
    private static final QName _DEREncodedKeyValue_QNAME;
    private static final QName _KeyInfoReference_QNAME;
    private static final QName _X509Digest_QNAME;
    
    public ECKeyValueType createECKeyValueType() {
        return new ECKeyValueType();
    }
    
    public PrimeFieldParamsType createPrimeFieldParamsType() {
        return new PrimeFieldParamsType();
    }
    
    public CharTwoFieldParamsType createCharTwoFieldParamsType() {
        return new CharTwoFieldParamsType();
    }
    
    public TnBFieldParamsType createTnBFieldParamsType() {
        return new TnBFieldParamsType();
    }
    
    public PnBFieldParamsType createPnBFieldParamsType() {
        return new PnBFieldParamsType();
    }
    
    public DEREncodedKeyValueType createDEREncodedKeyValueType() {
        return new DEREncodedKeyValueType();
    }
    
    public KeyInfoReferenceType createKeyInfoReferenceType() {
        return new KeyInfoReferenceType();
    }
    
    public X509DigestType createX509DigestType() {
        return new X509DigestType();
    }
    
    public NamedCurveType createNamedCurveType() {
        return new NamedCurveType();
    }
    
    public ECParametersType createECParametersType() {
        return new ECParametersType();
    }
    
    public FieldIDType createFieldIDType() {
        return new FieldIDType();
    }
    
    public CurveType createCurveType() {
        return new CurveType();
    }
    
    public ECValidationDataType createECValidationDataType() {
        return new ECValidationDataType();
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "ECKeyValue")
    public JAXBElement<ECKeyValueType> createECKeyValue(final ECKeyValueType value) {
        return (JAXBElement<ECKeyValueType>)new JAXBElement(ObjectFactory._ECKeyValue_QNAME, (Class)ECKeyValueType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "Prime")
    public JAXBElement<PrimeFieldParamsType> createPrime(final PrimeFieldParamsType value) {
        return (JAXBElement<PrimeFieldParamsType>)new JAXBElement(ObjectFactory._Prime_QNAME, (Class)PrimeFieldParamsType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "GnB")
    public JAXBElement<CharTwoFieldParamsType> createGnB(final CharTwoFieldParamsType value) {
        return (JAXBElement<CharTwoFieldParamsType>)new JAXBElement(ObjectFactory._GnB_QNAME, (Class)CharTwoFieldParamsType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "TnB")
    public JAXBElement<TnBFieldParamsType> createTnB(final TnBFieldParamsType value) {
        return (JAXBElement<TnBFieldParamsType>)new JAXBElement(ObjectFactory._TnB_QNAME, (Class)TnBFieldParamsType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "PnB")
    public JAXBElement<PnBFieldParamsType> createPnB(final PnBFieldParamsType value) {
        return (JAXBElement<PnBFieldParamsType>)new JAXBElement(ObjectFactory._PnB_QNAME, (Class)PnBFieldParamsType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "OCSPResponse")
    public JAXBElement<byte[]> createOCSPResponse(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._OCSPResponse_QNAME, (Class)byte[].class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "DEREncodedKeyValue")
    public JAXBElement<DEREncodedKeyValueType> createDEREncodedKeyValue(final DEREncodedKeyValueType value) {
        return (JAXBElement<DEREncodedKeyValueType>)new JAXBElement(ObjectFactory._DEREncodedKeyValue_QNAME, (Class)DEREncodedKeyValueType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "KeyInfoReference")
    public JAXBElement<KeyInfoReferenceType> createKeyInfoReference(final KeyInfoReferenceType value) {
        return (JAXBElement<KeyInfoReferenceType>)new JAXBElement(ObjectFactory._KeyInfoReference_QNAME, (Class)KeyInfoReferenceType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmldsig11#", name = "X509Digest")
    public JAXBElement<X509DigestType> createX509Digest(final X509DigestType value) {
        return (JAXBElement<X509DigestType>)new JAXBElement(ObjectFactory._X509Digest_QNAME, (Class)X509DigestType.class, (Class)null, (Object)value);
    }
    
    static {
        _ECKeyValue_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "ECKeyValue");
        _Prime_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "Prime");
        _GnB_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "GnB");
        _TnB_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "TnB");
        _PnB_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "PnB");
        _OCSPResponse_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "OCSPResponse");
        _DEREncodedKeyValue_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "DEREncodedKeyValue");
        _KeyInfoReference_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "KeyInfoReference");
        _X509Digest_QNAME = new QName("http://www.w3.org/2009/xmldsig11#", "X509Digest");
    }
}
