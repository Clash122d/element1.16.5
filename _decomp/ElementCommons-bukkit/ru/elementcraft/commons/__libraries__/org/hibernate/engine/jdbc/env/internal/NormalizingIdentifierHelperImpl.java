// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.DatabaseIdentifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierCaseStrategy;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.NameQualifierSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;

public class NormalizingIdentifierHelperImpl implements IdentifierHelper
{
    private static final Logger log;
    private final JdbcEnvironment jdbcEnvironment;
    private final NameQualifierSupport nameQualifierSupport;
    private final boolean globallyQuoteIdentifiers;
    private final boolean globallyQuoteIdentifiersSkipColumnDefinitions;
    private final boolean autoQuoteKeywords;
    private final boolean autoQuoteInitialUnderscore;
    private final TreeSet<String> reservedWords;
    private final IdentifierCaseStrategy unquotedCaseStrategy;
    private final IdentifierCaseStrategy quotedCaseStrategy;
    
    public NormalizingIdentifierHelperImpl(final JdbcEnvironment jdbcEnvironment, final NameQualifierSupport nameQualifierSupport, final boolean globallyQuoteIdentifiers, final boolean globallyQuoteIdentifiersSkipColumnDefinitions, final boolean autoQuoteKeywords, final boolean autoQuoteInitialUnderscore, final TreeSet<String> reservedWords, final IdentifierCaseStrategy unquotedCaseStrategy, final IdentifierCaseStrategy quotedCaseStrategy) {
        this.jdbcEnvironment = jdbcEnvironment;
        this.nameQualifierSupport = nameQualifierSupport;
        this.globallyQuoteIdentifiers = globallyQuoteIdentifiers;
        this.globallyQuoteIdentifiersSkipColumnDefinitions = globallyQuoteIdentifiersSkipColumnDefinitions;
        this.autoQuoteKeywords = autoQuoteKeywords;
        this.autoQuoteInitialUnderscore = autoQuoteInitialUnderscore;
        this.reservedWords = reservedWords;
        this.unquotedCaseStrategy = ((unquotedCaseStrategy == null) ? IdentifierCaseStrategy.UPPER : unquotedCaseStrategy);
        this.quotedCaseStrategy = ((quotedCaseStrategy == null) ? IdentifierCaseStrategy.MIXED : quotedCaseStrategy);
    }
    
    @Override
    public Identifier normalizeQuoting(final Identifier identifier) {
        NormalizingIdentifierHelperImpl.log.tracef("Normalizing identifier quoting [%s]", identifier);
        if (identifier == null) {
            return null;
        }
        if (identifier.isQuoted()) {
            return identifier;
        }
        if (this.globallyQuoteIdentifiers) {
            NormalizingIdentifierHelperImpl.log.tracef("Forcing identifier [%s] to quoted for global quoting", identifier);
            return Identifier.toIdentifier(identifier.getText(), true);
        }
        if (this.autoQuoteKeywords && this.isReservedWord(identifier.getText())) {
            NormalizingIdentifierHelperImpl.log.tracef("Forcing identifier [%s] to quoted as recognized reserved word", identifier);
            return Identifier.toIdentifier(identifier.getText(), true);
        }
        if (this.autoQuoteInitialUnderscore && identifier.getText().startsWith("_")) {
            NormalizingIdentifierHelperImpl.log.tracef("Forcing identifier [%s] to quoted due to initial underscore", identifier);
            return Identifier.toIdentifier(identifier.getText(), true);
        }
        return identifier;
    }
    
    @Override
    public Identifier toIdentifier(final String text) {
        return this.normalizeQuoting(Identifier.toIdentifier(text));
    }
    
    @Override
    public Identifier toIdentifier(final String text, final boolean quoted) {
        return this.normalizeQuoting(Identifier.toIdentifier(text, quoted));
    }
    
    @Override
    public Identifier applyGlobalQuoting(final String text) {
        return Identifier.toIdentifier(text, this.globallyQuoteIdentifiers && !this.globallyQuoteIdentifiersSkipColumnDefinitions, false);
    }
    
