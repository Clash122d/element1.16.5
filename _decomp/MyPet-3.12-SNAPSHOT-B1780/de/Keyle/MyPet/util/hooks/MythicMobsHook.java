// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import io.lumine.mythic.bukkit.MythicBukkit;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.util.sentry.util.Util;
import java.util.Iterator;
import org.bukkit.event.EventHandler;
import io.lumine.xikage.mythicmobs.mobs.ActiveMob;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.MythicMobs;
import de.Keyle.MyPet.api.event.MyPetDamageEvent;
import java.util.HashSet;
import de.Keyle.MyPet.api.skill.experience.MonsterExperience;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.HandlerList;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import java.util.List;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import io.lumine.xikage.mythicmobs.mobs.MythicMob;
import java.lang.reflect.Method;
import java.util.Set;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.MonsterExperienceHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;
import de.Keyle.MyPet.api.util.hooks.types.LeashHook;

@PluginHookName("MythicMobs")
public class MythicMobsHook implements LeashHook, PlayerVersusEntityHook, MonsterExperienceHook
{
    public static boolean DISABLE_MYTHIC_MOB_LEASHING;
    public static Set<String> PREVENT_DAMAGE_TO_FACTIONS;
    public static Set<String> PREVENT_DAMAGE_TO_MOBS;
    protected boolean isV4;
    protected Method METHOD_getDamageModifiers_list;
    private V4 leV4;
    private V5 leV5;
    
    public MythicMobsHook() {
        this.isV4 = false;
    }
    
    @Override
    public boolean onEnable() {
        try {
            Class.forName("io.lumine.xikage.mythicmobs.MythicMobs");
            this.isV4 = true;
            this.leV4 = new V4(this);
        }
        catch (final ClassNotFoundException e) {
            try {
                Class.forName("io.lumine.mythic.bukkit.MythicBukkit");
                this.isV4 = false;
                this.leV5 = new V5(this);
            }
            catch (final ClassNotFoundException e2) {
                return false;
            }
        }
        if (this.isV4) {
            this.METHOD_getDamageModifiers_list = ReflectionUtil.getMethod(MythicMob.class, "getDamageModifiers", (Class<?>[])new Class[0]);
            if (this.METHOD_getDamageModifiers_list.getReturnType() != List.class) {
                this.METHOD_getDamageModifiers_list = null;
            }
            Bukkit.getPluginManager().registerEvents((Listener)this.leV4, (Plugin)MyPetApi.getPlugin());
        }
        else {
            this.METHOD_getDamageModifiers_list = ReflectionUtil.getMethod(io.lumine.mythic.api.mobs.MythicMob.class, "getDamageModifiers", (Class<?>[])new Class[0]);
            if (this.METHOD_getDamageModifiers_list.getReturnType() != List.class) {
                this.METHOD_getDamageModifiers_list = null;
            }
            Bukkit.getPluginManager().registerEvents((Listener)this.leV5, (Plugin)MyPetApi.getPlugin());
        }
        MyPetApi.getLeashFlagManager().registerLeashFlag(new MythicMobFlag(this.isV4));
        return true;
    }
    
    @Override
    public void onDisable() {
        MyPetApi.getLeashFlagManager().removeFlag("MythicMobs");
        HandlerList.unregisterAll((Listener)this);
    }
    
    @Override
    public void loadConfig(final ConfigurationSection config) {
        config.addDefault("Disable-Leashing", (Object)MythicMobsHook.DISABLE_MYTHIC_MOB_LEASHING);
        config.addDefault("Prevent-Damage-To.Factions", (Object)new String[] { "VeryFriendlyFaction" });
        config.addDefault("Prevent-Damage-To.Mobs", (Object)new String[] { "VeryFriendlyMob" });
        MythicMobsHook.DISABLE_MYTHIC_MOB_LEASHING = config.getBoolean("Disable-Leashing", true);
        MythicMobsHook.PREVENT_DAMAGE_TO_FACTIONS.clear();
        MythicMobsHook.PREVENT_DAMAGE_TO_FACTIONS.addAll(config.getStringList("Prevent-Damage-To.Factions"));
        MythicMobsHook.PREVENT_DAMAGE_TO_MOBS.clear();
        MythicMobsHook.PREVENT_DAMAGE_TO_MOBS.addAll(config.getStringList("Prevent-Damage-To.Mobs"));
    }
    
    @Override
    public boolean canLeash(final Player attacker, final Entity defender) {
        if (this.isV4) {
            return V4.canLeash(attacker, defender);
        }
        return V5.canLeash(attacker, defender);
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        if (this.isV4) {
            return V4.canHurt(attacker, defender);
        }
        return V5.canHurt(attacker, defender);
    }
    
    @Override
    public MonsterExperience getMonsterExperience(final Entity entity) {
        if (this.isV4) {
            return V4.getMonsterExperience(entity);
        }
        return V5.getMonsterExperience(entity);
    }
    
