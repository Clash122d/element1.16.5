// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import io.netty.util.Timeout;
import io.netty.util.TimerTask;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.BaseStatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import java.util.concurrent.atomic.AtomicReference;
import org.slf4j.Logger;

public abstract class QueueTransferTask
{
    private static final Logger log;
    private volatile int usage;
    private final AtomicReference<TimeoutTask> lastTimeout;
    private final ServiceManager serviceManager;
    private int messageListenerId;
    private int statusListenerId;
    
    public QueueTransferTask(final ServiceManager serviceManager) {
        this.usage = 1;
        this.lastTimeout = new AtomicReference<TimeoutTask>();
        this.serviceManager = serviceManager;
    }
    
    public void incUsage() {
        ++this.usage;
    }
    
    public int decUsage() {
        return --this.usage;
    }
    
    public void start() {
        final RTopic schedulerTopic = this.getTopic();
        this.statusListenerId = schedulerTopic.addListener(new BaseStatusListener() {
            @Override
            public void onSubscribe(final String channel) {
                QueueTransferTask.this.pushTask();
            }
        });
        this.messageListenerId = schedulerTopic.addListener(Long.class, new MessageListener<Long>() {
            @Override
            public void onMessage(final CharSequence channel, final Long startTime) {
                QueueTransferTask.this.scheduleTask(startTime);
            }
        });
    }
    
    public void stop() {
        final RTopic schedulerTopic = this.getTopic();
        schedulerTopic.removeListener(this.messageListenerId, this.statusListenerId);
        final TimeoutTask oldTimeout = this.lastTimeout.get();
        if (oldTimeout != null) {
            oldTimeout.getTask().cancel();
        }
    }
    
    private void scheduleTask(final Long startTime) {
        if (this.usage == 0) {
            return;
        }
        if (startTime == null) {
            return;
        }
        final TimeoutTask oldTimeout = this.lastTimeout.get();
        if (oldTimeout != null) {
            oldTimeout.getTask().cancel();
        }
        final long delay = startTime - System.currentTimeMillis();
        if (delay > 10L) {
            final Timeout timeout = this.serviceManager.newTimeout((TimerTask)new TimerTask() {
                public void run(final Timeout timeout) throws Exception {
                    QueueTransferTask.this.pushTask();
                    final TimeoutTask currentTimeout = QueueTransferTask.this.lastTimeout.get();
                    if (currentTimeout.getTask() == timeout) {
                        QueueTransferTask.this.lastTimeout.compareAndSet(currentTimeout, null);
                    }
                }
            }, delay, TimeUnit.MILLISECONDS);
            this.lastTimeout.compareAndSet(oldTimeout, new TimeoutTask(startTime, timeout));
        }
        else {
            this.pushTask();
        }
    }
    
    protected abstract RTopic getTopic();
    
    protected abstract RFuture<Long> pushTaskAsync();
    
    private void pushTask() {
        if (this.usage == 0) {
            return;
        }
        final RFuture<Long> startTimeFuture = this.pushTaskAsync();
        startTimeFuture.whenComplete((res, e) -> {
            if (e != null) {
                if (!this.serviceManager.isShuttingDown(e)) {
                    QueueTransferTask.log.error(e.getMessage(), e);
                    this.scheduleTask(System.currentTimeMillis() + 5000L);
                }
            }
            else if (res != null) {
                this.scheduleTask(res);
            }
        });
    }
    
    static {
        log = LoggerFactory.getLogger((Class)QueueTransferTask.class);
    }
    
    public static class TimeoutTask
    {
        private final long startTime;
        private final Timeout task;
        
        public TimeoutTask(final long startTime, final Timeout task) {
            this.startTime = startTime;
            this.task = task;
        }
        
        public long getStartTime() {
            return this.startTime;
        }
        
        public Timeout getTask() {
            return this.task;
        }
    }
}
