// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;

public class EntityTableMapping implements TableMapping
{
    private final String tableName;
    private final int relativePosition;
    private final KeyMapping keyMapping;
    private final BitSet flags;
    private final int[] attributeIndexes;
    private final MutationDetails insertDetails;
    private final MutationDetails updateDetails;
    private final MutationDetails deleteDetails;
    
    public EntityTableMapping(final String tableName, final int relativePosition, final KeyMapping keyMapping, final boolean isOptional, final boolean isInverse, final boolean isIdentifierTable, final int[] attributeIndexes, final Expectation insertExpectation, final String insertCustomSql, final boolean insertCallable, final Expectation updateExpectation, final String updateCustomSql, final boolean updateCallable, final boolean cascadeDeleteEnabled, final Expectation deleteExpectation, final String deleteCustomSql, final boolean deleteCallable, final boolean dynamicUpdate, final boolean dynamicInsert) {
        this.flags = new BitSet();
        this.tableName = tableName;
        this.relativePosition = relativePosition;
        this.keyMapping = keyMapping;
        this.attributeIndexes = attributeIndexes;
        this.insertDetails = new MutationDetails(MutationType.INSERT, insertExpectation, insertCustomSql, insertCallable, dynamicInsert);
        this.updateDetails = new MutationDetails(MutationType.UPDATE, updateExpectation, updateCustomSql, updateCallable, dynamicUpdate);
        this.deleteDetails = new MutationDetails(MutationType.DELETE, deleteExpectation, deleteCustomSql, deleteCallable);
        if (isOptional) {
            this.flags.set(Flag.OPTIONAL.ordinal());
        }
        if (isInverse) {
            this.flags.set(Flag.INVERSE.ordinal());
        }
        if (isIdentifierTable) {
            this.flags.set(Flag.ID_TABLE.ordinal());
        }
        if (cascadeDeleteEnabled) {
            this.flags.set(Flag.CASCADE_DELETE.ordinal());
        }
    }
    
    @Override
    public String getTableName() {
        return this.tableName;
    }
    
    @Override
    public TableDetails.KeyDetails getKeyDetails() {
        return this.keyMapping;
    }
    
    @Override
    public int getRelativePosition() {
        return this.relativePosition;
    }
    
    @Override
    public boolean isOptional() {
        return this.flags.get(Flag.OPTIONAL.ordinal());
    }
    
    @Override
    public boolean isInverse() {
        return this.flags.get(Flag.INVERSE.ordinal());
    }
    
    @Override
    public boolean isIdentifierTable() {
        return this.flags.get(Flag.ID_TABLE.ordinal());
    }
    
    public KeyMapping getKeyMapping() {
        return this.keyMapping;
    }
    
    public boolean hasColumns() {
        return this.attributeIndexes.length > 0;
    }
    
    public boolean containsAttributeColumns(final int attributeIndex) {
        return ArrayHelper.contains(this.attributeIndexes, attributeIndex);
    }
    
    public int[] getAttributeIndexes() {
        return this.attributeIndexes;
    }
    
    @Override
    public MutationDetails getInsertDetails() {
        return this.insertDetails;
    }
    
    public Expectation getInsertExpectation() {
        return this.getInsertDetails().getExpectation();
    }
    
    public String getInsertCustomSql() {
        return this.getInsertDetails().getCustomSql();
    }
    
    public boolean isInsertCallable() {
        return this.getInsertDetails().isCallable();
    }
    
    @Override
    public MutationDetails getUpdateDetails() {
        return this.updateDetails;
    }
    
    public Expectation getUpdateExpectation() {
        return this.getUpdateDetails().getExpectation();
    }
    
    public String getUpdateCustomSql() {
        return this.getUpdateDetails().getCustomSql();
    }
    
    public boolean isUpdateCallable() {
        return this.getUpdateDetails().isCallable();
    }
    
    @Override
    public boolean isCascadeDeleteEnabled() {
        return this.flags.get(Flag.CASCADE_DELETE.ordinal());
    }
    
    @Override
    public MutationDetails getDeleteDetails() {
        return this.deleteDetails;
    }
    
    public Expectation getDeleteExpectation() {
        return this.getDeleteDetails().getExpectation();
    }
    
    public String getDeleteCustomSql() {
        return this.getDeleteDetails().getCustomSql();
    }
    
