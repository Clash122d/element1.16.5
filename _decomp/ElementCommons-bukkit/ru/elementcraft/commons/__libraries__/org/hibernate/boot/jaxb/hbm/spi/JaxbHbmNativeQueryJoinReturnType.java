// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "NativeQueryJoinReturnType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "returnProperty" })
public class JaxbHbmNativeQueryJoinReturnType implements Serializable, NativeQueryNonScalarRootReturn
{
    @XmlElement(name = "return-property", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmNativeQueryPropertyReturnType> returnProperty;
    @XmlAttribute(name = "alias", required = true)
    protected String alias;
    @XmlAttribute(name = "lock-mode")
    @XmlJavaTypeAdapter(Adapter8.class)
    protected LockMode lockMode;
    @XmlAttribute(name = "property", required = true)
    protected String property;
    
    @Override
    public List<JaxbHbmNativeQueryPropertyReturnType> getReturnProperty() {
        if (this.returnProperty == null) {
            this.returnProperty = new ArrayList<JaxbHbmNativeQueryPropertyReturnType>();
        }
        return this.returnProperty;
    }
    
    @Override
    public String getAlias() {
        return this.alias;
    }
    
    public void setAlias(final String value) {
        this.alias = value;
    }
    
    @Override
    public LockMode getLockMode() {
        if (this.lockMode == null) {
            return new Adapter8().unmarshal("read");
        }
        return this.lockMode;
    }
    
    public void setLockMode(final LockMode value) {
        this.lockMode = value;
    }
    
    public String getProperty() {
        return this.property;
    }
    
    public void setProperty(final String value) {
        this.property = value;
    }
}
