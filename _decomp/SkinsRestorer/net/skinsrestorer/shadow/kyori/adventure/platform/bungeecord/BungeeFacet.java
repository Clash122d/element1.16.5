// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.platform.bungeecord;

import net.md_5.bungee.chat.TranslationRegistry;
import java.util.Locale;
import net.skinsrestorer.shadow.kyori.adventure.pointer.Pointer;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.FacetPointers;
import net.skinsrestorer.shadow.kyori.adventure.util.TriState;
import net.skinsrestorer.shadow.kyori.adventure.permission.PermissionChecker;
import java.util.Objects;
import net.skinsrestorer.shadow.kyori.adventure.pointer.Pointers;
import java.util.Iterator;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.chat.ComponentSerializer;
import java.util.concurrent.CopyOnWriteArraySet;
import net.md_5.bungee.protocol.packet.BossBar;
import java.util.Set;
import net.md_5.bungee.api.Title;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.Knob;
import net.md_5.bungee.api.ChatMessageType;
import java.util.UUID;
import net.skinsrestorer.shadow.kyori.adventure.audience.MessageType;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.skinsrestorer.shadow.kyori.adventure.identity.Identity;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.md_5.bungee.api.connection.Connection;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.Facet;
import java.util.function.Supplier;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;
import net.skinsrestorer.shadow.kyori.adventure.text.flattener.ComponentFlattener;
import net.md_5.bungee.api.ProxyServer;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.FacetComponentFlattener;
import java.util.Collection;
import net.md_5.bungee.api.chat.BaseComponent;
import net.skinsrestorer.shadow.kyori.adventure.platform.facet.FacetBase;
import net.md_5.bungee.api.CommandSender;

class BungeeFacet<V extends CommandSender> extends FacetBase<V>
{
    static final BaseComponent[] EMPTY_COMPONENT_ARRAY;
    private static final Collection<? extends FacetComponentFlattener.Translator<ProxyServer>> TRANSLATORS;
    static final ComponentFlattener FLATTENER;
    static final BungeeComponentSerializer MODERN;
    static final BungeeComponentSerializer LEGACY;
    
    protected BungeeFacet(@Nullable final Class<? extends V> viewerClass) {
        super(viewerClass);
    }
    
    static {
        EMPTY_COMPONENT_ARRAY = new BaseComponent[0];
        TRANSLATORS = Facet.of(Translator::new);
        FLATTENER = FacetComponentFlattener.get(ProxyServer.getInstance(), BungeeFacet.TRANSLATORS);
        MODERN = BungeeComponentSerializer.of(GsonComponentSerializer.gson(), LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().flattener(BungeeFacet.FLATTENER).build());
        LEGACY = BungeeComponentSerializer.of(GsonComponentSerializer.builder().downsampleColors().emitLegacyHoverEvent().build(), LegacyComponentSerializer.builder().flattener(BungeeFacet.FLATTENER).build());
    }
    
    static class ChatConsole extends BungeeFacet<CommandSender> implements Facet.Chat<CommandSender, BaseComponent[]>
    {
        protected ChatConsole() {
            super(CommandSender.class);
        }
        
        @Override
        public boolean isApplicable(@NotNull final CommandSender viewer) {
            return super.isApplicable(viewer) && !(viewer instanceof Connection);
        }
        
        @Override
        public BaseComponent[] createMessage(@NotNull final CommandSender viewer, @NotNull final Component message) {
            return ChatConsole.LEGACY.serialize(message);
        }
        
        @Override
        public void sendMessage(@NotNull final CommandSender viewer, @NotNull final Identity source, final BaseComponent[] message, @NotNull final Object type) {
            viewer.sendMessage(message);
        }
    }
    
    static class Message extends BungeeFacet<ProxiedPlayer> implements Facet.Message<ProxiedPlayer, BaseComponent[]>
    {
        protected Message() {
            super((Class<? extends CommandSender>)ProxiedPlayer.class);
        }
        
