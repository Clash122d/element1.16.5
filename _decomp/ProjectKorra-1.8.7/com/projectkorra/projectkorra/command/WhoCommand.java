// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import java.lang.invoke.CallSite;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.StringConcatFactory;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import com.projectkorra.rpg.RPGMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.spirits.SpiritElement;
import com.projectkorra.spirits.SpiritPlayer;
import org.bukkit.OfflinePlayer;
import java.util.logging.Level;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Iterator;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class WhoCommand extends PKCommand
{
    private final String noPlayersOnline;
    private final String playerOffline;
    
    public WhoCommand() {
        super("who", "/bending who [Page/Player]", ConfigManager.languageConfig.get().getString("Commands.Who.Description"), new String[] { "who", "w" });
        this.noPlayersOnline = ConfigManager.languageConfig.get().getString("Commands.Who.NoPlayersOnline");
        this.playerOffline = ConfigManager.languageConfig.get().getString("Commands.Who.PlayerOffline");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 1)) {
            return;
        }
        if (args.size() == 1 && args.get(0).length() > 2) {
            this.whoPlayer(sender, args.get(0));
        }
        else if (args.isEmpty() || args.size() == 1) {
            int page = 1;
            if (args.size() == 1 && this.isNumeric(args.get(0))) {
                page = Integer.parseInt(args.get(0));
            }
            final List<String> players = new ArrayList<String>();
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (sender instanceof Player && !((Player)sender).canSee(player)) {
                    continue;
                }
                final String playerName = player.getName();
                StringBuilder result = new StringBuilder();
                BendingPlayer bp = BendingPlayer.getBendingPlayer(playerName);
                if (bp == null) {
                    GeneralMethods.createBendingPlayer(player, player.getName());
                    bp = BendingPlayer.getBendingPlayer(player.getName());
                }
                for (Element element : bp.getElements()) {
                    if (result.isEmpty()) {
                        result = new StringBuilder(String.valueOf(ChatColor.WHITE) + playerName + " - " + String.valueOf((!bp.isElementToggled(element) || !bp.isToggled()) ? /* invokedynamic(!) */ProcyonInvokeDynamicHelper_1.invoke(String.valueOf(element.getColor()), String.valueOf(ChatColor.STRIKETHROUGH)) : element.getColor()) + element.getName().substring(0, 1));
                    }
                    else {
                        result.append(ChatColor.WHITE).append(" | ").append((!bp.isElementToggled(element) || !bp.isToggled()) ? (String.valueOf(element.getColor()) + String.valueOf(ChatColor.STRIKETHROUGH)) : element.getColor()).append(element.getName().charAt(0));
                    }
                }
                if (result.toString().isEmpty()) {
                    result = new StringBuilder(String.valueOf(ChatColor.WHITE) + playerName);
                }
                players.add(result.toString());
            }
            if (players.isEmpty()) {
                GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + this.noPlayersOnline);
            }
            else {
                boolean firstMessage = true;
                for (final String s : this.getPage(players, String.valueOf(ChatColor.GOLD) + "Players:", page, true)) {
                    if (firstMessage) {
                        GeneralMethods.sendBrandingMessage(sender, s);
                        firstMessage = false;
                    }
                    else {
                        sender.sendMessage(s);
                    }
                }
            }
        }
    }
    
    private void whoPlayer(final CommandSender sender, final String playerName) {
        final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(playerName);
        if (offlinePlayer == null || (!offlinePlayer.hasPlayedBefore() && !offlinePlayer.isOnline())) {
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.RED) + "Player not found!");
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(offlinePlayer.getUniqueId());
        if (!offlinePlayer.isOnline() && bPlayer == null) {
            GeneralMethods.sendBrandingMessage(sender, String.valueOf(ChatColor.GRAY) + this.playerOffline.replace((CharSequence)"{player}", String.valueOf(ChatColor.WHITE) + offlinePlayer.getName() + String.valueOf(ChatColor.GRAY)).replace((CharSequence)"{target}", String.valueOf(ChatColor.WHITE) + offlinePlayer.getName() + String.valueOf(ChatColor.GRAY)));
        }
        if (bPlayer == null) {
            GeneralMethods.getBendingPlayer(offlinePlayer.getUniqueId(), false).whenComplete((bendingPlayer, throwable) -> {
                if (throwable != null) {
                    ProjectKorra.log.log(Level.SEVERE, "Failed to get bending player", throwable);
                }
                else {
                    this.whoPlayer0(sender, offlinePlayer, bendingPlayer);
                }
            });
            return;
        }
        this.whoPlayer0(sender, offlinePlayer, bPlayer);
    }
    
    private void whoPlayer0(final CommandSender sender, final OfflinePlayer player, final BendingPlayer bPlayer) {
        boolean isOffline = !player.isOnline();
        if (sender instanceof Player && player.isOnline()) {
            isOffline = !((Player)sender).canSee(player.getPlayer());
        }
        sender.sendMessage(player.getName() + (isOffline ? (String.valueOf(ChatColor.RESET) + " (Offline)") : ""));
        if (bPlayer.hasElement(Element.AIR)) {
            if (bPlayer.isElementToggled(Element.AIR)) {
                sender.sendMessage(String.valueOf(Element.AIR.getColor()) + "- Airbender");
            }
            else {
                sender.sendMessage(String.valueOf(Element.AIR.getColor()) + String.valueOf(ChatColor.STRIKETHROUGH) + "- Airbender");
            }
            if (bPlayer.canUseFlight()) {
                sender.sendMessage(String.valueOf(Element.FLIGHT.getColor()) + "    Can Fly");
            }
            if (bPlayer.canUseSpiritualProjection()) {
                sender.sendMessage(String.valueOf(Element.SPIRITUAL.getColor()) + "    Can use Spiritual Projection");
            }
            final Element.SubElement[] addonSubElements = Element.getAddonSubElements(Element.AIR);
            for (int length = addonSubElements.length, j = 0; j < length; ++j) {
                final Element.SubElement se = addonSubElements[j];
                if (bPlayer.canUseSubElement(se)) {
                    sender.sendMessage(String.valueOf(se.getColor()) + "    Can " + (se.getType().equals(Element.ElementType.NO_SUFFIX) ? "use " : "") + se.getName() + se.getType().getBend());
                }
            }
        }
        if (bPlayer.hasElement(Element.WATER)) {
            if (bPlayer.isElementToggled(Element.WATER)) {
                sender.sendMessage(String.valueOf(Element.WATER.getColor()) + "- Waterbender");
            }
            else {
                sender.sendMessage(String.valueOf(Element.WATER.getColor()) + String.valueOf(ChatColor.STRIKETHROUGH) + "- Waterbender");
            }
            if (bPlayer.canPlantbend()) {
                sender.sendMessage(String.valueOf(Element.PLANT.getColor()) + "    Can Plantbend");
            }
            if (bPlayer.canBloodbend()) {
                if (bPlayer.canBloodbendAtAnytime()) {
                    sender.sendMessage(String.valueOf(Element.BLOOD.getColor()) + "    Can Bloodbend anytime, on any day");
                }
                else {
                    sender.sendMessage(String.valueOf(Element.BLOOD.getColor()) + "    Can Bloodbend");
                }
            }
            if (bPlayer.canIcebend()) {
                sender.sendMessage(String.valueOf(Element.ICE.getColor()) + "    Can Icebend");
            }
            if (bPlayer.canWaterHeal()) {
                sender.sendMessage(String.valueOf(Element.HEALING.getColor()) + "    Can Heal");
            }
            final Element.SubElement[] addonSubElements2 = Element.getAddonSubElements(Element.WATER);
            for (int length2 = addonSubElements2.length, k = 0; k < length2; ++k) {
                final Element.SubElement se = addonSubElements2[k];
                if (bPlayer.canUseSubElement(se)) {
                    sender.sendMessage(String.valueOf(se.getColor()) + "    Can " + (se.getType().equals(Element.ElementType.NO_SUFFIX) ? "use " : "") + se.getName() + se.getType().getBend());
                }
            }
        }
        if (bPlayer.hasElement(Element.EARTH)) {
            if (bPlayer.isElementToggled(Element.EARTH)) {
                sender.sendMessage(String.valueOf(Element.EARTH.getColor()) + "- Earthbender");
            }
            else {
                sender.sendMessage(String.valueOf(Element.EARTH.getColor()) + String.valueOf(ChatColor.STRIKETHROUGH) + "- Earthbender");
            }
            if (bPlayer.canMetalbend()) {
                sender.sendMessage(String.valueOf(Element.METAL.getColor()) + "    Can Metalbend");
            }
            if (bPlayer.canLavabend()) {
                sender.sendMessage(String.valueOf(Element.LAVA.getColor()) + "    Can Lavabend");
            }
            if (bPlayer.canSandbend()) {
                sender.sendMessage(String.valueOf(Element.SAND.getColor()) + "    Can Sandbend");
            }
            final Element.SubElement[] addonSubElements3 = Element.getAddonSubElements(Element.EARTH);
            for (int length3 = addonSubElements3.length, l = 0; l < length3; ++l) {
                final Element.SubElement se = addonSubElements3[l];
                if (bPlayer.canUseSubElement(se)) {
                    sender.sendMessage(String.valueOf(se.getColor()) + "    Can " + (se.getType().equals(Element.ElementType.NO_SUFFIX) ? "use " : "") + se.getName() + se.getType().getBend());
                }
            }
        }
        if (bPlayer.hasElement(Element.FIRE)) {
            if (bPlayer.isElementToggled(Element.FIRE)) {
                sender.sendMessage(String.valueOf(Element.FIRE.getColor()) + "- Firebender");
            }
            else {
                sender.sendMessage(String.valueOf(Element.FIRE.getColor()) + String.valueOf(ChatColor.STRIKETHROUGH) + "- Firebender");
            }
            if (bPlayer.canCombustionbend()) {
                sender.sendMessage(String.valueOf(Element.COMBUSTION.getColor()) + "    Can Combustionbend");
            }
            if (bPlayer.canLightningbend()) {
                sender.sendMessage(String.valueOf(Element.LIGHTNING.getColor()) + "    Can Lightningbend");
            }
            final Element.SubElement[] addonSubElements4 = Element.getAddonSubElements(Element.FIRE);
            for (int length4 = addonSubElements4.length, n = 0; n < length4; ++n) {
                final Element.SubElement se = addonSubElements4[n];
                if (bPlayer.canUseSubElement(se)) {
                    sender.sendMessage(String.valueOf(se.getColor()) + "    Can " + (se.getType().equals(Element.ElementType.NO_SUFFIX) ? "use " : "") + se.getName() + se.getType().getBend());
                }
            }
        }
        if (bPlayer.hasElement(Element.CHI)) {
            if (bPlayer.isElementToggled(Element.CHI)) {
                sender.sendMessage(String.valueOf(Element.CHI.getColor()) + "- Chiblocker");
            }
            else {
                sender.sendMessage(String.valueOf(Element.CHI.getColor()) + String.valueOf(ChatColor.STRIKETHROUGH) + "- Chiblocker");
            }
        }
        final Element[] addonElements = Element.getAddonElements();
        for (int length5 = addonElements.length, n2 = 0; n2 < length5; ++n2) {
            final Element element = addonElements[n2];
            if (bPlayer.hasElement(element)) {
                sender.sendMessage(String.valueOf(element.getColor()) + String.valueOf(bPlayer.isElementToggled(element) ? "" : ChatColor.STRIKETHROUGH) + "- " + element.getName() + ((element.getType() != null) ? element.getType().getBender() : ""));
                final Element.SubElement[] subElements = Element.getSubElements(element);
                for (int length6 = subElements.length, n3 = 0; n3 < length6; ++n3) {
                    final Element.SubElement subelement = subElements[n3];
                    if (GeneralMethods.hasSpirits()) {
                        final SpiritPlayer sPlayer = SpiritPlayer.getSpiritPlayer(player);
                        if (subelement.equals(SpiritElement.DARK) && sPlayer.isLightSpirit()) {
                            sender.sendMessage(String.valueOf(subelement.getColor()) + "    Is " + sPlayer.getSpirit().getName() + element.getName());
                        }
                        if (subelement.equals(SpiritElement.LIGHT) && sPlayer.isDarkSpirit()) {
                            sender.sendMessage(String.valueOf(subelement.getColor()) + "    Is " + sPlayer.getSpirit().getName() + element.getName());
                        }
                        if (sPlayer.isSpirit()) {
                            continue;
                        }
                    }
                    if (bPlayer.canUseSubElement(subelement)) {
                        sender.sendMessage(String.valueOf(subelement.getColor()) + "    Can " + (subelement.getType().equals(Element.ElementType.NO_SUFFIX) ? "use " : "") + subelement.getName() + subelement.getType().getBend());
                    }
                }
            }
        }
        sender.sendMessage("Abilities: ");
        for (int i = 1; i <= 9; ++i) {
            final String ability = bPlayer.getAbilities().get(i);
            final CoreAbility coreAbil = CoreAbility.getAbility(ability);
            if (coreAbil != null) {
                sender.sendMessage(i + " - " + String.valueOf(coreAbil.getElement().getColor()) + ability + "(" + coreAbil.getClass().getName());
            }
        }
        if (GeneralMethods.hasRPG()) {
            if (RPGMethods.isCurrentAvatar(player.getUniqueId())) {
                sender.sendMessage(String.valueOf(Element.AVATAR.getColor()) + "Current Avatar");
            }
            else if (RPGMethods.hasBeenAvatar(player.getUniqueId())) {
                sender.sendMessage(String.valueOf(Element.AVATAR.getColor()) + "Former Avatar");
            }
        }
        if (player.getPlayer() != null && player.getPlayer().hasPermission("bending.donor")) {
            sender.sendMessage(String.valueOf(Element.AVATAR.getColor()) + ProjectKorra.plugin.getServer().getName() + " Donor");
        }
    }
    
    @Override
    protected List<String> getTabCompletion(final CommandSender sender, final List<String> args) {
        if (!args.isEmpty() || !sender.hasPermission("bending.command.who")) {
            return new ArrayList<String>();
        }
        final List<String> l = new ArrayList<String>();
        for (final Player p : Bukkit.getOnlinePlayers()) {
            if (sender instanceof Player && !((Player)sender).canSee(p)) {
                continue;
            }
            l.add(p.getName());
        }
        return l;
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_1
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_1.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_1.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_1.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_1.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_1.LOOKUP;
                try {
                    handle = ((CallSite)StringConcatFactory.makeConcatWithConstants(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class), "\u0001\u0001")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_1.fence = 1;
                ProcyonInvokeDynamicHelper_1.handle = handle;
                ProcyonInvokeDynamicHelper_1.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(String p0, String p1) {
            try {
                return ProcyonInvokeDynamicHelper_1.handle().invokeExact(p0, p1);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
}
