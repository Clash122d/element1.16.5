// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.Association;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.internal.FetchProfileAffectee;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.DefaultFetchProfile;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.FetchProfile;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RuntimeMetamodels;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;

public class FetchProfileHelper
{
    public static Map<String, FetchProfile> getFetchProfiles(final MetadataImplementor bootMetamodel, final RuntimeMetamodels runtimeMetamodels) {
        final Map<String, FetchProfile> fetchProfiles = new HashMap<String, FetchProfile>();
        for (final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile mappingProfile : bootMetamodel.getFetchProfiles()) {
            final FetchProfile fetchProfile = createFetchProfile(runtimeMetamodels.getMappingMetamodel(), mappingProfile);
            fetchProfiles.put(fetchProfile.getName(), fetchProfile);
        }
        fetchProfiles.put("ru.elementcraft.commons.__libraries__.org.hibernate.defaultProfile", new DefaultFetchProfile(runtimeMetamodels));
        return fetchProfiles;
    }
    
    private static FetchProfile createFetchProfile(final MappingMetamodel mappingMetamodel, final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile mappingProfile) {
        final String profileName = mappingProfile.getName();
        final FetchProfile fetchProfile = new FetchProfile(profileName);
        for (final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile.Fetch mappingFetch : mappingProfile.getFetches()) {
            final EntityPersister owner = getEntityPersister(mappingMetamodel, fetchProfile, mappingFetch);
            ((FetchProfileAffectee)owner).registerAffectingFetchProfile(profileName);
            final Association association = new Association(owner, mappingFetch.getAssociation());
            final FetchStyle fetchStyle = Fetch.Style.forMethod(mappingFetch.getMethod()).toFetchStyle();
            final FetchTiming fetchTiming = FetchTiming.forType(mappingFetch.getType());
            final ModelPart fetchablePart = owner.findByPath(association.getAssociationPath());
            validateFetchablePart(fetchablePart, profileName, association);
            if (fetchablePart instanceof FetchProfileAffectee) {
                ((FetchProfileAffectee)fetchablePart).registerAffectingFetchProfile(profileName);
            }
            fetchProfile.addFetch(new Fetch(association, fetchStyle, fetchTiming));
        }
        return fetchProfile;
    }
    
    private static void validateFetchablePart(final ModelPart fetchablePart, final String profileName, final Association association) {
        if (fetchablePart == null) {
            throw new HibernateException(String.format("Fetch profile [%s] specified an association that does not exist - %s", profileName, association.getRole()));
        }
        if (!isAssociation(fetchablePart)) {
            throw new HibernateException(String.format("Fetch profile [%s] specified an association that is not an association - %s", profileName, association.getRole()));
        }
    }
    
    private static boolean isAssociation(final ModelPart fetchablePart) {
        return fetchablePart instanceof EntityValuedModelPart || fetchablePart instanceof PluralAttributeMapping;
    }
    
    private static EntityPersister getEntityPersister(final MappingMetamodel mappingMetamodel, final FetchProfile fetchProfile, final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile.Fetch mappingFetch) {
        final String entityName = mappingMetamodel.getImportedName(mappingFetch.getEntity());
        if (entityName != null) {
            final EntityPersister persister = mappingMetamodel.getEntityDescriptor(entityName);
            if (persister != null) {
                return persister;
            }
        }
        throw new HibernateException("Unable to resolve entity reference [" + mappingFetch.getEntity() + "] in fetch profile [" + fetchProfile.getName());
    }
}
