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
@XmlType(name = "CompositeIdType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "keyPropertyOrKeyManyToOne", "generator" })
public class JaxbHbmCompositeIdType extends JaxbHbmToolingHintContainer implements Serializable, ToolingHintContainer
{
    @XmlElements({ @XmlElement(name = "key-property", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmCompositeKeyBasicAttributeType.class), @XmlElement(name = "key-many-to-one", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmCompositeKeyManyToOneType.class) })
    protected List<JaxbHbmToolingHintContainer> keyPropertyOrKeyManyToOne;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmGeneratorSpecificationType generator;
    @XmlAttribute(name = "access")
    protected String access;
    @XmlAttribute(name = "class")
    protected String clazz;
    @XmlAttribute(name = "mapped")
    protected Boolean mapped;
    @XmlAttribute(name = "name")
    protected String name;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "unsaved-value")
    protected JaxbHbmUnsavedValueCompositeIdEnum unsavedValue;
    
    public List<JaxbHbmToolingHintContainer> getKeyPropertyOrKeyManyToOne() {
        if (this.keyPropertyOrKeyManyToOne == null) {
            this.keyPropertyOrKeyManyToOne = new ArrayList<JaxbHbmToolingHintContainer>();
        }
        return this.keyPropertyOrKeyManyToOne;
    }
    
    public JaxbHbmGeneratorSpecificationType getGenerator() {
        return this.generator;
    }
    
    public void setGenerator(final JaxbHbmGeneratorSpecificationType value) {
        this.generator = value;
    }
    
    public String getAccess() {
        return this.access;
    }
    
    public void setAccess(final String value) {
        this.access = value;
    }
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public boolean isMapped() {
        return this.mapped != null && this.mapped;
    }
    
    public void setMapped(final Boolean value) {
        this.mapped = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getNode() {
        return this.node;
    }
    
    public void setNode(final String value) {
        this.node = value;
    }
    
    public JaxbHbmUnsavedValueCompositeIdEnum getUnsavedValue() {
        if (this.unsavedValue == null) {
            return JaxbHbmUnsavedValueCompositeIdEnum.UNDEFINED;
        }
        return this.unsavedValue;
    }
    
    public void setUnsavedValue(final JaxbHbmUnsavedValueCompositeIdEnum value) {
        this.unsavedValue = value;
    }
}
