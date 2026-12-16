// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.tags;

import me.onlyfire.firefreeze.utils.ColorUtil;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.entity.Player;

public class FreezeTags
{
    private String provider;
    
    public FreezeTags(final String provider) {
        this.provider = provider;
    }
    
    public void setPrefix(final Player player) {
        final String prefix = ColorUtil.colorize(Firefreeze.getInstance().getConfigFile().getString("freeze_methods.tab_prefix_suffix.prefix"));
        final String suffix = ColorUtil.colorize(Firefreeze.getInstance().getConfigFile().getString("freeze_methods.tab_prefix_suffix.suffix"));
    }
    
    public void removePrefix(final Player player) {
    }
}
