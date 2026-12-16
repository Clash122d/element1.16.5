// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ValueVisitor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;

public class ExportableColumn extends Column
{
    public ExportableColumn(final Database database, final Table table, final String name, final BasicType<?> type) {
        this(database, table, name, type, database.getTypeConfiguration().getDdlTypeRegistry().getTypeName(type.getJdbcType().getDdlTypeCode(), database.getDialect()));
    }
    
    public ExportableColumn(final Database database, final Table table, final String name, final BasicType<?> type, final String dbTypeDeclaration) {
        super(name);
        this.setValue(new ValueImpl(this, table, type, database));
        this.setSqlType(dbTypeDeclaration);
    }
    
    public static class ValueImpl implements Value
    {
        private final ExportableColumn column;
        private final Table table;
        private final BasicType<?> type;
        private final Database database;
        
        public ValueImpl(final ExportableColumn column, final Table table, final BasicType<?> type, final Database database) {
            this.column = column;
            this.table = table;
            this.type = type;
            this.database = database;
        }
        
        @Override
        public Value copy() {
            return new ValueImpl(this.column, this.table, this.type, this.database);
        }
        
        @Override
        public int getColumnSpan() {
            return 1;
        }
        
        @Override
        public List<Selectable> getSelectables() {
            return (List<Selectable>)List.of(this.column);
        }
        
        @Override
        public List<Column> getColumns() {
            return (List<Column>)List.of(this.column);
        }
        
        @Override
        public Type getType() throws MappingException {
            return this.type;
        }
        
        @Override
        public FetchMode getFetchMode() {
            return null;
        }
        
        @Override
        public Table getTable() {
            return this.table;
        }
        
        @Override
        public boolean hasFormula() {
            return false;
        }
        
        @Override
        public boolean isAlternateUniqueKey() {
            return false;
        }
        
        @Override
        public boolean isNullable() {
            return false;
        }
        
        @Override
        public boolean[] getColumnInsertability() {
            return ArrayHelper.TRUE;
        }
        
        @Override
        public boolean hasAnyInsertableColumns() {
            return true;
        }
        
        @Override
        public boolean[] getColumnUpdateability() {
            return ArrayHelper.TRUE;
        }
        
        @Override
        public boolean hasAnyUpdatableColumns() {
            return true;
        }
        
        @Override
        public void createForeignKey() {
        }
        
        @Override
        public void createUniqueKey(final MetadataBuildingContext context) {
        }
        
        @Override
        public boolean isSimpleValue() {
            return true;
        }
        
        @Override
        public boolean isValid(final Mapping mapping) throws MappingException {
            return false;
        }
        
        @Override
        public void setTypeUsingReflection(final String className, final String propertyName) throws MappingException {
        }
        
        @Override
        public Object accept(final ValueVisitor visitor) {
            return null;
        }
        
        @Override
        public boolean isSame(final Value value) {
            return false;
        }
        
        @Override
        public ServiceRegistry getServiceRegistry() {
            return this.database.getServiceRegistry();
        }
        
        @Override
        public boolean isColumnInsertable(final int index) {
            return true;
        }
        
        @Override
        public boolean isColumnUpdateable(final int index) {
            return true;
        }
    }
}
