// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Util;

import java.util.Calendar;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.io.IOException;
import org.bukkit.Location;
import org.bukkit.entity.AnimalTamer;
import org.bukkit.inventory.ItemStack;
import net.Zrips.CMILib.Items.CMIItemStack;
import java.util.TreeMap;
import java.util.UUID;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Wolf;
import java.util.HashMap;
import org.bukkit.inventory.EntityEquipment;
import net.Zrips.CMILib.Version.Version;
import com.MobFarmManager.Zrips.Listeners.EntityItemPickupListener;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Tameable;
import org.bukkit.Material;
import org.bukkit.entity.ItemFrame;
import net.Zrips.CMILib.Colors.CMIChatColor;
import com.MobFarmManager.Zrips.Locale.MFMLC;
import net.Zrips.CMILib.RawMessages.RawMessage;
import com.MobFarmManager.Zrips.ConfigManager;
import java.util.List;
import org.bukkit.World;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Collection;
import java.util.Arrays;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import org.bukkit.Chunk;
import org.bukkit.entity.Player;
import java.util.HashSet;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.io.Writer;
import java.io.File;
import com.MobFarmManager.Zrips.MFM;

public class ChunkManager
{
    private int scheduleId;
    private MFM plugin;
    int times;
    Long total;
    boolean reset;
    File file;
    Writer writer;
    String logFolderName;
    
    public ChunkManager(final MFM plugin) {
        this.scheduleId = -1;
        this.times = 0;
        this.total = 0L;
        this.reset = false;
        this.file = null;
        this.writer = null;
        this.logFolderName = "Logs";
        this.plugin = plugin;
    }
    
    public void stopScheduler() {
        if (this.scheduleId > 0) {
            Bukkit.getServer().getScheduler().cancelTask(this.scheduleId);
        }
    }
    
