// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.perworldinventory;

import java.util.Set;
import me.ebonjaeger.perworldinventory.Group;
import java.util.Collections;
import org.bukkit.GameMode;
import java.util.UUID;
import java.util.Objects;
import me.ebonjaeger.perworldinventory.data.ProfileKey;

public class ProfileId
{
    final ProfileKey profileKey;
    
    public ProfileId(final ProfileKey profileKey) {
        this.profileKey = Objects.requireNonNull(profileKey);
    }
    
    public ProfileId(final PerWorldInventoryHook hook, final PwiCommandArgs commandArgs, final UUID playerId) {
        GameMode gameMode = commandArgs.gameMode;
        if (gameMode == null || !hook.pwiInventoriesPerGameMode()) {
            gameMode = GameMode.SURVIVAL;
        }
        Group group;
        if (commandArgs.group != null) {
            group = commandArgs.group;
            if (commandArgs.world != null) {
                group.addWorld(commandArgs.world);
            }
        }
        else if (commandArgs.world != null) {
            group = hook.getGroupForWorld(commandArgs.world);
        }
        else {
            group = new Group("", (Set)Collections.emptySet(), gameMode, (String)null);
        }
        this.profileKey = new ProfileKey(playerId, group, gameMode);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ProfileId)) {
            return false;
        }
        final ProfileId that = (ProfileId)o;
        return this.profileKey.equals((Object)that.profileKey);
    }
    
    @Override
    public int hashCode() {
        return this.profileKey.hashCode();
    }
    
    @Override
    public String toString() {
        return "ProfileId(" + this.profileKey.toString() + ")";
    }
}
