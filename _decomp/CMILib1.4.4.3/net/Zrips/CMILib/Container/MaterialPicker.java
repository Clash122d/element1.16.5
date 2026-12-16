// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import java.util.Iterator;
import java.util.Map;
import org.bukkit.inventory.ItemStack;
import net.Zrips.CMILib.GUI.CMIGuiButton;
import java.util.TreeMap;
import net.Zrips.CMILib.GUI.CMIGui;
import net.Zrips.CMILib.Items.CMIMaterial;
import net.Zrips.CMILib.GUI.GUIManager;
import org.bukkit.entity.Player;

public class MaterialPicker
{
    Player player;
    
    public MaterialPicker(final Player player) {
        this.player = player;
    }
    
    public void pickedMaterial(final GUIManager.GUIClickType type, final CMIMaterial material) {
    }
    
    public boolean openPicker(final int page, final String title) {
        final CMIGui gui = new CMIGui(this.player) {
            @Override
            public void pageChange(final int page) {
                MaterialPicker.this.openPicker(page, title);
            }
        };
        gui.setTitle(title);
        final Map<String, CMIMaterial> map = new TreeMap<String, CMIMaterial>();
        for (final CMIMaterial one : CMIMaterial.values()) {
            if (one.isValidAsItemStack()) {
                map.put(one.toString(), one);
            }
        }
        final PageInfo pi = new PageInfo(45, map.size(), page);
        for (final CMIMaterial one2 : map.values()) {
            if (!one2.isValidAsItemStack()) {
                continue;
            }
            final ItemStack item = one2.newItemStack();
            if (pi.isContinue()) {
                continue;
            }
            if (pi.isBreak()) {
                break;
            }
            final CMIGuiButton button = new CMIGuiButton(item) {
                @Override
                public void click(final GUIManager.GUIClickType type) {
                    MaterialPicker.this.pickedMaterial(type, one2);
                }
            };
            gui.addButton(button);
        }
        gui.addPagination(pi);
        gui.fillEmptyButtons();
        gui.open();
        return true;
    }
}
