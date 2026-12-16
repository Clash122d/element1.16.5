// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

public class CommandUtils
{
    public static String joinCommand(final String label, final String[] args) {
        final StringBuilder builder = new StringBuilder(sanitizeLabel(label));
        for (final String arg : args) {
            builder.append(" ").append(arg);
        }
        return builder.toString();
    }
    
    public static String joinCommand(final String label, final String args, final boolean emptyAddSpace) {
        final StringBuilder builder = new StringBuilder(sanitizeLabel(label));
        if (emptyAddSpace || !args.isEmpty()) {
            builder.append(" ").append(args);
        }
        return builder.toString();
    }
    
    public static String sanitizeLabel(final String input) {
        return input.replace("skinsrestorer:", "");
    }
}
