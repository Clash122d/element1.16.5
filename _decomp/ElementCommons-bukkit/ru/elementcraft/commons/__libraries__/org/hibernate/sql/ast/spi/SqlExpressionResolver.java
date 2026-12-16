// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.NestedColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.NullType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;

public interface SqlExpressionResolver
{
    default ColumnReferenceKey createColumnReferenceKey(final String tableExpression, final String columnExpression, final JdbcMapping jdbcMapping) {
        return createColumnReferenceKey(tableExpression, new SelectablePath(columnExpression), jdbcMapping);
    }
    
    default ColumnReferenceKey createColumnReferenceKey(final TableReference tableReference, final String columnExpression, final JdbcMapping jdbcMapping) {
        return createColumnReferenceKey(tableReference, new SelectablePath(columnExpression), jdbcMapping);
    }
    
    default ColumnReferenceKey createColumnReferenceKey(final TableReference tableReference, final SelectablePath selectablePath, final JdbcMapping jdbcMapping) {
        assert tableReference != null : "tableReference expected to be non-null";
        assert selectablePath != null : "selectablePath expected to be non-null";
        assert tableReference.getIdentificationVariable() != null : "tableReference#identificationVariable expected to be non-null";
        final String qualifier = tableReference.getIdentificationVariable();
        return createColumnReferenceKey(qualifier, selectablePath, jdbcMapping);
    }
    
    default ColumnReferenceKey createColumnReferenceKey(final String qualifier, final SelectablePath selectablePath, final JdbcMapping jdbcMapping) {
        assert qualifier != null : "qualifier expected to be non-null";
        assert selectablePath != null : "selectablePath expected to be non-null";
        assert jdbcMapping != null : "jdbcMapping expected to be non-null";
        return new ColumnReferenceKey(qualifier, selectablePath, jdbcMapping);
    }
    
    default ColumnReferenceKey createColumnReferenceKey(final String columnExpression) {
        assert columnExpression != null : "columnExpression expected to be non-null";
        return createColumnReferenceKey("", new SelectablePath(columnExpression), NullType.INSTANCE);
    }
    
    default ColumnReferenceKey createColumnReferenceKey(final String tableExpression, final SelectableMapping selectable) {
        return createColumnReferenceKey(tableExpression, selectable.getSelectablePath(), selectable.getJdbcMapping());
    }
    
    default ColumnReferenceKey createColumnReferenceKey(final TableReference tableReference, final SelectableMapping selectable) {
        assert tableReference.containsAffectedTableName(selectable.getContainingTableExpression()) : String.format(Locale.ROOT, "Expecting tables to match between TableReference (%s) and SelectableMapping (%s)", tableReference.getTableId(), selectable.getContainingTableExpression());
        return createColumnReferenceKey(tableReference, selectable.getSelectablePath(), selectable.getJdbcMapping());
    }
    
    default Expression resolveSqlExpression(final TableReference tableReference, final SelectableMapping selectableMapping) {
        return this.resolveSqlExpression(createColumnReferenceKey(tableReference, selectableMapping), processingState -> {
            if (tableReference.isEmbeddableFunctionTableReference()) {
                new(ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.NestedColumnReference.class)();
                new NestedColumnReference(tableReference.asEmbeddableFunctionTableReference(), selectableMapping);
            }
            else {
                new(ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference.class)();
                new ColumnReference(tableReference, selectableMapping);
            }
            return;
        });
    }
    
    Expression resolveSqlExpression(final ColumnReferenceKey p0, final Function<SqlAstProcessingState, Expression> p1);
    
    SqlSelection resolveSqlSelection(final Expression p0, final JavaType<?> p1, final FetchParent p2, final TypeConfiguration p3);
    
    default static {
        if (SqlExpressionResolver$1.$assertionsDisabled) {}
    }
    
    public static final class ColumnReferenceKey
    {
        private final String tableQualifier;
        private final SelectablePath selectablePath;
        private final JdbcMapping jdbcMapping;
        
        public ColumnReferenceKey(final String tableQualifier, final SelectablePath selectablePath, final JdbcMapping jdbcMapping) {
            this.tableQualifier = tableQualifier;
            this.selectablePath = selectablePath;
            this.jdbcMapping = jdbcMapping;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ColumnReferenceKey that = (ColumnReferenceKey)o;
            return this.tableQualifier.equals(that.tableQualifier) && this.selectablePath.equals(that.selectablePath) && this.jdbcMapping.equals(that.jdbcMapping);
        }
        
        @Override
        public int hashCode() {
            int result = this.tableQualifier.hashCode();
            result = 31 * result + this.selectablePath.hashCode();
            result = 31 * result + this.jdbcMapping.hashCode();
            return result;
        }
    }
}
