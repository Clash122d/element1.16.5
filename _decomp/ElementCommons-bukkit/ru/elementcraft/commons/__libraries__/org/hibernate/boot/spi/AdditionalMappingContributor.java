// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceStreamLocator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@JavaServiceLoadable
public interface AdditionalMappingContributor
{
    default String getContributorName() {
        return null;
    }
    
    void contribute(final AdditionalMappingContributions p0, final InFlightMetadataCollector p1, final ResourceStreamLocator p2, final MetadataBuildingContext p3);
}
