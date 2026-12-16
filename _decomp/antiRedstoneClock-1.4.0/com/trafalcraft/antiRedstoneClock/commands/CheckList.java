// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.commands;

import net.md_5.bungee.api.chat.BaseComponent;
import java.util.Iterator;
import java.util.Collection;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Location;
import com.trafalcraft.antiRedstoneClock.util.Msg;
import com.trafalcraft.antiRedstoneClock.object.RedstoneClockController;
import com.trafalcraft.antiRedstoneClock.Main;
import com.trafalcraft.antiRedstoneClock.util.CheckTPS;
import org.bukkit.command.CommandSender;

public class CheckList
{
    private static final CheckList ourInstance;
    
    public static CheckList getInstance() {
        return CheckList.ourInstance;
    }
    
    private CheckList() {
    }
    
    public void performCMD(final CommandSender sender, final String... args) {
        try {
            int page = 1;
            if (args.length > 1) {
                page = Integer.parseInt(args[1]);
                if (page == -1) {
                    sender.sendMessage("§2TPS is " + CheckTPS.isTpsOK() + " §4TPS:" + CheckTPS.getTPS() + " §emin" + Main.getInstance().getConfig().getInt("checkTPS.minimumTPS") + " §amax" + Main.getInstance().getConfig().getInt("checkTPS.maximumTPS"));
                    return;
                }
            }
            final Collection<Location> allLocation = RedstoneClockController.getAllLoc();
            final int totalPage = (int)Math.ceil(allLocation.size() / 5.0);
            sender.sendMessage(Msg.RED_STONE_CLOCK_LIST_HEADER.toString().replace("$page", "(" + page + "/" + totalPage + ")"));
            int i = 1;
            final int minElements = 5 * (page - 1);
            final int maxElements = 5 * page;
            final String teleportCMD = Main.getInstance().getConfig().getString("teleportCMD", "tp $x $y $z");
            final int maxPulses = Main.getInstance().getConfig().getInt("MaxPulses");
            for (final Location loc : allLocation) {
                if (i > minElements && i <= maxElements) {
                    final int clock = RedstoneClockController.getRedstoneClock(loc).getNumberOfClock();
                    String color = "§2";
                    if (clock > maxPulses * 0.75) {
                        color = "§4";
                    }
                    else if (clock > maxPulses * 0.5) {
                        color = "§e";
                    }
                    else if (clock > maxPulses * 0.25) {
                        color = "§a";
                    }
                    final TextComponent textComponent = new TextComponent(color + "RedStoneClock> §fWorld:" + loc.getWorld().getName() + ",X:" + loc.getX() + ",Y:" + loc.getY() + ",Z:" + loc.getZ() + " b:" + clock + "/" + maxPulses);
                    textComponent.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/" + teleportCMD.replace("$x", String.format("%.0f", loc.getX())).replace("$y", String.format("%.0f", loc.getY())).replace("$z", String.format("%.0f", loc.getZ())).replace("$world", loc.getWorld().getName()).replace("$player", sender.getName())));
                    textComponent.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Click to teleport you to the redstoneclock").create()));
                    this.sendFormatedMessageToPlayer(sender, textComponent);
                }
                ++i;
            }
            sender.sendMessage(Msg.RED_STONE_CLOCK_LIST_FOOTER.toString());
        }
        catch (final NumberFormatException e) {
            sender.sendMessage(Msg.COMMAND_USE.toString().replace("$command", "checkList <number>"));
        }
    }
    
    private void sendFormatedMessageToPlayer(final CommandSender sender, final TextComponent textComponent) {
        try {
            sender.getClass().getDeclaredMethod("spigot", (Class<?>[])new Class[0]);
            sender.spigot().sendMessage((BaseComponent)textComponent);
        }
        catch (final NoSuchMethodException e) {
            sender.sendMessage(textComponent.getText());
        }
    }
    
    static {
        ourInstance = new CheckList();
    }
}
