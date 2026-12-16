// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.test;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ItemIngredient;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ArtIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.ArtExtendedView;

public class TestExtendedView extends ArtExtendedView<Ingredient, ArtIngredient>
{
    public TestExtendedView() {
        InventoryShape.builder().chest(54).shape("#########", "#########", "#########", "#########", "#########", "#########", "#########", "#########", "#########", "#######<>").ingredient('<', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <prevPage> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<maxPage>").build()).ingredient('>', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <nextPage> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<maxPage>").build()).build(this);
        final AtomicInteger i = new AtomicInteger(0);
        this.setDynamic(Arrays.stream(Material.values()).filter(Material::isFuel).map(x -> new ItemIngredient(ItemBuilderFactory.of(x).name((Component)Component.text(i.getAndIncrement())).build())).collect((Collector<? super Object, ?, List<T>>)Collectors.toList()));
    }
}
