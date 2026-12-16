// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils;

import java.util.concurrent.TimeUnit;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Map;

public class AntiSpamManager
{
    private final Map<Player, Long> map;
    private static final AntiSpamManager instance;
    
    public void put(final Player chatter) {
        this.map.put(chatter, System.currentTimeMillis());
    }
    
    private AntiSpamManager() {
        this.map = new HashMap<Player, Long>();
    }
    
    public static AntiSpamManager getInstance() {
        return AntiSpamManager.instance;
    }
    
    public boolean isAllowed(final Player chatter) {
        if (!this.map.containsKey(chatter) || !Config.ANTISPAM_ENABLED.getBoolean() || chatter.hasPermission("chatex.antispam.bypass")) {
            return true;
        }
        final long lastChat = this.map.get(chatter) + Config.ANTISPAM_SECONDS.getInt() * 1000L;
        final long current = System.currentTimeMillis();
        return current > lastChat;
    }
    
    public long getRemainingSeconds(final Player chatter) {
        if (this.isAllowed(chatter)) {
            return 0L;
        }
        final long lastChat = this.map.get(chatter) + Config.ANTISPAM_SECONDS.getInt() * 1000L;
        final long current = System.currentTimeMillis();
        final long diff = lastChat - current;
        return TimeUnit.MILLISECONDS.toSeconds(diff);
    }
    
    public long getRemainingMillis(final Player chatter) {
        if (this.isAllowed(chatter)) {
            return 0L;
        }
        final long lastChat = this.map.get(chatter) + Config.ANTISPAM_SECONDS.getInt() * 1000L;
        final long current = System.currentTimeMillis();
        return lastChat - current;
    }
    
    static {
        instance = new AntiSpamManager();
    }
}
