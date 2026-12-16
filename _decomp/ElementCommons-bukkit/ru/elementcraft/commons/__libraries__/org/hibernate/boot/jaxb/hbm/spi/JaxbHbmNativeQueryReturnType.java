// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "NativeQueryReturnType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "returnDiscriminator", "returnProperty" })
public class JaxbHbmNativeQueryReturnType implements Serializable, NativeQueryNonScalarRootReturn
{
    @XmlElement(name = "return-discriminator", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmReturnDiscriminator returnDiscriminator;
    @XmlElement(name = "return-property", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmNativeQueryPropertyReturnType> returnProperty;
    @XmlAttribute(name = "alias")
    protected String alias;
    @XmlAttribute(name = "class")
    protected String clazz;
    @XmlAttribute(name = "entity-name")
    protected String entityName;
    @XmlAttribute(name = "lock-mode")
    @XmlJavaTypeAdapter(Adapter8.class)
    protected LockMode lockMode;
    
    public JaxbHbmReturnDiscriminator getReturnDiscriminator() {
        return this.returnDiscriminator;
    }
    
    public void setReturnDiscriminator(final JaxbHbmReturnDiscriminator value) {
        this.returnDiscriminator = value;
    }
    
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
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String value) {
        this.entityName = value;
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
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class JaxbHbmReturnDiscriminator implements Serializable
    {
        @XmlAttribute(name = "column", required = true)
        protected String column;
        
        public String getColumn() {
            return this.column;
        }
        
        public void setColumn(final String value) {
            this.column = value;
        }
    }
}
