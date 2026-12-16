// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.format;

import java.util.List;

public class FormattedLine
{
    private final List<String> text;
    private final int update;
    private final boolean random;
    private final String score;
    
    public FormattedLine(final List<String> text, final int update, final boolean random, final String score) {
        this.text = text;
        this.update = update;
        this.random = random;
        this.score = score;
    }
    
    public List<String> getText() {
        return this.text;
    }
    
    public int getUpdate() {
        return this.update;
    }
    
    public boolean isRandom() {
        return this.random;
    }
    
    public String getScore() {
        return this.score;
    }
}
