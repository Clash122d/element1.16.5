// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.Unit;
import org.bukkit.Server;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.inventory.meta.ItemMeta;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import java.util.Iterator;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.UUID;
import ru.elementcraft.commons.paper.util.MojangUtil;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemFlag;
import java.util.Collection;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000~
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010
                                                   
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010!
                                                   \u0000
                                                   \u0002\u0010%
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u001f
                                                   \u0002\u0018\u0002
                                                   \u0002\b#
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010 
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\u0018\u0000 M2\u00020\u0001:\u0001MB£\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012
                                                   \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012
                                                   \b\u0002\u0010\b\u001a\u0004\u0018\u00010	\u0012
                                                   \b\u0002\u0010
                                                   \u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\b\u001a\u00020C2\u0006\u0010D\u001a\u00020	J\u000e\u0010\b\u001a\u00020C2\u0006\u0010E\u001a\u00020FJ\u0014\u0010\u000f\u001a\u00020C2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020	0GJ\u000e\u0010H\u001a\u00020C2\u0006\u0010I\u001a\u00020JJ\u000e\u0010H\u001a\u00020C2\u0006\u0010K\u001a\u00020;J\u0006\u0010L\u001a\u00020;R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001a\u0010\u001b"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001f"\u0004\b \u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b"\u0010#"\u0004\b$\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010	X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b&\u0010'"\u0004\b(\u0010)R\u001e\u0010
                                                   \u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010
                                                   \u0002\u0010.\u001a\u0004\b*\u0010+"\u0004\b,\u0010-R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rX\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b/\u00100"\u0004\b1\u00102R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\b3\u00104R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b
                                                   \u0000\u001a\u0004\b5\u00106R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b
                                                   \u0000\u001a\u0004\b7\u00106R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b
                                                   \u0000\u001a\u0004\b8\u00109R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002
                                                   \u0000R \u0010<\u001a\u00070=¢\u0006\u0002\b>8BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\bA\u0010B\u001a\u0004\b?\u0010@¨\u0006N""" }, d2 = { "Lru/elementcraft/commons/paper/ItemBuilder;", "", "material", "Lorg/bukkit/Material;", "amount", "", "displayName", "Lnet/kyori/adventure/text/ComponentLike;", "headTexture", "", "durability", "", "nbtModifier", "Lkotlin/Function1;", "Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteItemNBT;", "lore", "", "enchantments", "", "Lorg/bukkit/enchantments/Enchantment;", "storedEnchantments", "flags", "", "Lorg/bukkit/inventory/ItemFlag;", "<init>", "(Lorg/bukkit/Material;ILnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/Short;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Collection;)V", "getMaterial", "()Lorg/bukkit/Material;", "setMaterial", "(Lorg/bukkit/Material;)V", "getAmount", "()I", "setAmount", "(I)V", "getDisplayName", "()Lnet/kyori/adventure/text/ComponentLike;", "setDisplayName", "(Lnet/kyori/adventure/text/ComponentLike;)V", "getHeadTexture", "()Ljava/lang/String;", "setHeadTexture", "(Ljava/lang/String;)V", "getDurability", "()Ljava/lang/Short;", "setDurability", "(Ljava/lang/Short;)V", "Ljava/lang/Short;", "getNbtModifier", "()Lkotlin/jvm/functions/Function1;", "setNbtModifier", "(Lkotlin/jvm/functions/Function1;)V", "getLore", "()Ljava/util/List;", "getEnchantments", "()Ljava/util/Map;", "getStoredEnchantments", "getFlags", "()Ljava/util/Collection;", "sourceItem", "Lorg/bukkit/inventory/ItemStack;", "legacySerializer", "Lnet/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer;", "Lorg/jetbrains/annotations/NotNull;", "getLegacySerializer", "()Lnet/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer;", "legacySerializer$delegate", "Lkotlin/Lazy;", "", "ownerNickname", "ownerUuid", "Ljava/util/UUID;", "", "import", "config", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "itemStack", "build", "Companion", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        ItemBuilder.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ItemBuilder.kt
                        ru/elementcraft/commons/paper/ItemBuilder
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        + 5 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        *L
                        1#1,139:1
                        1#2:140
                        1557#3:141
                        1628#3,3:142
                        1557#3:151
                        1628#3,3:152
                        37#4:145
                        36#4,3:146
                        216#5,2:149
                        216#5,2:155
                        *S KotlinDebug
                        *F
                        + 1 ItemBuilder.kt
                        ru/elementcraft/commons/paper/ItemBuilder
                        *L
                        57#1:141
                        57#1:142,3
                        96#1:151
                        96#1:152,3
                        129#1:145
                        129#1:146,3
                        132#1:149,2
                        115#1:155,2
                        *E
                        """ })
