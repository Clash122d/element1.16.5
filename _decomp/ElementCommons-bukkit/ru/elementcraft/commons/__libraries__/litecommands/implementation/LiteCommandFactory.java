// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import java.util.stream.Stream;
import java.lang.reflect.Parameter;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Argument;
import ru.elementcraft.commons.__libraries__.litecommands.argument.By;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injectable;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ArgumentExecutor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectException;
import ru.elementcraft.commons.__libraries__.panda_std.stream.PandaStream;
import java.util.Collection;
import java.lang.reflect.Method;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandEditor;
import java.lang.annotation.Annotation;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandState;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandEditorRegistry;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandStateFactoryProcessor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandStateFactory;

class LiteCommandFactory<SENDER> implements CommandStateFactory<SENDER>
{
    private final Injector<SENDER> injector;
    private final ArgumentsRegistry<SENDER> argumentsRegistry;
    private final Set<CommandStateFactoryProcessor> processors;
    private final CommandEditorRegistry editorRegistry;
    private final Set<FactoryAnnotationResolver<?>> annotationResolvers;
    
    LiteCommandFactory(final Injector<SENDER> injector, final ArgumentsRegistry<SENDER> argumentsRegistry, final CommandEditorRegistry editorRegistry) {
        this.processors = new HashSet<CommandStateFactoryProcessor>();
        this.annotationResolvers = new HashSet<FactoryAnnotationResolver<?>>();
        this.injector = injector;
        this.argumentsRegistry = argumentsRegistry;
        this.editorRegistry = editorRegistry;
    }
    
    @Override
    public Option<List<CommandSection<SENDER>>> create(final Object instance) {
        final CommandState state = this.createState(instance);
        if (state.getName() == null || state.isCanceled()) {
            return Option.none();
        }
        final CommandSection<SENDER> section = this.stateToSection(state, instance);
        final List<CommandSection<SENDER>> sections = this.unpackEmptySection(section);
        return Option.of(sections);
    }
    
    private List<CommandSection<SENDER>> unpackEmptySection(final CommandSection<SENDER> section) {
        if (!section.getName().isEmpty()) {
            return Collections.singletonList(section);
        }
        if (!section.executors().isEmpty()) {
            throw new IllegalStateException("Empty section cannot have executors without name");
        }
        return section.childrenSection().stream().flatMap(child -> this.unpackEmptySection(child).stream()).peek(unpackedSection -> unpackedSection.meta().applyCommandMeta(section.meta())).collect((Collector<? super Object, ?, List<CommandSection<SENDER>>>)Collectors.toList());
    }
    
    @Override
    public <A extends Annotation> void annotationResolver(final FactoryAnnotationResolver<A> resolver) {
        this.annotationResolvers.add(resolver);
    }
    
    @Override
    public <T> void editor(final Class<T> on, final CommandEditor editor) {
        this.editorRegistry.registerEditor(on, editor);
    }
    
    @Override
    public void editor(final String name, final CommandEditor editor) {
        this.editorRegistry.registerEditor(name, editor);
    }
    
    @Override
    public void stateProcessor(final CommandStateFactoryProcessor processor) {
        this.processors.add(processor);
    }
    
    private CommandState createState(final Object instance) {
        final Class<?> commandClass = instance.getClass();
        CommandState rootCommandState = new CommandState().cancel(true);
        for (final Annotation annotation : commandClass.getAnnotations()) {
            for (final FactoryAnnotationResolver<? extends Annotation> resolver : this.annotationResolvers) {
                if (!annotation.annotationType().equals(resolver.getAnnotationClass())) {
                    continue;
                }
                final Option<CommandState> resolve = resolver.tryResolve(annotation, rootCommandState);
                if (!resolve.isPresent()) {
                    continue;
                }
                rootCommandState = resolve.get().cancel(false);
            }
        }
        for (final Method method : commandClass.getDeclaredMethods()) {
            CommandState potentialMethodState = new CommandState().cancel(true);
            for (final Annotation annotation2 : method.getAnnotations()) {
                for (final FactoryAnnotationResolver<? extends Annotation> resolver2 : this.annotationResolvers) {
                    if (!annotation2.annotationType().equals(resolver2.getAnnotationClass())) {
                        continue;
                    }
                    final Option<CommandState> resolve2 = resolver2.tryResolve(annotation2, potentialMethodState);
                    if (!resolve2.isPresent()) {
                        continue;
                    }
                    potentialMethodState = resolve2.get().cancel(false);
                }
            }
            rootCommandState = rootCommandState.mergeMethod(method, potentialMethodState);
        }
        for (final CommandStateFactoryProcessor processor : this.processors) {
            rootCommandState = processor.process(rootCommandState);
        }
        return (CommandState)this.editorRegistry.apply(commandClass, rootCommandState);
    }
    
