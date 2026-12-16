// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import java.util.Objects;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public final class CustomGeometry implements Iterable<Path>
{
    final List<AdjustValue> adjusts;
    final List<Guide> guides;
    final List<Path> paths;
    final List<AdjustHandle> handles;
    final List<ConnectionSite> connections;
    Path textBounds;
    
    public CustomGeometry() {
        this.adjusts = new ArrayList<AdjustValue>();
        this.guides = new ArrayList<Guide>();
        this.paths = new ArrayList<Path>();
        this.handles = new ArrayList<AdjustHandle>();
        this.connections = new ArrayList<ConnectionSite>();
    }
    
    public void addAdjustGuide(final AdjustValue guide) {
        this.adjusts.add(guide);
    }
    
    public void addGeomGuide(final Guide guide) {
        this.guides.add(guide);
    }
    
    public void addAdjustHandle(final AdjustHandle handle) {
        this.handles.add(handle);
    }
    
    public void addConnectionSite(final ConnectionSite connection) {
        this.connections.add(connection);
    }
    
    public void addPath(final Path path) {
        this.paths.add(path);
    }
    
    public void setTextBounds(final String left, final String top, final String right, final String bottom) {
        (this.textBounds = new Path()).addCommand(moveTo(left, top));
        this.textBounds.addCommand(lineTo(right, top));
        this.textBounds.addCommand(lineTo(right, bottom));
        this.textBounds.addCommand(lineTo(left, bottom));
        this.textBounds.addCommand(new ClosePathCommand());
    }
    
    private static MoveToCommand moveTo(final String x, final String y) {
        final AdjustPoint pt = new AdjustPoint();
        pt.setX(x);
        pt.setY(y);
        final MoveToCommand cmd = new MoveToCommand();
        cmd.setPt(pt);
        return cmd;
    }
    
    private static LineToCommand lineTo(final String x, final String y) {
        final AdjustPoint pt = new AdjustPoint();
        pt.setX(x);
        pt.setY(y);
        final LineToCommand cmd = new LineToCommand();
        cmd.setPt(pt);
        return cmd;
    }
    
    @Override
    public Iterator<Path> iterator() {
        return this.paths.iterator();
    }
    
    public Path getTextBounds() {
        return this.textBounds;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CustomGeometry)) {
            return false;
        }
        final CustomGeometry that = (CustomGeometry)o;
        return Objects.equals(this.adjusts, that.adjusts) && Objects.equals(this.guides, that.guides) && Objects.equals(this.handles, that.handles) && Objects.equals(this.connections, that.connections) && Objects.equals(this.textBounds, that.textBounds) && Objects.equals(this.paths, that.paths);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.adjusts, this.guides, this.handles, this.connections, this.textBounds, this.paths);
    }
}
