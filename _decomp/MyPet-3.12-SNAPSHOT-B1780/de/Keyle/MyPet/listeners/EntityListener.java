// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.listeners;

import org.bukkit.entity.IronGolem;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import org.bukkit.event.entity.EntityTargetEvent;
import de.Keyle.MyPet.api.skill.experience.MonsterExperience;
import org.bukkit.event.entity.EntityDeathEvent;
import de.Keyle.MyPet.api.entity.types.MyEnderman;
import org.bukkit.projectiles.ProjectileSource;
import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.Tameable;
import de.Keyle.MyPet.api.skill.MyPetExperience;
import de.Keyle.MyPet.api.util.hooks.PluginHook;
import de.Keyle.MyPet.api.util.ConfigItem;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.api.event.MyPetSaveEvent;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.event.MyPetCreateEvent;
import org.bukkit.GameMode;
import de.Keyle.MyPet.api.util.hooks.types.LeashEntityHook;
import de.Keyle.MyPet.api.util.service.types.EntityConverterService;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.entity.InactiveMyPet;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.api.util.hooks.types.LeashHook;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.entity.MyPetType;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.Projectile;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.Material;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Zombie;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.event.entity.CreatureSpawnEvent;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;
import java.util.Map;
import org.bukkit.event.Listener;

public class EntityListener implements Listener
{
    Map<UUID, ItemStack> usedItems;
    Set<UUID> justLeashed;
    
    public EntityListener() {
        this.usedItems = new HashMap<UUID, ItemStack>();
        this.justLeashed = new HashSet<UUID>();
    }
    
