// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public interface NamingStrategyHelper
{
    Identifier determineImplicitName(final MetadataBuildingContext p0);
    
    Identifier handleExplicitName(final String p0, final MetadataBuildingContext p1);
    
    Identifier toPhysicalName(final Identifier p0, final MetadataBuildingContext p1);
}
