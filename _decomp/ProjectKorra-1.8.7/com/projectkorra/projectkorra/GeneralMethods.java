// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.data.Levelled;
import org.bukkit.block.data.BlockData;
import java.io.PrintWriter;
import java.io.FileWriter;
import com.projectkorra.projectkorra.util.MovementHandler;
import com.projectkorra.projectkorra.util.TempArmorStand;
import com.projectkorra.projectkorra.util.TempArmor;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import org.bukkit.inventory.MainHand;
import org.bukkit.entity.TNTPrimed;
import java.util.concurrent.ForkJoinPool;
import com.projectkorra.projectkorra.event.BindChangeEvent;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import org.bukkit.plugin.PluginManager;
import ru.elementcraft.commons.__libraries__.com.google.common.reflect.ClassPath;
import java.util.Collections;
import org.bukkit.plugin.java.JavaPlugin;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import com.projectkorra.projectkorra.ability.util.CollisionInitializer;
import com.projectkorra.projectkorra.ability.util.CollisionManager;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.paperplatform.paper.PaperSender;
import com.projectkorra.projectkorra.event.BendingReloadEvent;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.BendingPlayerCreationEvent;
import com.projectkorra.projectkorra.object.Preset;
import org.bukkit.entity.EntityType;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.projectkorra.projectkorra.ability.MineableAbility;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.util.BlockCacheElement;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.earthbending.passive.EarthPassive;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.util.TempBlockManager;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import org.bukkit.entity.LivingEntity;
import java.util.HashSet;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import org.bukkit.GameMode;
import org.bukkit.block.BlockState;
import java.text.DateFormat;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import com.projectkorra.projectkorra.util.ActionBar;
import com.projectkorra.projectkorra.chiblocking.StanceAbility;
import com.projectkorra.projectkorra.util.TimeUtil;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.config.GeneralConfig;
import org.bukkit.World;
import java.awt.Color;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.io.IOException;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import com.projectkorra.projectkorra.storage.BendingPlayerEntity;
import com.projectkorra.projectkorra.storage.DBConnection;
import java.util.concurrent.CompletableFuture;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.util.Cooldown;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;
import org.bukkit.block.Block;
import java.util.Iterator;
import com.projectkorra.projectkorra.airbending.AirSpout;
import com.projectkorra.projectkorra.waterbending.WaterSpout;
import com.projectkorra.projectkorra.airbending.AirShield;
import com.projectkorra.projectkorra.firebending.FireShield;
import com.projectkorra.projectkorra.firebending.combustion.Combustion;
import com.projectkorra.projectkorra.airbending.AirSuction;
import com.projectkorra.projectkorra.airbending.AirBlast;
import com.projectkorra.projectkorra.airbending.AirSwipe;
import com.projectkorra.projectkorra.waterbending.WaterManipulation;
import com.projectkorra.projectkorra.earthbending.EarthBlast;
import com.projectkorra.projectkorra.firebending.FireBlast;
import org.bukkit.Location;
import java.util.List;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.entity.Entity;
import com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.util.Consumer;
import org.bukkit.entity.FallingBlock;
import java.util.WeakHashMap;
import java.util.UUID;
import java.util.Map;
import org.bukkit.Material;
import java.util.Set;

public class GeneralMethods
{
    public static final Set<Material> FORTUNE_AFFECTED;
    @Deprecated
    public static final Material[] NON_BREAKABLE;
    public static final Set<Material> NON_BREAKABLE_SET;
    @Deprecated
    public static final Material[] NON_OPAQUE;
    public static final Set<Material> NON_OPAQUE_SET;
    @Deprecated
    public static final Material[] INTERACTABLE_MATERIALS;
    public static final Set<Material> INTERACTABLE_MATERIALS_SET;
    private static final Map<UUID, CachedBlocksElements> BLOCK_CACHE;
    private static ProjectKorra plugin;
    private static final WeakHashMap<FallingBlock, Consumer<EntityChangeBlockEvent>> AWAITING_BLOCK_FORM_CONSUMERS;
    
    public GeneralMethods(final ProjectKorra plugin) {
        GeneralMethods.plugin = plugin;
    }
    
