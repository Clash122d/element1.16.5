// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry;

import java.io.Serializable;

public interface Space extends Serializable
{
    int getDimension();
    
    Space getSubSpace();
}
