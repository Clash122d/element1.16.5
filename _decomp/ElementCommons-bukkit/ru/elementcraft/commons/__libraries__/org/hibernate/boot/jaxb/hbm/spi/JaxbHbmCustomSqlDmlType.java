// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlValue;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CustomSqlDmlType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "value" })
public class JaxbHbmCustomSqlDmlType implements Serializable
{
    @XmlValue
    protected String value;
    @XmlAttribute(name = "callable")
    protected Boolean callable;
    @XmlAttribute(name = "check")
    @XmlJavaTypeAdapter(Adapter3.class)
    protected ExecuteUpdateResultCheckStyle check;
    
    public String getValue() {
        return this.value;
    }
    
    public void setValue(final String value) {
        this.value = value;
    }
    
    public boolean isCallable() {
        return this.callable != null && this.callable;
    }
    
    public void setCallable(final Boolean value) {
        this.callable = value;
    }
    
    public ExecuteUpdateResultCheckStyle getCheck() {
        return this.check;
    }
    
    public void setCheck(final ExecuteUpdateResultCheckStyle value) {
        this.check = value;
    }
}
