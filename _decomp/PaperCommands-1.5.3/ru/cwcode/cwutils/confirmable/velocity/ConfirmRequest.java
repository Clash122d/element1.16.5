// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.confirmable.velocity;

import java.time.Duration;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.scheduler.ScheduledTask;
import com.velocitypowered.api.proxy.Player;

public class ConfirmRequest
{
    Player sender;
    String required;
    long timeToExpire;
    ScheduledTask expiredTask;
    Runnable onSuccess;
    Runnable onExpired;
    
    public ConfirmRequest(final Player sender, final String required, final long millisToExpire) {
        this.expiredTask = null;
        this.onSuccess = null;
        this.onExpired = null;
        this.sender = sender;
        this.required = required;
        this.timeToExpire = millisToExpire;
    }
    
    public void startTimer(final ProxyServer server, final Object plugin) {
        this.expiredTask = server.getScheduler().buildTask(plugin, () -> {
            if (this.onExpired != null) {
                this.onExpired.run();
            }
            ConfirmAPI.requests.remove(this.sender, this);
        }).delay(Duration.ofMillis(this.timeToExpire)).schedule();
    }
    
    public void stopTimer() {
        this.expiredTask.cancel();
    }
}
