// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ExecutionOptions
{
    Map<String, Object> getConfigurationValues();
    
    boolean shouldManageNamespaces();
    
    ExceptionHandler getExceptionHandler();
    
    @Deprecated(forRemoval = true)
    default SchemaFilter getSchemaFilter() {
        throw new UnsupportedOperationException();
    }
}
