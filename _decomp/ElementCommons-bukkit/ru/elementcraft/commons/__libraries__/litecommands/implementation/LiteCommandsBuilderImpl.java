// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import ru.elementcraft.commons.__libraries__.litecommands.command.CommandService;
import ru.elementcraft.commons.__libraries__.litecommands.LiteCommands;
import ru.elementcraft.commons.__libraries__.litecommands.argument.option.OptionArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.option.Opt;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.SimpleMultilevelArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.MultilevelArgument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.AnnotationBind;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.TypeBind;
import java.util.function.Supplier;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.handle.PermissionHandler;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.Schematic;
import ru.elementcraft.commons.__libraries__.litecommands.handle.InvalidUsageHandler;
import ru.elementcraft.commons.__libraries__.litecommands.handle.Redirector;
import ru.elementcraft.commons.__libraries__.litecommands.handle.Handler;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.SchematicFormat;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.SchematicGenerator;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandEditor;
import java.util.HashSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.implementation.injector.InjectorProvider;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandEditorRegistry;
import java.util.function.Consumer;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.litecommands.LiteCommandsPostProcess;
import ru.elementcraft.commons.__libraries__.litecommands.LiteCommandsPreProcess;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandStateFactory;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;
import ru.elementcraft.commons.__libraries__.litecommands.handle.ExecuteResultHandler;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectorSettings;
import ru.elementcraft.commons.__libraries__.litecommands.LiteCommandsBuilder;

final class LiteCommandsBuilderImpl<SENDER> implements LiteCommandsBuilder<SENDER>
{
    private final Class<SENDER> senderType;
    private final InjectorSettings<SENDER> injectorSettings;
    private final ExecuteResultHandler<SENDER> executeResultHandler;
    private RegistryPlatform<SENDER> registryPlatform;
    private CommandStateFactory<SENDER> commandStateFactory;
    private final List<LiteCommandsPreProcess<SENDER>> preProcess;
    private final List<LiteCommandsPostProcess<SENDER>> postProcess;
    private final Set<Consumer<CommandStateFactory<SENDER>>> commandStateFactoryEditors;
    private final CommandEditorRegistry editorRegistry;
    private final Set<Class<?>> commandsClasses;
    private final Set<Object> commandsInstances;
    private final ArgumentsRegistry<SENDER> argumentsRegistry;
    
    private LiteCommandsBuilderImpl(final Class<SENDER> senderType) {
        this.injectorSettings = InjectorProvider.settings();
        this.executeResultHandler = new ExecuteResultHandler<SENDER>();
        this.preProcess = new ArrayList<LiteCommandsPreProcess<SENDER>>();
        this.postProcess = new ArrayList<LiteCommandsPostProcess<SENDER>>();
        this.commandStateFactoryEditors = new HashSet<Consumer<CommandStateFactory<SENDER>>>();
        this.editorRegistry = new CommandEditorRegistry();
        this.commandsClasses = new HashSet<Class<?>>();
        this.commandsInstances = new HashSet<Object>();
        this.argumentsRegistry = new ArgumentsRegistry<SENDER>();
        this.senderType = senderType;
    }
    
