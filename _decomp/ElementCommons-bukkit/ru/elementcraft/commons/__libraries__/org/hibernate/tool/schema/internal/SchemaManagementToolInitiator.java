// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class SchemaManagementToolInitiator implements StandardServiceInitiator<SchemaManagementTool>
{
    public static final SchemaManagementToolInitiator INSTANCE;
    
    @Override
    public SchemaManagementTool initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final Object setting = configurationValues.get("hibernate.schema_management_tool");
        SchemaManagementTool tool = registry.requireService(StrategySelector.class).resolveStrategy(SchemaManagementTool.class, setting);
        if (tool == null) {
            tool = registry.requireService(JdbcServices.class).getDialect().getFallbackSchemaManagementTool(configurationValues, registry);
        }
        return tool;
    }
    
    @Override
    public Class<SchemaManagementTool> getServiceInitiated() {
        return SchemaManagementTool.class;
    }
    
    static {
        INSTANCE = new SchemaManagementToolInitiator();
    }
}
