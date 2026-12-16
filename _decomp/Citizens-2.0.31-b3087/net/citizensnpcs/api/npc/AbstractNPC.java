// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

import net.citizensnpcs.api.event.NPCTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.event.NPCRenameEvent;
import net.citizensnpcs.api.event.NPCRemoveTraitEvent;
import net.citizensnpcs.api.persistence.PersistenceLoader;
import java.util.Set;
import java.util.Collection;
import com.google.common.collect.Iterables;
import com.google.common.base.Splitter;
import com.google.common.collect.Sets;
import net.citizensnpcs.api.util.ItemStorage;
import net.citizensnpcs.api.trait.trait.PlayerFilter;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import net.citizensnpcs.api.util.Placeholders;
import net.citizensnpcs.api.util.SpigotUtil;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.event.NPCRemoveByCommandSenderEvent;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.event.NPCRemoveEvent;
import net.citizensnpcs.api.event.DespawnReason;
import java.util.Iterator;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.event.NPCCloneEvent;
import net.citizensnpcs.api.util.MemoryDataKey;
import net.citizensnpcs.api.trait.trait.MobType;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCAddTraitEvent;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.google.common.collect.Maps;
import net.citizensnpcs.api.ai.speech.SimpleSpeechController;
import com.google.common.collect.Lists;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.Material;
import net.citizensnpcs.api.ai.SimpleGoalController;
import java.util.UUID;
import net.citizensnpcs.api.trait.Trait;
import java.util.Map;
import net.citizensnpcs.api.ai.speech.SpeechController;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import java.util.function.Supplier;
import net.citizensnpcs.api.ai.GoalController;

public abstract class AbstractNPC implements NPC
{
    protected Object coloredNameComponentCache;
    protected String coloredNameStringCache;
    private final GoalController goalController;
    private final int id;
    private Supplier<ItemStack> itemProvider;
    private final MetadataStore metadata;
    private String name;
    private final NPCRegistry registry;
    private final List<String> removedTraits;
    private final List<Runnable> runnables;
    private final SpeechController speechController;
    protected final Map<Class<? extends Trait>, Trait> traits;
    private final UUID uuid;
    
