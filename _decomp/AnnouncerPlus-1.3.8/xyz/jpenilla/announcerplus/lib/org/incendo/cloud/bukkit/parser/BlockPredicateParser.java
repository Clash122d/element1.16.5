// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser;

import org.bukkit.block.Block;
import com.google.common.base.Suppliers;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.MinecraftArgumentTypes;
import org.bukkit.NamespacedKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.RegistryReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.parser.WrappedBrigadierParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CommandBuildContextSupplier;
import com.mojang.brigadier.arguments.ArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.util.function.Supplier;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.BlockPredicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public final class BlockPredicateParser<C> implements ArgumentParser.FutureArgumentParser<C, BlockPredicate>
{
    private static final Class<?> TAG_CONTAINER_CLASS;
    private static final Class<?> CRAFT_WORLD_CLASS;
    private static final Class<?> MINECRAFT_SERVER_CLASS;
    private static final Class<?> COMMAND_LISTENER_WRAPPER_CLASS;
    private static final Supplier<Class<?>> ARGUMENT_BLOCK_PREDICATE_CLASS;
    private static final Class<?> ARGUMENT_BLOCK_PREDICATE_RESULT_CLASS;
    private static final Class<?> SHAPE_DETECTOR_BLOCK_CLASS;
    private static final Class<?> LEVEL_READER_CLASS;
    private static final Class<?> BLOCK_POSITION_CLASS;
    private static final Constructor<?> BLOCK_POSITION_CTR;
    private static final Constructor<?> SHAPE_DETECTOR_BLOCK_CTR;
    private static final Method GET_HANDLE_METHOD;
    private static final Method CREATE_PREDICATE_METHOD;
    private static final Method GET_SERVER_METHOD;
    private static final Method GET_TAG_REGISTRY_METHOD;
    private final ArgumentParser<C, BlockPredicate> parser;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, BlockPredicate> blockPredicateParser() {
        return ParserDescriptor.of((ArgumentParser<C, BlockPredicate>)new BlockPredicateParser<C>(), BlockPredicate.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, BlockPredicate> blockPredicateComponent() {
        return CommandComponent.builder().parser(blockPredicateParser());
    }
    
    public BlockPredicateParser() {
        this.parser = this.createParser();
    }
    
    private ArgumentParser<C, BlockPredicate> createParser() {
        final Supplier<ArgumentType<Object>> inst = (Supplier<ArgumentType<Object>>)(() -> {
            final Constructor<?> ctr = BlockPredicateParser.ARGUMENT_BLOCK_PREDICATE_CLASS.get().getDeclaredConstructors()[0];
            try {
                if (ctr.getParameterCount() == 0) {
                    return (ArgumentType)ctr.newInstance(new Object[0]);
                }
                else {
                    return (ArgumentType)ctr.newInstance(CommandBuildContextSupplier.commandBuildContext());
                }
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException("Failed to initialize BlockPredicate parser.", e);
            }
        });
        return (ArgumentParser<C, BlockPredicate>)new WrappedBrigadierParser<Object, Object>(inst).flatMapSuccess((ctx, result) -> {
            if (result instanceof Predicate) {
                return ArgumentParseResult.successFuture(new BlockPredicateImpl((Predicate<Object>)result));
            }
            else {
                final Object commandSourceStack = ctx.get("_cloud_brigadier_native_sender");
                try {
                    final Object server = BlockPredicateParser.GET_SERVER_METHOD.invoke(commandSourceStack, new Object[0]);
                    Object obj;
                    if (BlockPredicateParser.GET_TAG_REGISTRY_METHOD != null) {
                        obj = BlockPredicateParser.GET_TAG_REGISTRY_METHOD.invoke(server, new Object[0]);
                    }
                    else {
                        obj = RegistryReflection.registryByName("block");
                    }
                    Objects.requireNonNull(BlockPredicateParser.CREATE_PREDICATE_METHOD, "create on BlockPredicateArgument$Result");
                    final Predicate<Object> predicate = (Predicate<Object>)BlockPredicateParser.CREATE_PREDICATE_METHOD.invoke(result, obj);
                    return ArgumentParseResult.successFuture(new BlockPredicateImpl(predicate));
                }
                catch (final ReflectiveOperationException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }
    
    @Override
    public CompletableFuture<ArgumentParseResult<BlockPredicate>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
        return this.parser.parseFuture(commandContext, commandInput);
    }
    
    @Override
    public SuggestionProvider<C> suggestionProvider() {
        return this.parser.suggestionProvider();
    }
    
    private static <C> void registerParserSupplier(final CommandManager<C> commandManager) {
        commandManager.parserRegistry().registerParser(blockPredicateParser());
    }
    
    static {
        Class<?> tagContainerClass;
        if (CraftBukkitReflection.MAJOR_REVISION > 12 && CraftBukkitReflection.MAJOR_REVISION < 16) {
            tagContainerClass = CraftBukkitReflection.needNMSClass("TagRegistry");
        }
        else {
            tagContainerClass = CraftBukkitReflection.firstNonNullOrThrow(() -> "tagContainerClass", CraftBukkitReflection.findNMSClass("ITagRegistry"), CraftBukkitReflection.findMCClass("tags.ITagRegistry"), CraftBukkitReflection.findMCClass("tags.TagContainer"), CraftBukkitReflection.findMCClass("core.IRegistry"), CraftBukkitReflection.findMCClass("core.Registry"));
        }
        TAG_CONTAINER_CLASS = tagContainerClass;
        CRAFT_WORLD_CLASS = CraftBukkitReflection.needOBCClass("CraftWorld");
        MINECRAFT_SERVER_CLASS = CraftBukkitReflection.needNMSClassOrElse("MinecraftServer", "net.minecraft.server.MinecraftServer");
        COMMAND_LISTENER_WRAPPER_CLASS = CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find CommandSourceStack class", CraftBukkitReflection.findNMSClass("CommandListenerWrapper"), CraftBukkitReflection.findMCClass("commands.CommandListenerWrapper"), CraftBukkitReflection.findMCClass("commands.CommandSourceStack"));
        ARGUMENT_BLOCK_PREDICATE_CLASS = (Supplier)Suppliers.memoize(() -> MinecraftArgumentTypes.getClassByKey(NamespacedKey.minecraft("block_predicate")));
        ARGUMENT_BLOCK_PREDICATE_RESULT_CLASS = CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find BlockPredicateArgument$Result class", CraftBukkitReflection.findNMSClass("ArgumentBlockPredicate$b"), CraftBukkitReflection.findMCClass("commands.arguments.blocks.ArgumentBlockPredicate$b"), CraftBukkitReflection.findMCClass("commands.arguments.blocks.BlockPredicateArgument$Result"));
        SHAPE_DETECTOR_BLOCK_CLASS = CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find BlockInWorld class", CraftBukkitReflection.findNMSClass("ShapeDetectorBlock"), CraftBukkitReflection.findMCClass("world.level.block.state.pattern.ShapeDetectorBlock"), CraftBukkitReflection.findMCClass("world.level.block.state.pattern.BlockInWorld"));
        LEVEL_READER_CLASS = CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find LevelReader class", CraftBukkitReflection.findNMSClass("IWorldReader"), CraftBukkitReflection.findMCClass("world.level.IWorldReader"), CraftBukkitReflection.findMCClass("world.level.LevelReader"));
        BLOCK_POSITION_CLASS = CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find BlockPos class", CraftBukkitReflection.findNMSClass("BlockPosition"), CraftBukkitReflection.findMCClass("core.BlockPosition"), CraftBukkitReflection.findMCClass("core.BlockPos"));
        BLOCK_POSITION_CTR = CraftBukkitReflection.needConstructor(BlockPredicateParser.BLOCK_POSITION_CLASS, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        SHAPE_DETECTOR_BLOCK_CTR = CraftBukkitReflection.needConstructor(BlockPredicateParser.SHAPE_DETECTOR_BLOCK_CLASS, BlockPredicateParser.LEVEL_READER_CLASS, BlockPredicateParser.BLOCK_POSITION_CLASS, Boolean.TYPE);
        GET_HANDLE_METHOD = CraftBukkitReflection.needMethod(BlockPredicateParser.CRAFT_WORLD_CLASS, "getHandle", (Class<?>[])new Class[0]);
        CREATE_PREDICATE_METHOD = CraftBukkitReflection.firstNonNullOrNull(CraftBukkitReflection.findMethod(BlockPredicateParser.ARGUMENT_BLOCK_PREDICATE_RESULT_CLASS, "create", BlockPredicateParser.TAG_CONTAINER_CLASS), CraftBukkitReflection.findMethod(BlockPredicateParser.ARGUMENT_BLOCK_PREDICATE_RESULT_CLASS, "a", BlockPredicateParser.TAG_CONTAINER_CLASS));
        GET_SERVER_METHOD = CraftBukkitReflection.streamMethods(BlockPredicateParser.COMMAND_LISTENER_WRAPPER_CLASS).filter(it -> it.getReturnType().equals(BlockPredicateParser.MINECRAFT_SERVER_CLASS) && it.getParameterCount() == 0).findFirst().orElseThrow(() -> new IllegalStateException("Could not find CommandSourceStack#getServer."));
        GET_TAG_REGISTRY_METHOD = CraftBukkitReflection.firstNonNullOrNull(CraftBukkitReflection.findMethod(BlockPredicateParser.MINECRAFT_SERVER_CLASS, "getTagRegistry", (Class<?>[])new Class[0]), CraftBukkitReflection.findMethod(BlockPredicateParser.MINECRAFT_SERVER_CLASS, "getTags", (Class<?>[])new Class[0]), CraftBukkitReflection.streamMethods(BlockPredicateParser.MINECRAFT_SERVER_CLASS).filter(it -> it.getReturnType().equals(BlockPredicateParser.TAG_CONTAINER_CLASS) && it.getParameterCount() == 0).findFirst().orElse(null));
    }
    
    private static final class BlockPredicateImpl implements BlockPredicate
    {
        private final Predicate<Object> predicate;
        
        BlockPredicateImpl(final Predicate<Object> predicate) {
            this.predicate = predicate;
        }
        
        private boolean testImpl(final Block block, final boolean loadChunks) {
            try {
                final Object blockInWorld = BlockPredicateParser.SHAPE_DETECTOR_BLOCK_CTR.newInstance(BlockPredicateParser.GET_HANDLE_METHOD.invoke(block.getWorld(), new Object[0]), BlockPredicateParser.BLOCK_POSITION_CTR.newInstance(block.getX(), block.getY(), block.getZ()), loadChunks);
                return this.predicate.test(blockInWorld);
            }
            catch (final ReflectiveOperationException ex) {
                throw new RuntimeException(ex);
            }
        }
        
        @Override
        public boolean test(final Block block) {
            return this.testImpl(block, false);
        }
        
        @Override
        public BlockPredicate loadChunks() {
            return new BlockPredicate() {
                @Override
                public BlockPredicate loadChunks() {
                    return this;
                }
                
                @Override
                public boolean test(final Block block) {
                    return BlockPredicateImpl.this.testImpl(block, true);
                }
            };
        }
    }
}
