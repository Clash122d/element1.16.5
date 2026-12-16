// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.world.World;

@Deprecated
public class EditSessionFactory
{
    public EditSession getEditSession(final World world, final int maxBlocks) {
        throw new RuntimeException("Method needs to be implemented");
    }
    
    public EditSession getEditSession(final World world, final int maxBlocks, final Actor actor) {
        throw new RuntimeException("Method needs to be implemented");
    }
    
    public EditSession getEditSession(final World world, final int maxBlocks, final BlockBag blockBag) {
        throw new RuntimeException("Method needs to be implemented");
    }
    
    public EditSession getEditSession(final World world, final int maxBlocks, final BlockBag blockBag, final Actor actor) {
        throw new RuntimeException("Method needs to be implemented");
    }
    
    static final class EditSessionFactoryImpl extends EditSessionFactory
    {
        @Override
        public EditSession getEditSession(final World world, final int maxBlocks) {
            return this.getEditSession(world, maxBlocks, null, null);
        }
        
        @Override
        public EditSession getEditSession(final World world, final int maxBlocks, final Actor actor) {
            return this.getEditSession(world, maxBlocks, null, actor);
        }
        
        @Override
        public EditSession getEditSession(final World world, final int maxBlocks, final BlockBag blockBag) {
            return this.getEditSession(world, maxBlocks, blockBag, null);
        }
        
        @Override
        public EditSession getEditSession(final World world, final int maxBlocks, final BlockBag blockBag, final Actor actor) {
            return WorldEdit.getInstance().newEditSessionBuilder().world(world).maxBlocks(maxBlocks).blockBag(blockBag).actor(actor).build();
        }
    }
}
