// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.placeholder;

import org.by1337.bauction.lang.Lang;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.util.NameKey;
import org.bukkit.entity.Player;
import org.by1337.bauction.Main;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class PlaceholderHook extends PlaceholderExpansion
{
    private static final Placeholder placeholder;
    
    @NotNull
    public String getIdentifier() {
        return "BAuction";
    }
    
    @NotNull
    public String getAuthor() {
        return "By1337";
    }
    
    @NotNull
    public String getVersion() {
        return Main.getInstance().getDescription().getVersion();
    }
    
    public boolean persist() {
        return true;
    }
    
    @Nullable
    public String onPlaceholderRequest(final Player player, @NotNull final String params) {
        final String[] args = params.split("_");
        if (!params.startsWith("ah_size_")) {
            return PlaceholderHook.placeholder.process(player, args);
        }
        final String s = params.substring("ah_size_".length());
        if (s.equals("any")) {
            return String.valueOf(Main.getStorage().getSellItemsSize());
        }
        final NameKey category = new NameKey(s);
        return String.valueOf(Main.getStorage().getCountItemsByCategory(category));
    }
    
    static {
        placeholder = new Placeholder(null).addSubPlaceholder(new Placeholder("player").addSubPlaceholder(new Placeholder("deal").addSubPlaceholder(new Placeholder("sum").executor(player -> {
            if (player == null) {
                return "player is null!";
            }
            else {
                return String.valueOf(Main.getStorage().getUser(player.getUniqueId()).getDealSum());
            }
        })).addSubPlaceholder(new Placeholder("count").executor(player -> {
            if (player == null) {
                return "player is null!";
            }
            else {
                return String.valueOf(Main.getStorage().getUserOrCreate(player).getDealCount());
            }
        }))).addSubPlaceholder(new Placeholder("selling").addSubPlaceholder(new Placeholder("item").addSubPlaceholder(new Placeholder("count").executor(player -> {
            if (player == null) {
                return "player is null!";
            }
            else {
                return String.valueOf(Main.getStorage().sellItemsCountByUser(player.getUniqueId()));
            }
        })))).addSubPlaceholder(new Placeholder("not").addSubPlaceholder(new Placeholder("sold").addSubPlaceholder(new Placeholder("item").addSubPlaceholder(new Placeholder("count").executor(player -> {
            if (player == null) {
                return "player is null!";
            }
            else {
                return String.valueOf(Main.getStorage().unsoldItemsCountByUser(player.getUniqueId()));
            }
        }))))).addSubPlaceholder(new Placeholder("external").addSubPlaceholder(new Placeholder("slots").addSubPlaceholder(new Placeholder("count").executor(player -> {
            if (player == null) {
                return "player is null!";
            }
            else {
                return String.valueOf(Main.getStorage().getUserOrCreate(player).getExternalSlots());
            }
        })))).addSubPlaceholder(new Placeholder("external").addSubPlaceholder(new Placeholder("sell").addSubPlaceholder(new Placeholder("time").executor(player -> {
            if (player == null) {
                return "player is null!";
            }
            else {
                final long time = Main.getStorage().getUserOrCreate(player).getExternalSellTime();
                if (time == 0L) {
                    return Lang.getMessage("has_no_external_time");
                }
                else {
                    return Main.getTimeUtil().getFormat(Main.getStorage().getUserOrCreate(player).getExternalSellTime() + System.currentTimeMillis(), false);
                }
            }
        })))));
    }
}
