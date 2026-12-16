// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Recipes;

import net.Zrips.CMILib.Version.Version;

public class CMIRecipeCraftData
{
    private float exp;
    private int cookingTime;
    
    public CMIRecipeCraftData(final float exp, final int cookingTime) {
        this.exp = 0.0f;
        this.cookingTime = 20;
        this.exp = exp;
        this.cookingTime = cookingTime;
    }
    
    public float getExp() {
        return this.exp;
    }
    
    public void setExp(float exp) {
        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1) && exp > 2.0f) {
            exp = 2.0f;
        }
        else if (!Version.isCurrentEqualOrHigher(Version.v1_17_R1) && exp > 1.0f) {
            exp = 1.0f;
        }
        if (exp < 0.0f) {
            exp = 0.0f;
        }
        this.exp = exp;
    }
    
    public int getCookingTime() {
        return this.cookingTime;
    }
    
    public void setCookingTime(final int cookingTime) {
        this.cookingTime = cookingTime;
    }
}
