// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import java.util.Locale;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.CheckConstraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Constraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SqlTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;

class ColumnDefinitions
{
    static boolean hasMatchingType(final Column column, final ColumnInformation columnInformation, final Metadata metadata, final Dialect dialect) {
        final boolean typesMatch = dialect.equivalentTypes(column.getSqlTypeCode(metadata), columnInformation.getTypeCode()) || normalize(stripArgs(column.getSqlType(metadata))).equals(normalize(columnInformation.getTypeName()));
        if (typesMatch) {
            return true;
        }
        final JdbcType jdbcType = dialect.resolveSqlTypeDescriptor(columnInformation.getTypeName(), columnInformation.getTypeCode(), columnInformation.getColumnSize(), columnInformation.getDecimalDigits(), metadata.getDatabase().getTypeConfiguration().getJdbcTypeRegistry());
        return dialect.equivalentTypes(column.getSqlTypeCode(metadata), jdbcType.getDefaultSqlTypeCode());
    }
    
    static boolean hasMatchingLength(final Column column, final ColumnInformation columnInformation, final Metadata metadata, final Dialect dialect) {
        if (!column.getSqlType(metadata).contains("(")) {
            return true;
        }
        final int sqlType = columnInformation.getTypeCode();
        if (SqlTypes.isStringType(sqlType)) {
            final int actualLength = columnInformation.getColumnSize();
            final Size size = column.getColumnSize(dialect, metadata);
            final Long requiredLength = size.getLength();
            return requiredLength == null || requiredLength == actualLength;
        }
        if (SqlTypes.isNumericOrDecimal(sqlType)) {
            final int actualPrecision = columnInformation.getColumnSize();
            final int actualScale = columnInformation.getDecimalDigits();
            final Size size2 = column.getColumnSize(dialect, metadata);
            final Integer requiredPrecision = size2.getPrecision();
            final Integer requiredScale = size2.getScale();
            return requiredPrecision == null || requiredScale == null || (requiredScale == actualScale && requiredPrecision == actualPrecision);
        }
        return true;
    }
    
    static String getFullColumnDeclaration(final Column column, final Table table, final Metadata metadata, final Dialect dialect, final SqlStringGenerationContext context) {
        final StringBuilder definition = new StringBuilder();
        appendColumn(definition, column, table, metadata, dialect, context);
        return definition.toString();
    }
    
    static String getColumnDefinition(final Column column, final Metadata metadata, final Dialect dialect) {
        final StringBuilder definition = new StringBuilder();
        appendColumnDefinition(definition, column, metadata, dialect);
        appendComment(definition, column, dialect);
        return definition.toString();
    }
    
    static void appendColumn(final StringBuilder statement, final Column column, final Table table, final Metadata metadata, final Dialect dialect, final SqlStringGenerationContext context) {
        statement.append(column.getQuotedName(dialect));
        appendColumnDefinition(statement, column, metadata, dialect);
        appendComment(statement, column, dialect);
        appendConstraints(statement, column, table, dialect, context);
    }
    
    private static void appendConstraints(final StringBuilder definition, final Column column, final Table table, final Dialect dialect, final SqlStringGenerationContext context) {
        if (column.isUnique() && !table.isPrimaryKey(column)) {
            final String uniqueKeyName = column.getUniqueKeyName();
            final String keyName = (uniqueKeyName == null) ? Constraint.generateName("UK_", table, column) : uniqueKeyName;
            final UniqueKey uniqueKey = table.getOrCreateUniqueKey(keyName);
            uniqueKey.addColumn(column);
            definition.append(dialect.getUniqueDelegate().getColumnDefinitionUniquenessFragment(column, context));
        }
        if (dialect.supportsColumnCheck()) {
            final List<CheckConstraint> checkConstraints = column.getCheckConstraints();
            final long anonConstraints = checkConstraints.stream().filter(CheckConstraint::isAnonymous).count();
            if (anonConstraints == 1L) {
                for (final CheckConstraint constraint : checkConstraints) {
                    definition.append(constraint.constraintString());
                }
            }
            else {
                boolean first = true;
                for (final CheckConstraint constraint2 : checkConstraints) {
                    if (constraint2.isAnonymous()) {
                        if (first) {
                            definition.append(" check (");
                            first = false;
                        }
                        else {
                            definition.append(" and ");
                        }
                        definition.append(constraint2.getConstraintInParens());
                    }
                }
                if (!first) {
                    definition.append(")");
                }
                for (final CheckConstraint constraint2 : checkConstraints) {
                    if (constraint2.isNamed()) {
                        definition.append(constraint2.constraintString());
                    }
                }
            }
        }
    }
    
    private static void appendComment(final StringBuilder definition, final Column column, final Dialect dialect) {
        final String columnComment = column.getComment();
        if (columnComment != null) {
            definition.append(dialect.getColumnComment(columnComment));
        }
    }
    
    private static void appendColumnDefinition(final StringBuilder definition, final Column column, final Metadata metadata, final Dialect dialect) {
        if (column.isIdentity()) {
            if (dialect.getIdentityColumnSupport().hasDataTypeInIdentityColumn()) {
                definition.append(' ').append(column.getSqlType(metadata));
            }
            final String identityColumnString = dialect.getIdentityColumnSupport().getIdentityColumnString(column.getSqlTypeCode(metadata));
            definition.append(' ').append(identityColumnString);
        }
        else {
            final String columnType = column.getSqlType(metadata);
            if (column.getGeneratedAs() == null || dialect.hasDataTypeBeforeGeneratedAs()) {
                definition.append(' ').append(columnType);
            }
            final String collation = column.getCollation();
            if (collation != null) {
                definition.append(" collate ").append(dialect.quoteCollation(collation));
            }
            final String defaultValue = column.getDefaultValue();
            if (defaultValue != null) {
                definition.append(" default ").append(defaultValue);
            }
            final String generatedAs = column.getGeneratedAs();
            if (generatedAs != null) {
                definition.append(dialect.generatedAs(generatedAs));
            }
            if (column.isNullable()) {
                definition.append(dialect.getNullColumnString(columnType));
            }
            else {
                definition.append(" not null");
            }
        }
    }
    
    private static String normalize(final String typeName) {
        if (typeName == null) {
            return null;
        }
        final String lowerCase;
        final String lowercaseTypeName = lowerCase = typeName.toLowerCase(Locale.ROOT);
        switch (lowerCase) {
            case "int": {
                return "integer";
            }
            case "character": {
                return "char";
            }
            case "character varying": {
                return "varchar";
            }
            case "binary varying": {
                return "varbinary";
            }
            case "character large object": {
                return "clob";
            }
            case "binary large object": {
                return "blob";
            }
            case "interval second": {
                return "interval";
            }
            case "double precision": {
                return "double";
            }
            default: {
                return lowercaseTypeName;
            }
        }
    }
    
    private static String stripArgs(final String typeExpression) {
        if (typeExpression == null) {
            return null;
        }
        final int i = typeExpression.indexOf(40);
        return (i > 0) ? typeExpression.substring(0, i).trim() : typeExpression;
    }
}
