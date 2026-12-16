// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.service;

import java.util.Iterator;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.World;
import ru.elementcraft.comets.configuration.SpawnConfiguration;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.paper.area.Area;
import org.bukkit.Material;
import org.bukkit.block.Block;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectListIterator;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.ObjectListFactory;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectList;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000@
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0014\u0015\u0016\u0017B'\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R!\u0010\u000b\u001a\u0015\u0012\f\u0012
                                                    \u000e*\u0004\u0018\u00010\r0\r0\f¢\u0006\u0002\b\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/comets/service/CometLocationValidateService;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "worldGuardPlugin", "Lcom/sk89q/worldguard/bukkit/WorldGuardPlugin;", "objectListFactory", "Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/list/factory/ObjectListFactory;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lcom/sk89q/worldguard/bukkit/WorldGuardPlugin;Lio/github/blackbaroness/fastutilextender/common/list/factory/ObjectListFactory;)V", "validators", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectList;", "Lru/elementcraft/comets/service/CometLocationValidateService$LocationValidator;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "validateLocation", "", "location", "Lorg/bukkit/Location;", "LocationValidator", "LocationProperBlockValidator", "LocationPlayerlessValidator", "LocationRegionlessValidator", "element-comets" })
public final class CometLocationValidateService
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final WorldGuardPlugin worldGuardPlugin;
    @NotNull
    private final ObjectList<LocationValidator> validators;
    
    @Inject
    public CometLocationValidateService(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final WorldGuardPlugin worldGuardPlugin, @NotNull final ObjectListFactory objectListFactory) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)worldGuardPlugin, "worldGuardPlugin");
        Intrinsics.checkNotNullParameter((Object)objectListFactory, "objectListFactory");
        this.configurationProvider = configurationProvider;
        this.worldGuardPlugin = worldGuardPlugin;
        final ObjectList build = objectListFactory.builder((Class)LocationValidator.class).content((Object[])new LocationValidator[] { new LocationProperBlockValidator(), new LocationPlayerlessValidator(), new LocationRegionlessValidator() }).unmodifiable().build();
        Intrinsics.checkNotNullExpressionValue((Object)build, "build(...)");
        this.validators = (ObjectList<LocationValidator>)build;
    }
    
    public final void validateLocation(@NotNull final Location location) throws InvalidLocationException {
        Intrinsics.checkNotNullParameter((Object)location, "location");
        final ObjectListIterator iterator = this.validators.iterator();
        Intrinsics.checkNotNullExpressionValue((Object)iterator, "iterator(...)");
        final ObjectListIterator objectListIterator = iterator;
        while (objectListIterator.hasNext()) {
            final LocationValidator validator = (LocationValidator)objectListIterator.next();
            validator.validate(location);
        }
    }
    
    public static final /* synthetic */ ConfigurationProvider access$getConfigurationProvider$p(final CometLocationValidateService $this) {
        return $this.configurationProvider;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020	2\u0006\u0010
                                                       \u001a\u00020\u000bH\u0002¨\u0006\f""" }, d2 = { "Lru/elementcraft/comets/service/CometLocationValidateService$LocationProperBlockValidator;", "Lru/elementcraft/comets/service/CometLocationValidateService$LocationValidator;", "<init>", "()V", "validate", "", "location", "Lorg/bukkit/Location;", "isInvalid", "", "block", "Lorg/bukkit/block/Block;", "element-comets" })
    private static final class LocationProperBlockValidator implements LocationValidator
    {
        public LocationProperBlockValidator() {
        }
        
        @Override
        public void validate(@NotNull final Location location) throws InvalidLocationException {
            Intrinsics.checkNotNullParameter((Object)location, "location");
            final Block block2 = location.getBlock();
            Intrinsics.checkNotNullExpressionValue((Object)block2, "getBlock(...)");
            final Block block = block2;
            if (!this.isInvalid(block)) {
                final Block relative = block.getRelative(0, -1, 0);
                Intrinsics.checkNotNullExpressionValue((Object)relative, "getRelative(...)");
                if (!this.isInvalid(relative)) {
                    return;
                }
            }
            throw new InvalidLocationException("Material is " + block.getType());
        }
        
        private final boolean isInvalid(final Block block) {
            return switch (WhenMappings.$EnumSwitchMapping$0[block.getType().ordinal()]) {
                case 1,  2,  3,  4 -> true;
                default -> false;
            };
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0018
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b""" }, d2 = { "Lru/elementcraft/comets/service/CometLocationValidateService$LocationPlayerlessValidator;", "Lru/elementcraft/comets/service/CometLocationValidateService$LocationValidator;", "<init>", "(Lru/elementcraft/comets/service/CometLocationValidateService;)V", "validate", "", "location", "Lorg/bukkit/Location;", "element-comets" })
    private final class LocationPlayerlessValidator implements LocationValidator
    {
        public LocationPlayerlessValidator() {
        }
        
        @Override
        public void validate(@NotNull final Location location) throws InvalidLocationException {
            Intrinsics.checkNotNullParameter((Object)location, "location");
            final int radius = ((Configuration)CometLocationValidateService.access$getConfigurationProvider$p(CometLocationValidateService.this).get()).getSpawn().getPlayerCheckRadius();
            final Area area = new Area(location, radius, 256, radius);
            if (area.playersInside().findAny().isPresent()) {
                throw new InvalidLocationException("There are players inside the area " + area);
            }
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0018
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b""" }, d2 = { "Lru/elementcraft/comets/service/CometLocationValidateService$LocationRegionlessValidator;", "Lru/elementcraft/comets/service/CometLocationValidateService$LocationValidator;", "<init>", "(Lru/elementcraft/comets/service/CometLocationValidateService;)V", "validate", "", "location", "Lorg/bukkit/Location;", "element-comets" })
    private final class LocationRegionlessValidator implements LocationValidator
    {
        public LocationRegionlessValidator() {
        }
        
        @Override
        public void validate(@NotNull final Location location) throws InvalidLocationException {
            Intrinsics.checkNotNullParameter((Object)location, "location");
            final SpawnConfiguration config = ((Configuration)CometLocationValidateService.access$getConfigurationProvider$p(CometLocationValidateService.this).get()).getSpawn();
            final int radius = config.getRegionCheckRadius();
            final World world2 = Bukkit.getWorld(config.getWorld());
            if (world2 == null) {
                throw new IllegalArgumentException("World not found: " + config.getWorld());
            }
            final World world = world2;
            final Area area = new Area(location, radius, 256, radius);
            final com.sk89q.worldedit.world.World wgWorld = BukkitAdapter.adapt(world);
            final RegionManager value = WorldGuard.getInstance().getPlatform().getRegionContainer().get(wgWorld);
            if (value == null) {
                throw new IllegalStateException("RegionManager not found for world: " + world.getName());
            }
            final RegionManager regionManager = value;
        Label_0143:
            for (final ProtectedRegion region : regionManager.getRegions().values()) {
                int x = area.minX();
                final int maxX = area.maxX();
                if (x <= maxX) {
                    while (true) {
                        int z = area.minZ();
                        final int maxZ = area.maxZ();
                        Label_0252: {
                            if (z <= maxZ) {
                                while (!region.contains(x, location.getBlockY(), z)) {
                                    if (z == maxZ) {
                                        break Label_0252;
                                    }
                                    ++z;
                                }
                                break;
                            }
                        }
                        if (x == maxX) {
                            continue Label_0143;
                        }
                        ++x;
                    }
                    throw new InvalidLocationException("Region " + region + " overlaps with area around " + location);
                }
            }
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0016
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u00e2\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                       \u0004\b!0\u0001¨\u0006\u0006\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/comets/service/CometLocationValidateService$LocationValidator;", "", "validate", "", "location", "Lorg/bukkit/Location;", "element-comets" })
    private interface LocationValidator
    {
        void validate(@NotNull final Location location) throws InvalidLocationException;
    }
}
