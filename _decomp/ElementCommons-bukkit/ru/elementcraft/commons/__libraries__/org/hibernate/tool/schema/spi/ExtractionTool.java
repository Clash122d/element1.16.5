// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.InformationExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ExtractionTool
{
    ExtractionContext createExtractionContext(final ServiceRegistry p0, final JdbcEnvironment p1, final SqlStringGenerationContext p2, final DdlTransactionIsolator p3, final ExtractionContext.DatabaseObjectAccess p4);
    
    InformationExtractor createInformationExtractor(final ExtractionContext p0);
}
