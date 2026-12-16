// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlRootElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "identifierGenerator", "typedef", "filterDef", "_import", "clazz", "subclass", "joinedSubclass", "unionSubclass", "resultset", "query", "sqlQuery", "fetchProfile", "databaseObject" })
@XmlRootElement(name = "hibernate-mapping", namespace = "http://www.hibernate.org/xsd/orm/hbm")
public class JaxbHbmHibernateMapping extends JaxbHbmToolingHintContainer implements Serializable, BindableMappingDescriptor
{
    @XmlElement(name = "identifier-generator", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmIdentifierGeneratorDefinitionType> identifierGenerator;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmTypeDefinitionType> typedef;
    @XmlElement(name = "filter-def", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmFilterDefinitionType> filterDef;
    @XmlElement(name = "import", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmClassRenameType> _import;
    @XmlElement(name = "class", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmRootEntityType> clazz;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmDiscriminatorSubclassEntityType> subclass;
    @XmlElement(name = "joined-subclass", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmJoinedSubclassEntityType> joinedSubclass;
    @XmlElement(name = "union-subclass", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmUnionSubclassEntityType> unionSubclass;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmResultSetMappingType> resultset;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmNamedQueryType> query;
    @XmlElement(name = "sql-query", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmNamedNativeQueryType> sqlQuery;
    @XmlElement(name = "fetch-profile", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmFetchProfileType> fetchProfile;
    @XmlElement(name = "database-object", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmAuxiliaryDatabaseObjectType> databaseObject;
    @XmlAttribute(name = "auto-import")
    protected Boolean autoImport;
    @XmlAttribute(name = "catalog")
    protected String catalog;
    @XmlAttribute(name = "default-access")
    protected String defaultAccess;
    @XmlAttribute(name = "default-cascade")
    protected String defaultCascade;
    @XmlAttribute(name = "default-lazy")
    protected Boolean defaultLazy;
    @XmlAttribute(name = "package")
    protected String _package;
    @XmlAttribute(name = "schema")
    protected String schema;
    
    public List<JaxbHbmIdentifierGeneratorDefinitionType> getIdentifierGenerator() {
        if (this.identifierGenerator == null) {
            this.identifierGenerator = new ArrayList<JaxbHbmIdentifierGeneratorDefinitionType>();
        }
        return this.identifierGenerator;
    }
    
    public List<JaxbHbmTypeDefinitionType> getTypedef() {
        if (this.typedef == null) {
            this.typedef = new ArrayList<JaxbHbmTypeDefinitionType>();
        }
        return this.typedef;
    }
    
    public List<JaxbHbmFilterDefinitionType> getFilterDef() {
        if (this.filterDef == null) {
            this.filterDef = new ArrayList<JaxbHbmFilterDefinitionType>();
        }
        return this.filterDef;
    }
    
    public List<JaxbHbmClassRenameType> getImport() {
        if (this._import == null) {
            this._import = new ArrayList<JaxbHbmClassRenameType>();
        }
        return this._import;
    }
    
    public List<JaxbHbmRootEntityType> getClazz() {
        if (this.clazz == null) {
            this.clazz = new ArrayList<JaxbHbmRootEntityType>();
        }
        return this.clazz;
    }
    
    public List<JaxbHbmDiscriminatorSubclassEntityType> getSubclass() {
        if (this.subclass == null) {
            this.subclass = new ArrayList<JaxbHbmDiscriminatorSubclassEntityType>();
        }
        return this.subclass;
    }
    
    public List<JaxbHbmJoinedSubclassEntityType> getJoinedSubclass() {
        if (this.joinedSubclass == null) {
            this.joinedSubclass = new ArrayList<JaxbHbmJoinedSubclassEntityType>();
        }
        return this.joinedSubclass;
    }
    
    public List<JaxbHbmUnionSubclassEntityType> getUnionSubclass() {
        if (this.unionSubclass == null) {
            this.unionSubclass = new ArrayList<JaxbHbmUnionSubclassEntityType>();
        }
        return this.unionSubclass;
    }
    
    public List<JaxbHbmResultSetMappingType> getResultset() {
        if (this.resultset == null) {
            this.resultset = new ArrayList<JaxbHbmResultSetMappingType>();
        }
        return this.resultset;
    }
    
    public List<JaxbHbmNamedQueryType> getQuery() {
        if (this.query == null) {
            this.query = new ArrayList<JaxbHbmNamedQueryType>();
        }
        return this.query;
    }
    
    public List<JaxbHbmNamedNativeQueryType> getSqlQuery() {
        if (this.sqlQuery == null) {
            this.sqlQuery = new ArrayList<JaxbHbmNamedNativeQueryType>();
        }
        return this.sqlQuery;
    }
    
    public List<JaxbHbmFetchProfileType> getFetchProfile() {
        if (this.fetchProfile == null) {
            this.fetchProfile = new ArrayList<JaxbHbmFetchProfileType>();
        }
        return this.fetchProfile;
    }
    
    public List<JaxbHbmAuxiliaryDatabaseObjectType> getDatabaseObject() {
        if (this.databaseObject == null) {
            this.databaseObject = new ArrayList<JaxbHbmAuxiliaryDatabaseObjectType>();
        }
        return this.databaseObject;
    }
    
    public boolean isAutoImport() {
        return this.autoImport == null || this.autoImport;
    }
    
    public void setAutoImport(final Boolean value) {
        this.autoImport = value;
    }
    
    public String getCatalog() {
        return this.catalog;
    }
    
    public void setCatalog(final String value) {
        this.catalog = value;
    }
    
    public String getDefaultAccess() {
        if (this.defaultAccess == null) {
            return "property";
        }
        return this.defaultAccess;
    }
    
    public void setDefaultAccess(final String value) {
        this.defaultAccess = value;
    }
    
    public String getDefaultCascade() {
        if (this.defaultCascade == null) {
            return "none";
        }
        return this.defaultCascade;
    }
    
    public void setDefaultCascade(final String value) {
        this.defaultCascade = value;
    }
    
    public boolean isDefaultLazy() {
        return this.defaultLazy == null || this.defaultLazy;
    }
    
    public void setDefaultLazy(final Boolean value) {
        this.defaultLazy = value;
    }
    
    public String getPackage() {
        return this._package;
    }
    
    public void setPackage(final String value) {
        this._package = value;
    }
    
    public String getSchema() {
        return this.schema;
    }
    
    public void setSchema(final String value) {
        this.schema = value;
    }
}
