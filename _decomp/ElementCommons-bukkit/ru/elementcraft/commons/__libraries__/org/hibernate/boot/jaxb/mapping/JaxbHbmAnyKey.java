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
@XmlType(name = "hbm-any-key", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "type", "columns" })
public class JaxbHbmAnyKey implements Serializable, DiscriminatedAssociation.Key
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String type;
    @XmlElement(name = "column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbColumn> columns;
    
    public String getType() {
        return this.type;
    }
    
    public void setType(final String value) {
        this.type = value;
    }
    
    @Override
    public List<JaxbColumn> getColumns() {
        if (this.columns == null) {
            this.columns = new ArrayList<JaxbColumn>();
        }
        return this.columns;
    }
}
