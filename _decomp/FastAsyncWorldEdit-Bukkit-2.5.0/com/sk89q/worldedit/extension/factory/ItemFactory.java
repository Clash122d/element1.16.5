// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory;

import com.sk89q.worldedit.internal.registry.InputParser;
import com.sk89q.worldedit.extension.factory.parser.DefaultItemParser;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.internal.registry.AbstractFactory;

public class ItemFactory extends AbstractFactory<BaseItem>
{
    public ItemFactory(final WorldEdit worldEdit) {
        super(worldEdit, new DefaultItemParser(worldEdit));
    }
}
