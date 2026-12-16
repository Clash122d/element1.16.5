// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Template;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcTypeNameMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal.AliasConstantsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import java.io.Serializable;

public class Column implements Selectable, Serializable, Cloneable, ColumnTypeInformation
{
    private Long length;
    private Integer precision;
    private Integer scale;
    private Integer temporalPrecision;
    private Integer arrayLength;
    private Value value;
    private int typeIndex;
    private String name;
    private boolean nullable;
    private boolean unique;
    private String uniqueKeyName;
    private String sqlTypeName;
    private Integer sqlTypeCode;
    private Boolean sqlTypeLob;
    private boolean quoted;
    private boolean explicit;
    int uniqueInteger;
    private boolean identity;
    private String comment;
    private String defaultValue;
    private String generatedAs;
    private String assignmentExpression;
    private String customWrite;
    private String customRead;
    private Size columnSize;
    private String collation;
    private List<CheckConstraint> checkConstraints;
    
    public Column() {
        this.nullable = true;
        this.checkConstraints = new ArrayList<CheckConstraint>();
    }
    
    public Column(final String columnName) {
        this.nullable = true;
        this.checkConstraints = new ArrayList<CheckConstraint>();
        this.setName(columnName);
    }
    
    public Long getLength() {
        return this.length;
    }
    
    public void setLength(final Long length) {
        this.length = length;
    }
    
    public void setLength(final Integer length) {
        this.length = (long)length;
    }
    
    public Integer getArrayLength() {
        return this.arrayLength;
    }
    
    public void setArrayLength(final Integer arrayLength) {
        this.arrayLength = arrayLength;
    }
    
    public Value getValue() {
        return this.value;
    }
    
    public void setValue(final Value value) {
        this.value = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        if (isQuoted(name)) {
            this.quoted = true;
            this.name = name.substring(1, name.length() - 1);
        }
        else {
            this.name = name;
        }
    }
    
    @Internal
    public Identifier getNameIdentifier(final MetadataBuildingContext buildingContext) {
        return buildingContext.getMetadataCollector().getDatabase().toIdentifier(this.getQuotedName());
    }
    
    public boolean isExplicit() {
        return this.explicit;
    }
    
    public void setExplicit(final boolean explicit) {
        this.explicit = explicit;
    }
    
    public boolean isIdentity() {
        return this.identity;
    }
    
    public void setIdentity(final boolean identity) {
        this.identity = identity;
    }
    
    private static boolean isQuoted(final String name) {
        return name != null && name.length() >= 2 && isOpenQuote(name.charAt(0)) && isCloseQuote(name.charAt(name.length() - 1));
    }
    
    private static boolean isOpenQuote(final char ch) {
        return "`\"[".indexOf(ch) > -1;
    }
    
    private static boolean isCloseQuote(final char ch) {
        return "`\"]".indexOf(ch) > -1;
    }
    
    public String getQuotedName() {
        return StringHelper.safeInterning(this.quoted ? ("`" + this.name) : this.name);
    }
    
    public String getQuotedName(final Dialect dialect) {
        return StringHelper.safeInterning(this.quoted ? (dialect.openQuote() + this.name + dialect.closeQuote()) : this.name);
    }
    
    @Override
    public String getAlias(final Dialect dialect) {
        final int lastLetter = StringHelper.lastIndexOfLetter(this.name);
        final String suffix = AliasConstantsHelper.get(this.uniqueInteger);
        String alias = this.name.toLowerCase(Locale.ROOT);
        if (lastLetter == -1) {
            alias = "column";
        }
        else if (alias.length() > lastLetter + 1) {
            alias = alias.substring(0, lastLetter + 1);
        }
        final boolean useRawName = this.name.length() + suffix.length() <= dialect.getMaxAliasLength() && !this.quoted && !this.name.equalsIgnoreCase(dialect.rowId(null));
        if (!useRawName) {
            if (suffix.length() >= dialect.getMaxAliasLength()) {
                throw new MappingException(String.format("Unique suffix [%s] length must be less than maximum [%d]", suffix, dialect.getMaxAliasLength()));
            }
            if (alias.length() + suffix.length() > dialect.getMaxAliasLength()) {
                alias = alias.substring(0, dialect.getMaxAliasLength() - suffix.length());
            }
        }
        return alias + suffix;
    }
    
