// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.limit;

import com.fastasyncworldedit.core.FaweCache;
import java.util.Set;

public class FaweLimit
{
    public int MAX_ACTIONS;
    public long MAX_CHANGES;
    public int MAX_FAILS;
    public long MAX_CHECKS;
    public int MAX_ITERATIONS;
    public int MAX_BLOCKSTATES;
    public int MAX_ENTITIES;
    public int MAX_HISTORY;
    public int MAX_EXPRESSION_MS;
    public int INVENTORY_MODE;
    public int SPEED_REDUCTION;
    public boolean FAST_PLACEMENT;
    public boolean CONFIRM_LARGE;
    public boolean RESTRICT_HISTORY_TO_REGIONS;
    public Set<String> STRIP_NBT;
    public boolean UNIVERSAL_DISALLOWED_BLOCKS;
    public Set<String> DISALLOWED_BLOCKS;
    public Set<PropertyRemap<?>> REMAP_PROPERTIES;
    public static FaweLimit MAX;
    
    public FaweLimit() {
        this.MAX_ACTIONS = 0;
        this.MAX_CHANGES = 0L;
        this.MAX_FAILS = 0;
        this.MAX_CHECKS = 0L;
        this.MAX_ITERATIONS = 0;
        this.MAX_BLOCKSTATES = 0;
        this.MAX_ENTITIES = 0;
        this.MAX_HISTORY = 0;
        this.MAX_EXPRESSION_MS = 0;
        this.INVENTORY_MODE = Integer.MAX_VALUE;
        this.SPEED_REDUCTION = Integer.MAX_VALUE;
        this.FAST_PLACEMENT = false;
        this.CONFIRM_LARGE = true;
        this.RESTRICT_HISTORY_TO_REGIONS = true;
        this.STRIP_NBT = null;
        this.UNIVERSAL_DISALLOWED_BLOCKS = true;
        this.DISALLOWED_BLOCKS = null;
        this.REMAP_PROPERTIES = null;
    }
    
    public boolean MAX_CHANGES() {
        return this.MAX_CHANGES-- > 0L;
    }
    
    public boolean MAX_FAILS() {
        return this.MAX_FAILS-- > 0;
    }
    
    public boolean MAX_CHECKS() {
        return this.MAX_CHECKS-- > 0L;
    }
    
    public boolean MAX_ITERATIONS() {
        return this.MAX_ITERATIONS-- > 0;
    }
    
    public boolean MAX_BLOCKSTATES() {
        return this.MAX_BLOCKSTATES-- > 0;
    }
    
    public boolean MAX_ENTITIES() {
        return this.MAX_ENTITIES-- > 0;
    }
    
    public void THROW_MAX_CHANGES() {
        if (this.MAX_CHANGES-- <= 0L) {
            throw FaweCache.MAX_CHANGES;
        }
    }
    
    public void THROW_MAX_FAILS() {
        if (this.MAX_FAILS-- <= 0) {
            throw FaweCache.MAX_CHECKS;
        }
    }
    
    public void THROW_MAX_CHECKS() {
        if (this.MAX_CHECKS-- <= 0L) {
            throw FaweCache.MAX_CHECKS;
        }
    }
    
    public void THROW_MAX_ITERATIONS() {
        if (this.MAX_ITERATIONS-- <= 0) {
            throw FaweCache.MAX_ITERATIONS;
        }
    }
    
    public void THROW_MAX_BLOCKSTATES() {
        if (this.MAX_BLOCKSTATES-- <= 0) {
            throw FaweCache.MAX_TILES;
        }
    }
    
    public void THROW_MAX_ENTITIES() {
        if (this.MAX_ENTITIES-- <= 0) {
            throw FaweCache.MAX_ENTITIES;
        }
    }
    
    public void THROW_MAX_CHANGES(final int amt) {
        final long max_CHANGES = this.MAX_CHANGES - amt;
        this.MAX_CHANGES = max_CHANGES;
        if (max_CHANGES <= 0L) {
            throw FaweCache.MAX_CHANGES;
        }
    }
    
    public void THROW_MAX_CHANGES(final long amt) {
        final long max_CHANGES = this.MAX_CHANGES - amt;
        this.MAX_CHANGES = max_CHANGES;
        if (max_CHANGES <= 0L) {
            throw FaweCache.MAX_CHANGES;
        }
    }
    
