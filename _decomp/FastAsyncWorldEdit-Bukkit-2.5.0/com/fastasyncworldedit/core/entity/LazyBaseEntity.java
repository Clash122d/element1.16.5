// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.entity;

import javax.annotation.Nullable;
import com.fastasyncworldedit.core.util.TaskManager;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.world.entity.EntityType;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import java.util.function.Supplier;
import com.sk89q.worldedit.entity.BaseEntity;

public class LazyBaseEntity extends BaseEntity
{
    private Supplier<CompoundBinaryTag> saveTag;
    
    public LazyBaseEntity(final EntityType type, final Supplier<CompoundBinaryTag> saveTag) {
        super(type);
        this.saveTag = saveTag;
    }
    
    @Nullable
    @Override
    public CompoundBinaryTag getNbt() {
        final Supplier<CompoundBinaryTag> tmp = this.saveTag;
        if (tmp != null) {
            this.saveTag = null;
            if (Fawe.isMainThread()) {
                this.setNbt(tmp.get());
            }
            else {
                this.setNbt(TaskManager.taskManager().sync(tmp));
            }
        }
        return super.getNbt();
    }
}
