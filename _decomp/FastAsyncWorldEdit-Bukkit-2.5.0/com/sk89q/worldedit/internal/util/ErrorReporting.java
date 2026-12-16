// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.util;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.google.common.base.Throwables;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.extension.platform.Actor;

public class ErrorReporting
{
    private ErrorReporting() {
    }
    
    public static void trigger(final Actor actor, final Throwable error) {
        actor.printError(Caption.of("worldedit.command.error.report", new Object[0]));
        TextComponent.Builder errorBuilder = TextComponent.builder(error.getClass().getName() + ": " + error.getMessage());
        if (actor.hasPermission("worldedit.error.detailed")) {
            errorBuilder = ((ComponentBuilder<C, TextComponent.Builder>)errorBuilder).hoverEvent(HoverEvent.showText(TextComponent.of(Throwables.getStackTraceAsString(error))));
        }
        actor.print(((ComponentBuilder<Component, B>)errorBuilder).build());
    }
}
