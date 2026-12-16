// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser;

import org.bukkit.inventory.ItemStack;
import com.google.common.base.Suppliers;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.MinecraftArgumentTypes;
import org.bukkit.NamespacedKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import com.mojang.brigadier.RedirectModifier;
import java.util.List;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.Command;
import java.util.Map;
import com.mojang.brigadier.context.StringRange;
import java.util.Collections;
import java.lang.reflect.Constructor;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.parser.WrappedBrigadierParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CommandBuildContextSupplier;
import com.mojang.brigadier.arguments.ArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.lang.reflect.Method;
import java.util.function.Supplier;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.ItemStackPredicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class ItemStackPredicateParser<C> implements ArgumentParser.FutureArgumentParser<C, ItemStackPredicate>
{
    private static final Class<?> CRAFT_ITEM_STACK_CLASS;
    private static final Supplier<Class<?>> ARGUMENT_ITEM_PREDICATE_CLASS;
    private static final Class<?> ARGUMENT_ITEM_PREDICATE_RESULT_CLASS;
    private static final Method CREATE_PREDICATE_METHOD;
    private static final Method AS_NMS_COPY_METHOD;
    private final ArgumentParser<C, ItemStackPredicate> parser;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, ItemStackPredicate> itemStackPredicateParser() {
        return ParserDescriptor.of((ArgumentParser<C, ItemStackPredicate>)new ItemStackPredicateParser<C>(), ItemStackPredicate.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, ItemStackPredicate> itemStackPredicateComponent() {
        return CommandComponent.builder().parser(itemStackPredicateParser());
    }
    
    public ItemStackPredicateParser() {
        this.parser = this.createParser();
    }
    
    private ArgumentParser<C, ItemStackPredicate> createParser() {
        final Supplier<ArgumentType<Object>> inst = (Supplier<ArgumentType<Object>>)(() -> {
            final Constructor<?> ctr = ItemStackPredicateParser.ARGUMENT_ITEM_PREDICATE_CLASS.get().getDeclaredConstructors()[0];
            try {
                if (ctr.getParameterCount() == 0) {
                    return (ArgumentType)ctr.newInstance(new Object[0]);
                }
                else {
                    return (ArgumentType)ctr.newInstance(CommandBuildContextSupplier.commandBuildContext());
                }
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException("Failed to initialize ItemPredicate parser.", e);
            }
        });
        return (ArgumentParser<C, ItemStackPredicate>)new WrappedBrigadierParser<Object, Object>(inst).flatMapSuccess((ctx, result) -> {
            if (result instanceof Predicate) {
                return ArgumentParseResult.successFuture(new ItemStackPredicateImpl((Predicate<Object>)result));
            }
            else {
                final Object commandSourceStack = ctx.get("_cloud_brigadier_native_sender");
                final com.mojang.brigadier.context.CommandContext<Object> dummy = createDummyContext((CommandContext<Object>)ctx, commandSourceStack);
                Objects.requireNonNull(ItemStackPredicateParser.CREATE_PREDICATE_METHOD, "ItemPredicateArgument$Result#create");
                try {
                    final Predicate<Object> predicate = (Predicate<Object>)ItemStackPredicateParser.CREATE_PREDICATE_METHOD.invoke(result, dummy);
                    return ArgumentParseResult.successFuture(new ItemStackPredicateImpl(predicate));
                }
                catch (final ReflectiveOperationException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }
    
    private static <C> com.mojang.brigadier.context.CommandContext<Object> createDummyContext(final CommandContext<C> ctx, final Object commandSourceStack) {
        return (com.mojang.brigadier.context.CommandContext<Object>)new com.mojang.brigadier.context.CommandContext(commandSourceStack, ctx.rawInput().input(), (Map)Collections.emptyMap(), (Command)null, (CommandNode)null, (List)Collections.emptyList(), StringRange.at(0), (com.mojang.brigadier.context.CommandContext)null, (RedirectModifier)null, false);
    }
    
    private static <C> void registerParserSupplier(final CommandManager<C> commandManager) {
        commandManager.parserRegistry().registerParser(itemStackPredicateParser());
    }
    
    @Override
    public CompletableFuture<ArgumentParseResult<ItemStackPredicate>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
        return this.parser.parseFuture(commandContext, commandInput);
    }
    
    @Override
    public SuggestionProvider<C> suggestionProvider() {
        return this.parser.suggestionProvider();
    }
    
    static {
        CRAFT_ITEM_STACK_CLASS = CraftBukkitReflection.needOBCClass("inventory.CraftItemStack");
        ARGUMENT_ITEM_PREDICATE_CLASS = (Supplier)Suppliers.memoize(() -> MinecraftArgumentTypes.getClassByKey(NamespacedKey.minecraft("item_predicate")));
        ARGUMENT_ITEM_PREDICATE_RESULT_CLASS = CraftBukkitReflection.firstNonNullOrNull(CraftBukkitReflection.findNMSClass("ArgumentItemPredicate$b"), CraftBukkitReflection.findMCClass("commands.arguments.item.ArgumentItemPredicate$b"), CraftBukkitReflection.findMCClass("commands.arguments.item.ItemPredicateArgument$Result"));
        CREATE_PREDICATE_METHOD = ((ItemStackPredicateParser.ARGUMENT_ITEM_PREDICATE_RESULT_CLASS == null) ? null : CraftBukkitReflection.firstNonNullOrNull(CraftBukkitReflection.findMethod(ItemStackPredicateParser.ARGUMENT_ITEM_PREDICATE_RESULT_CLASS, "create", com.mojang.brigadier.context.CommandContext.class), CraftBukkitReflection.findMethod(ItemStackPredicateParser.ARGUMENT_ITEM_PREDICATE_RESULT_CLASS, "a", com.mojang.brigadier.context.CommandContext.class)));
        AS_NMS_COPY_METHOD = CraftBukkitReflection.needMethod(ItemStackPredicateParser.CRAFT_ITEM_STACK_CLASS, "asNMSCopy", ItemStack.class);
    }
    
    private static final class ItemStackPredicateImpl implements ItemStackPredicate
    {
        private final Predicate<Object> predicate;
        
        ItemStackPredicateImpl(final Predicate<Object> predicate) {
            this.predicate = predicate;
        }
        
        @Override
        public boolean test(final ItemStack itemStack) {
            try {
                return this.predicate.test(ItemStackPredicateParser.AS_NMS_COPY_METHOD.invoke(null, itemStack));
            }
            catch (final ReflectiveOperationException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
