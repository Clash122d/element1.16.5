// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.command.level1;

import java.util.UUID;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.command.SubCommand;

public class CpuTestCommand extends SubCommand
{
    public CpuTestCommand() {
        super("cputest", "tab.cputest");
    }
    
    @Override
    public void execute(final TabPlayer sender, final String[] args) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                CpuTestCommand.this.sendMessage(sender, "&9Performing CPU test");
                final long time = System.currentTimeMillis();
                CpuTestCommand.this.test();
                CpuTestCommand.this.sendMessage(sender, "&9Task took &6" + (System.currentTimeMillis() - time) + "ms &9to process");
            }
        }).start();
    }
    
    public void test() {
        String test = UUID.randomUUID().toString();
        int i = 0;
        while (i < 100000000) {
            ++i;
            if (test.contains("test")) {
                test = "x";
            }
        }
    }
}
