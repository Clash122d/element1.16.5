// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@Incubating
public interface BatchBuilder extends Service
{
    Batch buildBatch(final BatchKey p0, final Integer p1, final Supplier<PreparedStatementGroup> p2, final JdbcCoordinator p3);
}
