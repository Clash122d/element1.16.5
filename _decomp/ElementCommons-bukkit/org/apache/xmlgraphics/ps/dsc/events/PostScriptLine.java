// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;

public class PostScriptLine extends AbstractEvent
{
    private String line;
    
    public PostScriptLine(final String line) {
        this.line = line;
    }
    
    public String getLine() {
        return this.line;
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.writeln(this.getLine());
    }
    
    @Override
    public int getEventType() {
        return 3;
    }
    
    @Override
    public PostScriptLine asLine() {
        return this;
    }
    
    @Override
    public boolean isLine() {
        return true;
    }
}
