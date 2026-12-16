// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.objects;

import java.util.Iterator;
import me.onlyfire.firefreeze.utils.ColorUtil;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.entity.Player;
import java.util.List;

public class FreezeHistory
{
    private List<String> staff;
    private List<String> time;
    private String player;
    
    public FreezeHistory(final List<String> staff, final List<String> time, final String player) {
        this.staff = staff;
        this.time = time;
        this.player = player;
    }
    
    public void sendTo(final Player sender) {
        if (!this.staff.isEmpty() && !this.time.isEmpty()) {
            int i = 0;
            sender.sendMessage(ColorUtil.colorizePAPI(sender, Firefreeze.getInstance().getMessagesFile().getString("freeze_history.has_history").replace("{PLAYER}", this.player).replace("{ENTRIES}", String.valueOf(this.staff.size()))));
            for (final String header : Firefreeze.getInstance().getMessagesFile().getStringList("freeze_history.header")) {
                sender.sendMessage(ColorUtil.colorizePAPI(sender, header));
            }
            while (i < this.staff.size() && i < this.time.size()) {
                sender.sendMessage(ColorUtil.colorizePAPI(sender, Firefreeze.getInstance().getMessagesFile().getString("freeze_history.history").replace("{STAFF}", String.valueOf(this.staff.get(i))).replace("{TIME}", String.valueOf(this.time.get(i)))));
                ++i;
            }
            for (final String footer : Firefreeze.getInstance().getMessagesFile().getStringList("freeze_history.footer")) {
                sender.sendMessage(ColorUtil.colorizePAPI(sender, footer));
            }
        }
        else {
            sender.sendMessage(ColorUtil.colorizePAPI(sender, Firefreeze.getInstance().getMessagesFile().getString("freeze_history.no_history").replace("{PLAYER}", this.player)));
        }
    }
}
