// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Insert;

public class IdentifierGeneratingInsert extends Insert
{
    public IdentifierGeneratingInsert(final SessionFactoryImplementor sessionFactory) {
        super(sessionFactory);
    }
}
