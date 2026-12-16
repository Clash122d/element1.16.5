// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.configuration.gui;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010$
                                                   \u0002\u0010\f
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0011
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007\u0012\u0014\b\u0002\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\u0004\b\u000b\u0010\fJ	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007H\u00c6\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007H\u00c6\u0003JS\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u00072\u0014\b\u0002\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J	\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!""" }, d2 = { "Lru/elementcraft/clans/configuration/gui/MainGuiWithClanConfiguration;", "", "defaultTemplate", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "deputyTemplate", "leaderTemplate", "customItems", "", "", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "itemTemplates", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Ljava/util/Map;Ljava/util/Map;)V", "getDefaultTemplate", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "getDeputyTemplate", "getLeaderTemplate", "getCustomItems", "()Ljava/util/Map;", "getItemTemplates", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        MainGuiWithClanConfiguration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MainGuiWithClanConfiguration.kt
                        ru/elementcraft/clans/configuration/gui/MainGuiWithClanConfiguration
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,233:1
                        1557#2:234
                        1628#2,3:235
                        1557#2:238
                        1628#2,3:239
                        1557#2:242
                        1628#2,3:243
                        1557#2:246
                        1628#2,3:247
                        1557#2:250
                        1628#2,3:251
                        1557#2:254
                        1628#2,3:255
                        1557#2:258
                        1628#2,3:259
                        1557#2:262
                        1628#2,3:263
                        1557#2:266
                        1628#2,3:267
                        1557#2:270
                        1628#2,3:271
                        1557#2:274
                        1628#2,3:275
                        *S KotlinDebug
                        *F
                        + 1 MainGuiWithClanConfiguration.kt
                        ru/elementcraft/clans/configuration/gui/MainGuiWithClanConfiguration
                        *L
                        75#1:234
                        75#1:235,3
                        92#1:238
                        92#1:239,3
                        100#1:242
                        100#1:243,3
                        110#1:246
                        110#1:247,3
                        126#1:250
                        126#1:251,3
                        138#1:254
                        138#1:255,3
                        150#1:258
                        150#1:259,3
                        163#1:262
                        163#1:263,3
                        178#1:266
                        178#1:267,3
                        201#1:270
                        201#1:271,3
                        225#1:274
                        225#1:275,3
                        *E
                        """ })
public final class MainGuiWithClanConfiguration
{
    @NotNull
    private final MenuTemplate defaultTemplate;
    @NotNull
    private final MenuTemplate deputyTemplate;
    @NotNull
    private final MenuTemplate leaderTemplate;
    @NotNull
    private final Map<Character, ItemConfiguration> customItems;
    @NotNull
    private final Map<Character, ItemConfiguration> itemTemplates;
    
    public MainGuiWithClanConfiguration(@NotNull final MenuTemplate defaultTemplate, @NotNull final MenuTemplate deputyTemplate, @NotNull final MenuTemplate leaderTemplate, @NotNull final Map<Character, ItemConfiguration> customItems, @NotNull final Map<Character, ItemConfiguration> itemTemplates) {
        Intrinsics.checkNotNullParameter((Object)defaultTemplate, "defaultTemplate");
        Intrinsics.checkNotNullParameter((Object)deputyTemplate, "deputyTemplate");
        Intrinsics.checkNotNullParameter((Object)leaderTemplate, "leaderTemplate");
        Intrinsics.checkNotNullParameter((Object)customItems, "customItems");
        Intrinsics.checkNotNullParameter((Object)itemTemplates, "itemTemplates");
        this.defaultTemplate = defaultTemplate;
        this.deputyTemplate = deputyTemplate;
        this.leaderTemplate = leaderTemplate;
        this.customItems = customItems;
        this.itemTemplates = itemTemplates;
    }
    
    @NotNull
    public final MenuTemplate getDefaultTemplate() {
        return this.defaultTemplate;
    }
    
    @NotNull
    public final MenuTemplate getDeputyTemplate() {
        return this.deputyTemplate;
    }
    
    @NotNull
    public final MenuTemplate getLeaderTemplate() {
        return this.leaderTemplate;
    }
    
    @NotNull
    public final Map<Character, ItemConfiguration> getCustomItems() {
        return this.customItems;
    }
    
    @NotNull
    public final Map<Character, ItemConfiguration> getItemTemplates() {
        return this.itemTemplates;
    }
    
    @NotNull
    public final MenuTemplate component1() {
        return this.defaultTemplate;
    }
    
    @NotNull
    public final MenuTemplate component2() {
        return this.deputyTemplate;
    }
    
    @NotNull
    public final MenuTemplate component3() {
        return this.leaderTemplate;
    }
    
    @NotNull
    public final Map<Character, ItemConfiguration> component4() {
        return this.customItems;
    }
    
    @NotNull
    public final Map<Character, ItemConfiguration> component5() {
        return this.itemTemplates;
    }
    
    @NotNull
    public final MainGuiWithClanConfiguration copy(@NotNull final MenuTemplate defaultTemplate, @NotNull final MenuTemplate deputyTemplate, @NotNull final MenuTemplate leaderTemplate, @NotNull final Map<Character, ItemConfiguration> customItems, @NotNull final Map<Character, ItemConfiguration> itemTemplates) {
        Intrinsics.checkNotNullParameter((Object)defaultTemplate, "defaultTemplate");
        Intrinsics.checkNotNullParameter((Object)deputyTemplate, "deputyTemplate");
        Intrinsics.checkNotNullParameter((Object)leaderTemplate, "leaderTemplate");
        Intrinsics.checkNotNullParameter((Object)customItems, "customItems");
        Intrinsics.checkNotNullParameter((Object)itemTemplates, "itemTemplates");
        return new MainGuiWithClanConfiguration(defaultTemplate, deputyTemplate, leaderTemplate, customItems, itemTemplates);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MainGuiWithClanConfiguration(defaultTemplate=" + this.defaultTemplate + ", deputyTemplate=" + this.deputyTemplate + ", leaderTemplate=" + this.leaderTemplate + ", customItems=" + this.customItems + ", itemTemplates=" + this.itemTemplates;
    }
    
    @Override
    public int hashCode() {
        int result = this.defaultTemplate.hashCode();
        result = result * 31 + this.deputyTemplate.hashCode();
        result = result * 31 + this.leaderTemplate.hashCode();
        result = result * 31 + this.customItems.hashCode();
        result = result * 31 + this.itemTemplates.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainGuiWithClanConfiguration)) {
            return false;
        }
        final MainGuiWithClanConfiguration mainGuiWithClanConfiguration = (MainGuiWithClanConfiguration)other;
        return Intrinsics.areEqual((Object)this.defaultTemplate, (Object)mainGuiWithClanConfiguration.defaultTemplate) && Intrinsics.areEqual((Object)this.deputyTemplate, (Object)mainGuiWithClanConfiguration.deputyTemplate) && Intrinsics.areEqual((Object)this.leaderTemplate, (Object)mainGuiWithClanConfiguration.leaderTemplate) && Intrinsics.areEqual((Object)this.customItems, (Object)mainGuiWithClanConfiguration.customItems) && Intrinsics.areEqual((Object)this.itemTemplates, (Object)mainGuiWithClanConfiguration.itemTemplates);
    }
    
    public MainGuiWithClanConfiguration() {
        this(null, null, null, null, null, 31, null);
    }
}