    @Override
    public String getAlias(final Dialect dialect, final Table table) {
        return StringHelper.safeInterning(this.getAlias(dialect) + AliasConstantsHelper.get(table.getUniqueInteger()));
    }
    
    public boolean isNullable() {
        return this.nullable;
    }
    
    public void setNullable(final boolean nullable) {
        this.nullable = nullable;
    }
    
    public int getTypeIndex() {
        return this.typeIndex;
    }
    
    public void setTypeIndex(final int typeIndex) {
        this.typeIndex = typeIndex;
    }
    
    public boolean isUnique() {
        return this.unique;
    }
    
    @Override
    public int hashCode() {
        return this.isQuoted() ? this.name.hashCode() : this.name.toLowerCase(Locale.ROOT).hashCode();
    }
    
    @Override
    public boolean equals(final Object object) {
        return object instanceof Column && this.equals((Column)object);
    }
    
    public boolean equals(final Column column) {
        return column != null && ((this != column && !this.isQuoted()) ? this.name.equalsIgnoreCase(column.name) : this.name.equals(column.name));
    }
    
    public int getSqlTypeCode(final Mapping mapping) throws MappingException {
        if (this.sqlTypeCode == null) {
            final Type type = this.getValue().getType();
            int[] sqlTypeCodes;
            try {
                sqlTypeCodes = type.getSqlTypeCodes(mapping);
            }
            catch (final Exception cause) {
                throw new MappingException(String.format(Locale.ROOT, "Unable to resolve JDBC type code for column '%s' of table '%s'", this.getName(), this.getValue().getTable().getName()), cause);
            }
            final int index = this.getTypeIndex();
            if (index >= sqlTypeCodes.length) {
                throw new MappingException(String.format(Locale.ROOT, "Unable to resolve JDBC type code for column '%s' of table '%s'", this.getName(), this.getValue().getTable().getName()));
            }
            this.sqlTypeCode = sqlTypeCodes[index];
        }
        return this.sqlTypeCode;
    }
    
    private String getSqlTypeName(final DdlTypeRegistry ddlTypeRegistry, final Dialect dialect, final Mapping mapping) {
        if (this.sqlTypeName == null) {
            final int typeCode = this.getSqlTypeCode(mapping);
            final DdlType descriptor = ddlTypeRegistry.getDescriptor(typeCode);
            if (descriptor == null) {
                throw new MappingException(String.format(Locale.ROOT, "Unable to determine SQL type name for column '%s' of table '%s' because there is no type mapping for org.hibernate.type.SqlTypes code: %s (%s)", this.getName(), this.getValue().getTable().getName(), typeCode, JdbcTypeNameMapper.getTypeName(typeCode)));
            }
            try {
                final Size size = this.getColumnSize(dialect, mapping);
                this.sqlTypeName = descriptor.getTypeName(size, getUnderlyingType(mapping, this.getValue().getType(), this.typeIndex), ddlTypeRegistry);
                this.sqlTypeLob = descriptor.isLob(size);
            }
            catch (final Exception cause) {
                throw new MappingException(String.format(Locale.ROOT, "Unable to determine SQL type name for column '%s' of table '%s': %s", this.getName(), this.getValue().getTable().getName(), cause.getMessage()), cause);
            }
        }
        return this.sqlTypeName;
    }
    
    private static Type getUnderlyingType(final Mapping mapping, final Type type, final int typeIndex) {
        if (type instanceof ComponentType) {
            final ComponentType componentType = (ComponentType)type;
            int cols = 0;
            for (final Type subtype : componentType.getSubtypes()) {
                final int columnSpan = subtype.getColumnSpan(mapping);
                if (cols + columnSpan > typeIndex) {
                    return getUnderlyingType(mapping, subtype, typeIndex - cols);
                }
                cols += columnSpan;
            }
            throw new IndexOutOfBoundsException();
        }
        if (type instanceof EntityType) {
            final EntityType entityType = (EntityType)type;
            final Type idType = entityType.getIdentifierOrUniqueKeyType(mapping);
            return getUnderlyingType(mapping, idType, typeIndex);
        }
        return type;
    }
    
