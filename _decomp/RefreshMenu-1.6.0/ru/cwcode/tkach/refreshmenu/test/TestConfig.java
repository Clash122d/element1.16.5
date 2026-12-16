// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.test;

import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.configurationUI.UIConfigurable;
import ru.cwcode.tkach.refreshmenu.configurationUI.Configurable;

public class TestConfig implements Configurable
{
    static TestConfig instance;
    @UIConfigurable(name = "\u0418\u043d\u0442", material = Material.DIAMOND)
    int intval;
    @UIConfigurable
    double aDouble;
    @UIConfigurable
    boolean bool;
    @UIConfigurable
    String string;
    @UIConfigurable
    Material material;
    @UIConfigurable
    ItemStack item;
    @UIConfigurable
    Location location;
    
    private TestConfig() {
        this.intval = 1;
        this.aDouble = 1.1;
        this.bool = true;
        this.string = "asd";
        this.material = Material.STONE;
        this.item = new ItemStack(Material.GLOW_BERRIES);
        this.location = null;
    }
    
    public static TestConfig getInstance() {
        if (TestConfig.instance == null) {
            TestConfig.instance = new TestConfig();
        }
        return TestConfig.instance;
    }
}
