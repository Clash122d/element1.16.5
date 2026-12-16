// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector;

import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.lang.reflect.WildcardType;
import java.lang.reflect.ParameterizedType;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.entity.Entity;
import java.util.concurrent.Executor;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCommandContextKeys;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import com.google.common.base.Suppliers;
import java.lang.reflect.Field;
import java.util.function.Predicate;
import java.util.Objects;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.function.Supplier;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.StringReader;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.MinecraftArgumentTypes;
import org.bukkit.NamespacedKey;
import com.mojang.brigadier.arguments.ArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.parser.WrappedBrigadierParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

final class SelectorUtils
{
    private SelectorUtils() {
    }
    
    private static <C, T> ArgumentParser<C, T> createModernParser(final boolean single, final boolean playersOnly, final SelectorMapper<T> mapper) {
        if (CraftBukkitReflection.MAJOR_REVISION < 13) {
            return null;
        }
        final WrappedBrigadierParser<C, Object> wrappedBrigParser = new WrappedBrigadierParser<C, Object>(() -> createEntityArgument(single, playersOnly), EntityArgumentParseFunction.INSTANCE);
        return new ModernSelectorParser<C, T>(wrappedBrigParser, mapper);
    }
    
    private static ArgumentType<Object> createEntityArgument(final boolean single, final boolean playersOnly) {
        final Constructor<?> constructor = MinecraftArgumentTypes.getClassByKey(NamespacedKey.minecraft("entity")).getDeclaredConstructors()[0];
        constructor.setAccessible(true);
        try {
            return (ArgumentType<Object>)constructor.newInstance(single, playersOnly);
        }
        catch (final ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    private static <X extends Throwable> RuntimeException rethrow(final Throwable t) throws X, Throwable {
        throw t;
    }
    
    private static final class EntityArgumentParseFunction implements WrappedBrigadierParser.ParseFunction<Object>
    {
        static final EntityArgumentParseFunction INSTANCE;
        
        @Override
        public Object apply(final ArgumentType<Object> type, final StringReader reader) throws CommandSyntaxException {
            final Method specialParse = CraftBukkitReflection.findMethod(type.getClass(), "parse", StringReader.class, Boolean.TYPE);
            if (specialParse == null) {
                return type.parse(reader);
            }
            try {
                return specialParse.invoke(type, reader, true);
            }
            catch (final InvocationTargetException ex) {
                final Throwable cause = ex.getCause();
                if (cause instanceof CommandSyntaxException) {
                    throw (CommandSyntaxException)cause;
                }
                throw new RuntimeException(ex);
            }
            catch (final ReflectiveOperationException ex2) {
                throw new RuntimeException(ex2);
            }
        }
        
        static {
            INSTANCE = new EntityArgumentParseFunction();
        }
    }
    
    private abstract static class SelectorParser<C, T> implements ArgumentParser.FutureArgumentParser<C, T>, SelectorMapper<T>, SuggestionProvider<C>
    {
        protected static final Supplier<Object> NO_PLAYERS_EXCEPTION_TYPE;
        protected static final Supplier<Object> NO_ENTITIES_EXCEPTION_TYPE;
        private final ArgumentParser<C, T> modernParser;
        
        protected SelectorParser(final boolean single, final boolean playersOnly) {
            this.modernParser = (ArgumentParser<C, T>)createModernParser(single, playersOnly, (SelectorMapper<Object>)this);
        }
        
        protected CompletableFuture<ArgumentParseResult<T>> legacyParse(final CommandContext<C> commandContext, final CommandInput commandInput) {
            return ArgumentParseResult.failureFuture(new SelectorUnsupportedException(commandContext, this.getClass()));
        }
        
        protected Iterable<Suggestion> legacySuggestions(final CommandContext<C> commandContext, final CommandInput input) {
            return (Iterable<Suggestion>)Collections.emptyList();
        }
        
        @Override
        public CompletableFuture<ArgumentParseResult<T>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
            if (this.modernParser != null) {
                return this.modernParser.parseFuture(commandContext, commandInput);
            }
            return this.legacyParse(commandContext, commandInput);
        }
        
        @Override
        public CompletableFuture<? extends Iterable<? extends Suggestion>> suggestionsFuture(final CommandContext<C> commandContext, final CommandInput input) {
            if (this.modernParser != null) {
                return this.modernParser.suggestionProvider().suggestionsFuture(commandContext, input);
            }
            return CompletableFuture.completedFuture(this.legacySuggestions(commandContext, input));
        }
        
        private static Object findExceptionType(final String type) {
            final Field[] fields = MinecraftArgumentTypes.getClassByKey(NamespacedKey.minecraft("entity")).getDeclaredFields();
            return Arrays.stream(fields).filter(field -> Modifier.isStatic(field.getModifiers()) && field.getType() == SimpleCommandExceptionType.class).map(field -> {
                try {
                    final Object fieldValue = field.get(null);
                    if (fieldValue == null) {
                        return null;
                    }
                    else {
                        final Field messageField = SimpleCommandExceptionType.class.getDeclaredField("message");
                        messageField.setAccessible(true);
                        if (messageField.get(fieldValue).toString().contains(type)) {
                            return fieldValue;
                        }
                    }
                }
                catch (final ReflectiveOperationException ex) {
                    throw new RuntimeException(ex);
                }
                return null;
            }).filter(Objects::nonNull).findFirst().orElseThrow(() -> {
                new IllegalArgumentException("Could not find exception type '" + type + "'");
                return;
            });
        }
        
        static {
            NO_PLAYERS_EXCEPTION_TYPE = (Supplier)Suppliers.memoize(() -> findExceptionType("argument.entity.notfound.player"));
            NO_ENTITIES_EXCEPTION_TYPE = (Supplier)Suppliers.memoize(() -> findExceptionType("argument.entity.notfound.entity"));
        }
        
        protected static final class Thrower
        {
            private final Object type;
            
            Thrower(final Object simpleCommandExceptionType) {
                this.type = simpleCommandExceptionType;
            }
            
            void throwIt() {
                throw rethrow((Throwable)((SimpleCommandExceptionType)this.type).create());
            }
        }
    }
    
    abstract static class EntitySelectorParser<C, T> extends SelectorParser<C, T>
    {
        protected EntitySelectorParser(final boolean single) {
            super(single, false);
        }
    }
    
    abstract static class PlayerSelectorParser<C, T> extends SelectorParser<C, T>
    {
        protected PlayerSelectorParser(final boolean single) {
            super(single, true);
        }
        
        @Override
        protected Iterable<Suggestion> legacySuggestions(final CommandContext<C> commandContext, final CommandInput input) {
            final List<Suggestion> suggestions = new ArrayList<Suggestion>();
            for (final Player player : Bukkit.getOnlinePlayers()) {
                final CommandSender bukkit = commandContext.get(BukkitCommandContextKeys.BUKKIT_COMMAND_SENDER);
                if (bukkit instanceof Player && !((Player)bukkit).canSee(player)) {
                    continue;
                }
                suggestions.add(Suggestion.suggestion(player.getName()));
            }
            return suggestions;
        }
    }
    
    private static class ModernSelectorParser<C, T> implements ArgumentParser.FutureArgumentParser<C, T>, SuggestionProvider<C>
    {
        private final WrappedBrigadierParser<C, Object> wrappedBrigadierParser;
        private final SelectorMapper<T> mapper;
        
        ModernSelectorParser(final WrappedBrigadierParser<C, Object> wrapperBrigParser, final SelectorMapper<T> mapper) {
            this.wrappedBrigadierParser = wrapperBrigParser;
            this.mapper = mapper;
        }
        
        @Override
        public CompletableFuture<ArgumentParseResult<T>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
            return CompletableFuture.supplyAsync(() -> {
                final CommandInput originalCommandInput = commandInput.copy();
                final ArgumentParseResult<Object> result = this.wrappedBrigadierParser.parse(commandContext, commandInput);
                if (result.failure().isPresent()) {
                    return result;
                }
                else {
                    final String input = originalCommandInput.difference(commandInput);
                    try {
                        return (ArgumentParseResult<Object>)ArgumentParseResult.success(this.mapper.mapResult(input, new EntitySelectorWrapper(commandContext, result.parsedValue().get())));
                    }
                    catch (final CommandSyntaxException ex) {
                        return ArgumentParseResult.failure((Throwable)ex);
                    }
                    catch (final Exception ex2) {
                        throw rethrow(ex2);
                    }
                }
            }, commandContext.get(BukkitCommandContextKeys.SENDER_SCHEDULER_EXECUTOR));
        }
        
        @Override
        public CompletableFuture<? extends Iterable<? extends Suggestion>> suggestionsFuture(final CommandContext<C> commandContext, final CommandInput input) {
            final Object commandSourceStack = commandContext.get("_cloud_brigadier_native_sender");
            final Field bypassField = CraftBukkitReflection.findField(commandSourceStack.getClass(), "bypassSelectorPermissions");
            try {
                boolean prev = false;
                try {
                    if (bypassField != null) {
                        prev = bypassField.getBoolean(commandSourceStack);
                        bypassField.setBoolean(commandSourceStack, true);
                    }
                    return CompletableFuture.completedFuture((Iterable)this.wrappedBrigadierParser.suggestionProvider().suggestionsFuture(commandContext, input).join());
                }
                finally {
                    if (bypassField != null) {
                        bypassField.setBoolean(commandSourceStack, prev);
                    }
                }
            }
            catch (final ReflectiveOperationException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
    
    static final class EntitySelectorWrapper
    {
        private static volatile Methods methods;
        private final CommandContext<?> commandContext;
        private final Object selector;
        
        EntitySelectorWrapper(final CommandContext<?> commandContext, final Object selector) {
            this.commandContext = commandContext;
            this.selector = selector;
        }
        
        private static Methods methods(final CommandContext<?> commandContext, final Object selector) {
            if (EntitySelectorWrapper.methods == null) {
                synchronized (Methods.class) {
                    if (EntitySelectorWrapper.methods == null) {
                        EntitySelectorWrapper.methods = new Methods(commandContext, selector);
                    }
                }
            }
            return EntitySelectorWrapper.methods;
        }
        
        private Methods methods() {
            return methods(this.commandContext, this.selector);
        }
        
        Entity singleEntity() {
            return reflectiveOperation(() -> this.methods().getBukkitEntity.invoke(this.methods().entity.invoke(this.selector, this.commandContext.get("_cloud_brigadier_native_sender")), new Object[0]));
        }
        
        Player singlePlayer() {
            return reflectiveOperation(() -> this.methods().getBukkitEntity.invoke(this.methods().player.invoke(this.selector, this.commandContext.get("_cloud_brigadier_native_sender")), new Object[0]));
        }
        
        List<Entity> entities() {
            final List<Object> internalEntities = reflectiveOperation(() -> this.methods().entities.invoke(this.selector, this.commandContext.get("_cloud_brigadier_native_sender")));
            return internalEntities.stream().map(o -> reflectiveOperation(() -> this.methods().getBukkitEntity.invoke(o, new Object[0]))).collect((Collector<? super Object, ?, List<Entity>>)Collectors.toList());
        }
        
        List<Player> players() {
            final List<Object> serverPlayers = reflectiveOperation(() -> this.methods().players.invoke(this.selector, this.commandContext.get("_cloud_brigadier_native_sender")));
            return serverPlayers.stream().map(o -> reflectiveOperation(() -> this.methods().getBukkitEntity.invoke(o, new Object[0]))).collect((Collector<? super Object, ?, List<Player>>)Collectors.toList());
        }
        
        private static <T> T reflectiveOperation(final ReflectiveOperation<T> op) {
            try {
                return op.run();
            }
            catch (final InvocationTargetException ex) {
                if (ex.getCause() instanceof CommandSyntaxException) {
                    throw rethrow(ex.getCause());
                }
                throw new RuntimeException(ex);
            }
            catch (final ReflectiveOperationException ex2) {
                throw new RuntimeException(ex2);
            }
        }
        
        private static final class Methods
        {
            private Method getBukkitEntity;
            private Method entity;
            private Method player;
            private Method entities;
            private Method players;
            
            Methods(final CommandContext<?> commandContext, final Object selector) {
                final Object nativeSender = commandContext.get("_cloud_brigadier_native_sender");
                final Class<?> nativeSenderClass = nativeSender.getClass();
                for (final Method method : selector.getClass().getDeclaredMethods()) {
                    if (method.getParameterCount() == 1 && method.getParameterTypes()[0].equals(nativeSenderClass)) {
                        if (Modifier.isPublic(method.getModifiers())) {
                            final Class<?> returnType = method.getReturnType();
                            if (List.class.isAssignableFrom(returnType)) {
                                final ParameterizedType stringListType = (ParameterizedType)method.getGenericReturnType();
                                Type listType;
                                for (listType = stringListType.getActualTypeArguments()[0]; listType instanceof WildcardType; listType = ((WildcardType)listType).getUpperBounds()[0]) {}
                                final Class<?> clazz = (listType instanceof Class) ? ((Class)listType) : GenericTypeReflector.erase(listType);
                                final Method getBukkitEntity = findGetBukkitEntityMethod(clazz);
                                if (getBukkitEntity != null) {
                                    final Class<?> bukkitType = getBukkitEntity.getReturnType();
                                    if (Player.class.isAssignableFrom(bukkitType)) {
                                        if (this.players != null) {
                                            throw new IllegalStateException();
                                        }
                                        this.players = method;
                                    }
                                    else {
                                        if (this.entities != null) {
                                            throw new IllegalStateException();
                                        }
                                        this.entities = method;
                                    }
                                }
                            }
                            else if (returnType != Void.TYPE) {
                                final Method getBukkitEntity2 = findGetBukkitEntityMethod(returnType);
                                if (getBukkitEntity2 != null) {
                                    final Class<?> bukkitType2 = getBukkitEntity2.getReturnType();
                                    if (Player.class.isAssignableFrom(bukkitType2)) {
                                        if (this.player != null) {
                                            throw new IllegalStateException();
                                        }
                                        this.player = method;
                                    }
                                    else {
                                        if (this.entity != null || this.getBukkitEntity != null) {
                                            throw new IllegalStateException();
                                        }
                                        this.entity = method;
                                        this.getBukkitEntity = getBukkitEntity2;
                                    }
                                }
                            }
                        }
                    }
                }
                Objects.requireNonNull(this.getBukkitEntity, "Failed to locate getBukkitEntity method");
                Objects.requireNonNull(this.player, "Failed to locate findPlayer method");
                Objects.requireNonNull(this.entity, "Failed to locate findEntity method");
                Objects.requireNonNull(this.players, "Failed to locate findPlayers method");
                Objects.requireNonNull(this.entities, "Failed to locate findEntities method");
            }
            
            private static Method findGetBukkitEntityMethod(final Class<?> returnType) {
                Method getBukkitEntity;
                try {
                    getBukkitEntity = returnType.getDeclaredMethod("getBukkitEntity", (Class<?>[])new Class[0]);
                }
                catch (final ReflectiveOperationException ex) {
                    try {
                        getBukkitEntity = returnType.getMethod("getBukkitEntity", (Class<?>[])new Class[0]);
                    }
                    catch (final ReflectiveOperationException ex2) {
                        getBukkitEntity = null;
                    }
                }
                return getBukkitEntity;
            }
        }
        
        @FunctionalInterface
        interface ReflectiveOperation<T>
        {
            T run() throws ReflectiveOperationException;
        }
    }
    
    @FunctionalInterface
    interface SelectorMapper<T>
    {
        T mapResult(final String input, final EntitySelectorWrapper wrapper) throws Exception;
    }
}
