// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.DelegatingBasicLogger;

public class DeprecationLogger_$logger extends DelegatingBasicLogger implements DeprecationLogger, BasicLogger, Serializable
{
    private static final long serialVersionUID = 1L;
    private static final String FQCN;
    private static final Locale LOCALE;
    
    public DeprecationLogger_$logger(final Logger log) {
        super(log);
    }
    
    protected Locale getLoggingLocale() {
        return DeprecationLogger_$logger.LOCALE;
    }
    
    @Override
    public final void logDeprecationOfEmbedXmlSupport() {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.logDeprecationOfEmbedXmlSupport$str(), new Object[0]);
    }
    
    protected String logDeprecationOfEmbedXmlSupport$str() {
        return "HHH90000004: embed-xml attributes were intended to be used for DOM4J entity mode. Since that entity mode has been removed, embed-xml attributes are no longer supported and should be removed from mappings.";
    }
    
    @Override
    public final void logDeprecationOfNonNamedIdAttribute(final String entityName) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.logDeprecationOfNonNamedIdAttribute$str(), entityName);
    }
    
    protected String logDeprecationOfNonNamedIdAttribute$str() {
        return "HHH90000005: Defining an entity [%s] with no physical id attribute is no longer supported; please map the identifier to a physical entity attribute";
    }
    
    @Override
    public final void logDeprecatedNamingStrategyArgument() {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.logDeprecatedNamingStrategyArgument$str(), new Object[0]);
    }
    
    protected String logDeprecatedNamingStrategyArgument$str() {
        return "HHH90000007: Attempted to specify unsupported NamingStrategy via command-line argument [--naming]. NamingStrategy has been removed in favor of the split ImplicitNamingStrategy and PhysicalNamingStrategy; use [--implicit-naming] or [--physical-naming], respectively, instead.";
    }
    
    @Override
    public final void logDeprecatedNamingStrategyAntArgument() {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.logDeprecatedNamingStrategyAntArgument$str(), new Object[0]);
    }
    
    protected String logDeprecatedNamingStrategyAntArgument$str() {
        return "HHH90000008: Attempted to specify unsupported NamingStrategy via Ant task argument. NamingStrategy has been removed in favor of the split ImplicitNamingStrategy and PhysicalNamingStrategy.";
    }
    
    @Override
    public final void deprecatedManyToManyOuterJoin() {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedManyToManyOuterJoin$str(), new Object[0]);
    }
    
    protected String deprecatedManyToManyOuterJoin$str() {
        return "HHH90000009: The outer-join attribute on <many-to-many> has been deprecated. Instead of outer-join=\"false\", use lazy=\"extra\" with <map>, <set>, <bag>, <idbag>, or <list>, which will only initialize entities (not as a proxy) as needed.";
    }
    
    @Override
    public final void deprecatedManyToManyFetch() {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedManyToManyFetch$str(), new Object[0]);
    }
    
    protected String deprecatedManyToManyFetch$str() {
        return "HHH90000010: The fetch attribute on <many-to-many> has been deprecated. Instead of fetch=\"select\", use lazy=\"extra\" with <map>, <set>, <bag>, <idbag>, or <list>, which will only initialize entities (not as a proxy) as needed.";
    }
    
    @Override
    public final void recognizedObsoleteHibernateNamespace(final String oldHibernateNamespace, final String hibernateNamespace) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.recognizedObsoleteHibernateNamespace$str(), oldHibernateNamespace, hibernateNamespace);
    }
    
    protected String recognizedObsoleteHibernateNamespace$str() {
        return "HHH90000012: Recognized obsolete hibernate namespace %s. Use namespace %s instead.  Support for obsolete DTD/XSD namespaces may be removed at any time.";
    }
    
    @Override
    public final void connectionProviderClassDeprecated(final String providerClassName, final String actualProviderClassName) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.connectionProviderClassDeprecated$str(), providerClassName, actualProviderClassName);
    }
    
    protected String connectionProviderClassDeprecated$str() {
        return "HHH90000013: Named ConnectionProvider [%s] has been deprecated in favor of %s; that provider will be used instead.  Update your settings";
    }
    
    @Override
    public final void deprecatedSequenceGenerator(final String generatorImpl) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedSequenceGenerator$str(), generatorImpl);
    }
    
    protected String deprecatedSequenceGenerator$str() {
        return "HHH90000014: Found use of deprecated [%s] sequence-based id generator; use org.hibernate.id.enhanced.SequenceStyleGenerator instead.  See Hibernate Domain Model Mapping Guide for details.";
    }
    
    @Override
    public final void deprecatedTableGenerator(final String generatorImpl) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedTableGenerator$str(), generatorImpl);
    }
    
    protected String deprecatedTableGenerator$str() {
        return "HHH90000015: Found use of deprecated [%s] table-based id generator; use org.hibernate.id.enhanced.TableGenerator instead.  See Hibernate Domain Model Mapping Guide for details.";
    }
    
    @Override
    public final void logDeprecatedTransactionFactorySetting(final String legacySettingName, final String updatedSettingName) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.logDeprecatedTransactionFactorySetting$str(), legacySettingName, updatedSettingName);
    }
    
    protected String logDeprecatedTransactionFactorySetting$str() {
        return "HHH90000018: Found use of deprecated transaction factory setting [%s]; use the new TransactionCoordinatorBuilder settings [%s] instead";
    }
    
    @Override
    public final void deprecatedSetting(final String oldSettingName, final String newSettingName) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedSetting$str(), oldSettingName, newSettingName);
    }
    
    protected String deprecatedSetting$str() {
        return "HHH90000021: Encountered deprecated setting [%s], use [%s] instead";
    }
    
    @Override
    public final void automaticDialect(final String dialect) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.automaticDialect$str(), dialect);
    }
    
    protected String automaticDialect$str() {
        return "HHH90000025: %s does not need to be specified explicitly using 'hibernate.dialect' (remove the property setting and it will be selected by default)";
    }
    
    @Override
    public final void deprecatedDialect(final String dialect) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedDialect1$str(), dialect);
    }
    
    protected String deprecatedDialect1$str() {
        return "HHH90000026: %s has been deprecated";
    }
    
    @Override
    public final void deprecatedDialect(final String dialect, final String replacement) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedDialect2$str(), dialect, replacement);
    }
    
    protected String deprecatedDialect2$str() {
        return "HHH90000026: %s has been deprecated; use %s instead";
    }
    
    @Override
    public final void deprecatedSetting2(final String settingName, final String alternative) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedSetting2$str(), settingName, alternative);
    }
    
    protected String deprecatedSetting2$str() {
        return "HHH90000027: Encountered deprecated setting [%s]; instead %s";
    }
    
    @Override
    public final void logDeprecatedHbmXmlProcessing(final SourceType sourceType, final String name) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.logDeprecatedHbmXmlProcessing$str(), sourceType, name);
    }
    
    protected String logDeprecatedHbmXmlProcessing$str() {
        return "HHH90000028: Support for `<hibernate-mappings/>` is deprecated [%s : %s]; migrate to orm.xml or mapping.xml, or enable `hibernate.transform_hbm_xml.enabled` for on the fly transformation";
    }
    
    @Override
    public final void deprecatedSettingForRemoval(final String settingName, final String defaultValue) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedSettingForRemoval$str(), settingName, defaultValue);
    }
    
    protected String deprecatedSettingForRemoval$str() {
        return "HHH90000029: The [%s] configuration is deprecated and will be removed. Set the value to [%s] to get rid of this warning";
    }
    
    @Override
    public final void deprecatedSettingNoReplacement(final String settingName) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedSettingNoReplacement$str(), settingName);
    }
    
    protected String deprecatedSettingNoReplacement$str() {
        return "HHH90000030: The [%s] configuration is deprecated and will be removed.";
    }
    
    @Override
    public final void deprecatedNativeQueryColonEscaping(final String oldOperator, final String newOperator) {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedNativeQueryColonEscaping$str(), oldOperator, newOperator);
    }
    
    protected String deprecatedNativeQueryColonEscaping$str() {
        return "HHH90000031: The native query colon escaping used for the [%s] operator is deprecated and will be removed. Use [%s] instead.";
    }
    
    @Override
    public final void deprecatedArrayContainsWithArray() {
        super.log.logf(DeprecationLogger_$logger.FQCN, Logger.Level.WARN, null, this.deprecatedArrayContainsWithArray$str(), new Object[0]);
    }
    
    protected String deprecatedArrayContainsWithArray$str() {
        return "HHH90000032: The support for passing arrays to array_contains() is deprecated and will be removed. Use array_includes() instead.";
    }
    
    static {
        FQCN = DeprecationLogger_$logger.class.getName();
        LOCALE = Locale.ROOT;
    }
}
