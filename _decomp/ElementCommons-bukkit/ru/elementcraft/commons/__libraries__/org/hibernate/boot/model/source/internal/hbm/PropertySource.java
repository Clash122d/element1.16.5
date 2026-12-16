// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;

interface PropertySource extends ToolingHintContainer
{
    XmlElementMetadata getSourceType();
    
    String getName();
    
    String getXmlNodeName();
    
    String getPropertyAccessorName();
    
    String getCascadeStyleName();
    
    GenerationTiming getGenerationTiming();
    
    Boolean isInsertable();
    
    Boolean isUpdatable();
    
    boolean isUsedInOptimisticLocking();
    
    boolean isLazy();
}