        @Override
        public BaseComponent[] createMessage(@NotNull final ProxiedPlayer viewer, @NotNull final Component message) {
            if (viewer.getPendingConnection().getVersion() >= 713) {
                return Message.MODERN.serialize(message);
            }
            return Message.LEGACY.serialize(message);
        }
    }
    
    static class ChatPlayerSenderId extends ChatPlayer implements Facet.Chat<ProxiedPlayer, BaseComponent[]>
    {
        private static final boolean SUPPORTED;
        
        @Override
        public boolean isSupported() {
            return super.isSupported() && ChatPlayerSenderId.SUPPORTED;
        }
        
        @Override
        public void sendMessage(@NotNull final ProxiedPlayer viewer, @NotNull final Identity source, final BaseComponent[] message, @NotNull final Object type) {
            if (type == MessageType.CHAT) {
                viewer.sendMessage(source.uuid(), message);
            }
            else {
                super.sendMessage(viewer, source, message, type);
            }
        }
        
        static {
            boolean supported;
            try {
                ProxiedPlayer.class.getMethod("sendMessage", UUID.class, BaseComponent.class);
                supported = true;
            }
            catch (final NoSuchMethodException ex) {
                supported = false;
            }
            SUPPORTED = supported;
        }
    }
    
    static class ChatPlayer extends BungeeFacet.Message implements Facet.Chat<ProxiedPlayer, BaseComponent[]>
    {
        @Nullable
        public ChatMessageType createType(@NotNull final MessageType type) {
            if (type == MessageType.CHAT) {
                return ChatMessageType.CHAT;
            }
            if (type == MessageType.SYSTEM) {
                return ChatMessageType.SYSTEM;
            }
            Knob.logUnsupported(this, type);
            return null;
        }
        
        @Override
        public void sendMessage(@NotNull final ProxiedPlayer viewer, @NotNull final Identity source, final BaseComponent[] message, @NotNull final Object type) {
            final ChatMessageType chat = (type instanceof MessageType) ? this.createType((MessageType)type) : ChatMessageType.SYSTEM;
            if (chat != null) {
                viewer.sendMessage(chat, message);
            }
        }
    }
    
    static class ActionBar extends BungeeFacet.Message implements Facet.ActionBar<ProxiedPlayer, BaseComponent[]>
    {
        @Override
        public void sendMessage(@NotNull final ProxiedPlayer viewer, final BaseComponent[] message) {
            viewer.sendMessage(ChatMessageType.ACTION_BAR, message);
        }
    }
    
    static class Title extends BungeeFacet.Message implements Facet.Title<ProxiedPlayer, BaseComponent[], net.md_5.bungee.api.Title, net.md_5.bungee.api.Title>
    {
        private static final net.md_5.bungee.api.Title CLEAR;
        private static final net.md_5.bungee.api.Title RESET;
        
        @Override
        public net.md_5.bungee.api.Title createTitleCollection() {
            return ProxyServer.getInstance().createTitle();
        }
        
        @Override
        public void contributeTitle(final net.md_5.bungee.api.Title coll, final BaseComponent[] title) {
            coll.title(title);
        }
        
        @Override
        public void contributeSubtitle(final net.md_5.bungee.api.Title coll, final BaseComponent[] subtitle) {
            coll.subTitle(subtitle);
        }
        
        @Override
        public void contributeTimes(final net.md_5.bungee.api.Title coll, final int inTicks, final int stayTicks, final int outTicks) {
            if (inTicks > -1) {
                coll.fadeIn(inTicks);
            }
            if (stayTicks > -1) {
                coll.stay(stayTicks);
            }
            if (outTicks > -1) {
                coll.fadeOut(outTicks);
            }
        }
        
        @Nullable
        @Override
        public net.md_5.bungee.api.Title completeTitle(final net.md_5.bungee.api.Title coll) {
            return coll;
        }
        
        @Override
        public void showTitle(@NotNull final ProxiedPlayer viewer, final net.md_5.bungee.api.Title title) {
            viewer.sendTitle(title);
        }
        
        @Override
        public void clearTitle(@NotNull final ProxiedPlayer viewer) {
            viewer.sendTitle(Title.CLEAR);
        }
        
