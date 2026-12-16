// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchemaType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "persistence-unit-defaults", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "schema", "catalog", "delimitedIdentifiers", "access", "defaultAccess", "cascadePersist", "defaultCascade", "autoImport", "defaultLazy", "entityListeners" })
public class JaxbPersistenceUnitDefaults implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String schema;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String catalog;
    @XmlElement(name = "delimited-identifiers", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType delimitedIdentifiers;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter1.class)
    @XmlSchemaType(name = "token")
    protected AccessType access;
    @XmlElement(name = "default-access", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String defaultAccess;
    @XmlElement(name = "cascade-persist", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEmptyType cascadePersist;
    @XmlElement(name = "default-cascade", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String defaultCascade;
    @XmlElement(name = "auto-import", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean autoImport;
    @XmlElement(name = "default-lazy", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected Boolean defaultLazy;
    @XmlElement(name = "entity-listeners", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbEntityListeners entityListeners;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public String getSchema() {
        return this.schema;
    }
    
    public void setSchema(final String value) {
        this.schema = value;
    }
    
    public String getCatalog() {
        return this.catalog;
    }
    
    public void setCatalog(final String value) {
        this.catalog = value;
    }
    
    public JaxbEmptyType getDelimitedIdentifiers() {
        return this.delimitedIdentifiers;
    }
    
    public void setDelimitedIdentifiers(final JaxbEmptyType value) {
        this.delimitedIdentifiers = value;
    }
    
    public AccessType getAccess() {
        return this.access;
    }
    
    public void setAccess(final AccessType value) {
        this.access = value;
    }
    
    public String getDefaultAccess() {
        return this.defaultAccess;
    }
    
    public void setDefaultAccess(final String value) {
        this.defaultAccess = value;
    }
    
    public JaxbEmptyType getCascadePersist() {
        return this.cascadePersist;
    }
    
    public void setCascadePersist(final JaxbEmptyType value) {
        this.cascadePersist = value;
    }
    
    public String getDefaultCascade() {
        return this.defaultCascade;
    }
    
    public void setDefaultCascade(final String value) {
        this.defaultCascade = value;
    }
    
    public Boolean isAutoImport() {
        return this.autoImport;
    }
    
    public void setAutoImport(final Boolean value) {
        this.autoImport = value;
    }
    
    public Boolean isDefaultLazy() {
        return this.defaultLazy;
    }
    
    public void setDefaultLazy(final Boolean value) {
        this.defaultLazy = value;
    }
    
    public JaxbEntityListeners getEntityListeners() {
        return this.entityListeners;
    }
    
    public void setEntityListeners(final JaxbEntityListeners value) {
        this.entityListeners = value;
    }
}
