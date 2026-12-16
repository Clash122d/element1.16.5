// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import java.util.ArrayList;
import java.util.List;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandles;
import org.bukkit.command.CommandSender;
import net.ess3.nms.refl.ReflUtil;
import org.bukkit.command.FormattedCommandAlias;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.FormattedCommandAliasProvider;

@ProviderData(description = "Reflection Formatted Command Alias Provider")
public class ReflFormattedCommandAliasProvider implements FormattedCommandAliasProvider
{
    private final boolean senderArg;
    private final Field formatStringsField;
    private final MethodHandle buildCommandMethodHandle;
    
    public ReflFormattedCommandAliasProvider() {
        boolean senderArg = true;
        Field formatStringsField = null;
        MethodHandle buildCommandMethodHandle = null;
        try {
            final Class<? extends FormattedCommandAlias> formattedCommandAliasClass = FormattedCommandAlias.class;
            formatStringsField = ReflUtil.getFieldCached(formattedCommandAliasClass, "formatStrings");
            Method buildCommandMethod = ReflUtil.getMethodCached(formattedCommandAliasClass, "buildCommand", CommandSender.class, String.class, String[].class);
            if (buildCommandMethod == null) {
                senderArg = false;
                buildCommandMethod = ReflUtil.getMethodCached(formattedCommandAliasClass, "buildCommand", String.class, String[].class);
            }
            if (buildCommandMethod == null) {
                throw new NoSuchMethodException("Could not find buildCommand method in FormattedCommandAlias");
            }
            buildCommandMethod.setAccessible(true);
            buildCommandMethodHandle = MethodHandles.lookup().unreflect(buildCommandMethod);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        finally {
            this.formatStringsField = formatStringsField;
            this.buildCommandMethodHandle = buildCommandMethodHandle;
            this.senderArg = senderArg;
        }
    }
    
    @Override
    public List<String> createCommands(final FormattedCommandAlias command, final CommandSender sender, final String[] args) {
        final List<String> commands = new ArrayList<String>();
        for (final String formatString : this.getFormatStrings(command)) {
            Label_0078: {
                String cmd;
                try {
                    cmd = this.buildCommand(command, sender, formatString, args);
                }
                catch (final Throwable th) {
                    break Label_0078;
                }
                if (cmd != null) {
                    commands.add(cmd.trim());
                }
            }
        }
        return commands;
    }
    
    @Override
    public String[] getFormatStrings(final FormattedCommandAlias command) {
        try {
            return (String[])this.formatStringsField.get(command);
        }
        catch (final ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    @Override
    public String buildCommand(final FormattedCommandAlias command, final CommandSender sender, final String formatString, final String[] args) {
        try {
            if (this.senderArg) {
                return this.buildCommandMethodHandle.invoke(command, sender, formatString, args);
            }
            return this.buildCommandMethodHandle.invoke(command, formatString, args);
        }
        catch (final Throwable ex) {
            throw new RuntimeException(ex);
        }
    }
}
