// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.tags;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import com.sekwah.advancedportals.core.util.Lang;
import org.bukkit.Bukkit;
import com.sekwah.advancedportals.core.warphandler.ActivationData;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.util.InfoLogger;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class ConditionsTag implements Tag.Activation, Tag.Split, Tag.Creation
{
    @Inject
    private InfoLogger infoLogger;
    
    @Override
    public boolean preActivated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        for (String condition : argData) {
            if (!this.checkConditions(condition, Bukkit.getPlayer(player.getUUID()))) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.conditions.fail"));
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        return false;
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return new Tag.TagType[] { Tag.TagType.PORTAL };
    }
    
    @Override
    public String getName() {
        return "conditions";
    }
    
    @Override
    public String[] getAliases() {
        return new String[0];
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.conditions.description");
    }
    
    private boolean checkConditions(final String condition, final Player player) {
        final String trimmedCondition = condition.replaceAll("\\s+", "");
        if (!trimmedCondition.matches(".*(<=|>=|<|>|==).*")) {
            this.infoLogger.warning("Invalid operator: " + condition);
            return false;
        }
        final String[] parts = trimmedCondition.split("<=|>=|<|>|==");
        if (parts.length == 2) {
            final String placeholder = parts[0].trim();
            final String actualValue = PlaceholderAPI.setPlaceholders(player, placeholder);
            final String restOfCondition = parts[1].trim();
            final String operator = condition.substring(placeholder.length(), condition.length() - restOfCondition.length()).trim();
            return this.performComparison(actualValue, operator, restOfCondition);
        }
        this.infoLogger.warning("Invalid condition format: " + condition);
        return false;
    }
    
    private boolean performComparison(final String actualValue, final String operator, final String expectedValue) {
        if (this.isNumeric(actualValue) && this.isNumeric(expectedValue)) {
            final double actualNumeric = Double.parseDouble(actualValue);
            final double expectedNumeric = Double.parseDouble(expectedValue);
            return switch (operator) {
                case "==" -> actualNumeric == expectedNumeric;
                case "<" -> actualNumeric < expectedNumeric;
                case ">" -> actualNumeric > expectedNumeric;
                case "<=" -> actualNumeric <= expectedNumeric;
                case ">=" -> actualNumeric >= expectedNumeric;
                default -> false;
            };
        }
        if (this.isBoolean(actualValue) && this.isBoolean(expectedValue)) {
            final boolean actualBoolean = Boolean.parseBoolean(actualValue);
            final boolean expectedBoolean = Boolean.parseBoolean(expectedValue);
            return actualBoolean == expectedBoolean;
        }
        return actualValue.equals(expectedValue);
    }
    
    private boolean isNumeric(final String str) {
        try {
            Double.parseDouble(str);
            return true;
        }
        catch (final NumberFormatException e) {
            return false;
        }
    }
    
    private boolean isBoolean(final String str) {
        return str.equalsIgnoreCase("true") || str.equalsIgnoreCase("false");
    }
    
    @Override
    public boolean created(final TagTarget target, final PlayerContainer player, final String[] argData) {
        for (String condition : argData) {
            if (!this.checkConditions(condition, Bukkit.getPlayer(player.getUUID()))) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.conditions.invalid"));
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void destroyed(final TagTarget target, final PlayerContainer player, final String[] argData) {
    }
}
