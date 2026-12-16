// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser;

import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import java.lang.reflect.InvocationTargetException;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import org.bukkit.inventory.ItemStack;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import org.bukkit.Material;
import java.util.Objects;
import com.google.common.base.Suppliers;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.MinecraftArgumentTypes;
import org.bukkit.NamespacedKey;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.parser.WrappedBrigadierParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CommandBuildContextSupplier;
import com.mojang.brigadier.arguments.ArgumentType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Supplier;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.ProtoItemStack;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public class ItemStackParser<C> implements ArgumentParser.FutureArgumentParser<C, ProtoItemStack>
{
    private final ArgumentParser<C, ProtoItemStack> parser;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, ProtoItemStack> itemStackParser() {
        return ParserDescriptor.of((ArgumentParser<C, ProtoItemStack>)new ItemStackParser<C>(), ProtoItemStack.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, ProtoItemStack> itemStackComponent() {
        return CommandComponent.builder().parser(itemStackParser());
    }
    
    private static Class<?> findItemInputClass() {
        final Class[] array;
        final Class<?>[] classes = array = new Class[] { CraftBukkitReflection.findNMSClass("ArgumentPredicateItemStack"), CraftBukkitReflection.findMCClass("commands.arguments.item.ArgumentPredicateItemStack"), CraftBukkitReflection.findMCClass("commands.arguments.item.ItemInput") };
        for (final Class<?> clazz : array) {
            if (clazz != null) {
                return clazz;
            }
        }
        return null;
    }
    
    public ItemStackParser() {
        if (findItemInputClass() != null) {
            this.parser = new ModernParser<C>();
        }
        else {
            this.parser = new LegacyParser<C>();
        }
    }
    
    @Override
    public final CompletableFuture<ArgumentParseResult<ProtoItemStack>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
        return this.parser.parseFuture(commandContext, commandInput);
    }
    
    @Override
    public final SuggestionProvider<C> suggestionProvider() {
        return this.parser.suggestionProvider();
    }
    
    private static final class ModernParser<C> implements ArgumentParser.FutureArgumentParser<C, ProtoItemStack>
    {
        private static final Class<?> NMS_ITEM_STACK_CLASS;
        private static final Class<?> CRAFT_ITEM_STACK_CLASS;
        private static final Supplier<Class<?>> ARGUMENT_ITEM_STACK_CLASS;
        private static final Class<?> ITEM_INPUT_CLASS;
        private static final Class<?> NMS_ITEM_CLASS;
        private static final Supplier<Method> GET_MATERIAL_METHOD;
        private static final Method CREATE_ITEM_STACK_METHOD;
        private static final Method AS_BUKKIT_COPY_METHOD;
        private static final Field ITEM_FIELD;
        private static final Field EXTRA_DATA_FIELD;
        private static final Class<?> HOLDER_CLASS;
        private static final Method VALUE_METHOD;
        private static final Class<?> NBT_TAG_CLASS;
        private final ArgumentParser<C, ProtoItemStack> parser;
        
        ModernParser() {
            this.parser = this.createParser();
        }
        
        private ArgumentParser<C, ProtoItemStack> createParser() {
            final Supplier<ArgumentType<Object>> inst = (Supplier<ArgumentType<Object>>)(() -> {
                final Constructor<?> ctr = ModernParser.ARGUMENT_ITEM_STACK_CLASS.get().getDeclaredConstructors()[0];
                try {
                    if (ctr.getParameterCount() == 0) {
                        return (ArgumentType)ctr.newInstance(new Object[0]);
                    }
                    else {
                        return (ArgumentType)ctr.newInstance(CommandBuildContextSupplier.commandBuildContext());
                    }
                }
                catch (final ReflectiveOperationException e) {
                    throw new RuntimeException("Failed to initialize modern ItemStack parser.", e);
                }
            });
            return (ArgumentParser<C, ProtoItemStack>)new WrappedBrigadierParser<Object, Object>(inst).flatMapSuccess((ctx, itemInput) -> ArgumentParseResult.successFuture(new ModernProtoItemStack(itemInput)));
        }
        
        @Override
        public CompletableFuture<ArgumentParseResult<ProtoItemStack>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
            return this.parser.parseFuture(commandContext, commandInput);
        }
        
        @Override
        public SuggestionProvider<C> suggestionProvider() {
            return this.parser.suggestionProvider();
        }
        
        static {
            NMS_ITEM_STACK_CLASS = CraftBukkitReflection.needNMSClassOrElse("ItemStack", "net.minecraft.world.item.ItemStack");
            CRAFT_ITEM_STACK_CLASS = CraftBukkitReflection.needOBCClass("inventory.CraftItemStack");
            ARGUMENT_ITEM_STACK_CLASS = (Supplier)Suppliers.memoize(() -> MinecraftArgumentTypes.getClassByKey(NamespacedKey.minecraft("item_stack")));
            ITEM_INPUT_CLASS = Objects.requireNonNull(findItemInputClass(), "ItemInput class");
            NMS_ITEM_CLASS = CraftBukkitReflection.needNMSClassOrElse("Item", "net.minecraft.world.item.Item");
            GET_MATERIAL_METHOD = (Supplier)Suppliers.memoize(() -> CraftBukkitReflection.needMethod(CraftBukkitReflection.needOBCClass("util.CraftMagicNumbers"), "getMaterial", ModernParser.NMS_ITEM_CLASS));
            CREATE_ITEM_STACK_METHOD = CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find createItemStack method on ItemInput", CraftBukkitReflection.findMethod(ModernParser.ITEM_INPUT_CLASS, "a", Integer.TYPE, Boolean.TYPE), CraftBukkitReflection.findMethod(ModernParser.ITEM_INPUT_CLASS, "createItemStack", Integer.TYPE, Boolean.TYPE));
            AS_BUKKIT_COPY_METHOD = CraftBukkitReflection.needMethod(ModernParser.CRAFT_ITEM_STACK_CLASS, "asBukkitCopy", ModernParser.NMS_ITEM_STACK_CLASS);
            ITEM_FIELD = CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find item field on ItemInput", CraftBukkitReflection.findField(ModernParser.ITEM_INPUT_CLASS, "b"), CraftBukkitReflection.findField(ModernParser.ITEM_INPUT_CLASS, "item"));
            EXTRA_DATA_FIELD = CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find tag field on ItemInput", CraftBukkitReflection.findField(ModernParser.ITEM_INPUT_CLASS, "c"), CraftBukkitReflection.findField(ModernParser.ITEM_INPUT_CLASS, "tag"), CraftBukkitReflection.findField(ModernParser.ITEM_INPUT_CLASS, "components"));
            HOLDER_CLASS = CraftBukkitReflection.findMCClass("core.Holder");
            VALUE_METHOD = ((ModernParser.HOLDER_CLASS == null) ? null : CraftBukkitReflection.firstNonNullOrThrow(() -> "Couldn't find Holder#value", CraftBukkitReflection.findMethod(ModernParser.HOLDER_CLASS, "value", (Class<?>[])new Class[0]), CraftBukkitReflection.findMethod(ModernParser.HOLDER_CLASS, "a", (Class<?>[])new Class[0])));
            NBT_TAG_CLASS = CraftBukkitReflection.firstNonNullOrThrow(() -> "Cloud not find net.minecraft.nbt.Tag", CraftBukkitReflection.findClass("net.minecraft.nbt.Tag"), CraftBukkitReflection.findClass("net.minecraft.nbt.NBTBase"), CraftBukkitReflection.findNMSClass("NBTBase"));
        }
        
        private static final class ModernProtoItemStack implements ProtoItemStack
        {
            private final Object itemInput;
            private final Material material;
            private final boolean hasExtraData;
            
            ModernProtoItemStack(final Object itemInput) {
                this.itemInput = itemInput;
                try {
                    Object item = ModernParser.ITEM_FIELD.get(itemInput);
                    if (ModernParser.HOLDER_CLASS != null && ModernParser.HOLDER_CLASS.isInstance(item)) {
                        item = ModernParser.VALUE_METHOD.invoke(item, new Object[0]);
                    }
                    this.material = (Material)ModernParser.GET_MATERIAL_METHOD.get().invoke(null, item);
                    final Object extraData = ModernParser.EXTRA_DATA_FIELD.get(itemInput);
                    if (ModernParser.NBT_TAG_CLASS.isInstance(extraData) || extraData == null) {
                        this.hasExtraData = (extraData != null);
                    }
                    else {
                        final List<Method> isEmptyMethod = Arrays.stream(extraData.getClass().getMethods()).filter(it -> it.getParameterCount() == 0 && it.getReturnType().equals(Boolean.TYPE)).collect((Collector<? super Method, ?, List<Method>>)Collectors.toList());
                        if (isEmptyMethod.size() != 1) {
                            throw new IllegalStateException("Failed to locate DataComponentMap/Patch#isEmpty; size=" + isEmptyMethod.size());
                        }
                        this.hasExtraData = !(boolean)isEmptyMethod.get(0).invoke(extraData, new Object[0]);
                    }
                }
                catch (final ReflectiveOperationException ex) {
                    throw new RuntimeException(ex);
                }
            }
            
            @Override
            public Material material() {
                return this.material;
            }
            
            @Override
            public boolean hasExtraData() {
                return this.hasExtraData;
            }
            
            @Override
            public ItemStack createItemStack(final int stackSize, final boolean respectMaximumStackSize) {
                try {
                    return (ItemStack)ModernParser.AS_BUKKIT_COPY_METHOD.invoke(null, ModernParser.CREATE_ITEM_STACK_METHOD.invoke(this.itemInput, stackSize, respectMaximumStackSize));
                }
                catch (final InvocationTargetException ex) {
                    final Throwable cause = ex.getCause();
                    if (cause instanceof CommandSyntaxException) {
                        throw new IllegalArgumentException(cause.getMessage(), cause);
                    }
                    throw new RuntimeException(ex);
                }
                catch (final ReflectiveOperationException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
    
    private static final class LegacyParser<C> implements ArgumentParser.FutureArgumentParser<C, ProtoItemStack>, BlockingSuggestionProvider.Strings<C>
    {
        private final ArgumentParser<C, ProtoItemStack> parser;
        
        private LegacyParser() {
            this.parser = (ArgumentParser<C, ProtoItemStack>)new MaterialParser().mapSuccess((ctx, material) -> CompletableFuture.completedFuture(new LegacyProtoItemStack(material)));
        }
        
        @Override
        public CompletableFuture<ArgumentParseResult<ProtoItemStack>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
            return this.parser.parseFuture(commandContext, commandInput);
        }
        
        @Override
        public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
            return Arrays.stream(Material.values()).filter(Material::isItem).map(value -> value.name().toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, Iterable<String>>)Collectors.toList());
        }
        
        private static final class LegacyProtoItemStack implements ProtoItemStack
        {
            private final Material material;
            
            private LegacyProtoItemStack(final Material material) {
                this.material = material;
            }
            
            @Override
            public Material material() {
                return this.material;
            }
            
            @Override
            public boolean hasExtraData() {
                return false;
            }
            
            @Override
            public ItemStack createItemStack(final int stackSize, final boolean respectMaximumStackSize) throws IllegalArgumentException {
                if (respectMaximumStackSize && stackSize > this.material.getMaxStackSize()) {
                    throw new IllegalArgumentException(String.format("The maximum stack size for %s is %d", this.material, this.material.getMaxStackSize()));
                }
                return new ItemStack(this.material, stackSize);
            }
        }
    }
}
