// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.target;

import com.sk89q.worldedit.world.block.BlockType;

public class ItemBlockMatcher implements TargetMatcher
{
    private final BlockType type;
    
    public ItemBlockMatcher(final BlockType type) {
        this.type = type;
    }
    
    @Override
    public String getMatchedTypeId() {
        return this.type.getId();
    }
    
    @Override
    public boolean test(final Target target) {
        return target.getTypeId().equals(this.getMatchedTypeId());
    }
}
