// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.config.CommandConfig;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.log.SRLogger;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;

public class BrigadierCommand implements CommandWrapper
{
    private final Method method;
    private final MethodHandle methodHandle;
    private final SRLogger logger;
    private final Object command;
    private final CommandPlatform<?> platform;
    private final SettingsManager settingsManager;
    
    @Override
    public int run(final ContextWrapper context) {
        try {
            final Object[] parameters = new Object[1 + this.method.getParameterCount()];
            parameters[0] = this.command;
            int i = 1;
            for (final Parameter parameter : this.method.getParameters()) {
                if (i == 1) {
                    parameters[i] = context.getSource();
                    ++i;
                }
                else {
                    Object value = context.getArgument(parameter.getName(), parameter.getType());
                    if (value instanceof String) {
                        final String string = (String)value;
                        value = this.handleStringArgument(context.getSource(), string);
                    }
                    parameters[i] = value;
                    ++i;
                }
            }
            this.logger.debug(String.format("Executing command %s with method parameters %s", this.method.getName(), Arrays.toString(parameters)));
            this.platform.runAsync(() -> {
                try {
                    this.methodHandle.invokeWithArguments(parameters);
                }
                catch (final Throwable t) {
                    this.logger.severe("Error while executing command " + (Object)this.method.getName(), t);
                }
                return;
            });
            return 1;
        }
        catch (final Exception e) {
            this.logger.severe("Error while executing command " + (Object)this.method.getName(), e);
            return 0;
        }
    }
    
    private String handleStringArgument(final SRCommandSender source, final String argument) {
        if (this.settingsManager.getProperty(CommandConfig.REMOVE_BRACKETS) && ((argument.startsWith("<") && argument.endsWith(">")) || (argument.startsWith("[") && argument.endsWith("]")))) {
            source.sendMessage(Message.INFO_NO_BRACKETS, new TagResolver[0]);
            return argument.substring(1, argument.length() - 1);
        }
        return argument;
    }
    
    public BrigadierCommand(final Method method, final MethodHandle methodHandle, final SRLogger logger, final Object command, final CommandPlatform<?> platform, final SettingsManager settingsManager) {
        this.method = method;
        this.methodHandle = methodHandle;
        this.logger = logger;
        this.command = command;
        this.platform = platform;
        this.settingsManager = settingsManager;
    }
}