    @Override
    public boolean isReservedWord(final String word) {
        if (!this.autoQuoteKeywords) {
            throw new AssertionFailure("The reserved keywords map is only initialized if autoQuoteKeywords is true");
        }
        return this.reservedWords.contains(word);
    }
    
    @Override
    public String toMetaDataCatalogName(Identifier identifier) {
        NormalizingIdentifierHelperImpl.log.tracef("Normalizing identifier quoting for catalog name [%s]", identifier);
        if (!this.nameQualifierSupport.supportsCatalogs()) {
            NormalizingIdentifierHelperImpl.log.trace("Environment does not support catalogs; returning null");
            return null;
        }
        if (identifier == null) {
            if (this.jdbcEnvironment.getCurrentCatalog() == null) {
                return "";
            }
            identifier = this.jdbcEnvironment.getCurrentCatalog();
        }
        return this.toMetaDataText(identifier);
    }
    
    private String toMetaDataText(final Identifier identifier) {
        if (identifier == null) {
            throw new IllegalArgumentException("Identifier cannot be null; bad usage");
        }
        if (identifier instanceof DatabaseIdentifier) {
            return identifier.getText();
        }
        if (identifier.isQuoted()) {
            switch (this.quotedCaseStrategy) {
                case UPPER: {
                    NormalizingIdentifierHelperImpl.log.tracef("Rendering quoted identifier [%s] in upper case for use in DatabaseMetaData", identifier);
                    return identifier.getText().toUpperCase(Locale.ROOT);
                }
                case LOWER: {
                    NormalizingIdentifierHelperImpl.log.tracef("Rendering quoted identifier [%s] in lower case for use in DatabaseMetaData", identifier);
                    return identifier.getText().toLowerCase(Locale.ROOT);
                }
                default: {
                    NormalizingIdentifierHelperImpl.log.tracef("Rendering quoted identifier [%s] in mixed case for use in DatabaseMetaData", identifier);
                    return identifier.getText();
                }
            }
        }
        else {
            switch (this.unquotedCaseStrategy) {
                case MIXED: {
                    NormalizingIdentifierHelperImpl.log.tracef("Rendering unquoted identifier [%s] in mixed case for use in DatabaseMetaData", identifier);
                    return identifier.getText();
                }
                case LOWER: {
                    NormalizingIdentifierHelperImpl.log.tracef("Rendering unquoted identifier [%s] in lower case for use in DatabaseMetaData", identifier);
                    return identifier.getText().toLowerCase(Locale.ROOT);
                }
                default: {
                    NormalizingIdentifierHelperImpl.log.tracef("Rendering unquoted identifier [%s] in upper case for use in DatabaseMetaData", identifier);
                    return identifier.getText().toUpperCase(Locale.ROOT);
                }
            }
        }
    }
    
    @Override
    public String toMetaDataSchemaName(Identifier identifier) {
        NormalizingIdentifierHelperImpl.log.tracef("Normalizing identifier quoting for schema name [%s]", identifier);
        if (!this.nameQualifierSupport.supportsSchemas()) {
            NormalizingIdentifierHelperImpl.log.trace("Environment does not support catalogs; returning null");
            return null;
        }
        if (identifier == null) {
            if (this.jdbcEnvironment.getCurrentSchema() == null) {
                return "";
            }
            identifier = this.jdbcEnvironment.getCurrentSchema();
        }
        return this.toMetaDataText(identifier);
    }
    
    @Override
    public String toMetaDataObjectName(final Identifier identifier) {
        NormalizingIdentifierHelperImpl.log.tracef("Normalizing identifier quoting for object name [%s]", identifier);
        if (identifier == null) {
            throw new IllegalArgumentException("null was passed as an object name");
        }
        return this.toMetaDataText(identifier);
    }
    
    static {
        log = Logger.getLogger(NormalizingIdentifierHelperImpl.class);
    }
}
