// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation;

import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class CommandValidate
{
    public static void notNull(final Object object, final String errorMessage) throws CommandException {
        if (object == null) {
            throw new CommandException(errorMessage);
        }
    }
    
    public static void check(final boolean expression, final String errorMessage) throws CommandException {
        if (!expression) {
            throw new CommandException(errorMessage);
        }
    }
    
    public static void minLength(final Object[] array, final int minLength, final String errorMessage) throws CommandException {
        if (array.length < minLength) {
            throw new CommandException(errorMessage);
        }
    }
    
    public static Player getPlayerSender(final CommandSender sender) throws CommandException {
        if (sender instanceof Player) {
            return (Player)sender;
        }
        throw new CommandException("You must be a player to use this command.");
    }
    
    public static int parseInteger(final String input) throws CommandException {
        try {
            return Integer.parseInt(input);
        }
        catch (final NumberFormatException e) {
            throw new CommandException("Invalid integer number \"" + input + "\".");
        }
    }
    
    public static int parseIntegerZeroOrPositive(final String input) throws CommandException {
        final int number = parseInteger(input);
        if (number < 0) {
            throw new CommandException("Number \"" + input + "\" must be 0 or greater.");
        }
        return number;
    }
    
    public static int parseIntegerStrictlyPositive(final String input) throws CommandException {
        final int number = parseInteger(input);
        if (number <= 0) {
            throw new CommandException("Number \"" + input + "\" must be greater than 0.");
        }
        return number;
    }
    
    public static double parseDouble(final String input) throws CommandException {
        try {
            return Double.parseDouble(input);
        }
        catch (final NumberFormatException e) {
            throw new CommandException("Invalid decimal number \"" + input + "\".");
        }
    }
    
    public static double parseDoubleZeroOrPositive(final String input) throws CommandException {
        final double number = parseDouble(input);
        if (number < 0.0) {
            throw new CommandException("Number \"" + input + "\" must be 0 or greater.");
        }
        return number;
    }
    
    public static double parseDoubleStrictlyPositive(final String input) throws CommandException {
        final double number = parseDouble(input);
        if (number <= 0.0) {
            throw new CommandException("Number \"" + input + "\" must be greater than 0.");
        }
        return number;
    }
}
