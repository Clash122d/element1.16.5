// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api;

import net.citizensnpcs.api.ai.speech.SpeechContext;
import net.citizensnpcs.api.trait.TraitFactory;
import java.io.File;
import net.citizensnpcs.api.npc.NPCSelector;
import net.citizensnpcs.api.command.CommandManager;
import net.citizensnpcs.api.npc.NPCRegistry;
import net.citizensnpcs.api.npc.NPCDataStore;
import org.bukkit.plugin.Plugin;

public interface CitizensPlugin extends Plugin
{
    NPCRegistry createAnonymousNPCRegistry(final NPCDataStore p0);
    
    NPCRegistry createCitizensBackedNPCRegistry(final NPCDataStore p0);
    
    NPCRegistry createNamedNPCRegistry(final String p0, final NPCDataStore p1);
    
    CommandManager getCommandManager();
    
    NPCSelector getDefaultNPCSelector();
    
    LocationLookup getLocationLookup();
    
    NPCRegistry getNamedNPCRegistry(final String p0);
    
    NMSHelper getNMSHelper();
    
    Iterable<NPCRegistry> getNPCRegistries();
    
    NPCRegistry getNPCRegistry();
    
    ClassLoader getOwningClassLoader();
    
    File getScriptFolder();
    
    TraitFactory getTraitFactory();
    
    void onImplementationChanged();
    
    void removeNamedNPCRegistry(final String p0);
    
    void setDefaultNPCDataStore(final NPCDataStore p0);
    
    void talk(final SpeechContext p0);
}
