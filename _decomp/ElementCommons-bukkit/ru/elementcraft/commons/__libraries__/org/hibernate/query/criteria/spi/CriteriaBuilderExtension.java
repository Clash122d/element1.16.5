// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface CriteriaBuilderExtension extends Service
{
    HibernateCriteriaBuilder extend(final HibernateCriteriaBuilder p0);
    
    Class<? extends HibernateCriteriaBuilder> getRegistrationKey();
}
