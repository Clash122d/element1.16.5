// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax;

import java.io.IOException;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd.XsdDescriptor;
import javax.xml.stream.XMLStreamException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd.ConfigXsdSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd.MappingXsdSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceStreamLocator;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import javax.xml.stream.XMLResolver;

public class LocalXmlResourceResolver implements XMLResolver
{
    private static final Logger log;
    public static final String CLASSPATH_EXTENSION_URL_BASE = "classpath://";
    private final ResourceStreamLocator resourceStreamLocator;
    public static final DtdDescriptor MAPPING_DTD;
    public static final DtdDescriptor ALTERNATE_MAPPING_DTD;
    public static final DtdDescriptor LEGACY_MAPPING_DTD;
    public static final DtdDescriptor CFG_DTD;
    public static final DtdDescriptor ALTERNATE_CFG_DTD;
    public static final DtdDescriptor LEGACY_CFG_DTD;
    
    public LocalXmlResourceResolver(final ResourceStreamLocator resourceStreamLocator) {
        this.resourceStreamLocator = resourceStreamLocator;
    }
    
    @Override
    public Object resolveEntity(final String publicID, final String systemID, final String baseURI, final String namespace) throws XMLStreamException {
        LocalXmlResourceResolver.log.tracef("In resolveEntity(%s, %s, %s, %s)", publicID, systemID, baseURI, namespace);
        if (namespace != null) {
            LocalXmlResourceResolver.log.debugf("Interpreting namespace : %s", namespace);
            if (MappingXsdSupport._310.getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(MappingXsdSupport._310);
            }
            if (MappingXsdSupport.jpa10.getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(MappingXsdSupport.jpa10);
            }
            if (MappingXsdSupport.jpa21.getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(MappingXsdSupport.jpa21);
            }
            if (MappingXsdSupport.jpa30.getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(MappingXsdSupport.jpa30);
            }
            if (MappingXsdSupport.jpa31.getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(MappingXsdSupport.jpa31);
            }
            if (ConfigXsdSupport.getJPA10().getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(ConfigXsdSupport.getJPA10());
            }
            if (ConfigXsdSupport.getJPA21().getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(ConfigXsdSupport.getJPA21());
            }
            if (ConfigXsdSupport.getJPA30().getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(ConfigXsdSupport.getJPA30());
            }
            if (ConfigXsdSupport.getJPA31().getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(ConfigXsdSupport.getJPA31());
            }
            if (MappingXsdSupport.hibernateMappingXml.getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(MappingXsdSupport.hibernateMappingXml);
            }
            if (MappingXsdSupport.hbmXml.getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(MappingXsdSupport.hbmXml);
            }
            if (ConfigXsdSupport.cfgXsd().getNamespaceUri().matches(namespace)) {
                return this.openUrlStream(ConfigXsdSupport.cfgXsd());
            }
        }
        if (publicID != null || systemID != null) {
            LocalXmlResourceResolver.log.debugf("Checking public/system identifiers `%s`/`%s` as DTD references", publicID, systemID);
            if (LocalXmlResourceResolver.MAPPING_DTD.matches(publicID, systemID)) {
                return this.openUrlStream(LocalXmlResourceResolver.MAPPING_DTD.localSchemaUrl);
            }
            if (LocalXmlResourceResolver.ALTERNATE_MAPPING_DTD.matches(publicID, systemID)) {
                return this.openUrlStream(LocalXmlResourceResolver.ALTERNATE_MAPPING_DTD.localSchemaUrl);
            }
            if (LocalXmlResourceResolver.LEGACY_MAPPING_DTD.matches(publicID, systemID)) {
                DeprecationLogger.DEPRECATION_LOGGER.recognizedObsoleteHibernateNamespace(LocalXmlResourceResolver.LEGACY_MAPPING_DTD.getIdentifierBase(), LocalXmlResourceResolver.MAPPING_DTD.getIdentifierBase());
                return this.openUrlStream(LocalXmlResourceResolver.MAPPING_DTD.localSchemaUrl);
            }
            if (LocalXmlResourceResolver.CFG_DTD.matches(publicID, systemID)) {
                return this.openUrlStream(LocalXmlResourceResolver.CFG_DTD.localSchemaUrl);
            }
            if (LocalXmlResourceResolver.ALTERNATE_CFG_DTD.matches(publicID, systemID)) {
                return this.openUrlStream(LocalXmlResourceResolver.ALTERNATE_CFG_DTD.localSchemaUrl);
            }
            if (LocalXmlResourceResolver.LEGACY_CFG_DTD.matches(publicID, systemID)) {
                DeprecationLogger.DEPRECATION_LOGGER.recognizedObsoleteHibernateNamespace(LocalXmlResourceResolver.LEGACY_CFG_DTD.getIdentifierBase(), LocalXmlResourceResolver.CFG_DTD.getIdentifierBase());
                return this.openUrlStream(LocalXmlResourceResolver.CFG_DTD.localSchemaUrl);
            }
        }
        if (systemID != null && systemID.startsWith("classpath://")) {
            LocalXmlResourceResolver.log.debugf("Recognized `classpath:` identifier; attempting to resolve on classpath [%s]", systemID);
            final String path = systemID.substring("classpath://".length());
            final InputStream stream = this.resolveInLocalNamespace(path);
            if (stream == null) {
                LocalXmlResourceResolver.log.debugf("Unable to resolve [%s] on classpath", systemID);
            }
            else {
                LocalXmlResourceResolver.log.debugf("Resolved [%s] on classpath", systemID);
            }
            return stream;
        }
        return null;
    }
    
