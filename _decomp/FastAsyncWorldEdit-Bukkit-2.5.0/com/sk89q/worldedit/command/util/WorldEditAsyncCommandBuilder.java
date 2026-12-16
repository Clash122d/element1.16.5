// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import com.sk89q.worldedit.WorldEdit;
import java.util.Objects;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.concurrent.Callable;
import com.sk89q.worldedit.extension.platform.Actor;

public final class WorldEditAsyncCommandBuilder
{
    private WorldEditAsyncCommandBuilder() {
    }
    
    @Deprecated
    public static void createAndSendMessage(final Actor actor, final Callable<Component> task, @Nullable final String desc) {
        createAndSendMessage(actor, task, (desc != null) ? TextComponent.of(desc) : null);
    }
    
    public static void createAndSendMessage(final Actor actor, final Callable<Component> task, @Nullable final Component desc) {
        final AsyncCommandBuilder<Component> builder = AsyncCommandBuilder.wrap(task, actor);
        if (desc != null) {
            builder.setDelayMessage(desc);
        }
        final AsyncCommandBuilder<Component> asyncCommandBuilder = builder;
        final String message = null;
        Objects.requireNonNull(actor);
        asyncCommandBuilder.onSuccess(message, actor::printInfo).onFailure((String)null, WorldEdit.getInstance().getPlatformManager().getPlatformCommandManager().getExceptionConverter()).buildAndExec(WorldEdit.getInstance().getExecutorService());
    }
}
