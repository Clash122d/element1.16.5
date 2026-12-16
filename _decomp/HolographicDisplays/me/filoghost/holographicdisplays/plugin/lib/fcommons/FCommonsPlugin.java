// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons;

import java.util.Arrays;
import org.bukkit.ChatColor;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import java.util.List;
import org.bukkit.plugin.Plugin;

public abstract class FCommonsPlugin extends EnhancedJavaPlugin
{
    public final void onEnable() {
        try {
            FCommons.setPluginInstance((Plugin)this);
            this.checkPackageRelocation();
            this.onCheckedEnable();
        }
        catch (final PluginEnableException e) {
            this.criticalShutdown(e.getMessageLines(), e.getCause());
        }
        catch (final Throwable t) {
            this.criticalShutdown(null, t);
        }
    }
    
    protected abstract void onCheckedEnable() throws PluginEnableException;
    
    private void checkPackageRelocation() {
        final String defaultPackage = "me-filoghost-fcommons".replace("-", ".");
        if (FCommonsPlugin.class.getPackage().getName().equals(defaultPackage)) {
            throw new IllegalStateException("FCommons must be relocated to another package");
        }
    }
    
    private void criticalShutdown(final List<String> errorMessageLines, final Throwable throwable) {
        this.printCriticalError(errorMessageLines, throwable);
        Bukkit.getScheduler().runTaskLater((Plugin)this, () -> Bukkit.getConsoleSender().sendMessage(this.getFatalErrorPrefix() + "Fatal error while enabling the plugin. Check previous logs for more information."), 10L);
        this.setEnabled(false);
    }
    
    protected void printCriticalError(final List<String> errorMessageLines, final Throwable throwable) {
        final List<String> output = new ArrayList<String>();
        if (errorMessageLines != null) {
            output.add(this.getFatalErrorPrefix() + "Fatal error while enabling " + this.getNameWithVersion() + ":");
        }
        else {
            output.add(this.getFatalErrorPrefix() + "Fatal unexpected error while enabling " + this.getNameWithVersion() + ":");
        }
        if (errorMessageLines != null) {
            output.add("");
            output.addAll(errorMessageLines);
        }
        if (throwable != null) {
            output.add("");
            output.addAll(ExceptionUtils.getStackTraceOutputLines(throwable));
            output.add("");
        }
        output.add("The plugin has been disabled.");
        output.add("");
        Bukkit.getConsoleSender().sendMessage(String.join("\n", output));
    }
    
    private String getNameWithVersion() {
        return this.getDescription().getName() + " v" + this.getDescription().getVersion();
    }
    
    private String getFatalErrorPrefix() {
        return ChatColor.DARK_RED + "[" + this.getDescription().getName() + "] " + ChatColor.RED;
    }
    
    public static class PluginEnableException extends Exception
    {
        private final List<String> messageLines;
        
        public PluginEnableException(final String... message) {
            this((Throwable)null, message);
        }
        
        public PluginEnableException(final Throwable cause, final String... message) {
            super(String.join(" ", (CharSequence[])message), cause);
            this.messageLines = Arrays.asList(message);
        }
        
        public List<String> getMessageLines() {
            return this.messageLines;
        }
    }
}
