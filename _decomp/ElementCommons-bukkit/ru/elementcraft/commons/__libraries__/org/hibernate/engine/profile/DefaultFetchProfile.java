// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RuntimeMetamodels;

public class DefaultFetchProfile extends FetchProfile
{
    public static final String HIBERNATE_DEFAULT_PROFILE = "ru.elementcraft.commons.__libraries__.org.hibernate.defaultProfile";
    private final RuntimeMetamodels metamodels;
    
    public DefaultFetchProfile(final RuntimeMetamodels metamodels) {
        super("ru.elementcraft.commons.__libraries__.org.hibernate.defaultProfile");
        this.metamodels = metamodels;
    }
    
    @Override
    public Fetch getFetchByRole(final String role) {
        final int last = role.lastIndexOf(46);
        final String entityName = role.substring(0, last);
        final String property = role.substring(last + 1);
        final EntityMappingType entity = this.metamodels.getEntityMappingType(entityName);
        if (entity != null) {
            final AttributeMapping attributeMapping = entity.findAttributeMapping(property);
            if (attributeMapping != null && !attributeMapping.isPluralAttributeMapping()) {
                final FetchOptions fetchOptions = attributeMapping.getMappedFetchOptions();
                if (fetchOptions.getStyle() == FetchStyle.JOIN && fetchOptions.getTiming() == FetchTiming.IMMEDIATE) {
                    return new Fetch(new Association(entity.getEntityPersister(), role), FetchStyle.JOIN, FetchTiming.IMMEDIATE);
                }
            }
        }
        return super.getFetchByRole(role);
    }
    
    @Override
    public boolean hasSubselectLoadableCollectionsEnabled(final EntityPersister persister) {
        final EntityMappingType entity = this.metamodels.getEntityMappingType(persister.getEntityName());
        final AttributeMappingsList attributeMappings = entity.getAttributeMappings();
        for (int i = 0; i < attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping = attributeMappings.get(i);
            if (attributeMapping.getMappedFetchOptions().getStyle() == FetchStyle.SUBSELECT) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Map<String, Fetch> getFetches() {
        throw new UnsupportedOperationException("DefaultFetchProfile has implicit fetches");
    }
}
