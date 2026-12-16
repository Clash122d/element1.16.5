// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AbstractAuxiliaryDatabaseObject implements AuxiliaryDatabaseObject, Expandable
{
    private static final String EXPORT_IDENTIFIER_PREFIX = "auxiliary-object-";
    private static final AtomicInteger counter;
    private final String exportIdentifier;
    private final boolean beforeTables;
    private final Set<String> dialectScopes;
    
    protected AbstractAuxiliaryDatabaseObject() {
        this(null);
    }
    
    public AbstractAuxiliaryDatabaseObject(final boolean beforeTables) {
        this(beforeTables, null);
    }
    
    protected AbstractAuxiliaryDatabaseObject(final Set<String> dialectScopes) {
        this(false, dialectScopes);
    }
    
    protected AbstractAuxiliaryDatabaseObject(final boolean beforeTables, final Set<String> dialectScopes) {
        this.beforeTables = beforeTables;
        this.dialectScopes = ((dialectScopes == null) ? new HashSet<String>() : dialectScopes);
        this.exportIdentifier = "auxiliary-object-." + AbstractAuxiliaryDatabaseObject.counter.getAndIncrement();
    }
    
    @Override
    public String getExportIdentifier() {
        return this.exportIdentifier;
    }
    
    @Override
    public void addDialectScope(final String dialectName) {
        this.dialectScopes.add(dialectName);
    }
    
    public Set<String> getDialectScopes() {
        return this.dialectScopes;
    }
    
    @Override
    public boolean appliesToDialect(final Dialect dialect) {
        return this.getDialectScopes().isEmpty() || this.getDialectScopes().contains(dialect.getClass().getName());
    }
    
    @Override
    public boolean beforeTablesOnCreation() {
        return this.beforeTables;
    }
    
    static {
        counter = new AtomicInteger();
    }
}
