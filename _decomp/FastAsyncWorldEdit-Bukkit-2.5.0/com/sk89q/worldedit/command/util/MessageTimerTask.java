// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.TimerTask;

public class MessageTimerTask extends TimerTask
{
    private final Actor sender;
    private final Component message;
    @Nullable
    private final Component workingMessage;
    private boolean hasRunBefore;
    
    @Deprecated
    MessageTimerTask(final Actor sender, final String message) {
        this(sender, TextComponent.of(message), null);
    }
    
    MessageTimerTask(final Actor sender, final Component message, @Nullable final Component workingMessage) {
        this.hasRunBefore = false;
        Preconditions.checkNotNull((Object)sender);
        Preconditions.checkNotNull((Object)message);
        this.sender = sender;
        this.message = message;
        this.workingMessage = workingMessage;
    }
    
    @Override
    public void run() {
        if (!this.hasRunBefore) {
            this.sender.printDebug(this.message);
            this.hasRunBefore = true;
        }
        else if (this.workingMessage != null) {
            this.sender.printDebug(this.workingMessage);
        }
        else {
            this.cancel();
        }
    }
}
