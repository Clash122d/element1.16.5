// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "hbm-any-discriminator", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "type", "column", "valueMappings" })
public class JaxbHbmAnyDiscriminator implements Serializable, DiscriminatedAssociation.Discriminator
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String type;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbColumn column;
    @XmlElement(name = "mapping", namespace = "http://www.hibernate.org/xsd/orm/mapping", required = true)
    protected List<JaxbHbmAnyDiscriminatorValueMapping> valueMappings;
    
    public String getType() {
        return this.type;
    }
    
    public void setType(final String value) {
        this.type = value;
    }
    
    @Override
    public JaxbColumn getColumn() {
        return this.column;
    }
    
    public void setColumn(final JaxbColumn value) {
        this.column = value;
    }
    
    @Override
    public List<JaxbHbmAnyDiscriminatorValueMapping> getValueMappings() {
        if (this.valueMappings == null) {
            this.valueMappings = new ArrayList<JaxbHbmAnyDiscriminatorValueMapping>();
        }
        return this.valueMappings;
    }
}
