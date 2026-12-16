// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;

public interface CustomSqlMutation<O extends JdbcMutationOperation> extends TableMutation<O>
{
    String getCustomSql();
    
    boolean isCallable();
}
