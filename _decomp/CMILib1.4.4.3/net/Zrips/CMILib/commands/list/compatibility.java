// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.commands.list;

import net.Zrips.CMILib.commands.CAnnotation;
import net.Zrips.CMILib.Reflections;
import net.Zrips.CMILib.BossBar.BossBarInfo;
import com.Zrips.CMI.CMI;
import net.Zrips.CMILib.Effects.CMIEffect;
import net.Zrips.CMILib.Effects.CMIEffectManager;
import net.Zrips.CMILib.Scoreboards.CMIScoreboard;
import java.util.Arrays;
import net.Zrips.CMILib.ActionBar.CMIActionBar;
import net.Zrips.CMILib.TitleMessages.CMITitleMessage;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import net.Zrips.CMILib.Messages.CMIMessages;
import net.Zrips.CMILib.NBT.CMINBT;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.Container.CMIServerProperties;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.Container.CMICommandSender;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import net.Zrips.CMILib.commands.Cmd;

public class compatibility implements Cmd
{
    @Override
    public void getExtra(final ConfigReader c) {
    }
    
    @CAnnotation(info = "&eTest compatibility", regVar = { 0 }, consoleVar = { -666 }, hidden = true)
    @Override
    public Boolean perform(final CMILib plugin, final CMICommandSender sender, final String[] args) {
        final Reflections ref = plugin.getReflectionManager();
        final RawMessage raw = new RawMessage();
        raw.addText("test");
        ref.textToIChatBaseComponent(raw.getRaw());
        ref.getCurrentTick();
        ref.setServerProperties(CMIServerProperties.motd, Bukkit.getServer().getMotd(), true);
        CMINBT.isNBTSimilar(CMIMaterial.STONE.newItemStack(), CMIMaterial.STONE.newItemStack());
        CMINBT.HideFlag(CMIMaterial.STONE.newItemStack(), 2);
        CMINBT.toJson(CMIMaterial.STONE.newItemStack());
        final CMINBT nbt = new CMINBT(CMIMaterial.DIAMOND_SWORD.newItemStack());
        nbt.setBoolean("boolTest", true);
        if (!nbt.getBoolean("boolTest")) {
            CMIMessages.consoleMessage("Error boolTest");
        }
        nbt.setByte("byteTest", (Byte)1);
        if (nbt.getByte("byteTest") != 1) {
            CMIMessages.consoleMessage("Error byteTest");
        }
        nbt.setInt("intTest", 1);
        if (nbt.getInt("intTest") != 1) {
            CMIMessages.consoleMessage("Error intTest");
        }
        nbt.setLong("longTest", 1L);
        if (nbt.getLong("longTest") != 1L) {
            CMIMessages.consoleMessage("Error longTest");
        }
        nbt.setShort("shortTest", (Short)1);
        if (nbt.getShort("shortTest") != 1) {
            CMIMessages.consoleMessage("Error shortTest");
        }
        final ItemStack item = (ItemStack)nbt.setString("stringTest", "test");
        if (!nbt.getString("stringTest").equals("test")) {
            CMIMessages.consoleMessage("Error stringTest");
        }
        final Player player = Bukkit.getOnlinePlayers().iterator().next();
        ref.getProfile(player);
        ref.getCraftPlayer(player);
        ref.getPlayerHandle(player);
        ref.getPlayerConnection(player);
        ref.getTileEntityAt(player.getLocation().clone().add(0.0, -1.0, 0.0));
        final CMINBT blockNBT = new CMINBT(player.getLocation().clone().add(0.0, -1.0, 0.0).getBlock());
        final CMINBT entityNBT = new CMINBT((Entity)player);
        nbt.getKeys();
        CMITitleMessage.send(player, "Title", "SubTitle");
        CMIActionBar.send(player, "Action bar Test");
        CMIScoreboard.show(player, "Top line", Arrays.asList("first", "second"), 2);
        plugin.getReflectionManager().playEffect(player, player.getEyeLocation(), new CMIEffect(CMIEffectManager.CMIParticle.COLOURED_DUST));
        final RawMessage rm = new RawMessage();
        rm.addText("Active container ID: " + plugin.getReflectionManager().getActiveContainerId(player));
        rm.addHover("Hover text");
        rm.show(player);
        try {
            CMI.getInstance().getReflectionManager().changePlayerLimit(Bukkit.getMaxPlayers());
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        try {
            CMI.getInstance().getNMS().showResurection(player);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        try {
            CMI.getInstance().getNMS().updateExpBar(player);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        final BossBarInfo bossbar = new BossBarInfo(player, "Compatibility");
        bossbar.setTitleOfBar("Test");
        bossbar.setPercentage(0.33);
        plugin.getBossBarManager().Show(bossbar);
        return true;
    }
}
