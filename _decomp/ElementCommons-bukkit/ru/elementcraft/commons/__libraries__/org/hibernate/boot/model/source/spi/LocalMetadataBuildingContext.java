// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;

public interface LocalMetadataBuildingContext extends MetadataBuildingContext
{
    Origin getOrigin();
}
