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
@XmlType(name = "ToolingHintContainer", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "toolingHints" })
@XmlSeeAlso({ JaxbHbmEntityBaseDefinition.class, JaxbHbmSimpleIdType.class, JaxbHbmCompositeIdType.class, JaxbHbmBaseVersionAttributeType.class, JaxbHbmIdBagCollectionType.class, JaxbHbmCollectionIdType.class, JaxbHbmArrayType.class, JaxbHbmBagCollectionType.class, JaxbHbmListType.class, JaxbHbmMapType.class, JaxbHbmSetType.class, JaxbHbmOneToOneType.class, JaxbHbmManyToOneType.class, JaxbHbmManyToManyCollectionElementType.class, JaxbHbmAnyAssociationType.class, JaxbHbmCompositeAttributeType.class, JaxbHbmCompositeCollectionElementType.class, JaxbHbmCompositeKeyManyToOneType.class, JaxbHbmCompositeKeyBasicAttributeType.class, JaxbHbmPrimitiveArrayType.class, JaxbHbmBasicAttributeType.class, JaxbHbmHibernateMapping.class })
public abstract class JaxbHbmToolingHintContainer implements Serializable, ToolingHintContainer
{
    @XmlElement(name = "meta", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmToolingHintType> toolingHints;
    
    @Override
    public List<JaxbHbmToolingHintType> getToolingHints() {
        if (this.toolingHints == null) {
            this.toolingHints = new ArrayList<JaxbHbmToolingHintType>();
        }
        return this.toolingHints;
    }
}
