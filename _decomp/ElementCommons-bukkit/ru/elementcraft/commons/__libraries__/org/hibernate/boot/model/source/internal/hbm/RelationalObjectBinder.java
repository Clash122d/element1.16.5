// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.CheckConstraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.DerivedValueSource;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ColumnSource;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.RelationalValueSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;

public class RelationalObjectBinder
{
    private final Database database;
    private final PhysicalNamingStrategy physicalNamingStrategy;
    
    public RelationalObjectBinder(final MetadataBuildingContext buildingContext) {
        this.database = buildingContext.getMetadataCollector().getDatabase();
        this.physicalNamingStrategy = buildingContext.getBuildingOptions().getPhysicalNamingStrategy();
    }
    
    public void bindColumnOrFormula(final MappingDocument sourceDocument, final RelationalValueSource relationalValueSource, final SimpleValue simpleValue, final boolean areColumnsNullableByDefault, final ColumnNamingDelegate columnNamingDelegate) {
        this.bindColumnsAndFormulas(sourceDocument, Collections.singletonList(relationalValueSource), simpleValue, areColumnsNullableByDefault, columnNamingDelegate);
    }
    
    public void bindColumns(final MappingDocument sourceDocument, final List<ColumnSource> columnSources, final SimpleValue simpleValue, final boolean areColumnsNullableByDefault, final ColumnNamingDelegate columnNamingDelegate) {
        for (final ColumnSource columnSource : columnSources) {
            this.bindColumn(sourceDocument, columnSource, simpleValue, areColumnsNullableByDefault, columnNamingDelegate);
        }
    }
    
    public void bindColumnsAndFormulas(final MappingDocument sourceDocument, final List<RelationalValueSource> relationalValueSources, final SimpleValue simpleValue, final boolean areColumnsNullableByDefault, final ColumnNamingDelegate columnNamingDelegate) {
        for (final RelationalValueSource relationalValueSource : relationalValueSources) {
            if (relationalValueSource instanceof ColumnSource) {
                final ColumnSource columnSource = (ColumnSource)relationalValueSource;
                this.bindColumn(sourceDocument, columnSource, simpleValue, areColumnsNullableByDefault, columnNamingDelegate);
            }
            else {
                final DerivedValueSource formulaSource = (DerivedValueSource)relationalValueSource;
                simpleValue.addFormula(new Formula(formulaSource.getExpression()));
            }
        }
    }
    
    public void bindColumn(final MappingDocument sourceDocument, final ColumnSource columnSource, final SimpleValue simpleValue, final boolean areColumnsNullableByDefault, final ColumnNamingDelegate columnNamingDelegate) {
        final Table table = simpleValue.getTable();
        final Column column = new Column();
        column.setValue(simpleValue);
        Identifier logicalName;
        if (StringHelper.isNotEmpty(columnSource.getName())) {
            logicalName = this.database.toIdentifier(columnSource.getName());
        }
        else {
            logicalName = columnNamingDelegate.determineImplicitName(sourceDocument);
        }
        final Identifier physicalName = this.physicalNamingStrategy.toPhysicalColumnName(logicalName, this.database.getJdbcEnvironment());
        column.setName(physicalName.render(this.database.getDialect()));
        if (table != null) {
            table.addColumn(column);
            sourceDocument.getMetadataCollector().addColumnNameBinding(table, logicalName, column);
        }
        if (columnSource.getSizeSource() != null) {
            if (columnSource.getSizeSource().getLength() != null) {
                column.setLength(columnSource.getSizeSource().getLength());
            }
            final Integer precision = columnSource.getSizeSource().getPrecision();
            if (precision != null && precision > 0) {
                column.setPrecision(precision);
                column.setScale(columnSource.getSizeSource().getScale());
            }
        }
        column.setNullable(interpretNullability(columnSource.isNullable(), areColumnsNullableByDefault));
        column.setUnique(columnSource.isUnique());
        if (columnSource.isUnique() && table != null) {
            table.createUniqueKey(column, simpleValue.getBuildingContext());
        }
        final String checkCondition = columnSource.getCheckCondition();
        if (checkCondition != null) {
            column.addCheckConstraint(new CheckConstraint(checkCondition));
        }
        column.setDefaultValue(columnSource.getDefaultValue());
        column.setSqlType(columnSource.getSqlType());
        column.setComment(columnSource.getComment());
        column.setCustomRead(columnSource.getReadFragment());
        column.setCustomWrite(columnSource.getWriteFragment());
        simpleValue.addColumn(column);
        if (table != null) {
            for (final String name : columnSource.getIndexConstraintNames()) {
                table.getOrCreateIndex(name).addColumn(column);
            }
            for (final String name : columnSource.getUniqueKeyConstraintNames()) {
                table.getOrCreateUniqueKey(name).addColumn(column);
            }
        }
    }
    
    private static boolean interpretNullability(final TruthValue nullable, final boolean areColumnsNullableByDefault) {
        if (nullable == null || nullable == TruthValue.UNKNOWN) {
            return areColumnsNullableByDefault;
        }
        return nullable == TruthValue.TRUE;
    }
    
    public void bindFormulas(final MappingDocument sourceDocument, final List<DerivedValueSource> formulaSources, final OneToOne oneToOneBinding) {
        for (final DerivedValueSource formulaSource : formulaSources) {
            oneToOneBinding.addFormula(new Formula(formulaSource.getExpression()));
        }
    }
    
    public interface ColumnNamingDelegate
    {
        Identifier determineImplicitName(final LocalMetadataBuildingContext p0);
    }
}
