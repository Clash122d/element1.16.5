// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands.debug;

import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import java.time.format.DateTimeFormatter;
import java.time.ZoneOffset;
import java.time.LocalDateTime;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Time extends SubCommand
{
    public Time() {
        super("time", Collections.emptyList(), null, "Shows the current time");
        this.setShowInTabComplete(false);
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        sender.sendMessage(Component.text(LocalDateTime.now().atOffset(ZoneOffset.UTC).format(DateTimeFormatter.RFC_1123_DATE_TIME)));
    }
}
