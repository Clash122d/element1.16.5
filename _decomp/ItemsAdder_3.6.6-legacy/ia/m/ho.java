// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import dev.lone.LoneLibs.nbt.nbtapi.NBTTileEntity;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import dev.lone.itemsadder.a;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import dev.lone.itemsadder.Main;

public class hO extends iw
{
    public hO() {
        Main.bs("iablock").setExecutor((CommandExecutor)this);
    }
    
    @Override
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!this.a(commandSender, command)) {
            return true;
        }
        if (!(commandSender instanceof Player)) {
            ru.dV(Main.Ax.dR("command-ingame-only"));
            return true;
        }
        final Player player = (Player)commandSender;
        if (!a.b((CommandSender)player, "ia.admin.iablock")) {
            return true;
        }
        final Block bh = mW.bh(player);
        if (bh == null || bh.getType() == Material.AIR) {
            return true;
        }
        final di b = G.k().b(bh);
        if (!b.isCustomBlock(bh)) {
            if (b.P(bh)) {
                final String y = b.Y(bh);
                if (y != null) {
                    player.sendMessage(ChatColor.AQUA + "Crop Seed: " + y);
                }
                final Integer ac = b.ac(bh);
                if (ac != null) {
                    player.sendMessage(ChatColor.AQUA + "Fire Age: " + ac);
                }
            }
            else {
                player.sendMessage("" + ChatColor.AQUA + bh.getType());
            }
        }
        else {
            final String w = b.W(bh);
            final eY ey = (eY)G.k().n(w);
            if (ey == null) {
                if (G.k().aK.containsKey(w)) {
                    player.sendMessage(ChatColor.AQUA + "Type: " + w + ChatColor.DARK_GRAY + " (liquid)");
                }
                else {
                    player.sendMessage(ChatColor.AQUA + "Type: " + w + ChatColor.DARK_GRAY + " (removed from IA configs)");
                }
            }
            else {
                player.sendMessage(ChatColor.AQUA + "Type: " + ey.getNamespacedID());
                player.sendMessage(ChatColor.AQUA + "Chunk: " + bh.getChunk().getX() + ", " + bh.getChunk().getZ());
                if (bh.getType() == Material.FIRE && b.P(bh)) {
                    final Integer ac2 = b.ac(bh);
                    if (ac2 != null) {
                        player.sendMessage(ChatColor.AQUA + "Fire age: " + ac2);
                    }
                }
            }
        }
        if (jr.aS(bh)) {
            final String string = new NBTTileEntity(bh.getState()).toString();
            if (string.length() > 700) {
                player.sendMessage("NBT: " + ChatColor.GRAY + "Please read the server console, message is too long!");
            }
            else {
                player.sendMessage("NBT: " + string);
            }
            System.out.println(string);
        }
        return true;
    }
}
