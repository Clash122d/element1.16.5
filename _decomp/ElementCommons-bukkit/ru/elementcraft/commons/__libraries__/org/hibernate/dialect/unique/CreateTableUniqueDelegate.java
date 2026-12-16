// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class CreateTableUniqueDelegate extends AlterTableUniqueDelegate
{
    public CreateTableUniqueDelegate(final Dialect dialect) {
        super(dialect);
    }
    
    @Override
    public String getColumnDefinitionUniquenessFragment(final Column column, final SqlStringGenerationContext context) {
        return context.isMigration() ? super.getColumnDefinitionUniquenessFragment(column, context) : (column.isUnique() ? " unique" : "");
    }
    
    @Override
    public String getTableCreationUniqueConstraintsFragment(final Table table, final SqlStringGenerationContext context) {
        if (context.isMigration()) {
            return super.getTableCreationUniqueConstraintsFragment(table, context);
        }
        final StringBuilder fragment = new StringBuilder();
        for (final UniqueKey uniqueKey : table.getUniqueKeys().values()) {
            if (!isSingleColumnUnique(table, uniqueKey)) {
                this.appendUniqueConstraint(fragment, uniqueKey);
            }
        }
        return fragment.toString();
    }
    
    protected void appendUniqueConstraint(final StringBuilder fragment, final UniqueKey uniqueKey) {
        fragment.append(", ");
        if (uniqueKey.isNameExplicit()) {
            fragment.append("constraint ").append(uniqueKey.getName()).append(" ");
        }
        fragment.append(this.uniqueConstraintSql(uniqueKey));
    }
    
    private static boolean isSingleColumnUnique(final Table table, final UniqueKey uniqueKey) {
        if (uniqueKey.getColumns().size() != 1) {
            return false;
        }
        final Column uniqueKeyColumn = uniqueKey.getColumn(0);
        if (uniqueKeyColumn.isUnique()) {
            return true;
        }
        final Column column = table.getColumn(uniqueKeyColumn);
        return column != null && column.isUnique();
    }
    
    @Override
    public String getAlterTableToAddUniqueKeyCommand(final UniqueKey uniqueKey, final Metadata metadata, final SqlStringGenerationContext context) {
        return context.isMigration() ? super.getAlterTableToAddUniqueKeyCommand(uniqueKey, metadata, context) : "";
    }
    
    @Override
    public String getAlterTableToDropUniqueKeyCommand(final UniqueKey uniqueKey, final Metadata metadata, final SqlStringGenerationContext context) {
        return context.isMigration() ? super.getAlterTableToDropUniqueKeyCommand(uniqueKey, metadata, context) : "";
    }
}
