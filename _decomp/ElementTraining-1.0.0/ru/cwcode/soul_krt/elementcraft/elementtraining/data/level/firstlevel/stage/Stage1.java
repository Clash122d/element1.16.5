// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.stage;

import lombok.Generated;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Stage;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.List;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.Placeholder;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.Message;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.event.AbilityBookOpenEvent;
import io.github.gonalez.znpcs.npc.NPCAction;
import org.bukkit.command.CommandSender;
import io.github.gonalez.znpcs.npc.NPCType;
import ru.cwcode.cwutils.numbers.Rand;
import io.github.gonalez.znpcs.ServersNPC;
import org.bukkit.Location;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LifeCycleStage;
import net.kyori.adventure.bossbar.BossBar;
import ru.cwcode.cwutils.dynamicBossBar.personal.DynamicBossBarBuilder;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.GameMode;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.FirstLevel;
import io.github.gonalez.znpcs.npc.NPC;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.MessageService;
import ru.cwcode.cwutils.dynamicBossBar.personal.DynamicBossBarManager;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;

public class Stage1 implements FirstLevelStage
{
    private static ElementTraining elementTraining;
    private static DynamicBossBarManager dynamicBossBarManager;
    private static MessageService messageService;
    private final LevelRunner levelRunner;
    private NPC npc;
    private boolean isChose;
    
    public Stage1(final LevelRunner levelRunner) {
        this.levelRunner = levelRunner;
        final Location teleportLocation = this.getLevel().getLocationTeleport(this.getArenaSession());
        Bukkit.getScheduler().runTask((Plugin)Stage1.elementTraining, this::spawnNPC);
        Bukkit.getScheduler().runTaskLater((Plugin)Stage1.elementTraining, () -> {
            this.getPlayer().teleport(teleportLocation);
            this.getPlayer().setGameMode(GameMode.SURVIVAL);
            this.getPlayer().setFlying(false);
            this.getPlayer().setHealth(this.getPlayer().getMaxHealth());
            this.getPlayer().setFoodLevel(20);
            this.getPlayer().removePotionEffect(PotionEffectType.BLINDNESS);
            final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(this.getPlayer());
            if (bendingPlayer != null) {
                bendingPlayer.clearAbilities();
            }
            Stage1.dynamicBossBarManager.send(this.getPlayer(), new DynamicBossBarBuilder().setUuid(this.getPlayer().getUniqueId()).setColor(() -> BossBar.Color.GREEN).setOverlay(() -> BossBar.Overlay.PROGRESS).setProgress(() -> {
                final int stageNumber = levelRunner.getStage().getStageNumber();
                switch (stageNumber) {
                    case 1: {
                        0.0f;
                        break;
                    }
                    case 2: {
                        0.33f;
                        break;
                    }
                    case 3: {
                        0.66f;
                        break;
                    }
                    default: {
                        1.0f;
                        break;
                    }
                }
                return;
            }).setTitle(() -> {
                final int stageNumber2 = levelRunner.getStage().getStageNumber();
                switch (stageNumber2) {
                    case 1: {
                        this.getLevel().getStage1Title().get();
                        break;
                    }
                    case 2: {
                        this.getLevel().getStage2Title().get();
                        break;
                    }
                    case 3: {
                        this.getLevel().getStage3Title().get();
                        break;
                    }
                    default: {
                        this.getLevel().getStage4Title().get();
                        break;
                    }
                }
                return;
            }).setShouldRemove(() -> this.getLevelRunner().getLifeCycleStage() == LifeCycleStage.REMOVED).build());
            this.isChose = (bendingPlayer != null && bendingPlayer.hasElements());
            if (this.isChose) {
                this.complete();
            }
        }, 10L);
    }
    
    private void spawnNPC() {
        final Location npcLocation = this.getLevel().getLocationNPC(this.getArenaSession());
        NPC.all().forEach(npc -> {
            final Location oldNPCLocation = npc.getLocation();
            if (npcLocation.getWorld() != oldNPCLocation.getWorld()) {
                return;
            }
            else {
                final double distance = npcLocation.distanceSquared(oldNPCLocation);
                if (distance > 25.0) {
                    return;
                }
                else {
                    final int id2 = npc.getNpcPojo().getId();
                    ServersNPC.deleteNPC(id2);
                    return;
                }
            }
        });
        int id;
        do {
            id = Rand.ofInt(Integer.MAX_VALUE);
        } while (NPC.find(id) != null);
        this.npc = ServersNPC.createNPC(id, NPCType.PLAYER, npcLocation, this.getLevel().getNpcName());
        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "znpcs skin %s %s".formatted(id, this.getLevel().getNpcSkin()));
        final NPCAction npcAction = new NPCAction("CONSOLE", "deluxemenu open choose_menu %s".formatted(this.getPlayer().getName()));
        this.npc.getNpcPojo().getClickActions().add(npcAction);
    }
    
    @Override
    public void onAbilityBookOpen(final AbilityBookOpenEvent event, final Player player) {
        event.setCancelled(true);
    }
    
    @Override
    public void onPlayerChangeElement(final PlayerChangeElementEvent event, final Player player, final Element element) {
        if (event.getResult() != PlayerChangeElementEvent.Result.CHOOSE) {
            return;
        }
        final String elementName = element.getName().toLowerCase();
        final Message translatedElementName = this.getLevel().getElementsTranslation().get(elementName);
        final Placeholders placeholders = Placeholder.add("element", (Component)((translatedElementName == null) ? Component.text(elementName) : translatedElementName.get()));
        final List<Component> messages = this.getLevel().getMessagesChoiceElement().get(placeholders);
        messages.forEach(message -> Stage1.messageService.send(player, message));
        this.isChose = true;
        this.complete();
    }
    
    @Override
    public int getStageNumber() {
        return 1;
    }
    
    @Override
    public Supplier<Optional<Stage<FirstLevel>>> getNextStage() {
        return (Supplier<Optional<Stage<FirstLevel>>>)(() -> Optional.of(new Stage2(this.getLevelRunner())));
    }
    
    @Override
    public boolean condition() {
        return this.isChose;
    }
    
    @Override
    public void remove() {
        if (this.npc != null) {
            ServersNPC.deleteNPC(this.npc.getNpcPojo().getId());
        }
        this.getPlayer().closeInventory();
    }
    
    @Generated
    @Override
    public LevelRunner getLevelRunner() {
        return this.levelRunner;
    }
}
