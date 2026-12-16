// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context;

import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation.AnnotationAccessor;
import java.util.Objects;
import java.util.Collections;
import java.util.function.Supplier;
import java.util.NoSuchElementException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.function.Function;
import java.util.Optional;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionFormatter;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import java.util.HashMap;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionRegistry;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.FlagContext;
import java.util.List;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.MutableCloudKeyContainer;

@API(status = API.Status.STABLE)
public class CommandContext<C> implements MutableCloudKeyContainer
{
    private final List<ParsingContext<C>> parsingContexts;
    private final FlagContext flagContext;
    private final Map<CloudKey<?>, Object> internalStorage;
    private final C commandSender;
    private final boolean suggestions;
    private final CaptionRegistry<C> captionRegistry;
    private final CommandManager<C> commandManager;
    private volatile Command<C> currentCommand;
    
    @API(status = API.Status.STABLE)
    public CommandContext(final C commandSender, final CommandManager<C> commandManager) {
        this(false, commandSender, (CommandManager<Object>)commandManager);
    }
    
    @API(status = API.Status.STABLE)
    public CommandContext(final boolean suggestions, final C commandSender, final CommandManager<C> commandManager) {
        this.parsingContexts = new LinkedList<ParsingContext<C>>();
        this.flagContext = FlagContext.create();
        this.internalStorage = new HashMap<CloudKey<?>, Object>();
        this.currentCommand = null;
        this.commandSender = commandSender;
        this.suggestions = suggestions;
        this.commandManager = commandManager;
        this.captionRegistry = commandManager.captionRegistry();
    }
    
    public String formatCaption(final Caption caption, final CaptionVariable... variables) {
        return this.formatCaption(this.commandManager.captionFormatter(), caption, variables);
    }
    
    public String formatCaption(final Caption caption, final List<CaptionVariable> variables) {
        return this.formatCaption(this.commandManager.captionFormatter(), caption, variables);
    }
    
    public <T> T formatCaption(final CaptionFormatter<C, T> formatter, final Caption caption, final CaptionVariable... variables) {
        return formatter.formatCaption(caption, this.commandSender, this.captionRegistry.caption(caption, this.commandSender), variables);
    }
    
    public <T> T formatCaption(final CaptionFormatter<C, T> formatter, final Caption caption, final List<CaptionVariable> variables) {
        return formatter.formatCaption(caption, this.commandSender, this.captionRegistry.caption(caption, this.commandSender), variables);
    }
    
    @API(status = API.Status.STABLE)
    public C sender() {
        return this.commandSender;
    }
    
    @API(status = API.Status.STABLE)
    public boolean hasPermission(final Permission permission) {
        return this.commandManager.testPermission(this.commandSender, permission).allowed();
    }
    
    @API(status = API.Status.STABLE)
    public boolean hasPermission(final String permission) {
        return this.commandManager.hasPermission(this.commandSender, permission);
    }
    
    public boolean isSuggestions() {
        return this.suggestions;
    }
    
    @Override
    public <T> void store(final String key, final T value) {
        this.internalStorage.put(CloudKey.of(key), value);
    }
    
    @Override
    public <T> void store(final CloudKey<T> key, final T value) {
        this.internalStorage.put(key, value);
    }
    
    @Override
    public boolean contains(final CloudKey<?> key) {
        return this.internalStorage.containsKey(key);
    }
    
    @Override
    public <T> Optional<T> optional(final CloudKey<T> key) {
        final Object value = this.internalStorage.get(key);
        if (value != null) {
            final T castedValue = (T)value;
            return Optional.of(castedValue);
        }
        return Optional.empty();
    }
    
    @Override
    public <T> Optional<T> optional(final String key) {
        final Object value = this.internalStorage.get(CloudKey.of(key));
        if (value != null) {
            final T castedValue = (T)value;
            return Optional.of(castedValue);
        }
        return Optional.empty();
    }
    
    @Override
    public void remove(final CloudKey<?> key) {
        this.internalStorage.remove(key);
    }
    
    @Override
    public <T> T computeIfAbsent(final CloudKey<T> key, final Function<CloudKey<T>, T> defaultFunction) {
        final T castedValue = (T)this.internalStorage.computeIfAbsent(key, k -> defaultFunction.apply(k));
        return castedValue;
    }
    
    @API(status = API.Status.STABLE)
    public CommandInput rawInput() {
        return this.getOrDefault("__raw_input__", CommandInput.empty()).copy();
    }
    
    @API(status = API.Status.MAINTAINED)
    public ParsingContext<C> createParsingContext(final CommandComponent<C> component) {
        final ParsingContext<C> parsingContext = new ParsingContext<C>(component);
        this.parsingContexts.add(parsingContext);
        return parsingContext;
    }
    
    @API(status = API.Status.MAINTAINED)
    public ParsingContext<C> parsingContext(final CommandComponent<C> component) {
        return this.parsingContexts.stream().filter(context -> context.component().equals(component)).findFirst().orElseThrow((Supplier<? extends Throwable>)NoSuchElementException::new);
    }
    
    @API(status = API.Status.MAINTAINED)
    public ParsingContext<C> parsingContext(final int position) {
        return this.parsingContexts.get(position);
    }
    
    @API(status = API.Status.MAINTAINED)
    public ParsingContext<C> parsingContext(final String name) {
        return this.parsingContexts.stream().filter(context -> context.component().name().equals(name)).findFirst().orElseThrow((Supplier<? extends Throwable>)NoSuchElementException::new);
    }
    
    @API(status = API.Status.MAINTAINED)
    public List<ParsingContext<C>> parsingContexts() {
        return Collections.unmodifiableList((List<? extends ParsingContext<C>>)this.parsingContexts);
    }
    
    public FlagContext flags() {
        return this.flagContext;
    }
    
    public Command<C> command() {
        if (this.currentCommand == null) {
            throw new IllegalStateException("The current command is only available once a command has been parsed. Mainly from execution handlers and post processors.");
        }
        return this.currentCommand;
    }
    
    @API(status = API.Status.INTERNAL)
    public void command(final Command<C> command) {
        this.currentCommand = Objects.requireNonNull(command, "command");
    }
    
    @API(status = API.Status.STABLE)
    public <T> Optional<T> inject(final Class<T> clazz) {
        if (this.commandManager == null) {
            throw new UnsupportedOperationException("Cannot retrieve injectable values from a command context that is not associated with a command manager");
        }
        return this.commandManager.parameterInjectorRegistry().getInjectable(clazz, this, AnnotationAccessor.empty());
    }
    
    @API(status = API.Status.STABLE)
    public <T> Optional<T> inject(final TypeToken<T> type) {
        if (this.commandManager == null) {
            throw new UnsupportedOperationException("Cannot retrieve injectable values from a command context that is not associated with a command manager");
        }
        return this.commandManager.parameterInjectorRegistry().getInjectable(type, this, AnnotationAccessor.empty());
    }
    
    @Override
    public final Map<CloudKey<?>, ?> all() {
        return Collections.unmodifiableMap((Map<? extends CloudKey<?>, ?>)this.internalStorage);
    }
}
