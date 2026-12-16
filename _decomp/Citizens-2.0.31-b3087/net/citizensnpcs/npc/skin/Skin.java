// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.skin;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import com.google.common.collect.Iterables;
import javax.annotation.Nullable;
import net.citizensnpcs.npc.profile.ProfileFetcher;
import com.mojang.authlib.GameProfile;
import net.citizensnpcs.npc.profile.ProfileRequest;
import net.citizensnpcs.npc.profile.ProfileFetchHandler;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.event.SpawnReason;
import net.citizensnpcs.api.event.DespawnReason;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.trait.Trait;
import org.bukkit.ChatColor;
import net.citizensnpcs.trait.SkinTrait;
import com.google.common.base.Preconditions;
import java.util.WeakHashMap;
import java.util.UUID;
import com.mojang.authlib.properties.Property;
import org.bukkit.scheduler.BukkitTask;
import java.util.Map;

public class Skin
{
    private boolean fetching;
    private int fetchRetries;
    private boolean hasFetched;
    private volatile boolean isValid;
    private final Map<SkinnableEntity, Void> pending;
    private BukkitTask retryTask;
    private volatile Property skinData;
    private volatile UUID skinId;
    private final String skinName;
    private static final Map<String, Skin> CACHE;
    public static final String CACHED_SKIN_UUID_METADATA = "cached-skin-uuid";
    public static final String CACHED_SKIN_UUID_NAME_METADATA = "cached-skin-uuid-name";
    
    Skin(final String skinName) {
        this.fetchRetries = -1;
        this.isValid = true;
        this.pending = new WeakHashMap<SkinnableEntity, Void>(15);
        this.skinName = skinName.toLowerCase();
        synchronized (Skin.CACHE) {
            if (Skin.CACHE.containsKey(this.skinName)) {
                throw new IllegalArgumentException("There is already a skin named " + skinName);
            }
            Skin.CACHE.put(this.skinName, this);
        }
    }
    
    public boolean apply(final SkinnableEntity entity) {
        Preconditions.checkNotNull((Object)entity);
        final NPC npc = entity.getNPC();
        final SkinTrait skinTrait = npc.getOrAddTrait(SkinTrait.class);
        final String cachedName = npc.data().get("cached-skin-uuid-name");
        final String texture = skinTrait.getTexture();
        if (this.skinName.equals(cachedName) && texture != null && !texture.equals("cache")) {
            final Property localData = new Property("textures", texture, skinTrait.getSignature());
            setNPCTexture(entity, localData);
            if (entity.getNPC().data().has("player-skin-use-latest")) {
                entity.getNPC().data().remove("player-skin-use-latest");
            }
            if (!skinTrait.shouldUpdateSkins()) {
                return true;
            }
        }
        if (this.hasSkinData()) {
            setNPCSkinData(entity, this.skinName, this.skinId, this.skinData);
            return true;
        }
        final String defaultSkinName = ChatColor.stripColor(npc.getName()).toLowerCase();
        if (npc.hasTrait(SkinTrait.class) && this.skinName.equals(defaultSkinName) && !npc.getOrAddTrait(SkinTrait.class).fetchDefaultSkin()) {
            return false;
        }
        if (this.hasFetched) {
            return true;
        }
        if (!this.fetching) {
            this.fetch();
        }
        this.pending.put(entity, null);
        return false;
    }
    
