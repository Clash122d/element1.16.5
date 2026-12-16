// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.InitCommand;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Cleaner;

@Incubating
public class StandardTableCleaner implements Cleaner
{
    protected final Dialect dialect;
    
    public StandardTableCleaner(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String getSqlBeforeString() {
        return this.dialect.getDisableConstraintsStatement();
    }
    
    @Override
    public String getSqlAfterString() {
        return this.dialect.getEnableConstraintsStatement();
    }
    
    @Override
    public String[] getSqlTruncateStrings(final Collection<Table> tables, final Metadata metadata, final SqlStringGenerationContext context) {
        final String[] tableNames = tables.stream().map(table -> context.format(getTableName(table))).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(ArrayHelper.EMPTY_STRING_ARRAY);
        final String[] truncateTableStatements = this.dialect.getTruncateTableStatements(tableNames);
        final String[] initStatements = tables.stream().flatMap(table -> table.getInitCommands(context).stream()).flatMap(command -> Arrays.stream(command.getInitCommands())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(ArrayHelper.EMPTY_STRING_ARRAY);
        return ArrayHelper.join(truncateTableStatements, initStatements);
    }
    
    @Override
    public String getSqlDisableConstraintString(final ForeignKey foreignKey, final Metadata metadata, final SqlStringGenerationContext context) {
        return this.dialect.getDisableConstraintStatement(context.format(getTableName(foreignKey.getTable())), foreignKey.getName());
    }
    
    @Override
    public String getSqlEnableConstraintString(final ForeignKey foreignKey, final Metadata metadata, final SqlStringGenerationContext context) {
        return this.dialect.getEnableConstraintStatement(context.format(getTableName(foreignKey.getTable())), foreignKey.getName());
    }
    
    private static QualifiedNameParser.NameParts getTableName(final Table table) {
        return new QualifiedNameParser.NameParts(Identifier.toIdentifier(table.getCatalog(), table.isCatalogQuoted()), Identifier.toIdentifier(table.getSchema(), table.isSchemaQuoted()), table.getNameIdentifier());
    }
}
