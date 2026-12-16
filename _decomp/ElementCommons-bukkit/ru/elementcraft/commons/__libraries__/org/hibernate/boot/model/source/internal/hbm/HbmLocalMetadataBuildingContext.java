// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.EntityInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;

public interface HbmLocalMetadataBuildingContext extends LocalMetadataBuildingContext
{
    ToolingHintContext getToolingHintContext();
    
    String determineEntityName(final EntityInfo p0);
    
    String determineEntityName(final String p0, final String p1);
    
    String qualifyClassName(final String p0);
    
    PersistentClass findEntityBinding(final String p0, final String p1);
}
