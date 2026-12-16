// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class SkipNullableUniqueDelegate extends CreateTableUniqueDelegate
{
    public SkipNullableUniqueDelegate(final Dialect dialect) {
        super(dialect);
    }
    
    @Override
    public String getColumnDefinitionUniquenessFragment(final Column column, final SqlStringGenerationContext context) {
        return column.isNullable() ? "" : super.getColumnDefinitionUniquenessFragment(column, context);
    }
    
    @Override
    protected void appendUniqueConstraint(final StringBuilder fragment, final UniqueKey uniqueKey) {
        if (!uniqueKey.hasNullableColumn()) {
            super.appendUniqueConstraint(fragment, uniqueKey);
        }
    }
    
    @Override
    public String getAlterTableToAddUniqueKeyCommand(final UniqueKey uniqueKey, final Metadata metadata, final SqlStringGenerationContext context) {
        return uniqueKey.hasNullableColumn() ? "" : super.getAlterTableToAddUniqueKeyCommand(uniqueKey, metadata, context);
    }
    
    @Override
    public String getAlterTableToDropUniqueKeyCommand(final UniqueKey uniqueKey, final Metadata metadata, final SqlStringGenerationContext context) {
        return uniqueKey.hasNullableColumn() ? "" : super.getAlterTableToDropUniqueKeyCommand(uniqueKey, metadata, context);
    }
}
