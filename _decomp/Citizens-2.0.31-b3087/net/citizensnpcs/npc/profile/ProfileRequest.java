// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.profile;

import org.bukkit.Bukkit;
import net.citizensnpcs.api.CitizensAPI;
import javax.annotation.Nullable;
import java.util.ArrayDeque;
import com.google.common.base.Preconditions;
import com.mojang.authlib.GameProfile;
import java.util.Deque;

public class ProfileRequest
{
    private Deque<ProfileFetchHandler> handlers;
    private final String playerName;
    private GameProfile profile;
    private volatile ProfileFetchResult result;
    
    public ProfileRequest(final String playerName, final ProfileFetchHandler handler) {
        this.result = ProfileFetchResult.PENDING;
        Preconditions.checkNotNull((Object)playerName);
        this.playerName = playerName;
        if (handler != null) {
            this.addHandler(handler);
        }
    }
    
    public void addHandler(final ProfileFetchHandler handler) {
        Preconditions.checkNotNull((Object)handler);
        if (this.result != ProfileFetchResult.PENDING) {
            handler.onResult(this);
            return;
        }
        if (this.handlers == null) {
            this.handlers = new ArrayDeque<ProfileFetchHandler>();
        }
        this.handlers.addLast(handler);
    }
    
    public String getPlayerName() {
        return this.playerName;
    }
    
    @Nullable
    public GameProfile getProfile() {
        return this.profile;
    }
    
    public ProfileFetchResult getResult() {
        return this.result;
    }
    
    void setResult(@Nullable final GameProfile profile, final ProfileFetchResult result) {
        if (!CitizensAPI.hasImplementation()) {
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                ProfileRequest.this.profile = profile;
                ProfileRequest.this.result = result;
                if (ProfileRequest.this.handlers == null) {
                    return;
                }
                while (!ProfileRequest.this.handlers.isEmpty()) {
                    ProfileRequest.this.handlers.removeFirst().onResult(ProfileRequest.this);
                }
                ProfileRequest.this.handlers = null;
            }
        });
    }
}