    public boolean isDeleteCallable() {
        return this.getDeleteDetails().isCallable();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EntityTableMapping that = (EntityTableMapping)o;
        return this.tableName.equals(that.tableName);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.tableName);
    }
    
    @Override
    public String toString() {
        return "TableMapping(" + this.tableName;
    }
    
    private enum Flag
    {
        OPTIONAL, 
        INVERSE, 
        ID_TABLE, 
        CASCADE_DELETE;
    }
    
    public static class KeyMapping implements TableDetails.KeyDetails, SelectableMappings
    {
        private final List<EntityTableMapping.KeyColumn> keyColumns;
        private final ModelPart identifierPart;
        
        public KeyMapping(final List<EntityTableMapping.KeyColumn> keyColumns, final ModelPart identifierPart) {
            assert keyColumns.size() == identifierPart.getJdbcTypeCount();
            this.keyColumns = keyColumns;
            this.identifierPart = identifierPart;
        }
        
        public void breakDownKeyJdbcValues(final Object domainValue, final KeyValueConsumer valueConsumer, final SharedSessionContractImplementor session) {
            this.identifierPart.forEachJdbcValue(domainValue, this.keyColumns, valueConsumer, (selectionIndex, keys, consumer, jdbcValue, jdbcMapping) -> consumer.consume(jdbcValue, keys.get(selectionIndex)), session);
        }
        
        @Override
        public int getColumnCount() {
            return this.keyColumns.size();
        }
        
        @Override
        public List<EntityTableMapping.KeyColumn> getKeyColumns() {
            return this.keyColumns;
        }
        
        @Override
        public EntityTableMapping.KeyColumn getKeyColumn(final int position) {
            return this.keyColumns.get(position);
        }
        
        @Override
        public void forEachKeyColumn(final TableDetails.KeyColumnConsumer consumer) {
            for (int i = 0; i < this.keyColumns.size(); ++i) {
                consumer.consume(i, this.keyColumns.get(i));
            }
        }
        
        public void forEachKeyColumn(final Consumer<EntityTableMapping.KeyColumn> keyColumnConsumer) {
            this.keyColumns.forEach(keyColumnConsumer);
        }
        
        @Override
        public int getJdbcTypeCount() {
            return this.keyColumns.size();
        }
        
        @Override
        public SelectableMapping getSelectable(final int columnIndex) {
            return this.keyColumns.get(columnIndex);
        }
        
        @Override
        public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
            for (int i = 0; i < this.keyColumns.size(); ++i) {
                consumer.accept(i, this.keyColumns.get(i));
            }
            return this.getJdbcTypeCount();
        }
    }
    
    public static class KeyColumn implements TableDetails.KeyColumn
    {
        private final String tableName;
        private final String columnName;
        private final String writeExpression;
        private final boolean formula;
        private final JdbcMapping jdbcMapping;
        
        public KeyColumn(final String tableName, final String columnName, final String writeExpression, final boolean formula, final JdbcMapping jdbcMapping) {
            this.tableName = tableName;
            this.columnName = columnName;
            this.writeExpression = writeExpression;
            this.formula = formula;
            this.jdbcMapping = jdbcMapping;
        }
        
        @Override
        public String getColumnName() {
            return this.columnName;
        }
        
        @Override
        public String getContainingTableExpression() {
            return this.tableName;
        }
        
        @Override
        public String getWriteExpression() {
            return this.writeExpression;
        }
        
        @Override
        public String getSelectionExpression() {
            return this.columnName;
        }
        
        @Override
        public JdbcMapping getJdbcMapping() {
            return this.jdbcMapping;
        }
        
        @Override
        public boolean isFormula() {
            return this.formula;
        }
        
        @Override
        public boolean isNullable() {
            return false;
        }
        
        @Override
        public boolean isInsertable() {
            return !this.formula;
        }
        
        @Override
        public boolean isUpdateable() {
            return false;
        }
        
        @Override
        public boolean isPartitioned() {
            return false;
        }
        
        @Override
        public String getColumnDefinition() {
            return null;
        }
        
        @Override
        public Long getLength() {
            return null;
        }
        
        @Override
        public Integer getPrecision() {
            return null;
        }
        
        @Override
        public Integer getScale() {
            return null;
        }
        
        @Override
        public Integer getTemporalPrecision() {
            return null;
        }
        
        @Override
        public String getCustomReadExpression() {
            return null;
        }
        
        @Override
        public String getCustomWriteExpression() {
            return null;
        }
    }
    
    @FunctionalInterface
    public interface KeyValueConsumer
    {
        void consume(final Object p0, final KeyColumn p1);
    }
}
