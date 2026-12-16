// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper;

import java.util.Arrays;
import ru.boomearo.langhelper.versions.Translate1_21_R1;
import ru.boomearo.langhelper.versions.Translate1_20_R4;
import ru.boomearo.langhelper.versions.Translate1_20_R3;
import ru.boomearo.langhelper.versions.Translate1_20_R2;
import ru.boomearo.langhelper.versions.Translate1_20_R1;
import ru.boomearo.langhelper.versions.Translate1_19_R3;
import ru.boomearo.langhelper.versions.Translate1_18_R2;
import ru.boomearo.langhelper.versions.Translate1_17_R1;
import ru.boomearo.langhelper.versions.Translate1_16_R3;
import ru.boomearo.langhelper.versions.Translate1_15_R1;
import ru.boomearo.langhelper.versions.Translate1_14_R1;
import ru.boomearo.langhelper.versions.Translate1_13_R2;
import ru.boomearo.langhelper.versions.Translate1_12_R1;
import lombok.Generated;
import java.util.regex.Matcher;
import ru.boomearo.langhelper.versions.exceptions.LangException;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.logging.Level;
import ru.boomearo.langhelper.versions.exceptions.LangVersionException;
import org.bukkit.command.CommandExecutor;
import ru.boomearo.langhelper.commands.langhelper.LangHelperCommandExecutor;
import ru.boomearo.langhelper.versions.TranslatedMessages;
import org.bukkit.plugin.Plugin;
import ru.boomearo.langhelper.versions.DefaultTranslateManager;
import ru.boomearo.langhelper.managers.ConfigManager;
import ru.boomearo.langhelper.versions.TranslationVersionWrapper;
import java.util.List;
import java.util.regex.Pattern;
import org.bukkit.plugin.java.JavaPlugin;

public class LangHelper extends JavaPlugin
{
    private static final Pattern VERSION_PATTERN;
    private static final List<TranslationVersionWrapper> VERSIONS;
    private static LangHelper instance;
    private ConfigManager configManager;
    private DefaultTranslateManager translateManager;
    
    public LangHelper() {
        this.translateManager = null;
    }
    
    public void onEnable() {
        LangHelper.instance = this;
        (this.configManager = new ConfigManager((Plugin)this)).load();
        try {
            (this.translateManager = this.matchVersion((Plugin)this, this.configManager)).reloadLanguages();
            for (TranslatedMessages tra : this.translateManager.getAllTranslate()) {
                String languageName = tra.getTranslate("language.name");
                if (languageName == null) {
                    languageName = "Unknown-name";
                }
                String languageRegion = tra.getTranslate("language.region");
                if (languageRegion == null) {
                    languageRegion = "Unknown-region";
                }
                this.getLogger().info("Language '" + tra.getLangType().name() + " [" + languageName + "-" + languageRegion + "]' successfully loaded. Translation keys: " + tra.getAllTranslate().size());
            }
            this.getCommand("langhelper").setExecutor((CommandExecutor)new LangHelperCommandExecutor(this, this.configManager, this.translateManager));
            this.getLogger().info("Plugin successfully enabled!");
        }
        catch (final LangVersionException e) {
            this.getLogger().warning("Failed to get server version: " + e.getMessage());
        }
        catch (final Exception e2) {
            this.getLogger().log(Level.SEVERE, "Failed to load translate manager", e2);
        }
    }
    
    public void onDisable() {
        this.getLogger().info("Plugin successfully disabled!");
    }
    
    private DefaultTranslateManager matchVersion(final Plugin plugin, final ConfigManager configManager) throws LangVersionException {
        try {
            final String bukkitVersion = Bukkit.getServer().getBukkitVersion();
            this.getLogger().log(Level.INFO, "Detected bukkit version " + bukkitVersion);
            return (DefaultTranslateManager)LangHelper.VERSIONS.stream().filter(translationVersionWrapper -> {
                final Matcher matcher = LangHelper.VERSION_PATTERN.matcher(bukkitVersion);
                return matcher.find() && matcher.group().equals(translationVersionWrapper.version());
            }).findFirst().orElseThrow(() -> new LangException("Version " + bukkitVersion + " is not supported!")).clazz().getConstructor(Plugin.class, ConfigManager.class).newInstance(plugin, configManager);
        }
        catch (final Exception e) {
            throw new LangVersionException(e.getMessage());
        }
    }
    
    @Generated
    public ConfigManager getConfigManager() {
        return this.configManager;
    }
    
    @Generated
    public DefaultTranslateManager getTranslateManager() {
        return this.translateManager;
    }
    
    @Generated
    public static LangHelper getInstance() {
        return LangHelper.instance;
    }
    
    static {
        VERSION_PATTERN = Pattern.compile("\\d+\\.\\d+(?:\\.\\d+)?");
        VERSIONS = Arrays.asList(new TranslationVersionWrapper("1.12.2", Translate1_12_R1.class), new TranslationVersionWrapper("1.13.2", Translate1_13_R2.class), new TranslationVersionWrapper("1.14.4", Translate1_14_R1.class), new TranslationVersionWrapper("1.15.2", Translate1_15_R1.class), new TranslationVersionWrapper("1.16.5", Translate1_16_R3.class), new TranslationVersionWrapper("1.17.1", Translate1_17_R1.class), new TranslationVersionWrapper("1.18.2", Translate1_18_R2.class), new TranslationVersionWrapper("1.19.4", Translate1_19_R3.class), new TranslationVersionWrapper("1.20", Translate1_20_R1.class), new TranslationVersionWrapper("1.20.1", Translate1_20_R1.class), new TranslationVersionWrapper("1.20.2", Translate1_20_R2.class), new TranslationVersionWrapper("1.20.3", Translate1_20_R3.class), new TranslationVersionWrapper("1.20.4", Translate1_20_R3.class), new TranslationVersionWrapper("1.20.5", Translate1_20_R4.class), new TranslationVersionWrapper("1.20.6", Translate1_20_R4.class), new TranslationVersionWrapper("1.21", Translate1_21_R1.class), new TranslationVersionWrapper("1.21.1", Translate1_21_R1.class));
        LangHelper.instance = null;
    }
}
