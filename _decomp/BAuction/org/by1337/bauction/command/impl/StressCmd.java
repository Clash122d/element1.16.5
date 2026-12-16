// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.scheduler.BukkitRunnable;
import org.by1337.bauction.test.FakePlayer;
import org.by1337.bauction.Main;
import org.by1337.bauction.util.time.TimeCounter;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentIntegerAllowedMath;
import java.util.List;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class StressCmd extends Command<CommandSender>
{
    public StressCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.admin.debug.stress"));
        this.argument((Argument)new ArgumentIntegerAllowedMath("count", (List)List.of("[count]")));
        this.argument((Argument)new ArgumentIntegerAllowedMath("repeat", (List)List.of("[repeat]")));
        this.argument((Argument)new ArgumentIntegerAllowedMath("cd", (List)List.of("[cd]")));
        this.argument((Argument)new ArgumentIntegerAllowedMath("limit", (List)List.of("[limit]")));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) {
        final int count = (int)args.getOrDefault((Object)"count", (Object)1);
        final int repeat = (int)args.getOrDefault((Object)"repeat", (Object)1);
        final int cd = (int)args.getOrDefault((Object)"cd", (Object)1);
        final int limit = (int)args.getOrDefault((Object)"limit", (Object)Integer.MAX_VALUE);
        final TimeCounter timeCounter = new TimeCounter();
        final FakePlayer fakePlayer = new FakePlayer(Main.getStorage(), limit);
        new BukkitRunnable() {
            int x = 0;
            List<Long> list = new ArrayList<Long>();
            
            public void run() {
                timeCounter.reset();
                ++this.x;
                for (int i = 0; i < count; ++i) {
                    fakePlayer.randomAction();
                }
                final long time = timeCounter.getTime();
                Main.getMessage().sendMsg(sender, "Completed in %s ms. %s", new Object[] { time, this.x });
                this.list.add(time);
                if (this.x >= repeat) {
                    long l = 0L;
                    for (final Long l2 : this.list) {
                        l += l2;
                    }
                    l /= this.list.size();
                    final String s = String.format("Deals per second: %s. Average duration: %s ms. Total deals made: %s. Items on auction: %s.", count * (20 / cd), l, count * repeat, Main.getStorage().getSellItemsSize());
                    Main.getMessage().logger(s);
                    Main.getMessage().sendMsg(sender, s);
                    this.cancel();
                }
            }
        }.runTaskTimerAsynchronously(Main.getInstance(), 0L, (long)cd);
    }
}
