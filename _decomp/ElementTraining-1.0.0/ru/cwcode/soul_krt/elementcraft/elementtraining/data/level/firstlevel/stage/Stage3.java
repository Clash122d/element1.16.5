// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.stage;

import lombok.Generated;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Stage;
import java.util.Optional;
import java.util.function.Supplier;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.FirstLevel;
import java.util.Set;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.event.HudSlotBuildEvent;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.event.AbilityBookOpenEvent;
import org.bukkit.Sound;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;

public class Stage3 implements FirstLevelStage
{
    private final LevelRunner levelRunner;
    private boolean isUsed;
    
    public Stage3(final LevelRunner levelRunner) {
        this.isUsed = false;
        this.levelRunner = levelRunner;
        this.getPlayer().playSound(this.getPlayer().getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
    }
    
    @Override
    public void onAbilityBookOpen(final AbilityBookOpenEvent event, final Player player) {
        event.setCancelled(true);
    }
    
    @Override
    public void onAbilityStart(final AbilityStartEvent event, final Player player, final BendingPlayer bendingPlayer, final Ability ability) {
        if (event.isPassive()) {
            return;
        }
        this.isUsed = true;
        this.complete();
    }
    
    @Override
    public void onHudSlotBuild(final HudSlotBuildEvent event, final Player player, final CoreAbility ability, final int slot, final boolean isActive, final StringBuilder slotBuilder) {
        if (ability == null) {
            return;
        }
        final String element = ability.getElement().getName().toLowerCase();
        final String abilityName = ability.getName();
        final Set<String> abilities = this.getLevel().getAvailableElements().getOrDefault(element, Set.of());
        if (!abilities.contains(abilityName)) {
            return;
        }
        slotBuilder.append(this.getLevel().getArrowHudSlotSelectedAbility().getLegacySection());
    }
    
    @Override
    public int getStageNumber() {
        return 3;
    }
    
    @Override
    public Supplier<Optional<Stage<FirstLevel>>> getNextStage() {
        return (Supplier<Optional<Stage<FirstLevel>>>)(() -> Optional.of(new Stage4(this.getLevelRunner())));
    }
    
    @Override
    public boolean condition() {
        return this.isUsed;
    }
    
    @Override
    public void remove() {
    }
    
    @Generated
    @Override
    public LevelRunner getLevelRunner() {
        return this.levelRunner;
    }
}
