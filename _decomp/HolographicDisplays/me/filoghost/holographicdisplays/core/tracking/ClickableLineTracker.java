// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import me.filoghost.holographicdisplays.core.base.BaseHologramLine;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import me.filoghost.holographicdisplays.common.PositionCoordinates;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.nms.common.NMSManager;
import me.filoghost.holographicdisplays.core.base.BaseClickableHologramLine;
import me.filoghost.holographicdisplays.core.listener.LineClickListener;
import me.filoghost.holographicdisplays.nms.common.entity.ClickableNMSPacketEntity;

public abstract class ClickableLineTracker<T extends Viewer> extends LineTracker<T>
{
    private final ClickableNMSPacketEntity clickableEntity;
    private final double positionOffsetY;
    private final LineClickListener lineClickListener;
    private boolean spawnClickableEntity;
    private boolean spawnClickableEntityChanged;
    
    public ClickableLineTracker(final BaseClickableHologramLine line, final NMSManager nmsManager, final LineClickListener lineClickListener) {
        this.clickableEntity = nmsManager.newClickablePacketEntity();
        this.positionOffsetY = (line.getHeight() - 0.5) / 2.0;
        this.lineClickListener = lineClickListener;
    }
    
    public void onClientClick(final Player player) {
        if (this.getLine().hasClickCallback() && this.canInteract(player) && this.isInClickRange(player)) {
            this.getLine().onClick(player);
        }
    }
    
    private boolean isInClickRange(final Player player) {
        final Location playerLocation = player.getLocation();
        final PositionCoordinates positionCoordinates = this.getLine().getCoordinates();
        final double xDiff = playerLocation.getX() - positionCoordinates.getX();
        final double yDiff = playerLocation.getY() + 1.3 - positionCoordinates.getY();
        final double zDiff = playerLocation.getZ() - positionCoordinates.getZ();
        final double distanceSquared = xDiff * xDiff + yDiff * yDiff + zDiff * zDiff;
        return distanceSquared < 25.0;
    }
    
    public abstract BaseClickableHologramLine getLine();
    
    @MustBeInvokedByOverriders
    @Override
    public void onRemoval() {
        super.onRemoval();
        this.lineClickListener.removeLineTracker(this.clickableEntity.getID());
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void detectChanges() {
        super.detectChanges();
        final boolean spawnClickableEntity = this.getLine().hasClickCallback();
        if (this.spawnClickableEntity != spawnClickableEntity) {
            this.spawnClickableEntity = spawnClickableEntity;
            this.spawnClickableEntityChanged = true;
            if (spawnClickableEntity) {
                this.lineClickListener.addLineTracker(this.clickableEntity.getID(), this);
            }
            else {
                this.lineClickListener.removeLineTracker(this.clickableEntity.getID());
            }
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void clearDetectedChanges() {
        super.clearDetectedChanges();
        this.spawnClickableEntityChanged = false;
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendSpawnPackets(final Viewers<T> viewers) {
        if (this.spawnClickableEntity) {
            viewers.sendPackets(this.clickableEntity.newSpawnPackets(this.getClickableEntityPosition()));
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendDestroyPackets(final Viewers<T> viewers) {
        if (this.spawnClickableEntity) {
            viewers.sendPackets(this.clickableEntity.newDestroyPackets());
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendChangesPackets(final Viewers<T> viewers) {
        super.sendChangesPackets(viewers);
        if (this.spawnClickableEntityChanged) {
            if (this.spawnClickableEntity) {
                viewers.sendPackets(this.clickableEntity.newSpawnPackets(this.getClickableEntityPosition()));
            }
            else {
                viewers.sendPackets(this.clickableEntity.newDestroyPackets());
            }
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendPositionChangePackets(final Viewers<T> viewers) {
        if (this.spawnClickableEntity) {
            viewers.sendPackets(this.clickableEntity.newTeleportPackets(this.getClickableEntityPosition()));
        }
    }
    
    private PositionCoordinates getClickableEntityPosition() {
        return this.positionCoordinates.addY(this.positionOffsetY);
    }
}