    static {
        MythicMobsHook.DISABLE_MYTHIC_MOB_LEASHING = true;
        MythicMobsHook.PREVENT_DAMAGE_TO_FACTIONS = new HashSet<String>();
        MythicMobsHook.PREVENT_DAMAGE_TO_MOBS = new HashSet<String>();
    }
    
    private static class V4 implements Listener
    {
        private static MythicMobsHook leHook;
        
        public V4(final MythicMobsHook leHook) {
            V4.leHook = leHook;
        }
        
        @EventHandler
        public void on(final MyPetDamageEvent event) {
            try {
                if (MythicMobs.inst().getMobManager().isActiveMob(BukkitAdapter.adapt(event.getTarget()))) {
                    final ActiveMob defender = MythicMobs.inst().getMobManager().getMythicMobInstance(event.getTarget());
                    final MythicMob defenderType = defender.getType();
                    if (defenderType.getIsInvincible()) {
                        event.setCancelled(true);
                        return;
                    }
                    final double baseDamage;
                    double damage = baseDamage = event.getDamage();
                    damage -= defender.getArmor();
                    if (baseDamage >= 1.0 && damage < 1.0) {
                        damage = 1.0;
                    }
                    final double modifier = getEntityAttackModifier(defenderType);
                    damage *= modifier;
                    event.setDamage(damage);
                    if (damage == 0.0) {
                        event.setCancelled(true);
                    }
                }
            }
            catch (final NumberFormatException ex) {}
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
        
        public static boolean canLeash(final Player attacker, final Entity defender) {
            if (MythicMobsHook.DISABLE_MYTHIC_MOB_LEASHING) {
                try {
                    if (MythicMobs.inst().getMobManager().isActiveMob(BukkitAdapter.adapt(defender))) {
                        final MythicMob defenderType = MythicMobs.inst().getMobManager().getMythicMobInstance(defender).getType();
                        for (final MythicMob m : MythicMobs.inst().getMobManager().getVanillaTypes()) {
                            if (m.equals((Object)defenderType)) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
                catch (final Throwable t) {}
            }
            return true;
        }
        
        public static boolean canHurt(final Player attacker, final Entity defender) {
            try {
                if (MythicMobs.inst().getMobManager().isActiveMob(BukkitAdapter.adapt(defender))) {
                    final MythicMob defenderType = MythicMobs.inst().getMobManager().getMythicMobInstance(defender).getType();
                    if (defenderType.getIsInvincible()) {
                        return false;
                    }
                    if (defenderType.hasFaction() && MythicMobsHook.PREVENT_DAMAGE_TO_FACTIONS.contains(defenderType.getFaction())) {
                        return false;
                    }
                    if (MythicMobsHook.PREVENT_DAMAGE_TO_MOBS.contains(defenderType.getInternalName())) {
                        return false;
                    }
                    final double modifier = getEntityAttackModifier(defenderType);
                    if (modifier == 0.0) {
                        return false;
                    }
                }
            }
            catch (final NumberFormatException ex) {}
            catch (final Throwable t) {
                t.printStackTrace();
            }
            return true;
        }
        
        protected static double getEntityAttackModifier(final MythicMob mob) {
            if (V4.leHook.METHOD_getDamageModifiers_list != null) {
                try {
                    final List<String> modifiers = (List<String>)V4.leHook.METHOD_getDamageModifiers_list.invoke(mob, new Object[0]);
                    for (final String m : modifiers) {
                        if (m.startsWith("ENTITY_ATTACK")) {
                            return Util.parseDouble(m.substring(14), 1.0);
                        }
                    }
                }
                catch (final IllegalAccessException | InvocationTargetException ex) {}
            }
            else if (mob.getDamageModifiers().containsKey("ENTITY_ATTACK")) {
                return mob.getDamageModifiers().get("ENTITY_ATTACK");
            }
            return 1.0;
        }
        
        public static MonsterExperience getMonsterExperience(final Entity entity) {
            try {
                if (MythicMobs.inst().getMobManager().isActiveMob(BukkitAdapter.adapt(entity))) {
                    final MythicMob defenderType = MythicMobs.inst().getMobManager().getMythicMobInstance(entity).getType();
                    return MonsterExperience.CUSTOM_MOB_EXP.get("[MythicMobs]=" + defenderType.getInternalName());
                }
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
            return null;
        }
    }
    
    private static class V5 implements Listener
    {
        private static MythicMobsHook leHook;
        
        public V5(final MythicMobsHook leHook) {
            V5.leHook = leHook;
        }
        
        @EventHandler
        public void on(final MyPetDamageEvent event) {
            try {
                if (MythicBukkit.inst().getMobManager().isActiveMob(io.lumine.mythic.bukkit.BukkitAdapter.adapt(event.getTarget()))) {
                    final io.lumine.mythic.core.mobs.ActiveMob defender = MythicBukkit.inst().getMobManager().getMythicMobInstance(event.getTarget());
                    final io.lumine.mythic.api.mobs.MythicMob defenderType = defender.getType();
                    if (defenderType.getIsInvincible()) {
                        event.setCancelled(true);
                        return;
                    }
                    final double baseDamage;
                    double damage = baseDamage = event.getDamage();
                    damage -= defender.getArmor();
                    if (baseDamage >= 1.0 && damage < 1.0) {
                        damage = 1.0;
                    }
                    final double modifier = getEntityAttackModifier(defenderType);
                    damage *= modifier;
                    event.setDamage(damage);
                    if (damage == 0.0) {
                        event.setCancelled(true);
                    }
                }
            }
            catch (final NumberFormatException ex) {}
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
        
        public static boolean canLeash(final Player attacker, final Entity defender) {
            if (MythicMobsHook.DISABLE_MYTHIC_MOB_LEASHING) {
                try {
                    if (MythicBukkit.inst().getMobManager().isActiveMob(io.lumine.mythic.bukkit.BukkitAdapter.adapt(defender))) {
                        final io.lumine.mythic.api.mobs.MythicMob defenderType = MythicBukkit.inst().getMobManager().getMythicMobInstance(defender).getType();
                        for (final io.lumine.mythic.api.mobs.MythicMob m : MythicBukkit.inst().getMobManager().getVanillaTypes()) {
                            if (m.equals((Object)defenderType)) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
                catch (final Throwable t) {}
            }
            return true;
        }
        
        public static boolean canHurt(final Player attacker, final Entity defender) {
            try {
                if (MythicBukkit.inst().getMobManager().isActiveMob(io.lumine.mythic.bukkit.BukkitAdapter.adapt(defender))) {
                    final io.lumine.mythic.api.mobs.MythicMob defenderType = MythicBukkit.inst().getMobManager().getMythicMobInstance(defender).getType();
                    if (defenderType.getIsInvincible()) {
                        return false;
                    }
                    if (defenderType.hasFaction() && MythicMobsHook.PREVENT_DAMAGE_TO_FACTIONS.contains(defenderType.getFaction())) {
                        return false;
                    }
                    if (MythicMobsHook.PREVENT_DAMAGE_TO_MOBS.contains(defenderType.getInternalName())) {
                        return false;
                    }
                    final double modifier = getEntityAttackModifier(defenderType);
                    if (modifier == 0.0) {
                        return false;
                    }
                }
            }
            catch (final NumberFormatException ex) {}
            catch (final Throwable t) {
                t.printStackTrace();
            }
            return true;
        }
        
        protected static double getEntityAttackModifier(final io.lumine.mythic.api.mobs.MythicMob mob) {
            if (V5.leHook.METHOD_getDamageModifiers_list != null) {
                try {
                    final List<String> modifiers = (List<String>)V5.leHook.METHOD_getDamageModifiers_list.invoke(mob, new Object[0]);
                    for (final String m : modifiers) {
                        if (m.startsWith("ENTITY_ATTACK")) {
                            return Util.parseDouble(m.substring(14), 1.0);
                        }
                    }
                }
                catch (final IllegalAccessException | InvocationTargetException ex) {}
            }
            else if (mob.getDamageModifiers().containsKey("ENTITY_ATTACK")) {
                return mob.getDamageModifiers().get("ENTITY_ATTACK");
            }
            return 1.0;
        }
        
        public static MonsterExperience getMonsterExperience(final Entity entity) {
            try {
                if (MythicBukkit.inst().getMobManager().isActiveMob(io.lumine.mythic.bukkit.BukkitAdapter.adapt(entity))) {
                    final io.lumine.mythic.api.mobs.MythicMob defenderType = MythicBukkit.inst().getMobManager().getMythicMobInstance(entity).getType();
                    return MonsterExperience.CUSTOM_MOB_EXP.get("[MythicMobs]=" + defenderType.getInternalName());
                }
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
            return null;
        }
    }
    
    @LeashFlagName("MythicMobs")
    class MythicMobFlag implements LeashFlag
    {
        private boolean isV4;
        
        public MythicMobFlag(final boolean isV4) {
            this.isV4 = isV4;
        }
        
        @Override
        public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
            if (this.isV4) {
                if (MythicMobs.inst().getMobManager().isActiveMob(BukkitAdapter.adapt((Entity)entity))) {
                    final String name = MythicMobs.inst().getMobManager().getMythicMobInstance((Entity)entity).getType().getInternalName();
                    for (final Setting setting : settings.all()) {
                        if (setting.getValue().equalsIgnoreCase(name)) {
                            return true;
                        }
                    }
                    return false;
                }
                return true;
            }
            else {
                if (MythicBukkit.inst().getMobManager().isActiveMob(io.lumine.mythic.bukkit.BukkitAdapter.adapt((Entity)entity))) {
                    final String name = MythicBukkit.inst().getMobManager().getMythicMobInstance((Entity)entity).getType().getInternalName();
                    for (final Setting setting : settings.all()) {
                        if (setting.getValue().equalsIgnoreCase(name)) {
                            return true;
                        }
                    }
                    return false;
                }
                return true;
            }
        }
    }
}
