// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.paper;

import net.skinsrestorer.shadow.javax.inject.Inject;
import org.bukkit.event.EventHandler;
import java.util.List;
import java.util.Arrays;
import com.destroystokyo.paper.event.server.AsyncTabCompleteEvent;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.function.Function;
import org.bukkit.command.CommandSender;
import net.skinsrestorer.shared.commands.library.SRRegisterPayload;
import org.bukkit.event.Listener;

public class PaperTabCompleteEvent implements Listener
{
    private final SRRegisterPayload<CommandSender> payload;
    private final Function<CommandSender, SRCommandSender> senderMapper;
    
    @EventHandler(ignoreCancelled = true)
    public void onAsyncTabComplete(final AsyncTabCompleteEvent event) {
        if (!event.isCommand() || event.isHandled() || event.getBuffer().isEmpty()) {
            return;
        }
        String buffer = event.getBuffer();
        if (buffer.charAt(0) == '/') {
            buffer = buffer.substring(1);
        }
        final String[] args = buffer.split(" ");
        if (args.length == 0) {
            return;
        }
        final String command = args[0];
        if (!command.equals(this.payload.meta().rootName()) && !Arrays.asList(this.payload.meta().aliases()).contains(command)) {
            return;
        }
        event.setHandled(true);
        event.setCompletions((List)this.payload.executor().tabComplete(this.senderMapper.apply(event.getSender()), buffer).join());
    }
    
    @Inject
    public PaperTabCompleteEvent(final SRRegisterPayload<CommandSender> payload, final Function<CommandSender, SRCommandSender> senderMapper) {
        this.payload = payload;
        this.senderMapper = senderMapper;
    }
}
