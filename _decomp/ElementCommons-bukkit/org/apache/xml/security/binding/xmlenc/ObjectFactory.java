// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmlenc;

import org.apache.xml.security.binding.xmldsig.KeyInfoType;
import java.math.BigInteger;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    private static final QName _CipherData_QNAME;
    private static final QName _CipherValue_QNAME;
    private static final QName _CipherReference_QNAME;
    private static final QName _EncryptedData_QNAME;
    private static final QName _EncryptedKey_QNAME;
    private static final QName _AgreementMethod_QNAME;
    private static final QName _EncryptionProperties_QNAME;
    private static final QName _EncryptionProperty_QNAME;
    private static final QName _ReferenceListDataReference_QNAME;
    private static final QName _ReferenceListKeyReference_QNAME;
    private static final QName _EncryptionMethodTypeKeySize_QNAME;
    private static final QName _EncryptionMethodTypeOAEPparams_QNAME;
    private static final QName _AgreementMethodTypeKANonce_QNAME;
    private static final QName _AgreementMethodTypeOriginatorKeyInfo_QNAME;
    private static final QName _AgreementMethodTypeRecipientKeyInfo_QNAME;
    
    public CipherDataType createCipherDataType() {
        return new CipherDataType();
    }
    
    public CipherValueType createCipherValueType() {
        return new CipherValueType();
    }
    
    public CipherReferenceType createCipherReferenceType() {
        return new CipherReferenceType();
    }
    
    public EncryptedDataType createEncryptedDataType() {
        return new EncryptedDataType();
    }
    
    public EncryptedKeyType createEncryptedKeyType() {
        return new EncryptedKeyType();
    }
    
    public AgreementMethodType createAgreementMethodType() {
        return new AgreementMethodType();
    }
    
    public ReferenceList createReferenceList() {
        return new ReferenceList();
    }
    
    public ReferenceType createReferenceType() {
        return new ReferenceType();
    }
    
    public EncryptionPropertiesType createEncryptionPropertiesType() {
        return new EncryptionPropertiesType();
    }
    
    public EncryptionPropertyType createEncryptionPropertyType() {
        return new EncryptionPropertyType();
    }
    
    public EncryptionMethodType createEncryptionMethodType() {
        return new EncryptionMethodType();
    }
    
    public TransformsType createTransformsType() {
        return new TransformsType();
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "CipherData")
    public JAXBElement<CipherDataType> createCipherData(final CipherDataType value) {
        return (JAXBElement<CipherDataType>)new JAXBElement(ObjectFactory._CipherData_QNAME, (Class)CipherDataType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "CipherValue")
    public JAXBElement<CipherValueType> createCipherValue(final CipherValueType value) {
        return (JAXBElement<CipherValueType>)new JAXBElement(ObjectFactory._CipherValue_QNAME, (Class)CipherValueType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "CipherReference")
    public JAXBElement<CipherReferenceType> createCipherReference(final CipherReferenceType value) {
        return (JAXBElement<CipherReferenceType>)new JAXBElement(ObjectFactory._CipherReference_QNAME, (Class)CipherReferenceType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "EncryptedData")
    public JAXBElement<EncryptedDataType> createEncryptedData(final EncryptedDataType value) {
        return (JAXBElement<EncryptedDataType>)new JAXBElement(ObjectFactory._EncryptedData_QNAME, (Class)EncryptedDataType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "EncryptedKey")
    public JAXBElement<EncryptedKeyType> createEncryptedKey(final EncryptedKeyType value) {
        return (JAXBElement<EncryptedKeyType>)new JAXBElement(ObjectFactory._EncryptedKey_QNAME, (Class)EncryptedKeyType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "AgreementMethod")
    public JAXBElement<AgreementMethodType> createAgreementMethod(final AgreementMethodType value) {
        return (JAXBElement<AgreementMethodType>)new JAXBElement(ObjectFactory._AgreementMethod_QNAME, (Class)AgreementMethodType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "EncryptionProperties")
    public JAXBElement<EncryptionPropertiesType> createEncryptionProperties(final EncryptionPropertiesType value) {
        return (JAXBElement<EncryptionPropertiesType>)new JAXBElement(ObjectFactory._EncryptionProperties_QNAME, (Class)EncryptionPropertiesType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "EncryptionProperty")
    public JAXBElement<EncryptionPropertyType> createEncryptionProperty(final EncryptionPropertyType value) {
        return (JAXBElement<EncryptionPropertyType>)new JAXBElement(ObjectFactory._EncryptionProperty_QNAME, (Class)EncryptionPropertyType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "DataReference", scope = ReferenceList.class)
    public JAXBElement<ReferenceType> createReferenceListDataReference(final ReferenceType value) {
        return (JAXBElement<ReferenceType>)new JAXBElement(ObjectFactory._ReferenceListDataReference_QNAME, (Class)ReferenceType.class, (Class)ReferenceList.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "KeyReference", scope = ReferenceList.class)
    public JAXBElement<ReferenceType> createReferenceListKeyReference(final ReferenceType value) {
        return (JAXBElement<ReferenceType>)new JAXBElement(ObjectFactory._ReferenceListKeyReference_QNAME, (Class)ReferenceType.class, (Class)ReferenceList.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "KeySize", scope = EncryptionMethodType.class)
    public JAXBElement<BigInteger> createEncryptionMethodTypeKeySize(final BigInteger value) {
        return (JAXBElement<BigInteger>)new JAXBElement(ObjectFactory._EncryptionMethodTypeKeySize_QNAME, (Class)BigInteger.class, (Class)EncryptionMethodType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "OAEPparams", scope = EncryptionMethodType.class)
    public JAXBElement<byte[]> createEncryptionMethodTypeOAEPparams(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._EncryptionMethodTypeOAEPparams_QNAME, (Class)byte[].class, (Class)EncryptionMethodType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "KA-Nonce", scope = AgreementMethodType.class)
    public JAXBElement<byte[]> createAgreementMethodTypeKANonce(final byte[] value) {
        return (JAXBElement<byte[]>)new JAXBElement(ObjectFactory._AgreementMethodTypeKANonce_QNAME, (Class)byte[].class, (Class)AgreementMethodType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "OriginatorKeyInfo", scope = AgreementMethodType.class)
    public JAXBElement<KeyInfoType> createAgreementMethodTypeOriginatorKeyInfo(final KeyInfoType value) {
        return (JAXBElement<KeyInfoType>)new JAXBElement(ObjectFactory._AgreementMethodTypeOriginatorKeyInfo_QNAME, (Class)KeyInfoType.class, (Class)AgreementMethodType.class, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2001/04/xmlenc#", name = "RecipientKeyInfo", scope = AgreementMethodType.class)
    public JAXBElement<KeyInfoType> createAgreementMethodTypeRecipientKeyInfo(final KeyInfoType value) {
        return (JAXBElement<KeyInfoType>)new JAXBElement(ObjectFactory._AgreementMethodTypeRecipientKeyInfo_QNAME, (Class)KeyInfoType.class, (Class)AgreementMethodType.class, (Object)value);
    }
    
    static {
        _CipherData_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "CipherData");
        _CipherValue_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "CipherValue");
        _CipherReference_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "CipherReference");
        _EncryptedData_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "EncryptedData");
        _EncryptedKey_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "EncryptedKey");
        _AgreementMethod_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "AgreementMethod");
        _EncryptionProperties_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "EncryptionProperties");
        _EncryptionProperty_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "EncryptionProperty");
        _ReferenceListDataReference_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "DataReference");
        _ReferenceListKeyReference_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "KeyReference");
        _EncryptionMethodTypeKeySize_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "KeySize");
        _EncryptionMethodTypeOAEPparams_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "OAEPparams");
        _AgreementMethodTypeKANonce_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "KA-Nonce");
        _AgreementMethodTypeOriginatorKeyInfo_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "OriginatorKeyInfo");
        _AgreementMethodTypeRecipientKeyInfo_QNAME = new QName("http://www.w3.org/2001/04/xmlenc#", "RecipientKeyInfo");
    }
}