        @Override
        public void resetTitle(@NotNull final ProxiedPlayer viewer) {
            viewer.sendTitle(Title.RESET);
        }
        
        static {
            CLEAR = ProxyServer.getInstance().createTitle().clear();
            RESET = ProxyServer.getInstance().createTitle().reset();
        }
    }
    
    static class BossBar extends BungeeFacet.Message implements Facet.BossBarPacket<ProxiedPlayer>
    {
        private final Set<ProxiedPlayer> viewers;
        private final net.md_5.bungee.protocol.packet.BossBar bar;
        private volatile boolean initialized;
        
        protected BossBar(@NotNull final Collection<ProxiedPlayer> viewers) {
            this.initialized = false;
            this.viewers = new CopyOnWriteArraySet<ProxiedPlayer>(viewers);
            this.bar = new net.md_5.bungee.protocol.packet.BossBar(UUID.randomUUID(), 0);
        }
        
        @Override
        public void bossBarInitialized(final net.skinsrestorer.shadow.kyori.adventure.bossbar.BossBar bar) {
            super.bossBarInitialized(bar);
            this.initialized = true;
            this.broadcastPacket(0);
        }
        
        @Override
        public void bossBarNameChanged(final net.skinsrestorer.shadow.kyori.adventure.bossbar.BossBar bar, @NotNull final Component oldName, @NotNull final Component newName) {
            if (!this.viewers.isEmpty()) {
                this.bar.setTitle(ComponentSerializer.toString(this.createMessage(this.viewers.iterator().next(), newName)));
                this.broadcastPacket(3);
            }
        }
        
        @Override
        public void bossBarProgressChanged(final net.skinsrestorer.shadow.kyori.adventure.bossbar.BossBar bar, final float oldPercent, final float newPercent) {
            this.bar.setHealth(newPercent);
            this.broadcastPacket(2);
        }
        
        @Override
        public void bossBarColorChanged(final net.skinsrestorer.shadow.kyori.adventure.bossbar.BossBar bar, final Color oldColor, final Color newColor) {
            this.bar.setColor(this.createColor(newColor));
            this.broadcastPacket(4);
        }
        
        @Override
        public void bossBarOverlayChanged(final net.skinsrestorer.shadow.kyori.adventure.bossbar.BossBar bar, final Overlay oldOverlay, final Overlay newOverlay) {
            this.bar.setDivision(this.createOverlay(newOverlay));
            this.broadcastPacket(4);
        }
        
        @Override
        public void bossBarFlagsChanged(final net.skinsrestorer.shadow.kyori.adventure.bossbar.BossBar bar, @NotNull final Set<Flag> flagsAdded, @NotNull final Set<Flag> flagsRemoved) {
            this.bar.setFlags(this.createFlag(this.bar.getFlags(), flagsAdded, flagsRemoved));
            this.broadcastPacket(5);
        }
        
        @Override
        public void addViewer(@NotNull final ProxiedPlayer viewer) {
            this.viewers.add(viewer);
            this.sendPacket(0, viewer);
        }
        
        @Override
        public void removeViewer(@NotNull final ProxiedPlayer viewer) {
            this.viewers.remove(viewer);
            this.sendPacket(1, viewer);
        }
        
        @Override
        public boolean isEmpty() {
            return !this.initialized || this.viewers.isEmpty();
        }
        
        @Override
        public void close() {
            this.broadcastPacket(1);
            this.viewers.clear();
        }
        
        private void broadcastPacket(final int action) {
            if (this.isEmpty()) {
                return;
            }
            synchronized (this.bar) {
                this.bar.setAction(action);
                for (final ProxiedPlayer viewer : this.viewers) {
                    viewer.unsafe().sendPacket((DefinedPacket)this.bar);
                }
            }
        }
        
        private void sendPacket(final int action, final ProxiedPlayer... viewers) {
            synchronized (this.bar) {
                final int lastAction = this.bar.getAction();
                this.bar.setAction(action);
                for (final ProxiedPlayer viewer : viewers) {
                    viewer.unsafe().sendPacket((DefinedPacket)this.bar);
                }
                this.bar.setAction(lastAction);
            }
        }
        
