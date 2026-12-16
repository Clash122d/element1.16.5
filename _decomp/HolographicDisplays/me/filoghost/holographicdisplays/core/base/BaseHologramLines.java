// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import me.filoghost.holographicdisplays.api.Position;
import me.filoghost.holographicdisplays.core.CoreGlobalConfig;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.core.CorePreconditions;
import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;

public class BaseHologramLines<T extends EditableHologramLine> implements Iterable<T>
{
    private final BaseHologram hologram;
    private final LineTrackerManager lineTrackerManager;
    private final List<T> lines;
    private final List<T> unmodifiableLinesView;
    
    public BaseHologramLines(final BaseHologram hologram, final LineTrackerManager lineTrackerManager) {
        this.hologram = hologram;
        this.lineTrackerManager = lineTrackerManager;
        this.lines = new ArrayList<T>();
        this.unmodifiableLinesView = Collections.unmodifiableList((List<? extends T>)this.lines);
    }
    
    @Override
    public Iterator<T> iterator() {
        CorePreconditions.checkMainThread();
        return this.unmodifiableLinesView.iterator();
    }
    
    public int size() {
        CorePreconditions.checkMainThread();
        return this.lines.size();
    }
    
    @NotNull
    public T get(final int index) {
        CorePreconditions.checkMainThread();
        return this.lines.get(index);
    }
    
    public void add(final T line) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        this.lines.add(line);
        this.lineTrackerManager.startTracking(line);
        this.updatePositions();
    }
    
    public void insert(final int beforeIndex, final T line) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        this.lines.add(beforeIndex, line);
        this.lineTrackerManager.startTracking(line);
        this.updatePositions();
    }
    
    public void remove(final int index) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        this.lines.remove(index).setDeleted();
        this.updatePositions();
    }
    
    public boolean remove(final T line) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        final boolean removed = this.lines.remove(line);
        if (removed) {
            line.setDeleted();
            this.updatePositions();
        }
        return removed;
    }
    
    public void clear() {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        final Iterator<T> iterator = this.lines.iterator();
        while (iterator.hasNext()) {
            final T line = iterator.next();
            iterator.remove();
            line.setDeleted();
        }
    }
    
    public void updatePositions() {
        final Position hologramPosition = this.hologram.getPosition();
        double currentLineY = hologramPosition.getY();
        for (int i = 0; i < this.lines.size(); ++i) {
            final T line = this.lines.get(i);
            currentLineY -= line.getHeight();
            if (i > 0) {
                currentLineY -= CoreGlobalConfig.spaceBetweenLines;
            }
            line.setCoordinates(hologramPosition.getX(), currentLineY, hologramPosition.getZ());
        }
    }
    
    public double getHeight() {
        CorePreconditions.checkMainThread();
        if (this.lines.isEmpty()) {
            return 0.0;
        }
        double height = 0.0;
        for (final EditableHologramLine line : this.lines) {
            height += line.getHeight();
        }
        height += CoreGlobalConfig.spaceBetweenLines * (this.lines.size() - 1);
        return height;
    }
    
    public void setDeleted() {
        for (final T line : this.lines) {
            line.setDeleted();
        }
    }
    
    protected void checkNotDeleted() {
        this.hologram.checkNotDeleted();
    }
    
    @Override
    public String toString() {
        return this.lines.toString();
    }
}