    public Integer getSqlTypeCode() {
        return this.sqlTypeCode;
    }
    
    public void setSqlTypeCode(final Integer typeCode) {
        if (this.sqlTypeCode != null && !Objects.equals(this.sqlTypeCode, typeCode)) {
            throw new AssertionFailure("conflicting type codes");
        }
        this.sqlTypeCode = typeCode;
    }
    
    public String getSqlType(final Metadata mapping) {
        final Database database = mapping.getDatabase();
        return this.getSqlTypeName(database.getTypeConfiguration().getDdlTypeRegistry(), database.getDialect(), mapping);
    }
    
    @Deprecated(since = "6.2")
    public String getSqlType(final TypeConfiguration typeConfiguration, final Dialect dialect, final Mapping mapping) {
        return this.getSqlTypeName(typeConfiguration.getDdlTypeRegistry(), dialect, mapping);
    }
    
    @Override
    public String getTypeName() {
        return this.sqlTypeName;
    }
    
    @Override
    public TruthValue getNullable() {
        return this.nullable ? TruthValue.TRUE : TruthValue.FALSE;
    }
    
    @Override
    public int getTypeCode() {
        return (this.sqlTypeCode == null) ? 1111 : this.sqlTypeCode;
    }
    
    @Override
    public int getColumnSize() {
        if (this.length == null) {
            return (this.precision == null) ? 0 : this.precision;
        }
        return this.length.intValue();
    }
    
    @Override
    public int getDecimalDigits() {
        return (this.scale == null) ? 0 : this.scale;
    }
    
    public Size getColumnSize(final Dialect dialect, final Mapping mapping) {
        if (this.columnSize == null) {
            this.columnSize = this.calculateColumnSize(dialect, mapping);
        }
        return this.columnSize;
    }
    
    Size calculateColumnSize(final Dialect dialect, final Mapping mapping) {
        Type type = this.getValue().getType();
        Long lengthToUse = this.getLength();
        Integer precisionToUse = this.getPrecision();
        Integer scaleToUse = this.getScale();
        if (type instanceof EntityType) {
            type = this.getTypeForEntityValue(mapping, type, this.getTypeIndex());
        }
        if (type instanceof ComponentType) {
            type = this.getTypeForComponentValue(mapping, type, this.getTypeIndex());
        }
        if (type instanceof BasicType) {
            final BasicType<?> basicType = (BasicType<?>)type;
            if (JavaTypeHelper.isTemporal(basicType.getExpressibleJavaType())) {
                precisionToUse = this.getTemporalPrecision();
                lengthToUse = null;
                scaleToUse = null;
            }
        }
        if (type == null) {
            throw new AssertionFailure("no typing information available to determine column size");
        }
        final JdbcMapping jdbcMapping = (JdbcMapping)type;
        final Size size = dialect.getSizeStrategy().resolveSize(jdbcMapping.getJdbcType(), jdbcMapping.getJdbcJavaType(), precisionToUse, scaleToUse, lengthToUse);
        size.setArrayLength(this.arrayLength);
        return size;
    }
    
    private Type getTypeForComponentValue(final Mapping mapping, final Type type, final int typeIndex) {
        final Type[] subtypes = ((ComponentType)type).getSubtypes();
        int typeStartIndex = 0;
        final Type[] array = subtypes;
        final int length = array.length;
        int i = 0;
        while (i < length) {
            final Type subtype = array[i];
            final int columnSpan = subtype.getColumnSpan(mapping);
            if (typeStartIndex + columnSpan > typeIndex) {
                final int subtypeIndex = typeIndex - typeStartIndex;
                if (subtype instanceof EntityType) {
                    return this.getTypeForEntityValue(mapping, subtype, subtypeIndex);
                }
                if (subtype instanceof ComponentType) {
                    return this.getTypeForComponentValue(mapping, subtype, subtypeIndex);
                }
                if (subtypeIndex == 0) {
                    return subtype;
                }
                break;
            }
            else {
                typeStartIndex += columnSpan;
                ++i;
            }
        }
        throw new MappingException(String.format(Locale.ROOT, "Unable to resolve Hibernate type for column '%s' of table '%s'", this.getName(), this.getValue().getTable().getName()));
    }
    