        static class Builder extends BungeeFacet<ProxiedPlayer> implements Facet.BossBar.Builder<ProxiedPlayer, BungeeFacet.BossBar>
        {
            protected Builder() {
                super((Class<? extends CommandSender>)ProxiedPlayer.class);
            }
            
            @Override
            public boolean isApplicable(@NotNull final ProxiedPlayer viewer) {
                return super.isApplicable(viewer) && viewer.getPendingConnection().getVersion() >= 356;
            }
            
            @Override
            public BungeeFacet.BossBar createBossBar(@NotNull final Collection<ProxiedPlayer> viewers) {
                return new BungeeFacet.BossBar(viewers);
            }
        }
    }
    
    static final class TabList extends BungeeFacet.Message implements Facet.TabList<ProxiedPlayer, BaseComponent[]>
    {
        @Override
        public void send(final ProxiedPlayer viewer, final BaseComponent[] header, final BaseComponent[] footer) {
            viewer.setTabHeader((header == null) ? TabList.EMPTY_COMPONENT_ARRAY : header, (footer == null) ? TabList.EMPTY_COMPONENT_ARRAY : footer);
        }
    }
    
    static final class CommandSenderPointers extends BungeeFacet<CommandSender> implements Facet.Pointers<CommandSender>
    {
        CommandSenderPointers() {
            super(CommandSender.class);
        }
        
        @Override
        public void contributePointers(final CommandSender viewer, final net.skinsrestorer.shadow.kyori.adventure.pointer.Pointers.Builder builder) {
            final Pointer<String> name = Identity.NAME;
            Objects.requireNonNull(viewer);
            builder.withDynamic(name, viewer::getName);
            builder.withStatic(PermissionChecker.POINTER, perm -> viewer.hasPermission(perm) ? TriState.TRUE : TriState.FALSE);
            if (!(viewer instanceof ProxiedPlayer)) {
                builder.withStatic(FacetPointers.TYPE, (viewer == ProxyServer.getInstance().getConsole()) ? FacetPointers.Type.CONSOLE : FacetPointers.Type.OTHER);
            }
        }
    }
    
    static final class PlayerPointers extends BungeeFacet<ProxiedPlayer> implements Facet.Pointers<ProxiedPlayer>
    {
        PlayerPointers() {
            super((Class<? extends CommandSender>)ProxiedPlayer.class);
        }
        
        @Override
        public void contributePointers(final ProxiedPlayer viewer, final net.skinsrestorer.shadow.kyori.adventure.pointer.Pointers.Builder builder) {
            final Pointer<UUID> uuid = Identity.UUID;
            Objects.requireNonNull(viewer);
            builder.withDynamic(uuid, viewer::getUniqueId);
            final Pointer<Locale> locale = Identity.LOCALE;
            Objects.requireNonNull(viewer);
            builder.withDynamic(locale, viewer::getLocale);
            builder.withDynamic(FacetPointers.SERVER, () -> viewer.getServer().getInfo().getName());
            builder.withStatic(FacetPointers.TYPE, FacetPointers.Type.PLAYER);
        }
    }
    
    static class Translator extends FacetBase<ProxyServer> implements FacetComponentFlattener.Translator<ProxyServer>
    {
        private static final boolean SUPPORTED;
        
        Translator() {
            super(ProxyServer.class);
        }
        
        @Override
        public boolean isSupported() {
            return super.isSupported() && Translator.SUPPORTED;
        }
        
        @NotNull
        @Override
        public String valueOrDefault(@NotNull final ProxyServer game, @NotNull final String key) {
            return TranslationRegistry.INSTANCE.translate(key);
        }
        
        static {
            boolean supported;
            try {
                Class.forName("net.md_5.bungee.chat.TranslationRegistry");
                supported = true;
            }
            catch (final ClassNotFoundException ex) {
                supported = false;
            }
            SUPPORTED = supported;
        }
    }
}
