// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.configuration.gui;

import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0010\f
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\u0004\b
                                                   \u0010\u000bJ	\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007H\u00c6\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J	\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020	0\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration;", "", "confirmationBuyBoost", "", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "products", "", "", "Lru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration$Product;", "<init>", "(Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;Ljava/util/Map;)V", "getConfirmationBuyBoost", "()Ljava/lang/String;", "getTemplate", "()Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "getProducts", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Product", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        BoostShopGuiConfiguration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 BoostShopGuiConfiguration.kt
                        ru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,76:1
                        1557#2:77
                        1628#2,3:78
                        1557#2:81
                        1628#2,3:82
                        *S KotlinDebug
                        *F
                        + 1 BoostShopGuiConfiguration.kt
                        ru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration
                        *L
                        44#1:77
                        44#1:78,3
                        60#1:81
                        60#1:82,3
                        *E
                        """ })
public final class BoostShopGuiConfiguration
{
    @NotNull
    private final String confirmationBuyBoost;
    @NotNull
    private final MenuTemplate template;
    @NotNull
    private final Map<Character, Product> products;
    
    public BoostShopGuiConfiguration(@NotNull final String confirmationBuyBoost, @NotNull final MenuTemplate template, @NotNull final Map<Character, Product> products) {
        Intrinsics.checkNotNullParameter((Object)confirmationBuyBoost, "confirmationBuyBoost");
        Intrinsics.checkNotNullParameter((Object)template, "template");
        Intrinsics.checkNotNullParameter((Object)products, "products");
        this.confirmationBuyBoost = confirmationBuyBoost;
        this.template = template;
        this.products = products;
    }
    
    @NotNull
    public final String getConfirmationBuyBoost() {
        return this.confirmationBuyBoost;
    }
    
    @NotNull
    public final MenuTemplate getTemplate() {
        return this.template;
    }
    
    @NotNull
    public final Map<Character, Product> getProducts() {
        return this.products;
    }
    
    @NotNull
    public final String component1() {
        return this.confirmationBuyBoost;
    }
    
    @NotNull
    public final MenuTemplate component2() {
        return this.template;
    }
    
    @NotNull
    public final Map<Character, Product> component3() {
        return this.products;
    }
    
    @NotNull
    public final BoostShopGuiConfiguration copy(@NotNull final String confirmationBuyBoost, @NotNull final MenuTemplate template, @NotNull final Map<Character, Product> products) {
        Intrinsics.checkNotNullParameter((Object)confirmationBuyBoost, "confirmationBuyBoost");
        Intrinsics.checkNotNullParameter((Object)template, "template");
        Intrinsics.checkNotNullParameter((Object)products, "products");
        return new BoostShopGuiConfiguration(confirmationBuyBoost, template, products);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "BoostShopGuiConfiguration(confirmationBuyBoost=" + this.confirmationBuyBoost + ", template=" + this.template + ", products=" + this.products;
    }
    
    @Override
    public int hashCode() {
        int result = this.confirmationBuyBoost.hashCode();
        result = result * 31 + this.template.hashCode();
        result = result * 31 + this.products.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoostShopGuiConfiguration)) {
            return false;
        }
        final BoostShopGuiConfiguration boostShopGuiConfiguration = (BoostShopGuiConfiguration)other;
        return Intrinsics.areEqual((Object)this.confirmationBuyBoost, (Object)boostShopGuiConfiguration.confirmationBuyBoost) && Intrinsics.areEqual((Object)this.template, (Object)boostShopGuiConfiguration.template) && Intrinsics.areEqual((Object)this.products, (Object)boostShopGuiConfiguration.products);
    }
    
    public BoostShopGuiConfiguration() {
        this(null, null, null, 7, null);
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000*
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010 
                                                       \u0002\u0010\u000e
                                                       \u0002\b\r
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                       J	\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u0019\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/clans/configuration/gui/BoostShopGuiConfiguration$Product;", "", "amount", "", "icon", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "commands", "", "", "<init>", "(ILru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Ljava/util/List;)V", "getAmount", "()I", "getIcon", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getCommands", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "element-clans" })
    public static final class Product
    {
        private final int amount;
        @NotNull
        private final ItemConfiguration icon;
        @NotNull
        private final List<String> commands;
        
        public Product(final int amount, @NotNull final ItemConfiguration icon, @NotNull final List<String> commands) {
            Intrinsics.checkNotNullParameter((Object)icon, "icon");
            Intrinsics.checkNotNullParameter((Object)commands, "commands");
            this.amount = amount;
            this.icon = icon;
            this.commands = commands;
        }
        
        public final int getAmount() {
            return this.amount;
        }
        
        @NotNull
        public final ItemConfiguration getIcon() {
            return this.icon;
        }
        
        @NotNull
        public final List<String> getCommands() {
            return this.commands;
        }
        
        public final int component1() {
            return this.amount;
        }
        
        @NotNull
        public final ItemConfiguration component2() {
            return this.icon;
        }
        
        @NotNull
        public final List<String> component3() {
            return this.commands;
        }
        
        @NotNull
        public final Product copy(final int amount, @NotNull final ItemConfiguration icon, @NotNull final List<String> commands) {
            Intrinsics.checkNotNullParameter((Object)icon, "icon");
            Intrinsics.checkNotNullParameter((Object)commands, "commands");
            return new Product(amount, icon, commands);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Product(amount=" + this.amount + ", icon=" + this.icon + ", commands=" + this.commands;
        }
        
        @Override
        public int hashCode() {
            int result = Integer.hashCode(this.amount);
            result = result * 31 + this.icon.hashCode();
            result = result * 31 + this.commands.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            final Product product = (Product)other;
            return this.amount == product.amount && Intrinsics.areEqual((Object)this.icon, (Object)product.icon) && Intrinsics.areEqual((Object)this.commands, (Object)product.commands);
        }
    }
}
