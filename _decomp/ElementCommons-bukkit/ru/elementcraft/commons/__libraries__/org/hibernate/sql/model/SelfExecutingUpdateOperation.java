// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;

public interface SelfExecutingUpdateOperation extends MutationOperation
{
    void performMutation(final JdbcValueBindings p0, final ValuesAnalysis p1, final SharedSessionContractImplementor p2);
}
