// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.parser;

public interface PointsHandler
{
    void startPoints() throws ParseException;
    
    void point(final float p0, final float p1) throws ParseException;
    
    void endPoints() throws ParseException;
}
