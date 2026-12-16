// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "association-override", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "joinColumn", "foreignKey", "joinTable" })
public class JaxbAssociationOverride implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(name = "join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbJoinColumn> joinColumn;
    @XmlElement(name = "foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey foreignKey;
    @XmlElement(name = "join-table", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbJoinTable joinTable;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public List<JaxbJoinColumn> getJoinColumn() {
        if (this.joinColumn == null) {
            this.joinColumn = new ArrayList<JaxbJoinColumn>();
        }
        return this.joinColumn;
    }
    
    public JaxbForeignKey getForeignKey() {
        return this.foreignKey;
    }
    
    public void setForeignKey(final JaxbForeignKey value) {
        this.foreignKey = value;
    }
    
    public JaxbJoinTable getJoinTable() {
        return this.joinTable;
    }
    
    public void setJoinTable(final JaxbJoinTable value) {
        this.joinTable = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
}
