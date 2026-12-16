// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity;

import org.bukkit.entity.Player;
import net.citizensnpcs.npc.skin.Skin;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import net.minecraft.server.v1_16_R3.PlayerInteractManager;
import com.mojang.authlib.GameProfile;
import net.citizensnpcs.trait.ScoreboardTrait;
import net.citizensnpcs.Settings;
import net.citizensnpcs.util.Util;
import java.util.UUID;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.npc.AbstractEntityController;

public class HumanController extends AbstractEntityController
{
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final WorldServer nmsWorld = ((CraftWorld)at.getWorld()).getHandle();
        final String coloredName = npc.getFullName();
        String name = (coloredName.length() > 16) ? coloredName.substring(0, 16) : coloredName;
        UUID uuid = npc.getUniqueId();
        if (uuid.version() == 4) {
            long msb = uuid.getMostSignificantBits();
            msb &= 0xFFFFFFFFFFFFBFFFL;
            msb |= 0x2000L;
            uuid = new UUID(msb, uuid.getLeastSignificantBits());
        }
        final String teamName = Util.getTeamName(uuid);
        if (npc.requiresNameHologram()) {
            name = teamName;
        }
        if (Settings.Setting.USE_SCOREBOARD_TEAMS.asBoolean()) {
            npc.getOrAddTrait(ScoreboardTrait.class).createTeam(name);
        }
        final GameProfile profile = new GameProfile(uuid, name);
        final EntityHumanNPC handle = new EntityHumanNPC((MinecraftServer)nmsWorld.getServer().getServer(), nmsWorld, profile, new PlayerInteractManager(nmsWorld), npc);
        final Skin skin = handle.getSkinTracker().getSkin();
        if (skin != null) {
            skin.apply(handle);
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                if (HumanController.this.getBukkitEntity() == null || !HumanController.this.getBukkitEntity().isValid() || HumanController.this.getBukkitEntity() != handle.getBukkitEntity()) {
                    return;
                }
                final boolean removeFromPlayerList = npc.data().get("removefromplayerlist", Settings.Setting.REMOVE_PLAYERS_FROM_PLAYER_LIST.asBoolean());
                NMS.addOrRemoveFromPlayerList((Entity)HumanController.this.getBukkitEntity(), removeFromPlayerList);
            }
        }, 20L);
        handle.getBukkitEntity().setSleepingIgnored(true);
        return (Entity)handle.getBukkitEntity();
    }
    
    public Player getBukkitEntity() {
        return (Player)super.getBukkitEntity();
    }
}
