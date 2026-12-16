// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.text;

import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.api.ai.speech.SpeechContext;
import org.bukkit.OfflinePlayer;
import net.citizensnpcs.api.util.Placeholders;
import net.citizensnpcs.trait.HologramTrait;
import org.bukkit.GameMode;
import java.util.Collection;
import org.bukkit.event.EventHandler;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import net.citizensnpcs.api.exception.NPCLoadException;
import java.util.Iterator;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.util.Paginator;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.conversations.Conversation;
import org.bukkit.conversations.Conversable;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.ConversationFactory;
import net.citizensnpcs.editor.Editor;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.CitizensAPI;
import java.util.ArrayList;
import net.citizensnpcs.Settings;
import com.google.common.collect.Maps;
import java.util.Random;
import java.util.List;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import java.util.Map;
import net.citizensnpcs.api.trait.TraitName;
import org.bukkit.event.Listener;
import net.citizensnpcs.api.trait.Trait;

@TraitName("text")
public class Text extends Trait implements Runnable, Listener
{
    private final Map<UUID, Long> cooldowns;
    private int currentIndex;
    private int delay;
    private String itemInHandPattern;
    private final Plugin plugin;
    private boolean randomTalker;
    private double range;
    private boolean realisticLooker;
    private boolean speechBubbles;
    private boolean talkClose;
    private final List<String> text;
    private static Random RANDOM;
    
    public Text() {
        super("text");
        this.cooldowns = Maps.newHashMap();
        this.delay = -1;
        this.itemInHandPattern = "default";
        this.randomTalker = Settings.Setting.DEFAULT_RANDOM_TALKER.asBoolean();
        this.range = Settings.Setting.DEFAULT_TALK_CLOSE_RANGE.asDouble();
        this.realisticLooker = Settings.Setting.DEFAULT_REALISTIC_LOOKING.asBoolean();
        this.talkClose = Settings.Setting.DEFAULT_TALK_CLOSE.asBoolean();
        this.text = new ArrayList<String>();
        this.plugin = CitizensAPI.getPlugin();
    }
    
    public void add(final String string) {
        this.text.add(string);
    }
    
    public void edit(final int index, final String newText) {
        this.text.set(index, newText);
    }
    
    public Editor getEditor(final Player player) {
        final Conversation conversation = new ConversationFactory(this.plugin).withLocalEcho(false).withEscapeSequence("/npc text").withEscapeSequence("exit").withModality(false).withFirstPrompt((Prompt)new TextBasePrompt(this)).buildConversation((Conversable)player);
        return new Editor() {
            @Override
            public void begin() {
                Messaging.sendTr((CommandSender)player, "citizens.editors.text.begin", new Object[0]);
                conversation.begin();
            }
            
            @Override
            public void end() {
                Messaging.sendTr((CommandSender)player, "citizens.editors.text.end", new Object[0]);
                conversation.abandon();
            }
        };
    }
    
    String getPageText(final int page) {
        final Paginator paginator = new Paginator().header("Current Texts");
        for (int i = 0; i < this.text.size(); ++i) {
            paginator.addLine("<green>" + i + " <gray>- <yellow>" + this.text.get(i));
        }
        return paginator.getPageText(page);
    }
    
    public List<String> getTexts() {
        return this.text;
    }
    
    public boolean hasIndex(final int index) {
        return index >= 0 && this.text.size() > index;
    }
    
    boolean hasPage(final int page) {
        return new Paginator(this.text.size()).hasPage(page);
    }
    
    public boolean isRandomTalker() {
        return this.randomTalker;
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        this.text.clear();
        for (final DataKey sub : key.getRelative("text").getIntegerSubKeys()) {
            this.text.add(sub.getString(""));
        }
        if (this.text.isEmpty()) {
            this.populateDefaultText();
        }
        this.talkClose = key.getBoolean("talk-close", this.talkClose);
        this.realisticLooker = key.getBoolean("realistic-looking", this.realisticLooker);
        this.randomTalker = key.getBoolean("random-talker", this.randomTalker);
        this.range = key.getDouble("range", this.range);
        this.delay = key.getInt("delay", this.delay);
        this.speechBubbles = key.getBoolean("speech-bubbles", this.speechBubbles);
        this.itemInHandPattern = key.getString("talkitem", this.itemInHandPattern);
    }
    
