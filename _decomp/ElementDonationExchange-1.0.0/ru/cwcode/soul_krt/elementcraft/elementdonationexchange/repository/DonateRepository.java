// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository;

import java.util.List;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.GroupDonate;
import ru.cwcode.tkach.config.repository.RepositoryEntry;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.repository.RepositoryOptions;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Donate;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
@RepositoryOptions(name = "config/donates")
public class DonateRepository extends YmlRepository<String, Donate>
{
    private DonateRepository() {
        this.put((RepositoryEntry)new Donate("example-item", new Message("\u0414\u043e\u043d\u0430\u0442-\u041f\u0440\u0438\u043c\u0435\u04401"), 100, 86400000L, "category\u0410", (Ingredient)Ingredient.builder().type(Material.DIAMOND).name("<gold>\u0414\u043e\u043d\u0430\u0442-\u043f\u0440\u0438\u043c\u0435\u04401").description("\u041c\u0438\u043d\u0438\u043c\u0430\u043b\u044c\u043d\u0430\u044f \u0441\u0442\u043e\u0438\u043c\u043e\u0441\u0442\u044c: <money-cost>").customModelData(0).build(), (Ingredient)Ingredient.builder().type(Material.DIAMOND).name("<gold>\u0414\u043e\u043d\u0430\u0442-\u043f\u0440\u0438\u043c\u0435\u04401").description(new String[] { "\u0417\u0430\u043a\u0430\u0437 \u0438\u0433\u0440\u043e\u043a\u0430 <customer>", "\u0426\u0435\u043d\u0430: <coins-cost>", "\u041c\u043e\u043d\u0435\u0442 \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u0435: <money-offered>", "", "\u041a\u0443\u0440\u0441: 1 \u043a <profit>$", "\u041e\u0441\u0442\u0430\u043b\u043e\u0441\u044c: <lifetime>" }).customModelData(0).build(), (Ingredient)Ingredient.builder().type(Material.DIAMOND).name("<gold>\u0414\u043e\u043d\u0430\u0442-\u043f\u0440\u0438\u043c\u0435\u04401").description(new String[] { "\u041c\u0438\u043d\u0438\u043c\u0430\u043b\u044c\u043d\u0430\u044f \u0441\u0442\u043e\u0438\u043c\u043e\u0441\u0442\u044c: <money-cost>", "\u0412\u044b \u043f\u0440\u0435\u0434\u043b\u043e\u0436\u0438\u043b\u0438: <money-offered>", "", "\u041a\u0443\u0440\u0441: 1 \u043a <profit>$", "\u041e\u0441\u0442\u0430\u043b\u043e\u0441\u044c: <lifetime>", "", "[\u041b\u041a\u041c] \u0438\u0437\u043c\u0435\u043d\u0438\u0442\u044c \u0446\u0435\u043d\u0443", "[\u041f\u041a\u041c] \u0443\u0431\u0440\u0430\u0442\u044c \u0437\u0430\u043a\u0430\u0437" }).customModelData(0).build(), true, new Message("give example for <recipient>")));
        this.put((RepositoryEntry)new GroupDonate("example-head", new Message("\u0414\u043e\u043d\u0430\u0442-\u041f\u0440\u0438\u043c\u0435\u04402"), "example", 1, 100, 86400000L, "category\u0411", (Ingredient)Ingredient.head().name("<gold>\u0414\u043e\u043d\u0430\u0442-\u043f\u0440\u0438\u043c\u0435\u04402").description(new String[] { "<selected>>>> \u0412\u0440\u0435\u043c\u044f: <time>, <group-min-price>", "", "[\u041b\u041a\u041c] - \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u0437\u0430\u043a\u0430\u0437", "[\u041f\u041a\u041c] - \u0438\u0437\u043c\u0435\u043d\u0438\u0442\u044c \u0434\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c" }).texture("head texture").build(), (Ingredient)Ingredient.head().name("<gold>\u0414\u043e\u043d\u0430\u0442-\u043f\u0440\u0438\u043c\u0435\u04402").description(new String[] { "\u0417\u0430\u043a\u0430\u0437 \u0438\u0433\u0440\u043e\u043a\u0430 <customer>", "\u0426\u0435\u043d\u0430: <coins-cost>", "\u041c\u043e\u043d\u0435\u0442 \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u0435: <money-offered>", "", "\u041a\u0443\u0440\u0441: 1 \u043a <profit>$", "\u041e\u0441\u0442\u0430\u043b\u043e\u0441\u044c: <lifetime>" }).texture("head texture").build(), (Ingredient)Ingredient.head().name("<gold>\u0414\u043e\u043d\u0430\u0442-\u043f\u0440\u0438\u043c\u0435\u04402").description(new String[] { "\u041c\u0438\u043d\u0438\u043c\u0430\u043b\u044c\u043d\u0430\u044f \u0441\u0442\u043e\u0438\u043c\u043e\u0441\u0442\u044c: <money-cost>", "\u0412\u044b \u043f\u0440\u0435\u0434\u043b\u043e\u0436\u0438\u043b\u0438: <money-offered>", "", "\u041a\u0443\u0440\u0441: 1 \u043a <profit>$", "\u041e\u0441\u0442\u0430\u043b\u043e\u0441\u044c: <lifetime>", "", "[\u041b\u041a\u041c] \u0438\u0437\u043c\u0435\u043d\u0438\u0442\u044c \u0446\u0435\u043d\u0443", "[\u041f\u041a\u041c] \u0443\u0431\u0440\u0430\u0442\u044c \u0437\u0430\u043a\u0430\u0437" }).texture("head texture").build(), false, new Message("lp user <recipient> parent set <group>"), new Message("lp user <recipient> parent addtemp <group> <time>d replace")));
    }
    
    public List<Donate> getDonates(final String category) {
        return this.copy().stream().filter(donate -> donate.getMenuCategory().equals(category)).toList();
    }
    
    public <T extends Donate> List<T> getDonates(final Class<T> type) {
        return this.copy().stream().filter(donate -> donate.getClass().equals(type)).toList();
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
}
