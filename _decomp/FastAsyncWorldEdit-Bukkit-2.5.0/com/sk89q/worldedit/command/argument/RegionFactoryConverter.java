// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import org.enginehub.piston.converter.ArgumentConverter;
import com.google.common.collect.SetMultimap;
import org.enginehub.piston.converter.MultiKeyConverter;
import com.sk89q.worldedit.regions.factory.CylinderRegionFactory;
import com.sk89q.worldedit.regions.factory.SphereRegionFactory;
import com.sk89q.worldedit.regions.factory.CuboidRegionFactory;
import com.google.common.collect.ImmutableSetMultimap;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.regions.factory.RegionFactory;
import org.enginehub.piston.CommandManager;

public class RegionFactoryConverter
{
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter((Key<Object>)Key.of(RegionFactory.class), MultiKeyConverter.builder((com.google.common.collect.SetMultimap<Object, String>)ImmutableSetMultimap.builder().put((Object)new CuboidRegionFactory(), (Object)"cuboid").put((Object)new SphereRegionFactory(), (Object)"sphere").putAll((Object)new CylinderRegionFactory(1.0), (Object[])new String[] { "cyl", "cylinder" }).build()).errorMessage(arg -> "Not a known region type: " + arg).build());
    }
    
    private RegionFactoryConverter() {
    }
}
