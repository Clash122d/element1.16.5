// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items.rechargable;

import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerRecharge
{
    private UUID player;
    private final Map<String, Long> timestamps;
    
    private PlayerRecharge() {
        this.timestamps = new HashMap<String, Long>();
    }
    
    public PlayerRecharge(final UUID player) {
        this.timestamps = new HashMap<String, Long>();
        this.player = player;
    }
    
    public PlayerRecharge(final Player player) {
        this(player.getUniqueId());
    }
    
    public UUID getPlayer() {
        return this.player;
    }
    
    public long getTimestamp(final String rechargeKey) {
        return this.timestamps.getOrDefault(rechargeKey, 0L);
    }
    
    public long getRechargeExpire(final String rechargeKey, final long recharge) {
        return this.getTimestamp(rechargeKey) + recharge * 1000L;
    }
    
    public boolean isInRecharge(final String rechargeKey, final long recharge) {
        final long rechargeExpire = this.getRechargeExpire(rechargeKey, recharge);
        return rechargeExpire > System.currentTimeMillis();
    }
    
    public void setRecharge(final String rechargeKey) {
        this.timestamps.put(rechargeKey, System.currentTimeMillis());
    }
    
    public long getRechargeRemain(final String rechargeKey, final long recharge) {
        final long expire = this.getRechargeExpire(rechargeKey, recharge);
        return Math.max(expire - System.currentTimeMillis(), 0L);
    }
    
    public String getRechargeRemainTime(final Duration duration) {
        return TimeFormatter.getFormattedTime(duration);
    }
    
    public String getRechargeRemainTime(final String rechargeKey, final long recharge) {
        final long rechargeRemain = this.getRechargeRemain(rechargeKey, recharge);
        return this.getRechargeRemainTime(Duration.ofMillis(rechargeRemain));
    }
}