    private InputStream openUrlStream(final XsdDescriptor xsdDescriptor) {
        return this.openUrlStream(LocalSchemaLocator.resolveLocalSchemaUrl(xsdDescriptor.getLocalResourceName()));
    }
    
    private InputStream openUrlStream(final URL url) {
        try {
            return url.openStream();
        }
        catch (final IOException e) {
            throw new XmlInfrastructureException("Could not open url stream : " + url.toExternalForm(), (Throwable)e);
        }
    }
    
    private InputStream resolveInLocalNamespace(final String path) {
        try {
            return this.resourceStreamLocator.locateResourceStream(path);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    static {
        log = Logger.getLogger(LocalXmlResourceResolver.class);
        MAPPING_DTD = new DtdDescriptor("www.hibernate.org/dtd/hibernate-mapping", "ru/elementcraft/commons/__libraries__/org/hibernate/hibernate-mapping-3.0.dtd");
        ALTERNATE_MAPPING_DTD = new DtdDescriptor("hibernate.org/dtd/hibernate-mapping", "ru/elementcraft/commons/__libraries__/org/hibernate/hibernate-mapping-3.0.dtd");
        LEGACY_MAPPING_DTD = new DtdDescriptor("hibernate.sourceforge.net/hibernate-mapping", "ru/elementcraft/commons/__libraries__/org/hibernate/hibernate-mapping-3.0.dtd");
        CFG_DTD = new DtdDescriptor("www.hibernate.org/dtd/hibernate-configuration", "ru/elementcraft/commons/__libraries__/org/hibernate/hibernate-configuration-3.0.dtd");
        ALTERNATE_CFG_DTD = new DtdDescriptor("hibernate.org/dtd/hibernate-configuration", "ru/elementcraft/commons/__libraries__/org/hibernate/hibernate-configuration-3.0.dtd");
        LEGACY_CFG_DTD = new DtdDescriptor("hibernate.sourceforge.net/hibernate-configuration", "ru/elementcraft/commons/__libraries__/org/hibernate/hibernate-configuration-3.0.dtd");
    }
    
    public static class DtdDescriptor
    {
        private final String httpBase;
        private final String httpsBase;
        private final URL localSchemaUrl;
        
        public DtdDescriptor(final String identifierBase, final String resourceName) {
            this.httpBase = "http://" + identifierBase;
            this.httpsBase = "https://" + identifierBase;
            this.localSchemaUrl = LocalSchemaLocator.resolveLocalSchemaUrl(resourceName);
        }
        
        public String getIdentifierBase() {
            return this.httpBase;
        }
        
        public boolean matches(final String publicId, final String systemId) {
            return (publicId != null && (publicId.startsWith(this.httpBase) || publicId.startsWith(this.httpsBase))) || (systemId != null && (systemId.startsWith(this.httpBase) || systemId.startsWith(this.httpsBase)));
        }
        
        public URL getMappedLocalUrl() {
            return this.localSchemaUrl;
        }
    }
}
