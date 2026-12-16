// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.log;

import java.util.Iterator;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.ExceptionUtils;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import me.filoghost.holographicdisplays.plugin.config.InternalHologramLoadException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigSyntaxException;
import java.util.Collection;
import java.util.List;
import org.bukkit.ChatColor;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorLog;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;

public class PrintableErrorCollector extends ErrorCollector
{
    private static final String ERROR_PREFIX;
    
    public void logSummaryToConsole() {
        Bukkit.getConsoleSender().sendMessage(PrintableErrorCollector.ERROR_PREFIX + "Encountered " + this.getErrorsCount() + " error(s) on load. Check previous console logs for more information.");
    }
    
    @Override
    public void logToConsole() {
        final List<String> outputLines = new ArrayList<String>();
        if (this.errors.size() > 0) {
            outputLines.add(PrintableErrorCollector.ERROR_PREFIX + "Encountered " + this.errors.size() + " error(s) on load:");
            outputLines.add(" ");
            for (int i = 0; i < this.errors.size(); ++i) {
                final ErrorDisplayInfo errorDisplayInfo = this.getDisplayInfo(this.errors.get(i));
                displayError(outputLines, i + 1, errorDisplayInfo);
            }
        }
        Bukkit.getConsoleSender().sendMessage(String.join(ChatColor.RESET + "\n", outputLines));
    }
    
    private ErrorDisplayInfo getDisplayInfo(final ErrorLog error) {
        final List<String> messageParts = new ArrayList<String>((Collection<? extends String>)error.getMessage());
        String details = null;
        Throwable exception;
        for (exception = error.getCause(); !(exception instanceof ConfigSyntaxException); exception = exception.getCause()) {
            if (!(exception instanceof ConfigException) && !(exception instanceof InternalHologramLoadException)) {
                return new ErrorDisplayInfo(messageParts, details, exception);
            }
            messageParts.add(exception.getMessage());
        }
        messageParts.add(exception.getMessage());
        details = ((ConfigSyntaxException)exception).getSyntaxErrorDetails();
        return new ErrorDisplayInfo(messageParts, details, exception);
    }
    
    private static void displayError(final List<String> outputLines, final int index, final ErrorDisplayInfo errorDisplayInfo) {
        final StringBuilder message = new MessagePartJoiner(errorDisplayInfo.getMessageParts()).getOutput();
        if (!Strings.hasSentenceEnding(message.toString())) {
            message.append(".");
        }
        if (errorDisplayInfo.getDetails() != null) {
            message.append(" Details:");
        }
        outputLines.add("" + ChatColor.YELLOW + index + ") " + ChatColor.WHITE + (Object)message);
        if (errorDisplayInfo.getDetails() != null) {
            outputLines.add(ChatColor.YELLOW + errorDisplayInfo.getDetails());
        }
        if (errorDisplayInfo.getException() != null) {
            outputLines.add(ChatColor.DARK_GRAY + "------------[ Exception details ]------------");
            for (final String stackTraceLine : ExceptionUtils.getStackTraceOutputLines(errorDisplayInfo.getException())) {
                outputLines.add(ChatColor.DARK_GRAY + stackTraceLine);
            }
            outputLines.add(ChatColor.DARK_GRAY + "---------------------------------------------");
        }
        outputLines.add(" ");
    }
    
    static {
        ERROR_PREFIX = ChatColor.RED + "[HolographicDisplays] ";
    }
}
