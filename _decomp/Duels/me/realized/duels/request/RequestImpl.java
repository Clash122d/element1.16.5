// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.request;

import lombok.Generated;
import me.realized.duels.api.arena.Arena;
import org.jetbrains.annotations.Nullable;
import me.realized.duels.api.kit.Kit;
import org.bukkit.entity.Player;
import me.realized.duels.setting.Settings;
import java.util.UUID;
import me.realized.duels.api.request.Request;

public class RequestImpl implements Request
{
    private final UUID sender;
    private final UUID target;
    private final Settings settings;
    private final long creation;
    
    RequestImpl(final Player sender, final Player target, final Settings setting) {
        this.sender = sender.getUniqueId();
        this.target = target.getUniqueId();
        this.settings = setting.lightCopy();
        this.creation = System.currentTimeMillis();
    }
    
    @Nullable
    @Override
    public Kit getKit() {
        return this.settings.getKit();
    }
    
    @Nullable
    @Override
    public Arena getArena() {
        return this.settings.getArena();
    }
    
    @Override
    public boolean canBetItems() {
        return this.settings.isItemBetting();
    }
    
    @Override
    public int getBet() {
        return this.settings.getBet();
    }
    
    @Generated
    @Override
    public UUID getSender() {
        return this.sender;
    }
    
    @Generated
    @Override
    public UUID getTarget() {
        return this.target;
    }
    
    @Generated
    public Settings getSettings() {
        return this.settings;
    }
    
    @Generated
    public long getCreation() {
        return this.creation;
    }
}
