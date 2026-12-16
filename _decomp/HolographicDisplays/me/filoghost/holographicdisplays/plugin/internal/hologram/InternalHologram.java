// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.hologram;

import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import me.filoghost.holographicdisplays.plugin.event.InternalHologramChangeEvent;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.api.hologram.PlaceholderSetting;
import me.filoghost.holographicdisplays.api.HolographicDisplaysAPI;
import java.util.List;
import me.filoghost.holographicdisplays.api.Position;
import me.filoghost.holographicdisplays.api.hologram.Hologram;

public class InternalHologram
{
    private final Hologram renderedHologram;
    private final String name;
    private Position position;
    private final List<InternalHologramLine> lines;
    private final List<InternalHologramLine> unmodifiableLinesView;
    private boolean deleted;
    
    public InternalHologram(final HolographicDisplaysAPI api, final String name, final Position position) {
        (this.renderedHologram = api.createHologram(position)).setPlaceholderSetting(PlaceholderSetting.ENABLE_ALL);
        this.name = name;
        this.position = position;
        this.lines = new ArrayList<InternalHologramLine>();
        this.unmodifiableLinesView = Collections.unmodifiableList((List<? extends InternalHologramLine>)this.lines);
    }
    
    public Hologram getRenderedHologram() {
        return this.renderedHologram;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Position getPosition() {
        return this.position;
    }
    
    public void setPosition(final Position position) {
        this.checkNotDeleted();
        this.position = position;
        this.updateRendering();
    }
    
    public List<InternalHologramLine> getLines() {
        return this.unmodifiableLinesView;
    }
    
    public void addLine(final InternalHologramLine line) {
        this.checkNotDeleted();
        this.lines.add(line);
        this.updateRendering();
    }
    
    public void addLines(final List<InternalHologramLine> lines) {
        this.checkNotDeleted();
        this.lines.addAll(lines);
        this.updateRendering();
    }
    
    public void setLine(final int index, final InternalHologramLine line) {
        this.checkNotDeleted();
        this.lines.set(index, line);
        this.updateRendering();
    }
    
    public void setLines(final List<InternalHologramLine> lines) {
        this.checkNotDeleted();
        this.lines.clear();
        this.lines.addAll(lines);
        this.updateRendering();
    }
    
    public void insertLine(final int beforeIndex, final InternalHologramLine line) {
        this.checkNotDeleted();
        this.lines.add(beforeIndex, line);
        this.updateRendering();
    }
    
    public void removeLine(final int index) {
        this.checkNotDeleted();
        this.lines.remove(index);
        this.updateRendering();
    }
    
    void delete() {
        if (!this.deleted) {
            this.deleted = true;
            this.renderedHologram.delete();
        }
    }
    
    private void updateRendering() {
        this.renderedHologram.setPosition(this.position);
        this.renderedHologram.getLines().clear();
        for (final InternalHologramLine serializedLine : this.lines) {
            serializedLine.appendTo(this.renderedHologram);
        }
    }
    
    private void checkNotDeleted() {
        if (this.deleted) {
            throw new IllegalStateException("already deleted");
        }
    }
    
    public void callChangeEvent(final InternalHologramChangeEvent.ChangeType changeType) {
        Bukkit.getPluginManager().callEvent((Event)new InternalHologramChangeEvent(this, changeType));
    }
}
