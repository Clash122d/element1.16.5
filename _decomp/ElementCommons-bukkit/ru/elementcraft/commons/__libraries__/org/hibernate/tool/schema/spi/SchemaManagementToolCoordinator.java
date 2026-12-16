// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ContributableDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.TargetType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.Helper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.ExceptionHandlerLoggedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.ExceptionHandlerHaltImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.Action;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class SchemaManagementToolCoordinator
{
    private static final Logger log;
    
    public static void process(final Metadata metadata, final ServiceRegistry serviceRegistry, final Map<String, Object> configurationValues, final DelayedDropRegistry delayedDropRegistry) {
        final Set<ActionGrouping> groupings = ActionGrouping.interpret(metadata, configurationValues);
        if (groupings.isEmpty()) {
            SchemaManagementToolCoordinator.log.debug("No actions found; doing nothing");
            return;
        }
        Map<Action, Set<String>> databaseActionMap = null;
        Map<Action, Set<String>> scriptActionMap = null;
        Set<String> contributors = null;
        for (final ActionGrouping grouping : groupings) {
            if (grouping.databaseAction != Action.NONE) {
                if (databaseActionMap == null) {
                    databaseActionMap = new HashMap<Action, Set<String>>();
                    contributors = new HashSet<String>();
                    databaseActionMap.put(grouping.databaseAction, contributors);
                }
                else {
                    contributors = databaseActionMap.computeIfAbsent(grouping.databaseAction, action -> new HashSet());
                }
                contributors.add(grouping.contributor);
            }
            if (grouping.scriptAction != Action.NONE) {
                if (scriptActionMap == null) {
                    scriptActionMap = new HashMap<Action, Set<String>>();
                    contributors = new HashSet<String>();
                    scriptActionMap.put(grouping.scriptAction, contributors);
                }
                else {
                    contributors = scriptActionMap.computeIfAbsent(grouping.scriptAction, action -> new HashSet());
                }
                contributors.add(grouping.contributor);
            }
        }
        final SchemaManagementTool tool = serviceRegistry.getService(SchemaManagementTool.class);
        final ConfigurationService configService = serviceRegistry.requireService(ConfigurationService.class);
        final boolean haltOnError = configService.getSetting("hibernate.hbm2ddl.halt_on_error", StandardConverters.BOOLEAN, false);
        final ExceptionHandler exceptionHandler = haltOnError ? ExceptionHandlerHaltImpl.INSTANCE : ExceptionHandlerLoggedImpl.INSTANCE;
        final ExecutionOptions executionOptions = buildExecutionOptions(configurationValues, exceptionHandler);
        if (scriptActionMap != null) {
            scriptActionMap.forEach((action, contributors) -> performScriptAction(action, metadata, tool, serviceRegistry, executionOptions, configService));
        }
        if (databaseActionMap != null) {
            databaseActionMap.forEach((action, contributors) -> {
                performDatabaseAction(action, metadata, tool, serviceRegistry, executionOptions, exportable -> contributors.contains(exportable.getContributor()));
                if (action == Action.CREATE_DROP) {
                    delayedDropRegistry.registerOnCloseAction(tool.getSchemaDropper(configurationValues).buildDelayedAction(metadata, executionOptions, exportable -> contributors.contains(exportable.getContributor()), buildDatabaseTargetDescriptor(configurationValues, DropSettingSelector.INSTANCE, serviceRegistry)));
                }
            });
        }
    }
    
    public static ExecutionOptions buildExecutionOptions(final Map<String, Object> configurationValues, final ExceptionHandler exceptionHandler) {
        return new ExecutionOptions() {
            @Override
            public boolean shouldManageNamespaces() {
                return Helper.interpretNamespaceHandling(configurationValues);
            }
            
            @Override
            public Map<String, Object> getConfigurationValues() {
                return configurationValues;
            }
            
            @Override
            public ExceptionHandler getExceptionHandler() {
                return exceptionHandler;
            }
        };
    }
    
    @Deprecated(forRemoval = true)
    public static ExecutionOptions buildExecutionOptions(final Map<String, Object> configurationValues, final SchemaFilter schemaFilter, final ExceptionHandler exceptionHandler) {
        return buildExecutionOptions(configurationValues, exceptionHandler);
    }
    
    private static void performDatabaseAction(final Action action, final Metadata metadata, final SchemaManagementTool tool, final ServiceRegistry serviceRegistry, final ExecutionOptions executionOptions, final ContributableMatcher contributableInclusionFilter) {
        switch (action) {
            case CREATE_ONLY: {
                final JpaTargetAndSourceDescriptor createDescriptor = buildDatabaseTargetDescriptor(executionOptions.getConfigurationValues(), CreateSettingSelector.INSTANCE, serviceRegistry);
                tool.getSchemaCreator(executionOptions.getConfigurationValues()).doCreation(metadata, executionOptions, contributableInclusionFilter, createDescriptor, createDescriptor);
                break;
            }
            case CREATE:
            case CREATE_DROP: {
                final JpaTargetAndSourceDescriptor dropDescriptor = buildDatabaseTargetDescriptor(executionOptions.getConfigurationValues(), DropSettingSelector.INSTANCE, serviceRegistry);
                tool.getSchemaDropper(executionOptions.getConfigurationValues()).doDrop(metadata, executionOptions, contributableInclusionFilter, dropDescriptor, dropDescriptor);
                final JpaTargetAndSourceDescriptor createDescriptor2 = buildDatabaseTargetDescriptor(executionOptions.getConfigurationValues(), CreateSettingSelector.INSTANCE, serviceRegistry);
                tool.getSchemaCreator(executionOptions.getConfigurationValues()).doCreation(metadata, executionOptions, contributableInclusionFilter, createDescriptor2, createDescriptor2);
                break;
            }
            case DROP: {
                final JpaTargetAndSourceDescriptor dropDescriptor = buildDatabaseTargetDescriptor(executionOptions.getConfigurationValues(), DropSettingSelector.INSTANCE, serviceRegistry);
                tool.getSchemaDropper(executionOptions.getConfigurationValues()).doDrop(metadata, executionOptions, contributableInclusionFilter, dropDescriptor, dropDescriptor);
                break;
            }
            case UPDATE: {
                final JpaTargetAndSourceDescriptor migrateDescriptor = buildDatabaseTargetDescriptor(executionOptions.getConfigurationValues(), MigrateSettingSelector.INSTANCE, serviceRegistry);
                tool.getSchemaMigrator(executionOptions.getConfigurationValues()).doMigration(metadata, executionOptions, contributableInclusionFilter, migrateDescriptor);
                break;
            }
            case VALIDATE: {
                tool.getSchemaValidator(executionOptions.getConfigurationValues()).doValidation(metadata, executionOptions, contributableInclusionFilter);
                break;
            }
            case TRUNCATE: {
                tool.getSchemaTruncator(executionOptions.getConfigurationValues()).doTruncate(metadata, executionOptions, contributableInclusionFilter, buildDatabaseTargetDescriptor(executionOptions.getConfigurationValues(), CreateSettingSelector.INSTANCE, serviceRegistry));
                break;
            }
        }
    }
    
    private static JpaTargetAndSourceDescriptor buildDatabaseTargetDescriptor(final Map<?, ?> configurationValues, final SettingSelector settingSelector, final ServiceRegistry serviceRegistry) {
        final Object scriptSourceSetting = settingSelector.getScriptSourceSetting(configurationValues);
        final SourceType sourceType = SourceType.interpret(settingSelector.getSourceTypeSetting(configurationValues), (scriptSourceSetting != null) ? SourceType.SCRIPT : SourceType.METADATA);
        final boolean includesScripts = sourceType != SourceType.METADATA;
        if (includesScripts && scriptSourceSetting == null) {
            throw new SchemaManagementException("Schema generation configuration indicated to include CREATE scripts, but no script was specified");
        }
        final ScriptSourceInput scriptSourceInput = includesScripts ? Helper.interpretScriptSourceSetting(scriptSourceSetting, serviceRegistry.getService(ClassLoaderService.class), (String)configurationValues.get("hibernate.hbm2ddl.charset_name")) : null;
        return new JpaTargetAndSourceDescriptor() {
            @Override
            public EnumSet<TargetType> getTargetTypes() {
                return EnumSet.of(TargetType.DATABASE);
            }
            
            @Override
            public ScriptTargetOutput getScriptTargetOutput() {
                return null;
            }
            
            @Override
            public SourceType getSourceType() {
                return sourceType;
            }
            
            @Override
            public ScriptSourceInput getScriptSourceInput() {
                return scriptSourceInput;
            }
        };
    }
    
    private static void performScriptAction(final Action scriptAction, final Metadata metadata, final SchemaManagementTool tool, final ServiceRegistry serviceRegistry, final ExecutionOptions executionOptions, final ConfigurationService configurationService) {
        switch (scriptAction) {
            case CREATE_ONLY: {
                final JpaTargetAndSourceDescriptor createDescriptor = buildScriptTargetDescriptor(executionOptions.getConfigurationValues(), CreateSettingSelector.INSTANCE, serviceRegistry, configurationService);
                tool.getSchemaCreator(executionOptions.getConfigurationValues()).doCreation(metadata, executionOptions, contributed -> true, createDescriptor, createDescriptor);
                break;
            }
            case CREATE:
            case CREATE_DROP: {
                final JpaTargetAndSourceDescriptor dropDescriptor = buildScriptTargetDescriptor(executionOptions.getConfigurationValues(), DropSettingSelector.INSTANCE, serviceRegistry, configurationService);
                tool.getSchemaDropper(executionOptions.getConfigurationValues()).doDrop(metadata, executionOptions, contributed -> true, dropDescriptor, dropDescriptor);
                final JpaTargetAndSourceDescriptor createDescriptor2 = buildScriptTargetDescriptor(executionOptions.getConfigurationValues(), CreateSettingSelector.INSTANCE, serviceRegistry, configurationService);
                tool.getSchemaCreator(executionOptions.getConfigurationValues()).doCreation(metadata, executionOptions, contributed -> true, createDescriptor2, createDescriptor2);
                break;
            }
            case DROP: {
                final JpaTargetAndSourceDescriptor dropDescriptor = buildScriptTargetDescriptor(executionOptions.getConfigurationValues(), DropSettingSelector.INSTANCE, serviceRegistry, configurationService);
                tool.getSchemaDropper(executionOptions.getConfigurationValues()).doDrop(metadata, executionOptions, contributed -> true, dropDescriptor, dropDescriptor);
                break;
            }
            case UPDATE: {
                final JpaTargetAndSourceDescriptor migrateDescriptor = buildScriptTargetDescriptor(executionOptions.getConfigurationValues(), MigrateSettingSelector.INSTANCE, serviceRegistry, configurationService);
                tool.getSchemaMigrator(executionOptions.getConfigurationValues()).doMigration(metadata, executionOptions, contributed -> true, migrateDescriptor);
                break;
            }
            case VALIDATE: {
                throw new SchemaManagementException("VALIDATE is not valid SchemaManagementTool action for script output");
            }
        }
    }
    
    private static JpaTargetAndSourceDescriptor buildScriptTargetDescriptor(final Map<?, ?> configurationValues, final SettingSelector settingSelector, final ServiceRegistry serviceRegistry, final ConfigurationService configurationService) {
        final Object scriptSourceSetting = settingSelector.getScriptSourceSetting(configurationValues);
        final SourceType sourceType = SourceType.interpret(settingSelector.getSourceTypeSetting(configurationValues), (scriptSourceSetting != null) ? SourceType.SCRIPT : SourceType.METADATA);
        final boolean includesScripts = sourceType != SourceType.METADATA;
        if (includesScripts && scriptSourceSetting == null) {
            throw new SchemaManagementException("Schema generation configuration indicated to include CREATE scripts, but no script was specified");
        }
        final String charsetName = (String)configurationValues.get("hibernate.hbm2ddl.charset_name");
        final ScriptSourceInput scriptSourceInput = includesScripts ? Helper.interpretScriptSourceSetting(scriptSourceSetting, serviceRegistry.getService(ClassLoaderService.class), charsetName) : null;
        final boolean append = configurationService.getSetting("hibernate.hbm2ddl.schema-generation.script.append", StandardConverters.BOOLEAN, true);
        final ScriptTargetOutput scriptTargetOutput = Helper.interpretScriptTargetSetting(settingSelector.getScriptTargetSetting(configurationValues), serviceRegistry.getService(ClassLoaderService.class), charsetName, append);
        return new JpaTargetAndSourceDescriptor() {
            @Override
            public EnumSet<TargetType> getTargetTypes() {
                return EnumSet.of(TargetType.SCRIPT);
            }
            
            @Override
            public ScriptTargetOutput getScriptTargetOutput() {
                return scriptTargetOutput;
            }
            
            @Override
            public SourceType getSourceType() {
                return sourceType;
            }
            
            @Override
            public ScriptSourceInput getScriptSourceInput() {
                return scriptSourceInput;
            }
        };
    }
    
    private static Object getConfigurationValue(final Map<?, ?> configurationValues, final String referenceKey, final String legacyKey) {
        Object setting = configurationValues.get(referenceKey);
        if (setting == null) {
            setting = configurationValues.get(legacyKey);
            if (setting != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting(referenceKey, legacyKey);
            }
        }
        return setting;
    }
    
    static {
        log = Logger.getLogger(SchemaManagementToolCoordinator.class);
    }
    
    private static class CreateSettingSelector implements SettingSelector
    {
        public static final CreateSettingSelector INSTANCE;
        
        @Override
        public Object getSourceTypeSetting(final Map<?, ?> configurationValues) {
            return SchemaManagementToolCoordinator.getConfigurationValue(configurationValues, "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.create-source", "javax.persistence.schema-generation.create-source");
        }
        
        @Override
        public Object getScriptSourceSetting(final Map<?, ?> configurationValues) {
            return SchemaManagementToolCoordinator.getConfigurationValue(configurationValues, "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.create-script-source", "javax.persistence.schema-generation.create-script-source");
        }
        
        @Override
        public Object getScriptTargetSetting(final Map<?, ?> configurationValues) {
            return SchemaManagementToolCoordinator.getConfigurationValue(configurationValues, "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.create-target", "javax.persistence.schema-generation.scripts.create-target");
        }
        
        static {
            INSTANCE = new CreateSettingSelector();
        }
    }
    
    private static class DropSettingSelector implements SettingSelector
    {
        public static final DropSettingSelector INSTANCE;
        
        @Override
        public Object getSourceTypeSetting(final Map<?, ?> configurationValues) {
            return SchemaManagementToolCoordinator.getConfigurationValue(configurationValues, "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.drop-source", "javax.persistence.schema-generation.drop-source");
        }
        
        @Override
        public Object getScriptSourceSetting(final Map<?, ?> configurationValues) {
            return SchemaManagementToolCoordinator.getConfigurationValue(configurationValues, "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.drop-script-source", "javax.persistence.schema-generation.drop-script-source");
        }
        
        @Override
        public Object getScriptTargetSetting(final Map<?, ?> configurationValues) {
            return SchemaManagementToolCoordinator.getConfigurationValue(configurationValues, "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.drop-target", "javax.persistence.schema-generation.scripts.drop-target");
        }
        
        static {
            INSTANCE = new DropSettingSelector();
        }
    }
    
    private static class MigrateSettingSelector implements SettingSelector
    {
        public static final MigrateSettingSelector INSTANCE;
        
        @Override
        public Object getSourceTypeSetting(final Map<?, ?> configurationValues) {
            return SourceType.METADATA;
        }
        
        @Override
        public Object getScriptSourceSetting(final Map<?, ?> configurationValues) {
            return null;
        }
        
        @Override
        public Object getScriptTargetSetting(final Map<?, ?> configurationValues) {
            return SchemaManagementToolCoordinator.getConfigurationValue(configurationValues, "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.create-target", "javax.persistence.schema-generation.scripts.create-target");
        }
        
        static {
            INSTANCE = new MigrateSettingSelector();
        }
    }
    
    public static class ActionGrouping
    {
        private final String contributor;
        private final Action databaseAction;
        private final Action scriptAction;
        
        public ActionGrouping(final String contributor, final Action databaseAction, final Action scriptAction) {
            this.contributor = contributor;
            this.databaseAction = databaseAction;
            this.scriptAction = scriptAction;
        }
        
        public String getContributor() {
            return this.contributor;
        }
        
        public Action getDatabaseAction() {
            return this.databaseAction;
        }
        
        public Action getScriptAction() {
            return this.scriptAction;
        }
        
        @Internal
        public static ActionGrouping interpret(final Map<?, ?> configurationValues) {
            Action databaseAction = determineJpaDbActionSetting(configurationValues);
            Action scriptAction = determineJpaScriptActionSetting(configurationValues);
            if (databaseAction == null && scriptAction == null) {
                final Action autoAction = determineAutoSettingImpliedAction(configurationValues, null, null);
                if (autoAction != null) {
                    databaseAction = autoAction;
                }
            }
            if (databaseAction == null) {
                databaseAction = Action.NONE;
            }
            if (scriptAction == null) {
                scriptAction = Action.NONE;
            }
            return new ActionGrouping("orm", databaseAction, scriptAction);
        }
        
        private static Action determineJpaDbActionSetting(final Map<?, ?> configurationValues) {
            return determineJpaDbActionSetting(configurationValues, null, null);
        }
        
        @Internal
        public static Action determineJpaDbActionSetting(final Map<?, ?> configurationValues, final String contributor, final Action defaultValue) {
            final String jakartaSettingName = (contributor == null) ? "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.database.action" : ("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.database.action." + contributor);
            final String javaxSettingName = (contributor == null) ? "javax.persistence.schema-generation.database.action" : ("javax.persistence.schema-generation.database.action." + contributor);
            Object databaseActionSetting = configurationValues.get(jakartaSettingName);
            if (databaseActionSetting == null) {
                databaseActionSetting = configurationValues.get(javaxSettingName);
                if (databaseActionSetting != null) {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.schema-generation.database.action", "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.database.action");
                }
            }
            return (databaseActionSetting == null) ? defaultValue : Action.interpretJpaSetting(databaseActionSetting);
        }
        
        private static Action determineJpaScriptActionSetting(final Map<?, ?> configurationValues) {
            return determineJpaScriptActionSetting(configurationValues, null, null);
        }
        
        @Internal
        public static Action determineJpaScriptActionSetting(final Map<?, ?> configurationValues, final String contributor, final Action defaultValue) {
            final String jakartaSettingName = (contributor == null) ? "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.action" : ("ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.action." + contributor);
            final String javaxSettingName = (contributor == null) ? "javax.persistence.schema-generation.scripts.action" : ("javax.persistence.schema-generation.scripts.action." + contributor);
            Object scriptsActionSetting = configurationValues.get(jakartaSettingName);
            if (scriptsActionSetting == null) {
                scriptsActionSetting = configurationValues.get(javaxSettingName);
                if (scriptsActionSetting != null) {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.schema-generation.scripts.action", "ru.elementcraft.commons.__libraries__.jakarta.persistence.schema-generation.scripts.action");
                }
            }
            return (scriptsActionSetting == null) ? defaultValue : Action.interpretJpaSetting(scriptsActionSetting);
        }
        
        public static Action determineAutoSettingImpliedAction(final Map<?, ?> settings, final String contributor, final Action defaultValue) {
            final String settingName = (contributor == null) ? "hibernate.hbm2ddl.auto" : ("hibernate.hbm2ddl.auto." + contributor);
            final Object scriptsActionSetting = settings.get(settingName);
            if (scriptsActionSetting == null) {
                return defaultValue;
            }
            return Action.interpretHbm2ddlSetting(scriptsActionSetting);
        }
        
        public static Set<ActionGrouping> interpret(final Set<String> contributors, final Map<?, ?> configurationValues) {
            final Action rootDatabaseAction = determineJpaDbActionSetting(configurationValues, null, null);
            final Action rootScriptAction = determineJpaScriptActionSetting(configurationValues, null, null);
            final Action rootAutoAction = determineAutoSettingImpliedAction(configurationValues, null, null);
            final Set<ActionGrouping> groupings = new HashSet<ActionGrouping>(contributors.size());
            for (final String contributor : contributors) {
                Action databaseActionToUse = determineJpaDbActionSetting(configurationValues, contributor, rootDatabaseAction);
                Action scriptActionToUse = determineJpaScriptActionSetting(configurationValues, contributor, rootScriptAction);
                if (databaseActionToUse == null && scriptActionToUse == null) {
                    final Action contributorAutoSetting = determineAutoSettingImpliedAction(configurationValues, contributor, rootAutoAction);
                    if (contributorAutoSetting != null) {
                        databaseActionToUse = contributorAutoSetting;
                    }
                }
                if (databaseActionToUse == null) {
                    databaseActionToUse = Action.NONE;
                }
                if (scriptActionToUse == null) {
                    scriptActionToUse = Action.NONE;
                }
                if (databaseActionToUse == Action.NONE && scriptActionToUse == Action.NONE) {
                    SchemaManagementToolCoordinator.log.debugf("No schema actions specified for contributor `%s`; doing nothing", contributor);
                }
                else {
                    groupings.add(new ActionGrouping(contributor, databaseActionToUse, scriptActionToUse));
                }
            }
            return groupings;
        }
        
        public static Set<ActionGrouping> interpret(final Metadata metadata, final Map<?, ?> configurationValues) {
            return interpret(metadata.getContributors(), configurationValues);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ActionGrouping that = (ActionGrouping)o;
            return this.contributor.equals(that.contributor) && this.databaseAction == that.databaseAction && this.scriptAction == that.scriptAction;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.contributor);
        }
    }
    
    private interface SettingSelector
    {
        Object getSourceTypeSetting(final Map<?, ?> p0);
        
        Object getScriptSourceSetting(final Map<?, ?> p0);
        
        Object getScriptTargetSetting(final Map<?, ?> p0);
    }
}
