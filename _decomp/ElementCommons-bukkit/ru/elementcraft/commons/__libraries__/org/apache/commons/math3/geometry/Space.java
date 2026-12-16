// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathUnsupportedOperationException;
import java.io.Serializable;

public interface Space extends Serializable
{
    int getDimension();
    
    Space getSubSpace() throws MathUnsupportedOperationException;
}