    @EventHandler
    private void onRightClick(final NPCRightClickEvent event) {
        if (!event.getNPC().equals(this.npc) || this.text.size() == 0) {
            return;
        }
        final String localPattern = this.itemInHandPattern.equals("default") ? Settings.Setting.TALK_ITEM.asString() : this.itemInHandPattern;
        if (Util.matchesItemInHand(event.getClicker(), localPattern) && !this.shouldTalkClose()) {
            this.talk(event.getClicker());
            event.setDelayedCancellation(true);
        }
    }
    
    private void populateDefaultText() {
        this.text.addAll(Settings.Setting.DEFAULT_TEXT.asList());
    }
    
    public void remove(final int index) {
        this.text.remove(index);
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned() || !this.talkClose || this.text.size() == 0) {
            return;
        }
        for (final Player player : CitizensAPI.getLocationLookup().getNearbyPlayers(this.npc.getEntity().getLocation(), this.range)) {
            if (player.getGameMode() == GameMode.SPECTATOR) {
                continue;
            }
            this.talk(player);
        }
    }
    
    @Override
    public void save(final DataKey key) {
        key.setInt("delay", this.delay);
        key.setBoolean("talk-close", this.talkClose);
        key.setBoolean("random-talker", this.randomTalker);
        key.setBoolean("realistic-looking", this.realisticLooker);
        key.setDouble("range", this.range);
        key.setString("talkitem", this.itemInHandPattern);
        key.setBoolean("speech-bubbles", this.speechBubbles);
        key.removeKey("text");
        for (int i = 0; i < this.text.size(); ++i) {
            key.setString("text." + String.valueOf(i), this.text.get(i));
        }
    }
    
    boolean sendPage(final CommandSender player, final int page) {
        final Paginator paginator = new Paginator().header("Current Texts").enablePageSwitcher("/npc text page $page");
        for (int i = 0; i < this.text.size(); ++i) {
            paginator.addLine(this.text.get(i) + " <green>(<click:suggest_command:edit " + i + " ><yellow>edit</click>) (<hover:show_text:Remove this text><click:run_command:/npc text remove " + i + "><red>-</click></hover>)");
        }
        return paginator.sendPage(player, page);
    }
    
    private boolean sendText(final Player player) {
        if (this.text.size() == 0) {
            return false;
        }
        int index = 0;
        if (this.randomTalker) {
            index = Text.RANDOM.nextInt(this.text.size());
        }
        else {
            if (this.currentIndex > this.text.size() - 1) {
                this.currentIndex = 0;
            }
            index = this.currentIndex++;
        }
        if (this.speechBubbles) {
            final HologramTrait trait = this.npc.getOrAddTrait(HologramTrait.class);
            trait.addTemporaryLine(Placeholders.replace(this.text.get(index), (OfflinePlayer)player), Settings.Setting.DEFAULT_TEXT_SPEECH_BUBBLE_DURATION.asTicks());
        }
        else {
            this.npc.getDefaultSpeechController().speak(new SpeechContext(this.text.get(index), (LivingEntity)player));
        }
        return true;
    }
    
    public void setDelay(final int delay) {
        this.delay = delay;
    }
    
    public void setItemInHandPattern(final String pattern) {
        this.itemInHandPattern = pattern;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public boolean shouldTalkClose() {
        return this.talkClose;
    }
    
    private void talk(final Player player) {
        final Long cooldown = this.cooldowns.get(player.getUniqueId());
        if (cooldown != null) {
            if (System.currentTimeMillis() < cooldown) {
                return;
            }
            this.cooldowns.remove(player.getUniqueId());
        }
        this.sendText(player);
        final int delay = (this.delay == -1) ? (Settings.Setting.DEFAULT_TEXT_DELAY_MIN.asTicks() + Util.getFastRandom().nextInt(Settings.Setting.DEFAULT_TEXT_DELAY_MAX.asTicks() - Settings.Setting.DEFAULT_TEXT_DELAY_MIN.asTicks())) : this.delay;
        if (delay <= 0) {
            return;
        }
        this.cooldowns.put(player.getUniqueId(), System.currentTimeMillis() + delay * 50);
    }
    
    public boolean toggleRandomTalker() {
        return this.randomTalker = !this.randomTalker;
    }
    
    public boolean toggleRealisticLooking() {
        return this.realisticLooker = !this.realisticLooker;
    }
    
    public boolean toggleSpeechBubbles() {
        return this.speechBubbles = !this.speechBubbles;
    }
    
    public boolean toggleTalkClose() {
        return this.talkClose = !this.talkClose;
    }
    
    public boolean useRealisticLooking() {
        return this.realisticLooker;
    }
    
    public boolean useSpeechBubbles() {
        return this.speechBubbles;
    }
    
    static {
        Text.RANDOM = Util.getFastRandom();
    }
}
