// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DiscriminatorFormula;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorColumn;

public class AnnotatedDiscriminatorColumn extends AnnotatedColumn
{
    public static final String DEFAULT_DISCRIMINATOR_COLUMN_NAME = "DTYPE";
    public static final String DEFAULT_DISCRIMINATOR_TYPE = "string";
    private static final long DEFAULT_DISCRIMINATOR_LENGTH = 31L;
    private String discriminatorTypeName;
    
    public AnnotatedDiscriminatorColumn(final String defaultColumnName) {
        this.setLogicalColumnName(defaultColumnName);
        this.setNullable(false);
        this.setDiscriminatorTypeName("string");
        this.setLength(31L);
    }
    
    public String getDiscriminatorTypeName() {
        return this.discriminatorTypeName;
    }
    
    public void setDiscriminatorTypeName(final String discriminatorTypeName) {
        this.discriminatorTypeName = discriminatorTypeName;
    }
    
    public static AnnotatedDiscriminatorColumn buildDiscriminatorColumn(final DiscriminatorColumn discriminatorColumn, final DiscriminatorFormula discriminatorFormula, final Column columnOverride, final String defaultColumnName, final MetadataBuildingContext context) {
        final AnnotatedColumns parent = new AnnotatedColumns();
        parent.setBuildingContext(context);
        final AnnotatedDiscriminatorColumn column = new AnnotatedDiscriminatorColumn(defaultColumnName);
        DiscriminatorType discriminatorType;
        if (discriminatorFormula != null) {
            final DiscriminatorType type = discriminatorFormula.discriminatorType();
            if (type == DiscriminatorType.STRING) {
                discriminatorType = ((discriminatorColumn == null) ? type : discriminatorColumn.discriminatorType());
            }
            else {
                discriminatorType = type;
            }
            column.setImplicit(false);
            column.setFormula(discriminatorFormula.value());
        }
        else if (discriminatorColumn != null) {
            discriminatorType = discriminatorColumn.discriminatorType();
            column.setImplicit(false);
            if (!discriminatorColumn.columnDefinition().isEmpty()) {
                column.setSqlType(discriminatorColumn.columnDefinition());
            }
            if (!discriminatorColumn.name().isEmpty()) {
                column.setLogicalColumnName(discriminatorColumn.name());
            }
            column.setNullable(false);
        }
        else {
            discriminatorType = DiscriminatorType.STRING;
            column.setImplicit(true);
        }
        if (columnOverride != null) {
            column.setLogicalColumnName(columnOverride.name());
            if (!columnOverride.columnDefinition().isEmpty()) {
                column.setSqlType(columnOverride.columnDefinition());
            }
        }
        setDiscriminatorType(discriminatorType, discriminatorColumn, columnOverride, column);
        column.setParent(parent);
        column.bind();
        return column;
    }
    
    private static void setDiscriminatorType(final DiscriminatorType type, final DiscriminatorColumn discriminatorColumn, final Column columnOverride, final AnnotatedDiscriminatorColumn column) {
        if (type == null) {
            column.setDiscriminatorTypeName("string");
        }
        else {
            switch (type) {
                case CHAR: {
                    column.setDiscriminatorTypeName("character");
                    column.setImplicit(false);
                    column.setLength(1L);
                    break;
                }
                case INTEGER: {
                    column.setDiscriminatorTypeName("integer");
                    column.setImplicit(false);
                    break;
                }
                case STRING: {
                    column.setDiscriminatorTypeName("string");
                    if (columnOverride != null) {
                        column.setLength((long)columnOverride.length());
                        break;
                    }
                    if (discriminatorColumn != null) {
                        column.setLength((long)discriminatorColumn.length());
                        break;
                    }
                    break;
                }
                default: {
                    throw new AssertionFailure("Unknown discriminator type: " + type);
                }
            }
        }
    }
}
