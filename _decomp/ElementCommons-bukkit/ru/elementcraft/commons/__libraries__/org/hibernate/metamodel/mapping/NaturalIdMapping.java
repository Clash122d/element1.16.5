// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.NaturalIdLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.NaturalIdDataAccess;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface NaturalIdMapping extends VirtualModelPart
{
    public static final String PART_NAME = "{natural-id}";
    
    List<SingularAttributeMapping> getNaturalIdAttributes();
    
    boolean isMutable();
    
    default String getPartName() {
        return "{natural-id}";
    }
    
    NaturalIdDataAccess getCacheAccess();
    
    void verifyFlushState(final Object p0, final Object[] p1, final Object[] p2, final SharedSessionContractImplementor p3);
    
    Object extractNaturalIdFromEntityState(final Object[] p0);
    
    Object extractNaturalIdFromEntity(final Object p0);
    
    Object normalizeInput(final Object p0);
    
    void validateInternalForm(final Object p0);
    
    int calculateHashCode(final Object p0);
    
    NaturalIdLoader<?> makeLoader(final EntityMappingType p0);
    
    MultiNaturalIdLoader<?> makeMultiLoader(final EntityMappingType p0);
}
