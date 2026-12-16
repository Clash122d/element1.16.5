// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import java.util.ArrayList;
import net.diecode.killermoney.enums.RunMethod;

public class CItemProperties
{
    private boolean keepDefaultItems;
    private final RunMethod runMethod;
    private final ArrayList<CItem> cItems;
    private final boolean enabled;
    
    public CItemProperties(final boolean keepDefaultItems, final RunMethod runMethod, final ArrayList<CItem> cItems, final boolean enabled) {
        this.keepDefaultItems = true;
        this.keepDefaultItems = keepDefaultItems;
        this.runMethod = runMethod;
        this.cItems = cItems;
        this.enabled = enabled;
    }
    
    public boolean isKeepDefaultItems() {
        return this.keepDefaultItems;
    }
    
    public RunMethod getRunMethod() {
        return this.runMethod;
    }
    
    public ArrayList<CItem> getCItems() {
        return this.cItems;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
}
