// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Sounds;

import org.bukkit.Location;
import org.bukkit.entity.Player;

public enum CMISoundPreset
{
    WarpGuiOpen("entity_bat_takeoff:0.5:1"), 
    TeleportHome("block_beacon_activate:2:1"), 
    TeleportWarp("entity_enderman_teleport:0.5:1"), 
    TeleportFail("entity_villager_no:2:1"), 
    PrivateMessage("entity_endermite_death:2:1"), 
    TpaRequest("block_anvil_land:0.5:2"), 
    MailNotification("entity_creeper_hurt:1:0.5"), 
    TeleportUp("entity_enderman_teleport:2:1"), 
    TeleportDown("entity_enderman_teleport:0.2:1");
    
    private String soundString;
    private CMISound sound;
    private boolean enabled;
    
    private CMISoundPreset(final String soundString) {
        this.enabled = true;
        this.soundString = soundString;
        (this.sound = new CMISound(this.soundString)).setEnabled(this.enabled);
    }
    
    public String getSoundString() {
        return this.soundString;
    }
    
    public void setSoundString(final String soundString) {
        this.soundString = soundString;
        (this.sound = new CMISound(this.soundString)).setEnabled(this.enabled);
    }
    
    public CMISound getSound() {
        return this.sound;
    }
    
    public void play(final Player player) {
        if (!this.enabled) {
            return;
        }
        if (player == null || !player.isOnline()) {
            return;
        }
        final CMISound s = this.getSound();
        if (s == null) {
            return;
        }
        s.play(player);
    }
    
    public void play(final Location loc) {
        if (!this.enabled) {
            return;
        }
        if (loc == null) {
            return;
        }
        final CMISound s = this.getSound();
        if (s == null) {
            return;
        }
        s.play(loc);
    }
    
    public void setSound(final CMISound sound) {
        (this.sound = sound).setEnabled(this.enabled);
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
        this.sound.setEnabled(enabled);
    }
}
