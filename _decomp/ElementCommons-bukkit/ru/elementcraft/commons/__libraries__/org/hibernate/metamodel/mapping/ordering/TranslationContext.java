// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface TranslationContext
{
    SessionFactoryImplementor getFactory();
    
    default JpaCompliance getJpaCompliance() {
        return this.getFactory().getSessionFactoryOptions().getJpaCompliance();
    }
}
