// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import org.jetbrains.annotations.Nullable;
import java.util.Objects;
import me.filoghost.holographicdisplays.nms.common.IndividualTextPacketGroup;
import me.filoghost.holographicdisplays.core.tick.CachedPlayer;

class TextLineViewer extends Viewer
{
    private final DisplayText displayText;
    private String individualText;
    private String lastSentText;
    
    TextLineViewer(final CachedPlayer player, final DisplayText displayText) {
        super(player);
        this.displayText = displayText;
    }
    
    public void sendTextPackets(final IndividualTextPacketGroup packets) {
        final String text = this.getOrComputeText();
        this.sendIndividualPackets(packets, this.lastSentText = text);
    }
    
    public void sendTextPacketsIfNecessary(final IndividualTextPacketGroup packets) {
        final String text = this.getOrComputeText();
        if (Objects.equals(this.lastSentText, text)) {
            return;
        }
        this.sendIndividualPackets(packets, this.lastSentText = text);
    }
    
    @Nullable
    private String getOrComputeText() {
        if (this.displayText.containsIndividualPlaceholders()) {
            if (this.individualText == null) {
                this.individualText = this.displayText.computeIndividualText(this);
            }
            return this.individualText;
        }
        this.individualText = null;
        return this.displayText.getGlobalText();
    }
    
    public boolean updateIndividualText() {
        final String individualText = this.displayText.computeIndividualText(this);
        if (!Objects.equals(this.individualText, individualText)) {
            this.individualText = individualText;
            return true;
        }
        return false;
    }
}