    private Type getTypeForEntityValue(final Mapping mapping, final Type type, final int typeIndex) {
        int index = 0;
        if (type instanceof EntityType) {
            final EntityType entityType = (EntityType)type;
            return this.getTypeForEntityValue(mapping, entityType.getIdentifierOrUniqueKeyType(mapping), typeIndex);
        }
        if (type instanceof ComponentType) {
            for (final Type subtype : ((ComponentType)type).getSubtypes()) {
                final Type result = this.getTypeForEntityValue(mapping, subtype, typeIndex - index);
                if (result != null) {
                    return result;
                }
                index += subtype.getColumnSpan(mapping);
            }
            return null;
        }
        if (typeIndex == 0) {
            return type;
        }
        return null;
    }
    
    public String getSqlType() {
        return this.sqlTypeName;
    }
    
    public void setSqlType(final String typeName) {
        if (this.sqlTypeName != null && !Objects.equals(this.sqlTypeName, typeName)) {
            throw new AssertionFailure("conflicting type names");
        }
        this.sqlTypeName = typeName;
    }
    
    public boolean isSqlTypeLob() {
        return this.sqlTypeLob != null && this.sqlTypeLob;
    }
    
    public boolean isSqlTypeLob(final Metadata mapping) {
        final Database database = mapping.getDatabase();
        final DdlTypeRegistry ddlTypeRegistry = database.getTypeConfiguration().getDdlTypeRegistry();
        final Dialect dialect = database.getDialect();
        if (this.sqlTypeLob == null) {
            try {
                final int typeCode = this.getSqlTypeCode(mapping);
                final DdlType descriptor = ddlTypeRegistry.getDescriptor(typeCode);
                if (descriptor == null) {
                    this.sqlTypeLob = JdbcType.isLob(typeCode);
                }
                else {
                    final Size size = this.getColumnSize(dialect, mapping);
                    this.sqlTypeLob = descriptor.isLob(size);
                }
            }
            catch (final MappingException cause) {
                throw cause;
            }
            catch (final Exception cause2) {
                throw new MappingException(String.format(Locale.ROOT, "Unable to determine SQL type name for column '%s' of table '%s'", this.getName(), this.getValue().getTable().getName()), cause2);
            }
        }
        return this.sqlTypeLob;
    }
    
    public void setUnique(final boolean unique) {
        this.unique = unique;
    }
    
    public String getUniqueKeyName() {
        return this.uniqueKeyName;
    }
    
    public void setUniqueKeyName(final String keyName) {
        this.uniqueKeyName = keyName;
    }
    
    public boolean isQuoted() {
        return this.quoted;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getName();
    }
    
    public void addCheckConstraint(final CheckConstraint checkConstraint) {
        if (!this.checkConstraints.contains(checkConstraint)) {
            this.checkConstraints.add(checkConstraint);
        }
    }
    
    public List<CheckConstraint> getCheckConstraints() {
        return Collections.unmodifiableList((List<? extends CheckConstraint>)this.checkConstraints);
    }
    
    @Deprecated(since = "6.2")
    public String getCheckConstraint() {
        if (this.checkConstraints.isEmpty()) {
            return null;
        }
        if (this.checkConstraints.size() > 1) {
            throw new IllegalStateException("column has multiple check constraints");
        }
        return this.checkConstraints.get(0).getConstraint();
    }
    
    @Deprecated(since = "6.2")
    public void setCheckConstraint(final String constraint) {
        if (constraint != null) {
            if (!this.checkConstraints.isEmpty()) {
                throw new IllegalStateException("column already has a check constraint");
            }
            this.checkConstraints.add(new CheckConstraint(constraint));
        }
    }
    
    public boolean hasCheckConstraint() {
        return !this.checkConstraints.isEmpty();
    }
    
    @Deprecated(since = "6.2")
    public String checkConstraint() {
        if (this.checkConstraints.isEmpty()) {
            return null;
        }
        if (this.checkConstraints.size() > 1) {
            throw new IllegalStateException("column has multiple check constraints");
        }
        return this.checkConstraints.get(0).constraintString();
    }
    
