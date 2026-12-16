// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.TimerTask;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.Timer;

public class FutureProgressListener implements Runnable
{
    private static final Timer timer;
    private static final int MESSAGE_DELAY = 1000;
    private static final int MESSAGE_PERIOD = 10000;
    private final MessageTimerTask task;
    
    @Deprecated
    public FutureProgressListener(final Actor sender, final String message) {
        this(sender, TextComponent.of(message));
    }
    
    public FutureProgressListener(final Actor sender, final Component message) {
        this(sender, message, null);
    }
    
    public FutureProgressListener(final Actor sender, final Component message, @Nullable final Component workingMessage) {
        Preconditions.checkNotNull((Object)sender);
        Preconditions.checkNotNull((Object)message);
        this.task = new MessageTimerTask(sender, message, workingMessage);
        FutureProgressListener.timer.scheduleAtFixedRate(this.task, 1000L, 10000L);
    }
    
    @Override
    public void run() {
        this.task.cancel();
    }
    
    @Deprecated
    public static void addProgressListener(final ListenableFuture<?> future, final Actor sender, final String message) {
        addProgressListener(future, sender, TextComponent.of(message));
    }
    
    public static void addProgressListener(final ListenableFuture<?> future, final Actor sender, final Component message) {
        future.addListener((Runnable)new FutureProgressListener(sender, message), MoreExecutors.directExecutor());
    }
    
    public static void addProgressListener(final ListenableFuture<?> future, final Actor sender, final Component message, final Component workingMessage) {
        future.addListener((Runnable)new FutureProgressListener(sender, message, workingMessage), MoreExecutors.directExecutor());
    }
    
    static {
        timer = new Timer();
    }
}
