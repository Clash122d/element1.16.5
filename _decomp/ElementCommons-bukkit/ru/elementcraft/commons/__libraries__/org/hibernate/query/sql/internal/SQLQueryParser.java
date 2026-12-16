// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.SQLLoadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.SQLLoadableCollection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public class SQLQueryParser
{
    private final SessionFactoryImplementor factory;
    private final String originalQueryString;
    private final ParserContext context;
    private long aliasesFound;
    
    public SQLQueryParser(final String queryString, final ParserContext context, final SessionFactoryImplementor factory) {
        this.originalQueryString = queryString;
        this.context = context;
        this.factory = factory;
    }
    
    public boolean queryHasAliases() {
        return this.aliasesFound > 0L;
    }
    
    protected String getOriginalQueryString() {
        return this.originalQueryString;
    }
    
    public String process() {
        return this.substituteBrackets(this.originalQueryString);
    }
    
    protected String substituteBrackets(final String sqlQuery) throws QueryException {
        final String trimmed = sqlQuery.trim();
        if (trimmed.startsWith("{") && trimmed.endsWith("}")) {
            return sqlQuery;
        }
        final StringBuilder result = new StringBuilder(sqlQuery.length() + 20);
        final StringBuilder token = new StringBuilder();
        boolean singleQuoted = false;
        boolean doubleQuoted = false;
        boolean escaped = false;
        for (int index = 0; index < sqlQuery.length(); ++index) {
            final char ch = sqlQuery.charAt(index);
            switch (ch) {
                case '\'': {
                    if (!doubleQuoted && !escaped) {
                        singleQuoted = !singleQuoted;
                    }
                    result.append(ch);
                    break;
                }
                case '\"': {
                    if (!singleQuoted && !escaped) {
                        doubleQuoted = !doubleQuoted;
                    }
                    result.append(ch);
                    break;
                }
                case '{': {
                    if (!singleQuoted && !doubleQuoted) {
                        escaped = true;
                        break;
                    }
                    result.append(ch);
                    break;
                }
                case '}': {
                    if (!singleQuoted && !doubleQuoted) {
                        escaped = false;
                        this.interpretToken(token.toString(), result);
                        token.setLength();
                        break;
                    }
                    result.append(ch);
                    break;
                }
                default: {
                    if (!escaped) {
                        result.append(ch);
                        break;
                    }
                    token.append(ch);
                    break;
                }
            }
        }
        return result.toString();
    }
    
    private void interpretToken(final String token, final StringBuilder result) {
        if (token.startsWith("h-")) {
            this.handlePlaceholder(token, result);
        }
        else if (this.context != null) {
            this.handleAliases(token, result);
        }
        else {
            result.append('{').append(token).append('}');
        }
    }
    
    private void handleAliases(final String token, final StringBuilder result) {
        final int firstDot = token.indexOf(46);
        if (firstDot == -1) {
            if (this.context.isEntityAlias(token)) {
                result.append(token);
                ++this.aliasesFound;
            }
            else {
                result.append('{').append(token).append('}');
            }
        }
        else {
            final String aliasName = token.substring(0, firstDot);
            if (this.context.isCollectionAlias(aliasName)) {
                final String propertyName = token.substring(firstDot + 1);
                result.append(this.resolveCollectionProperties(aliasName, propertyName));
                ++this.aliasesFound;
            }
            else if (this.context.isEntityAlias(aliasName)) {
                final String propertyName = token.substring(firstDot + 1);
                result.append(this.resolveProperties(aliasName, propertyName));
                ++this.aliasesFound;
            }
            else {
                result.append('{').append(token).append('}');
            }
        }
    }
    
    private void handlePlaceholder(final String token, final StringBuilder result) {
        final SqlStringGenerationContext context = this.factory.getSqlStringGenerationContext();
        final Identifier defaultCatalog = context.getDefaultCatalog();
        final Identifier defaultSchema = context.getDefaultSchema();
        final Dialect dialect = context.getDialect();
        switch (token) {
            case "h-domain": {
                if (defaultCatalog != null) {
                    result.append(defaultCatalog.render(dialect));
                    result.append(".");
                }
                if (defaultSchema != null) {
                    result.append(defaultSchema.render(dialect));
                    result.append(".");
                    break;
                }
                break;
            }
            case "h-schema": {
                if (defaultSchema != null) {
                    result.append(defaultSchema.render(dialect));
                    result.append(".");
                    break;
                }
                break;
            }
            case "h-catalog": {
                if (defaultCatalog != null) {
                    result.append(defaultCatalog.render(dialect));
                    result.append(".");
                    break;
                }
                break;
            }
            default: {
                throw new QueryException("Unknown placeholder ", token);
            }
        }
    }
    
    private String resolveCollectionProperties(final String aliasName, final String propertyName) {
        final Map<String, String[]> fieldResults = this.context.getPropertyResultsMap(aliasName);
        final SQLLoadableCollection collectionPersister = this.context.getCollectionPersister(aliasName);
        final String collectionSuffix = this.context.getCollectionSuffix(aliasName);
        switch (propertyName) {
            case "*": {
                if (!fieldResults.isEmpty()) {
                    throw new QueryException("Using return-property together with * syntax is not supported");
                }
                ++this.aliasesFound;
                return collectionPersister.selectFragment(aliasName, collectionSuffix) + ", " + this.resolveProperties(aliasName, propertyName);
            }
            case "element.*": {
                return this.resolveProperties(aliasName, "*");
            }
            default: {
                String[] columnAliases = fieldResults.get(propertyName);
                if (columnAliases == null) {
                    columnAliases = collectionPersister.getCollectionPropertyColumnAliases(propertyName, collectionSuffix);
                }
                this.validate(aliasName, propertyName, columnAliases);
                ++this.aliasesFound;
                return columnAliases[0];
            }
        }
    }
    
    private String resolveProperties(final String aliasName, final String propertyName) {
        final Map<String, String[]> fieldResults = this.context.getPropertyResultsMap(aliasName);
        final SQLLoadable persister = this.context.getEntityPersister(aliasName);
        final String suffix = this.context.getEntitySuffix(aliasName);
        if (!"*".equals(propertyName)) {
            String[] columnAliases = fieldResults.get(propertyName);
            if (columnAliases == null) {
                columnAliases = persister.getSubclassPropertyColumnAliases(propertyName, suffix);
            }
            this.validate(aliasName, propertyName, columnAliases);
            ++this.aliasesFound;
            return columnAliases[0];
        }
        if (!fieldResults.isEmpty()) {
            throw new QueryException("Using return-property together with * syntax is not supported");
        }
        ++this.aliasesFound;
        return persister.selectFragment(aliasName, suffix);
    }
    
    private void validate(final String aliasName, final String propertyName, final String[] columnAliases) {
        if (columnAliases == null || columnAliases.length == 0) {
            throw new QueryException("No column name found for property [" + propertyName + "] for alias [" + aliasName, this.originalQueryString);
        }
        if (columnAliases.length != 1) {
            throw new QueryException("SQL queries only support properties mapped to a single column - property [" + propertyName + "] is mapped to " + columnAliases.length + " columns.", this.originalQueryString);
        }
    }
    
    public interface ParserContext
    {
        boolean isEntityAlias(final String p0);
        
        SQLLoadable getEntityPersister(final String p0);
        
        String getEntitySuffix(final String p0);
        
        boolean isCollectionAlias(final String p0);
        
        SQLLoadableCollection getCollectionPersister(final String p0);
        
        String getCollectionSuffix(final String p0);
        
        Map<String, String[]> getPropertyResultsMap(final String p0);
    }
}
