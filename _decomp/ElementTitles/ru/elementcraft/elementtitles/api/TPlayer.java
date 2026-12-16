// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.api;

import lombok.Generated;
import org.bukkit.entity.Player;
import ru.elementcraft.elementtitles.ElementTitles;
import org.bukkit.Bukkit;
import java.util.List;

public class TPlayer
{
    private final String playerName;
    private final List<String> titles;
    private String selectedTitle;
    
    public void addTitle(final String title) {
        this.titles.add(title);
    }
    
    public long getBalance() {
        final Player player = Bukkit.getPlayer(this.playerName);
        return ElementTitles.getInstance().getEconomy().getBalance(player);
    }
    
    @Generated
    public TPlayer(final String playerName, final List<String> titles) {
        this.selectedTitle = null;
        this.playerName = playerName;
        this.titles = titles;
    }
    
    @Generated
    public TPlayer(final String playerName, final List<String> titles, final String selectedTitle) {
        this.selectedTitle = null;
        this.playerName = playerName;
        this.titles = titles;
        this.selectedTitle = selectedTitle;
    }
    
    @Generated
    public String getPlayerName() {
        return this.playerName;
    }
    
    @Generated
    public List<String> getTitles() {
        return this.titles;
    }
    
    @Generated
    public String getSelectedTitle() {
        return this.selectedTitle;
    }
    
    @Generated
    public void setSelectedTitle(final String selectedTitle) {
        this.selectedTitle = selectedTitle;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TPlayer)) {
            return false;
        }
        final TPlayer other = (TPlayer)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$playerName = this.getPlayerName();
        final Object other$playerName = other.getPlayerName();
        Label_0065: {
            if (this$playerName == null) {
                if (other$playerName == null) {
                    break Label_0065;
                }
            }
            else if (this$playerName.equals(other$playerName)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$titles = this.getTitles();
        final Object other$titles = other.getTitles();
        Label_0102: {
            if (this$titles == null) {
                if (other$titles == null) {
                    break Label_0102;
                }
            }
            else if (this$titles.equals(other$titles)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$selectedTitle = this.getSelectedTitle();
        final Object other$selectedTitle = other.getSelectedTitle();
        if (this$selectedTitle == null) {
            if (other$selectedTitle == null) {
                return true;
            }
        }
        else if (this$selectedTitle.equals(other$selectedTitle)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof TPlayer;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $playerName = this.getPlayerName();
        result = result * 59 + (($playerName == null) ? 43 : $playerName.hashCode());
        final Object $titles = this.getTitles();
        result = result * 59 + (($titles == null) ? 43 : $titles.hashCode());
        final Object $selectedTitle = this.getSelectedTitle();
        result = result * 59 + (($selectedTitle == null) ? 43 : $selectedTitle.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TPlayer(playerName=" + this.getPlayerName() + ", titles=" + String.valueOf(this.getTitles()) + ", selectedTitle=" + this.getSelectedTitle();
    }
}
