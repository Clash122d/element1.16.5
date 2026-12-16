// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmToolingHintType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmBasicAttributeType;

public class BasicAttributePropertySource implements PropertySource
{
    private final JaxbHbmBasicAttributeType basicAttributeMapping;
    
    public BasicAttributePropertySource(final JaxbHbmBasicAttributeType basicAttributeMapping) {
        this.basicAttributeMapping = basicAttributeMapping;
    }
    
    @Override
    public XmlElementMetadata getSourceType() {
        return XmlElementMetadata.PROPERTY;
    }
    
    @Override
    public String getName() {
        return this.basicAttributeMapping.getName();
    }
    
    @Override
    public String getXmlNodeName() {
        return this.basicAttributeMapping.getNode();
    }
    
    @Override
    public String getPropertyAccessorName() {
        return this.basicAttributeMapping.getAccess();
    }
    
    @Override
    public String getCascadeStyleName() {
        return null;
    }
    
    @Override
    public GenerationTiming getGenerationTiming() {
        return this.basicAttributeMapping.getGenerated();
    }
    
    @Override
    public Boolean isInsertable() {
        return this.basicAttributeMapping.isInsert();
    }
    
    @Override
    public Boolean isUpdatable() {
        return this.basicAttributeMapping.isUpdate();
    }
    
    @Override
    public boolean isUsedInOptimisticLocking() {
        return this.basicAttributeMapping.isOptimisticLock();
    }
    
    @Override
    public boolean isLazy() {
        return this.basicAttributeMapping.isLazy();
    }
    
    @Override
    public List<JaxbHbmToolingHintType> getToolingHints() {
        return this.basicAttributeMapping.getToolingHints();
    }
}
