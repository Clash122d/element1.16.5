// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import java.util.Iterator;
import java.util.List;
import com.saicone.rtag.tag.TagCompound;
import com.saicone.rtag.tag.TagList;
import com.saicone.rtag.Rtag;
import com.saicone.rtag.item.ItemTagStream;
import java.util.Set;
import com.saicone.rtag.item.ItemMirror;

public class IContainerMirror implements ItemMirror
{
    private static final Set<String> CONTAINERS;
    private final ItemTagStream stream;
    private final Object[] path;
    private final boolean slotList;
    
    public IContainerMirror(final ItemTagStream stream, final boolean component) {
        this.stream = stream;
        if (component) {
            this.path = new Object[] { "minecraft:container" };
            this.slotList = true;
        }
        else {
            this.path = new Object[] { "BlockEntityTag", "Items" };
            this.slotList = false;
        }
    }
    
    @Override
    public float getMinVersion() {
        return 9.0f;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (this.isContainer(from, id)) {
            this.processComponents(components, from, to);
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (this.isContainer(to, id)) {
            this.processComponents(components, from, to);
        }
    }
    
    private boolean isContainer(final float version, final String id) {
        if (version <= 20.03f) {
            return id.contains("shulker_box");
        }
        return IContainerMirror.CONTAINERS.contains(id);
    }
    
    public void processComponents(final Object components, final float from, final float to) {
        final Object container = Rtag.INSTANCE.getExact(components, this.path);
        if (container != null) {
            final List<Object> items = TagList.getValue(container);
            if (this.slotList) {
                for (final Object slot : items) {
                    final Object item = TagCompound.get(slot, "item");
                    this.stream.onLoad(item, from, to);
                }
            }
            else {
                for (final Object item2 : items) {
                    this.stream.onLoad(item2, from, to);
                }
            }
        }
    }
    
    static {
        CONTAINERS = Set.of(new String[] { "minecraft:chiseled_bookshelf", "minecraft:chest", "minecraft:furnace", "minecraft:ender_chest", "minecraft:shulker_box", "minecraft:white_shulker_box", "minecraft:orange_shulker_box", "minecraft:magenta_shulker_box", "minecraft:light_blue_shulker_box", "minecraft:yellow_shulker_box", "minecraft:lime_shulker_box", "minecraft:pink_shulker_box", "minecraft:gray_shulker_box", "minecraft:light_gray_shulker_box", "minecraft:cyan_shulker_box", "minecraft:purple_shulker_box", "minecraft:blue_shulker_box", "minecraft:brown_shulker_box", "minecraft:green_shulker_box", "minecraft:red_shulker_box", "minecraft:black_shulker_box", "minecraft:hopper", "minecraft:dispenser", "minecraft:dropper", "minecraft:trapped_chest", "minecraft:crafter", "minecraft:brewing_stand", "minecraft:barrel", "minecraft:smoker", "minecraft:blast_furnace", "minecraft:campfire", "minecraft:soul_campfire" });
    }
}
