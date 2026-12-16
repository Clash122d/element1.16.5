// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class AlterTableUniqueDelegate implements UniqueDelegate
{
    protected final Dialect dialect;
    
    public AlterTableUniqueDelegate(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String getColumnDefinitionUniquenessFragment(final Column column, final SqlStringGenerationContext context) {
        return "";
    }
    
    @Override
    public String getTableCreationUniqueConstraintsFragment(final Table table, final SqlStringGenerationContext context) {
        return "";
    }
    
    @Override
    public String getAlterTableToAddUniqueKeyCommand(final UniqueKey uniqueKey, final Metadata metadata, final SqlStringGenerationContext context) {
        final String tableName = context.format(uniqueKey.getTable().getQualifiedTableName());
        final String constraintName = this.dialect.quote(uniqueKey.getName());
        return this.dialect.getAlterTableString(tableName) + " add constraint " + constraintName + " " + this.uniqueConstraintSql(uniqueKey);
    }
    
    protected String uniqueConstraintSql(final UniqueKey uniqueKey) {
        final StringBuilder fragment = new StringBuilder();
        fragment.append("unique (");
        boolean first = true;
        for (final Column column : uniqueKey.getColumns()) {
            if (first) {
                first = false;
            }
            else {
                fragment.append(", ");
            }
            fragment.append(column.getQuotedName(this.dialect));
            if (uniqueKey.getColumnOrderMap().containsKey(column)) {
                fragment.append(" ").append(uniqueKey.getColumnOrderMap().get(column));
            }
        }
        return fragment.append(')').toString();
    }
    
    @Override
    public String getAlterTableToDropUniqueKeyCommand(final UniqueKey uniqueKey, final Metadata metadata, final SqlStringGenerationContext context) {
        final String tableName = context.format(uniqueKey.getTable().getQualifiedTableName());
        final StringBuilder command = new StringBuilder(this.dialect.getAlterTableString(tableName));
        command.append(' ');
        command.append(this.dialect.getDropUniqueKeyString());
        if (this.dialect.supportsIfExistsBeforeConstraintName()) {
            command.append(" if exists ");
            command.append(this.dialect.quote(uniqueKey.getName()));
        }
        else if (this.dialect.supportsIfExistsAfterConstraintName()) {
            command.append(' ');
            command.append(this.dialect.quote(uniqueKey.getName()));
            command.append(" if exists");
        }
        else {
            command.append(' ');
            command.append(this.dialect.quote(uniqueKey.getName()));
        }
        return command.toString();
    }
}
