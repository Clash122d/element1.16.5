// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface Batch
{
    BatchKey getKey();
    
    void addObserver(final BatchObserver p0);
    
    PreparedStatementGroup getStatementGroup();
    
    void addToBatch(final JdbcValueBindings p0, final TableInclusionChecker p1);
    
    void execute();
    
    void release();
}
