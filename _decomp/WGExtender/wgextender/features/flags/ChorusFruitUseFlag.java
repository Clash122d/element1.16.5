// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.flags;

import com.sk89q.worldguard.protection.flags.StateFlag;

public class ChorusFruitUseFlag extends StateFlag
{
    private static ChorusFruitUseFlag instance;
    
    protected ChorusFruitUseFlag() {
        super("chorus-fruit-use", true);
    }
    
    public static ChorusFruitUseFlag getInstance() {
        return ChorusFruitUseFlag.instance;
    }
    
    public static void assignInstance() {
        ChorusFruitUseFlag.instance = new ChorusFruitUseFlag();
    }
}
