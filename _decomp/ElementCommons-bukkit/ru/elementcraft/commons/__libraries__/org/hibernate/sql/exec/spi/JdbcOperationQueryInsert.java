// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

public interface JdbcOperationQueryInsert extends JdbcOperationQueryMutation
{
    String getUniqueConstraintNameThatMayFail();
}
