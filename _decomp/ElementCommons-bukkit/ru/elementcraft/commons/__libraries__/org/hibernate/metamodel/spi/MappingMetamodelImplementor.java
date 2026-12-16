// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindingTypeResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;

public interface MappingMetamodelImplementor extends MappingMetamodel, QueryParameterBindingTypeResolver
{
    Set<String> getCollectionRolesByEntityParticipant(final String p0);
    
    Collection<EntityNameResolver> getEntityNameResolvers();
}
