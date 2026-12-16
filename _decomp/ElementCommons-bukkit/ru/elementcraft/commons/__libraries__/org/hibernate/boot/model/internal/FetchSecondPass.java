// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MetadataSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FetchProfileOverride;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class FetchSecondPass implements SecondPass
{
    private final FetchProfileOverride fetch;
    private final PropertyHolder propertyHolder;
    private final String propertyName;
    private final MetadataBuildingContext buildingContext;
    
    public FetchSecondPass(final FetchProfileOverride fetch, final PropertyHolder propertyHolder, final String propertyName, final MetadataBuildingContext buildingContext) {
        this.fetch = fetch;
        this.propertyHolder = propertyHolder;
        this.propertyName = propertyName;
        this.buildingContext = buildingContext;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        final FetchProfile profile = this.buildingContext.getMetadataCollector().getFetchProfile(this.fetch.profile());
        if (profile == null) {
            throw new AnnotationException("Property '" + StringHelper.qualify(this.propertyHolder.getPath(), this.propertyName) + "' refers to an unknown fetch profile named '" + this.fetch.profile());
        }
        if (profile.getSource() == MetadataSource.ANNOTATIONS) {
            profile.addFetch(new FetchProfile.Fetch(this.propertyHolder.getEntityName(), this.propertyName, this.fetch.mode(), this.fetch.fetch()));
        }
    }
}
