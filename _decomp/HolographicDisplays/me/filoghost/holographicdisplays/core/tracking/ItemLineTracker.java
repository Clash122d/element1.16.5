// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import me.filoghost.holographicdisplays.core.base.BaseHologramLine;
import java.util.Objects;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import java.util.Iterator;
import me.filoghost.holographicdisplays.core.tick.CachedPlayer;
import java.util.List;
import me.filoghost.holographicdisplays.core.base.BaseClickableHologramLine;
import me.filoghost.holographicdisplays.core.listener.LineClickListener;
import me.filoghost.holographicdisplays.nms.common.NMSManager;
import org.bukkit.inventory.ItemStack;
import me.filoghost.holographicdisplays.nms.common.entity.ItemNMSPacketEntity;
import me.filoghost.holographicdisplays.core.base.BaseItemHologramLine;

public class ItemLineTracker extends ClickableLineTracker<Viewer>
{
    private final BaseItemHologramLine line;
    private final ItemNMSPacketEntity itemEntity;
    private ItemStack itemStack;
    private boolean itemStackChanged;
    private boolean spawnItemEntity;
    private boolean spawnItemEntityChanged;
    
    public ItemLineTracker(final BaseItemHologramLine line, final NMSManager nmsManager, final LineClickListener lineClickListener) {
        super(line, nmsManager, lineClickListener);
        this.line = line;
        this.itemEntity = nmsManager.newItemPacketEntity();
    }
    
    @Override
    public BaseItemHologramLine getLine() {
        return this.line;
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void update(final List<CachedPlayer> onlinePlayers, final List<CachedPlayer> movedPlayers, final int maxViewRange) {
        super.update(onlinePlayers, movedPlayers, maxViewRange);
        if (this.spawnItemEntity && this.hasViewers() && this.line.hasPickupCallback()) {
            for (final Viewer viewer : this.getViewers()) {
                this.invokePickupIfNecessary(viewer);
            }
        }
    }
    
    private void invokePickupIfNecessary(final Viewer viewer) {
        final Location location = viewer.getLocation();
        final Player player = viewer.getBukkitPlayer();
        if (location != null && CollisionHelper.isInPickupRange(location, this.positionCoordinates) && this.canInteract(player)) {
            this.line.onPickup(player);
        }
    }
    
    @Override
    protected boolean updatePlaceholders() {
        return false;
    }
    
    @Override
    protected Viewer createViewer(final CachedPlayer cachedPlayer) {
        return new Viewer(cachedPlayer);
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void detectChanges() {
        super.detectChanges();
        final ItemStack itemStack = this.line.getItemStack();
        if (!Objects.equals(this.itemStack, itemStack)) {
            this.itemStack = itemStack;
            this.itemStackChanged = true;
        }
        final boolean spawnItemEntity = itemStack != null;
        if (this.spawnItemEntity != spawnItemEntity) {
            this.spawnItemEntity = spawnItemEntity;
            this.spawnItemEntityChanged = true;
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void clearDetectedChanges() {
        super.clearDetectedChanges();
        this.itemStackChanged = false;
        this.spawnItemEntityChanged = false;
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendSpawnPackets(final Viewers<Viewer> viewers) {
        super.sendSpawnPackets(viewers);
        if (this.spawnItemEntity) {
            viewers.sendPackets(this.itemEntity.newSpawnPackets(this.positionCoordinates, this.itemStack));
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendDestroyPackets(final Viewers<Viewer> viewers) {
        super.sendDestroyPackets(viewers);
        if (this.spawnItemEntity) {
            viewers.sendPackets(this.itemEntity.newDestroyPackets());
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendChangesPackets(final Viewers<Viewer> viewers) {
        super.sendChangesPackets(viewers);
        if (this.spawnItemEntityChanged) {
            if (this.spawnItemEntity) {
                viewers.sendPackets(this.itemEntity.newSpawnPackets(this.positionCoordinates, this.itemStack));
            }
            else {
                viewers.sendPackets(this.itemEntity.newDestroyPackets());
            }
        }
        else if (this.itemStackChanged) {
            viewers.sendPackets(this.itemEntity.newChangePackets(this.itemStack));
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendPositionChangePackets(final Viewers<Viewer> viewers) {
        super.sendPositionChangePackets(viewers);
        if (this.spawnItemEntity) {
            viewers.sendPackets(this.itemEntity.newTeleportPackets(this.positionCoordinates));
        }
    }
    
    @Override
    protected double getViewRange() {
        return 16.0;
    }
}
