// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import java.util.Iterator;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.block.Block;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.event.EventHandler;
import de.Keyle.MyPet.api.skill.experience.modifier.ExperienceModifier;
import de.Keyle.MyPet.api.event.MyPetActivatedEvent;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Entity;
import java.util.Collections;
import java.util.Collection;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.entity.Player;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.World;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.WorldGuard;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import com.sk89q.worldedit.util.Location;
import de.Keyle.MyPet.MyPetApi;
import java.util.HashMap;
import java.lang.reflect.Method;
import java.util.Map;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.flags.DoubleFlag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.MountInsideHook;
import de.Keyle.MyPet.api.util.hooks.types.AllowedHook;
import de.Keyle.MyPet.api.util.hooks.types.FlyHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("WorldGuard")
public class WorldGuardHook implements PlayerVersusPlayerHook, PlayerVersusEntityHook, FlyHook, AllowedHook, MountInsideHook
{
    public static final StateFlag FLY_FLAG;
    public static final StateFlag DAMAGE_FLAG;
    public static final StateFlag DENY_FLAG;
    public static final StateFlag LEASH_FLAG;
    public static final DoubleFlag EXP_ADD_FLAG;
    public static final DoubleFlag EXP_MULT_FLAG;
    public static StateFlag PVP;
    public static StateFlag DAMAGE_ANIMALS;
    protected WorldGuardPlugin wgp;
    protected boolean customFlags;
    protected Map<String, Boolean> missingEntityTypeFixValue;
    protected boolean is7;
    protected static Method METHOD_getRegionManager;
    protected static Method METHOD_getFlagRegistry;
    protected static Method METHOD_getApplicableRegions;
    
