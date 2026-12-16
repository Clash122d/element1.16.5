// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.jnbt.ByteTag;
import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.registry.state.IntegerProperty;

public class NoteBlockCompatibilityHandler implements NBTCompatibilityHandler
{
    private static final IntegerProperty NoteProperty;
    
    @Override
    public <B extends BlockStateHolder<B>> boolean isAffectedBlock(final B block) {
        return NoteBlockCompatibilityHandler.NoteProperty != null && block.getBlockType() == BlockTypes.NOTE_BLOCK;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> BlockStateHolder<?> updateNBT(final B block, final Map<String, Tag> values) {
        final Tag noteTag = values.get("note");
        if (noteTag instanceof final ByteTag byteTag) {
            final Byte note = byteTag.getValue();
            if (note != null) {
                values.clear();
                return ((BlockStateHolder<BlockStateHolder>)block).with(NoteBlockCompatibilityHandler.NoteProperty, (int)note).toImmutableState();
            }
        }
        return block;
    }
    
    static {
        IntegerProperty temp;
        try {
            temp = (IntegerProperty)BlockTypes.NOTE_BLOCK.getProperty("note");
        }
        catch (final NullPointerException | IllegalArgumentException | ClassCastException e) {
            temp = null;
        }
        NoteProperty = temp;
    }
}
