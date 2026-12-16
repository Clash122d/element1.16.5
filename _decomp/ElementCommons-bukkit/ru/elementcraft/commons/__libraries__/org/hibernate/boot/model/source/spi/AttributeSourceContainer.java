// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.List;

public interface AttributeSourceContainer extends ToolingHintContextContainer
{
    AttributePath getAttributePathBase();
    
    AttributeRole getAttributeRoleBase();
    
    List<AttributeSource> attributeSources();
    
    LocalMetadataBuildingContext getLocalMetadataBuildingContext();
}
