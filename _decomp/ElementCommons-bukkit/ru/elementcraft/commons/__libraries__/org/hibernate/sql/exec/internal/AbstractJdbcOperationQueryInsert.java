// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.AbstractJdbcOperationQuery;

public class AbstractJdbcOperationQueryInsert extends AbstractJdbcOperationQuery implements JdbcOperationQueryInsert
{
    private final String uniqueConstraintNameThatMayFail;
    
    public AbstractJdbcOperationQueryInsert(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames, final String uniqueConstraintNameThatMayFail) {
        super(sql, parameterBinders, affectedTableNames);
        this.uniqueConstraintNameThatMayFail = uniqueConstraintNameThatMayFail;
    }
    
    @Override
    public String getUniqueConstraintNameThatMayFail() {
        return this.uniqueConstraintNameThatMayFail;
    }
}
