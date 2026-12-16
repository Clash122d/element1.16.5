// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.XmlElementMetadata;

public interface AttributeSource extends ToolingHintContextContainer
{
    XmlElementMetadata getSourceType();
    
    String getName();
    
    boolean isSingular();
    
    String getXmlNodeName();
    
    AttributePath getAttributePath();
    
    AttributeRole getAttributeRole();
    
    HibernateTypeSource getTypeInformation();
    
    String getPropertyAccessorName();
    
    boolean isIncludedInOptimisticLocking();
}
