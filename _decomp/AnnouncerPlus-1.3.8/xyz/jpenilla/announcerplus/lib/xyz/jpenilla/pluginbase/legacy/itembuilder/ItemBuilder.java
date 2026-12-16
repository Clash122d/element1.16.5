// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.itembuilder;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.PluginBase;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.Set;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.PaperComponentUtil;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.Environment;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.ComponentUtil;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import java.util.function.BiConsumer;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ItemBuilder<B extends ItemBuilder<B, I>, I extends ItemMeta>
{
    private static final MetaFacet<String> LEGACY;
    private static final MetaFacet<Object> PAPER_ADVENTURE;
    private static final MetaFacet<Object> FACET;
    private final ItemStack stack;
    private final I meta;
    
    protected ItemBuilder(final ItemStack stack, final I meta) {
        this.stack = stack;
        this.meta = meta;
    }
    
    protected ItemBuilder(final Material material) {
        this(new ItemStack(material));
    }
    
    protected ItemBuilder(final ItemStack stack) {
        this.stack = stack.clone();
        this.meta = (I)stack.getItemMeta();
    }
    
    public final MiniMessageContext miniMessageContext() {
        return new MiniMessageContext();
    }
    
    protected final B edit(final BiConsumer<ItemStack, I> consumer) {
        final ItemStack stack = this.stack.clone();
        final I meta = (I)this.meta.clone();
        consumer.accept(stack, meta);
        return this.create(stack, meta);
    }
    
    protected B create(final ItemStack stack, final I meta) {
        return (B)new ItemBuilder(stack, meta);
    }
    
    public final B stackSize(final int amount) {
        return this.edit((stack, meta) -> stack.setAmount(amount));
    }
    
    public final B customName(final ComponentLike displayName) {
        return this.editMeta(meta -> ItemBuilder.FACET.setCustomName.accept(meta, ItemBuilder.FACET.serialize.apply(ComponentUtil.disableItalics(displayName.asComponent()))));
    }
    
    public final B addLore(final List<? extends ComponentLike> lore) {
        return this.editMeta(meta -> {
            final List<Object> existing = new ArrayList<Object>(ItemBuilder.FACET.getLore.apply(meta));
            existing.addAll((Collection<?>)lore.stream().map(ComponentLike::asComponent).map(ComponentUtil::disableItalics).map(ItemBuilder.FACET.serialize).collect(Collectors.toList()));
            ItemBuilder.FACET.setLore.accept(meta, existing);
        });
    }
    
    public final B addLore(final ComponentLike... lore) {
        return this.addLore(Arrays.asList((ComponentLike[])lore));
    }
    
    public final B lore(final List<? extends ComponentLike> lore) {
        return this.editMeta(meta -> {
            final List<Object> mapped = (List<Object>)lore.stream().map(ComponentLike::asComponent).map(ComponentUtil::disableItalics).map(ItemBuilder.FACET.serialize).collect(Collectors.toList());
            ItemBuilder.FACET.setLore.accept(meta, mapped);
        });
    }
    
    public final B lore(final ComponentLike... lore) {
        return this.lore(Arrays.asList((ComponentLike[])lore));
    }
    
    public final B clearLore() {
        return this.editMeta(meta -> ItemBuilder.FACET.setLore.accept(meta, new ArrayList<Object>()));
    }
    
    public final Map<Enchantment, Integer> enchants() {
        return this.meta.getEnchants();
    }
    
    public final B enchants(final Map<Enchantment, Integer> enchants) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/itembuilder/ItemBuilder.clearEnchants:()Lxyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/itembuilder/ItemBuilder;
        //     4: aload_1         /* enchants */
        //     5: invokevirtual   xyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/itembuilder/ItemBuilder.addEnchants:(Ljava/util/Map;)Lxyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/itembuilder/ItemBuilder;
        //     8: areturn        
        //    Signature:
        //  (Ljava/util/Map<Lorg/bukkit/enchantments/Enchantment;Ljava/lang/Integer;>;)TB;
        // 
        // The error that occurred was:
        // 
        // java.lang.UnsupportedOperationException: The requested operation is not supported.
        //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
        //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
        //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
        //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
        //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final B addEnchant(final Enchantment enchantment, final int level) {
        return this.editMeta(meta -> meta.addEnchant(enchantment, level, true));
    }
    
    public final B addEnchants(final Map<Enchantment, Integer> enchants) {
        return this.editMeta(meta -> enchants.forEach((enchant, level) -> meta.addEnchant(enchant, (int)level, true)));
    }
    
    public final B clearEnchants() {
        return this.editMeta(meta -> {
            meta.getEnchants().keySet();
            Objects.requireNonNull(meta);
            final Iterable iterable;
            iterable.forEach(meta::removeEnchant);
        });
    }
    
    public final ItemStack build() {
        final ItemStack stack = this.stack.clone();
        stack.setItemMeta((ItemMeta)this.meta);
        return stack;
    }
    
    public final I meta() {
        return (I)this.meta.clone();
    }
    
    public final B meta(final I meta) {
        return this.create(this.stack, meta.clone());
    }
    
    public final B editMeta(final Consumer<I> consumer) {
        final I meta = (I)this.meta.clone();
        consumer.accept(meta);
        return this.create(this.stack, meta);
    }
    
    public static <I extends ItemMeta> ItemBuilder<?, I> create(final Material material) {
        return new ItemBuilder<Object, I>(material);
    }
    
    public static <I extends ItemMeta> ItemBuilder<?, I> create(final ItemStack stack) {
        return new ItemBuilder<Object, I>(stack);
    }
    
    private static MetaFacet<Object> createPaperFacet() {
        if (!Environment.paper() || Environment.majorMinecraftVersion() < 16) {
            return null;
        }
        Method nameMethod;
        Method setLoreMethod;
        Method getLoreMethod;
        try {
            nameMethod = ItemMeta.class.getMethod("displayName", PaperComponentUtil.nativeAdventureComponentClass());
            setLoreMethod = ItemMeta.class.getMethod("lore", List.class);
            getLoreMethod = ItemMeta.class.getMethod("lore", (Class<?>[])new Class[0]);
        }
        catch (final ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
        final BiConsumer<ItemMeta, Object> setName = (meta, name) -> {
            try {
                nameMethod.invoke(meta, name);
            }
            catch (final ReflectiveOperationException ex2) {
                throw new RuntimeException(ex2);
            }
            return;
        };
        final BiConsumer<ItemMeta, List<Object>> setLore = (meta, lore) -> {
            try {
                setLoreMethod.invoke(meta, lore);
            }
            catch (final ReflectiveOperationException ex3) {
                throw new RuntimeException(ex3);
            }
            return;
        };
        final Function<ItemMeta, List<Object>> getLore = (Function<ItemMeta, List<Object>>)(meta -> {
            try {
                return (Object)getLoreMethod.invoke(meta, new Object[0]);
            }
            catch (final ReflectiveOperationException ex4) {
                throw new RuntimeException(ex4);
            }
        });
        return new MetaFacet<Object>(PaperComponentUtil::toNative, setName, getLore, setLore);
    }
    
    static {
        final LegacyComponentSerializer legacySerializer = ComponentUtil.legacySerializer();
        Objects.requireNonNull(legacySerializer);
        LEGACY = new MetaFacet<String>((Function<Component, Object>)legacySerializer::serialize, ItemMeta::setDisplayName, ItemMeta::getLore, ItemMeta::setLore);
        PAPER_ADVENTURE = createPaperFacet();
        FACET = (MetaFacet)((ItemBuilder.PAPER_ADVENTURE != null) ? ItemBuilder.PAPER_ADVENTURE : ItemBuilder.LEGACY);
    }
    
    private static final class MetaFacet<T>
    {
        final Function<Component, T> serialize;
        final BiConsumer<ItemMeta, T> setCustomName;
        final Function<ItemMeta, List<T>> getLore;
        final BiConsumer<ItemMeta, List<T>> setLore;
        
        MetaFacet(final Function<Component, T> serialize, final BiConsumer<ItemMeta, T> setCustomName, final Function<ItemMeta, List<T>> getLore, final BiConsumer<ItemMeta, List<T>> setLore) {
            this.serialize = serialize;
            this.setCustomName = setCustomName;
            this.getLore = getLore;
            this.setLore = setLore;
        }
    }
    
    public final class MiniMessageContext
    {
        private MiniMessageContext() {
        }
        
        public B exit() {
            return (B)ItemBuilder.this;
        }
        
        public ItemStack exitAndBuild() {
            return this.exit().build();
        }
        
        public MiniMessageContext customName(final String customName) {
            return ItemBuilder.this.customName(this.deserialize(customName)).miniMessageContext();
        }
        
        public MiniMessageContext addLore(final List<String> lore) {
            return ItemBuilder.this.addLore(this.deserialize(lore)).miniMessageContext();
        }
        
        public MiniMessageContext addLore(final String... lore) {
            return this.addLore(Arrays.asList(lore));
        }
        
        public MiniMessageContext lore(final List<String> lore) {
            return ItemBuilder.this.lore(this.deserialize(lore)).miniMessageContext();
        }
        
        public MiniMessageContext lore(final String... lore) {
            return this.lore(Arrays.asList(lore));
        }
        
        private Component deserialize(final String mini) {
            return ((ComponentSerializer<I, Component, String>)PluginBase.instance().miniMessage()).deserialize(mini);
        }
        
        private List<Component> deserialize(final List<String> mini) {
            return mini.stream().map((Function<? super Object, ?>)this::deserialize).collect((Collector<? super Object, ?, List<Component>>)Collectors.toList());
        }
    }
}