    private CommandSection<SENDER> stateToSection(final CommandState state, final Object instance) {
        CommandSection<SENDER> section = new LiteCommandSection<SENDER>(state.getName(), state.getAliases());
        section.meta().applyCommandMeta(state.getMeta());
        section = this.resolveStateOnSection(section, instance, state);
        final PandaStream<Object> flatMap = PandaStream.of(instance.getClass().getDeclaredClasses()).mapOpt(type -> Option.supplyThrowing(InjectException.class, () -> this.injector.createInstance((Class<Option<Object>>)type))).mapOpt(this::create).flatMap(commandSections -> commandSections);
        final CommandSection<SENDER> obj = section;
        Objects.requireNonNull(obj);
        flatMap.forEach((Consumer<? super Object>)obj::childSection);
        return section;
    }
    
    private CommandSection<SENDER> stateToSection(final CommandState state, final Object instance, final CommandMeta before) {
        CommandSection<SENDER> section = new LiteCommandSection<SENDER>(state.getName(), state.getAliases());
        section.meta().applyCommandMeta(state.getMeta());
        section.meta().applyCommandMeta(before);
        section = this.resolveStateOnSection(section, instance, state);
        return section;
    }
    
    private CommandSection<SENDER> resolveStateOnSection(CommandSection<SENDER> section, final Object instance, final CommandState state) {
        for (final CommandState child : state.getChildren()) {
            if (child.isCanceled()) {
                continue;
            }
            final CommandSection<SENDER> subSection = this.stateToSection(child, instance, section.meta());
            section.childSection(subSection);
        }
        for (final Map.Entry<Method, CommandState> entry : state.getExecutors().entrySet()) {
            if (entry.getValue().isCanceled()) {
                continue;
            }
            final ArgumentExecutor<SENDER> argumentExecutor = this.createExecutor(instance, entry.getKey(), entry.getValue());
            section.executor(argumentExecutor);
        }
        for (final CommandState.Route route : state.getRoutesBefore()) {
            final LiteCommandSection<SENDER> before = new LiteCommandSection<SENDER>(route.getName(), route.getAliases());
            before.childSection(section);
            section = before;
        }
        return section;
    }
    
    private ArgumentExecutor<SENDER> createExecutor(final Object object, final Method method, final CommandState state) {
        final MethodExecutor<SENDER> methodExecutor = new MethodExecutor<SENDER>(object, method, this.injector);
        final List<AnnotatedParameterImpl<SENDER, ?>> arguments = new ArrayList<AnnotatedParameterImpl<SENDER, ?>>();
        for (final Parameter parameter : method.getParameters()) {
            for (final Annotation annotation : parameter.getAnnotations()) {
                final Class<? extends Annotation> annotationType = annotation.annotationType();
                if (annotationType.isAnnotationPresent(Injectable.class)) {
                    final By by = parameter.getAnnotation(By.class);
                    final Option<Argument<SENDER, ?>> argumentOption = (by != null) ? this.argumentsRegistry.getArgument(annotationType, parameter, by.value()) : this.argumentsRegistry.getArgument(annotationType, parameter);
                    if (argumentOption.isEmpty()) {
                        throw new IllegalArgumentException("No argument registered for annotation @" + annotationType.getSimpleName() + " and type " + parameter.getType().getSimpleName());
                    }
                    arguments.add(this.castAndCreateAnnotated(parameter, annotation, argumentOption.get()));
                }
            }
        }
        final LiteArgumentExecutor<SENDER> executor = LiteArgumentExecutor.of(arguments, methodExecutor);
        executor.meta().applyCommandMeta(state.getMeta());
        return executor;
    }
    
    private <T, A extends Annotation> AnnotatedParameterImpl<T, A> castAndCreateAnnotated(final Parameter parameter, final Annotation annotation, final Argument<T, A> argument) {
        return new AnnotatedParameterImpl<T, A>((A)annotation, parameter, argument);
    }
}
