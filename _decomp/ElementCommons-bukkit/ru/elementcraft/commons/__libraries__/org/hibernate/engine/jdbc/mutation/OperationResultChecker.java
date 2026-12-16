// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@FunctionalInterface
public interface OperationResultChecker
{
    boolean checkResult(final PreparedStatementDetails p0, final int p1, final int p2) throws SQLException;
}
