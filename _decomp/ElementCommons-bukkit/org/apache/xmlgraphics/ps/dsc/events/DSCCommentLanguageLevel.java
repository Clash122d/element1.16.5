// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;

public class DSCCommentLanguageLevel extends AbstractDSCComment
{
    private int level;
    
    public DSCCommentLanguageLevel() {
    }
    
    public DSCCommentLanguageLevel(final int level) {
        this.level = level;
    }
    
    public int getLanguageLevel() {
        return this.level;
    }
    
    @Override
    public String getName() {
        return "LanguageLevel";
    }
    
    @Override
    public boolean hasValues() {
        return true;
    }
    
    @Override
    public void parseValue(final String value) {
        this.level = Integer.parseInt(value);
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        if (this.level <= 0) {
            throw new IllegalStateException("Language Level was not properly set");
        }
        gen.writeDSCComment(this.getName(), this.getLanguageLevel());
    }
}
