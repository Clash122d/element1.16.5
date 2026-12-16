// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform;

import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.Component;
import ru.cwcode.commands.paperplatform.executor.Executor;

public class PrintArguments extends Executor
{
    @Override
    public void executeForPlayer() {
        for (int i = 0; this.isPresent(i); ++i) {
            this.sender().sendMessage(this.arg(i).toComponent(this.getCommand().getRootCommand().getColorScheme(), true).append(Component.text(": " + this.argS(i))).hoverEvent((HoverEventSource<?>)HoverEvent.showText(Component.text(this.arg(i).getClass().getSimpleName()))));
        }
    }
}
