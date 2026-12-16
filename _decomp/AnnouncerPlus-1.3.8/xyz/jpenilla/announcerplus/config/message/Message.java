// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config.message;

import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.Comment;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\"\b\u0016\u0012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0002\u0010\bJ\f\u00105\u001a\b\u0012\u0004\u0012\u00020706J\u001f\u0010&\u001a\u00020\u00002\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020'08\"\u00020'¢\u0006\u0002\u00109J\u001f\u0010:\u001a\u00020\u00062\u0012\u0010:\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b08\"\u00020\u000b¢\u0006\u0002\u0010;R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\rR\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\rR\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\rR\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\r¨\u0006<" }, d2 = { "Lxyz/jpenilla/announcerplus/config/message/Message;", "", "<init>", "()V", "op", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "messageText", "Ljava/util/ArrayList;", "", "getMessageText", "()Ljava/util/ArrayList;", "actionBar", "Lxyz/jpenilla/announcerplus/config/message/ActionBarSettings;", "getActionBar", "()Lxyz/jpenilla/announcerplus/config/message/ActionBarSettings;", "setActionBar", "(Lxyz/jpenilla/announcerplus/config/message/ActionBarSettings;)V", "bossBar", "Lxyz/jpenilla/announcerplus/config/message/BossBarSettings;", "getBossBar", "()Lxyz/jpenilla/announcerplus/config/message/BossBarSettings;", "setBossBar", "(Lxyz/jpenilla/announcerplus/config/message/BossBarSettings;)V", "title", "Lxyz/jpenilla/announcerplus/config/message/TitleSettings;", "getTitle", "()Lxyz/jpenilla/announcerplus/config/message/TitleSettings;", "setTitle", "(Lxyz/jpenilla/announcerplus/config/message/TitleSettings;)V", "toast", "Lxyz/jpenilla/announcerplus/config/message/ToastSettings;", "getToast", "()Lxyz/jpenilla/announcerplus/config/message/ToastSettings;", "setToast", "(Lxyz/jpenilla/announcerplus/config/message/ToastSettings;)V", "sounds", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound;", "getSounds", "soundsRandomized", "", "getSoundsRandomized", "()Z", "setSoundsRandomized", "(Z)V", "commands", "getCommands", "perPlayerCommands", "getPerPlayerCommands", "asPlayerCommands", "getAsPlayerCommands", "messageElements", "", "Lxyz/jpenilla/announcerplus/config/message/MessageElement;", "", "([Lnet/kyori/adventure/sound/Sound;)Lxyz/jpenilla/announcerplus/config/message/Message;", "messages", "([Ljava/lang/String;)V", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nMessage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Message.kt\nxyz/jpenilla/announcerplus/config/message/Message\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n" })
public final class Message
{
    @Comment("The lines of text for this message. Can be empty for no chat messages.")
    @NotNull
    private final ArrayList<String> messageText;
    @Comment("Configure the Action Bar for this message")
    @NotNull
    private ActionBarSettings actionBar;
    @Comment("Configure the Boss Bar for this message")
    @NotNull
    private BossBarSettings bossBar;
    @Comment("Configure the Title for this message")
    @NotNull
    private TitleSettings title;
    @Comment("Configure the Toast/Achievement/Advancement for this message")
    @NotNull
    private ToastSettings toast;
    @Comment("The sounds to play when this message is sent")
    @NotNull
    private final ArrayList<Sound> sounds;
    @Comment("Should a random join sound be chosen(true) or should all of them play(false)")
    private boolean soundsRandomized;
    @Comment("These commands will run as console on broadcast. Example: \"broadcast This is a test\"")
    @NotNull
    private final ArrayList<String> commands;
    @Comment("These commands will run as console once per player on broadcast. Example: \"minecraft:give %player_name% dirt\"")
    @NotNull
    private final ArrayList<String> perPlayerCommands;
    @Comment("These commands will run once per player, as the player on broadcast. Example: \"ap about\"")
    @NotNull
    private final ArrayList<String> asPlayerCommands;
    
    @NotNull
    public final ArrayList<String> getMessageText() {
        return this.messageText;
    }
    
    @NotNull
    public final ActionBarSettings getActionBar() {
        return this.actionBar;
    }
    
    public final void setActionBar(@NotNull final ActionBarSettings <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.actionBar = <set-?>;
    }
    
    @NotNull
    public final BossBarSettings getBossBar() {
        return this.bossBar;
    }
    
    public final void setBossBar(@NotNull final BossBarSettings <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.bossBar = <set-?>;
    }
    
    @NotNull
    public final TitleSettings getTitle() {
        return this.title;
    }
    
    public final void setTitle(@NotNull final TitleSettings <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.title = <set-?>;
    }
    
    @NotNull
    public final ToastSettings getToast() {
        return this.toast;
    }
    
    public final void setToast(@NotNull final ToastSettings <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.toast = <set-?>;
    }
    
    @NotNull
    public final ArrayList<Sound> getSounds() {
        return this.sounds;
    }
    
    public final boolean getSoundsRandomized() {
        return this.soundsRandomized;
    }
    
    public final void setSoundsRandomized(final boolean <set-?>) {
        this.soundsRandomized = <set-?>;
    }
    
    @NotNull
    public final ArrayList<String> getCommands() {
        return this.commands;
    }
    
    @NotNull
    public final ArrayList<String> getPerPlayerCommands() {
        return this.perPlayerCommands;
    }
    
    @NotNull
    public final ArrayList<String> getAsPlayerCommands() {
        return this.asPlayerCommands;
    }
    
    public Message() {
        this.messageText = new ArrayList<String>();
        this.actionBar = new ActionBarSettings();
        this.bossBar = new BossBarSettings();
        this.title = new TitleSettings();
        this.toast = new ToastSettings();
        this.sounds = new ArrayList<Sound>();
        this.soundsRandomized = true;
        this.commands = new ArrayList<String>();
        this.perPlayerCommands = new ArrayList<String>();
        this.asPlayerCommands = new ArrayList<String>();
    }
    
    public Message(@NotNull final Function1<? super Message, Unit> op) {
        Intrinsics.checkNotNullParameter(op, "op");
        this.messageText = new ArrayList<String>();
        this.actionBar = new ActionBarSettings();
        this.bossBar = new BossBarSettings();
        this.title = new TitleSettings();
        this.toast = new ToastSettings();
        this.sounds = new ArrayList<Sound>();
        this.soundsRandomized = true;
        this.commands = new ArrayList<String>();
        this.perPlayerCommands = new ArrayList<String>();
        this.asPlayerCommands = new ArrayList<String>();
        op.invoke(this);
    }
    
    @NotNull
    public final Collection<MessageElement> messageElements() {
        return SetsKt__SetsKt.setOf(new MessageElement[] { this.actionBar, this.bossBar, this.title, this.toast });
    }
    
    @NotNull
    public final Message sounds(@NotNull final Sound... sounds) {
        Intrinsics.checkNotNullParameter(sounds, "sounds");
        final Message $this$sounds_u24lambda_u240 = this;
        final int n = 0;
        CollectionsKt__MutableCollectionsKt.addAll($this$sounds_u24lambda_u240.sounds, sounds);
        return this;
    }
    
    public final void messages(@NotNull final String... messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.messageText.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.messageText, messages);
    }
}
