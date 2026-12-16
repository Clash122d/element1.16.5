// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import org.bukkit.entity.EntityType;
import org.bukkit.block.Biome;
import ru.elementcraft.commons.paper.FlowerType;
import ru.elementcraft.commons.paper.WoodType;
import kotlin.jvm.internal.SourceDebugExtension;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import kotlin.Pair;
import kotlin.TuplesKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.bukkit.Material;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000<
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0010
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003!"#B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020	\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0003J	\u0010\u0018\u001a\u00020	H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u000bH\u00c6\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020	2\b\b\u0002\u0010
                                                   \u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J	\u0010 \u001a\u00020	H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010
                                                   \u001a\u00020\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration;", "", "commandHandler", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandler;", "materialTranslations", "", "Lorg/bukkit/Material;", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "itemFormat", "", "translations", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$Translations;", "<init>", "(Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandler;Ljava/util/Map;Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$Translations;)V", "getCommandHandler", "()Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandler;", "getMaterialTranslations", "()Ljava/util/Map;", "getItemFormat", "()Ljava/lang/String;", "getTranslations", "()Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$Translations;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "CommandHandler", "CommandHandlerMessages", "Translations", "paper" })
public final class PaperCommonsConfiguration
{
    @NotNull
    private final CommandHandler commandHandler;
    @NotNull
    private final Map<Material, ComponentWrapper> materialTranslations;
    @NotNull
    private final String itemFormat;
    @NotNull
    private final Translations translations;
    
    public PaperCommonsConfiguration(@NotNull final CommandHandler commandHandler, @NotNull final Map<Material, ComponentWrapper> materialTranslations, @NotNull final String itemFormat, @NotNull final Translations translations) {
        Intrinsics.checkNotNullParameter(commandHandler, "commandHandler");
        Intrinsics.checkNotNullParameter(materialTranslations, "materialTranslations");
        Intrinsics.checkNotNullParameter(itemFormat, "itemFormat");
        Intrinsics.checkNotNullParameter(translations, "translations");
        this.commandHandler = commandHandler;
        this.materialTranslations = materialTranslations;
        this.itemFormat = itemFormat;
        this.translations = translations;
    }
    
    @NotNull
    public final CommandHandler getCommandHandler() {
        return this.commandHandler;
    }
    
    @NotNull
    public final Map<Material, ComponentWrapper> getMaterialTranslations() {
        return this.materialTranslations;
    }
    
    @NotNull
    public final String getItemFormat() {
        return this.itemFormat;
    }
    
    @NotNull
    public final Translations getTranslations() {
        return this.translations;
    }
    
    @NotNull
    public final CommandHandler component1() {
        return this.commandHandler;
    }
    
    @NotNull
    public final Map<Material, ComponentWrapper> component2() {
        return this.materialTranslations;
    }
    
    @NotNull
    public final String component3() {
        return this.itemFormat;
    }
    
    @NotNull
    public final Translations component4() {
        return this.translations;
    }
    
