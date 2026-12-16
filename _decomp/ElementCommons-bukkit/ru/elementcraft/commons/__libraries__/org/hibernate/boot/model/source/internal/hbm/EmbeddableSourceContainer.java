// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;

public interface EmbeddableSourceContainer
{
    AttributeRole getAttributeRoleBase();
    
    AttributePath getAttributePathBase();
    
    ToolingHintContext getToolingHintContextBaselineForEmbeddable();
}
