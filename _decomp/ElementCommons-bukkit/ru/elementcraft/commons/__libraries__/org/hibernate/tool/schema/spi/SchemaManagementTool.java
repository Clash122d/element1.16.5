// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTarget;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@Incubating
public interface SchemaManagementTool extends Service
{
    SchemaCreator getSchemaCreator(final Map<String, Object> p0);
    
    SchemaDropper getSchemaDropper(final Map<String, Object> p0);
    
    SchemaMigrator getSchemaMigrator(final Map<String, Object> p0);
    
    SchemaValidator getSchemaValidator(final Map<String, Object> p0);
    
    default SchemaTruncator getSchemaTruncator(final Map<String, Object> options) {
        throw new UnsupportedOperationException("Schema truncator is not supported by this schema management tool.");
    }
    
    void setCustomDatabaseGenerationTarget(final GenerationTarget p0);
    
    ExtractionTool getExtractionTool();
    
    default GenerationTarget[] buildGenerationTargets(final TargetDescriptor targetDescriptor, final JdbcContext jdbcContext, final Map<String, Object> options, final boolean needsAutoCommit) {
        throw new UnsupportedOperationException("Building generation targets is not supported by this schema management tool.");
    }
}
