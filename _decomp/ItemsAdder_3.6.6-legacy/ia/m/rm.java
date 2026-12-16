// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.HashMap;

public class rM
{
    static HashMap<Material, Integer> Un;
    
    public static int ak(final Material material) {
        if (!rM.Un.containsKey(material)) {
            return 0;
        }
        return rM.Un.get(material);
    }
    
    public static int aM(final ItemStack itemStack) {
        return ak(itemStack.getType());
    }
    
    static {
        rM.Un = new rN();
    }
}
