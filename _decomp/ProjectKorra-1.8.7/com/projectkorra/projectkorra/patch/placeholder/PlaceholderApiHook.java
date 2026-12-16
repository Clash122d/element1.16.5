// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.patch.placeholder;

import org.jetbrains.annotations.Nullable;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.patch.PatchConfig;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class PlaceholderApiHook extends PlaceholderExpansion
{
    @NotNull
    public String getIdentifier() {
        return "projectkorra";
    }
    
    @NotNull
    public String getAuthor() {
        return "ElementCraft";
    }
    
    @NotNull
    public String getVersion() {
        return "modified";
    }
    
    public boolean persist() {
        return true;
    }
    
    @Nullable
    public String onRequest(final OfflinePlayer player, @NotNull final String params) {
        if (params.equalsIgnoreCase("activeElement")) {
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player);
            if (bendingPlayer == null) {
                return PatchConfig.getConfig().getString("placeholderapi.activeElement.none");
            }
            if (bendingPlayer.hasElement(Element.AIR)) {
                return PatchConfig.getConfig().getString("placeholderapi.activeElement.air");
            }
            if (bendingPlayer.hasElement(Element.WATER)) {
                return PatchConfig.getConfig().getString("placeholderapi.activeElement.water");
            }
            if (bendingPlayer.hasElement(Element.EARTH)) {
                return PatchConfig.getConfig().getString("placeholderapi.activeElement.earth");
            }
            if (bendingPlayer.hasElement(Element.FIRE)) {
                return PatchConfig.getConfig().getString("placeholderapi.activeElement.fire");
            }
            if (bendingPlayer.hasElement(Element.CHI)) {
                return PatchConfig.getConfig().getString("placeholderapi.activeElement.chi");
            }
            return PatchConfig.getConfig().getString("placeholderapi.activeElement.none");
        }
        else {
            if (params.equalsIgnoreCase("gems") && player != null) {
                final String name = player.getName();
                if (name != null) {
                    return String.valueOf(ProjectKorra.getGemUpgradeService().getCachedGems(name));
                }
            }
            final String[] args = params.split("_");
            if (args.length != 2 || !args[0].equalsIgnoreCase("toggledPassive")) {
                return null;
            }
            final String passiveAbility = args[1];
            final CoreAbility coreAbility = CoreAbility.getAbility(passiveAbility);
            if (coreAbility == null) {
                return createPassivesResult(false);
            }
            if (!(coreAbility instanceof PassiveAbility)) {
                return createPassivesResult(false);
            }
            final BendingPlayer bendingPlayer2 = BendingPlayer.getBendingPlayer(player);
            if (bendingPlayer2 == null) {
                return createPassivesResult(false);
            }
            final Element element = coreAbility.getElement();
            if (!bendingPlayer2.hasElement(element)) {
                return createPassivesResult(false);
            }
            return createPassivesResult(bendingPlayer2.isPassiveAbilityToggled(coreAbility.getClass()));
        }
    }
    
    private static String createPassivesResult(final boolean toggled) {
        return toggled ? "§a§l\u0412\u041a\u041b\u042e\u0427\u0415\u041d\u0410" : "§c§l\u0412\u042b\u041a\u041b\u042e\u0427\u0415\u041d\u0410";
    }
}
