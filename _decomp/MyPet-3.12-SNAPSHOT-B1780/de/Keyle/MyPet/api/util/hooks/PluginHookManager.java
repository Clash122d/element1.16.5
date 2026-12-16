// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks;

import org.bukkit.plugin.Plugin;
import java.util.Optional;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.Iterator;
import org.apache.commons.lang.ClassUtils;
import org.bukkit.Bukkit;
import java.lang.annotation.Annotation;
import java.io.File;
import de.Keyle.MyPet.MyPetApi;
import java.util.ArrayDeque;
import java.util.HashMap;
import de.Keyle.MyPet.api.util.configuration.ConfigurationYAML;
import java.util.Queue;
import java.util.Map;
import com.google.common.collect.ArrayListMultimap;

public class PluginHookManager
{
    protected ArrayListMultimap<Class<? extends PluginHook>, PluginHook> hooks;
    protected Map<String, PluginHook> hookByName;
    protected Map<Class<? extends PluginHook>, PluginHook> hookByClass;
    protected Queue<PluginHook> registeredHooks;
    public ConfigurationYAML config;
    
    public PluginHookManager() {
        this.hooks = (ArrayListMultimap<Class<? extends PluginHook>, PluginHook>)ArrayListMultimap.create();
        this.hookByName = new HashMap<String, PluginHook>();
        this.hookByClass = new HashMap<Class<? extends PluginHook>, PluginHook>();
        this.registeredHooks = new ArrayDeque<PluginHook>();
        final File hookConfigFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "hooks-config.yml");
        this.config = new ConfigurationYAML(hookConfigFile);
        this.config.getConfig().options().header("#######################################################################\n               This is the hook configuration of MyPet                #\n                 You can find more info on the wiki:                  #\n  https://wiki.mypet-plugin.de/setup/configurations/hooks-config.yml  #\n#######################################################################\n");
        this.config.getConfig().options().copyHeader(true);
        this.config.getConfig().options().copyDefaults(true);
    }
    
    public void registerHook(final Class<? extends PluginHook> hookClass) {
        if (hookClass.isAnnotationPresent(PluginHookName.class)) {
            final PluginHookName hookNameAnnotation = hookClass.getAnnotation(PluginHookName.class);
            final String pluginName = hookNameAnnotation.value();
            if (!hookNameAnnotation.classPath().equalsIgnoreCase("")) {
                if (!isPluginAvailable(pluginName, hookNameAnnotation.classPath())) {
                    return;
                }
            }
            else if (!this.isPluginAvailable(pluginName)) {
                return;
            }
            try {
                final PluginHook hook = (PluginHook)hookClass.newInstance();
                this.registeredHooks.add(hook);
            }
            catch (final Throwable e) {
                MyPetApi.getLogger().warning("Error occured while enabling " + pluginName + " (" + Bukkit.getPluginManager().getPlugin(pluginName).getDescription().getVersion() + ") hook.");
                e.printStackTrace();
            }
        }
    }
    
    public boolean enableHook(final PluginHook hook) {
        try {
            final PluginHookName hookNameAnnotation = hook.getClass().getAnnotation(PluginHookName.class);
            if (!hookNameAnnotation.classPath().equalsIgnoreCase("")) {
                if (!isPluginUsable(hook.getPluginName(), hookNameAnnotation.classPath())) {
                    return false;
                }
            }
            else if (!this.isPluginUsable(hook.getPluginName())) {
                return false;
            }
            final boolean enable = this.loadHookConfig(hook);
            this.config.saveConfig();
            if (enable && hook.onEnable()) {
                boolean genericHook = true;
                for (final Object o : ClassUtils.getAllInterfaces((Class)hook.getClass())) {
                    if (o != PluginHook.class && PluginHook.class.isAssignableFrom((Class<?>)o)) {
                        this.hooks.put((Object)o, (Object)hook);
                        genericHook = false;
                    }
                }
                if (genericHook) {
                    this.hooks.put((Object)PluginHook.class, (Object)hook);
                }
                this.hookByName.put(hook.getPluginName(), hook);
                this.hookByClass.put(hook.getClass(), hook);
                String message = hook.getPluginName();
                message = message + " (" + Bukkit.getPluginManager().getPlugin(hook.getPluginName()).getDescription().getVersion() + ")";
                if (!hookNameAnnotation.classPath().equalsIgnoreCase("")) {
                    message = message + " (" + hookNameAnnotation.classPath() + ")";
                }
                message += hook.getActivationMessage();
                MyPetApi.getLogger().info(message + " hook activated.");
                return true;
            }
        }
        catch (final Throwable e) {
            MyPetApi.getLogger().warning("Error occured while enabling " + hook.getPluginName() + " (" + Bukkit.getPluginManager().getPlugin(hook.getPluginName()).getDescription().getVersion() + ") hook.");
            e.printStackTrace();
        }
        return false;
    }
    
    protected boolean loadHookConfig(final PluginHook hook) {
        boolean enable = true;
        final FileConfiguration config = this.config.getConfig();
        if (config.contains(hook.getPluginName())) {
            enable = config.getBoolean(hook.getPluginName() + ".Enabled", true);
        }
        else {
            config.addDefault(hook.getPluginName() + ".Enabled", (Object)true);
        }
        final ConfigurationSection pluginSection = config.getConfigurationSection(hook.getPluginName());
        if (pluginSection != null) {
            hook.loadConfig(pluginSection);
        }
        return enable;
    }
    
    public void enableHooks() {
        while (!this.registeredHooks.isEmpty()) {
            final PluginHook hook = this.registeredHooks.poll();
            this.enableHook(hook);
        }
    }
    
    public void disableHooks() {
        for (final PluginHook hook : this.hooks.values()) {
            hook.onDisable();
        }
        this.hooks.clear();
        this.hookByName.clear();
        this.hookByClass.clear();
    }
    
    public void disableHook(final PluginHook hook) {
        hook.onDisable();
        for (final Object o : ClassUtils.getAllInterfaces((Class)hook.getClass())) {
            if (o != PluginHook.class && PluginHook.class.isAssignableFrom((Class<?>)o)) {
                this.hooks.remove(o, (Object)hook);
            }
        }
        this.hooks.removeAll((Object)hook.getClass());
        this.hookByName.remove(hook.getPluginName());
        this.hookByClass.remove(hook.getClass());
    }
    
    public <T extends PluginHook> List<T> getHooks() {
        return new ArrayList<T>((Collection<? extends T>)this.hookByName.values());
    }
    
    public <T extends PluginHook> List<T> getHooks(final Class<? extends T> hookClass) {
        return this.hooks.get((Object)hookClass);
    }
    
    public boolean hasHooks(final Class<? extends PluginHook> hookClass) {
        return this.hooks.containsKey((Object)hookClass);
    }
    
    public <T extends PluginHook> T getHook(final Class<? extends T> hookClass) {
        return (T)this.hookByClass.get(hookClass);
    }
    
    public PluginHook getHook(final String name) {
        return this.hookByName.get(name);
    }
    
    public boolean isHookActive(final String name) {
        return this.hookByName.containsKey(name);
    }
    
    public boolean isHookActive(final Class<? extends PluginHook> hookClass) {
        return this.hookByClass.containsKey(hookClass);
    }
    
    public <T extends JavaPlugin> Optional<T> getPluginInstance(final Class<T> clazz) {
        try {
            final T plugin = (T)JavaPlugin.getPlugin((Class)clazz);
            if (plugin != null) {
                return Optional.of(plugin);
            }
        }
        catch (final NoSuchMethodError e) {
            Block_5: {
                for (final Plugin p : Bukkit.getPluginManager().getPlugins()) {
                    if (clazz.isInstance(p)) {
                        break Block_5;
                    }
                }
                return Optional.empty();
            }
            final Plugin p;
            final T plugin2 = clazz.cast(p);
            return Optional.of(plugin2);
        }
        return Optional.empty();
    }
    
    public <T extends JavaPlugin> Optional<T> getPluginInstance(final String pluginName) {
        final Plugin plugin = Bukkit.getPluginManager().getPlugin(pluginName);
        if (plugin == null) {
            for (final Plugin p : Bukkit.getPluginManager().getPlugins()) {
                if (p.getName().equalsIgnoreCase(pluginName)) {
                    return Optional.of((T)p);
                }
            }
            return Optional.empty();
        }
        return Optional.of((T)plugin);
    }
    
    public boolean isPluginUsable(final String pluginName) {
        final JavaPlugin plugin = (JavaPlugin)Bukkit.getPluginManager().getPlugin(pluginName);
        return plugin != null && plugin.isEnabled();
    }
    
    public static boolean isPluginUsable(final String pluginName, final String className) {
        final JavaPlugin plugin = (JavaPlugin)Bukkit.getPluginManager().getPlugin(pluginName);
        return plugin != null && plugin.isEnabled() && plugin.getClass().getName().equals(className);
    }
    
    public boolean isPluginAvailable(final String pluginName) {
        final JavaPlugin plugin = (JavaPlugin)Bukkit.getPluginManager().getPlugin(pluginName);
        return plugin != null;
    }
    
    public static boolean isPluginAvailable(final String pluginName, final String className) {
        final JavaPlugin plugin = (JavaPlugin)Bukkit.getPluginManager().getPlugin(pluginName);
        return plugin != null && plugin.getClass().getName().equals(className);
    }
    
    public ConfigurationYAML getConfig() {
        return this.config;
    }
}
