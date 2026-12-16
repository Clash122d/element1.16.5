// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElements;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlRootElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "sessionFactory", "security" })
@XmlRootElement(name = "hibernate-configuration", namespace = "http://www.hibernate.org/xsd/orm/cfg")
public class JaxbCfgHibernateConfiguration
{
    @XmlElement(name = "session-factory", namespace = "http://www.hibernate.org/xsd/orm/cfg", required = true)
    protected JaxbCfgSessionFactory sessionFactory;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/cfg")
    protected JaxbCfgSecurity security;
    
    public JaxbCfgSessionFactory getSessionFactory() {
        return this.sessionFactory;
    }
    
    public void setSessionFactory(final JaxbCfgSessionFactory value) {
        this.sessionFactory = value;
    }
    
    public JaxbCfgSecurity getSecurity() {
        return this.security;
    }
    
    public void setSecurity(final JaxbCfgSecurity value) {
        this.security = value;
    }
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = { "grant" })
    public static class JaxbCfgSecurity
    {
        @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/cfg")
        protected List<JaxbCfgGrant> grant;
        @XmlAttribute(name = "context", required = true)
        protected String context;
        
        public List<JaxbCfgGrant> getGrant() {
            if (this.grant == null) {
                this.grant = new ArrayList<JaxbCfgGrant>();
            }
            return this.grant;
        }
        
        public String getContext() {
            return this.context;
        }
        
        public void setContext(final String value) {
            this.context = value;
        }
        
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "")
        public static class JaxbCfgGrant
        {
            @XmlAttribute(name = "actions", required = true)
            protected String actions;
            @XmlAttribute(name = "entity-name", required = true)
            protected String entityName;
            @XmlAttribute(name = "role", required = true)
            protected String role;
            
            public String getActions() {
                return this.actions;
            }
            
            public void setActions(final String value) {
                this.actions = value;
            }
            
            public String getEntityName() {
                return this.entityName;
            }
            
            public void setEntityName(final String value) {
                this.entityName = value;
            }
            
            public String getRole() {
                return this.role;
            }
            
            public void setRole(final String value) {
                this.role = value;
            }
        }
    }
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = { "property", "mapping", "classCacheOrCollectionCache", "event", "listener" })
    public static class JaxbCfgSessionFactory
    {
        @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/cfg")
        protected List<JaxbCfgConfigPropertyType> property;
        @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/cfg")
        protected List<JaxbCfgMappingReferenceType> mapping;
        @XmlElements({ @XmlElement(name = "class-cache", namespace = "http://www.hibernate.org/xsd/orm/cfg", type = JaxbCfgEntityCacheType.class), @XmlElement(name = "collection-cache", namespace = "http://www.hibernate.org/xsd/orm/cfg", type = JaxbCfgCollectionCacheType.class) })
        protected List<Object> classCacheOrCollectionCache;
        @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/cfg")
        protected List<JaxbCfgEventListenerGroupType> event;
        @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/cfg")
        protected List<JaxbCfgEventListenerType> listener;
        @XmlAttribute(name = "name")
        protected String name;
        
        public List<JaxbCfgConfigPropertyType> getProperty() {
            if (this.property == null) {
                this.property = new ArrayList<JaxbCfgConfigPropertyType>();
            }
            return this.property;
        }
        
        public List<JaxbCfgMappingReferenceType> getMapping() {
            if (this.mapping == null) {
                this.mapping = new ArrayList<JaxbCfgMappingReferenceType>();
            }
            return this.mapping;
        }
        
        public List<Object> getClassCacheOrCollectionCache() {
            if (this.classCacheOrCollectionCache == null) {
                this.classCacheOrCollectionCache = new ArrayList<Object>();
            }
            return this.classCacheOrCollectionCache;
        }
        
        public List<JaxbCfgEventListenerGroupType> getEvent() {
            if (this.event == null) {
                this.event = new ArrayList<JaxbCfgEventListenerGroupType>();
            }
            return this.event;
        }
        
        public List<JaxbCfgEventListenerType> getListener() {
            if (this.listener == null) {
                this.listener = new ArrayList<JaxbCfgEventListenerType>();
            }
            return this.listener;
        }
        
        public String getName() {
            return this.name;
        }
        
        public void setName(final String value) {
            this.name = value;
        }
    }
}