    public void RunScheduler() {
        if (!this.plugin.isEnabled()) {
            return;
        }
        this.stopScheduler();
        this.scheduleId = Bukkit.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                ChunkManager.this.initiateCleaner();
            }
        }, this.plugin.getConfigManager().getAutoCleanInterval() * 20L, this.plugin.getConfigManager().getAutoCleanInterval() * 20L);
    }
    
    public Feedback runAutoCleaner() {
        return this.runCleaner(MFM.getInstance().getConfigManager().getAutoCleanMaxRemoved(), null, MFM.getInstance().getConfigManager().isAutoCleanGroupChunks(), MFM.getInstance().getConfigManager().isAutoCleanGroupChunks() ? this.plugin.getConfigManager().getAutoCleanChunkRadius() : this.plugin.getConfigManager().getAutoCleanExpandRange(), true);
    }
    
    public Feedback runCleaner(final int n, final CommandSender commandSender, final boolean b, int n2, final boolean b2) {
        final Feedback feedback = new Feedback();
        if (n2 < 0) {
            n2 = 0;
        }
        final HashSet set = new HashSet();
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            set.add(((Player)iterator.next()).getLocation().getChunk());
        }
        for (final Chunk chunk : set) {
            final World world = chunk.getWorld();
            List<Entity> list = new ArrayList<Entity>();
            if (b) {
                for (int i = chunk.getX() + n2; i >= chunk.getX() - n2; --i) {
                    for (int j = chunk.getZ() + n2; j >= chunk.getZ() - n2; --j) {
                        try {
                            if (!world.isChunkLoaded(i, j)) {
                                continue;
                            }
                        }
                        catch (final Throwable t) {}
                        try {
                            final Entity[] entities = world.getChunkAt(i, j).getEntities();
                            if (entities.length > 0) {
                                list.addAll(Arrays.asList(entities));
                            }
                        }
                        catch (final NoSuchElementException ex) {}
                    }
                }
                for (final Map.Entry entry : this.CheckChunk(list, null, commandSender, null, false, n, false, b2).getRemovedMap().entrySet()) {
                    feedback.addRemoved((int)entry.getValue());
                    feedback.addRemoved((String)entry.getKey(), (Integer)entry.getValue());
                }
            }
            else {
                for (int k = chunk.getX() + n2; k >= chunk.getX() - n2; --k) {
                    for (int l = chunk.getZ() + n2; l >= chunk.getZ() - n2; --l) {
                        try {
                            if (!world.isChunkLoaded(k, l)) {
                                continue;
                            }
                        }
                        catch (final Throwable t2) {}
                        try {
                            final Entity[] entities2 = world.getChunkAt(k, l).getEntities();
                            if (entities2.length == 0) {
                                continue;
                            }
                            if (entities2.length > 0) {
                                list = Arrays.asList(entities2);
                            }
                        }
                        catch (final NoSuchElementException ex2) {
                            continue;
                        }
                        for (final Map.Entry entry2 : this.CheckChunk(list, null, commandSender, null, false, n, false, b2).getRemovedMap().entrySet()) {
                            feedback.addRemoved((int)entry2.getValue());
                            feedback.addRemoved((String)entry2.getKey(), (Integer)entry2.getValue());
                        }
                    }
                }
            }
        }
        return feedback;
    }
    
    public void initiateCleaner() {
        final Long value = System.nanoTime();
        final Feedback runAutoCleaner = this.runAutoCleaner();
        if (runAutoCleaner.getTotalRemoved() > 0 && ConfigManager.AutoCleanInform && !runAutoCleaner.getRemovedMap().isEmpty()) {
            final RawMessage rawMessage = new RawMessage();
            final Map<String, Integer> sortEntityTypeDesc = MFM.getInstance().sortEntityTypeDesc(runAutoCleaner.getRemovedMap());
            String obj = "";
            int n = 0;
            int n2 = 0;
            for (final Map.Entry entry : sortEntityTypeDesc.entrySet()) {
                ++n;
                ++n2;
                if (n > 20) {
                    break;
                }
                if ((int)entry.getValue() == 0) {
                    break;
                }
                if (!obj.isEmpty()) {
                    obj = String.valueOf(obj) + ", ";
                }
                if (n2 > 5 && !obj.isEmpty()) {
                    n2 = 0;
                    obj = String.valueOf(obj) + "\n";
                }
                obj = String.valueOf(obj) + "&f" + ((String)entry.getKey()).toLowerCase().replace("_", " ").substring(0, 1).toUpperCase() + ((String)entry.getKey()).toLowerCase().replace("_", " ").substring(1) + "&7:" + entry.getValue();
            }
            rawMessage.addText(MFM.getInstance().getMsg(MFMLC.info_cleanup, "[amount]", runAutoCleaner.getTotalRemoved())).addHover(obj);
            for (final Player player : Bukkit.getOnlinePlayers()) {
                if (!player.hasPermission("mfm.cleaninform")) {
                    continue;
                }
                rawMessage.show(player);
            }
        }
        if (runAutoCleaner.getTotalRemoved() >= this.plugin.getConfigManager().getLogFrom() && this.plugin.getConfigManager().isLogEnabled()) {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)MFM.getInstance(), (Runnable)new Runnable() {
                @Override
                public void run() {
                    final StringBuilder sb = new StringBuilder();
                    for (final Map.Entry entry : runAutoCleaner.getRemovedMap().entrySet()) {
                        if ((int)entry.getValue() == 0) {
                            break;
                        }
                        if (!sb.toString().isEmpty()) {
                            sb.append(", ");
                        }
                        sb.append(String.valueOf(((String)entry.getKey()).toLowerCase().replace("_", " ").substring(0, 1).toUpperCase()) + ((String)entry.getKey()).toLowerCase().replace("_", " ").substring(1) + ":" + entry.getValue());
                    }
                    ChunkManager.this.plugin.getChunkManager().log(null, "AutoCleaner removed: " + CMIChatColor.stripColor(sb.toString()));
                }
            });
        }
        ++this.times;
        this.total += System.nanoTime() - value;
        if (this.times > 5 && !this.reset) {
            this.times = 0;
            this.total = 0L;
            this.reset = true;
        }
    }
    
    public void CheckChunk(final World world, final int n, final int n2, final Entity entity, final Player player, final boolean b, final Boolean b2) {
        this.CheckChunk(Arrays.asList(world.getChunkAt(n, n2).getEntities()), entity, (CommandSender)player, null, b, b2);
    }
    
    private boolean ignoreFullItemFrames(final Entity entity) {
        if (this.plugin.getConfigManager().isIgnoreFullItemFrames() && entity.getType().toString().contains("ITEM_FRAME")) {
            final ItemFrame itemFrame = (ItemFrame)entity;
            if (itemFrame.getItem() != null && itemFrame.getItem().getType() != Material.AIR) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isTamed(final Entity entity) {
        return this.plugin.getConfigManager().isIgnoreTamedAnimals() && entity instanceof Tameable && (!(entity instanceof Horse) || ((Horse)entity).getPassenger() instanceof Player) && ((Tameable)entity).isTamed();
    }
    
    private boolean isBaby(final Entity entity) {
        return this.plugin.getConfigManager().isIgnoreBabyAnimals() && entity instanceof Animals && (!(entity instanceof Horse) || ((Horse)entity).getPassenger() instanceof Player) && !((Animals)entity).isAdult();
    }
    
    private boolean isIgnoreWithSadle(final Entity entity) {
        return this.plugin.getConfigManager().isIgnoreWithSadle() && entity instanceof Pig && ((Pig)entity).hasSaddle();
    }
    
    private boolean hasName(final Entity entity) {
        return this.plugin.getConfigManager().isIgnoreNamedAnimals() && Util.getCustomName(entity) != null;
    }
    
    public boolean ignoreEntityWithPickedItem(final Entity entity) {
        if (!MFM.getInstance().getConfigManager().isIgnoreEntityWithPickedItem()) {
            return false;
        }
        if (entity instanceof Player) {
            return false;
        }
        if (!(entity instanceof LivingEntity)) {
            return false;
        }
        final LivingEntity livingEntity = (LivingEntity)entity;
        if (EntityItemPickupListener.cache.contains(livingEntity.getUniqueId())) {
            return true;
        }
        final EntityEquipment equipment = livingEntity.getEquipment();
        return equipment.getLeggings().getType() != Material.AIR || equipment.getBoots().getType() != Material.AIR || equipment.getChestplate().getType() != Material.AIR || equipment.getHelmet().getType() != Material.AIR || equipment.getItemInHand().getType() != Material.AIR || (Version.isCurrentEqualOrHigher(Version.v1_9_R1) && equipment.getItemInOffHand().getType() != Material.AIR);
    }
    
    public Feedback CheckChunk(final List<Entity> list, final Entity entity, final CommandSender commandSender, final Player player, final boolean b, final Boolean b2) {
        return this.CheckChunk(list, entity, commandSender, player, b, 500, true, b2);
    }
    
    public Feedback CheckChunk(final List<Entity> list, final Entity entity, final CommandSender commandSender, final Player player, final boolean b, final int n, final boolean b2, final Boolean b3) {
        final Feedback feedback = new Feedback();
        Player player2 = null;
        if (commandSender instanceof Player) {
            player2 = (Player)commandSender;
        }
        final boolean removeExisting = ConfigManager.RemoveExisting;
        final String s = list.isEmpty() ? null : list.get(0).getLocation().getWorld().getName();
        if (!list.isEmpty() && this.plugin.getConfigManager().getIgnoredWorlds().contains(list.get(0).getLocation().getWorld().getName())) {
            return feedback;
        }
        final HashMap<String, ArrayList<Wolf>> hashMap = new HashMap<String, ArrayList<Wolf>>();
        final HashMap<String, ArrayList<Wolf>> hashMap2 = new HashMap<String, ArrayList<Wolf>>();
        final HashMap<String, Integer> hashMap3 = new HashMap<String, Integer>();
        String s2 = "TEMP";
        boolean b4 = false;
        for (final Entity entity2 : list) {
            if (entity2 == null) {
                continue;
            }
            if (entity2.getType() == EntityType.PLAYER) {
                continue;
            }
            if (entity2.getType() == EntityType.ARMOR_STAND) {
                try {
                    if (((ArmorStand)entity2).isInvisible()) {
                        continue;
                    }
                }
                catch (final Throwable t) {}
            }
            final String fullName = Util.getFullName(entity2);
            if (fullName == null) {
                continue;
            }
            if (b3 != null) {
                if (!s2.equals(fullName)) {
                    final EntityTypeContainer typeContainer = MFM.getInstance().getEntityTypeManager().getTypeContainer(fullName);
                    if (typeContainer != null && ((b3 && !typeContainer.isAutoClean()) || (!b3 && !typeContainer.isManualClean()))) {
                        s2 = fullName;
                        b4 = true;
                        continue;
                    }
                    s2 = fullName;
                    b4 = false;
                }
                if (b4) {
                    continue;
                }
            }
            try {
                if (this.plugin.getConfigManager().isWolfControlEnabled() && entity2 instanceof Wolf) {
                    final Wolf wolf = (Wolf)entity2;
                    if (wolf.isTamed() && !wolf.isSitting()) {
                        final AnimalTamer owner = wolf.getOwner();
                        if (owner != null) {
                            final UUID uniqueId = owner.getUniqueId();
                            if (uniqueId != null) {
                                Integer value = hashMap3.get(uniqueId.toString());
                                if (value == null) {
                                    value = 0;
                                }
                                final Integer value2 = value + 1;
                                if (value2 > this.plugin.getConfigManager().getWolfControlMax()) {
                                    wolf.setSitting(true);
                                }
                                hashMap3.put(uniqueId.toString(), value2);
                            }
                        }
                    }
                }
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
            hashMap.computeIfAbsent(fullName, p0 -> new ArrayList()).add((Wolf)entity2);
            final String groupByEntity = this.plugin.getEntityGroupTypeManager().getGroupByEntity(fullName, s);
            if (groupByEntity == null) {
                continue;
            }
            hashMap2.computeIfAbsent(groupByEntity, p0 -> new ArrayList()).add((Wolf)entity2);
        }
        try {
            if (this.plugin.getConfigManager().isWolfControlEnabled()) {
                for (final Map.Entry entry : hashMap3.entrySet()) {
                    if ((int)entry.getValue() <= this.plugin.getConfigManager().getWolfControlMax()) {
                        continue;
                    }
                    final Player player3 = Bukkit.getPlayer(UUID.fromString((String)entry.getKey()));
                    if (player3 == null) {
                        continue;
                    }
                    MFM.getInstance().sendMessage(player3, MFMLC.info_WolfCount, "[amount]", (int)entry.getValue() - this.plugin.getConfigManager().getWolfControlMax());
                }
            }
        }
        catch (final Exception ex2) {
            ex2.printStackTrace();
        }
        boolean b5 = false;
        int n2 = 0;
    Label_1514:
        for (final Map.Entry entry2 : hashMap2.entrySet()) {
            int maxAllowed = this.plugin.getEntityGroupTypeManager().getMaxAllowed((String)entry2.getKey());
            final Boolean removeExisting2 = this.plugin.getEntityGroupTypeManager().isRemoveExisting((String)entry2.getKey());
            if (maxAllowed == -1) {
                continue;
            }
            final ArrayList list2 = (ArrayList)entry2.getValue();
            if (list2.size() <= maxAllowed) {
                continue;
            }
            if (((String)entry2.getKey()).equals("ARMOR_STAND")) {
                if (b3 == null) {
                    continue;
                }
                if (!b3) {
                    continue;
                }
            }
            if (((String)entry2.getKey()).equals("ITEM_FRAME")) {
                continue;
            }
            if (((String)entry2.getKey()).equals("GLOW_ITEM_FRAME")) {
                continue;
            }
            if (list2.size() >= maxAllowed && entity != null && ((Entity)list2.get(0)).getType().toString().equalsIgnoreCase(Util.getFullName(entity))) {
                b5 = true;
            }
            else if (entity != null) {
                for (int i = 0; i < list2.size() - maxAllowed; ++i) {
                    if (n2 >= n) {
                        break Label_1514;
                    }
                    final Entity entity3 = (Entity)list2.get(i);
                    if (Util.ignoreArmorStand(entity3) || this.ignoreFullItemFrames(entity3) || this.ignoreEntityWithPickedItem(entity3) || this.isTamed(entity3) || this.isBaby(entity3) || this.hasName(entity3) || this.isIgnoreWithSadle(entity3)) {
                        if (maxAllowed <= list2.size() - 1 && maxAllowed > 0) {
                            --maxAllowed;
                        }
                    }
                    else if (entity3.getType() != EntityType.PLAYER) {
                        ++n2;
                        try {
                            if ((removeExisting && removeExisting2 == null) || (removeExisting2 != null && removeExisting2)) {
                                entity3.remove();
                                feedback.addRemoved(entity3.getType().toString(), 1);
                            }
                        }
                        catch (final Exception ex3) {}
                    }
                }
            }
            else {
                final TreeMap treeMap = new TreeMap();
                for (int j = 0; j < list2.size() - maxAllowed; ++j) {
                    final Entity value3 = (Entity)list2.get(j);
                    if (Util.ignoreArmorStand(value3) || this.ignoreFullItemFrames(value3) || this.ignoreEntityWithPickedItem(value3) || this.isTamed(value3) || this.isBaby(value3) || this.hasName(value3) || this.isIgnoreWithSadle(value3)) {
                        if (maxAllowed <= list2.size() - 1 && maxAllowed > 0) {
                            --maxAllowed;
                        }
                    }
                    else if (value3.getType() != EntityType.PLAYER) {
                        int ticksLived;
                        for (ticksLived = value3.getTicksLived(); treeMap.get(ticksLived) != null; ++ticksLived) {}
                        treeMap.put(ticksLived, value3);
                    }
                }
                for (final Map.Entry entry3 : treeMap.entrySet()) {
                    if (n2 >= n) {
                        break Label_1514;
                    }
                    ++n2;
                    try {
                        final Entity entity4 = (Entity)entry3.getValue();
                        if ((removeExisting || removeExisting2 != null) && (removeExisting2 == null || !removeExisting2)) {
                            continue;
                        }
                        entity4.remove();
                        feedback.addRemoved(entity4.getType().toString(), 1);
                    }
                    catch (final Exception ex4) {}
                }
            }
        }
    Label_2304:
        for (final Map.Entry entry4 : hashMap.entrySet()) {
            feedback.setEntInChunk(feedback.getEntInChunk() + ((ArrayList)entry4.getValue()).size());
            if (b2) {
                feedback.addEntityType((String)entry4.getKey(), ((ArrayList)entry4.getValue()).size());
            }
            int maxAllowed2 = this.plugin.getEntityTypeManager().getMaxAllowed((String)entry4.getKey(), s);
            final Boolean removeExisting3 = this.plugin.getEntityTypeManager().isRemoveExisting((String)entry4.getKey());
            if (maxAllowed2 == -1) {
                continue;
            }
            final ArrayList list3 = (ArrayList)entry4.getValue();
            if (list3.size() > maxAllowed2 && entity != null && ((String)entry4.getKey()).equalsIgnoreCase(Util.getFullName(entity))) {
                b5 = true;
            }
            else {
                if (list3.size() < maxAllowed2) {
                    continue;
                }
                if (((String)entry4.getKey()).equals("ARMOR_STAND")) {
                    if (b3 == null) {
                        continue;
                    }
                    if (!b3) {
                        continue;
                    }
                }
                if (((String)entry4.getKey()).equals("ITEM_FRAME")) {
                    continue;
                }
                if (((String)entry4.getKey()).equals("GLOW_ITEM_FRAME")) {
                    continue;
                }
                if (entity != null) {
                    for (int k = 0; k < list3.size() - maxAllowed2; ++k) {
                        final Entity entity5 = (Entity)list3.get(k);
                        if (Util.ignoreArmorStand(entity5) || this.ignoreFullItemFrames(entity5) || this.ignoreEntityWithPickedItem(entity5) || this.isTamed(entity5) || this.isBaby(entity5) || this.hasName(entity5) || this.isIgnoreWithSadle(entity5)) {
                            if (maxAllowed2 <= list3.size() - 1 && maxAllowed2 > 0) {
                                --maxAllowed2;
                            }
                        }
                        else {
                            if (n2 >= n) {
                                break Label_2304;
                            }
                            if ((removeExisting && removeExisting3 == null) || (removeExisting3 != null && removeExisting3)) {
                                entity5.remove();
                                feedback.addRemoved(entity5.getType().toString(), 1);
                            }
                            ++n2;
                        }
                    }
                }
                else {
                    final TreeMap treeMap2 = new TreeMap();
                    for (int l = 0; l < list3.size(); ++l) {
                        final Entity value4 = (Entity)list3.get(l);
                        if (!value4.isDead()) {
                            if (value4.getType() != EntityType.PLAYER) {
                                int ticksLived2;
                                for (ticksLived2 = value4.getTicksLived(); treeMap2.get(ticksLived2) != null; ++ticksLived2) {}
                                treeMap2.put(ticksLived2, value4);
                            }
                        }
                    }
                    int size = treeMap2.size();
                    for (final Map.Entry entry5 : treeMap2.entrySet()) {
                        if (n2 >= n) {
                            break Label_2304;
                        }
                        if (size <= maxAllowed2) {
                            break;
                        }
                        final Entity entity6 = (Entity)entry5.getValue();
                        if (Util.ignoreArmorStand(entity6) || this.ignoreFullItemFrames(entity6) || this.ignoreEntityWithPickedItem(entity6) || this.isTamed(entity6) || this.isBaby(entity6) || this.hasName(entity6) || this.isIgnoreWithSadle(entity6)) {
                            ++maxAllowed2;
                        }
                        else {
                            --size;
                            if ((removeExisting || removeExisting3 != null) && (removeExisting3 == null || !removeExisting3)) {
                                continue;
                            }
                            entity6.remove();
                            ++n2;
                            feedback.addRemoved(entity6.getType().toString(), 1);
                        }
                    }
                }
            }
        }
        if (b && player != null && commandSender != null && n2 > 0) {
            this.plugin.sendMessage("clean", player2, "Removed", "[amount]", n2, "[target]", player.getName());
        }
        feedback.setRemoved(n2);
        if (b5) {
            feedback.setSame(true);
            if (Version.isCurrentEqualOrHigher(Version.v1_8_R1) && entity instanceof ArmorStand) {
                final Location location = entity.getLocation();
                final List players = location.getWorld().getPlayers();
                double n3 = -1.0;
                for (final Player player4 : players) {
                    final double distanceSquared = location.distanceSquared(player4.getLocation());
                    if (n3 < 0.0 || n3 > distanceSquared) {
                        n3 = distanceSquared;
                        player2 = player4;
                        if (n3 < 2.0) {
                            break;
                        }
                        continue;
                    }
                }
                if ((n3 > 0.0 && player2 != null) || player2 == null) {
                    if (player2 != null && player2.hasPermission("mfm.bypasslimit.armorstand")) {
                        feedback.setSame(false);
                        return feedback;
                    }
                    if (player2 != null) {
                        final ItemStack itemInMainHand = CMIItemStack.getItemInMainHand(player2);
                        if (itemInMainHand != null && itemInMainHand.getType().name().equals("ARMOR_STAND")) {
                            this.plugin.sendMessage(player2, MFMLC.info_ArmorStandlLimit, "[amount]", new StringBuilder().append(this.plugin.getEntityTypeManager().getMaxAllowed("ARMOR_STAND", s)).toString());
                            Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                                private final /* synthetic */ int val$amount = itemInMainHand.getAmount();
                                
                                @Override
                                public void run() {
                                    itemInMainHand.setAmount(this.val$amount);
                                    CMIItemStack.setItemInMainHand(player2, itemInMainHand);
                                }
                            }, 1L);
                        }
                        else {
                            final ItemStack itemInOffHand = CMIItemStack.getItemInOffHand(player2);
                            if (itemInOffHand != null && itemInOffHand.getType().name().equals("ARMOR_STAND")) {
                                this.plugin.sendMessage(player2, MFMLC.info_ArmorStandlLimit, "[amount]", new StringBuilder().append(this.plugin.getEntityTypeManager().getMaxAllowed("ARMOR_STAND", s)).toString());
                                Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                                    private final /* synthetic */ int val$amount = itemInOffHand.getAmount();
                                    
                                    @Override
                                    public void run() {
                                        itemInOffHand.setAmount(this.val$amount);
                                        CMIItemStack.setItemInOffHand(player2, itemInOffHand);
                                    }
                                }, 1L);
                            }
                        }
                    }
                }
            }
            else if (entity != null && entity.getType() == EntityType.ITEM_FRAME) {
                if (this.frameCheck(player2, feedback, s, "ITEM_FRAME")) {
                    return feedback;
                }
            }
            else if (entity != null && entity.getType().toString().equalsIgnoreCase("GLOW_ITEM_FRAME") && this.frameCheck(player2, feedback, s, "GLOW_ITEM_FRAME")) {
                return feedback;
            }
        }
        return feedback;
    }
    
    private boolean frameCheck(final Player player, final Feedback feedback, final String s, final String s2) {
        if (player != null && player.isOnline()) {
            if (player.hasPermission("mfm.bypasslimit." + s2.replace("_", "").toLowerCase())) {
                feedback.setSame(false);
                return true;
            }
            final ItemStack itemInMainHand = CMIItemStack.getItemInMainHand(player);
            if (itemInMainHand != null && itemInMainHand.getType().name().equals(s2)) {
                this.plugin.sendMessage(player, MFMLC.info_ItemFrameLimit, "[amount]", this.plugin.getEntityTypeManager().getMaxAllowed(s2, s));
                Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                    private final /* synthetic */ int val$amount = itemInMainHand.getAmount();
                    
                    @Override
                    public void run() {
                        itemInMainHand.setAmount(this.val$amount);
                        CMIItemStack.setItemInMainHand(player, itemInMainHand);
                    }
                }, 1L);
            }
            else {
                final ItemStack itemInOffHand = CMIItemStack.getItemInOffHand(player);
                if (itemInOffHand == null || !itemInOffHand.getType().name().equals(s2)) {
                    feedback.setSame(false);
                    return true;
                }
                this.plugin.sendMessage(player, MFMLC.info_ItemFrameLimit, "[amount]", this.plugin.getEntityTypeManager().getMaxAllowed(s2, s));
                Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                    private final /* synthetic */ int val$amount = itemInOffHand.getAmount();
                    
                    @Override
                    public void run() {
                        itemInOffHand.setAmount(this.val$amount);
                        CMIItemStack.setItemInOffHand(player, itemInOffHand);
                    }
                }, 1L);
            }
        }
        return false;
    }
    
    public void closeStream() {
        if (this.writer != null) {
            try {
                this.writer.flush();
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
            try {
                this.writer.close();
            }
            catch (final IOException ex2) {
                ex2.printStackTrace();
            }
        }
    }
    
    public void log(final CommandSender commandSender, final String s) {
        if (!MFM.getInstance().getConfigManager().isLogEnabled()) {
            return;
        }
        final File file = new File(MFM.getInstance().getDataFolder(), this.logFolderName);
        if (!file.isDirectory()) {
            file.mkdir();
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)MFM.getInstance(), (Runnable)new Runnable() {
            private final /* synthetic */ String val$newFileName = new SimpleDateFormat("yyyy_MM_dd").format(new Date());
            
            @Override
            public void run() {
                boolean b = false;
                if (ChunkManager.this.file != null) {
                    if (!ChunkManager.this.file.getName().equalsIgnoreCase(String.valueOf(this.val$newFileName) + ".yml")) {
                        b = true;
                        if (ChunkManager.this.writer != null) {
                            try {
                                if (ChunkManager.this.writer != null) {
                                    ChunkManager.this.writer.flush();
                                }
                            }
                            catch (final Throwable t) {}
                            try {
                                if (ChunkManager.this.writer != null) {
                                    ChunkManager.this.writer.close();
                                }
                            }
                            catch (final Throwable t2) {}
                            ChunkManager.this.writer = null;
                        }
                    }
                }
                else {
                    b = true;
                }
                if (b) {
                    ChunkManager.this.file = new File(ChunkManager.this.plugin.getDataFolder(), String.valueOf(ChunkManager.this.logFolderName) + File.separator + this.val$newFileName + ".yml");
                    if (!ChunkManager.this.file.exists()) {
                        try {
                            ChunkManager.this.file.createNewFile();
                        }
                        catch (final IOException ex) {
                            ex.printStackTrace();
                            return;
                        }
                    }
                }
                try {
                    if (ChunkManager.this.file == null) {
                        ChunkManager.this.file = new File(ChunkManager.this.plugin.getDataFolder(), String.valueOf(ChunkManager.this.logFolderName) + File.separator + this.val$newFileName + ".yml");
                    }
                    if (!ChunkManager.this.file.exists()) {
                        try {
                            ChunkManager.this.file.createNewFile();
                            if (ChunkManager.this.writer != null) {
                                ChunkManager.this.writer.flush();
                                ChunkManager.this.writer.close();
                            }
                            ChunkManager.this.writer = null;
                        }
                        catch (final IOException ex2) {
                            ex2.printStackTrace();
                            return;
                        }
                    }
                    if (ChunkManager.this.writer == null) {
                        try {
                            ChunkManager.this.writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ChunkManager.this.file, true), "UTF-8"));
                        }
                        catch (final Throwable t3) {
                            t3.printStackTrace();
                        }
                    }
                    try {
                        if (ChunkManager.this.writer == null) {
                            return;
                        }
                        ChunkManager.this.writer.append((CharSequence)(String.valueOf(ChunkManager.MiliToDate(System.currentTimeMillis(), "HH:mm:ss")) + " " + s + " " + System.lineSeparator()));
                        ChunkManager.this.writer.flush();
                    }
                    catch (final Throwable t4) {
                        if (ChunkManager.this.writer != null) {
                            ChunkManager.this.writer.flush();
                            ChunkManager.this.writer.close();
                        }
                        ChunkManager.this.writer = null;
                    }
                }
                catch (final Exception | Error exception | Error) {
                    ((Throwable)exception | Error).printStackTrace();
                }
            }
        });
    }
    
    public static String MiliToDate(final long timeInMillis, final String pattern) {
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        final Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(timeInMillis);
        return simpleDateFormat.format(instance.getTime());
    }
}
