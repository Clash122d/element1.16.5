// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.IllegalIdentifierException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class QualifiedNameParser
{
    public static final QualifiedNameParser INSTANCE;
    
    public NameParts parse(final String text, final Identifier defaultCatalog, final Identifier defaultSchema) {
        if (text == null) {
            throw new IllegalIdentifierException("Object name to parse must be specified, but found null");
        }
        final int quoteCharCount = StringHelper.count(text, "`");
        final boolean wasQuotedInEntirety = quoteCharCount == 2 && text.startsWith("`") && text.endsWith("`");
        if (wasQuotedInEntirety) {
            return new NameParts(defaultCatalog, defaultSchema, Identifier.toIdentifier(unquote(text), true));
        }
        String catalogName = null;
        String schemaName = null;
        boolean catalogWasQuoted = false;
        boolean schemaWasQuoted = false;
        final String[] tokens = text.split("\\.");
        String name;
        if (tokens.length == 0 || tokens.length == 1) {
            name = text;
        }
        else if (tokens.length == 2) {
            schemaName = tokens[0];
            name = tokens[1];
        }
        else {
            if (tokens.length != 3) {
                throw new HibernateException("Unable to parse object name: " + text);
            }
            schemaName = tokens[0];
            catalogName = tokens[1];
            name = tokens[2];
        }
        final boolean nameWasQuoted = Identifier.isQuoted(name);
        if (nameWasQuoted) {
            name = unquote(name);
        }
        if (schemaName != null) {
            schemaWasQuoted = Identifier.isQuoted(schemaName);
            if (schemaWasQuoted) {
                schemaName = unquote(schemaName);
            }
        }
        else if (defaultSchema != null) {
            schemaName = defaultSchema.getText();
            schemaWasQuoted = defaultSchema.isQuoted();
        }
        if (catalogName != null) {
            catalogWasQuoted = Identifier.isQuoted(catalogName);
            if (catalogWasQuoted) {
                catalogName = unquote(catalogName);
            }
        }
        else if (defaultCatalog != null) {
            catalogName = defaultCatalog.getText();
            catalogWasQuoted = defaultCatalog.isQuoted();
        }
        return new NameParts(Identifier.toIdentifier(catalogName, wasQuotedInEntirety || catalogWasQuoted), Identifier.toIdentifier(schemaName, wasQuotedInEntirety || schemaWasQuoted), Identifier.toIdentifier(name, wasQuotedInEntirety || nameWasQuoted));
    }
    
    private static String unquote(final String text) {
        return text.substring(1, text.length() - 1);
    }
    
    public NameParts parse(final String text) {
        return this.parse(text, null, null);
    }
    
    static {
        INSTANCE = new QualifiedNameParser();
    }
    
    public static class NameParts implements QualifiedName
    {
        private final Identifier catalogName;
        private final Identifier schemaName;
        private final Identifier objectName;
        private final String qualifiedText;
        
        public NameParts(final Identifier catalogName, final Identifier schemaName, final Identifier objectName) {
            if (objectName == null) {
                throw new IllegalArgumentException("Name cannot be null");
            }
            this.catalogName = catalogName;
            this.schemaName = schemaName;
            this.objectName = objectName;
            final StringBuilder buff = new StringBuilder();
            if (catalogName != null) {
                buff.append(catalogName).append('.');
            }
            if (schemaName != null) {
                buff.append(schemaName).append('.');
            }
            buff.append(objectName);
            this.qualifiedText = buff.toString();
        }
        
        @Override
        public Identifier getCatalogName() {
            return this.catalogName;
        }
        
        @Override
        public Identifier getSchemaName() {
            return this.schemaName;
        }
        
        @Override
        public Identifier getObjectName() {
            return this.objectName;
        }
        
        @Override
        public String render() {
            return this.qualifiedText;
        }
        
        @Override
        public String toString() {
            return this.qualifiedText;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final NameParts that = (NameParts)o;
            return Objects.equals(this.getCatalogName(), that.getCatalogName()) && Objects.equals(this.getSchemaName(), that.getSchemaName()) && Objects.equals(this.getObjectName(), that.getObjectName());
        }
        
        @Override
        public int hashCode() {
            int result = (this.getCatalogName() != null) ? this.getCatalogName().hashCode() : 0;
            result = 31 * result + ((this.getSchemaName() != null) ? this.getSchemaName().hashCode() : 0);
            result = 31 * result + this.getObjectName().hashCode();
            return result;
        }
    }
}
