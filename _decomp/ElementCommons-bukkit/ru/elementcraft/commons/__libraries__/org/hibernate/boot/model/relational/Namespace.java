// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.SqlTypedJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedObjectType;
import java.util.HashSet;
import java.util.Set;
import java.util.LinkedHashMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.DenormalizedTable;
import java.util.function.Function;
import java.util.Collection;
import java.util.HashMap;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class Namespace
{
    private static final CoreMessageLogger log;
    private final PhysicalNamingStrategy physicalNamingStrategy;
    private final JdbcEnvironment jdbcEnvironment;
    private final Name name;
    private final Name physicalName;
    private final Map<Identifier, Table> tables;
    private final Map<Identifier, Sequence> sequences;
    private final Map<Identifier, UserDefinedType> udts;
    
    public Namespace(final PhysicalNamingStrategy physicalNamingStrategy, final JdbcEnvironment jdbcEnvironment, final Name name) {
        this.tables = new TreeMap<Identifier, Table>();
        this.sequences = new TreeMap<Identifier, Sequence>();
        this.udts = new HashMap<Identifier, UserDefinedType>();
        this.physicalNamingStrategy = physicalNamingStrategy;
        this.jdbcEnvironment = jdbcEnvironment;
        this.name = name;
        this.physicalName = new Name(physicalNamingStrategy.toPhysicalCatalogName(name.getCatalog(), jdbcEnvironment), physicalNamingStrategy.toPhysicalSchemaName(name.getSchema(), jdbcEnvironment));
        if (Namespace.log.isDebugEnabled()) {
            Namespace.log.debugf("Created database namespace [logicalName=%s, physicalName=%s]", name.toString(), this.physicalName.toString());
        }
    }
    
    public Name getName() {
        return this.name;
    }
    
    public Name getPhysicalName() {
        return this.physicalName;
    }
    
    public Collection<Table> getTables() {
        return this.tables.values();
    }
    
    public Table locateTable(final Identifier logicalTableName) {
        return this.tables.get(logicalTableName);
    }
    
    public void registerTable(final Identifier logicalName, final Table table) {
        final Table previous = this.tables.put(logicalName, table);
        if (previous != null) {
            Namespace.log.debugf("Replacing Table registration(%s) : %s -> %s", logicalName, previous, table);
        }
    }
    
    public Table createTable(final Identifier logicalTableName, final Function<Identifier, Table> creator) {
        final Table existing = this.tables.get(logicalTableName);
        if (existing != null) {
            return existing;
        }
        final Identifier physicalTableName = this.physicalNamingStrategy.toPhysicalTableName(logicalTableName, this.jdbcEnvironment);
        final Table table = creator.apply(physicalTableName);
        this.tables.put(logicalTableName, table);
        return table;
    }
    
    public DenormalizedTable createDenormalizedTable(final Identifier logicalTableName, final Function<Identifier, DenormalizedTable> creator) {
        final Table existing = this.tables.get(logicalTableName);
        if (existing != null) {
            return (DenormalizedTable)existing;
        }
        final Identifier physicalTableName = this.physicalNamingStrategy.toPhysicalTableName(logicalTableName, this.jdbcEnvironment);
        final DenormalizedTable table = creator.apply(physicalTableName);
        this.tables.put(logicalTableName, table);
        return table;
    }
    
    public Sequence locateSequence(final Identifier name) {
        return this.sequences.get(name);
    }
    
    public void registerSequence(final Identifier logicalName, final Sequence sequence) {
        if (this.sequences.containsKey(logicalName)) {
            throw new HibernateException("Sequence was already registered with that name [" + logicalName.toString());
        }
        this.sequences.put(logicalName, sequence);
    }
    
    public Sequence createSequence(final Identifier logicalName, final Function<Identifier, Sequence> creator) {
        if (this.sequences.containsKey(logicalName)) {
            throw new HibernateException("Sequence was already registered with that name [" + logicalName.toString());
        }
        final Identifier physicalName = this.physicalNamingStrategy.toPhysicalSequenceName(logicalName, this.jdbcEnvironment);
        final Sequence sequence = creator.apply(physicalName);
        this.sequences.put(logicalName, sequence);
        return sequence;
    }
    
    @Incubating
    public Collection<UserDefinedType> getUserDefinedTypes() {
        return this.udts.values();
    }
    
    @Incubating
    public List<UserDefinedType> getDependencyOrderedUserDefinedTypes() {
        final LinkedHashMap<Identifier, UserDefinedType> orderedUdts = new LinkedHashMap<Identifier, UserDefinedType>(this.udts.size());
        final HashMap<Identifier, Set<Identifier>> udtDependencies = new HashMap<Identifier, Set<Identifier>>(this.udts.size());
        for (final Map.Entry<Identifier, UserDefinedType> entry : this.udts.entrySet()) {
            final HashSet<Identifier> dependencies = new HashSet<Identifier>();
            final UserDefinedType udt = entry.getValue();
            if (udt instanceof UserDefinedObjectType) {
                for (final Column udtColumn : ((UserDefinedObjectType)udt).getColumns()) {
                    final Type udtColumnType = udtColumn.getValue().getType();
                    if (udtColumnType instanceof BasicType) {
                        final JdbcType jdbcType = ((BasicType)udtColumnType).getJdbcType();
                        if (jdbcType instanceof SqlTypedJdbcType) {
                            dependencies.add(Identifier.toIdentifier(((SqlTypedJdbcType)jdbcType).getSqlTypeName()));
                        }
                        else {
                            if (!(jdbcType instanceof ArrayJdbcType)) {
                                continue;
                            }
                            final JdbcType elementJdbcType = ((ArrayJdbcType)jdbcType).getElementJdbcType();
                            if (!(elementJdbcType instanceof SqlTypedJdbcType)) {
                                continue;
                            }
                            dependencies.add(Identifier.toIdentifier(((SqlTypedJdbcType)elementJdbcType).getSqlTypeName()));
                        }
                    }
                }
                if (dependencies.isEmpty()) {
                    orderedUdts.put(udt.getNameIdentifier(), udt);
                }
                else {
                    udtDependencies.put(entry.getKey(), dependencies);
                }
            }
            else {
                if (!(udt instanceof UserDefinedArrayType)) {
                    continue;
                }
                final Identifier elementTypeName = Identifier.toIdentifier(((UserDefinedArrayType)udt).getElementTypeName());
                if (this.udts.get(elementTypeName) instanceof UserDefinedObjectType) {
                    dependencies.add(elementTypeName);
                    udtDependencies.put(entry.getKey(), dependencies);
                }
                else {
                    orderedUdts.put(udt.getNameIdentifier(), udt);
                }
            }
        }
        while (!udtDependencies.isEmpty()) {
            final Iterator<Map.Entry<Identifier, Set<Identifier>>> iterator = udtDependencies.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<Identifier, Set<Identifier>> entry2 = iterator.next();
                final Set<Identifier> dependencies2 = entry2.getValue();
                dependencies2.removeAll(orderedUdts.keySet());
                if (dependencies2.isEmpty()) {
                    orderedUdts.put(entry2.getKey(), this.udts.get(entry2.getKey()));
                    iterator.remove();
                }
            }
        }
        return new ArrayList<UserDefinedType>(orderedUdts.values());
    }
    
    @Incubating
    public UserDefinedObjectType locateUserDefinedType(final Identifier logicalTypeName) {
        return this.udts.get(logicalTypeName);
    }
    
    @Incubating
    public UserDefinedArrayType locateUserDefinedArrayType(final Identifier logicalTypeName) {
        return this.udts.get(logicalTypeName);
    }
    
    @Incubating
    public UserDefinedObjectType createUserDefinedType(final Identifier logicalTypeName, final Function<Identifier, UserDefinedObjectType> creator) {
        final UserDefinedType existing = this.udts.get(logicalTypeName);
        if (existing != null) {
            return (UserDefinedObjectType)existing;
        }
        final Identifier physicalTableName = this.physicalNamingStrategy.toPhysicalTypeName(logicalTypeName, this.jdbcEnvironment);
        final UserDefinedObjectType type = creator.apply(physicalTableName);
        this.udts.put(logicalTypeName, type);
        return type;
    }
    
    @Incubating
    public UserDefinedArrayType createUserDefinedArrayType(final Identifier logicalTypeName, final Function<Identifier, UserDefinedArrayType> creator) {
        final UserDefinedType existing = this.udts.get(logicalTypeName);
        if (existing != null) {
            return (UserDefinedArrayType)existing;
        }
        final Identifier physicalTableName = this.physicalNamingStrategy.toPhysicalTypeName(logicalTypeName, this.jdbcEnvironment);
        final UserDefinedArrayType type = creator.apply(physicalTableName);
        this.udts.put(logicalTypeName, type);
        return type;
    }
    
    @Override
    public String toString() {
        return "Schema{name=" + this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Namespace that = (Namespace)o;
        return Objects.equals(this.name, that.name);
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    public Iterable<Sequence> getSequences() {
        return this.sequences.values();
    }
    
    static {
        log = CoreLogging.messageLogger(Namespace.class);
    }
    
    public static class Name implements Comparable<Name>
    {
        private final Identifier catalog;
        private final Identifier schema;
        
        public Name(final Identifier catalog, final Identifier schema) {
            this.schema = schema;
            this.catalog = catalog;
        }
        
        public Identifier getCatalog() {
            return this.catalog;
        }
        
        public Identifier getSchema() {
            return this.schema;
        }
        
        @Override
        public String toString() {
            return "Name{catalog=" + this.catalog + ", schema=" + this.schema;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Name that = (Name)o;
            return Objects.equals(this.catalog, that.catalog) && Objects.equals(this.schema, that.schema);
        }
        
        @Override
        public int hashCode() {
            int result = (this.catalog != null) ? this.catalog.hashCode() : 0;
            result = 31 * result + ((this.schema != null) ? this.schema.hashCode() : 0);
            return result;
        }
        
        @Override
        public int compareTo(final Name that) {
            final int catalogCheck = ComparableHelper.compare(this.getCatalog(), that.getCatalog());
            if (catalogCheck != 0) {
                return catalogCheck;
            }
            return ComparableHelper.compare(this.getSchema(), that.getSchema());
        }
    }
    
    public static class ComparableHelper
    {
        public static <T extends Comparable<T>> int compare(final T first, final T second) {
            if (first == null) {
                if (second == null) {
                    return 0;
                }
                return 1;
            }
            else {
                if (second == null) {
                    return -1;
                }
                return first.compareTo(second);
            }
        }
    }
}
