// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import kotlin.jvm.functions.Function1;
import ru.boomearo.langhelper.versions.LangType;
import ru.boomearo.langhelper.LangHelper;
import org.bukkit.inventory.ItemStack;
import java.util.function.Function;
import org.bukkit.block.Biome;
import org.bukkit.entity.EntityType;
import java.util.Locale;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfigurationProvider;
import ru.elementcraft.commons.paper.configuration.PaperCommonsConfiguration;
import kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bukkit.Material;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Cache;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/paper/BukkitTranslations;", "", "<init>", "()V", "Companion", "paper" })
public final class BukkitTranslations
{
    @NotNull
    public static final Companion Companion;
    private static final Cache<Material, String> materialTranslationsCache;
    
    private BukkitTranslations() {
    }
    
    public static final /* synthetic */ Cache access$getMaterialTranslationsCache$cp() {
        return BukkitTranslations.materialTranslationsCache;
    }
    
    static {
        Companion = new Companion(null);
        materialTranslationsCache = Caffeine.newBuilder().expireAfterAccess(Duration.ofMinutes(30L)).build();
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000>
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010	\u001a\u00020\b2\u0006\u0010
                                                       \u001a\u00020\u000bJ\u000e\u0010	\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010	\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010	\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010	\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0006J\u000e\u0010	\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014RN\u0010\u0004\u001aB\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/commons/paper/BukkitTranslations$Companion;", "", "<init>", "()V", "materialTranslationsCache", "Lru/elementcraft/commons/__libraries__/com/github/benmanes/caffeine/cache/Cache;", "Lorg/bukkit/Material;", "kotlin.jvm.PlatformType", "", "translate", "woodType", "Lru/elementcraft/commons/paper/WoodType;", "flowerType", "Lru/elementcraft/commons/paper/FlowerType;", "entityType", "Lorg/bukkit/entity/EntityType;", "biome", "Lorg/bukkit/block/Biome;", "material", "item", "Lorg/bukkit/inventory/ItemStack;", "paper" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final String translate(@NotNull final WoodType woodType) {
            Intrinsics.checkNotNullParameter(woodType, "woodType");
            String lowerCase;
            if ((lowerCase = PaperCommonsConfigurationProvider.Companion.getInstance().get().getTranslations().getWoodTypes().get(woodType)) == null) {
                Intrinsics.checkNotNullExpressionValue(lowerCase = woodType.name().toLowerCase(Locale.ROOT), "toLowerCase(...)");
            }
            return lowerCase;
        }
        
        @NotNull
        public final String translate(@NotNull final FlowerType flowerType) {
            Intrinsics.checkNotNullParameter(flowerType, "flowerType");
            String lowerCase;
            if ((lowerCase = PaperCommonsConfigurationProvider.Companion.getInstance().get().getTranslations().getFlowerTypes().get(flowerType)) == null) {
                Intrinsics.checkNotNullExpressionValue(lowerCase = flowerType.name().toLowerCase(Locale.ROOT), "toLowerCase(...)");
            }
            return lowerCase;
        }
        
        @NotNull
        public final String translate(@NotNull final EntityType entityType) {
            Intrinsics.checkNotNullParameter(entityType, "entityType");
            String lowerCase;
            if ((lowerCase = PaperCommonsConfigurationProvider.Companion.getInstance().get().getTranslations().getEntityTypes().get(entityType)) == null) {
                Intrinsics.checkNotNullExpressionValue(lowerCase = entityType.name().toLowerCase(Locale.ROOT), "toLowerCase(...)");
            }
            return lowerCase;
        }
        
        @NotNull
        public final String translate(@NotNull final Biome biome) {
            Intrinsics.checkNotNullParameter(biome, "biome");
            String lowerCase;
            if ((lowerCase = PaperCommonsConfigurationProvider.Companion.getInstance().get().getTranslations().getBiomes().get(biome)) == null) {
                Intrinsics.checkNotNullExpressionValue(lowerCase = biome.name().toLowerCase(Locale.ROOT), "toLowerCase(...)");
            }
            return lowerCase;
        }
        
        @NotNull
        public final String translate(@NotNull final Material material) {
            Intrinsics.checkNotNullParameter(material, "material");
            final String value = BukkitTranslations.access$getMaterialTranslationsCache$cp().get(material, Companion::translate$lambda$1);
            Intrinsics.checkNotNullExpressionValue(value, "get(...)");
            return value;
        }
        
        @NotNull
        public final String translate(@NotNull final ItemStack item) {
            Intrinsics.checkNotNullParameter(item, "item");
            final String itemNameSafe = LangHelper.getInstance().getTranslateManager().getItemNameSafe(item, LangType.RU_RU);
            Intrinsics.checkNotNullExpressionValue(itemNameSafe, "getItemNameSafe(...)");
            return itemNameSafe;
        }
        
        private static final String translate$lambda$0(final Material it) {
            return BukkitTranslations.Companion.translate(new ItemStack(it));
        }
        
        private static final String translate$lambda$1(final Function1 $tmp0, final Object p0) {
            return $tmp0.invoke(p0);
        }
    }
}
