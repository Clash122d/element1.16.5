// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.BlockPredicateParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.ItemStackPredicateParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CloudCapability;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.annotation.specifier.DefaultNamespace;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.annotation.specifier.RequireExplicitNamespace;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.NamespacedKeyParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector.MultiplePlayerSelectorParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.MultiplePlayerSelector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector.MultipleEntitySelectorParser;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.MultipleEntitySelector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserParameters;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.annotation.specifier.AllowEmptySelection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector.SinglePlayerSelectorParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector.SingleEntitySelectorParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.ItemStackParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.location.Location2DParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.location.LocationParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.EnchantmentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.OfflinePlayerParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.PlayerParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.MaterialParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.WorldParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class BukkitParsers
{
    private BukkitParsers() {
    }
    
    public static <C> void register(final CommandManager<C> manager) {
        manager.parserRegistry().registerParser(WorldParser.worldParser()).registerParser(MaterialParser.materialParser()).registerParser(PlayerParser.playerParser()).registerParser(OfflinePlayerParser.offlinePlayerParser()).registerParser(EnchantmentParser.enchantmentParser()).registerParser(LocationParser.locationParser()).registerParser(Location2DParser.location2DParser()).registerParser(ItemStackParser.itemStackParser()).registerParser(SingleEntitySelectorParser.singleEntitySelectorParser()).registerParser(SinglePlayerSelectorParser.singlePlayerSelectorParser());
        manager.parserRegistry().registerAnnotationMapper(AllowEmptySelection.class, (annotation, type) -> ParserParameters.single(BukkitParserParameters.ALLOW_EMPTY_SELECTOR_RESULT, annotation.value()));
        manager.parserRegistry().registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)MultipleEntitySelector.class), parserParameters -> new MultipleEntitySelectorParser(parserParameters.get(BukkitParserParameters.ALLOW_EMPTY_SELECTOR_RESULT, true)));
        manager.parserRegistry().registerParserSupplier((TypeToken<Object>)TypeToken.get((Class<T>)MultiplePlayerSelector.class), parserParameters -> new MultiplePlayerSelectorParser(parserParameters.get(BukkitParserParameters.ALLOW_EMPTY_SELECTOR_RESULT, true)));
        if (CraftBukkitReflection.classExists("org.bukkit.NamespacedKey")) {
            registerParserSupplierFor(manager, NamespacedKeyParser.class);
            manager.parserRegistry().registerAnnotationMapper(RequireExplicitNamespace.class, (annotation, type) -> ParserParameters.single(BukkitParserParameters.REQUIRE_EXPLICIT_NAMESPACE, true));
            manager.parserRegistry().registerAnnotationMapper(DefaultNamespace.class, (annotation, type) -> ParserParameters.single(BukkitParserParameters.DEFAULT_NAMESPACE, annotation.value()));
        }
        if (manager.hasCapability(CloudBukkitCapabilities.BRIGADIER)) {
            registerParserSupplierFor(manager, ItemStackPredicateParser.class);
            registerParserSupplierFor(manager, BlockPredicateParser.class);
        }
    }
    
    private static void registerParserSupplierFor(final CommandManager<?> manager, final Class<?> argumentClass) {
        try {
            final Method registerParserSuppliers = argumentClass.getDeclaredMethod("registerParserSupplier", CommandManager.class);
            registerParserSuppliers.setAccessible(true);
            registerParserSuppliers.invoke(null, manager);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
