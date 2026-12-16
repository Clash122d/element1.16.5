// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal.NormalizingIdentifierHelperImpl;
import java.util.Set;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.List;
import java.sql.SQLException;
import java.util.Collection;
import java.sql.DatabaseMetaData;
import java.util.Comparator;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class IdentifierHelperBuilder
{
    private static final Logger log;
    private final JdbcEnvironment jdbcEnvironment;
    private NameQualifierSupport nameQualifierSupport;
    private final TreeSet<String> reservedWords;
    private boolean globallyQuoteIdentifiers;
    private boolean skipGlobalQuotingForColumnDefinitions;
    private boolean autoQuoteKeywords;
    private boolean autoQuoteInitialUnderscore;
    private IdentifierCaseStrategy unquotedCaseStrategy;
    private IdentifierCaseStrategy quotedCaseStrategy;
    
    public static IdentifierHelperBuilder from(final JdbcEnvironment jdbcEnvironment) {
        return new IdentifierHelperBuilder(jdbcEnvironment);
    }
    
    private IdentifierHelperBuilder(final JdbcEnvironment jdbcEnvironment) {
        this.nameQualifierSupport = NameQualifierSupport.BOTH;
        this.reservedWords = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        this.globallyQuoteIdentifiers = false;
        this.skipGlobalQuotingForColumnDefinitions = false;
        this.autoQuoteKeywords = true;
        this.autoQuoteInitialUnderscore = false;
        this.unquotedCaseStrategy = IdentifierCaseStrategy.UPPER;
        this.quotedCaseStrategy = IdentifierCaseStrategy.MIXED;
        this.jdbcEnvironment = jdbcEnvironment;
    }
    
    public void applyReservedWords(final DatabaseMetaData metaData) throws SQLException {
        if (metaData == null) {
            return;
        }
        if (this.autoQuoteKeywords) {
            this.reservedWords.addAll(parseKeywords(metaData.getSQLKeywords()));
        }
    }
    
    private static List<String> parseKeywords(final String extraKeywordsString) {
        return StringHelper.parseCommaSeparatedString(extraKeywordsString);
    }
    
    public void applyIdentifierCasing(final DatabaseMetaData metaData) throws SQLException {
        if (metaData == null) {
            return;
        }
        final int unquotedAffirmatives = ArrayHelper.countTrue(metaData.storesLowerCaseIdentifiers(), metaData.storesUpperCaseIdentifiers(), metaData.storesMixedCaseIdentifiers());
        if (unquotedAffirmatives == 0) {
            IdentifierHelperBuilder.log.debug("JDBC driver metadata reported database stores unquoted identifiers in neither upper, lower nor mixed case");
        }
        else {
            if (unquotedAffirmatives > 1) {
                IdentifierHelperBuilder.log.debug("JDBC driver metadata reported database stores unquoted identifiers in more than one case");
            }
            if (metaData.storesUpperCaseIdentifiers()) {
                this.unquotedCaseStrategy = IdentifierCaseStrategy.UPPER;
            }
            else if (metaData.storesLowerCaseIdentifiers()) {
                this.unquotedCaseStrategy = IdentifierCaseStrategy.LOWER;
            }
            else {
                this.unquotedCaseStrategy = IdentifierCaseStrategy.MIXED;
            }
        }
        final int quotedAffirmatives = ArrayHelper.countTrue(metaData.storesLowerCaseQuotedIdentifiers(), metaData.storesUpperCaseQuotedIdentifiers(), metaData.storesMixedCaseQuotedIdentifiers());
        if (quotedAffirmatives == 0) {
            IdentifierHelperBuilder.log.debug("JDBC driver metadata reported database stores quoted identifiers in neither upper, lower nor mixed case");
        }
        else {
            if (quotedAffirmatives > 1) {
                IdentifierHelperBuilder.log.debug("JDBC driver metadata reported database stores quoted identifiers in more than one case");
            }
            if (metaData.storesMixedCaseQuotedIdentifiers()) {
                this.quotedCaseStrategy = IdentifierCaseStrategy.MIXED;
            }
            else if (metaData.storesLowerCaseQuotedIdentifiers()) {
                this.quotedCaseStrategy = IdentifierCaseStrategy.LOWER;
            }
            else {
                this.quotedCaseStrategy = IdentifierCaseStrategy.UPPER;
            }
        }
    }
    
    public boolean isGloballyQuoteIdentifiers() {
        return this.globallyQuoteIdentifiers;
    }
    
    public void setGloballyQuoteIdentifiers(final boolean globallyQuoteIdentifiers) {
        this.globallyQuoteIdentifiers = globallyQuoteIdentifiers;
    }
    
    public boolean isSkipGlobalQuotingForColumnDefinitions() {
        return this.skipGlobalQuotingForColumnDefinitions;
    }
    
    public void setSkipGlobalQuotingForColumnDefinitions(final boolean skipGlobalQuotingForColumnDefinitions) {
        this.skipGlobalQuotingForColumnDefinitions = skipGlobalQuotingForColumnDefinitions;
    }
    
    public void setAutoQuoteKeywords(final boolean autoQuoteKeywords) {
        this.autoQuoteKeywords = autoQuoteKeywords;
    }
    
    public void setAutoQuoteInitialUnderscore(final boolean autoQuoteInitialUnderscore) {
        this.autoQuoteInitialUnderscore = autoQuoteInitialUnderscore;
    }
    
    public NameQualifierSupport getNameQualifierSupport() {
        return this.nameQualifierSupport;
    }
    
    public void setNameQualifierSupport(final NameQualifierSupport nameQualifierSupport) {
        this.nameQualifierSupport = ((nameQualifierSupport == null) ? NameQualifierSupport.BOTH : nameQualifierSupport);
    }
    
    public IdentifierCaseStrategy getUnquotedCaseStrategy() {
        return this.unquotedCaseStrategy;
    }
    
    public void setUnquotedCaseStrategy(final IdentifierCaseStrategy unquotedCaseStrategy) {
        this.unquotedCaseStrategy = unquotedCaseStrategy;
    }
    
    public IdentifierCaseStrategy getQuotedCaseStrategy() {
        return this.quotedCaseStrategy;
    }
    
    public void setQuotedCaseStrategy(final IdentifierCaseStrategy quotedCaseStrategy) {
        this.quotedCaseStrategy = quotedCaseStrategy;
    }
    
    public void clearReservedWords() {
        this.reservedWords.clear();
    }
    
    public void applyReservedWords(final String... words) {
        this.applyReservedWords(Arrays.asList(words));
    }
    
    public void applyReservedWords(final Collection<String> words) {
        if (this.autoQuoteKeywords) {
            this.reservedWords.addAll(words);
        }
    }
    
    public void applyReservedWords(final Set<String> words) {
        this.applyReservedWords((Collection<String>)words);
    }
    
    public void setReservedWords(final Set<String> words) {
        this.clearReservedWords();
        this.applyReservedWords(words);
    }
    
    public IdentifierHelper build() {
        if (this.unquotedCaseStrategy == this.quotedCaseStrategy) {
            IdentifierHelperBuilder.log.debugf("IdentifierCaseStrategy for both quoted and unquoted identifiers was set to the same strategy [%s]; that will likely lead to problems in schema update and validation if using quoted identifiers", this.unquotedCaseStrategy.name());
        }
        return new NormalizingIdentifierHelperImpl(this.jdbcEnvironment, this.nameQualifierSupport, this.globallyQuoteIdentifiers, this.skipGlobalQuotingForColumnDefinitions, this.autoQuoteKeywords, this.autoQuoteInitialUnderscore, this.reservedWords, this.unquotedCaseStrategy, this.quotedCaseStrategy);
    }
    
    static {
        log = Logger.getLogger(IdentifierHelperBuilder.class);
    }
}
