// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.storage;

import com.viaversion.viaversion.protocols.v1_8to1_9.provider.EntityIdProvider;
import com.viaversion.viaversion.api.legacy.bossbar.BossStyle;
import com.viaversion.viaversion.api.legacy.bossbar.BossColor;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_9;
import java.util.Collection;
import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import java.util.List;
import java.util.Iterator;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.BossBarProvider;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.item.DataItem;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntOpenHashMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_9;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.GameMode;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import java.util.Set;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;
import com.viaversion.viaversion.api.legacy.bossbar.BossBar;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;
import java.util.UUID;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;

public class EntityTracker1_9 extends EntityTrackerBase
{
    public static final String WITHER_TRANSLATABLE = "{\"translate\":\"entity.WitherBoss.name\"}";
    public static final String DRAGON_TRANSLATABLE = "{\"translate\":\"entity.EnderDragon.name\"}";
    private final Int2ObjectMap<UUID> uuidMap;
    private final Int2IntMap vehicleMap;
    private final Int2ObjectMap<BossBar> bossBarMap;
    private final IntSet validBlocking;
    private final IntSet knownHolograms;
    private final Set<BlockPosition> blockInteractions;
    private boolean blocking;
    private boolean autoTeam;
    private BlockPosition currentlyDigging;
    private boolean teamExists;
    private GameMode gameMode;
    private String currentTeam;
    private int heldItemSlot;
    private Item itemInSecondHand;
    
    public EntityTracker1_9(final UserConnection user) {
        super(user, EntityTypes1_9.EntityType.PLAYER);
        this.uuidMap = new Int2ObjectOpenHashMap<UUID>();
        this.vehicleMap = new Int2IntOpenHashMap();
        this.bossBarMap = new Int2ObjectOpenHashMap<BossBar>();
        this.validBlocking = new IntOpenHashSet();
        this.knownHolograms = new IntOpenHashSet();
        this.blockInteractions = Collections.newSetFromMap((Map<BlockPosition, Boolean>)CacheBuilder.newBuilder().maximumSize(1000L).expireAfterAccess(250L, TimeUnit.MILLISECONDS).build().asMap());
    }
    
    public UUID getEntityUUID(final int id) {
        return this.uuidMap.computeIfAbsent(id, k -> UUID.randomUUID());
    }
    
    public void setSecondHand(final Item item) {
        this.setSecondHand(this.clientEntityId(), item);
    }
    
