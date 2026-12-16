// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.function.BiConsumer;
import java.util.function.IntFunction;

@FunctionalInterface
public interface SelectableConsumer
{
    void accept(final int p0, final SelectableMapping p1);
    
    default void accept(final String tableName, final JdbcMappingContainer base, final String[] columnNames) {
        assert base.getJdbcTypeCount() == columnNames.length;
        final MutableSelectableMapping mutableSelectableMapping = new MutableSelectableMapping(tableName, base, columnNames);
        mutableSelectableMapping.forEach(this::accept);
    }
    
    default void accept(final String tableName, final String[] columnNames, final IntFunction<JdbcMapping> jdbcMappings) {
        class SelectableMappingIterator implements SelectableMapping
        {
            private int index;
            
            @Override
            public String getContainingTableExpression() {
                return tableName;
            }
            
            @Override
            public String getSelectionExpression() {
                return columnNames[this.index];
            }
            
            @Override
            public String getCustomReadExpression() {
                return null;
            }
            
            @Override
            public String getCustomWriteExpression() {
                return null;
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
            public boolean isFormula() {
                return false;
            }
            
            @Override
            public boolean isNullable() {
                return true;
            }
            
            @Override
            public boolean isInsertable() {
                return true;
            }
            
            @Override
            public boolean isUpdateable() {
                return true;
            }
            
            @Override
            public boolean isPartitioned() {
                return false;
            }
            
            @Override
            public JdbcMapping getJdbcMapping() {
                return jdbcMappings.apply(this.index);
            }
        }
        
        final SelectableMappingIterator iterator = new SelectableMappingIterator();
        while (iterator.index < columnNames.length) {
            this.accept(iterator.index, iterator);
            final SelectableMappingIterator selectableMappingIterator = iterator;
            ++selectableMappingIterator.index;
        }
    }
    
    default static {
        if (SelectableConsumer$1.$assertionsDisabled) {}
    }
    
    public static class MutableSelectableMapping implements SelectableMapping
    {
        private final String tableName;
        private final JdbcMappingContainer base;
        private final String[] columnNames;
        private int index;
        
        public MutableSelectableMapping(final String tableName, final JdbcMappingContainer base, final String[] columnNames) {
            this.tableName = tableName;
            this.base = base;
            this.columnNames = columnNames;
            assert base.getJdbcTypeCount() == columnNames.length;
        }
        
        private void forEach(final BiConsumer<Integer, SelectableMapping> consumer) {
            this.index = 0;
            while (this.index < this.columnNames.length) {
                consumer.accept(this.index, this);
                ++this.index;
            }
        }
        
        @Override
        public String getContainingTableExpression() {
            return this.tableName;
        }
        
        @Override
        public String getSelectionExpression() {
            return this.columnNames[this.index];
        }
        
        @Override
        public JdbcMapping getJdbcMapping() {
            return this.base.getJdbcMapping(this.index);
        }
        
        @Override
        public boolean isFormula() {
            return false;
        }
        
        @Override
        public boolean isNullable() {
            return false;
        }
        
        @Override
        public boolean isInsertable() {
            return true;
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
            throw new UnsupportedOperationException();
        }
        
        @Override
        public Long getLength() {
            throw new UnsupportedOperationException();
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
}
