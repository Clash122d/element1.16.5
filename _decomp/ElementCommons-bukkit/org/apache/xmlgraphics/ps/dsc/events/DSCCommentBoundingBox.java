// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.DSCConstants;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.util.Iterator;
import java.util.List;
import java.awt.geom.Rectangle2D;

public class DSCCommentBoundingBox extends AbstractDSCComment
{
    private Rectangle2D bbox;
    
    public DSCCommentBoundingBox() {
    }
    
    public DSCCommentBoundingBox(final Rectangle2D bbox) {
        this.setBoundingBox(bbox);
    }
    
    public Rectangle2D getBoundingBox() {
        return this.bbox;
    }
    
    public void setBoundingBox(final Rectangle2D bbox) {
        this.bbox = bbox;
    }
    
    @Override
    public String getName() {
        return "BoundingBox";
    }
    
    @Override
    public boolean hasValues() {
        return true;
    }
    
    @Override
    public void parseValue(final String value) {
        final List params = this.splitParams(value);
        final Iterator iter = params.iterator();
        final double x1 = Double.parseDouble(iter.next());
        final double y1 = Double.parseDouble(iter.next());
        final double x2 = Double.parseDouble(iter.next());
        final double y2 = Double.parseDouble(iter.next());
        this.bbox = new Rectangle2D.Double(x1, y1, x2 - x1, y2 - y1);
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        if (this.getBoundingBox() != null) {
            gen.writeDSCComment(this.getName(), new Object[] { (int)Math.floor(this.bbox.getX()), (int)Math.floor(this.bbox.getY()), (int)Math.ceil(this.bbox.getX() + this.bbox.getWidth()), (int)Math.ceil(this.bbox.getY() + this.bbox.getHeight()) });
        }
        else {
            gen.writeDSCComment(this.getName(), DSCConstants.ATEND);
        }
    }
}
