// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.binding.xmlenc11;

import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    private static final QName _ConcatKDFParams_QNAME;
    private static final QName _DerivedKey_QNAME;
    private static final QName _KeyDerivationMethod_QNAME;
    private static final QName _PBKDF2Params_QNAME;
    private static final QName _MGF_QNAME;
    
    public PBKDF2ParameterType createPBKDF2ParameterType() {
        return new PBKDF2ParameterType();
    }
    
    public ConcatKDFParamsType createConcatKDFParamsType() {
        return new ConcatKDFParamsType();
    }
    
    public DerivedKeyType createDerivedKeyType() {
        return new DerivedKeyType();
    }
    
    public KeyDerivationMethodType createKeyDerivationMethodType() {
        return new KeyDerivationMethodType();
    }
    
    public MGFType createMGFType() {
        return new MGFType();
    }
    
    public AlgorithmIdentifierType createAlgorithmIdentifierType() {
        return new AlgorithmIdentifierType();
    }
    
    public PRFAlgorithmIdentifierType createPRFAlgorithmIdentifierType() {
        return new PRFAlgorithmIdentifierType();
    }
    
    public PBKDF2ParameterType.Salt createPBKDF2ParameterTypeSalt() {
        return new PBKDF2ParameterType.Salt();
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmlenc11#", name = "ConcatKDFParams")
    public JAXBElement<ConcatKDFParamsType> createConcatKDFParams(final ConcatKDFParamsType value) {
        return (JAXBElement<ConcatKDFParamsType>)new JAXBElement(ObjectFactory._ConcatKDFParams_QNAME, (Class)ConcatKDFParamsType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmlenc11#", name = "DerivedKey")
    public JAXBElement<DerivedKeyType> createDerivedKey(final DerivedKeyType value) {
        return (JAXBElement<DerivedKeyType>)new JAXBElement(ObjectFactory._DerivedKey_QNAME, (Class)DerivedKeyType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmlenc11#", name = "KeyDerivationMethod")
    public JAXBElement<KeyDerivationMethodType> createKeyDerivationMethod(final KeyDerivationMethodType value) {
        return (JAXBElement<KeyDerivationMethodType>)new JAXBElement(ObjectFactory._KeyDerivationMethod_QNAME, (Class)KeyDerivationMethodType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmlenc11#", name = "PBKDF2-params")
    public JAXBElement<PBKDF2ParameterType> createPBKDF2Params(final PBKDF2ParameterType value) {
        return (JAXBElement<PBKDF2ParameterType>)new JAXBElement(ObjectFactory._PBKDF2Params_QNAME, (Class)PBKDF2ParameterType.class, (Class)null, (Object)value);
    }
    
    @XmlElementDecl(namespace = "http://www.w3.org/2009/xmlenc11#", name = "MGF")
    public JAXBElement<MGFType> createMGF(final MGFType value) {
        return (JAXBElement<MGFType>)new JAXBElement(ObjectFactory._MGF_QNAME, (Class)MGFType.class, (Class)null, (Object)value);
    }
    
    static {
        _ConcatKDFParams_QNAME = new QName("http://www.w3.org/2009/xmlenc11#", "ConcatKDFParams");
        _DerivedKey_QNAME = new QName("http://www.w3.org/2009/xmlenc11#", "DerivedKey");
        _KeyDerivationMethod_QNAME = new QName("http://www.w3.org/2009/xmlenc11#", "KeyDerivationMethod");
        _PBKDF2Params_QNAME = new QName("http://www.w3.org/2009/xmlenc11#", "PBKDF2-params");
        _MGF_QNAME = new QName("http://www.w3.org/2009/xmlenc11#", "MGF");
    }
}
