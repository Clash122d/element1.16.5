// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder;

import ia.m.ru;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ia.m.fN;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.Bukkit;
import ia.m.aX;
import org.bukkit.entity.HumanEntity;

public class a
{
    public static String AE;
    public static final String AF = "ia.user.ia";
    public static final String AG = "ia.user.ia.categories";
    public static final String AH = "ia.user.ia.categories.others";
    public static String AI;
    public static final String AJ = "ia.user.iarecipe";
    public static final String AK = "ia.user.iarecipe.others";
    private static final String AL = "ia.user.recipe.";
    private static final String AM = "ia.user.ia.seeitem.";
    private static final String AN = "ia.user.ia.seeitem.*";
    private static final String AO = "ia.user.block.break.";
    private static final String AP = "ia.user.block.place.";
    private static final String AQ = "ia.user.furniture.break.";
    private static final String AR = "ia.user.furniture.place.";
    public static final String AS = "ia.user.image.chat";
    public static final String AT = "ia.user.image.command";
    public static final String AU = "ia.user.image.sign";
    public static final String AV = "ia.user.image.book";
    public static final String AW = "ia.user.image.anvil";
    public static final String AX = "ia.user.image.gui";
    public static final String AY = "ia.user.image.hints";
    private static final String AZ = "ia.user.image.use.";
    public static final String Ba = "ia.user.iatexture";
    public static final String Bb = "ia.user.iatexture.all";
    public static final String Bc = "ia.user.ia.search";
    public static final String Bd = "ia.user.text_effect.use.";
    public static final String Be = "ia.user.text_effect.chat";
    public static final String Bf = "ia.user.text_effect.command";
    public static final String Bg = "ia.user.text_effect.sign";
    public static final String Bh = "ia.user.text_effect.book";
    public static final String Bi = "ia.user.text_effect.anvil";
    public static final String Bj = "ia.admin.iaget";
    public static final String Bk = "ia.admin.iagive";
    public static final String Bl = "ia.admin.iaremove";
    public static final String Bm = "ia.admin.iatag";
    public static final String Bn = "ia.admin.iarepair";
    public static final String Bo = "ia.admin.iadurability";
    public static final String Bp = "ia.admin.iablock";
    public static final String Bq = "ia.admin.ialiquid";
    public static final String Br = "ia.admin.iareload";
    public static final String Bs = "ia.admin.iazip";
    public static String Bt;
    public static final String Bu = "ia.admin.iaplayerstat.read";
    public static final String Bv = "ia.admin.iaplayerstat.write";
    public static final String Bw = "ia.admin.iainfo";
    public static final String Bx = "ia.admin.iakill";
    public static final String By = "ia.admin.iasummon";
    public static final String Bz = "ia.admin.iaspawntree";
    public static final String BA = "ia.admin.iacolor.others";
    public static String BB;
    public static final String BC = "ia.resourcepack.bypasskick";
    public static final String BD = "ia.admin.bypassblockplaceloot";
    public static final String BE = "ia.user.iaemote.others";
    private static final String BF = "ia.user.iaemote.use.";
    private static final String BG = "ia.user.hud.show.";
    private static final String BH = "ia.user.hud.bypass.triggers.";
    private static final String BI = "ia.user.hud.bypass.commands.";
    private static final String BJ = "ia.user.hud.bypass.api.";
    
    public static boolean a(final HumanEntity humanEntity, final aX ax) {
        return humanEntity.hasPermission("ia.user.hud.show.*") || humanEntity.hasPermission("ia.user.hud.show." + ax.getNamespacedID());
    }
    
    public static boolean a(final HumanEntity humanEntity, final aX ax, final c c) {
        return a(humanEntity, ax, c, false);
    }
    
    public static boolean a(final HumanEntity humanEntity, final aX ax, final c c, final boolean b) {
        if (b) {
            switch (b.BK[c.ordinal()]) {
                case 1: {
                    return humanEntity.hasPermission("ia.user.hud.bypass.triggers.*") || humanEntity.hasPermission("ia.user.hud.bypass.triggers." + ax.getNamespacedID());
                }
                case 2: {
                    return humanEntity.hasPermission("ia.user.hud.bypass.commands.*") || humanEntity.hasPermission("ia.user.hud.bypass.commands." + ax.getNamespacedID());
                }
                case 3: {
                    return humanEntity.hasPermission("ia.user.hud.bypass.api.*") || humanEntity.hasPermission("ia.user.hud.bypass.api." + ax.getNamespacedID());
                }
                default: {
                    return false;
                }
            }
        }
        else {
            switch (b.BK[c.ordinal()]) {
                case 1: {
                    return humanEntity.hasPermission("ia.user.hud.bypass.triggers." + ax.getNamespacedID());
                }
                case 2: {
                    return humanEntity.hasPermission("ia.user.hud.bypass.commands." + ax.getNamespacedID());
                }
                case 3: {
                    return humanEntity.hasPermission("ia.user.hud.bypass.api." + ax.getNamespacedID());
                }
                default: {
                    return false;
                }
            }
        }
    }
    
