// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import me.filoghost.holographicdisplays.core.base.BaseHologramLine;
import me.filoghost.holographicdisplays.nms.common.IndividualTextPacketGroup;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import java.util.Objects;
import me.filoghost.holographicdisplays.core.tick.CachedPlayer;
import me.filoghost.holographicdisplays.core.base.BaseClickableHologramLine;
import me.filoghost.holographicdisplays.core.placeholder.tracking.ActivePlaceholderTracker;
import me.filoghost.holographicdisplays.core.listener.LineClickListener;
import me.filoghost.holographicdisplays.nms.common.NMSManager;
import me.filoghost.holographicdisplays.nms.common.entity.TextNMSPacketEntity;
import me.filoghost.holographicdisplays.core.base.BaseTextHologramLine;

public class TextLineTracker extends ClickableLineTracker<TextLineViewer>
{
    private final BaseTextHologramLine line;
    private final TextNMSPacketEntity textEntity;
    private final DisplayText displayText;
    private boolean displayTextChanged;
    
    public TextLineTracker(final BaseTextHologramLine line, final NMSManager nmsManager, final LineClickListener lineClickListener, final ActivePlaceholderTracker placeholderTracker) {
        super(line, nmsManager, lineClickListener);
        this.line = line;
        this.textEntity = nmsManager.newTextPacketEntity();
        this.displayText = new DisplayText(placeholderTracker);
    }
    
    @Override
    public BaseTextHologramLine getLine() {
        return this.line;
    }
    
    @Override
    protected boolean updatePlaceholders() {
        final boolean placeholdersChanged = this.displayText.updateReplacements(this.getViewers());
        if (placeholdersChanged) {
            this.displayTextChanged = true;
        }
        return placeholdersChanged;
    }
    
    @Override
    protected TextLineViewer createViewer(final CachedPlayer cachedPlayer) {
        return new TextLineViewer(cachedPlayer, this.displayText);
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void detectChanges() {
        super.detectChanges();
        final String displayText = this.line.getText();
        if (!Objects.equals(this.displayText.getUnreplacedText(), displayText)) {
            this.displayText.setUnreplacedText(displayText);
            this.displayTextChanged = true;
        }
        final boolean allowPlaceholders = this.line.isAllowPlaceholders();
        if (this.displayText.isAllowPlaceholders() != allowPlaceholders) {
            this.displayText.setAllowPlaceholders(allowPlaceholders);
            this.displayTextChanged = true;
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void clearDetectedChanges() {
        super.clearDetectedChanges();
        this.displayTextChanged = false;
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendSpawnPackets(final Viewers<TextLineViewer> viewers) {
        super.sendSpawnPackets(viewers);
        final IndividualTextPacketGroup spawnPackets = this.textEntity.newSpawnPackets(this.positionCoordinates);
        viewers.forEach(viewer -> viewer.sendTextPackets(spawnPackets));
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendDestroyPackets(final Viewers<TextLineViewer> viewers) {
        super.sendDestroyPackets(viewers);
        viewers.sendPackets(this.textEntity.newDestroyPackets());
    }
    
    @Override
    protected void sendChangesPackets(final Viewers<TextLineViewer> viewers) {
        super.sendChangesPackets(viewers);
        if (this.displayTextChanged) {
            final IndividualTextPacketGroup changePackets = this.textEntity.newChangePackets();
            viewers.forEach(viewer -> viewer.sendTextPacketsIfNecessary(changePackets));
        }
    }
    
    @MustBeInvokedByOverriders
    @Override
    protected void sendPositionChangePackets(final Viewers<TextLineViewer> viewers) {
        super.sendPositionChangePackets(viewers);
        viewers.sendPackets(this.textEntity.newTeleportPackets(this.positionCoordinates));
    }
    
    @Override
    protected double getViewRange() {
        return 64.0;
    }
}
