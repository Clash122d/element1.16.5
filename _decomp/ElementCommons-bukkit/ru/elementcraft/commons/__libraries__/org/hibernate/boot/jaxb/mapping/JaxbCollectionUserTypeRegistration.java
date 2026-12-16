// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "collection-user-type-registration", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "parameters" })
public class JaxbCollectionUserTypeRegistration implements Serializable
{
    @XmlElement(name = "param", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbConfigurationParameter> parameters;
    @XmlAttribute(name = "classification", required = true)
    @XmlJavaTypeAdapter(Adapter2.class)
    protected CollectionClassification classification;
    @XmlAttribute(name = "descriptor", required = true)
    protected String descriptor;
    
    public List<JaxbConfigurationParameter> getParameters() {
        if (this.parameters == null) {
            this.parameters = new ArrayList<JaxbConfigurationParameter>();
        }
        return this.parameters;
    }
    
    public CollectionClassification getClassification() {
        return this.classification;
    }
    
    public void setClassification(final CollectionClassification value) {
        this.classification = value;
    }
    
    public String getDescriptor() {
        return this.descriptor;
    }
    
    public void setDescriptor(final String value) {
        this.descriptor = value;
    }
}
