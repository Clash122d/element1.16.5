// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import javax.annotation.Nullable;
import java.util.regex.Pattern;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.entity.Entity;
import java.util.Objects;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.entity.metadata.EntityProperties;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.EntityFunction;

public class EntityRemover
{
    private final Type type;
    
    public static EntityRemover fromString(final String str) {
        final Type type = Type.findByPattern(str);
        if (type != null) {
            return new EntityRemover(type);
        }
        throw new IllegalArgumentException("Acceptable types: projectiles, items, paintings, itemframes, boats, minecarts, tnt, xp, or all");
    }
    
    private EntityRemover(final Type type) {
        this.type = type;
    }
    
    public EntityFunction createFunction() {
        final Type type = this.type;
        Preconditions.checkNotNull((Object)type, (Object)"type can't be null");
        return entity -> {
            final EntityProperties registryType = entity.getFacet((Class<? extends EntityProperties>)EntityProperties.class);
            if (registryType != null && type.matches(registryType)) {
                TaskManager.taskManager();
                Objects.requireNonNull(entity);
                final TaskManager taskManager;
                taskManager.sync(entity::remove);
                return true;
            }
            else {
                return false;
            }
        };
    }
    
    public enum Type permits EntityRemover$Type$1, EntityRemover$Type$2, EntityRemover$Type$3, EntityRemover$Type$4, EntityRemover$Type$5, EntityRemover$Type$6, EntityRemover$Type$7, EntityRemover$Type$8, EntityRemover$Type$9, EntityRemover$Type$10
    {
        ALL("all") {
            @Override
            boolean matches(final EntityProperties type) {
                for (final Type value : Type.values()) {
                    if (value != this && value.matches(type)) {
                        return true;
                    }
                }
                return false;
            }
        }, 
        PROJECTILES("projectiles?|arrows?") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isProjectile();
            }
        }, 
        ITEMS("items?|drops?") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isItem();
            }
        }, 
        FALLING_BLOCKS("falling(blocks?|sand|gravel)") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isFallingBlock();
            }
        }, 
        PAINTINGS("paintings?|art") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isPainting();
            }
        }, 
        ITEM_FRAMES("(item)frames?") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isItemFrame();
            }
        }, 
        BOATS("boats?") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isBoat();
            }
        }, 
        MINECARTS("(mine)?carts?") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isMinecart();
            }
        }, 
        TNT("tnt") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isTNT();
            }
        }, 
        XP_ORBS("xp") {
            @Override
            boolean matches(final EntityProperties type) {
                return type.isExperienceOrb();
            }
        };
        
        private final Pattern pattern;
        
        private Type(final String pattern) {
            this.pattern = Pattern.compile(pattern);
        }
        
        public boolean matches(final String str) {
            return this.pattern.matcher(str).matches();
        }
        
        abstract boolean matches(final EntityProperties type);
        
        @Nullable
        public static Type findByPattern(final String str) {
            for (final Type type : values()) {
                if (type.matches(str)) {
                    return type;
                }
            }
            return null;
        }
    }
}
