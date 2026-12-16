// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.stage;

import lombok.Generated;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Stage;
import java.util.Optional;
import java.util.function.Supplier;
import com.projectkorra.projectkorra.event.BindChangeEvent;
import java.util.Collection;
import java.util.Set;
import com.projectkorra.projectkorra.menu.view.AbilitiesViewSettings;
import com.projectkorra.projectkorra.event.AbilitiesMenuOpenEvent;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.event.ElementsMenuOpenEvent;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.menu.view.ViewMode;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.FirstLevel;
import java.util.function.Function;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.menu.view.ElementsViewSettings;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;

public class Stage2 implements FirstLevelStage
{
    private static ElementTraining elementTraining;
    private final LevelRunner levelRunner;
    private final ElementsViewSettings settings;
    private boolean isBound;
    
    public Stage2(final LevelRunner levelRunner) {
        this.isBound = false;
        this.levelRunner = levelRunner;
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(this.getPlayer());
        final String[] elements = (String[])bPlayer.getElements().stream().map(Element::getName).map(String::toLowerCase).filter(element -> this.getLevel().getAvailableElements().containsKey(element)).toArray(String[]::new);
        this.settings = new ElementsViewSettings(ViewMode.VIEW, elements);
        this.getPlayer().playSound(this.getPlayer().getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
    }
    
    @Override
    public void onElementsMenuOpen(final ElementsMenuOpenEvent event, final Player player, final ElementsViewSettings settings) {
        event.setSettings(this.settings);
    }
    
    @Override
    public void onAbilitiesMenuOpen(final AbilitiesMenuOpenEvent event, final Player player, final String element, final AbilitiesViewSettings settings) {
        final Set<String> abilities = this.getLevel().getAvailableElements().getOrDefault(element, Set.of());
        final AbilitiesViewSettings abilitiesViewSettings = new AbilitiesViewSettings(ViewMode.VIEW, (Collection)abilities);
        event.setSettings(abilitiesViewSettings);
        event.setViewHudArrow(true);
    }
    
    @Override
    public void onBindChange(final BindChangeEvent event, final Player player, final String ability) {
        if (ability == null) {
            return;
        }
        this.isBound = true;
        this.complete();
    }
    
    @Override
    public int getStageNumber() {
        return 2;
    }
    
    @Override
    public Supplier<Optional<Stage<FirstLevel>>> getNextStage() {
        return (Supplier<Optional<Stage<FirstLevel>>>)(() -> Optional.of(new Stage3(this.getLevelRunner())));
    }
    
    @Override
    public boolean condition() {
        return this.isBound;
    }
    
    @Override
    public void remove() {
        Bukkit.getScheduler().runTask((Plugin)Stage2.elementTraining, () -> this.getPlayer().closeInventory());
    }
    
    @Generated
    @Override
    public LevelRunner getLevelRunner() {
        return this.levelRunner;
    }
}