    protected AbstractNPC(final UUID uuid, final int id, final String name, final NPCRegistry registry) {
        this.goalController = new SimpleGoalController();
        this.itemProvider = (() -> {
            Material id2 = Material.STONE;
            final int data = this.data().get(Metadata.ITEM_DATA, (Integer)this.data().get("falling-block-data", (T)0));
            if (this.data().has(Metadata.ITEM_ID)) {
                id2 = Material.getMaterial((String)this.data().get(Metadata.ITEM_ID), false);
            }
            if (id2 == Material.AIR) {
                id2 = Material.STONE;
                Messaging.severe(this.getId(), "invalid Material: converted to stone");
            }
            return new ItemStack(id2, (int)this.data().get(Metadata.ITEM_AMOUNT, 1), (short)data);
        });
        this.metadata = new SimpleMetadataStore() {
            @Override
            public void remove(final String key) {
                super.remove(key);
                if (AbstractNPC.this.getEntity() != null) {
                    AbstractNPC.this.getEntity().removeMetadata(key, CitizensAPI.getPlugin());
                }
            }
            
            @Override
            public void set(final String key, final Object data) {
                super.set(key, data);
                if (AbstractNPC.this.getEntity() != null) {
                    AbstractNPC.this.getEntity().setMetadata(key, (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), data));
                }
            }
            
            @Override
            public void setPersistent(final String key, final Object data) {
                super.setPersistent(key, data);
                if (AbstractNPC.this.getEntity() != null) {
                    AbstractNPC.this.getEntity().setMetadata(key, (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), data));
                }
            }
        };
        this.removedTraits = Lists.newArrayList();
        this.runnables = Lists.newArrayList();
        this.speechController = new SimpleSpeechController(this);
        this.traits = Maps.newHashMap();
        this.uuid = uuid;
        this.id = id;
        this.registry = registry;
        this.setNameInternal(name);
        CitizensAPI.getTraitFactory().addDefaultTraits(this);
    }
    
    @Override
    public void addRunnable(final Runnable runnable) {
        this.runnables.add(runnable);
    }
    
    @Override
    public void addTrait(final Class<? extends Trait> clazz) {
        this.addTrait(this.getTraitFor(clazz));
    }
    
    @Override
    public void addTrait(final Trait trait) {
        if (trait == null) {
            Messaging.severe("Cannot register a null trait. Was it registered properly?");
            return;
        }
        if (trait.getNPC() == null) {
            trait.linkToNPC(this);
        }
        final Class<? extends Trait> clazz = trait.getClass();
        final Trait replaced = this.traits.get(clazz);
        Bukkit.getPluginManager().registerEvents((Listener)trait, CitizensAPI.getPlugin());
        this.traits.put(clazz, trait);
        if (this.isSpawned()) {
            trait.onSpawn();
        }
        if (trait.isRunImplemented()) {
            if (replaced != null) {
                this.runnables.remove(replaced);
            }
            this.runnables.add(trait);
        }
        Bukkit.getPluginManager().callEvent((Event)new NPCAddTraitEvent(this, trait));
    }
    
    @Override
    public NPC clone() {
        return this.copy();
    }
    
    @Override
    public NPC copy() {
        final NPC copy = this.registry.createNPC(this.getOrAddTrait(MobType.class).getType(), this.getRawName());
        final DataKey key = new MemoryDataKey();
        this.save(key);
        copy.load(key);
        for (final Trait trait : copy.getTraits()) {
            trait.onCopy();
        }
        Bukkit.getPluginManager().callEvent((Event)new NPCCloneEvent(this, copy));
        return copy;
    }
    
    @Override
    public MetadataStore data() {
        return this.metadata;
    }
    
    @Override
    public boolean despawn() {
        return this.despawn(DespawnReason.PLUGIN);
    }
    
    @Override
    public void destroy() {
        Bukkit.getPluginManager().callEvent((Event)new NPCRemoveEvent(this));
        this.runnables.clear();
        for (final Trait trait : this.traits.values()) {
            HandlerList.unregisterAll((Listener)trait);
            trait.onRemove();
        }
        this.traits.clear();
        this.goalController.clear();
        this.registry.deregister(this);
    }
    
    @Override
    public void destroy(final CommandSender source) {
        Bukkit.getPluginManager().callEvent((Event)new NPCRemoveByCommandSenderEvent(this, source));
        this.destroy();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final AbstractNPC other = (AbstractNPC)obj;
        if (this.uuid == null) {
            if (other.uuid != null) {
                return false;
            }
        }
        else if (!this.uuid.equals(other.uuid)) {
            return false;
        }
        return true;
    }
    
    @Override
    public GoalController getDefaultGoalController() {
        return this.goalController;
    }
    
    @Override
    public SpeechController getDefaultSpeechController() {
        return this.speechController;
    }
    
    protected EntityType getEntityType() {
        return this.isSpawned() ? this.getEntity().getType() : this.getOrAddTrait(MobType.class).getType();
    }
    
    @Override
    public String getFullName() {
        final int nameLength = SpigotUtil.getMaxNameLength(this.getEntityType());
        String replaced = Placeholders.replaceName((this.coloredNameStringCache != null) ? this.coloredNameStringCache : Messaging.parseComponents(this.name), null, this);
        if (replaced.length() > nameLength) {
            Messaging.severe("ID", this.id, "created with name length greater than " + nameLength + ", truncating", replaced, "to", replaced.substring(0, nameLength));
            replaced = replaced.substring(0, nameLength);
        }
        return replaced;
    }
    
    @Override
    public int getId() {
        return this.id;
    }
    
    @Override
    public Supplier<ItemStack> getItemProvider() {
        return this.itemProvider;
    }
    
    @Override
    public String getName() {
        return ChatColor.stripColor(this.coloredNameStringCache);
    }
    
    @Override
    public <T extends Trait> T getOrAddTrait(final Class<T> clazz) {
        Trait trait = this.traits.get(clazz);
        if (trait == null) {
            trait = this.getTraitFor(clazz);
            this.addTrait(trait);
        }
        return clazz.cast(trait);
    }
    
    @Override
    public NPCRegistry getOwningRegistry() {
        return this.registry;
    }
    
    @Override
    public String getRawName() {
        return this.name;
    }
    
    @Deprecated
    @Override
    public <T extends Trait> T getTrait(final Class<T> clazz) {
        return (T)this.getOrAddTrait((Class<Trait>)clazz);
    }
    
    protected Trait getTraitFor(final Class<? extends Trait> clazz) {
        return CitizensAPI.getTraitFactory().getTrait(clazz);
    }
    
    @Override
    public <T extends Trait> T getTraitNullable(final Class<T> clazz) {
        return clazz.cast(this.traits.get(clazz));
    }
    
    @Override
    public Iterable<Trait> getTraits() {
        return this.traits.values();
    }
    
    @Override
    public UUID getUniqueId() {
        return this.uuid;
    }
    
    @Override
    public int hashCode() {
        return 31 + this.uuid.hashCode();
    }
    
    @Override
    public boolean hasTrait(final Class<? extends Trait> trait) {
        return this.traits.containsKey(trait);
    }
    
    @Override
    public boolean isFlyable() {
        return this.data().get(Metadata.FLYABLE, false);
    }
    
    @Override
    public boolean isHiddenFrom(final Player player) {
        final PlayerFilter filter = this.getTraitNullable(PlayerFilter.class);
        return filter != null && filter.isHidden(player);
    }
    
    @Override
    public boolean isProtected() {
        return this.data().get(Metadata.DEFAULT_PROTECTED, true);
    }
    
    @Override
    public boolean isPushableByFluids() {
        return this.data().get(Metadata.FLUID_PUSHABLE, this.isProtected());
    }
    
    @Override
    public void load(final DataKey root) {
        this.setNameInternal(root.getString("name"));
        if (root.keyExists("itemprovider")) {
            final ItemStack item = ItemStorage.loadItemStack(root.getRelative("itemprovider"));
            this.itemProvider = (() -> item);
        }
        this.metadata.loadFrom(root.getRelative("metadata"));
        final String traitNames = root.getString("traitnames");
        final Set<DataKey> keys = Sets.newHashSet((Iterable)root.getRelative("traits").getSubKeys());
        Iterables.addAll((Collection)keys, Iterables.transform(Splitter.on(',').split((CharSequence)traitNames), input -> root.getRelative("traits." + input)));
        final DataKey locationKey = root.getRelative("traits.location");
        if (locationKey.keyExists()) {
            this.loadTraitFromKey(locationKey);
            keys.remove(locationKey);
        }
        for (final DataKey key : keys) {
            if (key.name().equals("speech")) {
                continue;
            }
            this.loadTraitFromKey(key);
        }
    }
    
    private void loadTraitFromKey(final DataKey traitKey) {
        if (traitKey.name().equals("smoothrotationtrait")) {
            traitKey.removeKey("");
            return;
        }
        final Class<? extends Trait> clazz = CitizensAPI.getTraitFactory().getTraitClass(traitKey.name());
        Trait trait;
        if (this.hasTrait(clazz)) {
            trait = this.getTraitNullable(clazz);
        }
        else {
            trait = CitizensAPI.getTraitFactory().getTrait(clazz);
            if (trait == null) {
                Messaging.severeTr("citizens.notifications.trait-load-failed", traitKey.name(), this.getId());
                return;
            }
            this.addTrait(trait);
        }
        try {
            PersistenceLoader.load(trait, traitKey);
            trait.load(traitKey);
        }
        catch (final Throwable ex) {
            if (Messaging.isDebugging()) {
                ex.printStackTrace();
            }
            Messaging.logTr("citizens.notifications.trait-load-failed", traitKey.name(), this.getId());
        }
    }
    
    @Override
    public void removeTrait(final Class<? extends Trait> traitClass) {
        final Trait trait = this.traits.remove(traitClass);
        if (trait != null) {
            Bukkit.getPluginManager().callEvent((Event)new NPCRemoveTraitEvent(this, trait));
            this.removedTraits.add(trait.getName());
            if (trait.isRunImplemented()) {
                this.runnables.remove(trait);
            }
            HandlerList.unregisterAll((Listener)trait);
            trait.onRemove();
        }
    }
    
    @Override
    public boolean requiresNameHologram() {
        return this.getEntityType() != EntityType.ARMOR_STAND && !this.getEntityType().name().equals("TEXT_DISPLAY") && ((this.name.length() > 16 && this.getEntityType() == EntityType.PLAYER) || this.data().get(Metadata.ALWAYS_USE_NAME_HOLOGRAM, false) || (this.coloredNameStringCache != null && this.coloredNameStringCache.contains("§x")) || !Placeholders.replaceName(this.name, null, this).equals(this.name));
    }
    
    @Override
    public void save(final DataKey root) {
        if (!this.metadata.get(Metadata.SHOULD_SAVE, true)) {
            return;
        }
        this.metadata.saveTo(root.getRelative("metadata"));
        root.setString("name", this.name);
        root.setString("uuid", this.uuid.toString());
        if (this.data().has(Metadata.ITEM_ID)) {
            final ItemStack stack = this.itemProvider.get();
            ItemStorage.saveItem(root.getRelative("itemprovider"), stack);
        }
        else {
            root.removeKey("itemprovider");
        }
        final StringBuilder traitNames = new StringBuilder();
        for (final Trait trait : this.traits.values()) {
            final DataKey traitKey = root.getRelative("traits." + trait.getName());
            trait.save(traitKey);
            try {
                PersistenceLoader.save(trait, traitKey);
            }
            catch (final Throwable t) {
                Messaging.log("PersistenceLoader failed for", trait);
                t.printStackTrace();
                continue;
            }
            this.removedTraits.remove(trait.getName());
            traitNames.append(trait.getName() + ",");
        }
        if (traitNames.length() > 0) {
            root.setString("traitnames", traitNames.substring());
        }
        else {
            root.setString("traitnames", "");
        }
        for (final String name : this.removedTraits) {
            root.removeKey("traits." + name);
        }
        this.removedTraits.clear();
    }
    
    @Override
    public void setAlwaysUseNameHologram(final boolean use) {
        this.data().setPersistent(Metadata.ALWAYS_USE_NAME_HOLOGRAM, use);
    }
    
    @Override
    public void setFlyable(final boolean flyable) {
        this.data().setPersistent(Metadata.FLYABLE, flyable);
    }
    
    @Override
    public void setItemProvider(final Supplier<ItemStack> provider) {
        this.itemProvider = provider;
        final ItemStack stack = provider.get();
        if (stack != null) {
            this.data().set(Metadata.ITEM_ID, stack.getType().name());
            this.data().set(Metadata.ITEM_DATA, stack.getData().getData());
            this.data().set(Metadata.ITEM_AMOUNT, stack.getAmount());
        }
    }
    
    @Override
    public void setName(final String name) {
        if (name.equals(this.name)) {
            return;
        }
        final NPCRenameEvent event = new NPCRenameEvent(this, this.name, name);
        Bukkit.getPluginManager().callEvent((Event)event);
        this.setNameInternal(event.getNewName());
        if (!this.isSpawned()) {
            return;
        }
        final Entity bukkitEntity = this.getEntity();
        this.updateCustomName();
        if (bukkitEntity.getType() == EntityType.PLAYER && !this.requiresNameHologram()) {
            final Location old = bukkitEntity.getLocation();
            this.despawn(DespawnReason.PENDING_RESPAWN);
            this.spawn(old);
        }
    }
    
    private void setNameInternal(final String name) {
        this.name = name;
        this.coloredNameComponentCache = Messaging.minecraftComponentFromRawMessage(this.name);
        this.coloredNameStringCache = Messaging.parseComponents(this.name);
    }
    
    @Override
    public void setProtected(final boolean isProtected) {
        this.data().setPersistent(Metadata.DEFAULT_PROTECTED, isProtected);
    }
    
    @Override
    public void setUseMinecraftAI(final boolean use) {
        this.data().setPersistent(Metadata.USE_MINECRAFT_AI, use);
    }
    
    private void teleport(final Entity entity, final Location location, int delay, final PlayerTeleportEvent.TeleportCause cause) {
        final Entity passenger = entity.getPassenger();
        entity.eject();
        if (!location.getWorld().equals(entity.getWorld())) {
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> entity.teleport(location, cause), (long)(delay++));
        }
        else {
            entity.teleport(location, cause);
        }
        if (passenger == null) {
            return;
        }
        this.teleport(passenger, location, delay++, cause);
        final Runnable task = () -> entity.setPassenger(passenger);
        if (!location.getWorld().equals(entity.getWorld())) {
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), task, (long)delay);
        }
        else {
            task.run();
        }
    }
    
    @Override
    public void teleport(final Location location, final PlayerTeleportEvent.TeleportCause cause) {
        if (!this.isSpawned()) {
            return;
        }
        final NPCTeleportEvent event = new NPCTeleportEvent(this, location);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        Entity entity;
        for (entity = this.getEntity(); entity.getVehicle() != null; entity = entity.getVehicle()) {}
        location.getBlock().getChunk();
        this.teleport(entity, location, 5, cause);
    }
    
    protected void unloadEvents() {
        this.runnables.clear();
        for (final Trait trait : this.traits.values()) {
            HandlerList.unregisterAll((Listener)trait);
        }
        this.traits.clear();
        this.goalController.clear();
    }
    
    public void update() {
        for (int i = 0; i < this.runnables.size(); ++i) {
            this.runnables.get(i).run();
        }
        if (this.isSpawned()) {
            this.goalController.run();
        }
    }
    
    @Override
    public void updateCustomName() {
        this.getEntity().setCustomName(this.getFullName());
    }
    
    @Override
    public boolean useMinecraftAI() {
        return this.data().get(Metadata.USE_MINECRAFT_AI, false);
    }
}
