// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository;

import ru.cwcode.tkach.config.repository.RepositoryEntry;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.repository.RepositoryOptions;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.CategoryMenuIngredient;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
@RepositoryOptions(name = "config/menu/category")
public class CategoryMenuRepository extends YmlRepository<String, CategoryMenuIngredient>
{
    private CategoryMenuRepository() {
        final CategoryMenuIngredient category1 = new CategoryMenuIngredient("category\u0410", new Message("\u041a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044f\u0410"), '\u0410', (Ingredient)Ingredient.builder().type(Material.CHEST).name((Component)Component.text("\u041a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044f\u0410")).description("").customModelData(0).build(), CategoryMenuIngredient.getDefaultShape());
        this.put((Object)category1.getCategory(), (RepositoryEntry)category1);
        final CategoryMenuIngredient category2 = new CategoryMenuIngredient("category\u0411", new Message("\u041a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044f\u0411"), '\u0411', (Ingredient)Ingredient.head().name((Component)Component.text("\u041a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044f\u0411")).description("").texture("Head Texture").build(), CategoryMenuIngredient.getDefaultShape());
        this.put((Object)category2.getCategory(), (RepositoryEntry)category2);
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
}