    public WorldGuardHook() {
        this.customFlags = false;
        this.missingEntityTypeFixValue = new HashMap<String, Boolean>();
        this.is7 = false;
        if (MyPetApi.getPluginHookManager().getConfig().getConfig().getBoolean("WorldGuard.Enabled")) {
            if (ReflectionUtil.getMethod(Location.class, "toVector", (Class<?>[])new Class[0]) == null) {
                return;
            }
            this.wgp = MyPetApi.getPluginHookManager().getPluginInstance(WorldGuardPlugin.class).get();
            if (this.wgp.getDescription().getVersion().startsWith("7.")) {
                this.is7 = true;
            }
            try {
                FlagRegistry flagRegistry = null;
                if (this.is7) {
                    flagRegistry = WorldGuard.getInstance().getFlagRegistry();
                    WorldGuardHook.PVP = Flags.PVP;
                    WorldGuardHook.DAMAGE_ANIMALS = Flags.DAMAGE_ANIMALS;
                }
                else {
                    try {
                        flagRegistry = (FlagRegistry)WorldGuardHook.METHOD_getFlagRegistry.invoke(this.wgp, new Object[0]);
                    }
                    catch (final Throwable t) {}
                    WorldGuardHook.PVP = (StateFlag)ReflectionUtil.getClass("com.sk89q.worldguard.protection.flags.DefaultFlag").getDeclaredField("PVP").get(null);
                    WorldGuardHook.DAMAGE_ANIMALS = (StateFlag)ReflectionUtil.getClass("com.sk89q.worldguard.protection.flags.DefaultFlag").getDeclaredField("DAMAGE_ANIMALS").get(null);
                }
                if (flagRegistry != null) {
                    try {
                        flagRegistry.register((Flag)WorldGuardHook.FLY_FLAG);
                        flagRegistry.register((Flag)WorldGuardHook.DAMAGE_FLAG);
                        flagRegistry.register((Flag)WorldGuardHook.DENY_FLAG);
                        flagRegistry.register((Flag)WorldGuardHook.LEASH_FLAG);
                        MyPetApi.getLeashFlagManager().registerLeashFlag(new RegionFlag());
                        this.customFlags = true;
                    }
                    catch (final IllegalStateException e) {
                        MyPetApi.getLogger().warning("Could not register WorldGuard flags!");
                    }
                }
            }
            catch (final NoSuchMethodError | IllegalAccessException | NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    @Override
    public boolean onEnable() {
        if (ReflectionUtil.getMethod(Location.class, "toVector", (Class<?>[])new Class[0]) == null) {
            return false;
        }
        if (this.customFlags) {
            Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
            MyPetApi.getLeashFlagManager().registerLeashFlag(new RegionFlag());
        }
        return this.customFlags;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
        MyPetApi.getLeashFlagManager().removeFlag("WorldGuard");
    }
    
    public void fixMissingEntityType(final World world, final boolean apply) {
        if (this.is7) {
            try {
                final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
                final com.sk89q.worldedit.world.World w = BukkitAdapter.adapt(world);
                final BukkitWorldConfiguration wcfg = (BukkitWorldConfiguration)cfg.get(w);
                if (apply) {
                    if (this.missingEntityTypeFixValue.containsKey(world.getName())) {
                        this.fixMissingEntityType(world, false);
                    }
                    this.missingEntityTypeFixValue.put(world.getName(), wcfg.blockPluginSpawning);
                    wcfg.blockPluginSpawning = false;
                }
                else if (this.missingEntityTypeFixValue.containsKey(world.getName())) {
                    wcfg.blockPluginSpawning = this.missingEntityTypeFixValue.get(world.getName());
                    this.missingEntityTypeFixValue.remove(world.getName());
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public StateFlag.State getState(final org.bukkit.Location loc, final Player player, final StateFlag... flags) {
        if (this.is7) {
            final RegionContainer rc = WorldGuard.getInstance().getPlatform().getRegionContainer();
            if (rc != null) {
                return rc.createQuery().queryState(BukkitAdapter.adapt(loc), (player != null) ? WorldGuardPlugin.inst().wrapPlayer(player) : null, flags);
            }
        }
        else {
            try {
                final RegionManager mgr = (RegionManager)WorldGuardHook.METHOD_getRegionManager.invoke(this.wgp, loc.getWorld());
                final ApplicableRegionSet set = (ApplicableRegionSet)WorldGuardHook.METHOD_getApplicableRegions.invoke(mgr, loc);
                return set.queryState((RegionAssociable)((player != null) ? this.wgp.wrapPlayer(player) : null), flags);
            }
            catch (final Exception ex) {}
        }
        return StateFlag.State.ALLOW;
    }
    
    public Collection<Double> getDoubleValue(final org.bukkit.Location loc, final Player player, final DoubleFlag flag) {
        if (this.is7) {
            final RegionContainer rc = WorldGuard.getInstance().getPlatform().getRegionContainer();
            return rc.createQuery().queryAllValues(BukkitAdapter.adapt(loc), (player != null) ? WorldGuardPlugin.inst().wrapPlayer(player) : null, (Flag)flag);
        }
        try {
            final RegionManager mgr = (RegionManager)WorldGuardHook.METHOD_getRegionManager.invoke(this.wgp, loc.getWorld());
            final ApplicableRegionSet set = (ApplicableRegionSet)WorldGuardHook.METHOD_getApplicableRegions.invoke(mgr, loc);
            return set.queryAllValues((RegionAssociable)((player != null) ? this.wgp.wrapPlayer(player) : null), (Flag)flag);
        }
        catch (final Exception ignored) {
            return (Collection<Double>)Collections.emptyList();
        }
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        if (this.customFlags) {
            try {
                final org.bukkit.Location location = defender.getLocation();
                StateFlag.State s;
                if (defender instanceof Animals) {
                    s = this.getState(location, null, WorldGuardHook.DAMAGE_ANIMALS, WorldGuardHook.DAMAGE_FLAG);
                }
                else {
                    s = this.getState(location, null, WorldGuardHook.DAMAGE_FLAG);
                }
                return s == null || s == StateFlag.State.ALLOW;
            }
            catch (final Throwable t) {}
        }
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final org.bukkit.Location location = defender.getLocation();
            StateFlag.State s;
            if (this.customFlags) {
                s = this.getState(location, defender, WorldGuardHook.PVP, WorldGuardHook.DAMAGE_FLAG);
            }
            else {
                s = this.getState(location, defender, WorldGuardHook.PVP);
            }
            return s == null || s == StateFlag.State.ALLOW;
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean canFly(final org.bukkit.Location location) {
        if (this.customFlags) {
            final StateFlag.State s = this.getState(location, null, WorldGuardHook.FLY_FLAG);
            return s == null || s == StateFlag.State.ALLOW;
        }
        return true;
    }
    
    @Override
    public boolean isPetAllowed(final MyPetPlayer player) {
        if (this.customFlags) {
            final Player p = player.getPlayer();
            final StateFlag.State s = this.getState(p.getLocation(), null, WorldGuardHook.DENY_FLAG);
            return s == null || s == StateFlag.State.ALLOW;
        }
        return true;
    }
    
    @EventHandler
    public void on(final MyPetActivatedEvent event) {
        if (this.customFlags) {
            event.getMyPet().getExperience().addModifier("WorldGuard-Region", new RegionModifier(event.getMyPet()));
        }
    }
    
    @EventHandler
    public void on(final EntityInteractEvent event) {
        if (this.is7) {
            final Entity ent = event.getEntity();
            if (ent instanceof MyPetBukkitEntity) {
                final Block block = event.getBlock();
                final String name = block.getType().name();
                switch (name) {
                    case "WOOD_PLATE":
                    case "STONE_PLATE":
                    case "IRON_PLATE":
                    case "GOLD_PLATE":
                    case "ACACIA_PRESSURE_PLATE":
                    case "STONE_PRESSURE_PLATE":
                    case "BIRCH_PRESSURE_PLATE":
                    case "DARK_OAK_PRESSURE_PLATE":
                    case "HEAVY_WEIGHTED_PRESSURE_PLATE":
                    case "JUNGLE_PRESSURE_PLATE":
                    case "LIGHT_WEIGHTED_PRESSURE_PLATE":
                    case "OAK_PRESSURE_PLATE":
                    case "SPRUCE_PRESSURE_PLATE": {
                        final Player p = ((MyPetBukkitEntity)ent).getOwner().getPlayer();
                        final StateFlag.State s = this.getState(p.getLocation(), null, Flags.INTERACT);
                        if (s == null || s == StateFlag.State.DENY) {
                            event.setCancelled(true);
                            break;
                        }
                        break;
                    }
                }
            }
        }
    }
    
    @Override
    public boolean playerCanMount(final MyPetPlayer player, final Entity pet) {
        return true;
    }
    
    static {
        FLY_FLAG = new StateFlag("mypet-fly", false);
        DAMAGE_FLAG = new StateFlag("mypet-damage", false);
        DENY_FLAG = new StateFlag("mypet-deny", false);
        LEASH_FLAG = new StateFlag("mypet-leash", true);
        EXP_ADD_FLAG = new DoubleFlag("mypet-exp-add");
        EXP_MULT_FLAG = new DoubleFlag("mypet-exp-mult");
        WorldGuardHook.METHOD_getRegionManager = ReflectionUtil.getMethod(WorldGuardPlugin.class, "getRegionManager", World.class);
        WorldGuardHook.METHOD_getFlagRegistry = ReflectionUtil.getMethod(WorldGuardPlugin.class, "getFlagRegistry", (Class<?>[])new Class[0]);
        WorldGuardHook.METHOD_getApplicableRegions = ReflectionUtil.getMethod(RegionManager.class, "getApplicableRegions", org.bukkit.Location.class);
    }
    
    public class RegionModifier extends ExperienceModifier
    {
        MyPet myPet;
        
        public RegionModifier(final MyPet myPet) {
            this.myPet = myPet;
        }
        
        @Override
        public double modify(double experience, final double baseExperience) {
            if (this.myPet.getEntity().isPresent()) {
                try {
                    final org.bukkit.Location location = this.myPet.getEntity().get().getLocation();
                    Collection<Double> values = WorldGuardHook.this.getDoubleValue(location, this.myPet.getOwner().getPlayer(), WorldGuardHook.EXP_ADD_FLAG);
                    for (final double d : values) {
                        experience += d;
                    }
                    values = WorldGuardHook.this.getDoubleValue(location, this.myPet.getOwner().getPlayer(), WorldGuardHook.EXP_MULT_FLAG);
                    for (final double d : values) {
                        experience *= d;
                    }
                }
                catch (final Throwable t) {}
            }
            return experience;
        }
    }
    
    @LeashFlagName("WorldGuard")
    class RegionFlag implements LeashFlag
    {
        @Override
        public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
            final org.bukkit.Location location = entity.getLocation();
            final StateFlag.State s = WorldGuardHook.this.getState(location, null, WorldGuardHook.LEASH_FLAG);
            return s == null || s == StateFlag.State.ALLOW;
        }
        
        @Override
        public String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
            if (this.check(player, entity, damage, settings)) {
                return Translation.getString("Message.Command.CaptureHelper.WorldGuard.Allowed", player);
            }
            return Translation.getString("Message.Command.CaptureHelper.WorldGuard.Denied", player);
        }
    }
}
