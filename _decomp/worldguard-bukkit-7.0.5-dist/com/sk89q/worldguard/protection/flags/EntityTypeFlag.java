// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.sk89q.worldedit.world.entity.EntityTypes;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.entity.EntityType;

@Deprecated
public class EntityTypeFlag extends Flag<EntityType>
{
    protected EntityTypeFlag(final String name, @Nullable final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    protected EntityTypeFlag(final String name) {
        super(name);
    }
    
    @Override
    public EntityType parseInput(final FlagContext context) throws InvalidFlagFormat {
        String input = context.getUserInput();
        input = input.trim();
        final EntityType entityType = this.unmarshal(input);
        if (entityType == null) {
            throw new InvalidFlagFormat("\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u044b\u0439 \u0442\u0438\u043f \u043e\u0431\u044a\u0435\u043a\u0442\u0430: " + input);
        }
        return entityType;
    }
    
    @Override
    public EntityType unmarshal(@Nullable final Object o) {
        return EntityTypes.get(String.valueOf(o).toLowerCase());
    }
    
    @Override
    public Object marshal(final EntityType o) {
        return o.getId();
    }
}
