// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.meta;

import java.io.IOException;

public interface MetaMediator
{
    String readAttribute(final String p0) throws IOException;
    
    void writeAttribute(final String p0, final String p1) throws IOException;
}