    public void THROW_MAX_FAILS(final int amt) {
        final int max_FAILS = this.MAX_FAILS - amt;
        this.MAX_FAILS = max_FAILS;
        if (max_FAILS <= 0) {
            throw FaweCache.MAX_CHECKS;
        }
    }
    
    public void THROW_MAX_CHECKS(final int amt) {
        final long max_CHECKS = this.MAX_CHECKS - amt;
        this.MAX_CHECKS = max_CHECKS;
        if (max_CHECKS <= 0L) {
            throw FaweCache.MAX_CHECKS;
        }
    }
    
    public void THROW_MAX_CHECKS(final long amt) {
        final long max_CHECKS = this.MAX_CHECKS - amt;
        this.MAX_CHECKS = max_CHECKS;
        if (max_CHECKS <= 0L) {
            throw FaweCache.MAX_CHECKS;
        }
    }
    
    public void THROW_MAX_ITERATIONS(final int amt) {
        final int max_ITERATIONS = this.MAX_ITERATIONS - amt;
        this.MAX_ITERATIONS = max_ITERATIONS;
        if (max_ITERATIONS <= 0) {
            throw FaweCache.MAX_ITERATIONS;
        }
    }
    
    public void THROW_MAX_BLOCKSTATES(final int amt) {
        final int max_BLOCKSTATES = this.MAX_BLOCKSTATES - amt;
        this.MAX_BLOCKSTATES = max_BLOCKSTATES;
        if (max_BLOCKSTATES <= 0) {
            throw FaweCache.MAX_TILES;
        }
    }
    
    public void THROW_MAX_ENTITIES(final int amt) {
        final int max_ENTITIES = this.MAX_ENTITIES - amt;
        this.MAX_ENTITIES = max_ENTITIES;
        if (max_ENTITIES <= 0) {
            throw FaweCache.MAX_ENTITIES;
        }
    }
    
    public boolean isUnlimited() {
        return this.MAX_CHANGES == Long.MAX_VALUE && this.MAX_FAILS == Integer.MAX_VALUE && this.MAX_CHECKS == Long.MAX_VALUE && this.MAX_ITERATIONS == Integer.MAX_VALUE && this.MAX_BLOCKSTATES == Integer.MAX_VALUE && this.MAX_ENTITIES == Integer.MAX_VALUE && this.MAX_HISTORY == Integer.MAX_VALUE && this.INVENTORY_MODE == 0 && this.SPEED_REDUCTION == 0 && this.FAST_PLACEMENT && !this.RESTRICT_HISTORY_TO_REGIONS && (this.STRIP_NBT == null || this.STRIP_NBT.isEmpty()) && !this.UNIVERSAL_DISALLOWED_BLOCKS && (this.DISALLOWED_BLOCKS == null || this.DISALLOWED_BLOCKS.isEmpty()) && (this.REMAP_PROPERTIES == null || this.REMAP_PROPERTIES.isEmpty());
    }
    
    public void set(final FaweLimit limit) {
        this.MAX_ACTIONS = limit.MAX_ACTIONS;
        this.MAX_CHANGES = limit.MAX_CHANGES;
        this.MAX_BLOCKSTATES = limit.MAX_BLOCKSTATES;
        this.MAX_CHECKS = limit.MAX_CHECKS;
        this.MAX_ENTITIES = limit.MAX_ENTITIES;
        this.MAX_FAILS = limit.MAX_FAILS;
        this.MAX_ITERATIONS = limit.MAX_ITERATIONS;
        this.MAX_HISTORY = limit.MAX_HISTORY;
        this.INVENTORY_MODE = limit.INVENTORY_MODE;
        this.SPEED_REDUCTION = limit.SPEED_REDUCTION;
        this.FAST_PLACEMENT = limit.FAST_PLACEMENT;
        this.CONFIRM_LARGE = limit.CONFIRM_LARGE;
        this.RESTRICT_HISTORY_TO_REGIONS = limit.RESTRICT_HISTORY_TO_REGIONS;
        this.STRIP_NBT = limit.STRIP_NBT;
        this.UNIVERSAL_DISALLOWED_BLOCKS = limit.UNIVERSAL_DISALLOWED_BLOCKS;
        this.DISALLOWED_BLOCKS = limit.DISALLOWED_BLOCKS;
        this.REMAP_PROPERTIES = limit.REMAP_PROPERTIES;
    }
    
