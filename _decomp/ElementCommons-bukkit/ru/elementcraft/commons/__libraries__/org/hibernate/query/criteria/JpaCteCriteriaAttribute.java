// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaCteCriteriaAttribute extends JpaCriteriaNode
{
    JpaCteCriteriaType<?> getDeclaringType();
    
    String getName();
    
    Class<?> getJavaType();
}
