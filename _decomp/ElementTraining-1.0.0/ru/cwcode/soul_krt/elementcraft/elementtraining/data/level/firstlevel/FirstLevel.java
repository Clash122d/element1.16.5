// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel;

import lombok.Generated;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.stage.Stage1;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Stage;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import org.bukkit.Location;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import java.util.HashMap;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent.LocationWrapper;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Set;
import java.util.Map;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;

public class FirstLevel extends Level
{
    @JsonProperty("available-elements")
    private Map<String, Set<String>> availableElements;
    @JsonProperty("stage1-title")
    private Message stage1Title;
    @JsonProperty("npc-name")
    private String npcName;
    @JsonProperty("npc-skin")
    private String npcSkin;
    @JsonProperty("location-npc")
    private LocationWrapper locationNPC;
    @JsonProperty("elements-translation")
    private final Map<String, Message> elementsTranslation;
    @JsonProperty("messages-choice-element")
    private final MessageArr messagesChoiceElement;
    @JsonProperty("stage2-title")
    private Message stage2Title;
    @JsonProperty("stage3-title")
    private Message stage3Title;
    @JsonProperty("arrow-hud-slot-selected-ability")
    private Message arrowHudSlotSelectedAbility;
    @JsonProperty("stage4-title")
    private Message stage4Title;
    
    public FirstLevel() {
        super(1);
        this.availableElements = new HashMap<String, Set<String>>() {
            {
                this.put("water", Set.of("SnowballStrike"));
                this.put("earth", Set.of("EarthKick"));
                this.put("fire", Set.of("FireBall"));
                this.put("air", Set.of("AirBlade"));
            }
        };
        this.stage1Title = new Message("%img_train8%");
        this.npcName = "\u0410\u0432\u0430\u0442\u0430\u0440 \u0410\u0430\u043d\u0433";
        this.npcSkin = "https://s.namemc.com/i/3f685349f5fb6da1.png";
        this.elementsTranslation = new HashMap<String, Message>() {
            {
                this.put("water", new Message("<blue>\u0421\u0442\u0438\u0445\u0438\u044e \u0412\u043e\u0434\u044b"));
                this.put("earth", new Message("<green>\u0421\u0442\u0438\u0445\u0438\u044e \u0417\u0435\u043c\u043b\u0438"));
                this.put("fire", new Message("<red>\u0421\u0442\u0438\u0445\u0438\u044e \u041e\u0433\u043d\u044f"));
                this.put("air", new Message("<gray>\u0421\u0442\u0438\u0445\u0438\u044e \u0412\u043e\u0437\u0434\u0443\u0445\u0430"));
            }
        };
        this.messagesChoiceElement = new MessageArr(new String[] { "", " <gray>\u2554", " <gray>\u2551              <white>\u0422\u044b \u0432\u044b\u0431\u0440\u0430\u043b <element>", " <gray>\u2551 <white>\u041e\u0442\u043a\u0440\u044b\u0432\u0430\u0439 <aqua>\u041a\u043d\u0438\u0433\u0443 \u0421\u0442\u0438\u0445\u0438\u0439 <white>\u0432 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u0435 \u0438 \u043f\u0440\u0438\u0432\u044f\u0437\u044b\u0432\u0430\u0439", " <gray>\u2551 <white>                    \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438!", " <gray>\u255a", "" });
        this.stage2Title = new Message("%img_train7%");
        this.stage3Title = new Message("%img_train11%");
        this.arrowHudSlotSelectedAbility = new Message("%offset_-42%%img_train5%%offset_-27%");
        this.stage4Title = new Message("%img_train13%");
    }
    
