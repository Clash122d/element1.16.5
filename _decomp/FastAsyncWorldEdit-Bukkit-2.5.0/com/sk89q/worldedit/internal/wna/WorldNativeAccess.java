// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.wna;

import javax.annotation.Nullable;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import com.sk89q.worldedit.util.nbt.IntBinaryTag;
import com.sk89q.worldedit.util.nbt.StringBinaryTag;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.util.SideEffect;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.math.BlockVector3;

public interface WorldNativeAccess<NC, NBS, NP>
{
    default <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block, final SideEffectSet sideEffects) throws WorldEditException {
        Preconditions.checkNotNull((Object)position);
        Preconditions.checkNotNull((Object)block);
        this.setCurrentSideEffectSet(sideEffects);
        final int x = position.getBlockX();
        final int y = position.getBlockY();
        final int z = position.getBlockZ();
        final NC chunk = this.getChunk(x >> 4, z >> 4);
        final NP pos = this.getPosition(x, y, z);
        final NBS old = this.getBlockState(chunk, pos);
        NBS newState = this.toNative(block.toImmutableState());
        if (sideEffects.shouldApply(SideEffect.VALIDATION)) {
            newState = this.getValidBlockForPosition(newState, pos);
        }
        final NBS successState = this.setBlockState(chunk, pos, newState);
        boolean successful = successState != null;
        if ((successful || old == newState) && block instanceof BaseBlock) {
            final BaseBlock baseBlock = (BaseBlock)block;
            CompoundBinaryTag tag = baseBlock.getNbt();
            if (tag != null) {
                tag = tag.put((Map<String, ? extends BinaryTag>)ImmutableMap.of((Object)"id", (Object)StringBinaryTag.of(baseBlock.getNbtId()), (Object)"x", (Object)IntBinaryTag.of(position.getX()), (Object)"y", (Object)IntBinaryTag.of(position.getY()), (Object)"z", (Object)IntBinaryTag.of(position.getZ())));
                successful = this.updateTileEntity(pos, tag);
            }
        }
        if (successful) {
            if (sideEffects.getState(SideEffect.LIGHTING) == SideEffect.State.ON) {
                this.updateLightingForBlock(pos);
            }
            this.markAndNotifyBlock(pos, chunk, old, newState, sideEffects);
        }
        return successful;
    }
    
    default void applySideEffects(final BlockVector3 position, final BlockState previousType, final SideEffectSet sideEffectSet) {
        this.setCurrentSideEffectSet(sideEffectSet);
        final NP pos = this.getPosition(position.getX(), position.getY(), position.getZ());
        final NC chunk = this.getChunk(position.getX() >> 4, position.getZ() >> 4);
        final NBS oldData = this.toNative(previousType);
        final NBS newData = this.getBlockState(chunk, pos);
        if (sideEffectSet.getState(SideEffect.LIGHTING) == SideEffect.State.ON) {
            this.updateLightingForBlock(pos);
        }
        this.markAndNotifyBlock(pos, chunk, oldData, newData, sideEffectSet);
    }
    
    default void setCurrentSideEffectSet(final SideEffectSet sideEffectSet) {
    }
    
    NC getChunk(final int x, final int z);
    
    NBS toNative(final BlockState state);
    
    NBS getBlockState(final NC chunk, final NP position);
    
    @Nullable
    NBS setBlockState(final NC chunk, final NP position, final NBS state);
    
    NBS getValidBlockForPosition(final NBS block, final NP position);
    
    NP getPosition(final int x, final int y, final int z);
    
    void updateLightingForBlock(final NP position);
    
    boolean updateTileEntity(final NP position, final CompoundBinaryTag tag);
    
    void notifyBlockUpdate(final NC chunk, final NP position, final NBS oldState, final NBS newState);
    
    boolean isChunkTicking(final NC chunk);
    
    void markBlockChanged(final NC chunk, final NP position);
    
    void notifyNeighbors(final NP pos, final NBS oldState, final NBS newState);
    
    void updateNeighbors(final NP pos, final NBS oldState, final NBS newState, final int recursionLimit);
    
    void onBlockStateChange(final NP pos, final NBS oldState, final NBS newState);
    
    default void markAndNotifyBlock(final NP pos, final NC chunk, final NBS oldState, final NBS newState, final SideEffectSet sideEffectSet) {
        final NBS blockState1 = this.getBlockState(chunk, pos);
        if (blockState1 != newState) {
            return;
        }
        if (this.isChunkTicking(chunk)) {
            if (sideEffectSet.shouldApply(SideEffect.ENTITY_AI)) {
                this.notifyBlockUpdate(chunk, pos, oldState, newState);
            }
            else if (sideEffectSet.shouldApply(SideEffect.NETWORK)) {
                this.markBlockChanged(chunk, pos);
            }
        }
        if (sideEffectSet.shouldApply(SideEffect.NEIGHBORS)) {
            this.notifyNeighbors(pos, oldState, newState);
        }
        if (sideEffectSet.shouldApply(SideEffect.NEIGHBORS)) {
            this.updateNeighbors(pos, oldState, newState, 512);
        }
        if (sideEffectSet.shouldApply(SideEffect.POI_UPDATE)) {
            this.onBlockStateChange(pos, oldState, blockState1);
        }
    }
    
    void flush();
}
