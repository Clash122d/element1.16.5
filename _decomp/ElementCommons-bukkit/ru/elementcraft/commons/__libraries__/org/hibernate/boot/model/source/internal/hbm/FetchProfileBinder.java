// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MetadataSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchProfileType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class FetchProfileBinder
{
    private static final Logger log;
    
    public static void processFetchProfile(final HbmLocalMetadataBuildingContext context, final JaxbHbmFetchProfileType fetchProfileBinding) {
        processFetchProfile(context, fetchProfileBinding, null);
    }
    
    public static void processFetchProfile(final HbmLocalMetadataBuildingContext context, final JaxbHbmFetchProfileType fetchProfileBinding, final String containingEntityName) {
        FetchProfile profile = context.getMetadataCollector().getFetchProfile(fetchProfileBinding.getName());
        if (profile == null) {
            FetchProfileBinder.log.debugf("Creating FetchProfile : %s", fetchProfileBinding.getName());
            profile = new FetchProfile(fetchProfileBinding.getName(), MetadataSource.HBM);
            context.getMetadataCollector().addFetchProfile(profile);
        }
        for (final JaxbHbmFetchProfileType.JaxbHbmFetch fetchBinding : fetchProfileBinding.getFetch()) {
            String entityName = fetchBinding.getEntity();
            if (entityName == null) {
                entityName = containingEntityName;
            }
            if (entityName == null) {
                throw new MappingException(String.format("Unable to determine entity for fetch-profile fetch [%s:%s]", profile.getName(), fetchBinding.getAssociation()), context.getOrigin());
            }
            profile.addFetch(entityName, fetchBinding.getAssociation(), fetchBinding.getStyle().value());
        }
    }
    
    static {
        log = Logger.getLogger(FetchProfileBinder.class);
    }
}
