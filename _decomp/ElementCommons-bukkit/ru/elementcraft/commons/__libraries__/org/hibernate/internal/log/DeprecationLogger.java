// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.Message;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.LogMessage;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.deprecation", description = "Logging related to uses of deprecated features")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90000001, max = 90001000)
public interface DeprecationLogger extends BasicLogger
{
    public static final String CATEGORY = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.deprecation";
    public static final DeprecationLogger DEPRECATION_LOGGER = Logger.getMessageLogger(DeprecationLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.deprecation");
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "embed-xml attributes were intended to be used for DOM4J entity mode. Since that entity mode has been removed, embed-xml attributes are no longer supported and should be removed from mappings.", id = 90000004)
    void logDeprecationOfEmbedXmlSupport();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Defining an entity [%s] with no physical id attribute is no longer supported; please map the identifier to a physical entity attribute", id = 90000005)
    void logDeprecationOfNonNamedIdAttribute(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Attempted to specify unsupported NamingStrategy via command-line argument [--naming]. NamingStrategy has been removed in favor of the split ImplicitNamingStrategy and PhysicalNamingStrategy; use [--implicit-naming] or [--physical-naming], respectively, instead.", id = 90000007)
    void logDeprecatedNamingStrategyArgument();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Attempted to specify unsupported NamingStrategy via Ant task argument. NamingStrategy has been removed in favor of the split ImplicitNamingStrategy and PhysicalNamingStrategy.", id = 90000008)
    void logDeprecatedNamingStrategyAntArgument();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "The outer-join attribute on <many-to-many> has been deprecated. Instead of outer-join=\"false\", use lazy=\"extra\" with <map>, <set>, <bag>, <idbag>, or <list>, which will only initialize entities (not as a proxy) as needed.", id = 90000009)
    void deprecatedManyToManyOuterJoin();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "The fetch attribute on <many-to-many> has been deprecated. Instead of fetch=\"select\", use lazy=\"extra\" with <map>, <set>, <bag>, <idbag>, or <list>, which will only initialize entities (not as a proxy) as needed.", id = 90000010)
    void deprecatedManyToManyFetch();
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "Recognized obsolete hibernate namespace %s. Use namespace %s instead.  Support for obsolete DTD/XSD namespaces may be removed at any time.", id = 90000012)
    void recognizedObsoleteHibernateNamespace(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000013, value = "Named ConnectionProvider [%s] has been deprecated in favor of %s; that provider will be used instead.  Update your settings")
    void connectionProviderClassDeprecated(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000014, value = "Found use of deprecated [%s] sequence-based id generator; use org.hibernate.id.enhanced.SequenceStyleGenerator instead.  See Hibernate Domain Model Mapping Guide for details.")
    void deprecatedSequenceGenerator(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000015, value = "Found use of deprecated [%s] table-based id generator; use org.hibernate.id.enhanced.TableGenerator instead.  See Hibernate Domain Model Mapping Guide for details.")
    void deprecatedTableGenerator(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000018, value = "Found use of deprecated transaction factory setting [%s]; use the new TransactionCoordinatorBuilder settings [%s] instead")
    void logDeprecatedTransactionFactorySetting(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000021, value = "Encountered deprecated setting [%s], use [%s] instead")
    void deprecatedSetting(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "%s does not need to be specified explicitly using 'hibernate.dialect' (remove the property setting and it will be selected by default)", id = 90000025)
    void automaticDialect(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "%s has been deprecated", id = 90000026)
    void deprecatedDialect(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(value = "%s has been deprecated; use %s instead", id = 90000026)
    void deprecatedDialect(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000027, value = "Encountered deprecated setting [%s]; instead %s")
    void deprecatedSetting2(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000028, value = "Support for `<hibernate-mappings/>` is deprecated [%s : %s]; migrate to orm.xml or mapping.xml, or enable `hibernate.transform_hbm_xml.enabled` for on the fly transformation")
    void logDeprecatedHbmXmlProcessing(final SourceType p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000029, value = "The [%s] configuration is deprecated and will be removed. Set the value to [%s] to get rid of this warning")
    void deprecatedSettingForRemoval(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000030, value = "The [%s] configuration is deprecated and will be removed.")
    void deprecatedSettingNoReplacement(final String p0);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000031, value = "The native query colon escaping used for the [%s] operator is deprecated and will be removed. Use [%s] instead.")
    void deprecatedNativeQueryColonEscaping(final String p0, final String p1);
    
    @LogMessage(level = Logger.Level.WARN)
    @Message(id = 90000032, value = "The support for passing arrays to array_contains() is deprecated and will be removed. Use array_includes() instead.")
    void deprecatedArrayContainsWithArray();
}
