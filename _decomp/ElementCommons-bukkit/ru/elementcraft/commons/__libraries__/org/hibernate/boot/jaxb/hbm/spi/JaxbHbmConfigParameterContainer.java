// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSeeAlso;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConfigParameterContainer", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "configParameters" })
@XmlSeeAlso({ JaxbHbmTypeDefinitionType.class, JaxbHbmGeneratorSpecificationType.class, JaxbHbmTypeSpecificationType.class })
public abstract class JaxbHbmConfigParameterContainer implements Serializable, ConfigParameterContainer
{
    @XmlElement(name = "param", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmConfigParameterType> configParameters;
    
    @Override
    public List<JaxbHbmConfigParameterType> getConfigParameters() {
        if (this.configParameters == null) {
            this.configParameters = new ArrayList<JaxbHbmConfigParameterType>();
        }
        return this.configParameters;
    }
}