    @Override
    public LiteCommandsBuilderImpl<SENDER> platform(final RegistryPlatform<SENDER> registryPlatform) {
        this.registryPlatform = registryPlatform;
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> commandFactory(final CommandStateFactory<SENDER> factory) {
        this.commandStateFactory = factory;
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> configureFactory(final Consumer<CommandStateFactory<SENDER>> consumer) {
        this.commandStateFactoryEditors.add(consumer);
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> commandEditor(final Class<?> commandClass, final CommandEditor commandEditor) {
        this.editorRegistry.registerEditor(commandClass, commandEditor);
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> commandEditor(final String name, final CommandEditor commandEditor) {
        this.editorRegistry.registerEditor(name, commandEditor);
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> commandGlobalEditor(final CommandEditor commandsEditor) {
        this.editorRegistry.registerGlobalEditor(commandsEditor);
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> schematicGenerator(final SchematicGenerator schematicGenerator) {
        this.executeResultHandler.setSchematicGenerator(schematicGenerator);
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> schematicFormat(final SchematicFormat schematicFormat) {
        this.executeResultHandler.setSchematicFormat(schematicFormat);
        return this;
    }
    
    @Override
    public <T> LiteCommandsBuilderImpl<SENDER> resultHandler(final Class<T> on, final Handler<SENDER, T> handler) {
        this.executeResultHandler.registerHandler(on, handler);
        return this;
    }
    
    @Override
    public <FROM, TO> LiteCommandsBuilder<SENDER> redirectResult(final Class<FROM> from, final Class<TO> to, final Redirector<FROM, TO> redirector) {
        this.executeResultHandler.registerRedirector(from, to, redirector);
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> invalidUsageHandler(final InvalidUsageHandler<SENDER> handler) {
        return this.resultHandler(Schematic.class, (Handler<SENDER, Schematic>)handler);
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> permissionHandler(final PermissionHandler<SENDER> handler) {
        return this.resultHandler(RequiredPermissions.class, (Handler<SENDER, RequiredPermissions>)handler);
    }
    
    @Override
    public LiteCommandsBuilderImpl<SENDER> executorFactory(final CommandStateFactory<SENDER> commandStateFactory) {
        this.commandStateFactory = commandStateFactory;
        return this;
    }
    
    @Override
    public LiteCommandsBuilderImpl<SENDER> command(final Class<?>... commandClass) {
        this.commandsClasses.addAll(Arrays.asList(commandClass));
        return this;
    }
    
    @Override
    public LiteCommandsBuilderImpl<SENDER> commandInstance(final Object... commandInstance) {
        this.commandsInstances.addAll(Arrays.asList(commandInstance));
        return this;
    }
    
    @Override
    public <T> LiteCommandsBuilderImpl<SENDER> typeBind(final Class<T> type, final Supplier<T> supplier) {
        this.injectorSettings.typeBind(type, supplier);
        return this;
    }
    
    @Override
    public <T> LiteCommandsBuilder<SENDER> typeBind(final Class<T> type, final TypeBind<T> typeBind) {
        this.injectorSettings.typeBind(type, typeBind);
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> typeUnsafeBind(final Class<?> type, final TypeBind<?> typeBind) {
        this.injectorSettings.typeUnsafeBind(type, typeBind);
        return this;
    }
    
    @Override
    public <T, A extends Annotation> LiteCommandsBuilder<SENDER> annotatedBind(final Class<T> type, final Class<A> annotationType, final AnnotationBind<T, SENDER, A> annotationBind) {
        this.injectorSettings.annotationBind(type, annotationType, annotationBind);
        return this;
    }
    
    @Override
    public <T> LiteCommandsBuilderImpl<SENDER> contextualBind(final Class<T> on, final Contextual<SENDER, T> contextual) {
        this.injectorSettings.contextualBind(on, contextual);
        return this;
    }
    
    @Override
    public <T> LiteCommandsBuilder<SENDER> argument(final Class<T> on, final OneArgument<T> argument) {
        return this.argumentMultilevel(on, (MultilevelArgument<T>)argument);
    }
    
    @Override
    public <T> LiteCommandsBuilder<SENDER> argument(final Class<T> on, final String by, final OneArgument<T> argument) {
        return this.argumentMultilevel(on, by, argument);
    }
    
    @Override
    public <T> LiteCommandsBuilderImpl<SENDER> argumentMultilevel(final Class<T> on, final MultilevelArgument<T> argument) {
        this.argument((Class<Annotation>)Arg.class, (Class<?>)on, (Argument<SENDER, Annotation>)new SimpleMultilevelArgument((MultilevelArgument<Object>)argument));
        this.argument((Class<Annotation>)Opt.class, (Class<?>)on, (Argument<SENDER, Annotation>)new OptionArgument((Class<Object>)on, (MultilevelArgument<Object>)argument));
        return this;
    }
    
    @Override
    public <T> LiteCommandsBuilder<SENDER> argumentMultilevel(final Class<T> on, final String by, final MultilevelArgument<T> argument) {
        this.argument((Class<Annotation>)Arg.class, (Class<?>)on, by, (Argument<SENDER, Annotation>)new SimpleMultilevelArgument((MultilevelArgument<Object>)argument));
        this.argument((Class<Annotation>)Opt.class, (Class<?>)on, by, (Argument<SENDER, Annotation>)new OptionArgument((Class<Object>)on, (MultilevelArgument<Object>)argument));
        return this;
    }
    
    @Override
    public <A extends Annotation> LiteCommandsBuilderImpl<SENDER> argument(final Class<A> annotation, final Class<?> on, final Argument<SENDER, A> argument) {
        this.argumentsRegistry.register(annotation, on, argument);
        return this;
    }
    
    @Override
    public <A extends Annotation> LiteCommandsBuilderImpl<SENDER> argument(final Class<A> annotation, final Class<?> on, final String by, final Argument<SENDER, A> argument) {
        this.argumentsRegistry.register(annotation, on, by, argument);
        return this;
    }
    
    @Override
    public Class<SENDER> getSenderType() {
        return this.senderType;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> beforeRegister(final LiteCommandsPreProcess<SENDER> preProcess) {
        this.preProcess.add(preProcess);
        return this;
    }
    
    @Override
    public LiteCommandsBuilder<SENDER> afterRegister(final LiteCommandsPostProcess<SENDER> postProcess) {
        this.postProcess.add(postProcess);
        return this;
    }
    
    @Override
    public LiteCommands<SENDER> register() {
        if (this.registryPlatform == null) {
            throw new IllegalStateException("Registry platform is not set");
        }
        for (final LiteCommandsPreProcess<SENDER> process : this.preProcess) {
            process.process(this, this.registryPlatform, this.executeResultHandler, this.injectorSettings.create());
        }
        final CommandService<SENDER> commandService = new CommandService<SENDER>(this.registryPlatform, this.executeResultHandler);
        final Injector<SENDER> injector = this.injectorSettings.create();
        final LiteCommands<SENDER> liteCommands = new LiteCommandsImpl<SENDER>(commandService, this.senderType, injector);
        if (this.commandStateFactory == null) {
            this.commandStateFactory = new LiteCommandFactory<SENDER>(injector, this.argumentsRegistry, this.editorRegistry);
        }
        for (final Consumer<CommandStateFactory<SENDER>> editor : this.commandStateFactoryEditors) {
            editor.accept(this.commandStateFactory);
        }
        for (final Class<?> commandsClass : this.commandsClasses) {
            final Object command = injector.createInstance(commandsClass);
            this.commandsInstances.add(command);
        }
        final List<CommandSection<SENDER>> commandSections = new ArrayList<CommandSection<SENDER>>();
        for (final Object instance : this.commandsInstances) {
            final Option<List<CommandSection<SENDER>>> listOption = this.commandStateFactory.create(instance);
            if (listOption.isEmpty()) {
                continue;
            }
            final List<CommandSection<SENDER>> currentCommands = listOption.get();
        Label_0328:
            for (final CommandSection<SENDER> currentCommand : currentCommands) {
                for (final CommandSection<SENDER> commandSection : commandSections) {
                    if (commandSection.isSimilar(currentCommand.getName())) {
                        commandSection.mergeSection(currentCommand);
                        continue Label_0328;
                    }
                }
                commandSections.add(currentCommand);
            }
        }
        for (final CommandSection<SENDER> commandSection2 : commandSections) {
            commandService.register(commandSection2);
        }
        for (final LiteCommandsPostProcess<SENDER> process2 : this.postProcess) {
            process2.process(this, this.registryPlatform, injector, this.executeResultHandler, commandService);
        }
        return liteCommands;
    }
    
    public static <T> LiteCommandsBuilder<T> builder(final Class<T> senderType) {
        return new LiteCommandsBuilderImpl<T>(senderType);
    }
}
