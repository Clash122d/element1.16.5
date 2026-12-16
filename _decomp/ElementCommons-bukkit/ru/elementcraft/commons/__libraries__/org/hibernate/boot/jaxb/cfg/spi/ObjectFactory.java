// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory
{
    public JaxbCfgHibernateConfiguration createJaxbCfgHibernateConfiguration() {
        return new JaxbCfgHibernateConfiguration();
    }
    
    public JaxbCfgHibernateConfiguration.JaxbCfgSecurity createJaxbCfgHibernateConfigurationJaxbCfgSecurity() {
        return new JaxbCfgHibernateConfiguration.JaxbCfgSecurity();
    }
    
    public JaxbCfgHibernateConfiguration.JaxbCfgSessionFactory createJaxbCfgHibernateConfigurationJaxbCfgSessionFactory() {
        return new JaxbCfgHibernateConfiguration.JaxbCfgSessionFactory();
    }
    
    public JaxbCfgConfigPropertyType createJaxbCfgConfigPropertyType() {
        return new JaxbCfgConfigPropertyType();
    }
    
    public JaxbCfgMappingReferenceType createJaxbCfgMappingReferenceType() {
        return new JaxbCfgMappingReferenceType();
    }
    
    public JaxbCfgEntityCacheType createJaxbCfgEntityCacheType() {
        return new JaxbCfgEntityCacheType();
    }
    
    public JaxbCfgCollectionCacheType createJaxbCfgCollectionCacheType() {
        return new JaxbCfgCollectionCacheType();
    }
    
    public JaxbCfgEventListenerGroupType createJaxbCfgEventListenerGroupType() {
        return new JaxbCfgEventListenerGroupType();
    }
    
    public JaxbCfgEventListenerType createJaxbCfgEventListenerType() {
        return new JaxbCfgEventListenerType();
    }
    
    public JaxbCfgHibernateConfiguration.JaxbCfgSecurity.JaxbCfgGrant createJaxbCfgHibernateConfigurationJaxbCfgSecurityJaxbCfgGrant() {
        return new JaxbCfgHibernateConfiguration.JaxbCfgSecurity.JaxbCfgGrant();
    }
}