    public void setSecondHand(final int entityID, final Item item) {
        final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_9.SET_EQUIPPED_ITEM, null, this.user());
        wrapper.write(Types.VAR_INT, entityID);
        wrapper.write(Types.VAR_INT, 1);
        wrapper.write(Types.ITEM1_8, this.itemInSecondHand = item);
        wrapper.scheduleSend(Protocol1_8To1_9.class);
    }
    
    public Item getItemInSecondHand() {
        return this.itemInSecondHand;
    }
    
    public void syncShieldWithSword() {
        if (this.user().getProtocolInfo().protocolVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_4)) {
            return;
        }
        final boolean swordInHand = this.hasSwordInHand();
        if (!swordInHand || this.itemInSecondHand == null) {
            this.setSecondHand(swordInHand ? new DataItem(442, (byte)1, (short)0, null) : null);
        }
    }
    
    public boolean hasSwordInHand() {
        final InventoryTracker inventoryTracker = this.user().get(InventoryTracker.class);
        final int inventorySlot = this.heldItemSlot + 36;
        final int itemIdentifier = inventoryTracker.getItemId((short)0, (short)inventorySlot);
        return Protocol1_8To1_9.isSword(itemIdentifier);
    }
    
    @Override
    public void removeEntity(final int entityId) {
        super.removeEntity(entityId);
        this.vehicleMap.remove(entityId);
        this.uuidMap.remove(entityId);
        this.validBlocking.remove(entityId);
        this.knownHolograms.remove(entityId);
        final BossBar bar = this.bossBarMap.remove(entityId);
        if (bar != null) {
            bar.hide();
            Via.getManager().getProviders().get(BossBarProvider.class).handleRemove(this.user(), bar.getId());
        }
    }
    
    public boolean interactedBlockRecently(final int x, final int y, final int z) {
        for (final BlockPosition position : this.blockInteractions) {
            if (Math.abs(position.x() - x) <= 1 && Math.abs(position.y() - y) <= 1 && Math.abs(position.z() - z) <= 1) {
                return true;
            }
        }
        return false;
    }
    
    public void addBlockInteraction(final BlockPosition p) {
        this.blockInteractions.add(p);
    }
    
    public void handleEntityData(final int entityId, final List<EntityData> entityDataList) {
        final EntityType type = this.entityType(entityId);
        if (type == null) {
            return;
        }
        for (final EntityData entityData : new ArrayList(entityDataList)) {
            if (type == EntityTypes1_9.EntityType.SKELETON && this.getDataByIndex(entityDataList, 12) == null) {
                entityDataList.add(new EntityData(12, EntityDataTypes1_9.BOOLEAN, true));
            }
            if (type == EntityTypes1_9.EntityType.HORSE && entityData.id() == 16) {
                final int value = entityData.value();
                if (value < 0 || value > 3) {
                    entityData.setValue(0);
                }
            }
            if (type == EntityTypes1_9.EntityType.PLAYER) {
                if (entityData.id() == 0) {
                    final byte data = (byte)entityData.getValue();
                    if (entityId != this.getProvidedEntityId() && Via.getConfig().isShieldBlocking() && this.user().getProtocolInfo().protocolVersion().olderThan(ProtocolVersion.v1_21_4)) {
                        if ((data & 0x10) == 0x10) {
                            if (this.validBlocking.contains(entityId)) {
                                final Item shield = new DataItem(442, (byte)1, (short)0, null);
                                this.setSecondHand(entityId, shield);
                            }
                            else {
                                this.setSecondHand(entityId, null);
                            }
                        }
                        else {
                            this.setSecondHand(entityId, null);
                        }
                    }
                }
                if (entityData.id() == 12 && Via.getConfig().isLeftHandedHandling()) {
                    entityDataList.add(new EntityData(13, EntityDataTypes1_9.BYTE, (byte)((((byte)entityData.getValue() & 0x80) == 0x0) ? 1 : 0)));
                }
            }
            if (type == EntityTypes1_9.EntityType.ARMOR_STAND && Via.getConfig().isHologramPatch() && entityData.id() == 0 && this.getDataByIndex(entityDataList, 10) != null) {
                final EntityData data2 = this.getDataByIndex(entityDataList, 10);
                final byte value2 = (byte)entityData.getValue();
                final EntityData displayName;
                final EntityData displayNameVisible;
                if ((value2 & 0x20) == 0x20 && ((byte)data2.getValue() & 0x1) == 0x1 && (displayName = this.getDataByIndex(entityDataList, 2)) != null && !((String)displayName.getValue()).isEmpty() && (displayNameVisible = this.getDataByIndex(entityDataList, 3)) != null && (boolean)displayNameVisible.getValue() && !this.knownHolograms.contains(entityId)) {
                    this.knownHolograms.add(entityId);
                    final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_9.MOVE_ENTITY_POS, null, this.user());
                    wrapper.write(Types.VAR_INT, entityId);
                    wrapper.write(Types.SHORT, (Short)0);
                    wrapper.write(Types.SHORT, (short)(128.0 * (Via.getConfig().getHologramYOffset() * 32.0)));
                    wrapper.write(Types.SHORT, (Short)0);
                    wrapper.write(Types.BOOLEAN, true);
                    wrapper.scheduleSend(Protocol1_8To1_9.class);
                }
            }
            if (Via.getConfig().isBossbarPatch() && (type == EntityTypes1_9.EntityType.ENDER_DRAGON || type == EntityTypes1_9.EntityType.WITHER)) {
                if (entityData.id() == 2) {
                    BossBar bar = this.bossBarMap.get(entityId);
                    String title = (String)entityData.getValue();
                    if (title.isEmpty()) {
                        title = ((type == EntityTypes1_9.EntityType.ENDER_DRAGON) ? "{\"translate\":\"entity.EnderDragon.name\"}" : "{\"translate\":\"entity.WitherBoss.name\"}");
                    }
                    else {
                        title = ComponentUtil.plainToJson(title).toString();
                    }
                    if (bar == null) {
                        bar = Via.getAPI().legacyAPI().createLegacyBossBar(title, BossColor.PINK, BossStyle.SOLID);
                        this.bossBarMap.put(entityId, bar);
                        bar.addConnection(this.user());
                        bar.show();
                        Via.getManager().getProviders().get(BossBarProvider.class).handleAdd(this.user(), bar.getId());
                    }
                    else {
                        bar.setTitle(title);
                    }
                }
                else {
                    if (entityData.id() != 6 || Via.getConfig().isBossbarAntiflicker()) {
                        continue;
                    }
                    BossBar bar = this.bossBarMap.get(entityId);
                    final float maxHealth = (type == EntityTypes1_9.EntityType.ENDER_DRAGON) ? 200.0f : 300.0f;
                    final float health = Math.max(0.0f, Math.min((float)entityData.getValue() / maxHealth, 1.0f));
                    if (bar == null) {
                        final String title2 = (type == EntityTypes1_9.EntityType.ENDER_DRAGON) ? "{\"translate\":\"entity.EnderDragon.name\"}" : "{\"translate\":\"entity.WitherBoss.name\"}";
                        bar = Via.getAPI().legacyAPI().createLegacyBossBar(title2, health, BossColor.PINK, BossStyle.SOLID);
                        this.bossBarMap.put(entityId, bar);
                        bar.addConnection(this.user());
                        bar.show();
                        Via.getManager().getProviders().get(BossBarProvider.class).handleAdd(this.user(), bar.getId());
                    }
                    else {
                        bar.setHealth(health);
                    }
                }
            }
        }
    }
    
    public EntityData getDataByIndex(final List<EntityData> list, final int index) {
        for (final EntityData data : list) {
            if (index == data.id()) {
                return data;
            }
        }
        return null;
    }
    
    public void sendTeamPacket(final boolean add, final boolean now) {
        final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_9.SET_PLAYER_TEAM, null, this.user());
        wrapper.write(Types.STRING, "viaversion");
        if (add) {
            if (!this.teamExists) {
                wrapper.write(Types.BYTE, (Byte)0);
                wrapper.write(Types.STRING, "viaversion");
                wrapper.write(Types.STRING, "§f");
                wrapper.write(Types.STRING, "");
                wrapper.write(Types.BYTE, (Byte)0);
                wrapper.write(Types.STRING, "");
                wrapper.write(Types.STRING, "never");
                wrapper.write(Types.BYTE, (Byte)15);
            }
            else {
                wrapper.write(Types.BYTE, (Byte)3);
            }
            wrapper.write(Types.STRING_ARRAY, new String[] { this.user().getProtocolInfo().getUsername() });
        }
        else {
            wrapper.write(Types.BYTE, (Byte)1);
        }
        this.teamExists = add;
        if (now) {
            wrapper.send(Protocol1_8To1_9.class);
        }
        else {
            wrapper.scheduleSend(Protocol1_8To1_9.class);
        }
    }
    
    public int getProvidedEntityId() {
        try {
            return Via.getManager().getProviders().get(EntityIdProvider.class).getEntityId(this.user());
        }
        catch (final Exception e) {
            return this.clientEntityId();
        }
    }
    
    public Int2ObjectMap<UUID> getUuidMap() {
        return this.uuidMap;
    }
    
    public Int2IntMap getVehicleMap() {
        return this.vehicleMap;
    }
    
    public Int2ObjectMap<BossBar> getBossBarMap() {
        return this.bossBarMap;
    }
    
    public IntSet getValidBlocking() {
        return this.validBlocking;
    }
    
    public IntSet getKnownHolograms() {
        return this.knownHolograms;
    }
    
    public Set<BlockPosition> getBlockInteractions() {
        return this.blockInteractions;
    }
    
    public boolean isBlocking() {
        return this.blocking;
    }
    
    public void setBlocking(final boolean blocking) {
        this.blocking = blocking;
    }
    
    public boolean isAutoTeam() {
        return this.autoTeam;
    }
    
    public void setAutoTeam(final boolean autoTeam) {
        this.autoTeam = autoTeam;
    }
    
    public BlockPosition getCurrentlyDigging() {
        return this.currentlyDigging;
    }
    
    public void setCurrentlyDigging(final BlockPosition currentlyDigging) {
        this.currentlyDigging = currentlyDigging;
    }
    
    public boolean isTeamExists() {
        return this.teamExists;
    }
    
    public GameMode getGameMode() {
        return this.gameMode;
    }
    
    public void setGameMode(final GameMode gameMode) {
        this.gameMode = gameMode;
    }
    
    public String getCurrentTeam() {
        return this.currentTeam;
    }
    
    public void setCurrentTeam(final String currentTeam) {
        this.currentTeam = currentTeam;
    }
    
    public void setHeldItemSlot(final int heldItemSlot) {
        this.heldItemSlot = heldItemSlot;
    }
}
