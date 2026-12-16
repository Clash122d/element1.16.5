// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.config;

import org.apache.xml.security.exceptions.XMLSecurityException;
import java.net.URL;
import javax.xml.parsers.SAXParser;
import javax.xml.bind.UnmarshallerHandler;
import javax.xml.validation.Schema;
import javax.xml.bind.Unmarshaller;
import org.apache.xml.security.configuration.ConfigurationType;
import javax.xml.bind.JAXBElement;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.ContentHandler;
import org.apache.xml.security.stax.ext.XMLSecurityConfigurationException;
import org.apache.xml.security.utils.I18n;
import javax.xml.parsers.SAXParserFactory;
import org.apache.xml.security.utils.ClassLoaderUtils;
import javax.xml.validation.SchemaFactory;
import javax.xml.bind.JAXBContext;
import org.apache.xml.security.configuration.ObjectFactory;
import java.net.URI;

public class Init
{
    private static URI initialized;
    
    public static synchronized void init(URI uri, final Class<?> callingClass) throws XMLSecurityException {
        if (Init.initialized != null) {
            if (uri == null || uri.equals(Init.initialized)) {
                return;
            }
        }
        try {
            final JAXBContext jaxbContext = JAXBContext.newInstance(new Class[] { ObjectFactory.class });
            final Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            final SchemaFactory schemaFactory = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
            schemaFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
            final Schema schema = schemaFactory.newSchema(ClassLoaderUtils.getResource("schemas/security-config.xsd", Init.class));
            unmarshaller.setSchema(schema);
            final UnmarshallerHandler unmarshallerHandler = unmarshaller.getUnmarshallerHandler();
            final SAXParserFactory saxParserFactory = SAXParserFactory.newInstance();
            saxParserFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
            saxParserFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            saxParserFactory.setXIncludeAware(false);
            saxParserFactory.setNamespaceAware(true);
            final SAXParser saxParser = saxParserFactory.newSAXParser();
            if (uri == null) {
                final URL resource = ClassLoaderUtils.getResource("security-config.xml", Init.class);
                if (resource == null) {
                    I18n.init("en", "US");
                    throw new XMLSecurityConfigurationException("empty", new Object[] { "security-config.xml not found in classpath" });
                }
                uri = resource.toURI();
            }
            saxParser.parse(uri.toURL().toExternalForm(), new XIncludeHandler((ContentHandler)unmarshallerHandler));
            final JAXBElement<ConfigurationType> configurationTypeJAXBElement = (JAXBElement<ConfigurationType>)unmarshallerHandler.getResult();
            ConfigurationProperties.init(((ConfigurationType)configurationTypeJAXBElement.getValue()).getProperties(), callingClass);
            SecurityHeaderHandlerMapper.init(((ConfigurationType)configurationTypeJAXBElement.getValue()).getSecurityHeaderHandlers(), callingClass);
            JCEAlgorithmMapper.init(((ConfigurationType)configurationTypeJAXBElement.getValue()).getJCEAlgorithmMappings());
            TransformerAlgorithmMapper.init(((ConfigurationType)configurationTypeJAXBElement.getValue()).getTransformAlgorithms(), callingClass);
            ResourceResolverMapper.init(((ConfigurationType)configurationTypeJAXBElement.getValue()).getResourceResolvers(), callingClass);
            I18n.init(ConfigurationProperties.getProperty("DefaultLanguageCode"), ConfigurationProperties.getProperty("DefaultCountryCode"));
        }
        catch (final Exception e) {
            I18n.init("en", "US");
            throw new XMLSecurityConfigurationException(e);
        }
        Init.initialized = uri;
    }
}
