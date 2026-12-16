// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import java.sql.SQLException;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.QualifiedObjectNameFormatter;

public class QualifiedObjectNameFormatterStandardImpl implements QualifiedObjectNameFormatter
{
    private final Format format;
    
    public QualifiedObjectNameFormatterStandardImpl(final NameQualifierSupport nameQualifierSupport, final String catalogSeparator, final boolean catalogAtEnd) {
        this.format = this.buildFormat(nameQualifierSupport, catalogSeparator, catalogAtEnd);
    }
    
    private Format buildFormat(final NameQualifierSupport nameQualifierSupport, final String catalogSeparator, final boolean catalogAtEnd) {
        switch (nameQualifierSupport) {
            case NONE: {
                return NoQualifierSupportFormat.INSTANCE;
            }
            case CATALOG: {
                return catalogAtEnd ? new NameCatalogFormat(catalogSeparator) : new CatalogNameFormat(catalogSeparator);
            }
            case SCHEMA: {
                return SchemaNameFormat.INSTANCE;
            }
            default: {
                return catalogAtEnd ? new SchemaNameCatalogFormat(catalogSeparator) : new CatalogSchemaNameFormat(catalogSeparator);
            }
        }
    }
    
    public QualifiedObjectNameFormatterStandardImpl(final NameQualifierSupport nameQualifierSupport) {
        this(nameQualifierSupport, ".", false);
    }
    
    public QualifiedObjectNameFormatterStandardImpl(final NameQualifierSupport nameQualifierSupport, final DatabaseMetaData databaseMetaData) throws SQLException {
        this(nameQualifierSupport, databaseMetaData.getCatalogSeparator(), !databaseMetaData.isCatalogAtStart());
    }
    
    @Override
    public String format(final QualifiedTableName qualifiedTableName, final Dialect dialect) {
        return this.format.format(qualifiedTableName.getCatalogName(), qualifiedTableName.getSchemaName(), qualifiedTableName.getTableName(), dialect);
    }
    
    private static String render(final Identifier identifier, final Dialect dialect) {
        if (identifier == null) {
            return null;
        }
        return identifier.render(dialect);
    }
    
    @Override
    public String format(final QualifiedSequenceName qualifiedSequenceName, final Dialect dialect) {
        return this.format.format(qualifiedSequenceName.getCatalogName(), qualifiedSequenceName.getSchemaName(), qualifiedSequenceName.getSequenceName(), dialect);
    }
    
    @Override
    public String format(final QualifiedName qualifiedName, final Dialect dialect) {
        return this.format.format(qualifiedName.getCatalogName(), qualifiedName.getSchemaName(), qualifiedName.getObjectName(), dialect);
    }
    
    private static class NoQualifierSupportFormat implements Format
    {
        public static final NoQualifierSupportFormat INSTANCE;
        
        @Override
        public String format(final Identifier catalog, final Identifier schema, final Identifier name, final Dialect dialect) {
            return QualifiedObjectNameFormatterStandardImpl.render(name, dialect);
        }
        
        static {
            INSTANCE = new NoQualifierSupportFormat();
        }
    }
    
    private static class SchemaNameCatalogFormat implements Format
    {
        private final String catalogSeparator;
        
        public SchemaNameCatalogFormat(final String catalogSeparator) {
            this.catalogSeparator = catalogSeparator;
        }
        
        @Override
        public String format(final Identifier catalog, final Identifier schema, final Identifier name, final Dialect dialect) {
            final StringBuilder buff = new StringBuilder();
            if (schema != null) {
                buff.append(QualifiedObjectNameFormatterStandardImpl.render(schema, dialect)).append('.');
            }
            buff.append(QualifiedObjectNameFormatterStandardImpl.render(name, dialect));
            if (catalog != null) {
                buff.append(this.catalogSeparator).append(QualifiedObjectNameFormatterStandardImpl.render(catalog, dialect));
            }
            return buff.toString();
        }
    }
    
    private static class CatalogSchemaNameFormat implements Format
    {
        private final String catalogSeparator;
        
        public CatalogSchemaNameFormat(final String catalogSeparator) {
            this.catalogSeparator = catalogSeparator;
        }
        
        @Override
        public String format(final Identifier catalog, final Identifier schema, final Identifier name, final Dialect dialect) {
            final StringBuilder buff = new StringBuilder();
            if (catalog != null) {
                buff.append(QualifiedObjectNameFormatterStandardImpl.render(catalog, dialect)).append(this.catalogSeparator);
            }
            if (schema != null) {
                buff.append(QualifiedObjectNameFormatterStandardImpl.render(schema, dialect)).append('.');
            }
            buff.append(QualifiedObjectNameFormatterStandardImpl.render(name, dialect));
            return buff.toString();
        }
    }
    
    private static class NameCatalogFormat implements Format
    {
        private final String catalogSeparator;
        
        public NameCatalogFormat(final String catalogSeparator) {
            this.catalogSeparator = catalogSeparator;
        }
        
        @Override
        public String format(final Identifier catalog, final Identifier schema, final Identifier name, final Dialect dialect) {
            final StringBuilder buff = new StringBuilder();
            buff.append(QualifiedObjectNameFormatterStandardImpl.render(name, dialect));
            if (catalog != null) {
                buff.append(this.catalogSeparator).append(QualifiedObjectNameFormatterStandardImpl.render(catalog, dialect));
            }
            return buff.toString();
        }
    }
    
    private static class CatalogNameFormat implements Format
    {
        private final String catalogSeparator;
        
        public CatalogNameFormat(final String catalogSeparator) {
            this.catalogSeparator = catalogSeparator;
        }
        
        @Override
        public String format(final Identifier catalog, final Identifier schema, final Identifier name, final Dialect dialect) {
            final StringBuilder buff = new StringBuilder();
            if (catalog != null) {
                buff.append(QualifiedObjectNameFormatterStandardImpl.render(catalog, dialect)).append(this.catalogSeparator);
            }
            buff.append(QualifiedObjectNameFormatterStandardImpl.render(name, dialect));
            return buff.toString();
        }
    }
    
    private static class SchemaNameFormat implements Format
    {
        public static final SchemaNameFormat INSTANCE;
        
        @Override
        public String format(final Identifier catalog, final Identifier schema, final Identifier name, final Dialect dialect) {
            final StringBuilder buff = new StringBuilder();
            if (schema != null) {
                buff.append(QualifiedObjectNameFormatterStandardImpl.render(schema, dialect)).append('.');
            }
            buff.append(QualifiedObjectNameFormatterStandardImpl.render(name, dialect));
            return buff.toString();
        }
        
        static {
            INSTANCE = new SchemaNameFormat();
        }
    }
    
    private interface Format
    {
        String format(final Identifier p0, final Identifier p1, final Identifier p2, final Dialect p3);
    }
}