    public FaweLimit copy() {
        final FaweLimit limit = new FaweLimit();
        limit.INVENTORY_MODE = this.INVENTORY_MODE;
        limit.SPEED_REDUCTION = this.SPEED_REDUCTION;
        limit.MAX_ACTIONS = this.MAX_ACTIONS;
        limit.MAX_CHANGES = this.MAX_CHANGES;
        limit.MAX_BLOCKSTATES = this.MAX_BLOCKSTATES;
        limit.MAX_CHECKS = this.MAX_CHECKS;
        limit.MAX_ENTITIES = this.MAX_ENTITIES;
        limit.MAX_FAILS = this.MAX_FAILS;
        limit.MAX_ITERATIONS = this.MAX_ITERATIONS;
        limit.MAX_HISTORY = this.MAX_HISTORY;
        limit.FAST_PLACEMENT = this.FAST_PLACEMENT;
        limit.CONFIRM_LARGE = this.CONFIRM_LARGE;
        limit.RESTRICT_HISTORY_TO_REGIONS = this.RESTRICT_HISTORY_TO_REGIONS;
        limit.STRIP_NBT = this.STRIP_NBT;
        limit.UNIVERSAL_DISALLOWED_BLOCKS = this.UNIVERSAL_DISALLOWED_BLOCKS;
        limit.DISALLOWED_BLOCKS = this.DISALLOWED_BLOCKS;
        limit.REMAP_PROPERTIES = this.REMAP_PROPERTIES;
        return limit;
    }
    
    @Override
    public String toString() {
        return "" + this.MAX_CHANGES;
    }
    
    static {
        FaweLimit.MAX = new FaweLimit() {
            @Override
            public boolean MAX_CHANGES() {
                return true;
            }
            
            @Override
            public boolean MAX_BLOCKSTATES() {
                return true;
            }
            
            @Override
            public boolean MAX_CHECKS() {
                return true;
            }
            
            @Override
            public boolean MAX_ENTITIES() {
                return true;
            }
            
            @Override
            public boolean MAX_FAILS() {
                return true;
            }
            
            @Override
            public boolean MAX_ITERATIONS() {
                return true;
            }
            
            @Override
            public boolean isUnlimited() {
                return true;
            }
            
            @Override
            public void THROW_MAX_CHANGES() {
            }
            
            @Override
            public void THROW_MAX_FAILS() {
            }
            
            @Override
            public void THROW_MAX_CHECKS() {
            }
            
            @Override
            public void THROW_MAX_ITERATIONS() {
            }
            
            @Override
            public void THROW_MAX_BLOCKSTATES() {
            }
            
            @Override
            public void THROW_MAX_ENTITIES() {
            }
            
            @Override
            public void THROW_MAX_CHANGES(final int amt) {
            }
            
            @Override
            public void THROW_MAX_FAILS(final int amt) {
            }
            
            @Override
            public void THROW_MAX_CHECKS(final int amt) {
            }
            
            @Override
            public void THROW_MAX_ITERATIONS(final int amt) {
            }
            
            @Override
            public void THROW_MAX_BLOCKSTATES(final int amt) {
            }
            
            @Override
            public void THROW_MAX_ENTITIES(final int amt) {
            }
        };
        FaweLimit.MAX.SPEED_REDUCTION = 0;
        FaweLimit.MAX.INVENTORY_MODE = 0;
        FaweLimit.MAX.MAX_ACTIONS = 1;
        FaweLimit.MAX.MAX_CHANGES = Long.MAX_VALUE;
        FaweLimit.MAX.MAX_FAILS = Integer.MAX_VALUE;
        FaweLimit.MAX.MAX_CHECKS = Long.MAX_VALUE;
        FaweLimit.MAX.MAX_ITERATIONS = Integer.MAX_VALUE;
        FaweLimit.MAX.MAX_BLOCKSTATES = Integer.MAX_VALUE;
        FaweLimit.MAX.MAX_ENTITIES = Integer.MAX_VALUE;
        FaweLimit.MAX.MAX_HISTORY = Integer.MAX_VALUE;
        FaweLimit.MAX.MAX_EXPRESSION_MS = 50;
        FaweLimit.MAX.FAST_PLACEMENT = true;
        FaweLimit.MAX.CONFIRM_LARGE = true;
        FaweLimit.MAX.RESTRICT_HISTORY_TO_REGIONS = false;
        FaweLimit.MAX.STRIP_NBT = null;
        FaweLimit.MAX.UNIVERSAL_DISALLOWED_BLOCKS = false;
        FaweLimit.MAX.DISALLOWED_BLOCKS = null;
        FaweLimit.MAX.REMAP_PROPERTIES = null;
    }
}
