// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api;

import net.citizensnpcs.api.ai.speech.SpeechContext;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import net.citizensnpcs.api.trait.TraitFactory;
import org.bukkit.plugin.Plugin;
import net.citizensnpcs.api.npc.NPCSelector;
import java.io.File;
import net.citizensnpcs.api.command.CommandManager;
import net.citizensnpcs.api.npc.MemoryNPCDataStore;
import net.citizensnpcs.api.npc.NPCRegistry;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.scripting.ScriptCompiler;

public final class CitizensAPI
{
    private static CitizensPlugin instance;
    private static ScriptCompiler scriptCompiler;
    
    private CitizensAPI() {
    }
    
    public static NPCRegistry createAnonymousNPCRegistry(final NPCDataStore store) {
        return getImplementation().createAnonymousNPCRegistry(store);
    }
    
    public static NPCRegistry createCitizensBackedNPCRegistry(final NPCDataStore store) {
        return getImplementation().createCitizensBackedNPCRegistry(store);
    }
    
    public static NPCRegistry createInMemoryNPCRegistry(final String name) {
        return getImplementation().createNamedNPCRegistry(name, new MemoryNPCDataStore());
    }
    
    public static NPCRegistry createNamedNPCRegistry(final String name, final NPCDataStore store) {
        return getImplementation().createNamedNPCRegistry(name, store);
    }
    
    public static CommandManager getCommandManager() {
        return getImplementation().getCommandManager();
    }
    
    public static File getDataFolder() {
        return getImplementation().getDataFolder();
    }
    
    public static NPCSelector getDefaultNPCSelector() {
        return getImplementation().getDefaultNPCSelector();
    }
    
    private static CitizensPlugin getImplementation() {
        if (CitizensAPI.instance == null) {
            throw new IllegalStateException("no implementation set");
        }
        return CitizensAPI.instance;
    }
    
    private static ClassLoader getImplementationClassLoader() {
        return getImplementation().getOwningClassLoader();
    }
    
    public static LocationLookup getLocationLookup() {
        return getImplementation().getLocationLookup();
    }
    
    public static NPCRegistry getNamedNPCRegistry(final String name) {
        return getImplementation().getNamedNPCRegistry(name);
    }
    
    public static NMSHelper getNMSHelper() {
        return getImplementation().getNMSHelper();
    }
    
    public static Iterable<NPCRegistry> getNPCRegistries() {
        return getImplementation().getNPCRegistries();
    }
    
    public static NPCRegistry getNPCRegistry() {
        return getImplementation().getNPCRegistry();
    }
    
    public static Plugin getPlugin() {
        return (Plugin)getImplementation();
    }
    
    public static ScriptCompiler getScriptCompiler() {
        if (CitizensAPI.scriptCompiler == null && getImplementation() != null) {
            CitizensAPI.scriptCompiler = new ScriptCompiler(getImplementationClassLoader());
        }
        return CitizensAPI.scriptCompiler;
    }
    
    public static File getScriptFolder() {
        return getImplementation().getScriptFolder();
    }
    
    public static TraitFactory getTraitFactory() {
        return getImplementation().getTraitFactory();
    }
    
    public static boolean hasImplementation() {
        return CitizensAPI.instance != null;
    }
    
    public static void registerEvents(final Listener listener) {
        if (Bukkit.getServer() != null && getPlugin() != null) {
            Bukkit.getPluginManager().registerEvents(listener, getPlugin());
        }
    }
    
    public static void removeNamedNPCRegistry(final String name) {
        getImplementation().removeNamedNPCRegistry(name);
    }
    
    public static void setImplementation(final CitizensPlugin implementation) {
        if (implementation != null && hasImplementation()) {
            getImplementation().onImplementationChanged();
        }
        CitizensAPI.instance = implementation;
    }
    
    public static void shutdown() {
        if (CitizensAPI.scriptCompiler == null) {
            return;
        }
        CitizensAPI.instance = null;
        CitizensAPI.scriptCompiler.interrupt();
        CitizensAPI.scriptCompiler = null;
    }
    
    public static void talk(final SpeechContext context) {
        getImplementation().talk(context);
    }
    
    static {
        CitizensAPI.instance = null;
    }
}