    static void handleEntityRemoveEvent(final EntityRemoveFromWorldEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final FallingBlock fallingBlock) {
            GeneralMethods.AWAITING_BLOCK_FORM_CONSUMERS.remove(fallingBlock);
        }
    }
    
    static void handleEntityBlockChangeEvent(final EntityChangeBlockEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final FallingBlock fallingBlock) {
            final Consumer<EntityChangeBlockEvent> consumer = GeneralMethods.AWAITING_BLOCK_FORM_CONSUMERS.remove(fallingBlock);
            if (consumer != null) {
                consumer.accept((Object)event);
            }
        }
    }
    
    public static boolean isBreakable(final Material material) {
        return !GeneralMethods.NON_BREAKABLE_SET.contains(material);
    }
    
    public static boolean isDropAction(final InventoryAction action) {
        return switch (action) {
            case DROP_ALL_CURSOR,  DROP_ONE_SLOT,  DROP_ALL_SLOT,  
                 DROP_ONE_CURSOR -> true;
            default -> false;
        };
    }
    
    public static boolean isBook(final ItemStack item) {
        return item != null && item.getType() != Material.AIR && (boolean)NBT.get(item, nbt -> {
            final ReadableNBT itemsAdderCompound = nbt.getCompound("itemsadder");
            if (itemsAdderCompound == null) {
                return false;
            }
            else {
                final String namespace = (String)itemsAdderCompound.getOrDefault("namespace", (Object)"");
                if (namespace.equals("korra_abilities")) {
                    return true;
                }
                else {
                    return false;
                }
            }
        });
    }
    
    public static boolean isMagicItem(final ItemStack item) {
        return item != null && item.getType() != Material.AIR && (boolean)NBT.get(item, nbt -> nbt.hasTag("korra_ability"));
    }
    
    public static Optional<String> getAbilityNameFromItem(@Nullable final ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isEmpty()) {
            return Optional.empty();
        }
        final ReadableNBT nbt = NBT.readNbt(itemStack);
        if (nbt.hasTag("korra_ability")) {
            return Optional.ofNullable(nbt.getString("korra_ability"));
        }
        return Optional.empty();
    }
    
    public static Optional<CoreAbility> getAbilityFromItem(@Nullable final ItemStack itemStack) {
        final String abilityName = getAbilityNameFromItem(itemStack).orElse(null);
        if (abilityName == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(CoreAbility.getAbility(abilityName));
    }
    
    public static void updateSkillItem(final Player player, final ItemStack itemStack, final SkillConfig<?> skillConfig) {
        if (itemStack == null || !itemStack.hasItemMeta()) {
            return;
        }
        final CoreAbility coreAbility = getAbilityFromItem(itemStack).orElse(null);
        if (coreAbility == null) {
            return;
        }
        if (!coreAbility.getClass().equals(skillConfig.getSkillClass())) {
            return;
        }
        final ItemStack skillItem = skillConfig.getItem(player);
        itemStack.setItemMeta(skillItem.getItemMeta());
    }
    
    public static boolean abilityExists(final String string) {
        return CoreAbility.getAbility(string) != null;
    }
    
    public static void bindAbility(final Player player, final String ability) {
        final int slot = player.getInventory().getHeldItemSlot() + 1;
        bindAbility(player, ability, slot);
    }
    
    public static void bindAbility(final Player player, final String ability, final int slot) {
        if (MultiAbilityManager.playerAbilities.containsKey(player)) {
            sendBrandingMessage((CommandSender)player, String.valueOf(ChatColor.RED) + "You can't edit your binds right now!");
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player.getName());
        final CoreAbility coreAbil = CoreAbility.getAbility(ability);
        if (bPlayer == null) {
            return;
        }
        bPlayer.getActualAbilities().put(slot, ability);
        if (coreAbil != null) {
            sendBrandingMessage((CommandSender)player, String.valueOf(coreAbil.getElement().getColor()) + ConfigManager.languageConfig.get().getString("Commands.Bind.SuccessfullyBound").replace("{ability}", ability).replace("{slot}", String.valueOf(slot)));
        }
        saveAbility(bPlayer, slot, ability);
    }
    
    @Deprecated
    public static boolean blockAbilities(final Player player, final List<String> abilitiesToBlock, final Location loc, final double radius) {
        boolean hasBlocked = false;
        for (final String ability : abilitiesToBlock) {
            if (ability.equalsIgnoreCase("FireBlast")) {
                hasBlocked = (FireBlast.annihilateBlasts(loc, radius, player) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("EarthBlast")) {
                hasBlocked = (EarthBlast.annihilateBlasts(loc, radius, player) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("WaterManipulation")) {
                hasBlocked = (WaterManipulation.annihilateBlasts(loc, radius, player) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("AirSwipe")) {
                hasBlocked = (AirSwipe.removeSwipesAroundPoint(loc, radius) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("AirBlast")) {
                hasBlocked = (AirBlast.removeAirBlastsAroundPoint(loc, radius) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("AirSuction")) {
                hasBlocked = (AirSuction.removeAirSuctionsAroundPoint(loc, radius) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("Combustion")) {
                hasBlocked = (Combustion.removeAroundPoint(loc, radius) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("FireShield")) {
                hasBlocked = (FireShield.isWithinShield(loc) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("AirShield")) {
                hasBlocked = (AirShield.isWithinShield(loc) || hasBlocked);
            }
            else if (ability.equalsIgnoreCase("WaterSpout") || ability.equalsIgnoreCase("WaterSpoutAdm")) {
                hasBlocked = (WaterSpout.removeSpouts(loc, radius, player) || hasBlocked);
            }
            else {
                if (!ability.equalsIgnoreCase("AirSpout")) {
                    continue;
                }
                hasBlocked = (AirSpout.removeSpouts(loc, radius, player) || hasBlocked);
            }
        }
        return hasBlocked;
    }
    
    public static void breakBlock(final Block block) {
        block.breakNaturally(new ItemStack(Material.AIR));
    }
    
    public static boolean canView(final Player player, final String ability) {
        return player.hasPermission("bending.ability." + ability);
    }
    
    public static boolean checkDiagonalWall(final Location location, final Vector direction) {
        final boolean[] xyzsolid = { false, false, false };
        for (int i = 0; i < 3; ++i) {
            double value;
            if (i == 0) {
                value = direction.getX();
            }
            else if (i == 1) {
                value = direction.getY();
            }
            else {
                value = direction.getZ();
            }
            final BlockFace face = getBlockFaceFromValue(i, value);
            if (face != null) {
                xyzsolid[i] = location.getBlock().getRelative(face).getType().isSolid();
            }
        }
        final boolean a = xyzsolid[0] && xyzsolid[2];
        final boolean b = xyzsolid[0] && xyzsolid[1];
        final boolean c = xyzsolid[1] && xyzsolid[2];
        return a || b || c || (a && b);
    }
    
    public static void createBendingPlayer(final Player player, final String playerName) {
        getOrCreateBendingPlayer(player.getUniqueId(), playerName, true).whenComplete((bendingPlayer, throwable) -> {
            if (throwable != null) {
                ProjectKorra.getLog().log(Level.SEVERE, "Failed to load bending player of " + playerName, throwable);
            }
            else {
                bendingPlayer.setPlayer(player);
                BendingPlayer.addBendingPlayer(bendingPlayer);
                bendingPlayer.resetToggleElements();
                ProjectKorra.cooldowns.loadCooldowns(bendingPlayer.getUUID()).whenComplete((cooldowns, throwable1) -> {
                    if (throwable1 != null) {
                        ProjectKorra.getLog().log(Level.SEVERE, "Failed to load cooldowns for " + playerName, throwable1);
                        return;
                    }
                    else {
                        bendingPlayer.setCooldowns(cooldowns);
                        return;
                    }
                });
                Bukkit.getScheduler().runTask((Plugin)ProjectKorra.plugin, () -> finishBendingPlayerLoading(player, bendingPlayer));
            }
        });
    }
    
    public static CompletableFuture<BendingPlayer> getOrCreateBendingPlayer(final UUID uuid, final String player, final boolean fullLoad) {
        return CompletableFuture.supplyAsync(() -> {
            final BendingPlayerEntity bendingPlayerEntity = DBConnection.sql.getBendingPlayerEntity(uuid);
            if (bendingPlayerEntity == null) {
                DBConnection.sql.createBendingPlayerEntity(uuid, player);
                ProjectKorra.log.info("Created new BendingPlayer for " + player);
                return new BendingPlayer(uuid, player);
            }
            else {
                return loadBendingPlayer(bendingPlayerEntity, fullLoad);
            }
        });
    }
    
    public static CompletableFuture<BendingPlayer> getBendingPlayer(final UUID uuid, final boolean fullLoad) {
        return CompletableFuture.supplyAsync(() -> {
            final BendingPlayerEntity bendingPlayerEntity = DBConnection.sql.getBendingPlayerEntity(uuid);
            if (bendingPlayerEntity == null) {
                return null;
            }
            else {
                return loadBendingPlayer(bendingPlayerEntity, fullLoad);
            }
        });
    }
    
    public static BendingPlayer loadBendingPlayer(final BendingPlayerEntity bendingPlayerEntity, final boolean fullLoad) {
        final UUID uuid = bendingPlayerEntity.uuid();
        final String player = bendingPlayerEntity.player();
        final String subElement = bendingPlayerEntity.subElement();
        final String element = bendingPlayerEntity.element();
        final String permRemoved = bendingPlayerEntity.permaRemoved();
        final boolean p = permRemoved != null && permRemoved.equals("true");
        final List<Element> elements = (List<Element>)FastList.objects.create();
        if (element != null && !element.equals("NULL")) {
            final boolean hasAddon = element.contains(";");
            final String[] split = element.split(";");
            if (split[0] != null) {
                if (split[0].contains("a")) {
                    elements.add(Element.AIR);
                }
                if (split[0].contains("w")) {
                    elements.add(Element.WATER);
                }
                if (split[0].contains("e")) {
                    elements.add(Element.EARTH);
                }
                if (split[0].contains("f")) {
                    elements.add(Element.FIRE);
                }
                if (split[0].contains("c")) {
                    elements.add(Element.CHI);
                }
                if (fullLoad && hasAddon) {
                    final List<String> addonClone = new CopyOnWriteArrayList<String>(Arrays.asList(split[split.length - 1].split(",")));
                    final long startTime = System.currentTimeMillis();
                    final long timeoutLength = 30000L;
                    new BukkitRunnable() {
                        public void run() {
                            if (addonClone.isEmpty()) {
                                ProjectKorra.log.info("Successfully loaded in all addon elements for " + player);
                                this.cancel();
                                return;
                            }
                            if (System.currentTimeMillis() - startTime > 30000L) {
                                ProjectKorra.log.severe("ProjectKorra has timed out after attempting to load in the following addon elements: " + String.valueOf(addonClone));
                                ProjectKorra.log.severe("These elements have taken too long to load in, resulting in users having lost these element for player " + player);
                                GeneralMethods.saveElements(BendingPlayer.getBendingPlayer(player));
                                this.cancel();
                                return;
                            }
                            ProjectKorra.log.info("Attempting to load in the following addon elements... " + String.valueOf(addonClone) + " for player " + player);
                            for (final String addon : addonClone) {
                                if (Element.getElement(addon) != null) {
                                    elements.add(Element.getElement(addon));
                                    addonClone.remove(addon);
                                }
                            }
                        }
                    }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 20L);
                }
            }
        }
        final List<Element.SubElement> subElements = (List<Element.SubElement>)FastList.objects.create();
        boolean shouldSave = false;
        if (subElement != null && !subElement.equals("NULL")) {
            final boolean hasAddon2 = subElement.contains(";");
            final String[] split2 = subElement.split(";");
            if (subElement.equals("-")) {
                final Player playerO = Bukkit.getPlayer(uuid);
                if (playerO != null) {
                    final Element.SubElement[] allSubElements = Element.getAllSubElements();
                    for (int length = allSubElements.length, j = 0; j < length; ++j) {
                        final Element.SubElement sub = allSubElements[j];
                        if (playerO.hasPermission("bending." + sub.getParentElement(playerO).getName().toLowerCase() + "." + sub.getName().toLowerCase() + sub.getType().getBending()) && elements.contains(sub.getParentElement())) {
                            subElements.add(sub);
                            shouldSave = true;
                        }
                    }
                }
            }
            else if (split2[0] != null) {
                if (split2[0].contains("m")) {
                    subElements.add(Element.METAL);
                }
                if (split2[0].contains("v")) {
                    subElements.add(Element.LAVA);
                }
                if (split2[0].contains("s")) {
                    subElements.add(Element.SAND);
                }
                if (split2[0].contains("c")) {
                    subElements.add(Element.COMBUSTION);
                }
                if (split2[0].contains("l")) {
                    subElements.add(Element.LIGHTNING);
                }
                if (split2[0].contains("t")) {
                    subElements.add(Element.SPIRITUAL);
                }
                if (split2[0].contains("f")) {
                    subElements.add(Element.FLIGHT);
                }
                if (split2[0].contains("i")) {
                    subElements.add(Element.ICE);
                }
                if (split2[0].contains("h")) {
                    subElements.add(Element.HEALING);
                }
                if (split2[0].contains("b")) {
                    subElements.add(Element.BLOOD);
                }
                if (split2[0].contains("p")) {
                    subElements.add(Element.PLANT);
                }
                if (fullLoad && hasAddon2) {
                    final List<String> addonClone2 = new CopyOnWriteArrayList<String>(Arrays.asList(split2[split2.length - 1].split(",")));
                    final long startTime2 = System.currentTimeMillis();
                    final long timeoutLength2 = 30000L;
                    new BukkitRunnable() {
                        public void run() {
                            if (addonClone2.isEmpty()) {
                                ProjectKorra.log.info("Successfully loaded in all addon subelements for " + player);
                                this.cancel();
                                return;
                            }
                            if (System.currentTimeMillis() - startTime2 > 30000L) {
                                ProjectKorra.log.severe("ProjectKorra has timed out after attempting to load in the following addon subelements: " + String.valueOf(addonClone2));
                                ProjectKorra.log.severe("These subelements have taken too long to load in, resulting in users having lost these subelement for player " + player);
                                GeneralMethods.saveSubElements(BendingPlayer.getBendingPlayer(player));
                                this.cancel();
                                return;
                            }
                            ProjectKorra.log.info("Attempting to load in the following addon subelements... " + String.valueOf(addonClone2) + " for player " + player);
                            for (final String addon : addonClone2) {
                                if (Element.getElement(addon) != null && Element.getElement(addon) instanceof Element.SubElement) {
                                    subElements.add(Element.getElement(addon));
                                    addonClone2.remove(addon);
                                }
                            }
                        }
                    }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 20L);
                }
            }
        }
        final Map<Integer, String> abilities = new HashMap<Integer, String>();
        final ConcurrentMap<Integer, String> abilitiesClone = new ConcurrentHashMap<Integer, String>(abilities);
        for (int i = 1; i <= 9; ++i) {
            final String abilityName = bendingPlayerEntity.slots()[i - 1];
            if (abilityName != null) {
                abilitiesClone.put(i, abilityName);
            }
        }
        final long startTime3 = System.currentTimeMillis();
        final long timeoutLength3 = 30000L;
        if (fullLoad) {
            new BukkitRunnable() {
                public void run() {
                    if (abilitiesClone.isEmpty()) {
                        this.cancel();
                        return;
                    }
                    if (System.currentTimeMillis() - startTime3 > 30000L) {
                        ProjectKorra.log.severe("ProjectKorra has timed out after attempting to load in the following external abilities: " + abilitiesClone.values().toString());
                        ProjectKorra.log.severe("These abilities have taken too long to load in, resulting in users having lost them if bound for player " + player);
                        this.cancel();
                        return;
                    }
                    for (final int slot : abilitiesClone.keySet()) {
                        final String ability = (String)abilitiesClone.get(slot);
                        if (ability.equalsIgnoreCase("null")) {
                            abilitiesClone.remove(slot);
                        }
                        else {
                            if (CoreAbility.getAbility(ability) == null || !CoreAbility.getAbility(ability).isEnabled()) {
                                continue;
                            }
                            abilities.put(slot, ability);
                            abilitiesClone.remove(slot);
                        }
                    }
                }
            }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 20L);
        }
        if (fullLoad && shouldSave) {
            saveSubElements(BendingPlayer.getBendingPlayer(player));
        }
        return new BendingPlayer(uuid, player, elements, subElements, abilities, p);
    }
    
    public static void deserializeFile() {
        final File readFile = new File(".", "bendingPlayers.yml");
        final File writeFile = new File(".", "converted.yml");
        if (readFile.exists()) {
            try {
                final DataInputStream input = new DataInputStream(new FileInputStream(readFile));
                try {
                    final BufferedReader reader = new BufferedReader(new InputStreamReader(input));
                    try {
                        final DataOutputStream output = new DataOutputStream(new FileOutputStream(writeFile));
                        try {
                            final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output));
                            try {
                                String line;
                                while ((line = reader.readLine()) != null) {
                                    if (!line.trim().contains("==: BendingPlayer")) {
                                        writer.write(line);
                                    }
                                }
                                writer.close();
                            }
                            catch (final Throwable t) {
                                try {
                                    writer.close();
                                }
                                catch (final Throwable exception) {
                                    t.addSuppressed(exception);
                                }
                                throw t;
                            }
                            output.close();
                        }
                        catch (final Throwable t2) {
                            try {
                                output.close();
                            }
                            catch (final Throwable exception2) {
                                t2.addSuppressed(exception2);
                            }
                            throw t2;
                        }
                        reader.close();
                    }
                    catch (final Throwable t3) {
                        try {
                            reader.close();
                        }
                        catch (final Throwable exception3) {
                            t3.addSuppressed(exception3);
                        }
                        throw t3;
                    }
                    input.close();
                }
                catch (final Throwable t4) {
                    try {
                        input.close();
                    }
                    catch (final Throwable exception4) {
                        t4.addSuppressed(exception4);
                    }
                    throw t4;
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void displayColoredParticle(final Location loc, ParticleEffect type, final Color color, final float xOffset, final float yOffset, final float zOffset) {
        final int r = color.getRed();
        final int g = color.getGreen();
        final int b = color.getBlue();
        float red = r / 255.0f;
        final float green = g / 255.0f;
        final float blue = b / 255.0f;
        if (red <= 0.0f) {
            red = 0.003921569f;
        }
        loc.setX(loc.getX() + Math.random() * xOffset);
        loc.setY(loc.getY() + Math.random() * yOffset);
        loc.setZ(loc.getZ() + Math.random() * zOffset);
        if (type != ParticleEffect.RED_DUST && type != ParticleEffect.REDSTONE && type != ParticleEffect.SPELL_MOB && type != ParticleEffect.MOB_SPELL && type != ParticleEffect.SPELL_MOB_AMBIENT && type != ParticleEffect.MOB_SPELL_AMBIENT) {
            type = ParticleEffect.RED_DUST;
        }
        type.display(red, green, blue, 1.0f, 0, loc, 255.0);
    }
    
    public static void displayColoredParticle(final Location loc, final ParticleEffect type, final String hexVal, final float xOffset, final float yOffset, final float zOffset) {
        int r = 0;
        int g = 0;
        int b = 0;
        if (hexVal.length() <= 6) {
            r = Integer.valueOf(hexVal.substring(0, 2), 16);
            g = Integer.valueOf(hexVal.substring(2, 4), 16);
            b = Integer.valueOf(hexVal.substring(4, 6), 16);
        }
        else if (hexVal.length() <= 7 && hexVal.substring(0, 1).equals("#")) {
            r = Integer.valueOf(hexVal.substring(1, 3), 16);
            g = Integer.valueOf(hexVal.substring(3, 5), 16);
            b = Integer.valueOf(hexVal.substring(5, 7), 16);
        }
        displayColoredParticle(loc, type, new Color(r, g, b), xOffset, yOffset, zOffset);
    }
    
    public static void displayColoredParticle(final Location loc, final String hexVal) {
        displayColoredParticle(loc, ParticleEffect.RED_DUST, hexVal, 0.0f, 0.0f, 0.0f);
    }
    
    public static void displayColoredParticle(final Location loc, final Color color) {
        displayColoredParticle(loc, ParticleEffect.RED_DUST, color, 0.0f, 0.0f, 0.0f);
    }
    
    public static void displayColoredParticle(final Location loc, final Color color, final float xOffset, final float yOffset, final float zOffset) {
        displayColoredParticle(loc, ParticleEffect.RED_DUST, color, xOffset, yOffset, zOffset);
    }
    
    public static void displayColoredParticle(final Location loc, final String hexVal, final float xOffset, final float yOffset, final float zOffset) {
        displayColoredParticle(loc, ParticleEffect.RED_DUST, hexVal, xOffset, yOffset, zOffset);
    }
    
    public static void displayParticleVector(final Location loc, final ParticleEffect type, final float xTrans, final float yTrans, final float zTrans) {
        if (type == ParticleEffect.FIREWORKS_SPARK) {
            ParticleEffect.FIREWORKS_SPARK.display(xTrans, yTrans, zTrans, 0.09f, 0, loc, 257.0);
        }
        else if (type == ParticleEffect.SMOKE || type == ParticleEffect.SMOKE_NORMAL) {
            ParticleEffect.SMOKE.display(xTrans, yTrans, zTrans, 0.04f, 0, loc, 257.0);
        }
        else if (type == ParticleEffect.LARGE_SMOKE || type == ParticleEffect.SMOKE_LARGE) {
            ParticleEffect.LARGE_SMOKE.display(xTrans, yTrans, zTrans, 0.04f, 0, loc, 257.0);
        }
        else if (type == ParticleEffect.ENCHANTMENT_TABLE) {
            ParticleEffect.ENCHANTMENT_TABLE.display(xTrans, yTrans, zTrans, 0.5f, 0, loc, 257.0);
        }
        else if (type == ParticleEffect.PORTAL) {
            ParticleEffect.PORTAL.display(xTrans, yTrans, zTrans, 0.5f, 0, loc, 257.0);
        }
        else if (type == ParticleEffect.FLAME) {
            ParticleEffect.FLAME.display(xTrans, yTrans, zTrans, 0.04f, 0, loc, 257.0);
        }
        else if (type == ParticleEffect.CLOUD) {
            ParticleEffect.CLOUD.display(xTrans, yTrans, zTrans, 0.04f, 0, loc, 257.0);
        }
        else if (type == ParticleEffect.SNOW_SHOVEL) {
            ParticleEffect.SNOW_SHOVEL.display(xTrans, yTrans, zTrans, 0.2f, 0, loc, 257.0);
        }
        else {
            ParticleEffect.RED_DUST.display(0.0f, 0.0f, 0.0f, 0.004f, 0, loc, 257.0);
        }
    }
    
    public static void dropItems(final Block block, final Collection<ItemStack> items) {
        for (final ItemStack item : items) {
            block.getWorld().dropItem(block.getLocation(), item);
        }
    }
    
    public static boolean isGameWorld(final World world) {
        return GeneralConfig.getInstance().isGameWorld(world);
    }
    
    public static void displayMovePreview(final Player player) {
        displayMovePreview(player, player.getInventory().getHeldItemSlot());
    }
    
    public static void displayMovePreview(final Player player, final int slot) {
        if (!ConfigManager.defaultConfig.get().getBoolean("Properties.BendingPreview")) {
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final String abilityName = bPlayer.getAbilities().get(slot);
        final CoreAbility ability = CoreAbility.getAbility(abilityName);
        final StringBuilder sb = new StringBuilder();
        if (abilityName != null && ability != null) {
            sb.append(ChatColor.YELLOW);
            sb.append(slot);
            sb.append(" ");
            sb.append(ChatColor.GRAY);
            sb.append(">");
            sb.append(" ");
            final CanBendResult canBendResult = bPlayer.canBendResult(ability, true, true, false, false, false);
            if (!canBendResult.isAllowed()) {
                sb.append(canBendResult.getReason());
            }
            else {
                final ChatColor color = ability.getElement().getColor();
                sb.append(color);
                final boolean isCooldown = bPlayer.isOnCooldown(ability);
                if (isCooldown) {
                    sb.append(ChatColor.STRIKETHROUGH);
                }
                sb.append(abilityName);
                if (isCooldown) {
                    sb.append(color);
                    sb.append(" - ");
                    final long cooldown = bPlayer.getCooldown(ability);
                    sb.append(TimeUtil.formatTime(cooldown));
                }
                if (ability instanceof StanceAbility) {
                    sb.append(ChatColor.RESET);
                    sb.append(" ");
                    if (bPlayer.getStance() != null && bPlayer.getStance().getName().equals(abilityName)) {
                        sb.append(ChatColor.GREEN);
                        sb.append(ChatColor.UNDERLINE);
                        sb.append("\u0412\u041a\u041b\u042e\u0427\u0401\u041d");
                    }
                    else {
                        sb.append(ChatColor.RED);
                        sb.append(ChatColor.UNDERLINE);
                        sb.append("\u0412\u042b\u041a\u041b\u042e\u0427\u0415\u041d\u041e");
                    }
                }
            }
        }
        ActionBar.sendActionBar(sb.toString(), player);
    }
    
    public static float getAbsorbationHealth(final Player player) {
        return (float)player.getAbsorptionAmount();
    }
    
    public static void setAbsorbationHealth(final Player player, final float hearts) {
        player.setAbsorptionAmount((double)hearts);
    }
    
    public static BlockFace getBlockFaceFromValue(final int xyz, final double value) {
        switch (xyz) {
            case 0: {
                if (value > 0.0) {
                    return BlockFace.EAST;
                }
                if (value < 0.0) {
                    return BlockFace.WEST;
                }
                return BlockFace.SELF;
            }
            case 1: {
                if (value > 0.0) {
                    return BlockFace.UP;
                }
                if (value < 0.0) {
                    return BlockFace.DOWN;
                }
                return BlockFace.SELF;
            }
            case 2: {
                if (value > 0.0) {
                    return BlockFace.SOUTH;
                }
                if (value < 0.0) {
                    return BlockFace.NORTH;
                }
                return BlockFace.SELF;
            }
            default: {
                return null;
            }
        }
    }
    
    public static List<Block> getBlocksAlongLine(final Location ploc, final Location tloc, final World w) {
        final List<Block> blocks = new ArrayList<Block>();
        final int x1 = ploc.getBlockX();
        final int y1 = ploc.getBlockY();
        final int z1 = ploc.getBlockZ();
        final int x2 = tloc.getBlockX();
        final int y2 = tloc.getBlockY();
        final int z2 = tloc.getBlockZ();
        int xMin;
        int xMax;
        if (x1 > x2) {
            xMin = x2;
            xMax = x1;
        }
        else {
            xMin = x1;
            xMax = x2;
        }
        int yMin;
        int yMax;
        if (y1 > y2) {
            yMin = y2;
            yMax = y1;
        }
        else {
            yMin = y1;
            yMax = y2;
        }
        int zMin;
        int zMax;
        if (z1 > z2) {
            zMin = z2;
            zMax = z1;
        }
        else {
            zMin = z1;
            zMax = z2;
        }
        for (int x3 = xMin; x3 <= xMax; ++x3) {
            for (int y3 = yMin; y3 <= yMax; ++y3) {
                for (int z3 = zMin; z3 <= zMax; ++z3) {
                    final Block b = new Location(w, (double)x3, (double)y3, (double)z3).getBlock();
                    blocks.add(b);
                }
            }
        }
        return blocks;
    }
    
    public static List<Block> getBlocksAroundPoint(final Location location, final double radius) {
        final List<Block> blocks = new ArrayList<Block>();
        final int xOrg = location.getBlockX();
        final int yOrg = location.getBlockY();
        final int zOrg = location.getBlockZ();
        final double radiusSquared = radius * radius;
        for (int r = (int)(radius * 4.0), x = xOrg - r; x <= xOrg + r; ++x) {
            final int dx = x - xOrg;
            final int dx2 = dx * dx;
            if (dx2 <= radiusSquared) {
                for (int y = yOrg - r; y <= yOrg + r; ++y) {
                    final int dy = y - yOrg;
                    final int dy2 = dy * dy;
                    if (dx2 + dy2 <= radiusSquared) {
                        for (int maxDz = (int)Math.sqrt(radiusSquared - dx2 - dy2), z = zOrg - maxDz; z <= zOrg + maxDz; ++z) {
                            blocks.add(location.getWorld().getBlockAt(x, y, z));
                        }
                    }
                }
            }
        }
        return blocks;
    }
    
    public static List<Block> getCircleBlocksAroundPoint(final Location location, final double radius) {
        final List<Block> blocks = new ArrayList<Block>();
        final int xOrg = location.getBlockX();
        final int yOrg = location.getBlockY();
        final int zOrg = location.getBlockZ();
        for (int r = (int)radius * 4, x = xOrg - r; x <= xOrg + r; ++x) {
            for (int z = zOrg - r; z <= zOrg + r; ++z) {
                final Location newLocation = new Location(location.getWorld(), (double)x, (double)yOrg, (double)z);
                if (newLocation.distanceSquared(location) <= radius * radius) {
                    blocks.add(newLocation.getBlock());
                }
            }
        }
        return blocks;
    }
    
    public static BlockFace getCardinalDirection(final Vector vector) {
        final BlockFace[] faces = { BlockFace.NORTH, BlockFace.NORTH_EAST, BlockFace.EAST, BlockFace.SOUTH_EAST, BlockFace.SOUTH, BlockFace.SOUTH_WEST, BlockFace.WEST, BlockFace.NORTH_WEST };
        final Vector w = new Vector(-1, 0, 0);
        final Vector n = new Vector(0, 0, -1);
        final Vector s = n.clone().multiply(-1);
        final Vector e = w.clone().multiply(-1);
        final Vector ne = n.clone().add(e.clone()).normalize();
        final Vector se = s.clone().add(e.clone()).normalize();
        final Vector nw = n.clone().add(w.clone()).normalize();
        final Vector sw = s.clone().add(w.clone()).normalize();
        final Vector[] vectors = { n, ne, e, se, s, sw, w, nw };
        double comp = 0.0;
        int besti = 0;
        for (int i = 0; i < vectors.length; ++i) {
            final double dot = vector.dot(vectors[i]);
            if (dot > comp) {
                comp = dot;
                besti = i;
            }
        }
        return faces[besti];
    }
    
    public static List<Location> getCircle(final Location loc, final int radius, final int height, final boolean hollow, final boolean sphere, final int plusY) {
        final List<Location> circleBlocks = new ArrayList<Location>();
        final int cx = loc.getBlockX();
        final int cy = loc.getBlockY();
        final int cz = loc.getBlockZ();
        for (int x = cx - radius; x <= cx + radius; ++x) {
            for (int z = cz - radius; z <= cz + radius; ++z) {
                for (int y = sphere ? (cy - radius) : cy; y < (sphere ? (cy + radius) : (cy + height)); ++y) {
                    final double dist = (cx - x) * (cx - x) + (cz - z) * (cz - z) + (sphere ? ((cy - y) * (cy - y)) : 0);
                    if (dist < radius * radius && (!hollow || dist >= (radius - 1) * (radius - 1))) {
                        final Location l = new Location(loc.getWorld(), (double)x, (double)(y + plusY), (double)z);
                        circleBlocks.add(l);
                    }
                }
            }
        }
        return circleBlocks;
    }
    
    public static String getCurrentDate() {
        final DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        final Date date = new Date();
        return dateFormat.format(date);
    }
    
    public static Vector getDirection(final Location location, final Location destination) {
        final double x1 = destination.getX();
        final double y1 = destination.getY();
        final double z1 = destination.getZ();
        final double x2 = location.getX();
        final double y2 = location.getY();
        final double z2 = location.getZ();
        return new Vector(x1 - x2, y1 - y2, z1 - z2);
    }
    
    public static double getDistanceFromLine(final Vector line, final Location pointonline, final Location point) {
        final Vector AP = new Vector();
        final double Ax = pointonline.getX();
        final double Ay = pointonline.getY();
        final double Az = pointonline.getZ();
        final double Px = point.getX();
        final double Py = point.getY();
        final double Pz = point.getZ();
        AP.setX(Px - Ax);
        AP.setY(Py - Ay);
        AP.setZ(Pz - Az);
        return AP.crossProduct(line).length() / line.length();
    }
    
    public static Collection<ItemStack> getDrops(final Block block, final Material type, final ItemStack breakitem) {
        final BlockState tempstate = block.getState();
        block.setType(type);
        final Collection<ItemStack> item = block.getDrops();
        tempstate.update(true);
        return item;
    }
    
    public static List<Entity> getEntitiesAroundPoint(final Location location, final double radius) {
        return getEntitiesAroundPoint(location, radius, false);
    }
    
    public static List<Entity> getEntitiesAroundPoint(final Location location, final double radius, final boolean boundingBox) {
        final List<Entity> entities = new ArrayList<Entity>();
        final World world = location.getWorld();
        final int smallX = (int)(location.getX() - radius) >> 4;
        final int bigX = (int)(location.getX() + radius) >> 4;
        final int smallZ = (int)(location.getZ() - radius) >> 4;
        final int bigZ = (int)(location.getZ() + radius) >> 4;
        for (int x = smallX; x <= bigX; ++x) {
            for (int z = smallZ; z <= bigZ; ++z) {
                if (world.isChunkLoaded(x, z)) {
                    entities.addAll(Arrays.asList(world.getChunkAt(x, z).getEntities()));
                }
            }
        }
        final Iterator<Entity> iterator = entities.iterator();
        while (iterator.hasNext()) {
            final Entity e = iterator.next();
            if (e.isDead()) {
                iterator.remove();
            }
            else if (e.getWorld() != location.getWorld()) {
                iterator.remove();
            }
            else {
                if (e instanceof final Player player) {
                    if (player.getGameMode() == GameMode.SPECTATOR) {
                        iterator.remove();
                        continue;
                    }
                }
                if (e instanceof final CraftEntity craftEntity) {
                    Location loc = e.getLocation();
                    final AxisAlignedBB axisAlignedBB = craftEntity.getHandle().getBoundingBox();
                    if (boundingBox && axisAlignedBB != null) {
                        loc = calculateBBCenter(loc, axisAlignedBB);
                    }
                    if (loc.distanceSquared(location) <= radius * radius) {
                        continue;
                    }
                    iterator.remove();
                }
                else {
                    iterator.remove();
                }
            }
        }
        return entities;
    }
    
    private static Location calculateBBCenter(final Location loc, final AxisAlignedBB axisAlignedBB) {
        final double x = (axisAlignedBB.minX + axisAlignedBB.maxX) / 2.0;
        final double y = (axisAlignedBB.minY + axisAlignedBB.maxY) / 2.0;
        final double z = (axisAlignedBB.minZ + axisAlignedBB.maxZ) / 2.0;
        return new Location(loc.getWorld(), x, y, z);
    }
    
    public static long getGlobalCooldown() {
        return ConfigManager.defaultConfig.get().getLong("Properties.GlobalCooldown");
    }
    
    public static double getHorizontalDistance(final Location one, final Location two) {
        final double x = one.getX() - two.getX();
        final double z = one.getZ() - two.getZ();
        return Math.sqrt(x * x + z * z);
    }
    
    public static int getIntCardinalDirection(final Vector vector) {
        final BlockFace face = getCardinalDirection(vector);
        switch (face) {
            case SOUTH: {
                return 7;
            }
            case SOUTH_WEST: {
                return 6;
            }
            case WEST: {
                return 3;
            }
            case NORTH_WEST: {
                return 0;
            }
            case NORTH: {
                return 1;
            }
            case NORTH_EAST: {
                return 2;
            }
            case EAST: {
                return 5;
            }
            case SOUTH_EAST: {
                return 8;
            }
            default: {
                return 4;
            }
        }
    }
    
    public static Plugin getItems() {
        if (hasItems()) {
            return Bukkit.getServer().getPluginManager().getPlugin("ProjectKorraItems");
        }
        return null;
    }
    
    public static String getLastUsedAbility(final Player player, final boolean checkCombos) {
        final List<ComboManager.AbilityInformation> lastUsedAbility = ComboManager.getRecentlyUsedAbilities(player, 1);
        if (lastUsedAbility.isEmpty()) {
            return null;
        }
        final ComboManager.ComboAbilityInfo comboAbilityInfo = ComboManager.checkForValidCombo(player);
        if (comboAbilityInfo != null && checkCombos) {
            return comboAbilityInfo.getName();
        }
        return lastUsedAbility.get(0).getAbilityName();
    }
    
    public static Location getLeftSide(final Location location, final double distance) {
        final float angle = location.getYaw() / 60.0f;
        return location.clone().add(new Vector(Math.cos(angle), 0.0, Math.sin(angle)).normalize().multiply(distance));
    }
    
    public static int getMaxPresets(final Player player) {
        if (player.isOp()) {
            return 100;
        }
        int cap = 0;
        for (int i = 0; i <= 10; ++i) {
            if (player.hasPermission("bending.command.preset.create." + i)) {
                cap = i;
            }
        }
        return cap;
    }
    
    public static Vector getOrthogonalVector(final Vector axis, final double degrees, final double length) {
        Vector ortho = new Vector(axis.getY(), -axis.getX(), 0.0);
        ortho = ortho.normalize();
        ortho = ortho.multiply(length);
        return rotateVectorAroundVector(axis, ortho, degrees);
    }
    
    public static Set<Player> getPlayersAroundPoint(final Location location, final double distance) {
        final double distanceSquared = distance * distance;
        final Set<Player> players = new HashSet<Player>();
        for (final Player player : location.getWorld().getPlayers()) {
            if (player.getLocation().distanceSquared(location) <= distanceSquared) {
                players.add(player);
            }
        }
        return players;
    }
    
    public static Location getPointOnLine(final Location origin, final Location target, final double distance) {
        return origin.clone().add(getDirection(origin, target).normalize().multiply(distance));
    }
    
    public static Location getRightSide(final Location location, final double distance) {
        final float angle = location.getYaw() / 60.0f;
        return location.clone().subtract(new Vector(Math.cos(angle), 0.0, Math.sin(angle)).normalize().multiply(distance));
    }
    
    public static Plugin getProbending() {
        if (hasProbending()) {
            return Bukkit.getServer().getPluginManager().getPlugin("Probending");
        }
        return null;
    }
    
    public static Plugin getRPG() {
        if (hasRPG()) {
            return Bukkit.getServer().getPluginManager().getPlugin("ProjectKorraRPG");
        }
        return null;
    }
    
    public static Plugin getSpirits() {
        if (hasSpirits()) {
            return Bukkit.getServer().getPluginManager().getPlugin("ProjectKorraSpirits");
        }
        return null;
    }
    
    public static Entity getTargetedEntity(final Player player, final double range) {
        return getTargetedEntity(player, range, null);
    }
    
    public static Entity getTargetedEntity(final Player player, final double range, final List<Entity> avoid) {
        double longestRange = range + 1.0;
        Entity target = null;
        final Location origin = player.getEyeLocation();
        final Vector direction = player.getEyeLocation().getDirection().normalize();
        for (final Entity entity : origin.getWorld().getEntities()) {
            if (entity instanceof final Player pl) {
                if (pl.isDead()) {
                    continue;
                }
                if (pl.getGameMode() == GameMode.SPECTATOR) {
                    continue;
                }
            }
            if (avoid != null && avoid.contains(entity)) {
                continue;
            }
            if (entity.getWorld() != origin.getWorld() || entity.getLocation().distanceSquared(origin) >= longestRange * longestRange || getDistanceFromLine(direction, origin, entity.getLocation()) >= 2.0 || !(entity instanceof LivingEntity) || entity.getEntityId() == player.getEntityId() || entity.getLocation().distanceSquared(origin.clone().add(direction)) >= entity.getLocation().distanceSquared(origin.clone().add(direction.clone().multiply(-1)))) {
                continue;
            }
            target = entity;
            longestRange = entity.getLocation().distance(origin);
        }
        if (target != null && isObstructed(origin, target.getLocation())) {
            target = null;
        }
        return target;
    }
    
    public static Location getTargetedLocation(final Player player, final double originSelectRange, final Material... nonOpaque2) {
        final Location origin = player.getEyeLocation();
        final Vector direction = origin.getDirection();
        Set<Material> trans = (Set<Material>)FastSet.objects.create();
        trans.add(Material.AIR);
        trans.add(Material.CAVE_AIR);
        trans.add(Material.VOID_AIR);
        if (nonOpaque2 == null) {
            trans = null;
        }
        else {
            trans.addAll(Arrays.asList(nonOpaque2));
        }
        final Block block = player.getTargetBlock((Set)trans, (int)originSelectRange + 1);
        double distance = originSelectRange;
        if (block.getWorld().equals(origin.getWorld())) {
            distance = block.getLocation().distance(origin) - 1.5;
        }
        return origin.add(direction.multiply(distance));
    }
    
    public static Location getTargetedLocation(final Player player, final int range) {
        return getTargetedLocation(player, range, Material.AIR, Material.CAVE_AIR, Material.VOID_AIR);
    }
    
    public static Block getTopBlock(final Location loc, final int range) {
        return getTopBlock(loc, range, range);
    }
    
    public static Block getTopBlock(final Location loc, final int positiveY, final int negativeY) {
        Block blockHolder;
        int y;
        Block tempBlock;
        for (blockHolder = loc.getBlock(), y = 0; blockHolder.getType() != Material.AIR && Math.abs(y) < Math.abs(positiveY); blockHolder = tempBlock) {
            ++y;
            tempBlock = loc.clone().add(0.0, (double)y, 0.0).getBlock();
            if (tempBlock.getType() == Material.AIR) {
                return blockHolder;
            }
        }
        while (blockHolder.getType() == Material.AIR && Math.abs(y) < Math.abs(negativeY)) {
            --y;
            blockHolder = loc.clone().add(0.0, (double)y, 0.0).getBlock();
            if (blockHolder.getType() != Material.AIR) {
                return blockHolder;
            }
        }
        return blockHolder;
    }
    
    public static Optional<Block> getBottomBlock(final Location location) {
        final int minHeight = location.getWorld().getMinHeight();
        int y = location.getBlockY();
        while (y >= minHeight) {
            --y;
            location.setY((double)y);
            final Block block = location.getBlock();
            if (block.getType().isAir()) {
                continue;
            }
            return Optional.of(block);
        }
        return Optional.empty();
    }
    
    public static Optional<Block> getBottomBlock(final Player player) {
        final Location location = player.getLocation();
        return getBottomBlock(location);
    }
    
    public static Block getBottomBlock(final Location loc, final int positiveY, final int negativeY) {
        Block blockHolder;
        int y;
        Block tempblock;
        for (blockHolder = loc.getBlock(), y = 0; blockHolder.getType() != Material.AIR && Math.abs(y) < Math.abs(negativeY); blockHolder = tempblock) {
            --y;
            tempblock = loc.clone().add(0.0, (double)y, 0.0).getBlock();
            if (tempblock.getType() == Material.AIR) {
                return blockHolder;
            }
        }
        while (blockHolder.getType() != Material.AIR && Math.abs(y) < Math.abs(positiveY)) {
            ++y;
            blockHolder = loc.clone().add(0.0, (double)y, 0.0).getBlock();
            if (blockHolder.getType() == Material.AIR) {
                return blockHolder;
            }
        }
        return blockHolder;
    }
    
    public static ArrayList<Element> getElementsWithNoWeaponBending() {
        final ArrayList<Element> elements = new ArrayList<Element>();
        if (!GeneralMethods.plugin.getConfig().getBoolean("Properties.Air.CanBendWithWeapons")) {
            elements.add(Element.AIR);
        }
        if (!GeneralMethods.plugin.getConfig().getBoolean("Properties.Water.CanBendWithWeapons")) {
            elements.add(Element.WATER);
        }
        if (!GeneralMethods.plugin.getConfig().getBoolean("Properties.Earth.CanBendWithWeapons")) {
            elements.add(Element.EARTH);
        }
        if (!GeneralMethods.plugin.getConfig().getBoolean("Properties.Fire.CanBendWithWeapons")) {
            elements.add(Element.FIRE);
        }
        if (!GeneralMethods.plugin.getConfig().getBoolean("Properties.Chi.CanBendWithWeapons")) {
            elements.add(Element.CHI);
        }
        return elements;
    }
    
    public static boolean hasItems() {
        return Bukkit.getServer().getPluginManager().getPlugin("ProjectKorraItems") != null;
    }
    
    public static boolean hasProbending() {
        return Bukkit.getServer().getPluginManager().getPlugin("Probending") != null;
    }
    
    public static boolean hasRPG() {
        return Bukkit.getServer().getPluginManager().getPlugin("ProjectKorraRPG") != null;
    }
    
    public static boolean hasSpirits() {
        return Bukkit.getServer().getPluginManager().getPlugin("ProjectKorraSpirits") != null;
    }
    
    public static boolean isAdjacentToThreeOrMoreSources(final Block block) {
        if (block == null || (TempBlockManager.isTempBlock(block) && WaterAbility.isBendableWaterTempBlock(block))) {
            return false;
        }
        int sources = 0;
        final byte full = 0;
        final BlockFace[] array;
        final BlockFace[] faces = array = new BlockFace[] { BlockFace.EAST, BlockFace.WEST, BlockFace.NORTH, BlockFace.SOUTH };
        for (final BlockFace face : array) {
            final Block blocki = block.getRelative(face);
            if (blocki.getType() == Material.LAVA && blocki.getData() == 0 && EarthPassive.canPhysicsChange(blocki)) {
                ++sources;
            }
            if ((ElementalAbility.isWater(blocki) || ElementalAbility.isIce(blocki)) && blocki.getData() == 0 && WaterManipulation.canPhysicsChange(blocki)) {
                ++sources;
            }
        }
        return sources >= 2;
    }
    
    public static boolean isImportEnabled() {
        return ConfigManager.defaultConfig.get().getBoolean("Properties.ImportEnabled");
    }
    
    public static boolean isInteractable(final Block block) {
        return GeneralMethods.INTERACTABLE_MATERIALS_SET.contains(block.getType());
    }
    
    public static boolean isObstructed(final Location location1, final Location location2) {
        final Vector loc1 = location1.toVector();
        final Vector loc2 = location2.toVector();
        final Vector direction = loc2.subtract(loc1);
        direction.normalize();
        double max = 0.0;
        if (location1.getWorld().equals(location2.getWorld())) {
            max = location1.distance(location2);
        }
        for (double i = 0.0; i <= max; ++i) {
            final Location loc3 = location1.clone().add(direction.clone().multiply(i));
            final Material type = loc3.getBlock().getType();
            if (type != Material.AIR && !ElementalAbility.getTransparentMaterialSet().contains(type) && !ElementalAbility.isWater(loc3.getBlock())) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isRegionProtectedFromBuild(final Player player, final String ability, final Location loc) {
        final CachedBlocksElements cachedBlocksElements = GeneralMethods.BLOCK_CACHE.computeIfAbsent(player.getUniqueId(), s -> new CachedBlocksElements());
        final Block block = loc.getBlock();
        final BlockCacheElement elem = cachedBlocksElements.getBlockCacheElement(block);
        if (elem != null && ((ability == null && elem.getAbility() == null) || (ability != null && elem.getAbility() != null && elem.getAbility().equals(ability)))) {
            return elem.isAllowed();
        }
        final boolean value = isRegionProtectedFromBuildPostCache(player, ability, loc);
        cachedBlocksElements.addBlockCacheElement(new BlockCacheElement(player, block, ability, value, System.currentTimeMillis()));
        return value;
    }
    
    public static boolean isRegionProtectedFromBuild(final Ability ability, final Location loc) {
        return isRegionProtectedFromBuild(ability.getPlayer(), ability.getName(), loc);
    }
    
    public static boolean isRegionProtectedFromBuild(final Player player, final Location loc) {
        return isRegionProtectedFromBuild(player, null, loc);
    }
    
    public static boolean isRegionProtectedFromBuildPostCache(final Player player, final String ability, final Location loc) {
        if (player == null || loc == null) {
            return true;
        }
        final boolean allowHarmless = ConfigManager.isAllowHarmlessAbilities();
        final boolean respectWorldGuard = ConfigManager.isRespectWorldGuard();
        boolean isIgnite = false;
        boolean isExplosive = false;
        boolean isHarmless = false;
        boolean isPassive = false;
        boolean allowDangerousFlag = true;
        final CoreAbility coreAbility = CoreAbility.getAbility(ability);
        if (coreAbility != null) {
            isIgnite = coreAbility.isIgniteAbility();
            isExplosive = coreAbility.isExplosiveAbility();
            isHarmless = coreAbility.isHarmlessAbility();
            isPassive = (coreAbility instanceof PassiveAbility);
            allowDangerousFlag = !(coreAbility instanceof MineableAbility);
        }
        if (ability == null && allowHarmless) {
            return false;
        }
        final Location playerLoc = player.getLocation();
        boolean isProtected = isLocationProtected(player, loc, respectWorldGuard, isIgnite, isExplosive, isHarmless, isPassive, allowHarmless, allowDangerousFlag, ability);
        if (!isProtected && !loc.equals((Object)playerLoc)) {
            isProtected = isLocationProtected(player, playerLoc, respectWorldGuard, isIgnite, isExplosive, isHarmless, isPassive, allowHarmless, allowDangerousFlag, ability);
        }
        return isProtected;
    }
    
    private static boolean isLocationProtected(final Player player, final Location location, final boolean respectWorldGuard, final boolean isIgnite, final boolean isExplosive, final boolean isHarmless, final boolean isPassive, final boolean allowHarmless, final boolean allowDangerousFlag, final String ability) {
        final World world = location.getWorld();
        if (!respectWorldGuard || player.hasPermission("worldguard.region.bypass." + world.getName())) {
            return false;
        }
        final WorldGuardPlugin wg = ProjectKorra.plugin.getWorldGuardPlugin();
        final RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(world));
        if (regionManager != null) {
            final ApplicableRegionSet regions = regionManager.getApplicableRegions(BlockVector3.at(location.getX(), location.getY(), location.getZ()));
            final String blockedMagic = findBlockedMagicFlagOnRegion(regions);
            if (blockedMagic != null) {
                final String[] split2;
                final String[] split = split2 = blockedMagic.replace(" ", "").split(",");
                for (final String potentialAbility : split2) {
                    if (potentialAbility.equalsIgnoreCase(ability)) {
                        return true;
                    }
                }
            }
            final StateFlag.State dangerousState = findDangerousFlagOnRegion(regions);
            if (dangerousState == StateFlag.State.ALLOW && allowDangerousFlag) {
                return false;
            }
            if (dangerousState == StateFlag.State.DENY) {
                return !isPassive;
            }
        }
        if (isHarmless && allowHarmless) {
            return false;
        }
        if (!player.isOnline()) {
            return true;
        }
        if (isIgnite && !wg.hasPermission((CommandSender)player, "worldguard.override.lighter")) {
            final boolean blockLighter = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(BukkitAdapter.adapt(world)).blockLighter;
            if (blockLighter) {
                return true;
            }
        }
        if (isExplosive) {
            final boolean blockTNTExplosions = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(BukkitAdapter.adapt(location.getWorld())).blockTNTExplosions;
            if (blockTNTExplosions) {
                return true;
            }
            if (!WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery().testBuild(BukkitAdapter.adapt(location), wg.wrapPlayer(player), new StateFlag[] { Flags.TNT })) {
                return true;
            }
        }
        return !canBuild(player, location);
    }
    
    private static boolean canBuild(final Player player, final Location location) {
        final WorldGuardPlugin wgPlugin = WorldGuardPlugin.inst();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        return query.testBuild(BukkitAdapter.adapt(location), wgPlugin.wrapPlayer(player), new StateFlag[0]);
    }
    
    private static StateFlag.State findDangerousFlagOnRegion(final ApplicableRegionSet regions) {
        for (final ProtectedRegion region : regions) {
            final StateFlag.State state = (StateFlag.State)region.getFlag((Flag)ProjectKorra.plugin.getDangerousFlag());
            if (state != null) {
                return state;
            }
        }
        return null;
    }
    
    private static String findBlockedMagicFlagOnRegion(final ApplicableRegionSet regions) {
        for (final ProtectedRegion region : regions) {
            final String value = (String)region.getFlag((Flag)ProjectKorra.plugin.getBlockedMagic());
            if (value != null) {
                return value;
            }
        }
        return null;
    }
    
    public static boolean isSolid(final Block block) {
        return !GeneralMethods.NON_OPAQUE_SET.contains(block.getType());
    }
    
    public static boolean isUndead(final Entity entity) {
        return entity != null && (entity.getType() == EntityType.ZOMBIE || entity.getType() == EntityType.BLAZE || entity.getType() == EntityType.GIANT || entity.getType() == EntityType.IRON_GOLEM || entity.getType() == EntityType.MAGMA_CUBE || entity.getType() == EntityType.ZOMBIFIED_PIGLIN || entity.getType() == EntityType.SKELETON || entity.getType() == EntityType.SLIME || entity.getType() == EntityType.SNOWMAN || entity.getType() == EntityType.ZOMBIE);
    }
    
    public static boolean isWeapon(final Material mat) {
        return mat == Material.WOODEN_AXE || mat == Material.WOODEN_PICKAXE || mat == Material.WOODEN_HOE || mat == Material.WOODEN_SWORD || mat == Material.STONE_AXE || mat == Material.STONE_PICKAXE || mat == Material.STONE_HOE || mat == Material.STONE_SWORD || mat == Material.IRON_AXE || mat == Material.IRON_PICKAXE || mat == Material.IRON_SWORD || mat == Material.IRON_HOE || mat == Material.DIAMOND_AXE || mat == Material.DIAMOND_PICKAXE || mat == Material.DIAMOND_SWORD || mat == Material.DIAMOND_HOE || mat == Material.GOLDEN_AXE || mat == Material.GOLDEN_HOE || mat == Material.GOLDEN_SWORD || mat == Material.GOLDEN_PICKAXE || mat == Material.GOLDEN_HOE;
    }
    
    public static void finishBendingPlayerLoading(final Player player, final BendingPlayer bPlayer) {
        final StoredBendingPlayer storedBendingPlayer = BendingPlayerManager.getStoredBendingPlayer(player.getUniqueId());
        bPlayer.setToggled(storedBendingPlayer.isToggled());
        if (!bPlayer.isToggled()) {
            player.sendMessage(String.valueOf(ChatColor.YELLOW) + "\u041d\u0430\u043f\u043e\u043c\u0438\u043d\u0430\u0435\u043c, \u0447\u0442\u043e \u0412\u044b \u0432\u044b\u043a\u043b\u044e\u0447\u0438\u043b\u0438 \u043c\u0430\u0433\u0438\u044e \u043f\u0435\u0440\u0435\u0434 \u043f\u043e\u0441\u043b\u0435\u0434\u043d\u0438\u043c \u0432\u044b\u0445\u043e\u0434\u043e\u043c. \u0412\u043a\u043b\u044e\u0447\u0438\u0442\u0435 \u0435\u0451 \u0441\u043d\u043e\u0432\u0430 \u0441 \u043f\u043e\u043c\u043e\u0449\u044c\u044e Shift F \u0438\u043b\u0438 /b toggle.");
        }
        bPlayer.setTremorSense(storedBendingPlayer.isTremorSense());
        bPlayer.setIllumination(storedBendingPlayer.isIllumination());
        bPlayer.setToggledPassiveAbilities(storedBendingPlayer.getToggledPassives());
        Preset.loadPresets(player);
        final boolean chatEnabled = ConfigManager.languageConfig.get().getBoolean("Chat.Enable");
        String prefix;
        if (bPlayer.getElements().size() > 1) {
            prefix = Element.AVATAR.getPrefix();
        }
        else if (bPlayer.getElements().size() == 1) {
            final Element element = bPlayer.getElements().get(0);
            prefix = element.getPrefix();
        }
        else {
            prefix = String.valueOf(ChatColor.WHITE) + ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Chat.Prefixes.Nonbender"));
        }
        if (chatEnabled) {
            player.setDisplayName(player.getName());
            player.setDisplayName(prefix + String.valueOf(ChatColor.RESET) + player.getDisplayName());
        }
        if (player.getGameMode() != GameMode.CREATIVE) {
            final Map<Integer, String> bound = bPlayer.getActualAbilities();
            for (final String str : bound.values()) {
                if (str.equalsIgnoreCase("AirSpout") || str.equalsIgnoreCase("WaterSpout") || str.equalsIgnoreCase("SandSpout")) {
                    new BukkitRunnable() {
                        public void run() {
                            player.setFlying(false);
                            player.setAllowFlight(false);
                        }
                    }.runTaskLater((Plugin)ProjectKorra.plugin, 2L);
                    break;
                }
            }
        }
        Bukkit.getServer().getPluginManager().callEvent((Event)new BendingPlayerCreationEvent(bPlayer));
    }
    
    public static void reloadPlugin(final CommandSender sender) {
        ProjectKorra.log.info("Reloading ProjectKorra and configuration");
        final BendingReloadEvent event = new BendingReloadEvent(sender);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            sender.sendMessage(String.valueOf(ChatColor.RED) + "Reload event cancelled");
            return;
        }
        DBConnection.sql.unload();
        stopBending();
        ProjectKorra.getYmlConfigManager().reloadAll((Sender)new PaperSender(sender));
        ConfigManager.defaultConfig.reload();
        ConfigManager.languageConfig.reload();
        ConfigManager.presetConfig.reload();
        Preset.loadExternalPresets();
        new MultiAbilityManager();
        new ComboManager();
        ProjectKorra.collisionManager.stopCollisionDetection();
        ProjectKorra.collisionManager = new CollisionManager();
        ProjectKorra.collisionInitializer = new CollisionInitializer(ProjectKorra.collisionManager);
        CoreAbility.registerAbilities();
        reloadAddonPlugins();
        ProjectKorra.collisionInitializer.initializeDefaultCollisions();
        ProjectKorra.collisionManager.startCollisionDetection();
        DBConnection.init();
        for (final Player player : Bukkit.getOnlinePlayers()) {
            Preset.unloadPreset(player);
            createBendingPlayer(player, player.getName());
            PassiveManager.registerPassives(player);
        }
        GeneralMethods.plugin.updater.checkUpdate();
        ProjectKorra.log.info("Reload complete");
    }
    
    public static void reloadAddonPlugins() {
        for (int i = CoreAbility.getAddonPlugins().size() - 1; i > -1; --i) {
            final String entry = CoreAbility.getAddonPlugins().get(i);
            final String[] split = entry.split("::");
            if (Bukkit.getServer().getPluginManager().isPluginEnabled(split[0])) {
                CoreAbility.registerPluginAbilities((JavaPlugin)Bukkit.getServer().getPluginManager().getPlugin(split[0]), split[1]);
            }
            else {
                CoreAbility.getAddonPlugins().remove(i);
            }
        }
    }
    
    public static void removeBlock(final Block block) {
        if (isAdjacentToThreeOrMoreSources(block)) {
            block.setType(Material.WATER);
        }
        else {
            block.setType(Material.AIR);
        }
    }
    
    public static void removeUnusableAbilities(final String player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        for (final CoreAbility coreAbility : CoreAbility.getAbilities()) {
            final CoreAbility playerAbility = CoreAbility.getAbility(bPlayer.getPlayer(), coreAbility.getClass());
            if (playerAbility != null) {
                if (playerAbility instanceof PassiveAbility && PassiveManager.hasPassive(bPlayer.getPlayer(), playerAbility)) {
                    continue;
                }
                if (bPlayer.canBend(playerAbility)) {
                    continue;
                }
                playerAbility.remove();
            }
        }
        final Map<Integer, String> slots = bPlayer.getActualAbilities();
        final Map<Integer, String> finalAbilities = new HashMap<Integer, String>();
        for (final int i : slots.keySet()) {
            if (bPlayer.canBind(CoreAbility.getAbility(slots.get(i)))) {
                finalAbilities.put(i, slots.get(i));
            }
        }
        bPlayer.setAbilities(finalAbilities);
    }
    
    public static Vector rotateVectorAroundVector(final Vector axis, final Vector rotator, final double degrees) {
        final double angle = Math.toRadians(degrees);
        Vector rotation = axis.clone();
        final Vector rotate = rotator.clone();
        rotation = rotation.normalize();
        final Vector thirdaxis = rotation.crossProduct(rotate).normalize().multiply(rotate.length());
        return rotate.multiply(Math.cos(angle)).add(thirdaxis.multiply(Math.sin(angle)));
    }
    
    public static Vector rotateXZ(final Vector vec, final double theta) {
        final Vector vec2 = vec.clone();
        final double x = vec2.getX();
        final double z = vec2.getZ();
        vec2.setX(x * Math.cos(Math.toRadians(theta)) - z * Math.sin(Math.toRadians(theta)));
        vec2.setZ(x * Math.sin(Math.toRadians(theta)) + z * Math.cos(Math.toRadians(theta)));
        return vec2;
    }
    
    public static Vector rotateYZ(final Vector vec, final double theta) {
        final Vector vec2 = vec.clone();
        final double y = vec2.getY();
        final double z = vec2.getZ();
        vec2.setY(y * Math.cos(Math.toRadians(theta)) - z * Math.sin(Math.toRadians(theta)));
        vec2.setZ(y * Math.sin(Math.toRadians(theta)) + z * Math.cos(Math.toRadians(theta)));
        return vec2;
    }
    
    public static void runDebug() {
        final File debugFile = new File(GeneralMethods.plugin.getDataFolder(), "debug.txt");
        if (debugFile.exists()) {
            debugFile.delete();
        }
        writeToDebug("ProjectKorra Debug: Paste this on http://pastie.org and put it in your bug report thread.");
        writeToDebug("====================");
        writeToDebug("");
        writeToDebug("");
        writeToDebug("Date Created: " + getCurrentDate());
        writeToDebug("Java Version: " + Runtime.class.getPackage().getImplementationVersion());
        writeToDebug("Bukkit Version: " + Bukkit.getServer().getVersion());
        writeToDebug("");
        writeToDebug("ProjectKorra (Core) Information");
        writeToDebug("====================");
        writeToDebug("Version: " + GeneralMethods.plugin.getDescription().getVersion());
        writeToDebug("Author: " + String.valueOf(GeneralMethods.plugin.getDescription().getAuthors()));
        final List<String> officialSidePlugins = new ArrayList<String>();
        if (hasRPG()) {
            officialSidePlugins.add("ProjectKorra RPG v" + getRPG().getDescription().getVersion());
        }
        if (hasItems()) {
            officialSidePlugins.add("ProjectKorra Items v" + getItems().getDescription().getVersion());
        }
        if (hasSpirits()) {
            officialSidePlugins.add("ProjectKorra Spirits v" + getSpirits().getDescription().getVersion());
        }
        if (hasProbending()) {
            officialSidePlugins.add("Probending v" + getProbending().getDescription().getVersion());
        }
        if (!officialSidePlugins.isEmpty()) {
            writeToDebug("");
            writeToDebug("ProjectKorra (Side Plugin) Information");
            writeToDebug("====================");
            for (final String line : officialSidePlugins) {
                writeToDebug(line);
            }
        }
        writeToDebug("");
        writeToDebug("Supported Plugins");
        writeToDebug("====================");
        final boolean respectWorldGuard = ConfigManager.defaultConfig.get().getBoolean("Properties.RegionProtection.RespectWorldGuard");
        final boolean respectPreciousStones = ConfigManager.defaultConfig.get().getBoolean("Properties.RegionProtection.RespectPreciousStones");
        final boolean respectFactions = ConfigManager.defaultConfig.get().getBoolean("Properties.RegionProtection.RespectFactions");
        final boolean respectTowny = ConfigManager.defaultConfig.get().getBoolean("Properties.RegionProtection.RespectTowny");
        final boolean respectGriefPrevention = ConfigManager.defaultConfig.get().getBoolean("Properties.RegionProtection.RespectGriefPrevention");
        final boolean respectLWC = ConfigManager.defaultConfig.get().getBoolean("Properties.RegionProtection.RespectLWC");
        final PluginManager pm = Bukkit.getPluginManager();
        final Plugin wgp = pm.getPlugin("WorldGuard");
        final Plugin psp = pm.getPlugin("PreciousStones");
        final Plugin fcp = pm.getPlugin("Factions");
        final Plugin twnp = pm.getPlugin("Towny");
        final Plugin gpp = pm.getPlugin("GriefPrevention");
        final Plugin massivecore = pm.getPlugin("MassiveCore");
        final Plugin lwc = pm.getPlugin("LWC");
        if (wgp != null && respectWorldGuard) {
            writeToDebug("WorldGuard v" + wgp.getDescription().getVersion());
        }
        if (psp != null && respectPreciousStones) {
            writeToDebug("PreciousStones v" + psp.getDescription().getVersion());
        }
        if (fcp != null && respectFactions) {
            writeToDebug("Factions v" + fcp.getDescription().getVersion());
        }
        if (massivecore != null && respectFactions) {
            writeToDebug("MassiveCore v" + massivecore.getDescription().getVersion());
        }
        if (twnp != null && respectTowny) {
            writeToDebug("Towny v" + twnp.getDescription().getVersion());
        }
        if (gpp != null && respectGriefPrevention) {
            writeToDebug("GriefPrevention v" + gpp.getDescription().getVersion());
        }
        if (lwc != null && respectLWC) {
            writeToDebug("LWC v" + lwc.getDescription().getVersion());
        }
        writeToDebug("");
        writeToDebug("Plugins Hooking Into ProjectKorra (Core)");
        writeToDebug("====================");
        final String[] pkPlugins = { "projectkorrarpg", "projectkorraitems", "projectkorraspirits", "probending" };
        final Plugin[] plugins = Bukkit.getPluginManager().getPlugins();
        for (int length = plugins.length, i = 0; i < length; ++i) {
            final Plugin plugin = plugins[i];
            if (plugin.getDescription().getDepend() != null && plugin.getDescription().getDepend().contains("ProjectKorra") && !Arrays.asList(pkPlugins).contains(plugin.getName().toLowerCase())) {
                writeToDebug(plugin.getDescription().getName() + " v" + plugin.getDescription().getVersion());
            }
        }
        writeToDebug("");
        writeToDebug("Ability Information");
        writeToDebug("====================");
        final ArrayList<String> stockAbils = new ArrayList<String>();
        final ArrayList<String> unofficialAbils = new ArrayList<String>();
        for (final CoreAbility ability : CoreAbility.getAbilities()) {
            if (ability.getClass().getPackage().getName().startsWith("com.projectkorra")) {
                stockAbils.add(ability.getName());
            }
            else {
                unofficialAbils.add(ability.getName());
            }
        }
        if (!stockAbils.isEmpty()) {
            Collections.sort(stockAbils);
            for (String ability2 : stockAbils) {
                writeToDebug(ability2 + " - STOCK");
            }
        }
        if (!unofficialAbils.isEmpty()) {
            Collections.sort(unofficialAbils);
            for (String ability2 : unofficialAbils) {
                writeToDebug(ability2 + " - UNOFFICAL");
            }
        }
        writeToDebug("");
        writeToDebug("Collection Sizes");
        writeToDebug("====================");
        final ClassLoader loader = ProjectKorra.class.getClassLoader();
        try {
            for (ClassPath.ClassInfo info : ClassPath.from(loader).getTopLevelClasses()) {
                if (info.getName().startsWith("com.projectkorra.")) {
                    final Class<?> clazz = info.load();
                    final Field[] declaredFields = clazz.getDeclaredFields();
                    for (int length2 = declaredFields.length, j = 0; j < length2; ++j) {
                        final Field field = declaredFields[j];
                        final String simpleName = clazz.getSimpleName();
                        field.setAccessible(true);
                        try {
                            final Object obj = field.get(null);
                            if (obj instanceof final Collection collection) {
                                writeToDebug(simpleName + ": " + field.getName() + " size=" + collection.size());
                            }
                            else if (obj instanceof final Map map) {
                                writeToDebug(simpleName + ": " + field.getName() + " size=" + map.size());
                            }
                        }
                        catch (final Exception ex) {}
                    }
                }
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        writeToDebug("");
        writeToDebug("CoreAbility Debugger");
        writeToDebug("====================");
        for (final String line2 : CoreAbility.getDebugString().split("\\n")) {
            writeToDebug(line2);
        }
    }
    
    public static void saveAbility(final BendingPlayer bPlayer, final int slot, final String ability) {
        if (bPlayer == null) {
            return;
        }
        final UUID uuid = bPlayer.getUUID();
        final BindChangeEvent event = new BindChangeEvent(Bukkit.getPlayer(uuid), ability, slot, false);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        if (MultiAbilityManager.playerAbilities.containsKey(Bukkit.getPlayer(bPlayer.getUUID()))) {
            return;
        }
        final Map<Integer, String> abilities = bPlayer.getActualAbilities();
        ForkJoinPool.commonPool().execute(() -> DBConnection.sql.savePlayerSlot(uuid, slot, (abilities.get(slot) == null) ? null : abilities.get(slot)));
    }
    
    public static void saveElements(final BendingPlayer bPlayer) {
        if (bPlayer == null) {
            return;
        }
        final StringBuilder elements = new StringBuilder();
        if (bPlayer.hasElement(Element.AIR, false)) {
            elements.append("a");
        }
        if (bPlayer.hasElement(Element.WATER, false)) {
            elements.append("w");
        }
        if (bPlayer.hasElement(Element.EARTH, false)) {
            elements.append("e");
        }
        if (bPlayer.hasElement(Element.FIRE, false)) {
            elements.append("f");
        }
        if (bPlayer.hasElement(Element.CHI, false)) {
            elements.append("c");
        }
        boolean hasAddon = false;
        final List<Element> addonElements = Arrays.asList(Element.getAddonElements());
        for (final Element element : bPlayer.getElements()) {
            if (addonElements.contains(element)) {
                if (!hasAddon) {
                    hasAddon = true;
                    elements.append(";");
                }
                elements.append(element.getName()).append(",");
            }
        }
        if (elements.isEmpty()) {
            elements.append("NULL");
        }
        saveElements(bPlayer.getUUID(), elements.toString());
    }
    
    public static void saveElements(final UUID uuid, final String elements) {
        ForkJoinPool.commonPool().execute(() -> DBConnection.sql.savePlayerElements(uuid, elements));
    }
    
    public static void saveSubElements(final BendingPlayer bPlayer) {
        if (bPlayer == null) {
            return;
        }
        final StringBuilder subs = new StringBuilder();
        if (bPlayer.hasSubElement(Element.METAL, false)) {
            subs.append("m");
        }
        if (bPlayer.hasSubElement(Element.LAVA, false)) {
            subs.append("v");
        }
        if (bPlayer.hasSubElement(Element.SAND, false)) {
            subs.append("s");
        }
        if (bPlayer.hasSubElement(Element.COMBUSTION, false)) {
            subs.append("c");
        }
        if (bPlayer.hasSubElement(Element.LIGHTNING, false)) {
            subs.append("l");
        }
        if (bPlayer.hasSubElement(Element.SPIRITUAL, false)) {
            subs.append("t");
        }
        if (bPlayer.hasSubElement(Element.FLIGHT, false)) {
            subs.append("f");
        }
        if (bPlayer.hasSubElement(Element.ICE, false)) {
            subs.append("i");
        }
        if (bPlayer.hasSubElement(Element.HEALING, false)) {
            subs.append("h");
        }
        if (bPlayer.hasSubElement(Element.BLOOD, false)) {
            subs.append("b");
        }
        if (bPlayer.hasSubElement(Element.PLANT, false)) {
            subs.append("p");
        }
        boolean hasAddon = false;
        final List<Element.SubElement> subElements = Arrays.asList(Element.getAddonSubElements());
        for (final Element.SubElement element : bPlayer.getSubElements()) {
            if (subElements.contains(element)) {
                if (!hasAddon) {
                    hasAddon = true;
                    subs.append(";");
                }
                subs.append(element.getName()).append(",");
            }
        }
        if (subs.isEmpty()) {
            subs.append("NULL");
        }
        saveSubElements(bPlayer.getUUID(), subs.toString());
    }
    
    public static void saveSubElements(final UUID uuid, final String subElements) {
        ForkJoinPool.commonPool().execute(() -> DBConnection.sql.savePlayerSubElements(uuid, subElements));
    }
    
    public static void savePermaRemoved(final BendingPlayer bPlayer) {
        if (bPlayer == null) {
            return;
        }
        final boolean permaRemoved = bPlayer.isPermaRemoved();
        ForkJoinPool.commonPool().execute(() -> DBConnection.sql.savePlayerPermaRemoved(bPlayer.getUUID(), permaRemoved));
    }
    
    public static void setVelocity(final Entity entity, final Vector velocity) {
        if (entity instanceof TNTPrimed) {
            if (ConfigManager.defaultConfig.get().getBoolean("Properties.BendingAffectFallingSand.TNT")) {
                entity.setVelocity(velocity.multiply(ConfigManager.defaultConfig.get().getDouble("Properties.BendingAffectFallingSand.TNTStrengthMultiplier")));
            }
            return;
        }
        if (entity instanceof FallingBlock) {
            if (ConfigManager.defaultConfig.get().getBoolean("Properties.BendingAffectFallingSand.Normal")) {
                entity.setVelocity(velocity.multiply(ConfigManager.defaultConfig.get().getDouble("Properties.BendingAffectFallingSand.NormalStrengthMultiplier")));
            }
            return;
        }
        if (velocity.getX() > 4.0) {
            velocity.setX(4);
        }
        else if (velocity.getX() < -4.0) {
            velocity.setX(-4);
        }
        if (velocity.getY() > 4.0) {
            velocity.setY(4);
        }
        else if (velocity.getY() < -4.0) {
            velocity.setY(-4);
        }
        if (velocity.getZ() > 4.0) {
            velocity.setZ(4);
        }
        else if (velocity.getZ() < -4.0) {
            velocity.setZ(-4);
        }
        entity.setVelocity(velocity);
    }
    
    public static FallingBlock spawnFallingBlock(final Location loc, final Material type) {
        return spawnFallingBlock(loc, type, (byte)0);
    }
    
    public static FallingBlock spawnFallingBlock(final Location loc, final Material type, final byte data) {
        return loc.getWorld().spawnFallingBlock(loc, type, data);
    }
    
    public static FallingBlock spawnFallingBlock(final Location loc, final Material type, final byte data, final boolean preventForming) {
        final FallingBlock fallingBlock = spawnFallingBlock(loc, type, data);
        if (preventForming) {
            fallingBlock.addScoreboardTag("preventForming");
        }
        return fallingBlock;
    }
    
    public static FallingBlock spawnFallingBlock(final Location loc, final Material type, final byte data, final Consumer<EntityChangeBlockEvent> onForming) {
        final FallingBlock fallingBlock = spawnFallingBlock(loc, type, data);
        GeneralMethods.AWAITING_BLOCK_FORM_CONSUMERS.put(fallingBlock, onForming);
        return fallingBlock;
    }
    
    public static void sendBrandingMessage(final CommandSender sender, String message) {
        ChatColor color;
        try {
            color = ChatColor.valueOf(ConfigManager.languageConfig.get().getString("Chat.Branding.Color").toUpperCase());
        }
        catch (final IllegalArgumentException exception) {
            color = ChatColor.GOLD;
        }
        message = ChatColor.translateAlternateColorCodes('&', message);
        final String prefix = ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Chat.Branding.ChatPrefix.Prefix")) + String.valueOf(color) + "ProjectKorra" + ChatColor.translateAlternateColorCodes('&', ConfigManager.languageConfig.get().getString("Chat.Branding.ChatPrefix.Suffix"));
        if (!(sender instanceof Player)) {
            sender.sendMessage(prefix + message);
        }
        else {
            String lastColor = "";
            final StringBuilder newMessage = new StringBuilder();
            for (int i = 0; i < message.split("").length; ++i) {
                final String c = message.split("")[i];
                if (c.equalsIgnoreCase("§")) {
                    lastColor = "§" + message.split("")[i + 1];
                    newMessage.append(c);
                }
                else if (c.equalsIgnoreCase(" ")) {
                    newMessage.append(" ").append(lastColor);
                }
                else {
                    newMessage.append(c);
                }
            }
            sender.sendMessage(newMessage.toString());
        }
    }
    
    public static Location getMainHandLocation(final Player player) {
        final double y = 1.2 - (player.isSneaking() ? 0.4 : 0.0);
        if (player.getMainHand() == MainHand.LEFT) {
            return getLeftSide(player.getLocation(), 0.55).add(0.0, y, 0.0).add(player.getLocation().getDirection().multiply(0.8));
        }
        return getRightSide(player.getLocation(), 0.55).add(0.0, y, 0.0).add(player.getLocation().getDirection().multiply(0.8));
    }
    
    public static Location getOffHandLocation(final Player player) {
        final double y = 1.2 - (player.isSneaking() ? 0.4 : 0.0);
        if (player.getMainHand() == MainHand.RIGHT) {
            return getLeftSide(player.getLocation(), 0.55).add(0.0, y, 0.0).add(player.getLocation().getDirection().multiply(0.8));
        }
        return getRightSide(player.getLocation(), 0.55).add(0.0, y, 0.0).add(player.getLocation().getDirection().multiply(0.8));
    }
    
    public static void startCacheCleaner(final double period) {
        Bukkit.getScheduler().runTaskTimer((Plugin)ProjectKorra.plugin, () -> {
            GeneralMethods.BLOCK_CACHE.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final CachedBlocksElements blockCacheElementMap = iterator.next();
                blockCacheElementMap.cleanup(period);
            }
        }, 0L, (long)(period / 20.0));
    }
    
    public static void stopBending() {
        for (final CoreAbility ability : CoreAbility.getAbilities()) {
            if (ability instanceof final AddonAbility addonAbility) {
                addonAbility.stop();
            }
        }
        CoreAbility.removeAll();
        EarthAbility.stopBending();
        WaterAbility.stopBending();
        FireAbility.stopBending();
        TempBlockManager.revertAll();
        TempArmor.revertAll();
        TempArmorStand.removeAll();
        MovementHandler.resetAll();
        MultiAbilityManager.removeAll();
    }
    
    public static void stopPlugin() {
        GeneralMethods.plugin.getServer().getPluginManager().disablePlugin((Plugin)GeneralMethods.plugin);
    }
    
    public static void writeToDebug(final String message) {
        try {
            final File dataFolder = GeneralMethods.plugin.getDataFolder();
            if (!dataFolder.exists()) {
                dataFolder.mkdir();
            }
            final File saveTo = new File(GeneralMethods.plugin.getDataFolder(), "debug.txt");
            if (!saveTo.exists()) {
                saveTo.createNewFile();
            }
            final FileWriter fw = new FileWriter(saveTo, true);
            final PrintWriter pw = new PrintWriter(fw);
            pw.println(message);
            pw.flush();
            pw.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static BlockData getWaterData(final int level) {
        return Material.WATER.createBlockData(d -> ((Levelled)d).setLevel((level < 0 || level > ((Levelled)d).getMaximumLevel()) ? 0 : level));
    }
    
    public static TempBlock createStaticLiquidBlock(final Block block, final Material material, final int level, final int revertTime) {
        if (material != Material.WATER) {
            return null;
        }
        return TempBlockManager.createTempBlock(block, material, getWaterData(0), false, null, revertTime, false);
    }
    
    static {
        FORTUNE_AFFECTED = Set.of(Material.COAL_ORE, Material.DIAMOND_ORE, Material.EMERALD_ORE, Material.IRON_ORE, Material.LAPIS_ORE, Material.NETHER_GOLD_ORE, Material.NETHER_QUARTZ_ORE, Material.REDSTONE_ORE);
        NON_BREAKABLE = new Material[] { Material.OBSIDIAN, Material.BEDROCK, Material.BARRIER, Material.END_PORTAL_FRAME };
        NON_BREAKABLE_SET = new HashSet<Material>(Arrays.asList(Material.OBSIDIAN, Material.BEDROCK, Material.BARRIER, Material.END_PORTAL_FRAME));
        NON_OPAQUE = new Material[] { Material.AIR, Material.CAVE_AIR, Material.VOID_AIR, Material.WATER, Material.LAVA, Material.POWERED_RAIL, Material.DETECTOR_RAIL, Material.GRASS, Material.DEAD_BUSH, Material.DANDELION, Material.POPPY, Material.BROWN_MUSHROOM, Material.RED_MUSHROOM, Material.TORCH, Material.FIRE, Material.REDSTONE_WIRE, Material.WHEAT, Material.LADDER, Material.RAIL, Material.OAK_WALL_SIGN, Material.LEVER, Material.STONE_PRESSURE_PLATE, Material.OAK_PRESSURE_PLATE, Material.REDSTONE_TORCH, Material.SNOW, Material.SUGAR_CANE, Material.END_PORTAL, Material.REPEATER, Material.PUMPKIN_STEM, Material.MELON_STEM, Material.VINE, Material.LILY_PAD, Material.NETHER_WART, Material.COCOA, Material.TRIPWIRE_HOOK, Material.TRIPWIRE, Material.CARROTS, Material.POTATOES, Material.OAK_BUTTON, Material.LIGHT_WEIGHTED_PRESSURE_PLATE, Material.HEAVY_WEIGHTED_PRESSURE_PLATE, Material.COMPARATOR, Material.DAYLIGHT_DETECTOR, Material.WHITE_CARPET, Material.LARGE_FERN, Material.BAMBOO, Material.END_ROD, Material.CHORUS_PLANT, Material.CHORUS_FLOWER, Material.BEETROOTS, Material.END_GATEWAY, Material.OAK_SAPLING, Material.SPRUCE_SAPLING, Material.BIRCH_SAPLING, Material.JUNGLE_SAPLING, Material.ACACIA_SAPLING, Material.DARK_OAK_SAPLING };
        NON_OPAQUE_SET = new HashSet<Material>(Arrays.asList(GeneralMethods.NON_OPAQUE));
        INTERACTABLE_MATERIALS = new Material[] { Material.ACACIA_DOOR, Material.ACACIA_FENCE_GATE, Material.ACACIA_TRAPDOOR, Material.ACACIA_BUTTON, Material.BIRCH_DOOR, Material.BIRCH_FENCE_GATE, Material.BIRCH_TRAPDOOR, Material.BIRCH_BUTTON, Material.DARK_OAK_DOOR, Material.DARK_OAK_FENCE_GATE, Material.DARK_OAK_TRAPDOOR, Material.DARK_OAK_BUTTON, Material.JUNGLE_DOOR, Material.JUNGLE_FENCE_GATE, Material.JUNGLE_TRAPDOOR, Material.JUNGLE_BUTTON, Material.OAK_DOOR, Material.OAK_FENCE_GATE, Material.OAK_TRAPDOOR, Material.OAK_BUTTON, Material.SPRUCE_DOOR, Material.SPRUCE_FENCE_GATE, Material.SPRUCE_TRAPDOOR, Material.SPRUCE_BUTTON, Material.ANVIL, Material.BEACON, Material.RED_BED, Material.OAK_BOAT, Material.BREWING_STAND, Material.FURNACE, Material.CAKE, Material.CHEST, Material.COMMAND_BLOCK, Material.DISPENSER, Material.DRAGON_EGG, Material.DROPPER, Material.ENCHANTING_TABLE, Material.ENDER_CHEST, Material.END_PORTAL_FRAME, Material.HOPPER, Material.HOPPER_MINECART, Material.COMMAND_BLOCK_MINECART, Material.JUKEBOX, Material.LEVER, Material.MINECART, Material.NOTE_BLOCK, Material.STONE_BUTTON, Material.TRAPPED_CHEST, Material.CRAFTING_TABLE };
        INTERACTABLE_MATERIALS_SET = new HashSet<Material>(Arrays.asList(GeneralMethods.INTERACTABLE_MATERIALS));
        BLOCK_CACHE = (Map)FastMap.newMap();
        AWAITING_BLOCK_FORM_CONSUMERS = new WeakHashMap<FallingBlock, Consumer<EntityChangeBlockEvent>>();
    }
    
    private static class CachedBlocksElements
    {
        private final Map<Block, BlockCacheElement> blockCacheElements;
        
        private CachedBlocksElements() {
            this.blockCacheElements = (Map<Block, BlockCacheElement>)FastMap.newMap();
        }
        
        public BlockCacheElement getBlockCacheElement(final Block block) {
            return this.blockCacheElements.get(block);
        }
        
        public void addBlockCacheElement(final BlockCacheElement element) {
            this.blockCacheElements.put(element.getBlock(), element);
        }
        
        public void cleanup(final double period) {
            this.blockCacheElements.values().removeIf(blockCacheElement -> System.currentTimeMillis() - blockCacheElement.getTime() > period);
        }
    }
}
