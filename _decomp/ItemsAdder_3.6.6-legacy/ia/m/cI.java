// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.block.Biome;
import org.bukkit.event.entity.CreatureSpawnEvent$SpawnReason;
import dev.lone.itemsadder.Main;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import java.util.List;
import org.bukkit.entity.EntityType;
import java.util.HashMap;

public class ci implements U
{
    private final HashMap<EntityType, List<de>> ox;
    
    public ci(final Plugin plugin) {
        this.ox = new HashMap<EntityType, List<de>>();
        sf.a((Listener)this, plugin);
        if (Main.Ac) {
            new cj(plugin, this);
        }
    }
    
    public HashMap<EntityType, List<de>> eN() {
        return this.ox;
    }
    
    public void eO() {
        final Collection<eL> l = G.k().l("mob");
        if (l == null) {
            return;
        }
        for (eL el : l) {
            if (el.gQ().cI(el.gT() + ".behaviours") == null) {
                return;
            }
            final ConfigurationSection cy = el.gQ().cY(el.gT() + ".behaviours." + "mob" + ".replace_mobs_spawn");
            if (cy == null) {
                continue;
            }
            final bL bl = (bL)el.uu.aK("mob");
            for (String s : cy.getKeys(false)) {
                final EntityType value = EntityType.valueOf(cy.getString(s + ".type"));
                final de de = new de(el, bl, value, CreatureSpawnEvent$SpawnReason.valueOf(cy.getString(s + ".reason", "NATURAL")), cy.getDouble(s + ".chance", 100.0), rS.valueOf(cy.getString(s + ".time.start", "ANY")), rS.valueOf(cy.getString(s + ".time.end", "ANY")), cy.getInt(s + ".min_height", 0), cy.getInt(s + ".max_height", -1), cy.getInt(s + ".min_sky_light", 0), cy.getInt(s + ".max_sky_light", -1));
                de.m(cy.getBoolean(s + ".spawn_another", false));
                de.X(cy.getString(s + ".replace_mythicmob.name", (String)null));
                de.n(cy.getBoolean(s + ".replace_mythicmob.always", false));
                if (cy.contains("biomes")) {
                    for (final String s2 : cy.getStringList("biomes")) {
                        if (rR.el(s2.toUpperCase())) {
                            de.a(Biome.valueOf(s2.toUpperCase()));
                        }
                    }
                }
                if (!this.ox.containsKey(value)) {
                    this.ox.put(value, new ArrayList<de>());
                }
                this.ox.get(value).add(de);
                if (de.bE() != null) {
                    bl.a(de);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void b(final CreatureSpawnEvent creatureSpawnEvent) {
        final List list = this.ox.get(creatureSpawnEvent.getEntityType());
        if (list == null) {
            return;
        }
        for (final de de : list) {
            if (!de.a(creatureSpawnEvent)) {
                return;
            }
            de.i((Entity)creatureSpawnEvent.getEntity());
        }
    }
}
