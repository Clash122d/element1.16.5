// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint;

import com.google.common.collect.Maps;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.persistence.PersistenceLoader;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.editor.Editor;
import net.citizensnpcs.api.command.CommandContext;
import java.util.Iterator;
import net.citizensnpcs.util.StringHelper;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.command.CommandSender;
import java.util.Map;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("waypoints")
public class Waypoints extends Trait
{
    private WaypointProvider provider;
    private String providerName;
    private static final Map<String, Class<? extends WaypointProvider>> PROVIDERS;
    
    public Waypoints() {
        super("waypoints");
        this.providerName = "linear";
    }
    
    private WaypointProvider create(final Class<? extends WaypointProvider> clazz) {
        try {
            return (WaypointProvider)clazz.newInstance();
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public void describeProviders(final CommandSender sender) {
        Messaging.sendTr(sender, "citizens.waypoints.available-providers-header", new Object[0]);
        for (final String name : Waypoints.PROVIDERS.keySet()) {
            Messaging.send(sender, "    - " + StringHelper.wrap(name));
        }
    }
    
    public WaypointProvider getCurrentProvider() {
        return this.provider;
    }
    
    public String getCurrentProviderName() {
        return this.providerName;
    }
    
    public Editor getEditor(final CommandSender player, final CommandContext args) {
        return this.provider.createEditor(player, args);
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        this.provider = null;
        this.providerName = key.getString("provider", "linear");
        for (final Map.Entry<String, Class<? extends WaypointProvider>> entry : Waypoints.PROVIDERS.entrySet()) {
            if (entry.getKey().equals(this.providerName)) {
                this.provider = this.create(entry.getValue());
                break;
            }
        }
        if (this.provider == null) {
            return;
        }
        PersistenceLoader.load(this.provider, key.getRelative(this.providerName));
        if (this.npc != null) {
            this.provider.onSpawn(this.npc);
        }
    }
    
    @Override
    public void onAttach() {
        this.provider = new LinearWaypointProvider(this.npc);
    }
    
    @Override
    public void onSpawn() {
        if (this.provider != null) {
            this.provider.onSpawn(this.getNPC());
        }
    }
    
    @Override
    public void save(final DataKey key) {
        if (this.provider == null) {
            return;
        }
        PersistenceLoader.save(this.provider, key.getRelative(this.providerName));
        key.setString("provider", this.providerName);
    }
    
    public boolean setWaypointProvider(String name) {
        name = name.toLowerCase();
        final Class<? extends WaypointProvider> clazz = Waypoints.PROVIDERS.get(name);
        if (this.provider != null) {
            this.provider.onRemove();
        }
        if (clazz == null || (this.provider = this.create(clazz)) == null) {
            return false;
        }
        this.providerName = name;
        if (this.npc != null && this.npc.isSpawned()) {
            this.provider.onSpawn(this.npc);
        }
        return true;
    }
    
    public static void registerWaypointProvider(final Class<? extends WaypointProvider> clazz, final String name) {
        Waypoints.PROVIDERS.put(name, clazz);
    }
    
    static {
        (PROVIDERS = Maps.newHashMap()).put("linear", LinearWaypointProvider.class);
        Waypoints.PROVIDERS.put("wander", WanderWaypointProvider.class);
        Waypoints.PROVIDERS.put("guided", GuidedWaypointProvider.class);
    }
}