    public static boolean a(final HumanEntity humanEntity, final c c) {
        switch (b.BK[c.ordinal()]) {
            case 1: {
                return humanEntity.hasPermission("ia.user.hud.bypass.triggers.*");
            }
            case 2: {
                return humanEntity.hasPermission("ia.user.hud.bypass.commands.*");
            }
            case 3: {
                return humanEntity.hasPermission("ia.user.hud.bypass.api.*");
            }
            default: {
                return false;
            }
        }
    }
    
    public static void bz(final String s) {
        final String s2 = "Allow the player to see the hud. True by default.";
        final String s3 = "ia.user.hud.show." + s;
        if (Bukkit.getPluginManager().getPermission(s3) == null) {
            Bukkit.getPluginManager().addPermission(new Permission(s3, s2, PermissionDefault.TRUE));
        }
    }
    
    public static boolean a(final HumanEntity humanEntity, final fN fn) {
        return humanEntity.hasPermission("ia.user.recipe." + fn.dj()) || humanEntity.hasPermission("ia.user.craft." + fn.dj());
    }
    
    public static boolean a(final HumanEntity humanEntity, final String s) {
        return humanEntity.hasPermission("ia.user.ia.seeitem." + s) || humanEntity.hasPermission("ia.user.ia." + s);
    }
    
    public static boolean as(final Player player) {
        return player.hasPermission("ia.user.ia.search") || player.hasPermission("ia.user.iasearchgui");
    }
    
    public static boolean b(final HumanEntity humanEntity, final String s) {
        return s == null || c((CommandSender)humanEntity, "ia.user.block.break." + s);
    }
    
    public static boolean c(final HumanEntity humanEntity, final String s) {
        return s == null || c((CommandSender)humanEntity, "ia.user.block.place." + s);
    }
    
    public static boolean d(final HumanEntity humanEntity, final String s) {
        return s == null || c((CommandSender)humanEntity, "ia.user.furniture.break." + s);
    }
    
    public static boolean e(final HumanEntity humanEntity, final String s) {
        return s == null || c((CommandSender)humanEntity, "ia.user.furniture.place." + s);
    }
    
    public static String bA(final String s) {
        return "ia.user.ia.seeitem." + s;
    }
    
    public static boolean at(final Player player) {
        return player.hasPermission("ia.user.ia.seeitem.*") || player.hasPermission("ia.user.ia.*");
    }
    
    public static String bB(final String s) {
        return "ia.user.image.use." + s;
    }
    
    public static String bC(final String s) {
        return "ia.user.iaemote.use." + s.replace(":", ".");
    }
    
    public static boolean a(final CommandSender commandSender, final String replacement) {
        if (replacement == null) {
            return true;
        }
        if (!(commandSender instanceof Player)) {
            return true;
        }
        if (!commandSender.hasPermission(replacement)) {
            ru.i(commandSender, Main.Ax.dR("no-permission-detail").replace("{permission}", replacement));
            return false;
        }
        return true;
    }
    
    public static boolean b(final CommandSender commandSender, final String s) {
        if (!(commandSender instanceof Player)) {
            return true;
        }
        if (!commandSender.hasPermission(s)) {
            ru.i(commandSender, Main.Ax.dR("no-permission"));
            return false;
        }
        return true;
    }
    
    public static boolean c(final CommandSender commandSender, final String s) {
        if (!(commandSender instanceof Player)) {
            return true;
        }
        if (!commandSender.hasPermission(s)) {
            ru.i(commandSender, Main.Ax.dR("no-permission-short"));
            return false;
        }
        return true;
    }
    
    static {
        a.AE = "-1463033456";
        a.AI = "ia.user.iacraft";
        a.Bt = "ia.admin.playerstat";
        a.BB = "ia.admin.edit";
    }
}
