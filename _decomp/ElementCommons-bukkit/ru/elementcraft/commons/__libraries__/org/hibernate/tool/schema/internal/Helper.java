// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SqlScriptCommandExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.CommandAcceptanceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.GenerationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.Formatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.internal.SqlStringGenerationContextImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExecutionOptions;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal.DatabaseInformationImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.DatabaseInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementTool;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptTargetOutputToFile;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptTargetOutputToUrl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptTargetOutputToWriter;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptTargetOutput;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptSourceInputFromFile;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptSourceInputFromUrl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptSourceInputAggregate;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.AbstractScriptSourceInput;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.ScriptSourceInputFromReader;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptSourceInput;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class Helper
{
    private static final CoreMessageLogger log;
    private static final Pattern COMMA_PATTERN;
    
    public static ScriptSourceInput interpretScriptSourceSetting(final Object scriptSourceSetting, final ClassLoaderService classLoaderService, final String charsetName) {
        if (scriptSourceSetting instanceof Reader) {
            return new ScriptSourceInputFromReader((Reader)scriptSourceSetting);
        }
        final String scriptSourceSettingString = scriptSourceSetting.toString();
        Helper.log.debugf("Attempting to resolve script source setting : %s", scriptSourceSettingString);
        final String[] paths = Helper.COMMA_PATTERN.split(scriptSourceSettingString);
        if (paths.length == 1) {
            return interpretScriptSourceSetting(scriptSourceSettingString, classLoaderService, charsetName);
        }
        final AbstractScriptSourceInput[] inputs = new AbstractScriptSourceInput[paths.length];
        for (int i = 0; i < paths.length; ++i) {
            inputs[i] = interpretScriptSourceSetting(paths[i], classLoaderService, charsetName);
        }
        return new ScriptSourceInputAggregate(inputs);
    }
    
    private static AbstractScriptSourceInput interpretScriptSourceSetting(final String scriptSourceSettingString, final ClassLoaderService classLoaderService, final String charsetName) {
        Helper.log.trace("Trying as URL...");
        final URL url = classLoaderService.locateResource(scriptSourceSettingString);
        if (url != null) {
            return new ScriptSourceInputFromUrl(url, charsetName);
        }
        final File file = new File(scriptSourceSettingString);
        return new ScriptSourceInputFromFile(file, charsetName);
    }
    
    public static ScriptTargetOutput interpretScriptTargetSetting(final Object scriptTargetSetting, final ClassLoaderService classLoaderService, final String charsetName, final boolean append) {
        if (scriptTargetSetting == null) {
            return null;
        }
        if (scriptTargetSetting instanceof Writer) {
            return new ScriptTargetOutputToWriter((Writer)scriptTargetSetting);
        }
        final String scriptTargetSettingString = scriptTargetSetting.toString();
        Helper.log.debugf("Attempting to resolve script source setting : %s", scriptTargetSettingString);
        Helper.log.trace("Trying as URL...");
        final URL url = classLoaderService.locateResource(scriptTargetSettingString);
        if (url != null) {
            return new ScriptTargetOutputToUrl(url, charsetName);
        }
        final File file = new File(scriptTargetSettingString);
        return new ScriptTargetOutputToFile(file, charsetName, append);
    }
    
    public static boolean interpretNamespaceHandling(final Map<String, Object> configurationValues) {
        int count = 0;
        if (configurationValues.containsKey("javax.persistence.create-database-schemas")) {
            ++count;
        }
        if (configurationValues.containsKey("ru.elementcraft.commons.__libraries__.jakarta.persistence.create-database-schemas")) {
            ++count;
        }
        if (configurationValues.containsKey("hibernate.hbm2ddl.create_namespaces")) {
            ++count;
        }
        if (count > 1) {
            Helper.log.multipleSchemaCreationSettingsDefined();
        }
        return ConfigurationHelper.getBoolean("javax.persistence.create-database-schemas", configurationValues, ConfigurationHelper.getBoolean("ru.elementcraft.commons.__libraries__.jakarta.persistence.create-database-schemas", configurationValues, ConfigurationHelper.getBoolean("hibernate.hbm2ddl.create_namespaces", configurationValues)));
    }
    
    public static boolean interpretFormattingEnabled(final Map<String, Object> configurationValues) {
        return ConfigurationHelper.getBoolean("hibernate.format_sql", configurationValues);
    }
    
    public static DatabaseInformation buildDatabaseInformation(final ServiceRegistry serviceRegistry, final DdlTransactionIsolator ddlTransactionIsolator, final SqlStringGenerationContext context, final SchemaManagementTool tool) {
        final JdbcEnvironment jdbcEnvironment = serviceRegistry.getService(JdbcEnvironment.class);
        try {
            return new DatabaseInformationImpl(serviceRegistry, jdbcEnvironment, context, ddlTransactionIsolator, tool);
        }
        catch (final SQLException e) {
            throw jdbcEnvironment.getSqlExceptionHelper().convert(e, "Unable to build DatabaseInformation");
        }
    }
    
    public static SqlStringGenerationContext createSqlStringGenerationContext(final ExecutionOptions options, final Metadata metadata) {
        final Database database = metadata.getDatabase();
        return SqlStringGenerationContextImpl.fromConfigurationMap(database.getJdbcEnvironment(), database, options.getConfigurationValues());
    }
    
    public static void applySqlStrings(final String[] sqlStrings, final Formatter formatter, final ExecutionOptions options, final GenerationTarget... targets) {
        if (sqlStrings == null) {
            return;
        }
        for (final String sqlString : sqlStrings) {
            applySqlString(sqlString, formatter, options, targets);
        }
    }
    
    public static void applySqlString(final String sqlString, final Formatter formatter, final ExecutionOptions options, final GenerationTarget... targets) {
        if (StringHelper.isEmpty(sqlString)) {
            return;
        }
        final String sqlStringFormatted = formatter.format(sqlString);
        for (final GenerationTarget target : targets) {
            try {
                target.accept(sqlStringFormatted);
            }
            catch (final CommandAcceptanceException e) {
                options.getExceptionHandler().handleException(e);
            }
        }
    }
    
    public static void applyScript(final ExecutionOptions options, final SqlScriptCommandExtractor commandExtractor, final Dialect dialect, final ScriptSourceInput scriptInput, final Formatter formatter, final GenerationTarget[] targets) {
        final List<String> commands = scriptInput.extract(reader -> commandExtractor.extractCommands(reader, dialect));
        for (final GenerationTarget target : targets) {
            target.beforeScript(scriptInput);
        }
        for (final String command : commands) {
            applySqlString(command, formatter, options, targets);
        }
    }
    
    static {
        log = CoreLogging.messageLogger(Helper.class);
        COMMA_PATTERN = Pattern.compile("\\s*,\\s*");
    }
}
