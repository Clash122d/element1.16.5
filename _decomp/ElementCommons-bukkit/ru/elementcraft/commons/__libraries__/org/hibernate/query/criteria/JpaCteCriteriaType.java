// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaCteCriteriaType<T> extends JpaCriteriaNode
{
    String getName();
    
    DomainType<T> getType();
    
    List<JpaCteCriteriaAttribute> getAttributes();
    
    JpaCteCriteriaAttribute getAttribute(final String p0);
}
