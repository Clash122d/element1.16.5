// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Iterator;
import java.util.logging.Level;
import org.bukkit.entity.Player;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.UUID;
import java.util.Set;
import net.ess3.api.IEssentials;

public class EssentialsTimer implements Runnable
{
    private final transient IEssentials ess;
    private final transient Set<UUID> onlineUsers;
    private final LinkedList<Double> history;
    private final long maxTime = 10000000L;
    private final long tickInterval = 50L;
    private transient long lastPoll;
    private int skip1;
    private int skip2;
    
    EssentialsTimer(final IEssentials ess) {
        this.onlineUsers = new HashSet<UUID>();
        this.history = new LinkedList<Double>();
        this.lastPoll = System.nanoTime();
        this.skip1 = 0;
        this.skip2 = 0;
        this.ess = ess;
        this.history.add(20.0);
    }
    
    @Override
    public void run() {
        final long startTime = System.nanoTime();
        final long currentTime = System.currentTimeMillis();
        long timeSpent = (startTime - this.lastPoll) / 1000L;
        if (timeSpent == 0L) {
            timeSpent = 1L;
        }
        if (this.history.size() > 10) {
            this.history.remove();
        }
        final double tps = 5.0E7 / timeSpent;
        if (tps <= 21.0) {
            this.history.add(tps);
        }
        this.lastPoll = startTime;
        int count = 0;
        this.onlineUsers.clear();
        for (final Player player : this.ess.getOnlinePlayers()) {
            ++count;
            if (this.skip1 > 0) {
                --this.skip1;
            }
            else {
                if (count % 10 == 0 && System.nanoTime() - startTime > 5000000L) {
                    this.skip1 = count - 1;
                    break;
                }
                try {
                    final User user = this.ess.getUser(player);
                    this.onlineUsers.add(user.getBase().getUniqueId());
                    user.setLastOnlineActivity(currentTime);
                    user.checkActivity();
                }
                catch (final Exception e) {
                    this.ess.getLogger().log(Level.WARNING, "EssentialsTimer Error:", e);
                }
            }
        }
        count = 0;
        final Iterator<UUID> iterator = this.onlineUsers.iterator();
        while (iterator.hasNext()) {
            ++count;
            if (this.skip2 > 0) {
                --this.skip2;
            }
            else {
                if (count % 10 == 0 && System.nanoTime() - startTime > 10000000L) {
                    this.skip2 = count - 1;
                    break;
                }
                final User user2 = this.ess.getUser(iterator.next());
                if (user2 == null) {
                    iterator.remove();
                }
                else if (user2.getLastOnlineActivity() < currentTime && user2.getLastOnlineActivity() > user2.getLastLogout()) {
                    if (!user2.isHidden()) {
                        user2.setLastLogout(user2.getLastOnlineActivity());
                    }
                    iterator.remove();
                }
                else {
                    user2.checkMuteTimeout(currentTime);
                    user2.checkJailTimeout(currentTime);
                    user2.resetInvulnerabilityAfterTeleport();
                }
            }
        }
    }
    
    public double getAverageTPS() {
        double avg = 0.0;
        for (final Double f : this.history) {
            if (f != null) {
                avg += f;
            }
        }
        return avg / this.history.size();
    }
}
