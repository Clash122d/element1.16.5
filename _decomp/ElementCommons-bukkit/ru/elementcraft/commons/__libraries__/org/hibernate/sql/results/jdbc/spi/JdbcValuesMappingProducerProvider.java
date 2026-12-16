// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@Incubating
public interface JdbcValuesMappingProducerProvider extends Service
{
    JdbcValuesMappingProducer buildMappingProducer(final SelectStatement p0, final SessionFactoryImplementor p1);
    
    ResultSetMapping buildResultSetMapping(final String p0, final boolean p1, final SessionFactoryImplementor p2);
}
