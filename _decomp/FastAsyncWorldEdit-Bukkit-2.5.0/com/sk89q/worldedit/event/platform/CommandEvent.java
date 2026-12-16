// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event.platform;

import com.sk89q.worldedit.extension.platform.PlatformCommandManager;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.event.AbstractCancellable;

public class CommandEvent extends AbstractCancellable
{
    private final Actor actor;
    private final String arguments;
    @Nullable
    private final EditSession session;
    
    public CommandEvent(final Actor actor, final String arguments) {
        Preconditions.checkNotNull((Object)actor);
        Preconditions.checkNotNull((Object)arguments);
        this.actor = actor;
        this.arguments = arguments;
        this.session = null;
    }
    
    public CommandEvent(final Actor actor, final String arguments, @Nullable final EditSession editSession) {
        Preconditions.checkNotNull((Object)actor);
        Preconditions.checkNotNull((Object)arguments);
        this.actor = actor;
        this.arguments = arguments;
        this.session = editSession;
    }
    
    @Nullable
    public EditSession getSession() {
        return this.session;
    }
    
    public Actor getActor() {
        return this.actor;
    }
    
    public String getArguments() {
        return this.arguments;
    }
    
    @Override
    public boolean call() {
        PlatformCommandManager.getInstance().handleCommandOnCurrentThread(this);
        return true;
    }
}
