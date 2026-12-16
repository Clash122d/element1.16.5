// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import me.jet315.antiafkpro.libs.com.connorlinfoot.titleapi.TitleAPI;
import me.jet315.antiafkpro.reflection.MinecraftVersion;
import me.jet315.antiafkpro.reflection.ReflectionUtils;
import me.jet315.antiafkpro.utils.Utils;
import org.bukkit.entity.Player;
import me.jet315.antiafkpro.manager.AFKPlayer;

public class TitleAction extends Action
{
    public TitleAction(final ActionType actionType, final String s) {
        super(actionType, s);
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        final Player player = afkPlayer.getPlayer();
        final String[] split = this.getActionArgument(afkPlayer).split(";");
        String actionArgument = this.getActionArgument(afkPlayer);
        String s = " ";
        if (split.length > 1) {
            actionArgument = split[0];
            s = split[1];
        }
        this.sendTitle(player, 15, 50, 20, actionArgument, s);
        return true;
    }
    
    private void sendTitle(final Player player, final int i, final int j, final int k, String s, String s2) {
        s = Utils.translateColorCodes(s);
        s = s.replaceAll("%PLAYER%", player.getDisplayName());
        s2 = Utils.translateColorCodes(s2);
        s2 = s2.replaceAll("%PLAYER%", player.getDisplayName());
        if (ReflectionUtils.mcVersion == MinecraftVersion.MC1_13 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_14 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_15 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_16 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_17 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_18 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_19 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_20 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_21) {
            player.sendTitle(s, s2, i, j, k);
            return;
        }
        if (ReflectionUtils.mcVersion == MinecraftVersion.MC1_12 || ReflectionUtils.mcVersion == MinecraftVersion.MC1_11) {
            player.sendTitle(s, s2);
            return;
        }
        TitleAPI.sendTitle(player, i, j, k, s, s2);
    }
    
    private void sendPacket(final Player obj, final Object o) {
        try {
            final Object invoke = obj.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(obj, new Object[0]);
            final Object value = invoke.getClass().getField("playerConnection").get(invoke);
            value.getClass().getMethod("sendPacket", ReflectionUtils.getClass("Packet")).invoke(value, o);
        }
        catch (final Exception ex) {}
    }
}
