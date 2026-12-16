// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.SingleNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.LegacyNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;

public class IdentifierGeneratorUtil
{
    public static Generator createLegacyIdentifierGenerator(final SimpleValue simpleValue, final IdentifierGeneratorFactory identifierGeneratorFactory, final Dialect dialect, final String defaultCatalog, final String defaultSchema, final RootClass rootClass) {
        return identifierGeneratorFactory.createIdentifierGenerator(simpleValue.getIdentifierGeneratorStrategy(), simpleValue.getType(), new GeneratorCreationContext() {
            @Override
            public Database getDatabase() {
                return simpleValue.getMetadata().getDatabase();
            }
            
            @Override
            public ServiceRegistry getServiceRegistry() {
                return simpleValue.getServiceRegistry();
            }
            
            @Override
            public String getDefaultCatalog() {
                return null;
            }
            
            @Override
            public String getDefaultSchema() {
                return null;
            }
            
            @Override
            public PersistentClass getPersistentClass() {
                return rootClass;
            }
            
            @Override
            public Property getProperty() {
                return rootClass.getIdentifierProperty();
            }
        }, collectParameters(simpleValue, dialect, defaultCatalog, defaultSchema, rootClass));
    }
    
    public static Properties collectParameters(final SimpleValue simpleValue, final Dialect dialect, final String defaultCatalog, final String defaultSchema, final RootClass rootClass) {
        final ConfigurationService configService = simpleValue.getServiceRegistry().requireService(ConfigurationService.class);
        final Properties params = new Properties();
        if (defaultSchema != null) {
            params.setProperty("schema", defaultSchema);
        }
        if (defaultCatalog != null) {
            params.setProperty("catalog", defaultCatalog);
        }
        params.setProperty("initial_value", String.valueOf(1));
        params.setProperty("increment_size", String.valueOf(defaultIncrement(configService)));
        final String tableName = simpleValue.getTable().getQuotedName(dialect);
        params.setProperty("target_table", tableName);
        final Column column = simpleValue.getSelectables().get(0);
        final String columnName = column.getQuotedName(dialect);
        params.setProperty("target_column", columnName);
        if (rootClass != null) {
            params.setProperty("entity_name", rootClass.getEntityName());
            params.setProperty("jpa_entity_name", rootClass.getJpaEntityName());
            params.setProperty("implicit_name_base", simpleValue.getTable().isSubselect() ? rootClass.getJpaEntityName() : simpleValue.getTable().getName());
            params.setProperty("identity_tables", identityTablesString(dialect, rootClass));
        }
        else {
            params.setProperty("identity_tables", tableName);
            params.setProperty("implicit_name_base", tableName);
        }
        if (simpleValue.getIdentifierGeneratorParameters() != null) {
            params.putAll(simpleValue.getIdentifierGeneratorParameters());
        }
        params.put("CONTRIBUTOR", simpleValue.getBuildingContext().getCurrentContributorName());
        final Map<String, Object> settings = configService.getSettings();
        if (settings.containsKey("hibernate.id.optimizer.pooled.preferred")) {
            params.put("hibernate.id.optimizer.pooled.preferred", settings.get("hibernate.id.optimizer.pooled.preferred"));
        }
        return params;
    }
    
    private static String identityTablesString(final Dialect dialect, final RootClass rootClass) {
        final StringBuilder tables = new StringBuilder();
        for (final Table table : rootClass.getIdentityTables()) {
            tables.append(table.getQuotedName(dialect));
            if (tables.length() > 0) {
                tables.append(", ");
            }
        }
        return tables.toString();
    }
    
    private static int defaultIncrement(final ConfigurationService configService) {
        final String idNamingStrategy = configService.getSetting("hibernate.id.db_structure_naming_strategy", StandardConverters.STRING, null);
        if ("legacy".equals(idNamingStrategy) || LegacyNamingStrategy.class.getName().equals(idNamingStrategy) || "single".equals(idNamingStrategy) || SingleNamingStrategy.class.getName().equals(idNamingStrategy)) {
            return 1;
        }
        return 50;
    }
}
