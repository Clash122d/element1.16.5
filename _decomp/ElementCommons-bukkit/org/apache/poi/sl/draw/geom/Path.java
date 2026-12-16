// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import java.util.Objects;
import java.util.Iterator;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import org.apache.poi.sl.usermodel.PaintStyle;
import java.util.List;

public final class Path
{
    private final List<PathCommand> commands;
    private PaintStyle.PaintModifier fill;
    private boolean stroke;
    private boolean extrusionOk;
    private long w;
    private long h;
    
    public Path() {
        this.commands = new ArrayList<PathCommand>();
        this.fill = PaintStyle.PaintModifier.NORM;
        this.stroke = true;
        this.extrusionOk = false;
        this.w = -1L;
        this.h = -1L;
    }
    
    public void addCommand(final PathCommand cmd) {
        this.commands.add(cmd);
    }
    
    public Path2D.Double getPath(final Context ctx) {
        final Path2D.Double path = new Path2D.Double();
        for (final PathCommand cmd : this.commands) {
            cmd.execute(path, ctx);
        }
        return path;
    }
    
    public boolean isStroked() {
        return this.stroke;
    }
    
    public void setStroke(final boolean stroke) {
        this.stroke = stroke;
    }
    
    public boolean isFilled() {
        return this.fill != PaintStyle.PaintModifier.NONE;
    }
    
    public PaintStyle.PaintModifier getFill() {
        return this.fill;
    }
    
    public void setFill(final PaintStyle.PaintModifier fill) {
        this.fill = fill;
    }
    
    public long getW() {
        return this.w;
    }
    
    public void setW(final long w) {
        this.w = w;
    }
    
    public long getH() {
        return this.h;
    }
    
    public void setH(final long h) {
        this.h = h;
    }
    
    public boolean isExtrusionOk() {
        return this.extrusionOk;
    }
    
    public void setExtrusionOk(final boolean extrusionOk) {
        this.extrusionOk = extrusionOk;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Path)) {
            return false;
        }
        final Path ctPath2D = (Path)o;
        return Objects.equals(this.commands, ctPath2D.commands) && Objects.equals(this.w, ctPath2D.w) && Objects.equals(this.h, ctPath2D.h) && this.fill == ctPath2D.fill && Objects.equals(this.stroke, ctPath2D.stroke) && Objects.equals(this.extrusionOk, ctPath2D.extrusionOk);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.commands, this.w, this.h, this.fill.ordinal(), this.stroke, this.extrusionOk);
    }
}
