// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.menu.view;

import lombok.Generated;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingLevelCloseEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingLevelNextEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelArenaService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.menu.MenuConfig;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ArtIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.ArtExtendedView;

public class CompleteLevelView extends ArtExtendedView<ArtIngredient, ArtIngredient>
{
    private static MenuConfig menuConfig;
    private static LevelArenaService arenaService;
    private final LevelRunner nextLevelRunner;
    
    public CompleteLevelView(final LevelRunner nextLevelRunner) {
        this.nextLevelRunner = nextLevelRunner;
        this.canCloseHimself = false;
        this.setShape(CompleteLevelView.menuConfig.getMenuShape());
        this.setArts(new ArtIngredient[] { (ArtIngredient)CompleteLevelView.menuConfig.getNextLevelButtonIngredient(), (ArtIngredient)CompleteLevelView.menuConfig.getCloseButtonIngredient() });
        this.bindArt((ArtIngredient)CompleteLevelView.menuConfig.getNextLevelButtonIngredient(), ClickType.LEFT, (Consumer)this::onNext);
        this.bindArt((ArtIngredient)CompleteLevelView.menuConfig.getCloseButtonIngredient(), ClickType.LEFT, (Consumer)this::onClose);
    }
    
    private void onNext(final InventoryClickEvent event) {
        this.player.closeInventory();
        final TrainingLevelNextEvent nextEvent = new TrainingLevelNextEvent(this.getPlayer(), this.nextLevelRunner);
        nextEvent.callEvent();
        this.nextLevelRunner.register();
    }
    
    private void onClose(final InventoryClickEvent event) {
        this.player.closeInventory();
        CompleteLevelView.arenaService.teleportFromTraining(this.player);
        final TrainingLevelCloseEvent closeEvent = new TrainingLevelCloseEvent(this.getPlayer());
        closeEvent.callEvent();
    }
    
    @Generated
    public LevelRunner getNextLevelRunner() {
        return this.nextLevelRunner;
    }
}
