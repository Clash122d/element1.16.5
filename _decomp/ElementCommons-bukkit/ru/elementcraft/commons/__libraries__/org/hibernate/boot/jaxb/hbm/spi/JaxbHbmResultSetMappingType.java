// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElements;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResultSetMappingType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "valueMappingSources" })
public class JaxbHbmResultSetMappingType implements Serializable, ResultSetMappingBindingDefinition
{
    @XmlElements({ @XmlElement(name = "return-scalar", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmNativeQueryScalarReturnType.class), @XmlElement(name = "return", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmNativeQueryReturnType.class), @XmlElement(name = "return-join", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmNativeQueryJoinReturnType.class), @XmlElement(name = "load-collection", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmNativeQueryCollectionLoadReturnType.class) })
    protected List<Serializable> valueMappingSources;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    
    @Override
    public List<Serializable> getValueMappingSources() {
        if (this.valueMappingSources == null) {
            this.valueMappingSources = new ArrayList<Serializable>();
        }
        return this.valueMappingSources;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
}
