// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.refreshmenu.configurationUI.valueSupplier.ValueSupplier;
import java.lang.reflect.Field;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class ConfigurableIngredient implements Ingredient
{
    private final Object object;
    Field field;
    private ValueSupplier valueRequire;
    private final UIConfigurable configurable;
    
    public ConfigurableIngredient(final Object object, final Field field, final UIConfigurable configurable) {
        this.object = object;
        this.field = field;
        this.valueRequire = ValueSupplier.match(field.getType());
        this.configurable = configurable;
    }
    
    @Override
    public ItemStack getItem(final Placeholders placeholders) {
        final List<String> description = this.getDescription();
        return Ingredient.builder().name(this.configurable.name().isEmpty() ? this.field.getName() : this.configurable.name()).type(this.configurable.material()).description(description).build().getItem(placeholders);
    }
    
    @NotNull
    private List<String> getDescription() {
        List<String> description = new ArrayList<String>();
        if (!this.configurable.description().isEmpty()) {
            description = new ArrayList<String>(List.of(this.configurable.description().split("\\n")));
            description.add("");
        }
        description.add("<gray>\u0421\u0435\u0439\u0447\u0430\u0441 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435: <white>" + this.valueRequire.getValueFancy(this.object, this.field));
        description.add("<gray>\u041b\u041a\u041c \u0447\u0442\u043e\u0431\u044b \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c \u043d\u043e\u0432\u043e\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435");
        return description;
    }
    
    public void requireValue(final Object object, final Player player, final View view) {
        this.valueRequire.supplyValue(this.field, object, player, view);
    }
}
