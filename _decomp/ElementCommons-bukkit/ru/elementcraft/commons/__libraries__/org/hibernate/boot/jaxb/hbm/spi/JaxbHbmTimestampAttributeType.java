// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TimestampAttributeType", namespace = "http://www.hibernate.org/xsd/orm/hbm")
public class JaxbHbmTimestampAttributeType extends JaxbHbmBaseVersionAttributeType implements Serializable, SingularAttributeInfo, ToolingHintContainer
{
    @XmlAttribute(name = "source")
    protected JaxbHbmTimestampSourceEnum source;
    @XmlAttribute(name = "unsaved-value")
    protected JaxbHbmUnsavedValueTimestampEnum unsavedValue;
    
    public JaxbHbmTimestampSourceEnum getSource() {
        if (this.source == null) {
            return JaxbHbmTimestampSourceEnum.VM;
        }
        return this.source;
    }
    
    public void setSource(final JaxbHbmTimestampSourceEnum value) {
        this.source = value;
    }
    
    public JaxbHbmUnsavedValueTimestampEnum getUnsavedValue() {
        if (this.unsavedValue == null) {
            return JaxbHbmUnsavedValueTimestampEnum.NULL;
        }
        return this.unsavedValue;
    }
    
    public void setUnsavedValue(final JaxbHbmUnsavedValueTimestampEnum value) {
        this.unsavedValue = value;
    }
}
