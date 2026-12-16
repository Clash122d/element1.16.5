// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class FetchOverrideSecondPass implements SecondPass
{
    private final String fetchProfileName;
    private final FetchProfile.FetchOverride fetch;
    private final MetadataBuildingContext buildingContext;
    
    public FetchOverrideSecondPass(final String fetchProfileName, final FetchProfile.FetchOverride fetch, final MetadataBuildingContext buildingContext) {
        this.fetchProfileName = fetchProfileName;
        this.fetch = fetch;
        this.buildingContext = buildingContext;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        this.buildingContext.getMetadataCollector().getEntityBinding(this.fetch.entity().getName()).getProperty(this.fetch.association());
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile profile = this.buildingContext.getMetadataCollector().getFetchProfile(this.fetchProfileName);
        profile.addFetch(new ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile.Fetch(this.fetch.entity().getName(), this.fetch.association(), this.fetch.mode(), this.fetch.fetch()));
    }
}
