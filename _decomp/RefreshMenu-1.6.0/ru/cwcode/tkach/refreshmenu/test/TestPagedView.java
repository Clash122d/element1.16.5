// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.test;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ItemIngredient;
import java.util.Arrays;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class TestPagedView extends PagedView<Ingredient>
{
    public TestPagedView() {
        InventoryShape.builder().chest(27).shape("#########", "#########", "X######<>").ingredient('<', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <prevPage> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<maxPage>").build()).ingredient('>', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <nextPage> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<maxPage>").build()).ingredient('X', Ingredient.builder().type(Material.ARROW).name("\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c").build()).build(this);
        this.setDynamic(Arrays.stream(Material.values()).filter(Material::isFuel).map(x -> {
            new ItemIngredient(new ItemStack(x));
            return;
        }).collect((Collector<? super Object, ?, List<Ingredient>>)Collectors.toList()));
    }
}
