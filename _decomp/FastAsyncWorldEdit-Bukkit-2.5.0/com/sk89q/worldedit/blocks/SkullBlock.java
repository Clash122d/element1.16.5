// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.blocks;

import java.util.Map;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BaseBlock;

@Deprecated(forRemoval = true)
public class SkullBlock extends BaseBlock
{
    private String owner;
    
    public SkullBlock(final BlockState state) {
        super(state);
        this.owner = "";
        this.owner = "";
    }
    
    public SkullBlock(final BlockState blockState, final String owner) {
        super(blockState);
        this.owner = "";
        this.setOwner(owner);
    }
    
    public void setOwner(final String owner) {
        if (owner == null) {
            this.owner = "";
        }
        else if (owner.length() > 16 || owner.isEmpty()) {
            this.owner = "";
        }
        else {
            this.owner = owner;
        }
    }
    
    public String getOwner() {
        return this.owner;
    }
    
    @Override
    public boolean hasNbtData() {
        return true;
    }
    
    @Override
    public String getNbtId() {
        return "skull";
    }
    
    @Override
    public CompoundTag getNbtData() {
        final Map<String, Tag> values = new HashMap<String, Tag>();
        final Map<String, Tag> inner = new HashMap<String, Tag>();
        inner.put("Name", new StringTag(this.owner));
        values.put(DeprecationUtil.getHeadOwnerKey(), new CompoundTag(inner));
        return new CompoundTag(values);
    }
    
    @Override
    public void setNbtData(final CompoundTag rootTag) {
        if (rootTag == null) {
            return;
        }
        final Map<String, Tag> values = rootTag.getValue();
        Tag t = values.get("id");
        if (!(t instanceof StringTag) || !((StringTag)t).getValue().equals(this.getNbtId())) {
            throw new RuntimeException(String.format("'%s' tile entity expected", this.getNbtId()));
        }
        t = values.get(DeprecationUtil.getHeadOwnerKey());
        if (t instanceof final CompoundTag compoundTag) {
            this.setOwner(compoundTag.getValue().get("Name").getValue().toString());
        }
    }
}
