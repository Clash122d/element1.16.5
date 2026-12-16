// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.perworldinventory;

import com.janboerman.invsee.utils.Compat;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.UUID;
import org.bukkit.profile.PlayerTextures;
import org.bukkit.profile.PlayerProfile;

public class FakePlayerProfile implements PlayerProfile
{
    private final FakePlayer player;
    private PlayerTextures textures;
    
    public FakePlayerProfile(final FakePlayer fakePlayer) {
        this.player = fakePlayer;
    }
    
    @Nullable
    public UUID getUniqueId() {
        return this.player.getUniqueId();
    }
    
    @Nullable
    public String getName() {
        return this.player.getName();
    }
    
    @NotNull
    public PlayerTextures getTextures() {
        return this.textures;
    }
    
    public void setTextures(@Nullable final PlayerTextures playerTextures) {
        this.textures = playerTextures;
    }
    
    public boolean isComplete() {
        return false;
    }
    
    @NotNull
    public CompletableFuture<PlayerProfile> update() {
        return CompletableFuture.completedFuture((PlayerProfile)this);
    }
    
    @NotNull
    public PlayerProfile clone() {
        return (PlayerProfile)this;
    }
    
    @NotNull
    public Map<String, Object> serialize() {
        return Compat.mapOfEntries(Compat.mapEntry("uuid", this.getUniqueId().toString()), Compat.mapEntry("name", this.getName()), Compat.mapEntry("textures", this.getTextures()));
    }
}
