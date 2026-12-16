// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public class StatementCreatorHelper
{
    public static PreparedStatement prepareQueryStatement(final String sql, final SharedSessionContractImplementor session) {
        return session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql);
    }
}
