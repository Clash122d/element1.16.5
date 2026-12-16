// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.Location;
import java.util.ArrayList;
import net.citizensnpcs.util.Anchor;
import java.util.List;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("anchors")
public class Anchors extends Trait
{
    private final List<Anchor> anchors;
    
    public Anchors() {
        super("anchors");
        this.anchors = new ArrayList<Anchor>();
    }
    
    public boolean addAnchor(final String name, final Location location) {
        final Anchor newAnchor = new Anchor(name, location);
        if (this.anchors.contains(newAnchor)) {
            return false;
        }
        this.anchors.add(newAnchor);
        return true;
    }
    
    @EventHandler
    private void checkWorld(final WorldLoadEvent event) {
        for (final Anchor anchor : this.anchors) {
            if (!anchor.isLoaded()) {
                anchor.load();
            }
        }
    }
    
    public Anchor getAnchor(final String name) {
        for (final Anchor anchor : this.anchors) {
            if (anchor.getName().equalsIgnoreCase(name)) {
                return anchor;
            }
        }
        return null;
    }
    
    public List<Anchor> getAnchors() {
        return this.anchors;
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        for (final DataKey sub : key.getRelative("list").getIntegerSubKeys()) {
            final String[] parts = sub.getString("").split(";");
            try {
                final Location location = new Location(Bukkit.getServer().getWorld(parts[1]), (double)Double.valueOf(parts[2]), (double)Double.valueOf(parts[3]), (double)Double.valueOf(parts[4]));
                this.anchors.add(new Anchor(parts[0], location));
            }
            catch (final NumberFormatException e) {
                Messaging.logTr("citizens.notifications.skipping-invalid-anchor", sub.name(), e.getMessage());
            }
            catch (final NullPointerException e2) {
                this.anchors.add(new Anchor(parts[0], sub.getString("").split(";", 2)[1]));
            }
        }
    }
    
    public boolean removeAnchor(final Anchor anchor) {
        if (this.anchors.contains(anchor)) {
            this.anchors.remove(anchor);
            return true;
        }
        return false;
    }
    
    @Override
    public void save(final DataKey key) {
        key.removeKey("list");
        for (int i = 0; i < this.anchors.size(); ++i) {
            key.setString("list." + String.valueOf(i), this.anchors.get(i).stringValue());
        }
    }
}