    @Override
    public String getTemplate(final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry registry) {
        return StringHelper.safeInterning(this.hasCustomRead() ? Template.renderTransformerReadFragment(this.customRead, this.getQuotedName(dialect)) : ("$PlaceHolder$." + this.getQuotedName(dialect)));
    }
    
    public boolean hasCustomRead() {
        return this.customRead != null;
    }
    
    public String getReadExpr(final Dialect dialect) {
        return this.hasCustomRead() ? this.customRead : this.getQuotedName(dialect);
    }
    
    @Override
    public String getWriteExpr() {
        return (this.customWrite != null && this.customWrite.length() > 0) ? this.customWrite : "?";
    }
    
    @Override
    public boolean isFormula() {
        return false;
    }
    
    @Override
    public String getText(final Dialect dialect) {
        return (this.assignmentExpression != null) ? this.assignmentExpression : this.getQuotedName(dialect);
    }
    
    @Override
    public String getText() {
        return (this.assignmentExpression != null) ? this.assignmentExpression : this.getName();
    }
    
    @Override
    public String getCustomReadExpression() {
        return this.customRead;
    }
    
    @Override
    public String getCustomWriteExpression() {
        return this.customWrite;
    }
    
    public Integer getPrecision() {
        return this.precision;
    }
    
    public void setPrecision(final Integer precision) {
        this.precision = precision;
    }
    
    public Integer getScale() {
        return this.scale;
    }
    
    public void setScale(final Integer scale) {
        this.scale = scale;
    }
    
    public Integer getTemporalPrecision() {
        return this.temporalPrecision;
    }
    
    public void setTemporalPrecision(final Integer temporalPrecision) {
        this.temporalPrecision = temporalPrecision;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    public String getCollation() {
        return this.collation;
    }
    
    public void setCollation(final String collation) {
        this.collation = collation;
    }
    
    public String getDefaultValue() {
        return this.defaultValue;
    }
    
    public void setDefaultValue(final String defaultValue) {
        this.defaultValue = defaultValue;
    }
    
    public String getGeneratedAs() {
        return this.generatedAs;
    }
    
    public void setGeneratedAs(final String generatedAs) {
        this.generatedAs = generatedAs;
    }
    
    public String getAssignmentExpression() {
        return this.assignmentExpression;
    }
    
    public void setAssignmentExpression(final String assignmentExpression) {
        this.assignmentExpression = assignmentExpression;
    }
    
    public String getCustomWrite() {
        return this.customWrite;
    }
    
    public void setCustomWrite(final String customWrite) {
        this.customWrite = StringHelper.safeInterning(customWrite);
    }
    
    public String getCustomRead() {
        return this.customRead;
    }
    
    public void setResolvedCustomRead(final String customRead) {
        assert !StringHelper.isEmpty(customRead.trim());
        this.customRead = StringHelper.safeInterning(customRead);
    }
    
    public void setCustomRead(final String customRead) {
        this.customRead = StringHelper.safeInterning(StringHelper.nullIfEmpty(customRead));
    }
    
    public String getCanonicalName() {
        return this.quoted ? this.name : this.name.toLowerCase(Locale.ROOT);
    }
    
    public Column clone() {
        final Column copy = new Column();
        copy.length = this.length;
        copy.precision = this.precision;
        copy.scale = this.scale;
        copy.arrayLength = this.arrayLength;
        copy.value = this.value;
        copy.typeIndex = this.typeIndex;
        copy.name = this.name;
        copy.quoted = this.quoted;
        copy.nullable = this.nullable;
        copy.unique = this.unique;
        copy.uniqueKeyName = this.uniqueKeyName;
        copy.sqlTypeName = this.sqlTypeName;
        copy.sqlTypeCode = this.sqlTypeCode;
        copy.uniqueInteger = this.uniqueInteger;
        copy.checkConstraints = this.checkConstraints;
        copy.comment = this.comment;
        copy.defaultValue = this.defaultValue;
        copy.generatedAs = this.generatedAs;
        copy.assignmentExpression = this.assignmentExpression;
        copy.customRead = this.customRead;
        copy.customWrite = this.customWrite;
        copy.columnSize = this.columnSize;
        return copy;
    }
}
