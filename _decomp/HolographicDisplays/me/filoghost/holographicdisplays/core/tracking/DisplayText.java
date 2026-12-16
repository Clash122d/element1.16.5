// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tracking;

import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import me.filoghost.holographicdisplays.core.placeholder.parsing.PlaceholderReplaceFunction;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.Objects;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.placeholder.parsing.StringWithPlaceholders;
import me.filoghost.holographicdisplays.core.placeholder.tracking.ActivePlaceholderTracker;

class DisplayText
{
    private final ActivePlaceholderTracker placeholderTracker;
    @Nullable
    private StringWithPlaceholders unreplacedText;
    private boolean allowPlaceholders;
    @Nullable
    private String globalText;
    @Nullable
    private Boolean containsIndividualPlaceholders;
    private long lastPlaceholderRegistryVersion;
    
    DisplayText(final ActivePlaceholderTracker placeholderTracker) {
        this.placeholderTracker = placeholderTracker;
    }
    
    boolean containsIndividualPlaceholders() {
        if (!this.allowPlaceholders || this.unreplacedText == null) {
            return false;
        }
        final long currentPlaceholderRegistryVersion = this.placeholderTracker.getRegistryVersion();
        if (this.containsIndividualPlaceholders == null || this.lastPlaceholderRegistryVersion != currentPlaceholderRegistryVersion) {
            this.containsIndividualPlaceholders = this.placeholderTracker.containsIndividualPlaceholders(this.unreplacedText);
            this.lastPlaceholderRegistryVersion = currentPlaceholderRegistryVersion;
        }
        return this.containsIndividualPlaceholders;
    }
    
    void setUnreplacedText(@Nullable final String text) {
        this.unreplacedText = ((text != null) ? StringWithPlaceholders.of(text) : null);
        this.globalText = null;
        this.containsIndividualPlaceholders = null;
    }
    
    @Nullable
    String getUnreplacedText() {
        return (this.unreplacedText != null) ? this.unreplacedText.getString() : null;
    }
    
    public boolean isAllowPlaceholders() {
        return this.allowPlaceholders;
    }
    
    public void setAllowPlaceholders(final boolean allowPlaceholders) {
        this.allowPlaceholders = allowPlaceholders;
    }
    
    @Nullable
    String getGlobalText() {
        return this.globalText;
    }
    
    public boolean updateReplacements(final Collection<TextLineViewer> viewers) {
        boolean changed = false;
        if (this.containsIndividualPlaceholders()) {
            this.globalText = null;
            for (final TextLineViewer viewer : viewers) {
                if (viewer.updateIndividualText()) {
                    changed = true;
                }
            }
        }
        else {
            final String globalText = this.computeGlobalText();
            if (!Objects.equals(this.globalText, globalText)) {
                this.globalText = globalText;
                changed = true;
            }
        }
        return changed;
    }
    
    @Nullable
    private String computeGlobalText() {
        if (this.allowPlaceholders && this.unreplacedText != null && this.unreplacedText.containsPlaceholders()) {
            return this.unreplacedText.replacePlaceholders(null, this.placeholderTracker);
        }
        return (this.unreplacedText != null) ? this.unreplacedText.getString() : null;
    }
    
    @NotNull
    public String computeIndividualText(final Viewer viewer) {
        Preconditions.notNull(this.unreplacedText, "unreplacedText");
        return this.unreplacedText.replacePlaceholders(viewer.getBukkitPlayer(), this.placeholderTracker);
    }
}
