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
@XmlType(name = "named-stored-procedure-query", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description", "parameter", "resultClass", "resultSetMapping", "hint" })
public class JaxbNamedStoredProcedureQuery implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbStoredProcedureParameter> parameter;
    @XmlElement(name = "result-class", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<String> resultClass;
    @XmlElement(name = "result-set-mapping", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<String> resultSetMapping;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbQueryHint> hint;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "procedure-name", required = true)
    protected String procedureName;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public List<JaxbStoredProcedureParameter> getParameter() {
        if (this.parameter == null) {
            this.parameter = new ArrayList<JaxbStoredProcedureParameter>();
        }
        return this.parameter;
    }
    
    public List<String> getResultClass() {
        if (this.resultClass == null) {
            this.resultClass = new ArrayList<String>();
        }
        return this.resultClass;
    }
    
    public List<String> getResultSetMapping() {
        if (this.resultSetMapping == null) {
            this.resultSetMapping = new ArrayList<String>();
        }
        return this.resultSetMapping;
    }
    
    public List<JaxbQueryHint> getHint() {
        if (this.hint == null) {
            this.hint = new ArrayList<JaxbQueryHint>();
        }
        return this.hint;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getProcedureName() {
        return this.procedureName;
    }
    
    public void setProcedureName(final String value) {
        this.procedureName = value;
    }
}
