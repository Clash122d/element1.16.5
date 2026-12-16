// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.H2Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class Database
{
    private final Dialect dialect;
    private final TypeConfiguration typeConfiguration;
    private final JdbcEnvironment jdbcEnvironment;
    private final Map<Namespace.Name, Namespace> namespaceMap;
    private final Map<String, AuxiliaryDatabaseObject> auxiliaryDatabaseObjects;
    private final ServiceRegistry serviceRegistry;
    private final PhysicalNamingStrategy physicalNamingStrategy;
    private Namespace.Name physicalImplicitNamespaceName;
    private List<InitCommand> initCommands;
    
    public Database(final MetadataBuildingOptions buildingOptions) {
        this(buildingOptions, buildingOptions.getServiceRegistry().getService(JdbcEnvironment.class));
    }
    
    public Database(final MetadataBuildingOptions buildingOptions, final JdbcEnvironment jdbcEnvironment) {
        this.namespaceMap = new TreeMap<Namespace.Name, Namespace>();
        this.auxiliaryDatabaseObjects = new LinkedHashMap<String, AuxiliaryDatabaseObject>();
        this.jdbcEnvironment = jdbcEnvironment;
        this.serviceRegistry = buildingOptions.getServiceRegistry();
        this.typeConfiguration = buildingOptions.getTypeConfiguration();
        this.physicalNamingStrategy = buildingOptions.getPhysicalNamingStrategy();
        this.dialect = determineDialect(buildingOptions);
        this.setImplicitNamespaceName(this.toIdentifier(buildingOptions.getMappingDefaults().getImplicitCatalogName()), this.toIdentifier(buildingOptions.getMappingDefaults().getImplicitSchemaName()));
    }
    
    private void setImplicitNamespaceName(final Identifier catalogName, final Identifier schemaName) {
        this.physicalImplicitNamespaceName = new Namespace.Name(this.physicalNamingStrategy.toPhysicalCatalogName(catalogName, this.jdbcEnvironment), this.physicalNamingStrategy.toPhysicalSchemaName(schemaName, this.jdbcEnvironment));
    }
    
    private static Dialect determineDialect(final MetadataBuildingOptions buildingOptions) {
        final Dialect dialect = buildingOptions.getServiceRegistry().requireService(JdbcServices.class).getDialect();
        if (dialect != null) {
            return dialect;
        }
        return new H2Dialect();
    }
    
    private Namespace makeNamespace(final Namespace.Name name) {
        final Namespace namespace = new Namespace(this.getPhysicalNamingStrategy(), this.getJdbcEnvironment(), name);
        this.namespaceMap.put(name, namespace);
        return namespace;
    }
    
    public Dialect getDialect() {
        return this.dialect;
    }
    
    public JdbcEnvironment getJdbcEnvironment() {
        return this.jdbcEnvironment;
    }
    
    public Identifier toIdentifier(final String text) {
        return (text == null) ? null : this.jdbcEnvironment.getIdentifierHelper().toIdentifier(text);
    }
    
    public PhysicalNamingStrategy getPhysicalNamingStrategy() {
        return this.physicalNamingStrategy;
    }
    
    public Iterable<Namespace> getNamespaces() {
        return this.namespaceMap.values();
    }
    
    public Namespace getDefaultNamespace() {
        return this.locateNamespace(null, null);
    }
    
    public Namespace.Name getPhysicalImplicitNamespaceName() {
        return this.physicalImplicitNamespaceName;
    }
    
    public Namespace locateNamespace(final Identifier catalogName, final Identifier schemaName) {
        final Namespace.Name name = new Namespace.Name(catalogName, schemaName);
        final Namespace namespace = this.namespaceMap.get(name);
        return (namespace == null) ? this.makeNamespace(name) : namespace;
    }
    
    public Namespace adjustDefaultNamespace(final Identifier catalogName, final Identifier schemaName) {
        this.setImplicitNamespaceName(catalogName, schemaName);
        return this.locateNamespace(catalogName, schemaName);
    }
    
    public Namespace adjustDefaultNamespace(final String implicitCatalogName, final String implicitSchemaName) {
        return this.adjustDefaultNamespace(this.toIdentifier(implicitCatalogName), this.toIdentifier(implicitSchemaName));
    }
    
    public void addAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject auxiliaryDatabaseObject) {
        this.auxiliaryDatabaseObjects.put(auxiliaryDatabaseObject.getExportIdentifier(), auxiliaryDatabaseObject);
    }
    
    public Collection<AuxiliaryDatabaseObject> getAuxiliaryDatabaseObjects() {
        return this.auxiliaryDatabaseObjects.values();
    }
    
    public Collection<InitCommand> getInitCommands() {
        return (this.initCommands == null) ? Collections.emptyList() : this.initCommands;
    }
    
    public void addInitCommand(final InitCommand initCommand) {
        if (this.initCommands == null) {
            this.initCommands = new ArrayList<InitCommand>();
        }
        this.initCommands.add(initCommand);
    }
    
    public ServiceRegistry getServiceRegistry() {
        return this.serviceRegistry;
    }
    
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
}
