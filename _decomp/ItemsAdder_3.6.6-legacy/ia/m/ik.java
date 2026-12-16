// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import dev.lone.itemsadder.Main;
import org.bukkit.Material;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import java.util.HashMap;

public class iK
{
    final rd EU;
    final G EV;
    final HashMap<String, iO> EW;
    public final iH EX;
    public static ItemStack EY;
    public static ItemStack EZ;
    public static ItemStack Fa;
    public static ItemStack Fb;
    
    public iK(final Plugin plugin, final G ev) {
        this.EU = new rd(plugin, true, "ia_gui.yml", true, true);
        this.EV = ev;
        iK.Fb = this.r("settings.categories_view.icons.search.item", "ia-button-search");
        iK.EY = this.r("settings.category_view.icons.back.item", "ia-button-back");
        iK.EZ = this.r("settings.category_view.icons.previous_page.item", "ia-button-previous-page");
        iK.Fa = this.r("settings.category_view.icons.next_page.item", "ia-button-next-page");
        iJ.EJ = this.r("settings.crafting_preview.icons.loot_blocks.item", "ia-button-loot-blocks");
        iJ.EK = this.r("settings.crafting_preview.icons.worlds_populators.item", "ia-button-worlds-populators");
        iJ.EL = this.r("settings.crafting_preview.icons.surface_populators.item", "ia-button-surface-decorators");
        iJ.EM = this.r("settings.crafting_preview.icons.trees_populators.item", "ia-button-trees-populators");
        iJ.EN = this.r("settings.crafting_preview.icons.seed_result.item", "ia-button-seed-result");
        iJ.EO = this.r("settings.crafting_preview.icons.loot_mobs.item", "ia-button-loot-mobs");
        iJ.EP = this.r("settings.crafting_preview.icons.loot_fishing.item", "ia-button-loot-fishing");
        iJ.EQ = this.r("settings.crafting_preview.icons.vehicle_fuel.item", "ia-button-vehicle-fuel-items");
        iJ.ER = this.r("settings.crafting_preview.icons.get_item.item", "ia-button-get-item");
        iJ.ES = this.r("settings.crafting_preview.icons.previous_recipe.item", "ia-button-previous-recipe");
        iJ.ET = this.r("settings.crafting_preview.icons.next_recipe.item", "ia-button-next-recipe");
        iJ.ED = ev.aT.ki.get(this.EU.cM("settings.crafting_preview.no_recipe_font_image.name"));
        iJ.EE = ev.aT.ki.get(this.EU.cM("settings.crafting_preview.craft_font_image.name"));
        if (iJ.ED == null) {
            iJ.ED = iJ.EE;
        }
        iJ.EF = ev.aT.ki.get(this.EU.cM("settings.crafting_preview.cook_font_image.name"));
        iJ.EG = ev.aT.ki.get(this.EU.cM("settings.crafting_preview.anvil_repair_font_image.name"));
        iJ.EH = ev.aT.ki.get(this.EU.cM("settings.crafting_preview.smithing_font_image.name"));
        iI.Ek = ev.aT.ki.get(this.EU.cM("settings.category_view.font_image.name"));
        iI.El = this.EU.cN("settings.category_view.title_position_pixels");
        iI.Em = this.EU.cN("settings.category_view.font_image.x_position_pixels");
        iH.Eg = ev.aT.ki.get(this.EU.cM("settings.categories_view.font_image.name"));
        this.EW = new HashMap<String, iO>();
        for (final Map.Entry<String, V> entry : ev.aq.entrySet()) {
            this.EW.put(entry.getKey(), new iO(ev, (eL)entry.getValue()));
        }
        (this.EX = new iH(plugin, ev, this)).jr();
        this.EX.ju();
        this.EX.jt();
        this.EX.jv();
        this.EX.jw();
    }
    
    public iO ad(final ItemStack itemStack) {
        if (eL.isCustomItem(itemStack)) {
            return this.EW.get(eL.r(itemStack));
        }
        return null;
    }
    
    ItemStack r(final String s, final String s2) {
        ItemStack z = this.EV.z(this.EU.cM(s));
        if (z == null) {
            z = new ItemStack(Material.STONE);
        }
        final ItemStack ae = ae(z);
        rm.g(ae, Main.Ax.dR(s2));
        return ae;
    }
    
    public static ItemStack ae(final ItemStack itemStack) {
        final ItemStack itemStack2 = new ItemStack(itemStack.getType());
        final NItem nItem = new NItem(itemStack);
        final NItem nItem2 = new NItem(itemStack2);
        if (nItem.hasKey("CustomModelData")) {
            nItem2.setInt("CustomModelData", nItem.getInt("CustomModelData"));
        }
        if (itemStack.getType() == Material.POTION || itemStack.getType() == Material.SPLASH_POTION || itemStack.getType() == Material.LINGERING_POTION) {
            nItem2.setInt("CustomPotionColor", nItem.getInt("CustomPotionColor"));
        }
        nItem2.save();
        final ItemMeta itemMeta = itemStack2.getItemMeta();
        if (itemStack.getItemMeta() instanceof LeatherArmorMeta) {
            ((LeatherArmorMeta)itemMeta).setColor(((LeatherArmorMeta)itemStack.getItemMeta()).getColor());
        }
        itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_DESTROYS });
        itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_PLACED_ON });
        itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_POTION_EFFECTS });
        itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_UNBREAKABLE });
        rm.a(itemMeta);
        itemStack2.setItemMeta(itemMeta);
        return itemStack2;
    }
}