    public FirstLevel(final FirstLevel level) {
        super(level);
        this.availableElements = new HashMap<String, Set<String>>() {
            {
                this.put("water", Set.of("SnowballStrike"));
                this.put("earth", Set.of("EarthKick"));
                this.put("fire", Set.of("FireBall"));
                this.put("air", Set.of("AirBlade"));
            }
        };
        this.stage1Title = new Message("%img_train8%");
        this.npcName = "\u0410\u0432\u0430\u0442\u0430\u0440 \u0410\u0430\u043d\u0433";
        this.npcSkin = "https://s.namemc.com/i/3f685349f5fb6da1.png";
        this.elementsTranslation = new HashMap<String, Message>() {
            {
                this.put("water", new Message("<blue>\u0421\u0442\u0438\u0445\u0438\u044e \u0412\u043e\u0434\u044b"));
                this.put("earth", new Message("<green>\u0421\u0442\u0438\u0445\u0438\u044e \u0417\u0435\u043c\u043b\u0438"));
                this.put("fire", new Message("<red>\u0421\u0442\u0438\u0445\u0438\u044e \u041e\u0433\u043d\u044f"));
                this.put("air", new Message("<gray>\u0421\u0442\u0438\u0445\u0438\u044e \u0412\u043e\u0437\u0434\u0443\u0445\u0430"));
            }
        };
        this.messagesChoiceElement = new MessageArr(new String[] { "", " <gray>\u2554", " <gray>\u2551              <white>\u0422\u044b \u0432\u044b\u0431\u0440\u0430\u043b <element>", " <gray>\u2551 <white>\u041e\u0442\u043a\u0440\u044b\u0432\u0430\u0439 <aqua>\u041a\u043d\u0438\u0433\u0443 \u0421\u0442\u0438\u0445\u0438\u0439 <white>\u0432 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u0435 \u0438 \u043f\u0440\u0438\u0432\u044f\u0437\u044b\u0432\u0430\u0439", " <gray>\u2551 <white>                    \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438!", " <gray>\u255a", "" });
        this.stage2Title = new Message("%img_train7%");
        this.stage3Title = new Message("%img_train11%");
        this.arrowHudSlotSelectedAbility = new Message("%offset_-42%%img_train5%%offset_-27%");
        this.stage4Title = new Message("%img_train13%");
    }
    
    public Location getLocationNPC(final ArenaSession arenaSession) {
        if (this.getLocationNPC() == null) {
            return null;
        }
        return this.getLocationNPC().toModifiedLocation(arenaSession);
    }
    
    public void setLocationNPC(final ArenaSession arenaSession, final Location location) {
        this.setLocationNPC(new LocationWrapper(arenaSession.unmodifyLocation(location)));
    }
    
    @Override
    public Stage<FirstLevel> createFirstStage(final LevelRunner levelRunner) {
        return new Stage1(levelRunner);
    }
    
    @Override
    public int getNextLevelNumber() {
        return -1;
    }
    
    @Override
    public void giveReward(final Player player) {
        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "kit give start %s".formatted(player.getName()));
    }
    
    @Generated
    public Map<String, Set<String>> getAvailableElements() {
        return this.availableElements;
    }
    
    @Generated
    public Message getStage1Title() {
        return this.stage1Title;
    }
    
    @Generated
    public String getNpcName() {
        return this.npcName;
    }
    
    @Generated
    public String getNpcSkin() {
        return this.npcSkin;
    }
    
    @Generated
    public Map<String, Message> getElementsTranslation() {
        return this.elementsTranslation;
    }
    
    @Generated
    public MessageArr getMessagesChoiceElement() {
        return this.messagesChoiceElement;
    }
    
    @Generated
    public Message getStage2Title() {
        return this.stage2Title;
    }
    
    @Generated
    public Message getStage3Title() {
        return this.stage3Title;
    }
    
    @Generated
    public Message getArrowHudSlotSelectedAbility() {
        return this.arrowHudSlotSelectedAbility;
    }
    
    @Generated
    public Message getStage4Title() {
        return this.stage4Title;
    }
    
    @Generated
    public void setAvailableElements(final Map<String, Set<String>> availableElements) {
        this.availableElements = availableElements;
    }
    
    @Generated
    public void setStage1Title(final Message stage1Title) {
        this.stage1Title = stage1Title;
    }
    
    @Generated
    public void setNpcName(final String npcName) {
        this.npcName = npcName;
    }
    
    @Generated
    public void setNpcSkin(final String npcSkin) {
        this.npcSkin = npcSkin;
    }
    
    @Generated
    public void setStage2Title(final Message stage2Title) {
        this.stage2Title = stage2Title;
    }
    
    @Generated
    public void setStage3Title(final Message stage3Title) {
        this.stage3Title = stage3Title;
    }
    
    @Generated
    public void setArrowHudSlotSelectedAbility(final Message arrowHudSlotSelectedAbility) {
        this.arrowHudSlotSelectedAbility = arrowHudSlotSelectedAbility;
    }
    
    @Generated
    public void setStage4Title(final Message stage4Title) {
        this.stage4Title = stage4Title;
    }
    
    @Generated
    private LocationWrapper getLocationNPC() {
        return this.locationNPC;
    }
    
    @Generated
    private void setLocationNPC(final LocationWrapper locationNPC) {
        this.locationNPC = locationNPC;
    }
}
