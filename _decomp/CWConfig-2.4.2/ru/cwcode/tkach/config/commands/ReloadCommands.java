// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.commands;

import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.commands.executor.AbstractExecutor;
import java.util.function.Predicate;
import java.util.Objects;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.ArgumentSet;
import java.util.function.Consumer;
import ru.cwcode.commands.Command;
import ru.cwcode.tkach.config.base.Config;
import ru.cwcode.tkach.config.base.manager.ConfigManager;

public class ReloadCommands
{
    public static <C extends Config<C>> Command get(final ConfigManager<C> configManager) {
        return get(configManager, c -> {});
    }
    
    public static <C extends Config<C>> Command get(final ConfigManager<C> configManager, final Consumer<C> reloadedConfigConsumer) {
        final Command command = new Command("config");
        final Command[] array = new Command[3];
        final int n = 0;
        final Command command2 = new Command("reload");
        final ArgumentSet[] array2 = new ArgumentSet[2];
        final int n2 = 0;
        final ReloadCommand reloadCommand = new ReloadCommand((ConfigManager<Config>)configManager, (Consumer<Config>)reloadedConfigConsumer);
        final Argument[] array3 = { null };
        final int n3 = 0;
        final Class<Reloadable> obj = Reloadable.class;
        Objects.requireNonNull(obj);
        array3[n3] = new ConfigArg<Object>((Predicate<Config>)obj::isInstance, (ConfigManager<Config>)configManager);
        array2[n2] = new ArgumentSet((AbstractExecutor)reloadCommand, array3);
        array2[1] = new ArgumentSet((AbstractExecutor)new ReloadAllCommand((ConfigManager<Config>)configManager, (Consumer<Config>)reloadedConfigConsumer), new Argument[] { new ExactStringArg("all").optional() });
        array[n] = command2.arguments(array2);
        array[1] = new Command("save").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new SaveCommand((ConfigManager<Config>)configManager), new Argument[] { new ConfigArg<Object>(x -> true, configManager) }), new ArgumentSet((AbstractExecutor)new SaveAllCommand((ConfigManager<Config>)configManager), new Argument[] { new ExactStringArg("all").optional() }) });
        array[2] = new Command("backup").arguments(new ArgumentSet[] { new ArgumentSet((AbstractExecutor)new BackupCommand((ConfigManager<Config>)configManager), new Argument[] { new ConfigArg<Object>(x -> true, configManager) }), new ArgumentSet((AbstractExecutor)new BackupAllCommand((ConfigManager<Config>)configManager), new Argument[] { new ExactStringArg("all").optional() }) });
        return command.subCommands(array);
    }
}
