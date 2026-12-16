// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.util;

import java.util.Objects;
import ru.anime.automine.automine.AutoMine;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import ru.anime.automine.Main;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class AutoMinePlaceholder extends PlaceholderExpansion
{
    private final Main plugin;
    
    public AutoMinePlaceholder(final Main plugin) {
        this.plugin = plugin;
    }
    
    @NotNull
    public String getAuthor() {
        return null;
    }
    
    public boolean persist() {
        return true;
    }
    
    @NotNull
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    public String getIdentifier() {
        return "am";
    }
    
    public String onPlaceholderRequest(final Player player, final String identifier) {
        if (identifier.startsWith("current_")) {
            final String key = identifier.replace("current_", "");
            final AutoMine autoMine = Main.autoMines.get(key);
            if (autoMine != null) {
                return autoMine.getPresently().getName();
            }
            return "\u0410\u0432\u0442\u043e-\u0448\u0430\u0445\u0442\u0430 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430!!";
        }
        else {
            if (!identifier.startsWith("next_")) {
                if (identifier.startsWith("time_")) {
                    final String key = identifier.replace("time_", "");
                    final AutoMine autoMine = Main.autoMines.get(key);
                    if (autoMine == null) {
                        return "\u0410\u0432\u0442\u043e-\u0448\u0430\u0445\u0442\u0430 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430!!";
                    }
                    if (Objects.equals(Main.getCfg().getString("TypeFormat"), "integer")) {
                        return FormatTime.integerFormat(autoMine.getTime());
                    }
                    if (Objects.equals(Main.getCfg().getString("TypeFormat"), "string")) {
                        return FormatTime.stringFormat(autoMine.getTime());
                    }
                }
                return null;
            }
            final String key = identifier.replace("next_", "");
            final AutoMine autoMine = Main.autoMines.get(key);
            if (autoMine != null) {
                return autoMine.getNext().getName();
            }
            return "\u0410\u0432\u0442\u043e-\u0448\u0430\u0445\u0442\u0430 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430!!";
        }
    }
}
