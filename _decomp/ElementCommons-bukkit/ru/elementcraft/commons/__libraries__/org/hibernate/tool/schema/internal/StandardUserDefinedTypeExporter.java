// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;

public class StandardUserDefinedTypeExporter implements Exporter<UserDefinedType>
{
    protected final Dialect dialect;
    
    public StandardUserDefinedTypeExporter(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String[] getSqlCreateStrings(final UserDefinedType userDefinedType, final Metadata metadata, final SqlStringGenerationContext context) {
        if (userDefinedType instanceof UserDefinedObjectType) {
            return this.getSqlCreateStrings((UserDefinedObjectType)userDefinedType, metadata, context);
        }
        if (userDefinedType instanceof UserDefinedArrayType) {
            return this.getSqlCreateStrings((UserDefinedArrayType)userDefinedType, metadata, context);
        }
        throw new IllegalArgumentException("Unsupported user-defined type: " + userDefinedType);
    }
    
    public String[] getSqlCreateStrings(final UserDefinedObjectType userDefinedType, final Metadata metadata, final SqlStringGenerationContext context) {
        final QualifiedName typeName = new QualifiedNameParser.NameParts(Identifier.toIdentifier(userDefinedType.getCatalog(), userDefinedType.isCatalogQuoted()), Identifier.toIdentifier(userDefinedType.getSchema(), userDefinedType.isSchemaQuoted()), userDefinedType.getNameIdentifier());
        try {
            final String formattedTypeName = context.format(typeName);
            final StringBuilder buf = new StringBuilder("create type ").append(formattedTypeName).append(" as ").append(this.dialect.getCreateUserDefinedTypeKindString()).append('(');
            boolean isFirst = true;
            for (final Column col : userDefinedType.getColumns()) {
                if (isFirst) {
                    isFirst = false;
                }
                else {
                    buf.append(", ");
                }
                final String colName = col.getQuotedName(this.dialect);
                buf.append(colName);
                buf.append(' ').append(col.getSqlType(metadata));
            }
            buf.append(')');
            this.applyUserDefinedTypeExtensionsString(buf);
            final List<String> sqlStrings = new ArrayList<String>();
            sqlStrings.add(buf.toString());
            this.applyComments(userDefinedType, formattedTypeName, sqlStrings);
            return sqlStrings.toArray(StringHelper.EMPTY_STRINGS);
        }
        catch (final Exception e) {
            throw new MappingException("Error creating SQL create commands for UDT : " + typeName, (Throwable)e);
        }
    }
    
    public String[] getSqlCreateStrings(final UserDefinedArrayType userDefinedType, final Metadata metadata, final SqlStringGenerationContext context) {
        throw new IllegalArgumentException("Exporter does not support name array types. Can't generate create strings for: " + userDefinedType);
    }
    
    protected void applyComments(final UserDefinedObjectType udt, final String formattedTypeName, final List<String> sqlStrings) {
        if (this.dialect.supportsCommentOn()) {
            if (udt.getComment() != null) {
                sqlStrings.add("comment on type " + formattedTypeName + " is '" + udt.getComment());
            }
            for (Column column : udt.getColumns()) {
                final String columnComment = column.getComment();
                if (columnComment != null) {
                    sqlStrings.add("comment on column " + formattedTypeName + "." + column.getQuotedName(this.dialect) + " is '" + columnComment);
                }
            }
        }
    }
    
    protected void applyUserDefinedTypeExtensionsString(final StringBuilder buf) {
        buf.append(this.dialect.getCreateUserDefinedTypeExtensionsString());
    }
    
    @Override
    public String[] getSqlDropStrings(final UserDefinedType userDefinedType, final Metadata metadata, final SqlStringGenerationContext context) {
        if (userDefinedType instanceof UserDefinedObjectType) {
            return this.getSqlDropStrings((UserDefinedObjectType)userDefinedType, metadata, context);
        }
        if (userDefinedType instanceof UserDefinedArrayType) {
            return this.getSqlDropStrings((UserDefinedArrayType)userDefinedType, metadata, context);
        }
        throw new IllegalArgumentException("Unsupported user-defined type: " + userDefinedType);
    }
    
    public String[] getSqlDropStrings(final UserDefinedObjectType userDefinedType, final Metadata metadata, final SqlStringGenerationContext context) {
        final StringBuilder buf = new StringBuilder("drop type ");
        if (this.dialect.supportsIfExistsBeforeTypeName()) {
            buf.append("if exists ");
        }
        final QualifiedName typeName = new QualifiedNameParser.NameParts(Identifier.toIdentifier(userDefinedType.getCatalog(), userDefinedType.isCatalogQuoted()), Identifier.toIdentifier(userDefinedType.getSchema(), userDefinedType.isSchemaQuoted()), userDefinedType.getNameIdentifier());
        buf.append(context.format(typeName));
        if (this.dialect.supportsIfExistsAfterTypeName()) {
            buf.append(" if exists");
        }
        return new String[] { buf.toString() };
    }
    
    public String[] getSqlDropStrings(final UserDefinedArrayType userDefinedType, final Metadata metadata, final SqlStringGenerationContext context) {
        throw new IllegalArgumentException("Exporter does not support name array types. Can't generate drop strings for: " + userDefinedType);
    }
}
