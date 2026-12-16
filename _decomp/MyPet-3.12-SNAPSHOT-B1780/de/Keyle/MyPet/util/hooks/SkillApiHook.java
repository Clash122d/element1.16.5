// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import com.sucy.skill.api.player.PlayerClass;
import java.util.Iterator;
import com.sucy.skill.api.player.PlayerData;
import org.bukkit.OfflinePlayer;
import com.sucy.skill.SkillAPI;
import com.sucy.skill.api.event.PlayerExperienceLostEvent;
import org.bukkit.event.EventHandler;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.Configuration;
import com.sucy.skill.api.event.PlayerExperienceGainEvent;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.HandlerList;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

@PluginHookName("SkillAPI")
public class SkillApiHook implements PluginHook, PlayerVersusPlayerHook
{
    public static boolean ALLOW_LEVEL_DOWNGRADE;
    public static boolean GRANT_EXP;
    public static int EXP_PERCENT;
    boolean hasFriendly;
    
    public SkillApiHook() {
        this.hasFriendly = false;
    }
    
    @Override
    public boolean onEnable() {
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
        try {
            ReflectionUtil.getClass("com.sucy.skill.data.GroupSettings").getDeclaredMethod("isFriendly", (Class[])new Class[0]);
            this.hasFriendly = true;
        }
        catch (final Exception ex) {}
        return true;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @Override
    public void loadConfig(final ConfigurationSection config) {
        config.addDefault("GrantExp", (Object)SkillApiHook.GRANT_EXP);
        config.addDefault("Allow-Level-Downgrade", (Object)SkillApiHook.ALLOW_LEVEL_DOWNGRADE);
        config.addDefault("ExpPercent", (Object)SkillApiHook.EXP_PERCENT);
        SkillApiHook.ALLOW_LEVEL_DOWNGRADE = config.getBoolean("Allow-Level-Downgrade", true);
        SkillApiHook.GRANT_EXP = config.getBoolean("GrantExp", true);
        SkillApiHook.EXP_PERCENT = config.getInt("ExpPercent", 100);
    }
    
    @EventHandler
    public void on(final PlayerExperienceGainEvent event) {
        if (SkillApiHook.GRANT_EXP) {
            final Player player = event.getPlayerData().getPlayer();
            if (player != null && MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
                final MyPetPlayer petPlayer = MyPetApi.getPlayerManager().getMyPetPlayer(player);
                if (petPlayer.hasMyPet()) {
                    final MyPet myPet = petPlayer.getMyPet();
                    if (Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE && myPet.getSkilltree() == null && !myPet.autoAssignSkilltree()) {
                        return;
                    }
                    final double exp = event.getExp() * SkillApiHook.EXP_PERCENT / 100.0;
                    myPet.getExperience().addExp(exp, true);
                }
            }
        }
    }
    
    @EventHandler
    public void on(final PlayerExperienceLostEvent event) {
        if (SkillApiHook.GRANT_EXP) {
            final Player player = event.getPlayerData().getPlayer();
            if (player != null && MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
                final MyPetPlayer petPlayer = MyPetApi.getPlayerManager().getMyPetPlayer(player);
                if (petPlayer.hasMyPet()) {
                    final MyPet myPet = petPlayer.getMyPet();
                    if (Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE && myPet.getSkilltree() == null && !myPet.autoAssignSkilltree()) {
                        return;
                    }
                    if (Configuration.LevelSystem.Experience.ALLOW_LEVEL_DOWNGRADE && SkillApiHook.ALLOW_LEVEL_DOWNGRADE) {
                        myPet.getExperience().removeExp(event.getExp() * SkillApiHook.EXP_PERCENT / 100.0);
                    }
                    else {
                        myPet.getExperience().removeCurrentExp(event.getExp() * SkillApiHook.EXP_PERCENT / 100.0);
                    }
                }
            }
        }
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            if (!this.hasFriendly || !SkillAPI.getSettings().isWorldEnabled(defender.getWorld())) {
                return true;
            }
            final PlayerData attackerData = SkillAPI.getPlayerData((OfflinePlayer)attacker);
            final PlayerData defenderData = SkillAPI.getPlayerData((OfflinePlayer)defender);
            for (final String group : SkillAPI.getGroups()) {
                final boolean friendly = SkillAPI.getSettings().getGroupSettings(group).isFriendly();
                if (friendly) {
                    final PlayerClass attackerClass = attackerData.getClass(group);
                    final PlayerClass defenderClass = defenderData.getClass(group);
                    if (defenderClass != null && attackerClass != null && attackerClass.getData().getRoot() == defenderClass.getData().getRoot()) {
                        return false;
                    }
                    continue;
                }
            }
        }
        catch (final Exception ex) {}
        return true;
    }
    
    static {
        SkillApiHook.ALLOW_LEVEL_DOWNGRADE = true;
        SkillApiHook.GRANT_EXP = true;
        SkillApiHook.EXP_PERCENT = 100;
    }
}
