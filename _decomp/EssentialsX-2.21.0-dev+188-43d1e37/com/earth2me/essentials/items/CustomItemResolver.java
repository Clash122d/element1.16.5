// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.items;

import com.earth2me.essentials.config.ConfigurateUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;
import org.bukkit.inventory.ItemStack;
import java.io.File;
import java.util.HashMap;
import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.config.EssentialsConfiguration;
import com.earth2me.essentials.IConf;
import net.ess3.api.IItemDb;

public class CustomItemResolver implements IItemDb.ItemResolver, IConf
{
    private final EssentialsConfiguration config;
    private final Essentials ess;
    private final HashMap<String, String> map;
    
    public CustomItemResolver(final Essentials ess) {
        this.map = new HashMap<String, String>();
        this.config = new EssentialsConfiguration(new File(ess.getDataFolder(), "custom_items.yml"), "/custom_items.yml");
        this.ess = ess;
    }
    
    @Override
    public ItemStack apply(String item) {
        item = item.toLowerCase();
        if (this.map.containsKey(item)) {
            try {
                return this.ess.getItemDb().get(this.map.get(item));
            }
            catch (final Exception ex) {}
        }
        return null;
    }
    
    @Override
    public Collection<String> getNames() {
        return this.map.keySet();
    }
    
    public List<String> getAliasesFor(final String item) throws Exception {
        final List<String> results = new ArrayList<String>();
        if (item != null) {
            for (final Map.Entry<String, String> entry : this.map.entrySet()) {
                if (item.equalsIgnoreCase(this.ess.getItemDb().name(this.ess.getItemDb().get(entry.getValue())))) {
                    results.add(entry.getKey());
                }
            }
        }
        return results;
    }
    
    @Override
    public void reloadConfig() {
        this.map.clear();
        this.config.load();
        final Map<String, Object> section = ConfigurateUtil.getRawMap(this.config.getSection("aliases"));
        if (section.isEmpty()) {
            this.ess.getLogger().warning("No aliases found in custom_items.yml.");
            return;
        }
        for (final Map.Entry<String, Object> entry : section.entrySet()) {
            if (!(entry.getValue() instanceof String)) {
                continue;
            }
            final String alias = entry.getKey().toLowerCase();
            final String target = entry.getValue();
            if (!this.existsInItemDb(target)) {
                continue;
            }
            this.map.put(alias, target);
        }
    }
    
    public void setAlias(String alias, final String target) {
        alias = alias.toLowerCase();
        if (this.map.containsKey(alias) && this.map.get(alias).equalsIgnoreCase(target)) {
            return;
        }
        this.map.put(alias, target);
        this.save();
    }
    
    public void removeAlias(final String alias) {
        if (this.map.remove(alias.toLowerCase()) != null) {
            this.save();
        }
    }
    
    private void save() {
        this.config.setRaw("aliases", this.map);
        this.config.save();
    }
    
    private boolean existsInItemDb(final String item) {
        try {
            this.ess.getItemDb().get(item);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
}
