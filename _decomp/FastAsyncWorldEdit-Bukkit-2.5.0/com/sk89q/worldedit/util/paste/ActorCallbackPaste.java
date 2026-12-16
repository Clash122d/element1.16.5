// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.paste;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import java.net.URL;
import java.util.concurrent.Callable;
import com.sk89q.worldedit.internal.command.exception.ExceptionConverter;
import com.sk89q.worldedit.command.util.AsyncCommandBuilder;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.util.task.Supervisor;

public final class ActorCallbackPaste
{
    private static final Paster paster;
    
    private ActorCallbackPaste() {
    }
    
    @Deprecated
    public static void pastebin(final Supervisor supervisor, final Actor sender, final String content, final String successMessage) {
        final Callable<URL> task = ActorCallbackPaste.paster.paste(content);
        AsyncCommandBuilder.wrap(task, sender).registerWithSupervisor(supervisor, "Submitting content to a pastebin service.").sendMessageAfterDelay("(Please wait... sending output to pastebin...)").onSuccess((String)null, url -> sender.print(String.format(successMessage, url))).onFailure("Failed to submit paste", null).buildAndExec(Pasters.getExecutor());
    }
    
    public static void pastebin(final Supervisor supervisor, final Actor sender, final String content, final TranslatableComponent.Builder successMessage) {
        final Callable<URL> task = ActorCallbackPaste.paster.paste(content);
        AsyncCommandBuilder.wrap(task, sender).registerWithSupervisor(supervisor, "Submitting content to a pastebin service.").setDelayMessage(Caption.of("worldedit.pastebin.uploading", new Object[0])).onSuccess((String)null, url -> sender.printInfo(((ComponentBuilder<Component, B>)successMessage.args(TextComponent.of(url.toString()))).build())).onFailure("Failed to submit paste", null).buildAndExec(Pasters.getExecutor());
    }
    
    static {
        paster = new EngineHubPaste();
    }
}
