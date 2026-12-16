// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud;

import lombok.Generated;
import org.bukkit.event.EventHandler;
import dev.lone.itemsadder.api.Events.ItemsAdderLoadDataEvent;
import ru.elementcraft.abilitieshud.utils.IAUtils;
import java.util.List;
import ru.elementcraft.abilitieshud.commands.ElementAbilitiesHudCommand;
import ru.elementcraft.abilitieshud.commands.BMenuCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.abilitieshud.listeners.CooldownListener;
import ru.elementcraft.abilitieshud.listeners.BookListener;
import ru.elementcraft.abilitieshud.listeners.PlayerListener;
import java.util.function.Consumer;
import ru.elementcraft.abilitieshud.utils.KorraUtils;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import ru.elementcraft.abilitieshud.configuration.ConfigurationWrapperModelsCooldown;
import ru.elementcraft.abilitieshud.configuration.ConfigurationWrapperModelsActive;
import ru.elementcraft.abilitieshud.configuration.ConfigurationWrapperDescriptions;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.abilitieshud.configuration.ConfigurationWrapperSettings;
import ru.elementcraft.abilitieshud.configuration.objects.Messages;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.abilitieshud.configuration.ModelsCooldown;
import ru.elementcraft.abilitieshud.configuration.ModelsActive;
import ru.elementcraft.abilitieshud.configuration.Descriptions;
import ru.elementcraft.abilitieshud.configuration.Settings;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class AbilitiesHud extends JavaPlugin implements Listener
{
    static AbilitiesHud instance;
    static ConfigurationProvider<Settings> settingsProvider;
    static ConfigurationProvider<Descriptions> descriptionsProvider;
    static ConfigurationProvider<ModelsActive> modelsActiveProvider;
    static ConfigurationProvider<ModelsCooldown> modelsCooldownProvider;
    Map<String, Integer> cooldowns;
    
    public AbilitiesHud() {
        this.cooldowns = new HashMap<String, Integer>();
    }
    
    public static Settings getSettings() {
        return (Settings)getSettingsProvider().get();
    }
    
    public static Descriptions getDescriptions() {
        return (Descriptions)getDescriptionsProvider().get();
    }
    
    public static ModelsActive getModelsActive() {
        return (ModelsActive)getModelsActiveProvider().get();
    }
    
    public static ModelsCooldown getModelsCooldown() {
        return (ModelsCooldown)getModelsCooldownProvider().get();
    }
    
    public static Messages messages() {
        return getSettings().getMessages();
    }
    
    public void onEnable() {
        AbilitiesHud.instance = this;
        AbilitiesHud.settingsProvider = ConfigurationWrapperSettings.create((Plugin)this);
        AbilitiesHud.descriptionsProvider = ConfigurationWrapperDescriptions.createDescriptions((Plugin)this);
        AbilitiesHud.modelsActiveProvider = ConfigurationWrapperModelsActive.createModelsActive((Plugin)this);
        AbilitiesHud.modelsCooldownProvider = ConfigurationWrapperModelsCooldown.createModelsCooldown((Plugin)this);
        final Map<String, String> descriptionsReplacements = new HashMap<String, String>();
        final List<String> keysToRemove = new ArrayList<String>();
        ((Descriptions)AbilitiesHud.descriptionsProvider.get()).getBindings().forEach((key, value) -> {
            final String updatedKey = key.toLowerCase().strip();
            if (updatedKey.equals(key)) {
                return;
            }
            else {
                descriptionsReplacements.put(updatedKey, value);
                keysToRemove.add(key);
                return;
            }
        });
        if (!keysToRemove.isEmpty()) {
            keysToRemove.forEach(k -> ((Descriptions)AbilitiesHud.descriptionsProvider.get()).getBindings().remove(k));
            ((Descriptions)AbilitiesHud.descriptionsProvider.get()).getBindings().putAll(descriptionsReplacements);
            AbilitiesHud.descriptionsProvider.save();
        }
        Bukkit.getScheduler().runTaskTimer((Plugin)this, () -> Bukkit.getOnlinePlayers().forEach(KorraUtils::sendHud), (long)getSettings().getHudSendPeriod(), (long)getSettings().getHudSendPeriod());
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new PlayerListener(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new BookListener(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new CooldownListener(), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).command(new Class[] { BMenuCommand.class, ElementAbilitiesHudCommand.class }).register();
        try {
            this.loadSettings(false);
        }
        catch (final Throwable t) {}
    }
    
    public void loadSettings(final boolean logError) {
        BindingGui.loadSettings();
        IAUtils.load(logError);
    }
    
    @EventHandler
    public void onItemsLoaded(final ItemsAdderLoadDataEvent e) {
        this.loadSettings(true);
    }
    
    @Generated
    public static AbilitiesHud getInstance() {
        return AbilitiesHud.instance;
    }
    
    @Generated
    public static ConfigurationProvider<Settings> getSettingsProvider() {
        return AbilitiesHud.settingsProvider;
    }
    
    @Generated
    public static ConfigurationProvider<Descriptions> getDescriptionsProvider() {
        return AbilitiesHud.descriptionsProvider;
    }
    
    @Generated
    public static ConfigurationProvider<ModelsActive> getModelsActiveProvider() {
        return AbilitiesHud.modelsActiveProvider;
    }
    
    @Generated
    public static ConfigurationProvider<ModelsCooldown> getModelsCooldownProvider() {
        return AbilitiesHud.modelsCooldownProvider;
    }
    
    @Generated
    public Map<String, Integer> getCooldowns() {
        return this.cooldowns;
    }
}
