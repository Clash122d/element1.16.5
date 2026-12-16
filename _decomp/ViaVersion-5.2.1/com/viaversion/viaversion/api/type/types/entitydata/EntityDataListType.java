// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.entitydata;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import io.netty.buffer.ByteBuf;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.type.Type;

public final class EntityDataListType extends EntityDataListTypeTemplate
{
    private final Type<EntityData> type;
    
    public EntityDataListType(final Type<EntityData> type) {
        Preconditions.checkNotNull((Object)type);
        this.type = type;
    }
    
    @Override
    public List<EntityData> read(final ByteBuf buffer) {
        final List<EntityData> list = new ArrayList<EntityData>();
        EntityData data;
        do {
            data = this.type.read(buffer);
            if (data != null) {
                list.add(data);
            }
        } while (data != null);
        return list;
    }
    
    @Override
    public void write(final ByteBuf buffer, final List<EntityData> object) {
        for (final EntityData data : object) {
            this.type.write(buffer, data);
        }
        this.type.write(buffer, null);
    }
}
