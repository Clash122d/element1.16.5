// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders;

import me.neznamy.tab.shared.TAB;
import java.util.List;

public class Animation
{
    private String name;
    private String[] messages;
    private int interval;
    
    public Animation(final String name, final List<String> list, final int interval) {
        this.name = name;
        this.interval = TAB.getInstance().getErrorManager().fixAnimationInterval(name, interval);
        this.messages = TAB.getInstance().getErrorManager().fixAnimationFrames(name, list).toArray(new String[0]);
    }
    
    public String[] getAllMessages() {
        return this.messages;
    }
    
    public String getMessage() {
        return this.messages[(int)(System.currentTimeMillis() % (this.messages.length * this.interval) / this.interval)];
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getInterval() {
        return this.interval;
    }
}
