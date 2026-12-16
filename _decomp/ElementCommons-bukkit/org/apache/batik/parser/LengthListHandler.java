// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.parser;

public interface LengthListHandler extends LengthHandler
{
    void startLengthList() throws ParseException;
    
    void endLengthList() throws ParseException;
}