    public void applyAndRespawn(final SkinnableEntity entity) {
        Preconditions.checkNotNull((Object)entity);
        if (!this.apply(entity)) {
            return;
        }
        final NPC npc = entity.getNPC();
        if (!npc.isSpawned()) {
            return;
        }
        Bukkit.getServer().getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                npc.despawn(DespawnReason.PENDING_RESPAWN);
                npc.spawn(npc.getStoredLocation(), SpawnReason.RESPAWN);
            }
        });
    }
    
    private void fetch() {
        final int maxRetries = Settings.Setting.MAX_NPC_SKIN_RETRIES.asInt();
        if (maxRetries > -1 && this.fetchRetries >= maxRetries) {
            if (Messaging.isDebugging()) {
                Messaging.debug("Reached max skin fetch retries for '" + this.skinName + "'");
            }
            return;
        }
        if (this.skinName.length() < 3 || this.skinName.length() > 16) {
            if (Messaging.isDebugging()) {
                Messaging.debug("Skin name invalid length '" + this.skinName + "'");
            }
            return;
        }
        if (this.skinName.toLowerCase().startsWith("cit-")) {
            return;
        }
        this.fetching = true;
        ProfileFetcher.fetch(this.skinName, new ProfileFetchHandler() {
            @Override
            public void onResult(final ProfileRequest request) {
                Skin.this.hasFetched = true;
                switch (request.getResult()) {
                    case NOT_FOUND: {
                        Skin.this.isValid = false;
                        break;
                    }
                    case TOO_MANY_REQUESTS: {
                        if (maxRetries == 0) {
                            break;
                        }
                        Skin.this.fetchRetries++;
                        final long delay = Settings.Setting.NPC_SKIN_RETRY_DELAY.asTicks();
                        Skin.this.retryTask = Bukkit.getScheduler().runTaskLater(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                Skin.this.fetch();
                            }
                        }, delay);
                        Messaging.idebug(() -> "Retrying skin fetch for '" + Skin.this.skinName + "' in " + delay + " ticks.");
                        break;
                    }
                    case SUCCESS: {
                        final GameProfile profile = request.getProfile();
                        Skin.this.setData(profile);
                        break;
                    }
                }
            }
        });
    }
    
    private void fetchForced() {
        final int maxRetries = Settings.Setting.MAX_NPC_SKIN_RETRIES.asInt();
        if (maxRetries > -1 && this.fetchRetries >= maxRetries) {
            Messaging.idebug(() -> "Reached max skin fetch retries for '" + this.skinName + "'");
            return;
        }
        if (this.skinName.length() < 3 || this.skinName.length() > 16) {
            Messaging.idebug(() -> "Skin name invalid length '" + this.skinName + "'");
            return;
        }
        if (this.skinName.toLowerCase().startsWith("cit-")) {
            return;
        }
        this.fetching = true;
        ProfileFetcher.fetchForced(this.skinName, new ProfileFetchHandler() {
            @Override
            public void onResult(final ProfileRequest request) {
                Skin.this.hasFetched = true;
                switch (request.getResult()) {
                    case NOT_FOUND: {
                        Skin.this.isValid = false;
                        break;
                    }
                    case TOO_MANY_REQUESTS: {
                        if (maxRetries == 0) {
                            break;
                        }
                        Skin.this.fetchRetries++;
                        final int delay = Settings.Setting.NPC_SKIN_RETRY_DELAY.asTicks();
                        Skin.this.retryTask = Bukkit.getScheduler().runTaskLater(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                Skin.this.fetchForced();
                            }
                        }, (long)delay);
                        Messaging.idebug(() -> "Retrying skin fetch for '" + Skin.this.skinName + "' in " + delay + " ticks.");
                        break;
                    }
                    case SUCCESS: {
                        final GameProfile profile = request.getProfile();
                        Skin.this.setData(profile);
                        break;
                    }
                }
            }
        });
    }
    
    @Nullable
    public UUID getSkinId() {
        return this.skinId;
    }
    
    public String getSkinName() {
        return this.skinName;
    }
    
    public boolean hasSkinData() {
        return this.skinData != null;
    }
    
    public boolean isValid() {
        return this.isValid;
    }
    
    private void setData(@Nullable final GameProfile profile) {
        if (profile == null) {
            this.isValid = false;
            return;
        }
        if (!profile.getName().toLowerCase().equals(this.skinName)) {
            Messaging.debug("GameProfile name (" + profile.getName() + ") and skin name (" + this.skinName + ") do not match. Has the user renamed recently?");
        }
        this.skinId = profile.getId();
        this.skinData = (Property)Iterables.getFirst((Iterable)profile.getProperties().get((Object)"textures"), (Object)null);
        final List<SkinnableEntity> entities = new ArrayList<SkinnableEntity>(this.pending.keySet());
        for (final SkinnableEntity entity : entities) {
            this.applyAndRespawn(entity);
        }
        this.pending.clear();
    }
    
    public static void clearCache() {
        synchronized (Skin.CACHE) {
            for (final Skin skin : Skin.CACHE.values()) {
                skin.pending.clear();
                if (skin.retryTask != null) {
                    skin.retryTask.cancel();
                }
            }
            Skin.CACHE.clear();
        }
    }
    
    public static Skin get(final SkinnableEntity entity) {
        return get(entity, false);
    }
    
    public static Skin get(final SkinnableEntity entity, final boolean forceUpdate) {
        Preconditions.checkNotNull((Object)entity);
        final String skinName = entity.getSkinName().toLowerCase();
        return get(skinName, forceUpdate);
    }
    
    public static Skin get(String skinName, final boolean forceUpdate) {
        Preconditions.checkNotNull((Object)skinName);
        skinName = skinName.toLowerCase();
        Skin skin;
        synchronized (Skin.CACHE) {
            skin = Skin.CACHE.get(skinName);
        }
        if (skin == null) {
            skin = new Skin(skinName);
        }
        else if (forceUpdate) {
            skin.fetchForced();
        }
        return skin;
    }
    
    private static void setNPCSkinData(final SkinnableEntity entity, final String skinName, final UUID skinId, final Property skinProperty) {
        final NPC npc = entity.getNPC();
        final SkinTrait skinTrait = npc.getOrAddTrait(SkinTrait.class);
        npc.data().setPersistent("cached-skin-uuid-name", skinName);
        npc.data().setPersistent("cached-skin-uuid", skinId.toString());
        if (skinProperty.getValue() != null) {
            skinTrait.setTexture(skinProperty.getValue(), (skinProperty.getSignature() == null) ? "" : skinProperty.getSignature());
            setNPCTexture(entity, skinProperty);
        }
        else {
            skinTrait.clearTexture();
        }
    }
    
    private static void setNPCTexture(final SkinnableEntity entity, final Property skinProperty) {
        final GameProfile profile = entity.getProfile();
        final Property current = (Property)Iterables.getFirst((Iterable)profile.getProperties().get((Object)"textures"), (Object)null);
        if (current != null && current.getValue().equals(skinProperty.getValue()) && current.getSignature() != null && current.getSignature().equals(skinProperty.getSignature())) {
            return;
        }
        profile.getProperties().removeAll((Object)"textures");
        profile.getProperties().put((Object)"textures", (Object)skinProperty);
    }
    
    static {
        CACHE = new HashMap<String, Skin>(20);
    }
}
