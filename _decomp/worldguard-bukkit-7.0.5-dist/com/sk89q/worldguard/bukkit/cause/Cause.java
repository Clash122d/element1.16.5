// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.cause;

import java.util.UUID;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.projectiles.BlockProjectileSource;
import org.bukkit.entity.Creature;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.bukkit.paperlib.PaperLib;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Projectile;
import java.util.ArrayList;
import com.google.common.collect.Sets;
import java.util.Set;
import java.util.Collections;
import com.sk89q.worldguard.bukkit.internal.WGMetadata;
import org.bukkit.metadata.Metadatable;
import com.google.common.base.Joiner;
import org.bukkit.entity.EntityType;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import org.bukkit.entity.Player;
import javax.annotation.Nullable;
import org.bukkit.entity.Vehicle;
import org.bukkit.entity.TNTPrimed;
import com.google.common.base.Preconditions;
import java.util.List;

public final class Cause
{
    private static final String CAUSE_KEY = "worldguard.cause";
    private static final Cause UNKNOWN;
    private final List<Object> causes;
    private final boolean indirect;
    
    private Cause(final List<Object> causes, final boolean indirect) {
        Preconditions.checkNotNull((Object)causes);
        this.causes = causes;
        this.indirect = indirect;
    }
    
    public boolean isIndirect() {
        return this.indirect;
    }
    
    public boolean isKnown() {
        final Object object = this.getRootCause();
        return object != null && !(object instanceof TNTPrimed) && !(object instanceof Vehicle);
    }
    
    @Nullable
    public Object getRootCause() {
        if (!this.causes.isEmpty()) {
            return this.causes.get(0);
        }
        return null;
    }
    
    @Nullable
    public Player getFirstPlayer() {
        for (final Object object : this.causes) {
            if (object instanceof Player) {
                return (Player)object;
            }
        }
        return null;
    }
    
    @Nullable
    public Entity getFirstEntity() {
        for (final Object object : this.causes) {
            if (object instanceof Entity) {
                return (Entity)object;
            }
        }
        return null;
    }
    
    @Nullable
    public Entity getFirstNonPlayerEntity() {
        for (final Object object : this.causes) {
            if (object instanceof Entity && !(object instanceof Player)) {
                return (Entity)object;
            }
        }
        return null;
    }
    
    @Nullable
    public Block getFirstBlock() {
        for (final Object object : this.causes) {
            if (object instanceof Block) {
                return (Block)object;
            }
        }
        return null;
    }
    
    @Nullable
    public EntityType find(final EntityType... types) {
        for (final Object object : this.causes) {
            if (object instanceof Entity) {
                for (final EntityType type : types) {
                    if (((Entity)object).getType() == type) {
                        return type;
                    }
                }
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        return Joiner.on(" | ").join((Iterable)this.causes);
    }
    
    public static Cause create(@Nullable final Object... cause) {
        if (cause != null) {
            final Builder builder = new Builder(cause.length);
            builder.addAll(cause);
            return builder.build();
        }
        return Cause.UNKNOWN;
    }
    
    public static Cause unknown() {
        return Cause.UNKNOWN;
    }
    
    public static void trackParentCause(final Metadatable target, final Object parent) {
        if (target instanceof Block) {
            throw new IllegalArgumentException("Can't track causes on Blocks because Cause doesn't check block metadata");
        }
        WGMetadata.put(target, "worldguard.cause", parent);
    }
    
    public static void untrackParentCause(final Metadatable target) {
        WGMetadata.remove(target, "worldguard.cause");
    }
    
    static {
        UNKNOWN = new Cause(Collections.emptyList(), false);
    }
    
    private static final class Builder
    {
        private final List<Object> causes;
        private final Set<Object> seen;
        private boolean indirect;
        
        private Builder(final int expectedSize) {
            this.seen = Sets.newHashSet();
            this.causes = new ArrayList<Object>(expectedSize);
        }
        
        private void addAll(@Nullable final Object... element) {
            if (element != null) {
                for (final Object o : element) {
                    if (o != null) {
                        if (!this.seen.contains(o)) {
                            this.seen.add(o);
                            if (o instanceof TNTPrimed) {
                                this.addAll(((TNTPrimed)o).getSource());
                            }
                            else if (o instanceof Projectile) {
                                final ProjectileSource shooter = ((Projectile)o).getShooter();
                                this.addAll(shooter);
                                if (shooter == null && o instanceof Firework && PaperLib.isPaper()) {
                                    final UUID spawningUUID = ((Firework)o).getSpawningEntity();
                                    if (spawningUUID != null) {
                                        final Entity spawningEntity = Bukkit.getEntity(spawningUUID);
                                        if (spawningEntity != null) {
                                            this.addAll(spawningEntity);
                                        }
                                    }
                                }
                            }
                            else if (o instanceof Vehicle) {
                                ((Vehicle)o).getPassengers().forEach(xva$0 -> rec$.addAll(xva$0));
                            }
                            else if (o instanceof AreaEffectCloud) {
                                this.indirect = true;
                                this.addAll(((AreaEffectCloud)o).getSource());
                            }
                            else if (o instanceof Tameable) {
                                this.indirect = true;
                                this.addAll(((Tameable)o).getOwner());
                            }
                            else if (o instanceof Creature && ((Creature)o).getTarget() != null) {
                                this.indirect = true;
                                this.addAll(((Creature)o).getTarget());
                            }
                            else if (o instanceof BlockProjectileSource) {
                                this.addAll(((BlockProjectileSource)o).getBlock());
                            }
                            Object source = o;
                            final int index = this.causes.size();
                            while (source instanceof Metadatable && !(source instanceof Block)) {
                                source = WGMetadata.getIfPresent((Metadatable)source, "worldguard.cause", Object.class);
                                if (source != null) {
                                    this.causes.add(index, source);
                                    this.seen.add(source);
                                }
                            }
                            this.causes.add(o);
                        }
                    }
                }
            }
        }
        
        public Cause build() {
            return new Cause(this.causes, this.indirect, null);
        }
    }
}
