// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles;

import lombok.Generated;
import ru.elementcraft.elementtitles.api.TPlayer;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import ru.elementcraft.elementtitles.api.TitleSelector;
import ru.elementcraft.elementtitles.database.StorageExecutions;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class ElementTitlesPlaceholder extends PlaceholderExpansion
{
    private final StorageExecutions storageExecutions;
    private final TitleSelector titleSelector;
    
    public String getIdentifier() {
        return "elementtitles";
    }
    
    public String getAuthor() {
        return "BlackGooDNether";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public String onPlaceholderRequest(final Player p, final String identifier) {
        if (p == null) {
            return "";
        }
        final TPlayer tPlayer = this.storageExecutions.getTPlayer(p.getName());
        if (identifier.equals("title")) {
            if (tPlayer == null) {
                return "";
            }
            final String selectTitle = tPlayer.getSelectedTitle();
            if (selectTitle == null) {
                return "";
            }
            final String title = ChatColor.translateAlternateColorCodes('&', this.titleSelector.getTitleByNumber(selectTitle).getTitle());
            if (title.isEmpty()) {
                return "";
            }
            return title;
        }
        else {
            if (!identifier.equals("titletab")) {
                return "";
            }
            if (tPlayer == null) {
                return "";
            }
            final String selectTitle = tPlayer.getSelectedTitle();
            if (selectTitle == null) {
                return "";
            }
            final String title = ChatColor.translateAlternateColorCodes('&', this.titleSelector.getTitleByNumber(selectTitle).getTitle());
            if (title.isEmpty()) {
                return "";
            }
            return title;
        }
    }
    
    @Generated
    public ElementTitlesPlaceholder(final StorageExecutions storageExecutions, final TitleSelector titleSelector) {
        this.storageExecutions = storageExecutions;
        this.titleSelector = titleSelector;
    }
}