    @EventHandler(ignoreCancelled = true)
    public void on(final CreatureSpawnEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        if (WorldGroup.getGroupByWorld(event.getLocation().getWorld()).isDisabled()) {
            return;
        }
        if (Configuration.LevelSystem.Experience.PREVENT_FROM_SPAWN_REASON.size() > 0) {
            event.getEntity().setMetadata("SpawnReason", (MetadataValue)new FixedMetadataValue((Plugin)MyPetApi.getPlugin(), (Object)event.getSpawnReason().name()));
        }
        if (event.getEntity() instanceof Zombie) {
            MyPetApi.getPlatformHelper().addZombieTargetGoal((Zombie)event.getEntity());
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void on(final PlayerInteractEvent event) {
        if (WorldGroup.getGroupByWorld(event.getPlayer().getWorld()).isDisabled()) {
            return;
        }
        if (Configuration.Misc.ALLOW_RANGED_LEASHING && event.useItemInHand() != Event.Result.DENY && event.getItem() != null) {
            this.usedItems.put(event.getPlayer().getUniqueId(), event.getItem().clone());
            new BukkitRunnable() {
                public void run() {
                    EntityListener.this.usedItems.remove(event.getPlayer().getUniqueId());
                }
            }.runTaskLater((Plugin)MyPetApi.getPlugin(), 0L);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final EntityShootBowEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        if (WorldGroup.getGroupByWorld(event.getEntity().getWorld()).isDisabled()) {
            return;
        }
        if (Configuration.Misc.ALLOW_RANGED_LEASHING && event.getEntity() instanceof Player && event.getProjectile() instanceof Arrow) {
            final Player player = (Player)event.getEntity();
            final Arrow projectile = (Arrow)event.getProjectile();
            final PlayerInventory inventory = player.getInventory();
            if (event.getBow() != null) {
                projectile.setMetadata("MyPetLeashItem", (MetadataValue)new FixedMetadataValue((Plugin)MyPetApi.getPlugin(), (Object)event.getBow().clone()));
            }
            ItemStack arrow = null;
            if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.9") >= 0) {
                switch (inventory.getItemInOffHand().getType()) {
                    case ARROW:
                    case TIPPED_ARROW:
                    case SPECTRAL_ARROW: {
                        arrow = inventory.getItemInOffHand();
                        break;
                    }
                }
                switch (inventory.getItemInMainHand().getType()) {
                    case ARROW:
                    case TIPPED_ARROW:
                    case SPECTRAL_ARROW: {
                        arrow = inventory.getItemInMainHand();
                        break;
                    }
                }
            }
            if (arrow == null) {
                int firstArrow = -1;
                final int normalArrow = inventory.first(Material.ARROW);
                if (normalArrow != -1) {
                    arrow = inventory.getItem(inventory.first(Material.ARROW));
                    firstArrow = normalArrow;
                }
                if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.9") >= 0) {
                    final int tippedFirst = inventory.first(Material.TIPPED_ARROW);
                    if (tippedFirst != -1 && firstArrow > tippedFirst) {
                        arrow = inventory.getItem(inventory.first(Material.TIPPED_ARROW));
                        firstArrow = tippedFirst;
                    }
                }
                if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.9") >= 0) {
                    final int spectralFirst = inventory.first(Material.SPECTRAL_ARROW);
                    if (spectralFirst != -1 && firstArrow > spectralFirst) {
                        arrow = inventory.getItem(inventory.first(Material.SPECTRAL_ARROW));
                    }
                }
            }
            if (arrow != null) {
                projectile.setMetadata("MyPetLeashItemArrow", (MetadataValue)new FixedMetadataValue((Plugin)MyPetApi.getPlugin(), (Object)arrow.clone()));
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void on(final ProjectileLaunchEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        final Projectile projectile = event.getEntity();
        if (projectile.getShooter() instanceof Player && !(projectile instanceof Arrow)) {
            final Player player = (Player)projectile.getShooter();
            if (WorldGroup.getGroupByWorld(player.getWorld()).isDisabled()) {
                return;
            }
            if (!MyPetApi.getPlayerManager().isMyPetPlayer(player) || !MyPetApi.getPlayerManager().getMyPetPlayer(player).hasMyPet()) {
                final ItemStack leashItem = this.usedItems.get(player.getUniqueId());
                if (leashItem != null) {
                    projectile.setMetadata("MyPetLeashItem", (MetadataValue)new FixedMetadataValue((Plugin)MyPetApi.getPlugin(), (Object)leashItem));
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void on(final EntityDamageByEntityEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        if (WorldGroup.getGroupByWorld(event.getEntity().getWorld()).isDisabled()) {
            return;
        }
        if (!event.getEntity().isDead() && !(event.getEntity() instanceof MyPetBukkitEntity) && MyPetApi.getMyPetInfo().isLeashableEntityType(event.getEntity().getType())) {
            ItemStack leashItem = null;
            ItemStack leashItemArrow = null;
            Player player;
            if (Configuration.Misc.ALLOW_RANGED_LEASHING && event.getDamager() instanceof Projectile) {
                final Projectile projectile = (Projectile)event.getDamager();
                if (!(projectile.getShooter() instanceof Player)) {
                    return;
                }
                player = (Player)projectile.getShooter();
                if (projectile.hasMetadata("MyPetLeashItem")) {
                    final List<MetadataValue> metaList = projectile.getMetadata("MyPetLeashItem");
                    for (final MetadataValue meta : metaList) {
                        if (meta.getOwningPlugin().getName().equals("MyPet")) {
                            leashItem = (ItemStack)meta.value();
                            break;
                        }
                    }
                    if (leashItem == null) {
                        return;
                    }
                    projectile.removeMetadata("MyPetLeashItem", (Plugin)MyPetApi.getPlugin());
                }
                if (projectile.hasMetadata("MyPetLeashItemArrow")) {
                    final List<MetadataValue> metaList = projectile.getMetadata("MyPetLeashItemArrow");
                    for (final MetadataValue meta : metaList) {
                        if (meta.getOwningPlugin().getName().equals("MyPet")) {
                            leashItemArrow = (ItemStack)meta.value();
                            break;
                        }
                    }
                    if (leashItemArrow == null) {
                        return;
                    }
                    projectile.removeMetadata("MyPetLeashItemArrow", (Plugin)MyPetApi.getPlugin());
                }
            }
            else {
                if (!(event.getDamager() instanceof Player)) {
                    return;
                }
                player = (Player)event.getDamager();
                if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.9") >= 0) {
                    leashItem = player.getEquipment().getItemInMainHand();
                }
                else {
                    leashItem = player.getItemInHand();
                }
            }
            if (!MyPetApi.getMyPetManager().hasActiveMyPet(player) && !this.justLeashed.contains(player.getUniqueId())) {
                final LivingEntity leashTarget = (LivingEntity)event.getEntity();
                final MyPetType petType = MyPetType.byEntityTypeName(leashTarget.getType().name());
                final ConfigItem neededLeashItem = MyPetApi.getMyPetInfo().getLeashItem(petType);
                if (!Permissions.has(player, "MyPet.leash." + petType.name())) {
                    return;
                }
                boolean usedArrow = false;
                if (!neededLeashItem.compare(leashItem)) {
                    if (leashItemArrow == null || !neededLeashItem.compare(leashItemArrow)) {
                        return;
                    }
                    usedArrow = true;
                }
                for (final LeashHook hook : MyPetApi.getPluginHookManager().getHooks((Class<? extends LeashHook>)LeashHook.class)) {
                    if (!hook.canLeash(player, (Entity)leashTarget)) {
                        return;
                    }
                }
                boolean willBeLeashed = true;
                for (final Settings flagSettings : MyPetApi.getMyPetInfo().getLeashFlagSettings(petType)) {
                    final String flagName = flagSettings.getName();
                    final LeashFlag flag = MyPetApi.getLeashFlagManager().getLeashFlag(flagName);
                    if (flag == null) {
                        MyPetApi.getLogger().warning("\"" + flagName + "\" is not a valid leash requirement!");
                    }
                    else {
                        MyPetPlayer myPetPlayer = null;
                        if (MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
                            myPetPlayer = MyPetApi.getPlayerManager().getMyPetPlayer(player);
                        }
                        if (!flag.check(player, leashTarget, event.getDamage(), flagSettings)) {
                            willBeLeashed = false;
                            if (myPetPlayer == null || !myPetPlayer.isCaptureHelperActive()) {
                                continue;
                            }
                            final String message = flag.getMissingMessage(player, leashTarget, event.getDamage(), flagSettings);
                            if (message == null) {
                                continue;
                            }
                            myPetPlayer.sendMessage(LeashFlag.getMessagePrefix(false) + message, 10000);
                        }
                        else {
                            if (myPetPlayer == null || !myPetPlayer.isCaptureHelperActive()) {
                                continue;
                            }
                            final String message = flag.getMissingMessage(player, leashTarget, event.getDamage(), flagSettings);
                            if (message == null) {
                                continue;
                            }
                            myPetPlayer.sendMessage(LeashFlag.getMessagePrefix(true) + message, 10000);
                        }
                    }
                }
                if (willBeLeashed) {
                    event.setCancelled(true);
                    MyPetPlayer owner;
                    if (MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
                        owner = MyPetApi.getPlayerManager().getMyPetPlayer(player);
                    }
                    else {
                        owner = MyPetApi.getPlayerManager().registerMyPetPlayer(player);
                    }
                    final InactiveMyPet inactiveMyPet = new InactiveMyPet(owner);
                    inactiveMyPet.setPetType(petType);
                    inactiveMyPet.setPetName(Translation.getString("Name." + petType.name(), inactiveMyPet.getOwner()));
                    final WorldGroup worldGroup = WorldGroup.getGroupByWorld(player.getWorld().getName());
                    inactiveMyPet.setWorldGroup(worldGroup.getName());
                    inactiveMyPet.getOwner().setMyPetForWorldGroup(worldGroup, inactiveMyPet.getUUID());
                    final Optional<EntityConverterService> converter = MyPetApi.getServiceManager().getService((Class<? extends EntityConverterService>)EntityConverterService.class);
                    converter.ifPresent(service -> inactiveMyPet.setInfo(service.convertEntity(leashTarget)));
                    boolean remove = true;
                    for (final LeashEntityHook hook2 : MyPetApi.getPluginHookManager().getHooks((Class<? extends LeashEntityHook>)LeashEntityHook.class)) {
                        if (!hook2.prepare(leashTarget)) {
                            remove = false;
                        }
                    }
                    if (remove) {
                        leashTarget.remove();
                    }
                    if (!usedArrow && Configuration.Misc.CONSUME_LEASH_ITEM && player.getGameMode() != GameMode.CREATIVE && leashItem != null) {
                        if (leashItem.getAmount() > 1) {
                            leashItem.setAmount(leashItem.getAmount() - 1);
                        }
                        else if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.9") >= 0) {
                            player.getEquipment().setItemInMainHand((ItemStack)null);
                        }
                        else {
                            player.setItemInHand((ItemStack)null);
                        }
                    }
                    final MyPetCreateEvent createEvent = new MyPetCreateEvent(inactiveMyPet, MyPetCreateEvent.Source.Leash);
                    Bukkit.getServer().getPluginManager().callEvent((Event)createEvent);
                    final MyPetSaveEvent saveEvent = new MyPetSaveEvent(inactiveMyPet);
                    Bukkit.getServer().getPluginManager().callEvent((Event)saveEvent);
                    this.justLeashed.add(player.getUniqueId());
                    MyPetApi.getPlugin().getRepository().addMyPet(inactiveMyPet, new RepositoryCallback<Boolean>() {
                        @Override
                        public void callback(final Boolean value) {
                            owner.sendMessage(Translation.getString("Message.Leash.Add", owner));
                            final Optional<MyPet> myPet = MyPetApi.getMyPetManager().activateMyPet(inactiveMyPet);
                            myPet.ifPresent(MyPet::createEntity);
                            if (owner.isCaptureHelperActive()) {
                                owner.setCaptureHelperActive(false);
                                owner.sendMessage(Util.formatText(Translation.getString("Message.Command.CaptureHelper.Mode", owner), Translation.getString("Name.Disabled", owner)));
                            }
                            EntityListener.this.justLeashed.remove(player.getUniqueId());
                        }
                    });
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMonitor(final EntityDamageByEntityEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        final Entity target = event.getEntity();
        if (WorldGroup.getGroupByWorld(target.getWorld()).isDisabled()) {
            return;
        }
        if (target instanceof LivingEntity) {
            Entity source = event.getDamager();
            if (Configuration.LevelSystem.Experience.DAMAGE_WEIGHTED_EXPERIENCE_DISTRIBUTION && !(target instanceof Player) && !(target instanceof MyPetBukkitEntity)) {
                LivingEntity livingSource = null;
                if (source instanceof Projectile) {
                    final Projectile projectile = (Projectile)source;
                    if (projectile.getShooter() instanceof LivingEntity) {
                        livingSource = (LivingEntity)projectile.getShooter();
                    }
                }
                else if (source instanceof LivingEntity) {
                    livingSource = (LivingEntity)source;
                }
                if (livingSource != null) {
                    MyPetExperience.addDamageToEntity(livingSource, (LivingEntity)target, event.getDamage());
                }
            }
            if (source instanceof Projectile) {
                final ProjectileSource projectileSource = ((Projectile)source).getShooter();
                if (projectileSource instanceof Entity) {
                    source = (Entity)projectileSource;
                }
            }
            if (source instanceof Player) {
                final Player player = (Player)source;
                if (event.getDamage() == 0.0) {
                    return;
                }
                if (target instanceof MyPetBukkitEntity && MyPetApi.getMyPetInfo().getLeashItem(((MyPetBukkitEntity)target).getPetType()).compare(player.getItemInHand())) {
                    return;
                }
                if (source != target) {
                    if (target instanceof Tameable && source.equals((Object)((Tameable)target).getOwner())) {
                        return;
                    }
                    if (MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
                        final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(player);
                        if (myPet.getStatus() == MyPet.PetState.Here) {
                            myPet.getEntity().ifPresent(entity -> {
                                if (target != entity && (myPet.getDamage() > 0.0 || myPet.getRangedDamage() > 0.0)) {
                                    entity.setTarget((LivingEntity)target, TargetPriority.OwnerHurts);
                                }
                            });
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onEntityDamageByEntityResult(final EntityDamageByEntityEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        final Entity damagedEntity = event.getEntity();
        if (damagedEntity instanceof MyPetBukkitEntity && ((MyPetBukkitEntity)damagedEntity).getPetType() == MyPetType.Enderman) {
            ((MyEnderman)((MyPetBukkitEntity)damagedEntity).getMyPet()).setScreaming(true);
            ((MyEnderman)((MyPetBukkitEntity)damagedEntity).getMyPet()).setScreaming(false);
        }
    }
    
    @EventHandler
    public void on(final EntityDeathEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        final LivingEntity deadEntity = event.getEntity();
        if (deadEntity instanceof MyPetBukkitEntity) {
            return;
        }
        if (WorldGroup.getGroupByWorld(deadEntity.getWorld()).isDisabled()) {
            return;
        }
        if (Configuration.LevelSystem.Experience.DISABLED_WORLDS.contains(deadEntity.getWorld().getName())) {
            return;
        }
        if (Configuration.LevelSystem.Experience.PREVENT_FROM_SPAWN_REASON.size() > 0 && event.getEntity().hasMetadata("SpawnReason")) {
            for (final MetadataValue value : event.getEntity().getMetadata("SpawnReason")) {
                if (value.getOwningPlugin().getName().equals("MyPet")) {
                    if (Configuration.LevelSystem.Experience.PREVENT_FROM_SPAWN_REASON.contains(value.asString())) {
                        return;
                    }
                    break;
                }
            }
            event.getEntity().removeMetadata("SpawnReason", (Plugin)MyPetApi.getPlugin());
        }
        if (Configuration.LevelSystem.Experience.DAMAGE_WEIGHTED_EXPERIENCE_DISTRIBUTION) {
            final Map<UUID, Double> damagePercentMap = MyPetExperience.getDamageToEntityPercent(deadEntity);
            for (final UUID entityUUID : damagePercentMap.keySet()) {
                final Entity entity = MyPetApi.getPlatformHelper().getEntityByUUID(entityUUID);
                if (entity instanceof MyPetBukkitEntity) {
                    final MyPet myPet = ((MyPetBukkitEntity)entity).getMyPet();
                    if (Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE && myPet.getSkilltree() == null && !myPet.autoAssignSkilltree()) {
                        continue;
                    }
                    if (myPet.getSkilltree() != null && myPet.getSkilltree().getMaxLevel() > 1 && myPet.getExperience().getLevel() >= myPet.getSkilltree().getMaxLevel()) {
                        continue;
                    }
                    final double randomExp = MonsterExperience.getMonsterExperience((Entity)deadEntity).getRandomExp();
                    myPet.getExperience().addExp(damagePercentMap.get(entity.getUniqueId()) * randomExp, true);
                }
                else if (entity instanceof Player) {
                    final Player owner = (Player)entity;
                    if (!MyPetApi.getMyPetManager().hasActiveMyPet(owner)) {
                        continue;
                    }
                    final MyPet myPet2 = MyPetApi.getMyPetManager().getMyPet(owner);
                    if (Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE && myPet2.getSkilltree() == null && !myPet2.autoAssignSkilltree()) {
                        continue;
                    }
                    if ((!myPet2.isPassiv() && !Configuration.LevelSystem.Experience.ALWAYS_GRANT_PASSIVE_XP) || myPet2.getStatus() != MyPet.PetState.Here || (myPet2.getSkilltree() != null && myPet2.getSkilltree().getMaxLevel() > 1 && myPet2.getExperience().getLevel() >= myPet2.getSkilltree().getMaxLevel())) {
                        continue;
                    }
                    final int percentage = (int)(Configuration.LevelSystem.Experience.PASSIVE_PERCENT_PER_MONSTER * damagePercentMap.get(entity.getUniqueId()));
                    myPet2.getExperience().addExp((Entity)deadEntity, percentage, true);
                }
                else {
                    if (!(entity instanceof Tameable)) {
                        continue;
                    }
                    final Tameable tameable = (Tameable)entity;
                    if (!tameable.isTamed() || tameable.getOwner() == null || !(tameable.getOwner() instanceof Player)) {
                        continue;
                    }
                    final Player owner2 = (Player)tameable.getOwner();
                    if (!MyPetApi.getMyPetManager().hasActiveMyPet(owner2)) {
                        continue;
                    }
                    final MyPet myPet3 = MyPetApi.getMyPetManager().getMyPet(owner2);
                    if (Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE && myPet3.getSkilltree() == null) {
                        continue;
                    }
                    if ((!myPet3.isPassiv() && !Configuration.LevelSystem.Experience.ALWAYS_GRANT_PASSIVE_XP) || myPet3.getStatus() != MyPet.PetState.Here || (myPet3.getSkilltree() != null && myPet3.getSkilltree().getMaxLevel() > 1 && myPet3.getExperience().getLevel() >= myPet3.getSkilltree().getMaxLevel())) {
                        continue;
                    }
                    final int percentage2 = (int)(Configuration.LevelSystem.Experience.PASSIVE_PERCENT_PER_MONSTER * damagePercentMap.get(entity.getUniqueId()));
                    myPet3.getExperience().addExp((Entity)deadEntity, percentage2, true);
                }
            }
            deadEntity.removeMetadata("MyPetDamageCount", (Plugin)MyPetApi.getPlugin());
        }
        else if (deadEntity.getLastDamageCause() instanceof EntityDamageByEntityEvent) {
            final EntityDamageByEntityEvent edbee = (EntityDamageByEntityEvent)deadEntity.getLastDamageCause();
            Entity damager = edbee.getDamager();
            if (damager instanceof Projectile && ((Projectile)damager).getShooter() instanceof Entity) {
                damager = (Entity)((Projectile)damager).getShooter();
            }
            if (damager instanceof MyPetBukkitEntity) {
                final MyPet myPet4 = ((MyPetBukkitEntity)damager).getMyPet();
                if (myPet4.getSkilltree() == null && Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE && !myPet4.autoAssignSkilltree()) {
                    return;
                }
                myPet4.getExperience().addExp(edbee.getEntity(), true);
            }
            else if (damager instanceof Player) {
                final Player owner3 = (Player)damager;
                if (MyPetApi.getMyPetManager().hasActiveMyPet(owner3)) {
                    final MyPet myPet5 = MyPetApi.getMyPetManager().getMyPet(owner3);
                    if (Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE && myPet5.getSkilltree() == null && !myPet5.autoAssignSkilltree()) {
                        return;
                    }
                    if ((myPet5.isPassiv() || Configuration.LevelSystem.Experience.ALWAYS_GRANT_PASSIVE_XP) && myPet5.getStatus() == MyPet.PetState.Here && (myPet5.getSkilltree() == null || myPet5.getSkilltree().getMaxLevel() <= 1 || myPet5.getExperience().getLevel() < myPet5.getSkilltree().getMaxLevel())) {
                        myPet5.getExperience().addExp((Entity)deadEntity, Configuration.LevelSystem.Experience.PASSIVE_PERCENT_PER_MONSTER, true);
                    }
                }
            }
            else if (damager instanceof Tameable) {
                final Tameable tameable2 = (Tameable)damager;
                if (tameable2.isTamed() && tameable2.getOwner() != null && tameable2.getOwner() instanceof Player) {
                    final Player owner4 = (Player)tameable2.getOwner();
                    if (MyPetApi.getMyPetManager().hasActiveMyPet(owner4)) {
                        final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(owner4);
                        if (Configuration.Skilltree.PREVENT_LEVELLING_WITHOUT_SKILLTREE && myPet.getSkilltree() == null) {
                            return;
                        }
                        if ((myPet.isPassiv() || Configuration.LevelSystem.Experience.ALWAYS_GRANT_PASSIVE_XP) && myPet.getStatus() == MyPet.PetState.Here && (myPet.getSkilltree() == null || myPet.getSkilltree().getMaxLevel() <= 1 || myPet.getExperience().getLevel() < myPet.getSkilltree().getMaxLevel())) {
                            myPet.getExperience().addExp((Entity)deadEntity, Configuration.LevelSystem.Experience.PASSIVE_PERCENT_PER_MONSTER, true);
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void on(final EntityTargetEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        if (WorldGroup.getGroupByWorld(event.getEntity().getWorld()).isDisabled()) {
            return;
        }
        if (event.getEntity() instanceof MyPetBukkitEntity) {
            final MyPet myPet = ((MyPetBukkitEntity)event.getEntity()).getMyPet();
            if (myPet.getSkills().isActive(Behavior.class)) {
                final Behavior behaviorSkill = myPet.getSkills().get(Behavior.class);
                if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Friendly) {
                    event.setCancelled(true);
                }
                else if (event.getTarget() instanceof Player && event.getTarget().getName().equals(myPet.getOwner().getName())) {
                    event.setCancelled(true);
                }
                else if (behaviorSkill.getBehavior() == Behavior.BehaviorMode.Raid) {
                    if (event.getTarget() instanceof Player) {
                        event.setCancelled(true);
                    }
                    else if (event.getTarget() instanceof Tameable && ((Tameable)event.getTarget()).isTamed()) {
                        event.setCancelled(true);
                    }
                    else if (event.getTarget() instanceof MyPetBukkitEntity) {
                        event.setCancelled(true);
                    }
                }
            }
        }
        else if (event.getEntity() instanceof Tameable) {
            if (event.getTarget() instanceof MyPetBukkitEntity) {
                final Tameable tameable = (Tameable)event.getEntity();
                final MyPet myPet2 = ((MyPetBukkitEntity)event.getTarget()).getMyPet();
                if (myPet2.getOwner().equals(tameable.getOwner())) {
                    event.setCancelled(true);
                }
            }
        }
        else if (event.getEntity() instanceof IronGolem && event.getTarget() instanceof MyPetBukkitEntity && event.getReason() == EntityTargetEvent.TargetReason.RANDOM_TARGET) {
            event.setCancelled(true);
        }
    }
}
