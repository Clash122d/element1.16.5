// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import net.Zrips.CMILib.RawMessages.RawMessage;
import java.util.List;

public class ChatEditorObject
{
    private List<String> hover;
    private String text;
    private String suggestion;
    private RawMessage line;
    
    public ChatEditorObject(final String text) {
        this.hover = new ArrayList<String>();
        this.text = text;
    }
    
    public void onDelete() {
    }
    
    public void onClick() {
    }
    
    public List<String> getHover() {
        return this.hover;
    }
    
    public void setHover(final List<String> hover) {
        this.hover = hover;
    }
    
    public void setHover(final String hover) {
        this.hover.addAll(Arrays.asList(hover.split("\\n")));
    }
    
    public String getText() {
        return this.text;
    }
    
    public void setText(final String text) {
        this.text = text;
    }
    
    public String getSuggestion() {
        return this.suggestion;
    }
    
    public void setSuggestion(final String suggestion) {
        this.suggestion = suggestion;
    }
    
    public RawMessage getLine() {
        return this.line;
    }
    
    public void setLine(final RawMessage line) {
        this.line = line;
    }
}
