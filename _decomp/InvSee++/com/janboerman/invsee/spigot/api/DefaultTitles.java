// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import com.janboerman.invsee.spigot.api.target.Target;

class DefaultTitles
{
    static final Title DEFAULT_MAIN_INVENTORY;
    static final Title DEFAULT_ENDER_INVENTORY;
    
    private DefaultTitles() {
    }
    
    static {
        DEFAULT_MAIN_INVENTORY = (target -> target.toString() + "'s inventory");
        DEFAULT_ENDER_INVENTORY = (target -> target.toString() + "'s enderchest");
    }
}
