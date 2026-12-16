// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

public enum WorldOption
{
    GLOBAL("global", "there is no other scoreboard active for that world");
    
    private String keyWord;
    private String whenUsed;
    
    private WorldOption(final String keyWord, final String whenUsed) {
        this.keyWord = keyWord;
        this.whenUsed = whenUsed;
    }
    
    public String getKeyWord() {
        return this.keyWord;
    }
    
    public String getWhenUsed() {
        return this.whenUsed;
    }
}
