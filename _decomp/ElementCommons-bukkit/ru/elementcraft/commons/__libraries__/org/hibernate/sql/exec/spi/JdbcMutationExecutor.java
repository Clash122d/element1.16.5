// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.util.function.BiConsumer;
import java.sql.PreparedStatement;
import java.util.function.Function;

public interface JdbcMutationExecutor
{
    int execute(final JdbcOperationQueryMutation p0, final JdbcParameterBindings p1, final Function<String, PreparedStatement> p2, final BiConsumer<Integer, PreparedStatement> p3, final ExecutionContext p4);
}
