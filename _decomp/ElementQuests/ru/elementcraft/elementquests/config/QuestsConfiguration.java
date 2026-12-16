// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config;

import lombok.Generated;
import ru.elementcraft.elementquests.config.quests.NbtBringQuestConfig;
import ru.elementcraft.elementquests.config.quests.ScrollBringQuestConfig;
import ru.elementcraft.elementquests.config.quests.KillQuestConfig;
import org.bukkit.entity.EntityType;
import ru.elementcraft.elementquests.config.quests.QuestConfig;
import ru.elementcraft.elementquests.config.quests.SimpleBringQuestConfig;
import ru.elementcraft.elementquests.config.quests.BlockBreakQuestConfig;
import ru.elementcraft.elementquests.config.quests.SittingQuestConfig;
import me.lucko.helper.serialize.Position;
import ru.elementcraft.elementquests.config.quests.BringQuestConfig;
import org.bukkit.enchantments.Enchantment;
import ru.elementcraft.elementquests.config.quests.WaterSittingQuestConfig;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Set;
import org.bukkit.Material;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class QuestsConfiguration
{
    private Map<String, QuestConfiguration> npcs;
    private List<ComponentWrapper> progressText;
    private List<ComponentWrapper> progressCompletedText;
    private long infinityQuestCooldown;
    
    @Generated
    public QuestsConfiguration() {
        this.npcs = Map.of("guru-pathik", new QuestConfiguration(new ComponentWrapper((Component)Component.text("\u0413\u0443\u0440\u0443 \u041f\u0430\u0442\u0438\u043a", (TextColor)NamedTextColor.GOLD)), Map.of(1, new WaterSittingQuestConfig(30, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u041c\u0435\u0434\u0438\u0442\u0430\u0446\u0438\u044f", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 /sit \u043d\u0430 30 \u0441\u0435\u043a\u0443\u043d\u0434")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04411")), List.of("bc {PLAYER} reward1"), 1, 5.0), 2, new BringQuestConfig(3, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0427\u0430\u043a\u0440\u0430 \u043c\u044b\u0441\u043b\u0438", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0438\u0442\u0435 3 \u043a\u043d\u0438\u0433\u0438 \u043d\u0430 \u0431\u0435\u0441\u043a\u043e\u043d\u0435\u0447\u043d\u043e\u0441\u0442\u044c")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04412")), List.of("bc {PLAYER} reward2"), 1, new ItemConfiguration(Material.ENCHANTED_BOOK, 1, (ComponentWrapper)null, (List)List.of(), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of(Enchantment.ARROW_INFINITE, 1))), 3, new SittingQuestConfig(30, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0427\u0430\u043a\u0440\u0430 \u0437\u0432\u0443\u043a\u0430", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 /sit \u043d\u0430 30 \u0441\u0435\u043a\u0443\u043d\u0434")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04413")), List.of("bc {PLAYER} reward3"), 1, Position.of(0.0, 0.0, 0.0, "world"), 5.0), 4, new BlockBreakQuestConfig(10, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0427\u0430\u043a\u0440\u0430 \u0441\u0432\u0435\u0442\u0430", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u0421\u043b\u043e\u043c\u0430\u0439\u0442\u0435 \u0431\u043b\u043e\u043a \u0441\u0432\u0435\u0442\u043e\u043a\u0430\u043c\u043d\u044f 10 \u0440\u0430\u0437")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04414")), List.of("bc {PLAYER} reward4"), 1, Material.GLOWSTONE), 5, new SimpleBringQuestConfig(10, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0423\u0441\u0438\u043b\u0435\u043d\u0438\u0435 \u0447\u0430\u043a\u0440", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0442\u0438 10 \u043f\u043b\u0430\u0441\u0442\u0438\u043d\u043e\u043a")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04415")), List.of("bc {PLAYER} reward5"), 1, Set.of(new Material[] { Material.MUSIC_DISC_13, Material.MUSIC_DISC_STRAD, Material.MUSIC_DISC_CHIRP, Material.MUSIC_DISC_FAR, Material.MUSIC_DISC_MALL, Material.MUSIC_DISC_MELLOHI, Material.MUSIC_DISC_STAL, Material.MUSIC_DISC_WARD, Material.MUSIC_DISC_11, Material.MUSIC_DISC_BLOCKS, Material.MUSIC_DISC_CAT, Material.MUSIC_DISC_WAIT }))), new InfinityQuestConfiguration(new SimpleBringQuestConfig(10, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0423\u0441\u0438\u043b\u0435\u043d\u0438\u0435 \u0447\u0430\u043a\u0440", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0442\u0438 10 \u043f\u043b\u0430\u0441\u0442\u0438\u043d\u043e\u043a")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04410")), List.of("bc {PLAYER} reward0"), 1, Set.of(new Material[] { Material.MUSIC_DISC_13, Material.MUSIC_DISC_STRAD, Material.MUSIC_DISC_CHIRP, Material.MUSIC_DISC_FAR, Material.MUSIC_DISC_MALL, Material.MUSIC_DISC_MELLOHI, Material.MUSIC_DISC_STAL, Material.MUSIC_DISC_WARD, Material.MUSIC_DISC_11, Material.MUSIC_DISC_BLOCKS, Material.MUSIC_DISC_CAT, Material.MUSIC_DISC_WAIT })), new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0423\u0441\u0438\u043b\u0435\u043d\u0438\u0435 \u0447\u0430\u043a\u0440 {COOLDOWN}", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u0445\u043e\u0434\u0438\u0442\u0435 \u0437\u0430\u0432\u0442\u0440\u0430!"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()))), "piandao", new QuestConfiguration(new ComponentWrapper((Component)Component.text("\u041f\u044f\u043d\u044c\u0434\u0430\u043e", (TextColor)NamedTextColor.GOLD)), Map.of(1, new SimpleBringQuestConfig(10, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0434\u0435\u0430\u043b\u044c\u043d\u044b\u0439 \u043c\u0430\u0442\u0435\u0440\u0438\u0430\u043b", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0438 10 \u043e\u0431\u0441\u0438\u0434\u0438\u0430\u043d\u0430")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04411")), List.of("bc {PLAYER} reward1"), 1, Set.of(Material.OBSIDIAN)), 2, new SimpleBringQuestConfig(20, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0434\u0435\u0430\u043b\u044c\u043d\u0430\u044f \u0442\u0435\u043c\u043f\u0435\u0440\u0430\u0442\u0443\u0440\u0430", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0438\u0442\u0435 20 \u0441\u0442\u0435\u0440\u0436\u043d\u0435\u0439 \u0438\u0444\u0440\u0438\u0442\u0430")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04412")), List.of("bc {PLAYER} reward2"), 1, Set.of(Material.BLAZE_POWDER)), 3, new BringQuestConfig(9, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0434\u0435\u0430\u043b\u044c\u043d\u0430\u044f \u043d\u0430\u043a\u043e\u0432\u0430\u043b\u044c\u043d\u044f", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0438 9 \u043a\u043d\u0438\u0433 \u0441 \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u0435\u043c \u043f\u0440\u043e\u0447\u043d\u043e\u0441\u0442\u044c 3")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04413")), List.of("bc {PLAYER} reward3"), 1, new ItemConfiguration(Material.ENCHANTED_BOOK, 1, (ComponentWrapper)null, (List)List.of(), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of(Enchantment.DURABILITY, 3))), 4, new KillQuestConfig(50, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0434\u0435\u0430\u043b\u044c\u043d\u044b\u0439 \u043f\u043e\u043c\u043e\u0449\u043d\u0438\u043a", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u0423\u0431\u0435\u0439\u0442\u0435 50 \u0438\u0433\u0440\u043e\u043a\u043e\u0432")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04414")), List.of("bc {PLAYER} reward4"), 1, Set.of(EntityType.PLAYER), true), 5, new ScrollBringQuestConfig(3, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0434\u0435\u0430\u043b\u044c\u043d\u044b\u0439 \u0434\u0443\u044d\u043b\u044f\u043d\u0442", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0442\u0438 3 \u043c\u0430\u0433\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0441\u0432\u0438\u0442\u043a\u0430")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04415")), List.of("bc {PLAYER} reward5"), 1)), new InfinityQuestConfiguration(new ScrollBringQuestConfig(3, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0434\u0435\u0430\u043b\u044c\u043d\u044b\u0439 \u0434\u0443\u044d\u043b\u044f\u043d\u0442", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0442\u0438 3 \u043c\u0430\u0433\u0438\u0447\u0435\u0441\u043a\u0438\u0445 \u0441\u0432\u0438\u0442\u043a\u0430")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04410")), List.of("bc {PLAYER} reward0"), 1), new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0418\u0434\u0435\u0430\u043b\u044c\u043d\u044b\u0439 \u0434\u0443\u044d\u043b\u044f\u043d\u0442 {COOLDOWN}", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u0445\u043e\u0434\u0438\u0442\u0435 \u0437\u0430\u0432\u0442\u0440\u0430!"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()))), "june", new QuestConfiguration(new ComponentWrapper((Component)Component.text("\u0414\u0436\u0443\u043d", (TextColor)NamedTextColor.GOLD)), Map.of(1, new SimpleBringQuestConfig(10, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u041f\u0435\u0440\u0432\u044b\u0435 \u043f\u043e\u0434\u043e\u0437\u0440\u0435\u0432\u0430\u0435\u043c\u044b\u0435", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0438 10 \u0433\u043d\u0438\u043b\u043e\u0439 \u043f\u043b\u043e\u0442\u0438")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04411")), List.of("bc {PLAYER} reward1"), 1, Set.of(Material.ROTTEN_FLESH)), 2, new SimpleBringQuestConfig(20, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0421\u043c\u0435\u0440\u0442\u0435\u043b\u044c\u043d\u044b\u0439 \u044f\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0438\u0442\u0435 20 \u043f\u0430\u0443\u0447\u0438\u0445 \u0433\u043b\u0430\u0437")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04412")), List.of("bc {PLAYER} reward2"), 1, Set.of(Material.SPIDER_EYE)), 3, new SimpleBringQuestConfig(5, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043c\u0430\u043d\u043a\u0430", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0438 5 \u0431\u043b\u043e\u043a\u043e\u0432 \u0438\u0437\u0443\u043c\u0440\u0443\u0434\u0430")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04413")), List.of("bc {PLAYER} reward3"), 1, Set.of(Material.EMERALD_BLOCK)), 4, new NbtBringQuestConfig(9, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0421\u043b\u0435\u0434", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0438 9 \u043f\u0430\u0440 \u0441\u0430\u043f\u043e\u0433 \u0438\u0437 /kits")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04414")), List.of("bc {PLAYER} reward4"), 1, "Tags:iNeedBootsKit"), 5, new SimpleBringQuestConfig(5, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0421\u043b\u0435\u043f\u043e\u0435 \u043f\u0440\u0430\u0432\u043e\u0441\u0443\u0434\u0438\u0435", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0442\u0438 5 \u044f\u0434\u043e\u0432\u0438\u0442\u044b\u0445 \u043a\u0430\u0440\u0442\u043e\u0444\u0435\u043b\u0438\u043d")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04415")), List.of("bc {PLAYER} reward5"), 1, Set.of(Material.POISONOUS_POTATO))), new InfinityQuestConfiguration(new SimpleBringQuestConfig(5, new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0421\u043b\u0435\u043f\u043e\u0435 \u043f\u0440\u0430\u0432\u043e\u0441\u0443\u0434\u0438\u0435", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u0447\u0430:")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u043d\u0435\u0441\u0442\u0438 5 \u044f\u0434\u043e\u0432\u0438\u0442\u044b\u0445 \u043a\u0430\u0440\u0442\u043e\u0444\u0435\u043b\u0438\u043d")), new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041d\u0430\u0433\u0440\u0430\u0434\u0430:")), new ComponentWrapper((Component)Component.text("\u0422\u0435\u043a\u0441\u0442 \u0432 \u0447\u0430\u0442\u0435"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()), new ComponentWrapper((Component)Component.text("\u0420\u0430\u0437\u0433\u043e\u0432\u043e\u0440 \u043e\u0442 \u043d\u043f\u04410")), List.of("bc {PLAYER} reward0"), 1, Set.of(Material.POISONOUS_POTATO)), new ItemConfiguration(Material.DIAMOND, 1, new ComponentWrapper((Component)Component.text("\u0421\u043b\u0435\u043f\u043e\u0435 \u043f\u0440\u0430\u0432\u043e\u0441\u0443\u0434\u0438\u0435 {COOLDOWN}", (TextColor)NamedTextColor.GOLD)), (List)List.of(new ComponentWrapper((Component)Component.text("\u041f\u0440\u0438\u0445\u043e\u0434\u0438\u0442\u0435 \u0437\u0430\u0432\u0442\u0440\u0430!"))), (Set)Set.of(), (Map)Map.of(), (String)null, (Short)null, (Map)Map.of()))));
        this.progressText = List.of(new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041f\u0440\u043e\u0433\u0440\u0435\u0441\u0441 {CURRENT}/{MAX}", (TextColor)NamedTextColor.GOLD)));
        this.progressCompletedText = List.of(new ComponentWrapper((Component)Component.text(" ")), new ComponentWrapper((Component)Component.text("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0437\u0430\u0431\u0440\u0430\u0442\u044c \u043d\u0430\u0433\u0440\u0430\u0434\u0443", (TextColor)NamedTextColor.GREEN)));
        this.infinityQuestCooldown = 86400000L;
    }
    
    @Generated
    public Map<String, QuestConfiguration> getNpcs() {
        return this.npcs;
    }
    
    @Generated
    public List<ComponentWrapper> getProgressText() {
        return this.progressText;
    }
    
    @Generated
    public List<ComponentWrapper> getProgressCompletedText() {
        return this.progressCompletedText;
    }
    
    @Generated
    public long getInfinityQuestCooldown() {
        return this.infinityQuestCooldown;
    }
    
    @Generated
    public void setNpcs(final Map<String, QuestConfiguration> npcs) {
        this.npcs = npcs;
    }
    
    @Generated
    public void setProgressText(final List<ComponentWrapper> progressText) {
        this.progressText = progressText;
    }
    
    @Generated
    public void setProgressCompletedText(final List<ComponentWrapper> progressCompletedText) {
        this.progressCompletedText = progressCompletedText;
    }
    
    @Generated
    public void setInfinityQuestCooldown(final long infinityQuestCooldown) {
        this.infinityQuestCooldown = infinityQuestCooldown;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof QuestsConfiguration)) {
            return false;
        }
        final QuestsConfiguration other = (QuestsConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getInfinityQuestCooldown() != other.getInfinityQuestCooldown()) {
            return false;
        }
        final Object this$npcs = this.getNpcs();
        final Object other$npcs = other.getNpcs();
        Label_0079: {
            if (this$npcs == null) {
                if (other$npcs == null) {
                    break Label_0079;
                }
            }
            else if (this$npcs.equals(other$npcs)) {
                break Label_0079;
            }
            return false;
        }
        final Object this$progressText = this.getProgressText();
        final Object other$progressText = other.getProgressText();
        Label_0116: {
            if (this$progressText == null) {
                if (other$progressText == null) {
                    break Label_0116;
                }
            }
            else if (this$progressText.equals(other$progressText)) {
                break Label_0116;
            }
            return false;
        }
        final Object this$progressCompletedText = this.getProgressCompletedText();
        final Object other$progressCompletedText = other.getProgressCompletedText();
        if (this$progressCompletedText == null) {
            if (other$progressCompletedText == null) {
                return true;
            }
        }
        else if (this$progressCompletedText.equals(other$progressCompletedText)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof QuestsConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $infinityQuestCooldown = this.getInfinityQuestCooldown();
        result = result * 59 + (int)($infinityQuestCooldown >>> 32 ^ $infinityQuestCooldown);
        final Object $npcs = this.getNpcs();
        result = result * 59 + (($npcs == null) ? 43 : $npcs.hashCode());
        final Object $progressText = this.getProgressText();
        result = result * 59 + (($progressText == null) ? 43 : $progressText.hashCode());
        final Object $progressCompletedText = this.getProgressCompletedText();
        result = result * 59 + (($progressCompletedText == null) ? 43 : $progressCompletedText.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "QuestsConfiguration(npcs=" + String.valueOf(this.getNpcs()) + ", progressText=" + String.valueOf(this.getProgressText()) + ", progressCompletedText=" + String.valueOf(this.getProgressCompletedText()) + ", infinityQuestCooldown=" + this.getInfinityQuestCooldown();
    }
}