    @NotNull
    public final PaperCommonsConfiguration copy(@NotNull final CommandHandler commandHandler, @NotNull final Map<Material, ComponentWrapper> materialTranslations, @NotNull final String itemFormat, @NotNull final Translations translations) {
        Intrinsics.checkNotNullParameter(commandHandler, "commandHandler");
        Intrinsics.checkNotNullParameter(materialTranslations, "materialTranslations");
        Intrinsics.checkNotNullParameter(itemFormat, "itemFormat");
        Intrinsics.checkNotNullParameter(translations, "translations");
        return new PaperCommonsConfiguration(commandHandler, materialTranslations, itemFormat, translations);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PaperCommonsConfiguration(commandHandler=" + this.commandHandler + ", materialTranslations=" + this.materialTranslations + ", itemFormat=" + this.itemFormat + ", translations=" + this.translations;
    }
    
    @Override
    public int hashCode() {
        int result = this.commandHandler.hashCode();
        result = result * 31 + this.materialTranslations.hashCode();
        result = result * 31 + this.itemFormat.hashCode();
        result = result * 31 + this.translations.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaperCommonsConfiguration)) {
            return false;
        }
        final PaperCommonsConfiguration paperCommonsConfiguration = (PaperCommonsConfiguration)other;
        return Intrinsics.areEqual(this.commandHandler, paperCommonsConfiguration.commandHandler) && Intrinsics.areEqual(this.materialTranslations, paperCommonsConfiguration.materialTranslations) && Intrinsics.areEqual(this.itemFormat, paperCommonsConfiguration.itemFormat) && Intrinsics.areEqual(this.translations, paperCommonsConfiguration.translations);
    }
    
    public PaperCommonsConfiguration() {
        this(null, null, null, null, 15, null);
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000&
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J	\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010	\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010
                                                       \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\r\u001a\u00020\u000eH\u00d6\u0001J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandler;", "", "messages", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandlerMessages;", "<init>", "(Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandlerMessages;)V", "getMessages", "()Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandlerMessages;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "paper" })
    public static final class CommandHandler
    {
        @NotNull
        private final CommandHandlerMessages messages;
        
        public CommandHandler(@NotNull final CommandHandlerMessages messages) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            this.messages = messages;
        }
        
        @NotNull
        public final CommandHandlerMessages getMessages() {
            return this.messages;
        }
        
        @NotNull
        public final CommandHandlerMessages component1() {
            return this.messages;
        }
        
        @NotNull
        public final CommandHandler copy(@NotNull final CommandHandlerMessages messages) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            return new CommandHandler(messages);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "CommandHandler(messages=" + this.messages;
        }
        
        @Override
        public int hashCode() {
            return this.messages.hashCode();
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return this == other || (other instanceof CommandHandler && Intrinsics.areEqual(this.messages, ((CommandHandler)other).messages));
        }
        
        public CommandHandler() {
            this(null, 1, null);
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00006
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005
                                                       \u0002\u0010$
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0017
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001*Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u00030	\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u00030	\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ	\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u00030	H\u00c6\u0003J\u0015\u0010!\u001a\u000e\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u00030	H\u00c6\u0003J	\u0010"\u001a\u00020\rH\u00c6\u0003Jq\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u00030	2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u00030	2\b\b\u0002\u0010\f\u001a\u00020\rH\u00c6\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010'\u001a\u00020(H\u00d6\u0001J	\u0010)\u001a\u00020
                                                       H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0015\u0010\u0011R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u00030	¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020
                                                       \u0012\u0004\u0012\u00020\u00030	¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006+""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandlerMessages;", "", "noPermission", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "worldNotExists", "playersOnly", "playerNotFound", "offlinePlayerNotFound", "usages", "", "", "schematicTranslations", "reload", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandlerMessages$Reload;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Map;Ljava/util/Map;Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandlerMessages$Reload;)V", "getNoPermission", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getWorldNotExists", "getPlayersOnly", "getPlayerNotFound", "getOfflinePlayerNotFound", "getUsages", "()Ljava/util/Map;", "getSchematicTranslations", "getReload", "()Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandlerMessages$Reload;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Reload", "paper" })
    public static final class CommandHandlerMessages
    {
        @NotNull
        private final ComponentWrapper noPermission;
        @NotNull
        private final ComponentWrapper worldNotExists;
        @NotNull
        private final ComponentWrapper playersOnly;
        @NotNull
        private final ComponentWrapper playerNotFound;
        @NotNull
        private final ComponentWrapper offlinePlayerNotFound;
        @NotNull
        private final Map<String, ComponentWrapper> usages;
        @NotNull
        private final Map<String, ComponentWrapper> schematicTranslations;
        @NotNull
        private final Reload reload;
        
        public CommandHandlerMessages(@NotNull final ComponentWrapper noPermission, @NotNull final ComponentWrapper worldNotExists, @NotNull final ComponentWrapper playersOnly, @NotNull final ComponentWrapper playerNotFound, @NotNull final ComponentWrapper offlinePlayerNotFound, @NotNull final Map<String, ComponentWrapper> usages, @NotNull final Map<String, ComponentWrapper> schematicTranslations, @NotNull final Reload reload) {
            Intrinsics.checkNotNullParameter(noPermission, "noPermission");
            Intrinsics.checkNotNullParameter(worldNotExists, "worldNotExists");
            Intrinsics.checkNotNullParameter(playersOnly, "playersOnly");
            Intrinsics.checkNotNullParameter(playerNotFound, "playerNotFound");
            Intrinsics.checkNotNullParameter(offlinePlayerNotFound, "offlinePlayerNotFound");
            Intrinsics.checkNotNullParameter(usages, "usages");
            Intrinsics.checkNotNullParameter(schematicTranslations, "schematicTranslations");
            Intrinsics.checkNotNullParameter(reload, "reload");
            this.noPermission = noPermission;
            this.worldNotExists = worldNotExists;
            this.playersOnly = playersOnly;
            this.playerNotFound = playerNotFound;
            this.offlinePlayerNotFound = offlinePlayerNotFound;
            this.usages = usages;
            this.schematicTranslations = schematicTranslations;
            this.reload = reload;
        }
        
        @NotNull
        public final ComponentWrapper getNoPermission() {
            return this.noPermission;
        }
        
        @NotNull
        public final ComponentWrapper getWorldNotExists() {
            return this.worldNotExists;
        }
        
        @NotNull
        public final ComponentWrapper getPlayersOnly() {
            return this.playersOnly;
        }
        
        @NotNull
        public final ComponentWrapper getPlayerNotFound() {
            return this.playerNotFound;
        }
        
        @NotNull
        public final ComponentWrapper getOfflinePlayerNotFound() {
            return this.offlinePlayerNotFound;
        }
        
        @NotNull
        public final Map<String, ComponentWrapper> getUsages() {
            return this.usages;
        }
        
        @NotNull
        public final Map<String, ComponentWrapper> getSchematicTranslations() {
            return this.schematicTranslations;
        }
        
        @NotNull
        public final Reload getReload() {
            return this.reload;
        }
        
        @NotNull
        public final ComponentWrapper component1() {
            return this.noPermission;
        }
        
        @NotNull
        public final ComponentWrapper component2() {
            return this.worldNotExists;
        }
        
        @NotNull
        public final ComponentWrapper component3() {
            return this.playersOnly;
        }
        
        @NotNull
        public final ComponentWrapper component4() {
            return this.playerNotFound;
        }
        
        @NotNull
        public final ComponentWrapper component5() {
            return this.offlinePlayerNotFound;
        }
        
        @NotNull
        public final Map<String, ComponentWrapper> component6() {
            return this.usages;
        }
        
        @NotNull
        public final Map<String, ComponentWrapper> component7() {
            return this.schematicTranslations;
        }
        
        @NotNull
        public final Reload component8() {
            return this.reload;
        }
        
        @NotNull
        public final CommandHandlerMessages copy(@NotNull final ComponentWrapper noPermission, @NotNull final ComponentWrapper worldNotExists, @NotNull final ComponentWrapper playersOnly, @NotNull final ComponentWrapper playerNotFound, @NotNull final ComponentWrapper offlinePlayerNotFound, @NotNull final Map<String, ComponentWrapper> usages, @NotNull final Map<String, ComponentWrapper> schematicTranslations, @NotNull final Reload reload) {
            Intrinsics.checkNotNullParameter(noPermission, "noPermission");
            Intrinsics.checkNotNullParameter(worldNotExists, "worldNotExists");
            Intrinsics.checkNotNullParameter(playersOnly, "playersOnly");
            Intrinsics.checkNotNullParameter(playerNotFound, "playerNotFound");
            Intrinsics.checkNotNullParameter(offlinePlayerNotFound, "offlinePlayerNotFound");
            Intrinsics.checkNotNullParameter(usages, "usages");
            Intrinsics.checkNotNullParameter(schematicTranslations, "schematicTranslations");
            Intrinsics.checkNotNullParameter(reload, "reload");
            return new CommandHandlerMessages(noPermission, worldNotExists, playersOnly, playerNotFound, offlinePlayerNotFound, usages, schematicTranslations, reload);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "CommandHandlerMessages(noPermission=" + this.noPermission + ", worldNotExists=" + this.worldNotExists + ", playersOnly=" + this.playersOnly + ", playerNotFound=" + this.playerNotFound + ", offlinePlayerNotFound=" + this.offlinePlayerNotFound + ", usages=" + this.usages + ", schematicTranslations=" + this.schematicTranslations + ", reload=" + this.reload;
        }
        
        @Override
        public int hashCode() {
            int result = this.noPermission.hashCode();
            result = result * 31 + this.worldNotExists.hashCode();
            result = result * 31 + this.playersOnly.hashCode();
            result = result * 31 + this.playerNotFound.hashCode();
            result = result * 31 + this.offlinePlayerNotFound.hashCode();
            result = result * 31 + this.usages.hashCode();
            result = result * 31 + this.schematicTranslations.hashCode();
            result = result * 31 + this.reload.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommandHandlerMessages)) {
                return false;
            }
            final CommandHandlerMessages commandHandlerMessages = (CommandHandlerMessages)other;
            return Intrinsics.areEqual(this.noPermission, commandHandlerMessages.noPermission) && Intrinsics.areEqual(this.worldNotExists, commandHandlerMessages.worldNotExists) && Intrinsics.areEqual(this.playersOnly, commandHandlerMessages.playersOnly) && Intrinsics.areEqual(this.playerNotFound, commandHandlerMessages.playerNotFound) && Intrinsics.areEqual(this.offlinePlayerNotFound, commandHandlerMessages.offlinePlayerNotFound) && Intrinsics.areEqual(this.usages, commandHandlerMessages.usages) && Intrinsics.areEqual(this.schematicTranslations, commandHandlerMessages.schematicTranslations) && Intrinsics.areEqual(this.reload, commandHandlerMessages.reload);
        }
        
        public CommandHandlerMessages() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }
        
        @ConfigSerializable
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                           \u0000"
                                                           \u0002\u0018\u0002
                                                           \u0002\u0010\u0000
                                                           \u0000
                                                           \u0002\u0010\u000e
                                                           \u0002\b
                                                           
                                                           \u0002\u0010\u000b
                                                           \u0002\b\u0002
                                                           \u0002\u0010\b
                                                           \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J	\u0010
                                                           \u001a\u00020\u0003H\u00c6\u0003J	\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J	\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                           \u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                           \u0000\u001a\u0004\b	\u0010\b¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$CommandHandlerMessages$Reload;", "", "inProgress", "", "success", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInProgress", "()Ljava/lang/String;", "getSuccess", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "paper" })
        public static final class Reload
        {
            @NotNull
            private final String inProgress;
            @NotNull
            private final String success;
            
            public Reload(@NotNull final String inProgress, @NotNull final String success) {
                Intrinsics.checkNotNullParameter(inProgress, "inProgress");
                Intrinsics.checkNotNullParameter(success, "success");
                this.inProgress = inProgress;
                this.success = success;
            }
            
            @NotNull
            public final String getInProgress() {
                return this.inProgress;
            }
            
            @NotNull
            public final String getSuccess() {
                return this.success;
            }
            
            @NotNull
            public final String component1() {
                return this.inProgress;
            }
            
            @NotNull
            public final String component2() {
                return this.success;
            }
            
            @NotNull
            public final Reload copy(@NotNull final String inProgress, @NotNull final String success) {
                Intrinsics.checkNotNullParameter(inProgress, "inProgress");
                Intrinsics.checkNotNullParameter(success, "success");
                return new Reload(inProgress, success);
            }
            
            @NotNull
            @Override
            public String toString() {
                return "Reload(inProgress=" + this.inProgress + ", success=" + this.success;
            }
            
            @Override
            public int hashCode() {
                int result = this.inProgress.hashCode();
                result = result * 31 + this.success.hashCode();
                return result;
            }
            
            @Override
            public boolean equals(@Nullable final Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Reload)) {
                    return false;
                }
                final Reload reload = (Reload)other;
                return Intrinsics.areEqual(this.inProgress, reload.inProgress) && Intrinsics.areEqual(this.success, reload.success);
            }
            
            public Reload() {
                this(null, null, 3, null);
            }
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000<
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\r
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020	\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010
                                                       \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020	\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003Ja\u0010\u0017\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020	\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010
                                                       \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J	\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020	\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0011\u0010\u000fR\u001d\u0010
                                                       \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$Translations;", "", "woodTypes", "", "Lru/elementcraft/commons/paper/WoodType;", "", "flowerTypes", "Lru/elementcraft/commons/paper/FlowerType;", "biomes", "Lorg/bukkit/block/Biome;", "entityTypes", "Lorg/bukkit/entity/EntityType;", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getWoodTypes", "()Ljava/util/Map;", "getFlowerTypes", "getBiomes", "getEntityTypes", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "paper" })
    @SourceDebugExtension({ """
                            SMAP
                            PaperCommonsConfiguration.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 PaperCommonsConfiguration.kt
                            ru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$Translations
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,102:1
                            1279#2,2:103
                            1293#2,4:105
                            1279#2,2:109
                            1293#2,4:111
                            *S KotlinDebug
                            *F
                            + 1 PaperCommonsConfiguration.kt
                            ru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration$Translations
                            *L
                            97#1:103,2
                            97#1:105,4
                            99#1:109,2
                            99#1:111,4
                            *E
                            """ })
    public static final class Translations
    {
        @NotNull
        private final Map<WoodType, String> woodTypes;
        @NotNull
        private final Map<FlowerType, String> flowerTypes;
        @NotNull
        private final Map<Biome, String> biomes;
        @NotNull
        private final Map<EntityType, String> entityTypes;
        
        public Translations(@NotNull final Map<WoodType, String> woodTypes, @NotNull final Map<FlowerType, String> flowerTypes, @NotNull final Map<Biome, String> biomes, @NotNull final Map<EntityType, String> entityTypes) {
            Intrinsics.checkNotNullParameter(woodTypes, "woodTypes");
            Intrinsics.checkNotNullParameter(flowerTypes, "flowerTypes");
            Intrinsics.checkNotNullParameter(biomes, "biomes");
            Intrinsics.checkNotNullParameter(entityTypes, "entityTypes");
            this.woodTypes = woodTypes;
            this.flowerTypes = flowerTypes;
            this.biomes = biomes;
            this.entityTypes = entityTypes;
        }
        
        @NotNull
        public final Map<WoodType, String> getWoodTypes() {
            return this.woodTypes;
        }
        
        @NotNull
        public final Map<FlowerType, String> getFlowerTypes() {
            return this.flowerTypes;
        }
        
        @NotNull
        public final Map<Biome, String> getBiomes() {
            return this.biomes;
        }
        
        @NotNull
        public final Map<EntityType, String> getEntityTypes() {
            return this.entityTypes;
        }
        
        @NotNull
        public final Map<WoodType, String> component1() {
            return this.woodTypes;
        }
        
        @NotNull
        public final Map<FlowerType, String> component2() {
            return this.flowerTypes;
        }
        
        @NotNull
        public final Map<Biome, String> component3() {
            return this.biomes;
        }
        
        @NotNull
        public final Map<EntityType, String> component4() {
            return this.entityTypes;
        }
        
        @NotNull
        public final Translations copy(@NotNull final Map<WoodType, String> woodTypes, @NotNull final Map<FlowerType, String> flowerTypes, @NotNull final Map<Biome, String> biomes, @NotNull final Map<EntityType, String> entityTypes) {
            Intrinsics.checkNotNullParameter(woodTypes, "woodTypes");
            Intrinsics.checkNotNullParameter(flowerTypes, "flowerTypes");
            Intrinsics.checkNotNullParameter(biomes, "biomes");
            Intrinsics.checkNotNullParameter(entityTypes, "entityTypes");
            return new Translations(woodTypes, flowerTypes, biomes, entityTypes);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Translations(woodTypes=" + this.woodTypes + ", flowerTypes=" + this.flowerTypes + ", biomes=" + this.biomes + ", entityTypes=" + this.entityTypes;
        }
        
        @Override
        public int hashCode() {
            int result = this.woodTypes.hashCode();
            result = result * 31 + this.flowerTypes.hashCode();
            result = result * 31 + this.biomes.hashCode();
            result = result * 31 + this.entityTypes.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Translations)) {
                return false;
            }
            final Translations translations = (Translations)other;
            return Intrinsics.areEqual(this.woodTypes, translations.woodTypes) && Intrinsics.areEqual(this.flowerTypes, translations.flowerTypes) && Intrinsics.areEqual(this.biomes, translations.biomes) && Intrinsics.areEqual(this.entityTypes, translations.entityTypes);
        }
        
        public Translations() {
            this(null, null, null, null, 15, null);
        }
    }
}
