// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.GameMode;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import java.util.HashMap;

public class ExpBar
{
    static HashMap<String, Integer> Player_Task_id;
    static HashMap<String, Integer> Player_seconds;
    static HashMap<String, Float> Old_Player_Exp;
    static HashMap<String, Integer> Old_Player_Level;
    
    static {
        ExpBar.Player_Task_id = new HashMap<String, Integer>();
        ExpBar.Player_seconds = new HashMap<String, Integer>();
        ExpBar.Old_Player_Exp = new HashMap<String, Float>();
        ExpBar.Old_Player_Level = new HashMap<String, Integer>();
    }
    
    public static void launch(final Player player, final int initial_seconds) {
        Restore(player);
        if (ExpBar.Old_Player_Exp.containsKey(player.getName())) {
            player.setExp((float)ExpBar.Old_Player_Exp.get(player.getName()));
        }
        if (ExpBar.Old_Player_Level.containsKey(player.getName())) {
            player.setLevel((int)ExpBar.Old_Player_Level.get(player.getName()));
        }
        ExpBar.Old_Player_Exp.put(player.getName(), player.getExp());
        ExpBar.Old_Player_Level.put(player.getName(), player.getLevel());
        player.setExp(0.99f);
        player.setLevel(initial_seconds);
        ExpBar.Player_seconds.put(player.getName(), initial_seconds);
        final int task_id = Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                int count = ExpBar.Player_seconds.get(player.getName());
                --count;
                ExpBar.Player_seconds.put(player.getName(), count);
                final float exp = player.getExp();
                final float remove = 1.0f / initial_seconds;
                final float newExp = exp - remove;
                player.setExp(newExp);
                player.setLevel(count);
                if (player.getGameMode().equals((Object)GameMode.CREATIVE) || player.getGameMode().equals((Object)GameMode.SPECTATOR)) {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§0[§eExp§6Bar§0] §b" + count);
                }
                if (newExp <= 0.0f) {
                    ExpBar.Restore(player);
                    ExpBar.Player_seconds.remove(player.getName());
                }
            }
        }, 0L, 20L);
        ExpBar.Player_Task_id.put(player.getName(), task_id);
    }
    
    public static void Restore(final Player player) {
        if (ExpBar.Old_Player_Exp.containsKey(player.getName())) {
            player.setExp((float)ExpBar.Old_Player_Exp.get(player.getName()));
            ExpBar.Old_Player_Exp.remove(player.getName());
        }
        if (ExpBar.Old_Player_Level.containsKey(player.getName())) {
            player.setLevel((int)ExpBar.Old_Player_Level.get(player.getName()));
            ExpBar.Old_Player_Level.remove(player.getName());
        }
        if (ExpBar.Player_Task_id.containsKey(player.getName())) {
            Main.instance.getServer().getScheduler().cancelTask((int)ExpBar.Player_Task_id.get(player.getName()));
            ExpBar.Player_Task_id.remove(player.getName());
        }
    }
}
