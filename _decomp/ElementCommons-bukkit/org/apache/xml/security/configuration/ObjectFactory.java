// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.configuration;

import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    private static final QName _Configuration_QNAME;
    
    public ConfigurationType createConfigurationType() {
        return new ConfigurationType();
    }
    
    public AlgorithmType createAlgorithmType() {
        return new AlgorithmType();
    }
    
    public TransformAlgorithmType createTransformAlgorithmType() {
        return new TransformAlgorithmType();
    }
    
    public ResolverType createResolverType() {
        return new ResolverType();
    }
    
    public PropertyType createPropertyType() {
        return new PropertyType();
    }
    
    public TransformAlgorithmsType createTransformAlgorithmsType() {
        return new TransformAlgorithmsType();
    }
    
    public HandlerType createHandlerType() {
        return new HandlerType();
    }
    
    public SecurityHeaderHandlersType createSecurityHeaderHandlersType() {
        return new SecurityHeaderHandlersType();
    }
    
    public PropertiesType createPropertiesType() {
        return new PropertiesType();
    }
    
    public JCEAlgorithmMappingsType createJCEAlgorithmMappingsType() {
        return new JCEAlgorithmMappingsType();
    }
    
    public ResourceResolversType createResourceResolversType() {
        return new ResourceResolversType();
    }
    
    @XmlElementDecl(namespace = "http://www.xmlsecurity.org/NS/configuration", name = "Configuration")
    public JAXBElement<ConfigurationType> createConfiguration(final ConfigurationType value) {
        return (JAXBElement<ConfigurationType>)new JAXBElement(ObjectFactory._Configuration_QNAME, (Class)ConfigurationType.class, (Class)null, (Object)value);
    }
    
    static {
        _Configuration_QNAME = new QName("http://www.xmlsecurity.org/NS/configuration", "Configuration");
    }
}
