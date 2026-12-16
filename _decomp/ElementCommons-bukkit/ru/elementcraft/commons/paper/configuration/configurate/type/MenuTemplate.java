// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.type;

import kotlin.enums.EnumEntriesKt;
import ru.boomearo.menuinv.api.MenuType;
import kotlin.enums.EnumEntries;
import java.time.Duration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import java.util.Arrays;
import net.kyori.adventure.text.ComponentLike;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.TemplatePage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000F
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u001a
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0010\f
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0015
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Ba\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u000b0	\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u000b0	\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0	¢\u0006\u0004\b\u0002\u0010\u000eBK\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u000b0	\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u000b0	¢\u0006\u0004\b\u0002\u0010\u000fJ/\u0010 \u001a\u00020!2\u0006\u0010"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0012\u0010&\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020(0'"\u00020(¢\u0006\u0002\u0010)J\u000e\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011"\u0004\b\u0012\u0010\u0013R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015"\u0004\b\u0016\u0010\u0017R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u000b0	X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019"\u0004\b\u001a\u0010\u001bR&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020
                                                   \u0012\u0004\u0012\u00020\u000b0	X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001c\u0010\u0019"\u0004\b\u001d\u0010\u001bR&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0	X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001e\u0010\u0019"\u0004\b\u001f\u0010\u001b¨\u0006,""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "", "<init>", "()V", "title", "", "structure", "", "customItems", "", "", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "itemTemplates", "describingItemTemplates", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getStructure", "()Ljava/util/List;", "setStructure", "(Ljava/util/List;)V", "getCustomItems", "()Ljava/util/Map;", "setCustomItems", "(Ljava/util/Map;)V", "getItemTemplates", "setItemTemplates", "getDescribingItemTemplates", "setDescribingItemTemplates", "registerMenu", "Lru/boomearo/menuinv/api/TemplatePage;", "plugin", "Lorg/bukkit/plugin/Plugin;", "pluginPage", "Lru/boomearo/menuinv/api/PluginPage;", "tagResolvers", "", "Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;", "(Lorg/bukkit/plugin/Plugin;Lru/boomearo/menuinv/api/PluginPage;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)Lru/boomearo/menuinv/api/TemplatePage;", "findDescribingItemTemplate", "name", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        MenuTemplate.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MenuTemplate.kt
                        ru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate
                        + 2 _Strings.kt
                        kotlin/text/StringsKt___StringsKt
                        + 3 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        + 4 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        *L
                        1#1,77:1
                        488#2,11:78
                        37#3:89
                        36#3,3:90
                        216#4,2:93
                        *S KotlinDebug
                        *F
                        + 1 MenuTemplate.kt
                        ru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate
                        *L
                        52#1:78,11
                        60#1:89
                        60#1:90,3
                        63#1:93,2
                        *E
                        """ })
public class MenuTemplate implements Cloneable
{
    @NotNull
    private String title;
    @NotNull
    private List<String> structure;
    @NotNull
    private Map<Character, ItemConfiguration> customItems;
    @NotNull
    private Map<Character, ItemConfiguration> itemTemplates;
    @NotNull
    private Map<String, ItemConfiguration> describingItemTemplates;
    
    public MenuTemplate() {
        this.title = "";
        this.structure = CollectionsKt__CollectionsKt.emptyList();
        this.customItems = MapsKt__MapsKt.emptyMap();
        this.itemTemplates = MapsKt__MapsKt.emptyMap();
        this.describingItemTemplates = MapsKt__MapsKt.emptyMap();
    }
    
    @NotNull
    public final String getTitle() {
        return this.title;
    }
    
    public final void setTitle(@NotNull final String <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.title = <set-?>;
    }
    
    @NotNull
    public final List<String> getStructure() {
        return this.structure;
    }
    
    public final void setStructure(@NotNull final List<String> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.structure = <set-?>;
    }
    
    @NotNull
    public final Map<Character, ItemConfiguration> getCustomItems() {
        return this.customItems;
    }
    
    public final void setCustomItems(@NotNull final Map<Character, ItemConfiguration> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.customItems = <set-?>;
    }
    
    @NotNull
    public final Map<Character, ItemConfiguration> getItemTemplates() {
        return this.itemTemplates;
    }
    
    public final void setItemTemplates(@NotNull final Map<Character, ItemConfiguration> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.itemTemplates = <set-?>;
    }
    
    @NotNull
    public final Map<String, ItemConfiguration> getDescribingItemTemplates() {
        return this.describingItemTemplates;
    }
    
    public final void setDescribingItemTemplates(@NotNull final Map<String, ItemConfiguration> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.describingItemTemplates = <set-?>;
    }
    
    public MenuTemplate(@NotNull final String title, @NotNull final List<String> structure, @NotNull final Map<Character, ItemConfiguration> customItems, @NotNull final Map<Character, ItemConfiguration> itemTemplates, @NotNull final Map<String, ItemConfiguration> describingItemTemplates) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(structure, "structure");
        Intrinsics.checkNotNullParameter(customItems, "customItems");
        Intrinsics.checkNotNullParameter(itemTemplates, "itemTemplates");
        Intrinsics.checkNotNullParameter(describingItemTemplates, "describingItemTemplates");
        this();
        this.title = title;
        this.structure = structure;
        this.customItems = customItems;
        this.itemTemplates = itemTemplates;
        this.describingItemTemplates = describingItemTemplates;
    }
    
    public MenuTemplate(@NotNull final String title, @NotNull final List<String> structure, @NotNull final Map<Character, ItemConfiguration> customItems, @NotNull final Map<Character, ItemConfiguration> itemTemplates) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(structure, "structure");
        Intrinsics.checkNotNullParameter(customItems, "customItems");
        Intrinsics.checkNotNullParameter(itemTemplates, "itemTemplates");
        this(title, structure, customItems, itemTemplates, MapsKt__MapsKt.emptyMap());
    }
    
    @NotNull
    public final TemplatePage registerMenu(@NotNull final Plugin plugin, @NotNull final PluginPage pluginPage, @NotNull final TagResolver... tagResolvers) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "plugin"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* pluginPage */
        //     7: ldc             "pluginPage"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* tagResolvers */
        //    13: ldc             "tagResolvers"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_1         /* plugin */
        //    19: invokestatic    ru/boomearo/menuinv/api/Menu.registerPages:(Lorg/bukkit/plugin/Plugin;)Lru/boomearo/menuinv/api/PluginTemplatePages;
        //    22: aload_2         /* pluginPage */
        //    23: invokeinterface ru/boomearo/menuinv/api/PluginTemplatePages.createTemplatePage:(Lru/boomearo/menuinv/api/PluginPage;)Lru/boomearo/menuinv/api/TemplatePage;
        //    28: astore          4
        //    30: aload           4
        //    32: astore          $this$registerMenu_u24lambda_u246
        //    34: iconst_0       
        //    35: istore          $i$a$-apply-MenuTemplate$registerMenu$1
        //    37: aload           $this$registerMenu_u24lambda_u246
        //    39: getstatic       ru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate$EntriesMappings.entries$0:Lkotlin/enums/EnumEntries;
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: astore          7
        //    47: astore          8
        //    49: aload           7
        //    51: astore          9
        //    53: aload           9
        //    55: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    60: astore          10
        //    62: aload           10
        //    64: invokeinterface java/util/Iterator.hasNext:()Z
        //    69: ifeq            264
        //    72: aload           10
        //    74: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    79: astore          11
        //    81: aload           11
        //    83: checkcast       Lru/boomearo/menuinv/api/MenuType;
        //    86: astore          type
        //    88: iconst_0       
        //    89: istore          $i$a$-find-MenuTemplate$registerMenu$1$1
        //    91: aload_0         /* this */
        //    92: getfield        ru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate.structure:Ljava/util/List;
        //    95: invokestatic    kotlin/collections/CollectionsKt.firstOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //    98: checkcast       Ljava/lang/String;
        //   101: astore          14
        //   103: aload           14
        //   105: ifnull          230
        //   108: aload           14
        //   110: astore          $this$filterNot$iv
        //   112: iconst_0       
        //   113: istore          $i$f$filterNot
        //   115: aload           $this$filterNot$iv
        //   117: checkcast       Ljava/lang/CharSequence;
        //   120: astore          17
        //   122: new             Ljava/lang/StringBuilder;
        //   125: dup            
        //   126: invokespecial   java/lang/StringBuilder.<init>:()V
        //   129: checkcast       Ljava/lang/Appendable;
        //   132: astore          destination$iv$iv
        //   134: iconst_0       
        //   135: istore          $i$f$filterNotTo
        //   137: iconst_0       
        //   138: istore          20
        //   140: iload           20
        //   142: aload           $this$filterNotTo$iv$iv
        //   144: invokeinterface java/lang/CharSequence.length:()I
        //   149: if_icmpge       194
        //   152: aload           $this$filterNotTo$iv$iv
        //   154: iload           20
        //   156: invokeinterface java/lang/CharSequence.charAt:(I)C
        //   161: istore          element$iv$iv
        //   163: iload           element$iv$iv
        //   165: istore          it
        //   167: iconst_0       
        //   168: istore          $i$a$-filterNot-MenuTemplate$registerMenu$1$1$1
        //   170: iload           it
        //   172: invokestatic    kotlin/text/CharsKt.isWhitespace:(C)Z
        //   175: ifne            188
        //   178: aload           destination$iv$iv
        //   180: iload           element$iv$iv
        //   182: invokeinterface java/lang/Appendable.append:(C)Ljava/lang/Appendable;
        //   187: pop            
        //   188: iinc            20, 1
        //   191: goto            140
        //   194: aload           destination$iv$iv
        //   196: checkcast       Ljava/lang/StringBuilder;
        //   199: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   202: astore          24
        //   204: aload           24
        //   206: ifnull          230
        //   209: aload           type
        //   211: invokevirtual   ru/boomearo/menuinv/api/MenuType.getWidth:()I
        //   214: aload           24
        //   216: invokevirtual   java/lang/String.length:()I
        //   219: if_icmpne       226
        //   222: iconst_1       
        //   223: goto            231
        //   226: iconst_0       
        //   227: goto            231
        //   230: iconst_0       
        //   231: ifeq            255
        //   234: aload           type
        //   236: invokevirtual   ru/boomearo/menuinv/api/MenuType.getHeight:()I
        //   239: aload_0         /* this */
        //   240: getfield        ru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate.structure:Ljava/util/List;
        //   243: invokeinterface java/util/List.size:()I
        //   248: if_icmpne       255
        //   251: iconst_1       
        //   252: goto            256
        //   255: iconst_0       
        //   256: ifeq            62
        //   259: aload           11
        //   261: goto            265
        //   264: aconst_null    
        //   265: aload           8
        //   267: swap           
        //   268: dup            
        //   269: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   272: checkcast       Lru/boomearo/menuinv/api/MenuType;
        //   275: invokeinterface ru/boomearo/menuinv/api/TemplatePage.setMenuType:(Lru/boomearo/menuinv/api/MenuType;)Lru/boomearo/menuinv/api/TemplatePage;
        //   280: pop            
        //   281: aload           $this$registerMenu_u24lambda_u246
        //   283: aload_0         /* this */
        //   284: aload_3         /* tagResolvers */
        //   285: invokedynamic   BootstrapMethod #0, createTitle:(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;)Lru/boomearo/menuinv/api/InventoryTitleHandler;
        //   290: invokeinterface ru/boomearo/menuinv/api/TemplatePage.setInventoryTitle:(Lru/boomearo/menuinv/api/InventoryTitleHandler;)Lru/boomearo/menuinv/api/TemplatePage;
        //   295: pop            
        //   296: aload           $this$registerMenu_u24lambda_u246
        //   298: aload_0         /* this */
        //   299: getfield        ru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate.structure:Ljava/util/List;
        //   302: checkcast       Ljava/util/Collection;
        //   305: astore          $this$toTypedArray$iv
        //   307: iconst_0       
        //   308: istore          $i$f$toTypedArray
        //   310: aload           $this$toTypedArray$iv
        //   312: astore          thisCollection$iv
        //   314: aload           thisCollection$iv
        //   316: iconst_0       
        //   317: anewarray       Ljava/lang/String;
        //   320: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   325: checkcast       [Ljava/lang/String;
        //   328: astore          7
        //   330: aload           7
        //   332: aload           7
        //   334: arraylength    
        //   335: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   338: checkcast       [Ljava/lang/String;
        //   341: invokeinterface ru/boomearo/menuinv/api/TemplatePage.setStructure:([Ljava/lang/String;)Lru/boomearo/menuinv/api/TemplatePage;
        //   346: pop            
        //   347: aload_0         /* this */
        //   348: getfield        ru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate.customItems:Ljava/util/Map;
        //   351: astore          $this$forEach$iv
        //   353: iconst_0       
        //   354: istore          $i$f$forEach
        //   356: aload           $this$forEach$iv
        //   358: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   363: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   368: astore          10
        //   370: aload           10
        //   372: invokeinterface java/util/Iterator.hasNext:()Z
        //   377: ifeq            461
        //   380: aload           10
        //   382: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   387: checkcast       Ljava/util/Map$Entry;
        //   390: astore          element$iv
        //   392: aload           element$iv
        //   394: astore          12
        //   396: iconst_0       
        //   397: istore          $i$a$-forEach-MenuTemplate$registerMenu$1$3
        //   399: aload           12
        //   401: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   406: checkcast       Ljava/lang/Character;
        //   409: invokevirtual   java/lang/Character.charValue:()C
        //   412: istore          symbol
        //   414: aload           12
        //   416: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   421: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   424: astore          item
        //   426: aload           $this$registerMenu_u24lambda_u246
        //   428: iload           symbol
        //   430: new             Lru/boomearo/menuinv/api/icon/IconBuilder;
        //   433: dup            
        //   434: invokespecial   ru/boomearo/menuinv/api/icon/IconBuilder.<init>:()V
        //   437: aload           item
        //   439: invokedynamic   BootstrapMethod #1, onUpdate:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)Lru/boomearo/menuinv/api/icon/IconUpdate;
        //   444: invokevirtual   ru/boomearo/menuinv/api/icon/IconBuilder.setIconUpdate:(Lru/boomearo/menuinv/api/icon/IconUpdate;)Lru/boomearo/menuinv/api/icon/IconBuilder;
        //   447: checkcast       Lru/boomearo/menuinv/api/icon/ElementBuilder;
        //   450: invokeinterface ru/boomearo/menuinv/api/TemplatePage.setImmutableIngredient:(CLru/boomearo/menuinv/api/icon/ElementBuilder;)Lru/boomearo/menuinv/api/TemplatePage;
        //   455: pop            
        //   456: nop            
        //   457: nop            
        //   458: goto            370
        //   461: nop            
        //   462: aload           $this$registerMenu_u24lambda_u246
        //   464: invokedynamic   BootstrapMethod #2, onUpdateTime:()Lru/boomearo/menuinv/api/Delayable;
        //   469: invokeinterface ru/boomearo/menuinv/api/TemplatePage.setGlobalUpdateDelay:(Lru/boomearo/menuinv/api/Delayable;)Lru/boomearo/menuinv/api/TemplatePage;
        //   474: pop            
        //   475: nop            
        //   476: aload           4
        //   478: dup            
        //   479: ldc_w           "apply(...)"
        //   482: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   485: areturn        
        //    MethodParameters:
        //  Name          Flags  
        //  ------------  -----
        //  plugin        
        //  pluginPage    
        //  tagResolvers  
        //    StackMapTable: 00 0D FF 00 3E 00 0B 07 00 02 07 00 9C 07 00 9E 07 00 A0 07 00 A2 07 00 A2 01 07 00 96 07 00 A2 07 00 96 07 00 A4 00 00 FF 00 4D 00 15 07 00 02 07 00 9C 07 00 9E 07 00 A0 07 00 A2 07 00 A2 01 07 00 96 07 00 A2 07 00 96 07 00 A4 07 00 04 07 00 AE 01 07 00 B4 07 00 B4 01 07 00 B6 07 00 BB 01 01 00 00 FE 00 2F 01 01 01 F8 00 05 FF 00 1F 00 19 07 00 02 07 00 9C 07 00 9E 07 00 A0 07 00 A2 07 00 A2 01 07 00 96 07 00 A2 07 00 96 07 00 A4 07 00 04 07 00 AE 01 07 00 B4 07 00 B4 01 07 00 B6 07 00 BB 01 01 00 00 00 07 00 B4 00 00 FF 00 03 00 0F 07 00 02 07 00 9C 07 00 9E 07 00 A0 07 00 A2 07 00 A2 01 07 00 96 07 00 A2 07 00 96 07 00 A4 07 00 04 07 00 AE 01 07 00 B4 00 00 40 01 17 40 01 FF 00 07 00 0B 07 00 02 07 00 9C 07 00 9E 07 00 A0 07 00 A2 07 00 A2 01 07 00 96 07 00 A2 07 00 96 07 00 A4 00 00 40 07 00 04 FF 00 68 00 0C 07 00 02 07 00 9C 07 00 9E 07 00 A0 07 00 A2 07 00 A2 01 07 00 42 07 00 A2 01 07 00 A4 07 00 04 00 00 FB 00 5A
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
    
    @NotNull
    public final ItemConfiguration findDescribingItemTemplate(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final ItemConfiguration itemConfiguration = this.describingItemTemplates.get(name);
        if (itemConfiguration == null) {
            throw new IllegalArgumentException("Describing item template '" + name + "' not found");
        }
        return itemConfiguration;
    }
    
    @NotNull
    public Object clone() {
        return super.clone();
    }
    
    private static final String registerMenu$lambda$6$lambda$2(final MenuTemplate this$0, final TagResolver[] $tagResolvers, final InventoryPage it) {
        return AdventureExtensionsKt.legacy(ExtensionsKt.parseMiniMessage$default(this$0.title, Arrays.copyOf($tagResolvers, $tagResolvers.length), null, 2, null));
    }
    
    private static final ItemStack registerMenu$lambda$6$lambda$4$lambda$3(final ItemConfiguration $item, final InventoryPage <unused var>, final Player <unused var>) {
        return $item.toItem();
    }
    
    private static final Duration registerMenu$lambda$6$lambda$5(final InventoryPage <unused var>, final boolean <unused var>) {
        return Duration.ZERO;
    }
}
