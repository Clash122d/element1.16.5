// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;

public interface JdbcOperationQueryAnonBlock extends JdbcOperationQuery
{
    JdbcValuesMappingProducer getJdbcValuesMappingProducer();
}
