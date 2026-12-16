// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import java.awt.geom.Path2D;

public class ClosePathCommand implements PathCommand
{
    @Override
    public void execute(final Path2D.Double path, final Context ctx) {
        path.closePath();
    }
    
    @Override
    public int hashCode() {
        return 790622;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof ClosePathCommand;
    }
}