public final class ItemBuilder
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private Material material;
    private int amount;
    @Nullable
    private ComponentLike displayName;
    @Nullable
    private String headTexture;
    @Nullable
    private Short durability;
    @Nullable
    private Function1<? super ReadWriteItemNBT, ?> nbtModifier;
    @NotNull
    private final List<ComponentLike> lore;
    @NotNull
    private final Map<Enchantment, Integer> enchantments;
    @NotNull
    private final Map<Enchantment, Integer> storedEnchantments;
    @NotNull
    private final Collection<ItemFlag> flags;
    @Nullable
    private ItemStack sourceItem;
    @NotNull
    private final Lazy legacySerializer$delegate;
    
    public ItemBuilder(@NotNull final Material material, final int amount, @Nullable final ComponentLike displayName, @Nullable final String headTexture, @Nullable final Short durability, @Nullable final Function1<? super ReadWriteItemNBT, ?> nbtModifier, @NotNull final List<ComponentLike> lore, @NotNull final Map<Enchantment, Integer> enchantments, @NotNull final Map<Enchantment, Integer> storedEnchantments, @NotNull final Collection<ItemFlag> flags) {
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(lore, "lore");
        Intrinsics.checkNotNullParameter(enchantments, "enchantments");
        Intrinsics.checkNotNullParameter(storedEnchantments, "storedEnchantments");
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.material = material;
        this.amount = amount;
        this.displayName = displayName;
        this.headTexture = headTexture;
        this.durability = durability;
        this.nbtModifier = nbtModifier;
        this.lore = lore;
        this.enchantments = enchantments;
        this.storedEnchantments = storedEnchantments;
        this.flags = flags;
        this.legacySerializer$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)ItemBuilder::legacySerializer_delegate$lambda$0);
    }
    
    @NotNull
    public final Material getMaterial() {
        return this.material;
    }
    
    public final void setMaterial(@NotNull final Material <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.material = <set-?>;
    }
    
    public final int getAmount() {
        return this.amount;
    }
    
    public final void setAmount(final int <set-?>) {
        this.amount = <set-?>;
    }
    
    @Nullable
    public final ComponentLike getDisplayName() {
        return this.displayName;
    }
    
    public final void setDisplayName(@Nullable final ComponentLike <set-?>) {
        this.displayName = <set-?>;
    }
    
    @Nullable
    public final String getHeadTexture() {
        return this.headTexture;
    }
    
    public final void setHeadTexture(@Nullable final String <set-?>) {
        this.headTexture = <set-?>;
    }
    
    @Nullable
    public final Short getDurability() {
        return this.durability;
    }
    
    public final void setDurability(@Nullable final Short <set-?>) {
        this.durability = <set-?>;
    }
    
    @Nullable
    public final Function1<ReadWriteItemNBT, Object> getNbtModifier() {
        return (Function1<ReadWriteItemNBT, Object>)this.nbtModifier;
    }
    
    public final void setNbtModifier(@Nullable final Function1<? super ReadWriteItemNBT, ?> <set-?>) {
        this.nbtModifier = <set-?>;
    }
    
    @NotNull
    public final List<ComponentLike> getLore() {
        return this.lore;
    }
    
    @NotNull
    public final Map<Enchantment, Integer> getEnchantments() {
        return this.enchantments;
    }
    
    @NotNull
    public final Map<Enchantment, Integer> getStoredEnchantments() {
        return this.storedEnchantments;
    }
    
    @NotNull
    public final Collection<ItemFlag> getFlags() {
        return this.flags;
    }
    
    private final LegacyComponentSerializer getLegacySerializer() {
        return this.legacySerializer$delegate.getValue();
    }
    
    public final void headTexture(@NotNull final String ownerNickname) {
        Intrinsics.checkNotNullParameter(ownerNickname, "ownerNickname");
        this.material = Material.PLAYER_HEAD;
        this.headTexture = MojangUtil.Companion.fetchTextureValue(ownerNickname);
    }
    
    public final void headTexture(@NotNull final UUID ownerUuid) {
        Intrinsics.checkNotNullParameter(ownerUuid, "ownerUuid");
        this.material = Material.PLAYER_HEAD;
        this.headTexture = MojangUtil.Companion.fetchTextureValue(ownerUuid);
    }
    
    public final void lore(@NotNull final List<String> lore) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "lore"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        ru/elementcraft/commons/paper/ItemBuilder.lore:Ljava/util/List;
        //    10: astore_2       
        //    11: aload_2        
        //    12: astore_3        /* $this$lore_u24lambda_u241 */
        //    13: iconst_0       
        //    14: istore          $i$a$-apply-ItemBuilder$lore$1
        //    16: aload_3         /* $this$lore_u24lambda_u241 */
        //    17: invokeinterface java/util/List.clear:()V
        //    22: aload_2        
        //    23: aload_1         /* lore */
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_2       
        //    28: astore          11
        //    30: iconst_0       
        //    31: istore_3        /* $i$f$map */
        //    32: aload_2         /* $this$map$iv */
        //    33: astore          4
        //    35: new             Ljava/util/ArrayList;
        //    38: dup            
        //    39: aload_2         /* $this$map$iv */
        //    40: bipush          10
        //    42: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    45: invokespecial   java/util/ArrayList.<init>:(I)V
        //    48: checkcast       Ljava/util/Collection;
        //    51: astore          destination$iv$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapTo
        //    56: aload           $this$mapTo$iv$iv
        //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    63: astore          7
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.hasNext:()Z
        //    72: ifeq            121
        //    75: aload           7
        //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    82: astore          item$iv$iv
        //    84: aload           destination$iv$iv
        //    86: aload           item$iv$iv
        //    88: checkcast       Ljava/lang/String;
        //    91: astore          9
        //    93: astore          12
        //    95: iconst_0       
        //    96: istore          $i$a$-map-ItemBuilder$lore$2
        //    98: aload_0         /* this */
        //    99: invokespecial   ru/elementcraft/commons/paper/ItemBuilder.getLegacySerializer:()Lnet/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer;
        //   102: aload           it
        //   104: invokeinterface net/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer.deserialize:(Ljava/lang/String;)Lnet/kyori/adventure/text/TextComponent;
        //   109: aload           12
        //   111: swap           
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            65
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: aload           11
        //   129: swap           
        //   130: checkcast       Ljava/util/Collection;
        //   133: invokeinterface java/util/List.addAll:(Ljava/util/Collection;)Z
        //   138: pop            
        //   139: return         
        //    Signature:
        //  (Ljava/util/List<Ljava/lang/String;>;)V
        //    MethodParameters:
        //  Name  Flags  
        //  ----  -----
        //  lore  
        //    StackMapTable: 00 02 FF 00 41 00 0C 07 00 02 07 00 C3 07 00 FC 01 07 00 FC 07 00 D5 01 07 01 0C 00 00 00 07 00 C3 00 00 37
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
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
    
    public final void import(@NotNull final ItemConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.material = config.getMaterial();
        this.amount = config.getAmount();
        final ComponentWrapper displayName = config.getDisplayName();
        if (displayName != null) {
            final ComponentWrapper it = displayName;
            final int n = 0;
            this.displayName = it;
        }
        final String headTexture = config.getHeadTexture();
        if (headTexture != null) {
            final String it2 = headTexture;
            final int n2 = 0;
            this.headTexture = it2;
        }
        final Short durability = config.getDurability();
        if (durability != null) {
            final short it3 = durability.shortValue();
            final int n3 = 0;
            this.durability = it3;
        }
        final List $this$import_u24lambda_u246;
        final List list = $this$import_u24lambda_u246 = this.lore;
        final int n4 = 0;
        $this$import_u24lambda_u246.clear();
        list.addAll(config.getLore());
        final Map $this$import_u24lambda_u247;
        final Map map = $this$import_u24lambda_u247 = this.enchantments;
        final int n5 = 0;
        $this$import_u24lambda_u247.clear();
        map.putAll(config.getEnchantments());
        final Collection $this$import_u24lambda_u248;
        final Collection collection = $this$import_u24lambda_u248 = this.flags;
        final int n6 = 0;
        $this$import_u24lambda_u248.clear();
        collection.addAll(config.getFlags());
        final Map<Enchantment, Integer> storedEnchantments = config.getStoredEnchantments();
        if (storedEnchantments != null) {
            final Map it4 = storedEnchantments;
            final int n7 = 0;
            final Map $this$import_u24lambda_u2410_u24lambda_u249;
            final Map map2 = $this$import_u24lambda_u2410_u24lambda_u249 = this.storedEnchantments;
            final int n8 = 0;
            $this$import_u24lambda_u2410_u24lambda_u249.clear();
            map2.putAll(it4);
        }
    }
    
    public final void import(@NotNull final ItemStack itemStack) {
        Intrinsics.checkNotNullParameter(itemStack, "itemStack");
        this.sourceItem = itemStack;
    }
    
    @NotNull
    public final ItemStack build() {
        final String headTexture = this.headTexture;
        if (headTexture != null) {
            final String it = headTexture;
            final int n = 0;
            this.material = Material.PLAYER_HEAD;
        }
        ItemStack sourceItem;
        if ((sourceItem = this.sourceItem) == null) {
            sourceItem = new ItemStack(this.material, this.amount);
        }
        final ItemStack item = sourceItem;
        item.setType(this.material);
        item.setAmount(this.amount);
        NBT.modify(item, ItemBuilder::build$lambda$23);
        final Short durability = this.durability;
        if (durability != null) {
            final short it2 = durability.shortValue();
            final int n2 = 0;
            item.setDurability(it2);
        }
        final ItemStack itemStack = item;
        final Collection $this$toTypedArray$iv = this.flags;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        final ItemFlag[] original = thisCollection$iv.toArray(new ItemFlag[0]);
        itemStack.addItemFlags((ItemFlag[])Arrays.copyOf(original, original.length));
        final Map $this$forEach$iv = this.enchantments;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n3 = 0;
            final Enchantment enchantment = (Enchantment)entry.getKey();
            final int level = ((Number)entry.getValue()).intValue();
            item.addUnsafeEnchantment(enchantment, level);
        }
        return item;
    }
    
    private static final LegacyComponentSerializer legacySerializer_delegate$lambda$0() {
        return LegacyComponentSerializer.legacySection();
    }
    
    private static final void build$lambda$23$lambda$13$lambda$12(final ComponentLike $it, final ReadableNBT <unused var>, final ItemMeta meta) {
        meta.displayName($it.asComponent().decoration(TextDecoration.ITALIC, false));
    }
    
    private static final void build$lambda$23$lambda$17$lambda$16(final List $it, final ReadableNBT <unused var>, final ItemMeta meta) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* $it */
        //     2: checkcast       Ljava/lang/Iterable;
        //     5: astore_3       
        //     6: astore          12
        //     8: iconst_0       
        //     9: istore          $i$f$map
        //    11: aload_3         /* $this$map$iv */
        //    12: astore          5
        //    14: new             Ljava/util/ArrayList;
        //    17: dup            
        //    18: aload_3         /* $this$map$iv */
        //    19: bipush          10
        //    21: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapTo
        //    35: aload           $this$mapTo$iv$iv
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          8
        //    44: aload           8
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            105
        //    54: aload           8
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          item$iv$iv
        //    63: aload           destination$iv$iv
        //    65: aload           item$iv$iv
        //    67: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //    70: astore          10
        //    72: astore          13
        //    74: iconst_0       
        //    75: istore          $i$a$-map-ItemBuilder$build$2$3$1$1
        //    77: aload           line
        //    79: invokeinterface net/kyori/adventure/text/ComponentLike.asComponent:()Lnet/kyori/adventure/text/Component;
        //    84: getstatic       net/kyori/adventure/text/format/TextDecoration.ITALIC:Lnet/kyori/adventure/text/format/TextDecoration;
        //    87: iconst_0       
        //    88: invokeinterface net/kyori/adventure/text/Component.decoration:(Lnet/kyori/adventure/text/format/TextDecoration;Z)Lnet/kyori/adventure/text/Component;
        //    93: aload           13
        //    95: swap           
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            44
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: nop            
        //   111: aload           12
        //   113: swap           
        //   114: invokeinterface org/bukkit/inventory/meta/ItemMeta.lore:(Ljava/util/List;)V
        //   119: return         
        //    MethodParameters:
        //  Name          Flags      
        //  ------------  ---------
        //  $it           SYNTHETIC
        //  <unused var>  
        //  meta          
        //    StackMapTable: 00 02 FF 00 2C 00 0D 07 00 C3 07 01 E5 07 01 DD 07 00 FC 01 07 00 FC 07 00 D5 01 07 01 0C 00 00 00 07 01 DD 00 00 3C
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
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
    
    private static final void build$lambda$23$lambda$21(final ItemBuilder this$0, final ReadableNBT <unused var>, final ItemMeta meta) {
        if (meta instanceof EnchantmentStorageMeta) {
            final Map $this$forEach$iv = this$0.storedEnchantments;
            final int $i$f$forEach = 0;
            for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
                final Map.Entry element$iv = entry;
                final int n = 0;
                final Enchantment enchantment = (Enchantment)entry.getKey();
                final int level = ((Number)entry.getValue()).intValue();
                ((EnchantmentStorageMeta)meta).addStoredEnchant(enchantment, level, true);
            }
        }
    }
    
    private static final void build$lambda$23(final ItemBuilder this$0, final ReadWriteItemNBT writableNbt) {
        final ComponentLike displayName = this$0.displayName;
        if (displayName != null) {
            final ComponentLike it = displayName;
            final int n = 0;
            writableNbt.modifyMeta(ItemBuilder::build$lambda$23$lambda$13$lambda$12);
        }
        List it2;
        final List list = it2 = this$0.lore;
        final int n2 = 0;
        final List list2 = it2.isEmpty() ? null : list;
        if (list2 != null) {
            it2 = list2;
            final int n3 = 0;
            writableNbt.modifyMeta(ItemBuilder::build$lambda$23$lambda$17$lambda$16);
        }
        final String headTexture = this$0.headTexture;
        if (headTexture != null) {
            final String it3 = headTexture;
            final int n4 = 0;
            this$0.durability = 3;
            final ReadWriteNBT $this$build_u24lambda_u2423_u24lambda_u2419_u24lambda_u2418 = writableNbt.getOrCreateCompound("SkullOwner");
            final int n5 = 0;
            $this$build_u24lambda_u2423_u24lambda_u2419_u24lambda_u2418.setUUID("Id", UUID.randomUUID());
            $this$build_u24lambda_u2423_u24lambda_u2419_u24lambda_u2418.getOrCreateCompound("Properties").getCompoundList("textures").addCompound().setString("Value", it3);
        }
        writableNbt.modifyMeta(ItemBuilder::build$lambda$23$lambda$21);
        final Function1<? super ReadWriteItemNBT, ?> nbtModifier = this$0.nbtModifier;
        if (nbtModifier != null) {
            final Function1 it4 = nbtModifier;
            final int n6 = 0;
            final Function1 function1 = it4;
            Intrinsics.checkNotNull(writableNbt);
            function1.invoke(writableNbt);
        }
    }
    
    public ItemBuilder() {
        this(null, 0, null, null, null, null, null, null, null, null, 1023, null);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000*
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u000b0	¢\u0006\u0002\b\fH\u0087\b\u00f8\u0001\u0000J%\u0010\u0004\u001a\u00020\u00052\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u000b0	¢\u0006\u0002\b\fH\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007
                                                       \u0005\b\u009920\u0001¨\u0006""" }, d2 = { "Lru/elementcraft/commons/paper/ItemBuilder$Companion;", "", "<init>", "()V", "build", "Lorg/bukkit/inventory/ItemStack;", "server", "Lorg/bukkit/Server;", "block", "Lkotlin/Function1;", "Lru/elementcraft/commons/paper/ItemBuilder;", "", "Lkotlin/ExtensionFunctionType;", "paper" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "build(block)", imports = {}))
        @NotNull
        @java.lang.Deprecated
        public final ItemStack build(@NotNull final Server server, @NotNull final Function1<? super ItemBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(server, "server");
            Intrinsics.checkNotNullParameter(block, "block");
            final int $i$f$build = 0;
            final ItemBuilder itemBuilder = new ItemBuilder(null, 0, null, null, null, null, null, null, null, null, 1023, null);
            block.invoke(itemBuilder);
            return itemBuilder.build();
        }
        
        @NotNull
        public final ItemStack build(@NotNull final Function1<? super ItemBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            final int $i$f$build = 0;
            final ItemBuilder itemBuilder = new ItemBuilder(null, 0, null, null, null, null, null, null, null, null, 1023, null);
            block.invoke(itemBuilder);
            return itemBuilder.build();
        }
    }
}
