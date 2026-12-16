// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmldsig;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    private static final QName _Signature_QNAME;
    private static final QName _SignatureValue_QNAME;
    private static final QName _SignedInfo_QNAME;
    private static final QName _CanonicalizationMethod_QNAME;
    private static final QName _SignatureMethod_QNAME;
    private static final QName _Reference_QNAME;
    private static final QName _Transforms_QNAME;
    private static final QName _Transform_QNAME;
    private static final QName _DigestMethod_QNAME;
    private static final QName _DigestValue_QNAME;
    private static final QName _KeyInfo_QNAME;
    private static final QName _KeyName_QNAME;
    private static final QName _MgmtData_QNAME;
    private static final QName _KeyValue_QNAME;
    private static final QName _RetrievalMethod_QNAME;
    private static final QName _X509Data_QNAME;
    private static final QName _PGPData_QNAME;
    private static final QName _SPKIData_QNAME;
    private static final QName _Object_QNAME;
    private static final QName _Manifest_QNAME;
    private static final QName _SignatureProperties_QNAME;
    private static final QName _SignatureProperty_QNAME;
    private static final QName _DSAKeyValue_QNAME;
    private static final QName _RSAKeyValue_QNAME;
    private static final QName _SPKIDataTypeSPKISexp_QNAME;
    private static final QName _PGPDataTypePGPKeyID_QNAME;
    private static final QName _PGPDataTypePGPKeyPacket_QNAME;
    private static final QName _X509DataTypeX509IssuerSerial_QNAME;
    private static final QName _X509DataTypeX509SKI_QNAME;
    private static final QName _X509DataTypeX509SubjectName_QNAME;
    private static final QName _X509DataTypeX509Certificate_QNAME;
    private static final QName _X509DataTypeX509CRL_QNAME;
    private static final QName _TransformTypeXPath_QNAME;
    private static final QName _SignatureMethodTypeHMACOutputLength_QNAME;
    
    public SignatureType createSignatureType() {
        return new SignatureType();
    }
    
    public SignatureValueType createSignatureValueType() {
        return new SignatureValueType();
    }
    
    public SignedInfoType createSignedInfoType() {
        return new SignedInfoType();
    }
    
    public CanonicalizationMethodType createCanonicalizationMethodType() {
        return new CanonicalizationMethodType();
    }
    
    public SignatureMethodType createSignatureMethodType() {
        return new SignatureMethodType();
    }
    
    public ReferenceType createReferenceType() {
        return new ReferenceType();
    }
    
    public TransformsType createTransformsType() {
        return new TransformsType();
    }
    
    public TransformType createTransformType() {
        return new TransformType();
    }
    
    public DigestMethodType createDigestMethodType() {
        return new DigestMethodType();
    }
    
    public KeyInfoType createKeyInfoType() {
        return new KeyInfoType();
    }
    
    public KeyValueType createKeyValueType() {
        return new KeyValueType();
    }
    
    public RetrievalMethodType createRetrievalMethodType() {
        return new RetrievalMethodType();
    }
    
    public X509DataType createX509DataType() {
        return new X509DataType();
    }
    
    public PGPDataType createPGPDataType() {
        return new PGPDataType();
    }
    
    public SPKIDataType createSPKIDataType() {
        return new SPKIDataType();
    }
    
    public ObjectType createObjectType() {
        return new ObjectType();
    }
    
    public ManifestType createManifestType() {
        return new ManifestType();
    }
    
    public SignaturePropertiesType createSignaturePropertiesType() {
        return new SignaturePropertiesType();
    }
    
    public SignaturePropertyType createSignaturePropertyType() {
        return new SignaturePropertyType();
    }
    
    public DSAKeyValueType createDSAKeyValueType() {
        return new DSAKeyValueType();
    }
    
    public RSAKeyValueType createRSAKeyValueType() {
        return new RSAKeyValueType();
    }
    
    public X509IssuerSerialType createX509IssuerSerialType() {
        return new X509IssuerSerialType();
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "Signature")
    public JAXBElement<SignatureType> createSignature(final SignatureType value) {
        return (JAXBElement<SignatureType>)new JAXBElement(ObjectFactory._Signature_QNAME, (Class)SignatureType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "SignatureValue")
    public JAXBElement<SignatureValueType> createSignatureValue(final SignatureValueType value) {
        return (JAXBElement<SignatureValueType>)new JAXBElement(ObjectFactory._SignatureValue_QNAME, (Class)SignatureValueType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "SignedInfo")
    public JAXBElement<SignedInfoType> createSignedInfo(final SignedInfoType value) {
        return (JAXBElement<SignedInfoType>)new JAXBElement(ObjectFactory._SignedInfo_QNAME, (Class)SignedInfoType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "CanonicalizationMethod")
    public JAXBElement<CanonicalizationMethodType> createCanonicalizationMethod(final CanonicalizationMethodType value) {
        return (JAXBElement<CanonicalizationMethodType>)new JAXBElement(ObjectFactory._CanonicalizationMethod_QNAME, (Class)CanonicalizationMethodType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "SignatureMethod")
    public JAXBElement<SignatureMethodType> createSignatureMethod(final SignatureMethodType value) {
        return (JAXBElement<SignatureMethodType>)new JAXBElement(ObjectFactory._SignatureMethod_QNAME, (Class)SignatureMethodType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "Reference")
    public JAXBElement<ReferenceType> createReference(final ReferenceType value) {
        return (JAXBElement<ReferenceType>)new JAXBElement(ObjectFactory._Reference_QNAME, (Class)ReferenceType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "Transforms")
    public JAXBElement<TransformsType> createTransforms(final TransformsType value) {
        return (JAXBElement<TransformsType>)new JAXBElement(ObjectFactory._Transforms_QNAME, (Class)TransformsType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "Transform")
    public JAXBElement<TransformType> createTransform(final TransformType value) {
        return (JAXBElement<TransformType>)new JAXBElement(ObjectFactory._Transform_QNAME, (Class)TransformType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "DigestMethod")
    public JAXBElement<DigestMethodType> createDigestMethod(final DigestMethodType value) {
        return (JAXBElement<DigestMethodType>)new JAXBElement(ObjectFactory._DigestMethod_QNAME, (Class)DigestMethodType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "DigestValue")
    public JAXBElement<byte[]> createDigestValue(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._DigestValue_QNAME, (Class)byte[].class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "KeyInfo")
    public JAXBElement<KeyInfoType> createKeyInfo(final KeyInfoType value) {
        return (JAXBElement<KeyInfoType>)new JAXBElement(ObjectFactory._KeyInfo_QNAME, (Class)KeyInfoType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "KeyName")
    public JAXBElement<String> createKeyName(final String value) {
        return (JAXBElement<String>)new JAXBElement(ObjectFactory._KeyName_QNAME, (Class)String.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "MgmtData")
    public JAXBElement<String> createMgmtData(final String value) {
        return (JAXBElement<String>)new JAXBElement(ObjectFactory._MgmtData_QNAME, (Class)String.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "KeyValue")
    public JAXBElement<KeyValueType> createKeyValue(final KeyValueType value) {
        return (JAXBElement<KeyValueType>)new JAXBElement(ObjectFactory._KeyValue_QNAME, (Class)KeyValueType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "RetrievalMethod")
    public JAXBElement<RetrievalMethodType> createRetrievalMethod(final RetrievalMethodType value) {
        return (JAXBElement<RetrievalMethodType>)new JAXBElement(ObjectFactory._RetrievalMethod_QNAME, (Class)RetrievalMethodType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "X509Data")
    public JAXBElement<X509DataType> createX509Data(final X509DataType value) {
        return (JAXBElement<X509DataType>)new JAXBElement(ObjectFactory._X509Data_QNAME, (Class)X509DataType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "PGPData")
    public JAXBElement<PGPDataType> createPGPData(final PGPDataType value) {
        return (JAXBElement<PGPDataType>)new JAXBElement(ObjectFactory._PGPData_QNAME, (Class)PGPDataType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "SPKIData")
    public JAXBElement<SPKIDataType> createSPKIData(final SPKIDataType value) {
        return (JAXBElement<SPKIDataType>)new JAXBElement(ObjectFactory._SPKIData_QNAME, (Class)SPKIDataType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "Object")
    public JAXBElement<ObjectType> createObject(final ObjectType value) {
        return (JAXBElement<ObjectType>)new JAXBElement(ObjectFactory._Object_QNAME, (Class)ObjectType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "Manifest")
    public JAXBElement<ManifestType> createManifest(final ManifestType value) {
        return (JAXBElement<ManifestType>)new JAXBElement(ObjectFactory._Manifest_QNAME, (Class)ManifestType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "SignatureProperties")
    public JAXBElement<SignaturePropertiesType> createSignatureProperties(final SignaturePropertiesType value) {
        return (JAXBElement<SignaturePropertiesType>)new JAXBElement(ObjectFactory._SignatureProperties_QNAME, (Class)SignaturePropertiesType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "SignatureProperty")
    public JAXBElement<SignaturePropertyType> createSignatureProperty(final SignaturePropertyType value) {
        return (JAXBElement<SignaturePropertyType>)new JAXBElement(ObjectFactory._SignatureProperty_QNAME, (Class)SignaturePropertyType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "DSAKeyValue")
    public JAXBElement<DSAKeyValueType> createDSAKeyValue(final DSAKeyValueType value) {
        return (JAXBElement<DSAKeyValueType>)new JAXBElement(ObjectFactory._DSAKeyValue_QNAME, (Class)DSAKeyValueType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "RSAKeyValue")
    public JAXBElement<RSAKeyValueType> createRSAKeyValue(final RSAKeyValueType value) {
        return (JAXBElement<RSAKeyValueType>)new JAXBElement(ObjectFactory._RSAKeyValue_QNAME, (Class)RSAKeyValueType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "SPKISexp", scope = SPKIDataType.class)
    public JAXBElement<byte[]> createSPKIDataTypeSPKISexp(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._SPKIDataTypeSPKISexp_QNAME, (Class)byte[].class, (Class)SPKIDataType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "PGPKeyID", scope = PGPDataType.class)
    public JAXBElement<byte[]> createPGPDataTypePGPKeyID(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._PGPDataTypePGPKeyID_QNAME, (Class)byte[].class, (Class)PGPDataType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "PGPKeyPacket", scope = PGPDataType.class)
    public JAXBElement<byte[]> createPGPDataTypePGPKeyPacket(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._PGPDataTypePGPKeyPacket_QNAME, (Class)byte[].class, (Class)PGPDataType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "X509IssuerSerial", scope = X509DataType.class)
    public JAXBElement<X509IssuerSerialType> createX509DataTypeX509IssuerSerial(final X509IssuerSerialType value) {
        return (JAXBElement<X509IssuerSerialType>)new JAXBElement(ObjectFactory._X509DataTypeX509IssuerSerial_QNAME, (Class)X509IssuerSerialType.class, (Class)X509DataType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "X509SKI", scope = X509DataType.class)
    public JAXBElement<byte[]> createX509DataTypeX509SKI(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._X509DataTypeX509SKI_QNAME, (Class)byte[].class, (Class)X509DataType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "X509SubjectName", scope = X509DataType.class)
    public JAXBElement<String> createX509DataTypeX509SubjectName(final String value) {
        return (JAXBElement<String>)new JAXBElement(ObjectFactory._X509DataTypeX509SubjectName_QNAME, (Class)String.class, (Class)X509DataType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "X509Certificate", scope = X509DataType.class)
    public JAXBElement<byte[]> createX509DataTypeX509Certificate(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._X509DataTypeX509Certificate_QNAME, (Class)byte[].class, (Class)X509DataType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "X509CRL", scope = X509DataType.class)
    public JAXBElement<byte[]> createX509DataTypeX509CRL(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._X509DataTypeX509CRL_QNAME, (Class)byte[].class, (Class)X509DataType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "XPath", scope = TransformType.class)
    public JAXBElement<String> createTransformTypeXPath(final String value) {
        return (JAXBElement<String>)new JAXBElement(ObjectFactory._TransformTypeXPath_QNAME, (Class)String.class, (Class)TransformType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2000/09/xmldsig#", name = "HMACOutputLength", scope = SignatureMethodType.class)
    public JAXBElement<BigInteger> createSignatureMethodTypeHMACOutputLength(final BigInteger value) {
        return (JAXBElement<BigInteger>)new JAXBElement(ObjectFactory._SignatureMethodTypeHMACOutputLength_QNAME, (Class)BigInteger.class, (Class)SignatureMethodType.class, (Object)value);
    }
    
    static {
        _Signature_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "Signature");
        _SignatureValue_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "SignatureValue");
        _SignedInfo_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "SignedInfo");
        _CanonicalizationMethod_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "CanonicalizationMethod");
        _SignatureMethod_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "SignatureMethod");
        _Reference_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "Reference");
        _Transforms_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "Transforms");
        _Transform_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "Transform");
        _DigestMethod_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "DigestMethod");
        _DigestValue_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "DigestValue");
        _KeyInfo_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfo");
        _KeyName_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "KeyName");
        _MgmtData_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "MgmtData");
        _KeyValue_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "KeyValue");
        _RetrievalMethod_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "RetrievalMethod");
        _X509Data_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "X509Data");
        _PGPData_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "PGPData");
        _SPKIData_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "SPKIData");
        _Object_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "Object");
        _Manifest_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "Manifest");
        _SignatureProperties_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "SignatureProperties");
        _SignatureProperty_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "SignatureProperty");
        _DSAKeyValue_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "DSAKeyValue");
        _RSAKeyValue_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "RSAKeyValue");
        _SPKIDataTypeSPKISexp_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "SPKISexp");
        _PGPDataTypePGPKeyID_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "PGPKeyID");
        _PGPDataTypePGPKeyPacket_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "PGPKeyPacket");
        _X509DataTypeX509IssuerSerial_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "X509IssuerSerial");
        _X509DataTypeX509SKI_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "X509SKI");
        _X509DataTypeX509SubjectName_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "X509SubjectName");
        _X509DataTypeX509Certificate_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "X509Certificate");
        _X509DataTypeX509CRL_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "X509CRL");
        _TransformTypeXPath_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "XPath");
        _SignatureMethodTypeHMACOutputLength_QNAME = new QName("http://www.w3.org/2000/09/xmldsig#", "HMACOutputLength");
    }
}
