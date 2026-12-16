// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import com.google.common.collect.UnmodifiableIterator;
import org.bukkit.World;
import net.citizensnpcs.api.npc.NPC;
import lonelibs.net.kyori.adventure.text.event.ClickEvent;
import lonelibs.net.kyori.adventure.text.event.ClickEvent$Action;
import lonelibs.net.kyori.adventure.text.event.HoverEventSource;
import lonelibs.net.kyori.adventure.text.event.HoverEvent;
import dev.lone.LoneLibs.chat.Comp;
import java.util.function.BiFunction;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import dev.lone.itemsadder.Core.OtherPlugins.Citizens.CitizensHook;
import dev.lone.itemsadder.Core.OtherPlugins.Citizens.CustomEntityTrait;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import dev.lone.itemsadder.Main;
import com.google.common.collect.ImmutableList;
import org.bukkit.command.CommandSender;
import java.util.HashMap;
import org.bukkit.command.CommandExecutor;

public class hX implements CommandExecutor
{
    HashMap<CommandSender, ImmutableList<ag>> Dw;
    HashMap<CommandSender, Integer> Dx;
    
    public hX() {
        this.Dw = new HashMap<CommandSender, ImmutableList<ag>>();
        this.Dx = new HashMap<CommandSender, Integer>();
        rA.b(p0 -> {
            this.Dw.clear();
            this.Dx.clear();
            return;
        }, 0L, 6000L);
        Main.bs("iaentity").setExecutor((CommandExecutor)this);
    }
    
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!R.di) {
            ru.i(commandSender, ChatColor.YELLOW + "custom-entities is disabled in config.yml");
            return true;
        }
        if (iw.a(3, array) && array[0].equals("citizens")) {
            final String s2 = array[1];
            NPC npc;
            if (s2.equals("selected")) {
                npc = CitizensAPI.getDefaultNPCSelector().getSelected(commandSender);
            }
            else if (rL.g(s2)) {
                npc = CitizensAPI.getNPCRegistry().getById(rL.m(s2, 0));
            }
            else {
                npc = null;
            }
            if (npc == null) {
                ru.i(commandSender, "Select an NPC before using this command.");
                return true;
            }
            if (array[2].equals("model")) {
                if (!this.d(commandSender, array[3])) {
                    return true;
                }
                final CustomEntityTrait customEntityTrait = (CustomEntityTrait)npc.getTraitNullable((Class)CustomEntityTrait.class);
                if (customEntityTrait == null) {
                    CustomEntityTrait.inject(npc).applyModel(array[3], true);
                }
                else {
                    customEntityTrait.applyModel(array[3], false);
                }
                CitizensHook.saveAll(true);
                return true;
            }
            else {
                if (array[2].equals("clean")) {
                    final CustomEntityTrait customEntityTrait2 = (CustomEntityTrait)npc.getTraitNullable((Class)CustomEntityTrait.class);
                    if (customEntityTrait2 != null) {
                        ad.Y().a(customEntityTrait2.getRenderer(), false, false);
                        npc.removeTrait((Class)CustomEntityTrait.class);
                        CitizensHook.respawn(npc);
                        CitizensHook.reload();
                    }
                    return true;
                }
                final CustomEntityTrait customEntityTrait3 = (CustomEntityTrait)npc.getTraitNullable((Class)CustomEntityTrait.class);
                final boolean b = customEntityTrait3 == null;
                if (array[2].equals("anim")) {
                    if (b) {
                        ru.i(commandSender, "You didn't select any custom entity NPC.");
                        return true;
                    }
                    if (array[3].equals("play")) {
                        int m = 0;
                        if (array.length == 6) {
                            m = rL.m(array[5], 0);
                        }
                        customEntityTrait3.playAnim(array[4], m);
                    }
                    else {
                        customEntityTrait3.pauseAnim();
                    }
                    CitizensHook.saveAll(true);
                    return true;
                }
                else if (array[2].equals("playerskin")) {
                    if (customEntityTrait3 == null) {
                        CustomEntityTrait.inject(npc).initPlayerModel(array[3]);
                    }
                    else {
                        customEntityTrait3.changePlayerSkin(array[3]);
                    }
                    CitizensHook.saveAll(true);
                    return true;
                }
            }
        }
        if (array.length > 0) {
            if (array[0].equals("summon")) {
                if (array.length == 1) {
                    this.e(commandSender);
                    return true;
                }
                final String s3 = array[1];
                if (!this.d(commandSender, s3)) {
                    ru.i(commandSender, ChatColor.RED + "Unknown entity '" + s3);
                    return true;
                }
                if (array.length >= 5) {
                    if (rL.b(array, 2) && rL.b(array, 3) && rL.b(array, 4)) {
                        World world = null;
                        if (array.length == 5) {
                            if (commandSender instanceof Player) {
                                world = ((Player)commandSender).getWorld();
                            }
                            else {
                                this.e(commandSender);
                            }
                        }
                        else {
                            world = Bukkit.getWorld(array[5]);
                            if (world == null) {
                                ru.i(commandSender, Main.Ax.dR("unknown-world").replace("{world}", array[5]));
                                return true;
                            }
                        }
                        ad.Y().a(s3, new Location(world, (double)Float.parseFloat(array[2]), (double)Float.parseFloat(array[3]), (double)Float.parseFloat(array[4])), true);
                    }
                    else {
                        this.e(commandSender);
                    }
                    return true;
                }
                if (commandSender instanceof Player) {
                    final Location clone = ((Player)commandSender).getLocation().clone();
                    clone.setYaw(0.0f);
                    clone.setPitch(0.0f);
                    ad.Y().a(s3, clone, true);
                }
                return true;
            }
            else {
                if (array[0].equals("summonplayer")) {
                    final String s4 = (array.length >= 2) ? array[1] : null;
                    if (array.length == 6) {
                        if (rL.b(array, 2) && rL.b(array, 3) && rL.b(array, 4)) {
                            final World world2 = Bukkit.getWorld(array[5]);
                            if (world2 == null) {
                                this.e(commandSender);
                                return true;
                            }
                            ad.Y().a("_iainternal:player", s4, new Location(world2, (double)Float.parseFloat(array[2]), (double)Float.parseFloat(array[3]), (double)Float.parseFloat(array[4])), true, false, false);
                        }
                        else {
                            this.e(commandSender);
                        }
                    }
                    else if (commandSender instanceof Player) {
                        final Location clone2 = ((Player)commandSender).getLocation().clone();
                        clone2.setYaw(0.0f);
                        clone2.setPitch(0.0f);
                        ad.Y().a("_iainternal:player", s4, clone2, true, false, false);
                    }
                    else {
                        this.e(commandSender);
                    }
                    return true;
                }
                if (array[0].equals("kill")) {
                    if (array.length > 1) {
                        int n = 0;
                        if (array[1].equals("all")) {
                            for (final ag ag : ad.Y().ah()) {
                                if (!Main.Ar || !CitizensHook.isNPC(ag.aF())) {
                                    ad.Y().a(ag, true, false);
                                    ++n;
                                }
                            }
                            ru.i(commandSender, Main.Ax.dR("mob-kill-all").replace((CharSequence)"{amount}", "" + n));
                            return true;
                        }
                        if (!this.d(commandSender, array[1])) {
                            return true;
                        }
                        for (final ag ag2 : ad.Y().ah()) {
                            if (ag2.aP().equals(array[1]) && (!Main.Ar || !CitizensHook.isNPC(ag2.aF()))) {
                                ad.Y().a(ag2, true, false);
                                ++n;
                            }
                        }
                        ru.i(commandSender, Main.Ax.dR("mob-kill").replace("{mob}", array[1]).replace((CharSequence)"{amount}", "" + n));
                        return true;
                    }
                }
                else {
                    if (array[0].equals("count")) {
                        final HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
                        final HashMap<String, Integer> hashMap2 = new HashMap<String, Integer>();
                        final HashMap hashMap3 = new HashMap();
                        for (final ag ag3 : ad.Y().ah()) {
                            hashMap.merge(ag3.aP(), 1, Integer::sum);
                            hashMap2.merge(ag3.aP(), ag3.gn.size(), Integer::sum);
                            if (!hashMap3.containsKey(ag3.aP())) {
                                hashMap3.put(ag3.aP(), ag3.gn.size());
                            }
                        }
                        hashMap.forEach((s6, n7) -> commandSender2.sendMessage(ChatColor.YELLOW + s6 + ChatColor.GRAY + " x" + n7 + " (x" + hashMap4.get(s6) + " bones | total x" + hashMap5.get(s6) + " bones)"));
                        return true;
                    }
                    if (array[0].equals("inspect")) {
                        if (array.length > 1) {
                            if (array[1].equals("next")) {
                                if (this.Dx.containsKey(commandSender)) {
                                    this.Dx.merge(commandSender, 1, Integer::sum);
                                }
                            }
                            else if (array[1].equals("prev") && this.Dx.containsKey(commandSender)) {
                                this.Dx.merge(commandSender, -1, (n8, n9) -> Math.max(n8 + n9, 0));
                            }
                        }
                        else {
                            this.Dw.put(commandSender, ad.Y().ah());
                            this.Dx.put(commandSender, 0);
                        }
                        final int n2 = 5;
                        final Integer n3 = this.Dx.get(commandSender);
                        ImmutableList list;
                        int n5;
                        int n4;
                        ag ag4;
                        for (list = this.Dw.get(commandSender), n4 = (n5 = n3 * n2); n5 < n5 + n2 && n5 < list.size(); ++n5) {
                            ag4 = (ag)list.get(n5);
                            commandSender.sendMessage(Comp.componentToBukkit(Comp.text(ChatColor.YELLOW + ag4.aP()).hoverEvent((HoverEventSource)HoverEvent.showText(Comp.text(ag4.aP() + "\nLoc: " + rs.c(ag4.getLocation(), true) + "\nAnim: " + ag4.aA().ai("none") + "\n" + ChatColor.GRAY + "Click to teleport"))).clickEvent(ClickEvent.clickEvent(ClickEvent$Action.RUN_COMMAND, "/minecraft:tp " + ag4.getLocation().getBlockX() + " " + ag4.getLocation().getBlockY() + " " + ag4.getLocation().getBlockZ()))));
                        }
                        if (n4 + n2 < list.size()) {
                            commandSender.sendMessage(Comp.componentToBukkit(Comp.text("Next page ->").clickEvent(ClickEvent.clickEvent(ClickEvent$Action.RUN_COMMAND, "/iaentity inspect next"))));
                        }
                        else if (n3 > 0) {
                            commandSender.sendMessage(Comp.componentToBukkit(Comp.text("<- Prev page").clickEvent(ClickEvent.clickEvent(ClickEvent$Action.RUN_COMMAND, "/iaentity inspect prev"))));
                        }
                        return true;
                    }
                    if (array[0].equals("anim")) {
                        if (commandSender instanceof Player) {
                            final Location location = ((Player)commandSender).getLocation();
                            final String s5 = array[1];
                            switch (s5) {
                                case "play": {
                                    final ag d = ad.Y().d(location);
                                    if (d != null) {
                                        ad.a(d, array[2]);
                                        break;
                                    }
                                    commandSender.sendMessage("No near entity found!");
                                    break;
                                }
                                case "stop":
                                case "pause": {
                                    final ag d2 = ad.Y().d(location);
                                    if (d2 != null) {
                                        d2.aA().ce();
                                        break;
                                    }
                                    commandSender.sendMessage("No near entity found!");
                                    break;
                                }
                            }
                            return true;
                        }
                        ru.dV(Main.Ax.dR("command-ingame-only"));
                        return true;
                    }
                    else if (array[0].equals("playerskin")) {
                        if (commandSender instanceof Player) {
                            final ag d3 = ad.Y().d(((Player)commandSender).getLocation());
                            if (d3 != null) {
                                d3.changePlayerSkin(array[1]);
                                commandSender.sendMessage("Changed skin");
                            }
                            else {
                                commandSender.sendMessage("No near entity found!");
                            }
                            return true;
                        }
                        ru.dV(Main.Ax.dR("command-ingame-only"));
                        return true;
                    }
                }
            }
        }
        this.e(commandSender);
        return true;
    }
    
    private boolean d(final CommandSender commandSender, final String replacement) {
        if (!ad.Y().i(false).contains(replacement)) {
            ru.i(commandSender, Main.Ax.dR("entity-not-found").replace("{entity}", replacement));
            return false;
        }
        return true;
    }
    
    private void e(final CommandSender commandSender) {
        commandSender.sendMessage(ChatColor.YELLOW + "Command usage:");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity summon <name> - Spawns a new entity");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity summon <name> [x] [y] [z] [world] - Spawns a new entity at specific location");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity summonplayer <name> - Spawns a new player entity");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity summonplayer <name> [x] [y] [z] [world] - Spawns a new player entity at specific location");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity playerskin <name|url|skin id> - Change skin of the nearest player entity");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity anim <play|pause> <animation> [repeatCount] - Change/pause nearest entity animation");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity kill <name|all> - Kills all entities or all entities of a type");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity count - Counts all entities");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity inspect [prev|next] - Get paged info about spawned custom entities");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity citizens <id|selected> model <model> - Change model of a Citizens NPC");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity citizens <id|selected> clean - Detach ItemsAdder from a Citizens NPC");
        commandSender.sendMessage(ChatColor.YELLOW + "   /iaentity citizens <id|selected> playerskin <name|url|skin id> - Change player skin of a Citizen NPC");
    }
}
