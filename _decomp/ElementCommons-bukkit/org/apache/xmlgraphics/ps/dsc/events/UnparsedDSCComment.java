// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;

public class UnparsedDSCComment extends AbstractEvent implements DSCComment
{
    private String name;
    private String value;
    
    public UnparsedDSCComment(final String name) {
        this.name = name;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public boolean hasValues() {
        return this.value != null;
    }
    
    @Override
    public boolean isAtend() {
        return false;
    }
    
    @Override
    public void parseValue(final String value) {
        this.value = value;
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.writeln("%%" + this.name + (this.hasValues() ? (": " + this.value) : ""));
    }
    
    @Override
    public boolean isDSCComment() {
        return true;
    }
    
    @Override
    public int getEventType() {
        return 1;
    }
    
    @Override
    public DSCComment asDSCComment() {
        return this;
    }
}
