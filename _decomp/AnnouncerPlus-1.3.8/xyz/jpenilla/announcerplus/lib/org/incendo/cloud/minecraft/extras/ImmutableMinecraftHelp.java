// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Objects;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.CommandPredicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.immutables.value.Generated;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "MinecraftHelp", generator = "Immutables")
public final class ImmutableMinecraftHelp<C> extends MinecraftHelp<C>
{
    private final CommandManager<C> commandManager;
    private final AudienceProvider<C> audienceProvider;
    private final String commandPrefix;
    private final transient HelpHandler<C> helpHandler;
    private final CommandPredicate<C> commandFilter;
    private final DescriptionDecorator<C> descriptionDecorator;
    private final Map<String, String> messages;
    private final MessageProvider<C> messageProvider;
    private final HelpColors colors;
    private final int headerFooterLength;
    private final int maxResultsPerPage;
    private static final byte STAGE_INITIALIZING = -1;
    private static final byte STAGE_UNINITIALIZED = 0;
    private static final byte STAGE_INITIALIZED = 1;
    private transient volatile InitShim initShim;
    
    private ImmutableMinecraftHelp(final CommandManager<C> commandManager, final AudienceProvider<C> audienceProvider, final String commandPrefix, final CommandPredicate<C> commandFilter, final DescriptionDecorator<C> descriptionDecorator, final Map<String, ? extends String> messages, final MessageProvider<C> messageProvider, final HelpColors colors, final int headerFooterLength, final int maxResultsPerPage) {
        this.initShim = new InitShim();
        this.commandManager = Objects.requireNonNull(commandManager, "commandManager");
        this.audienceProvider = Objects.requireNonNull(audienceProvider, "audienceProvider");
        this.commandPrefix = Objects.requireNonNull(commandPrefix, "commandPrefix");
        this.initShim.commandFilter(Objects.requireNonNull(commandFilter, "commandFilter"));
        this.initShim.descriptionDecorator(Objects.requireNonNull(descriptionDecorator, "descriptionDecorator"));
        this.messages = createUnmodifiableMap(true, false, (Map<? extends String, ? extends String>)messages);
        this.initShim.messageProvider(Objects.requireNonNull(messageProvider, "messageProvider"));
        this.initShim.colors(Objects.requireNonNull(colors, "colors"));
        this.initShim.headerFooterLength(headerFooterLength);
        this.initShim.maxResultsPerPage(maxResultsPerPage);
        this.helpHandler = this.initShim.helpHandler();
        this.commandFilter = this.initShim.commandFilter();
        this.descriptionDecorator = this.initShim.descriptionDecorator();
        this.messageProvider = this.initShim.messageProvider();
        this.colors = this.initShim.colors();
        this.headerFooterLength = this.initShim.headerFooterLength();
        this.maxResultsPerPage = this.initShim.maxResultsPerPage();
        this.initShim = null;
    }
    
    private ImmutableMinecraftHelp(final Builder<C> builder) {
        this.initShim = new InitShim();
        this.commandManager = (CommandManager<C>)((Builder<Object>)builder).commandManager;
        this.audienceProvider = (AudienceProvider<C>)((Builder<Object>)builder).audienceProvider;
        this.commandPrefix = ((Builder<Object>)builder).commandPrefix;
        this.messages = createUnmodifiableMap(false, false, (Map<? extends String, ? extends String>)((Builder<Object>)builder).messages);
        if (((Builder<Object>)builder).commandFilterIsSet()) {
            this.initShim.commandFilter(((Builder<Object>)builder).commandFilter);
        }
        if (((Builder<Object>)builder).descriptionDecoratorIsSet()) {
            this.initShim.descriptionDecorator(((Builder<Object>)builder).descriptionDecorator);
        }
        if (((Builder<Object>)builder).messageProviderIsSet()) {
            this.initShim.messageProvider(((Builder<Object>)builder).messageProvider);
        }
        if (((Builder<Object>)builder).colorsIsSet()) {
            this.initShim.colors(((Builder<Object>)builder).colors);
        }
        if (((Builder<Object>)builder).headerFooterLengthIsSet()) {
            this.initShim.headerFooterLength(((Builder<Object>)builder).headerFooterLength);
        }
        if (((Builder<Object>)builder).maxResultsPerPageIsSet()) {
            this.initShim.maxResultsPerPage(((Builder<Object>)builder).maxResultsPerPage);
        }
        this.helpHandler = this.initShim.helpHandler();
        this.commandFilter = this.initShim.commandFilter();
        this.descriptionDecorator = this.initShim.descriptionDecorator();
        this.messageProvider = this.initShim.messageProvider();
        this.colors = this.initShim.colors();
        this.headerFooterLength = this.initShim.headerFooterLength();
        this.maxResultsPerPage = this.initShim.maxResultsPerPage();
        this.initShim = null;
    }
    
    private ImmutableMinecraftHelp(final ImmutableMinecraftHelp<C> original, final CommandManager<C> commandManager, final AudienceProvider<C> audienceProvider, final String commandPrefix, final CommandPredicate<C> commandFilter, final DescriptionDecorator<C> descriptionDecorator, final Map<String, String> messages, final MessageProvider<C> messageProvider, final HelpColors colors, final int headerFooterLength, final int maxResultsPerPage) {
        this.initShim = new InitShim();
        this.commandManager = commandManager;
        this.audienceProvider = audienceProvider;
        this.commandPrefix = commandPrefix;
        this.initShim.commandFilter(commandFilter);
        this.initShim.descriptionDecorator(descriptionDecorator);
        this.messages = messages;
        this.initShim.messageProvider(messageProvider);
        this.initShim.colors(colors);
        this.initShim.headerFooterLength(headerFooterLength);
        this.initShim.maxResultsPerPage(maxResultsPerPage);
        this.helpHandler = this.initShim.helpHandler();
        this.commandFilter = this.initShim.commandFilter();
        this.descriptionDecorator = this.initShim.descriptionDecorator();
        this.messageProvider = this.initShim.messageProvider();
        this.colors = this.initShim.colors();
        this.headerFooterLength = this.initShim.headerFooterLength();
        this.maxResultsPerPage = this.initShim.maxResultsPerPage();
        this.initShim = null;
    }
    
    @Override
    public CommandManager<C> commandManager() {
        return this.commandManager;
    }
    
    @Override
    public AudienceProvider<C> audienceProvider() {
        return this.audienceProvider;
    }
    
    @Override
    public String commandPrefix() {
        return this.commandPrefix;
    }
    
    @Override
    public HelpHandler<C> helpHandler() {
        final InitShim shim = this.initShim;
        return (shim != null) ? shim.helpHandler() : this.helpHandler;
    }
    
    @Override
    public CommandPredicate<C> commandFilter() {
        final InitShim shim = this.initShim;
        return (shim != null) ? shim.commandFilter() : this.commandFilter;
    }
    
    @Override
    public DescriptionDecorator<C> descriptionDecorator() {
        final InitShim shim = this.initShim;
        return (shim != null) ? shim.descriptionDecorator() : this.descriptionDecorator;
    }
    
    @Override
    public Map<String, String> messages() {
        return this.messages;
    }
    
    @Override
    public MessageProvider<C> messageProvider() {
        final InitShim shim = this.initShim;
        return (shim != null) ? shim.messageProvider() : this.messageProvider;
    }
    
    @Override
    public HelpColors colors() {
        final InitShim shim = this.initShim;
        return (shim != null) ? shim.colors() : this.colors;
    }
    
    @Override
    public int headerFooterLength() {
        final InitShim shim = this.initShim;
        return (shim != null) ? shim.headerFooterLength() : this.headerFooterLength;
    }
    
    @Override
    public int maxResultsPerPage() {
        final InitShim shim = this.initShim;
        return (shim != null) ? shim.maxResultsPerPage() : this.maxResultsPerPage;
    }
    
    public final ImmutableMinecraftHelp<C> withCommandManager(final CommandManager<C> value) {
        if (this.commandManager == value) {
            return this;
        }
        final CommandManager<C> newValue = Objects.requireNonNull(value, "commandManager");
        return new ImmutableMinecraftHelp<C>(this, newValue, this.audienceProvider, this.commandPrefix, this.commandFilter, this.descriptionDecorator, this.messages, this.messageProvider, this.colors, this.headerFooterLength, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withAudienceProvider(final AudienceProvider<C> value) {
        if (this.audienceProvider == value) {
            return this;
        }
        final AudienceProvider<C> newValue = Objects.requireNonNull(value, "audienceProvider");
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, newValue, this.commandPrefix, this.commandFilter, this.descriptionDecorator, this.messages, this.messageProvider, this.colors, this.headerFooterLength, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withCommandPrefix(final String value) {
        final String newValue = Objects.requireNonNull(value, "commandPrefix");
        if (this.commandPrefix.equals(newValue)) {
            return this;
        }
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, this.audienceProvider, newValue, this.commandFilter, this.descriptionDecorator, this.messages, this.messageProvider, this.colors, this.headerFooterLength, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withCommandFilter(final CommandPredicate<C> value) {
        if (this.commandFilter == value) {
            return this;
        }
        final CommandPredicate<C> newValue = Objects.requireNonNull(value, "commandFilter");
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, this.audienceProvider, this.commandPrefix, newValue, this.descriptionDecorator, this.messages, this.messageProvider, this.colors, this.headerFooterLength, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withDescriptionDecorator(final DescriptionDecorator<C> value) {
        if (this.descriptionDecorator == value) {
            return this;
        }
        final DescriptionDecorator<C> newValue = Objects.requireNonNull(value, "descriptionDecorator");
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, this.audienceProvider, this.commandPrefix, this.commandFilter, newValue, this.messages, this.messageProvider, this.colors, this.headerFooterLength, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withMessages(final Map<String, ? extends String> entries) {
        if (this.messages == entries) {
            return this;
        }
        final Map<String, String> newValue = createUnmodifiableMap(true, false, (Map<? extends String, ? extends String>)entries);
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, this.audienceProvider, this.commandPrefix, this.commandFilter, this.descriptionDecorator, newValue, this.messageProvider, this.colors, this.headerFooterLength, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withMessageProvider(final MessageProvider<C> value) {
        if (this.messageProvider == value) {
            return this;
        }
        final MessageProvider<C> newValue = Objects.requireNonNull(value, "messageProvider");
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, this.audienceProvider, this.commandPrefix, this.commandFilter, this.descriptionDecorator, this.messages, newValue, this.colors, this.headerFooterLength, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withColors(final HelpColors value) {
        if (this.colors == value) {
            return this;
        }
        final HelpColors newValue = Objects.requireNonNull(value, "colors");
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, this.audienceProvider, this.commandPrefix, this.commandFilter, this.descriptionDecorator, this.messages, this.messageProvider, newValue, this.headerFooterLength, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withHeaderFooterLength(final int value) {
        if (this.headerFooterLength == value) {
            return this;
        }
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, this.audienceProvider, this.commandPrefix, this.commandFilter, this.descriptionDecorator, this.messages, this.messageProvider, this.colors, value, this.maxResultsPerPage);
    }
    
    public final ImmutableMinecraftHelp<C> withMaxResultsPerPage(final int value) {
        if (this.maxResultsPerPage == value) {
            return this;
        }
        return new ImmutableMinecraftHelp<C>(this, this.commandManager, this.audienceProvider, this.commandPrefix, this.commandFilter, this.descriptionDecorator, this.messages, this.messageProvider, this.colors, this.headerFooterLength, value);
    }
    
    @Override
    public boolean equals(final Object another) {
        return this == another || (another instanceof ImmutableMinecraftHelp && this.equalTo(0, (ImmutableMinecraftHelp<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final ImmutableMinecraftHelp<?> another) {
        return this.commandManager.equals(another.commandManager) && this.audienceProvider.equals(another.audienceProvider) && this.commandPrefix.equals(another.commandPrefix) && this.helpHandler.equals(another.helpHandler) && this.commandFilter.equals(another.commandFilter) && this.descriptionDecorator.equals(another.descriptionDecorator) && this.messages.equals(another.messages) && this.messageProvider.equals(another.messageProvider) && this.colors.equals(another.colors) && this.headerFooterLength == another.headerFooterLength && this.maxResultsPerPage == another.maxResultsPerPage;
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.commandManager.hashCode();
        h += (h << 5) + this.audienceProvider.hashCode();
        h += (h << 5) + this.commandPrefix.hashCode();
        h += (h << 5) + this.helpHandler.hashCode();
        h += (h << 5) + this.commandFilter.hashCode();
        h += (h << 5) + this.descriptionDecorator.hashCode();
        h += (h << 5) + this.messages.hashCode();
        h += (h << 5) + this.messageProvider.hashCode();
        h += (h << 5) + this.colors.hashCode();
        h += (h << 5) + this.headerFooterLength;
        h += (h << 5) + this.maxResultsPerPage;
        return h;
    }
    
    @Override
    public String toString() {
        return "MinecraftHelp{commandManager=" + this.commandManager + ", audienceProvider=" + this.audienceProvider + ", commandPrefix=" + this.commandPrefix + ", helpHandler=" + this.helpHandler + ", commandFilter=" + this.commandFilter + ", descriptionDecorator=" + this.descriptionDecorator + ", messages=" + this.messages + ", messageProvider=" + this.messageProvider + ", colors=" + this.colors + ", headerFooterLength=" + this.headerFooterLength + ", maxResultsPerPage=" + this.maxResultsPerPage + "}";
    }
    
    public static <C> ImmutableMinecraftHelp<C> of(final CommandManager<C> commandManager, final AudienceProvider<C> audienceProvider, final String commandPrefix, final CommandPredicate<C> commandFilter, final DescriptionDecorator<C> descriptionDecorator, final Map<String, ? extends String> messages, final MessageProvider<C> messageProvider, final HelpColors colors, final int headerFooterLength, final int maxResultsPerPage) {
        return new ImmutableMinecraftHelp<C>(commandManager, audienceProvider, commandPrefix, commandFilter, descriptionDecorator, messages, messageProvider, colors, headerFooterLength, maxResultsPerPage);
    }
    
    public static <C> ImmutableMinecraftHelp<C> copyOf(final MinecraftHelp<C> instance) {
        if (instance instanceof ImmutableMinecraftHelp) {
            return (ImmutableMinecraftHelp)instance;
        }
        return ((Builder)builder()).commandManager(instance.commandManager()).audienceProvider(instance.audienceProvider()).commandPrefix(instance.commandPrefix()).commandFilter(instance.commandFilter()).descriptionDecorator(instance.descriptionDecorator()).messages((Map<String, ? extends String>)instance.messages()).messageProvider(instance.messageProvider()).colors(instance.colors()).headerFooterLength(instance.headerFooterLength()).maxResultsPerPage(instance.maxResultsPerPage()).build();
    }
    
    public static <C> CommandManagerBuildStage<C> builder() {
        return new Builder<C>();
    }
    
    private static <K, V> Map<K, V> createUnmodifiableMap(final boolean checkNulls, final boolean skipNulls, final Map<? extends K, ? extends V> map) {
        switch (map.size()) {
            case 0: {
                return Collections.emptyMap();
            }
            case 1: {
                final Map.Entry<? extends K, ? extends V> e = map.entrySet().iterator().next();
                final K k = (K)e.getKey();
                final V v = (V)e.getValue();
                if (checkNulls) {
                    Objects.requireNonNull(k, "key");
                    final V obj;
                    Objects.requireNonNull(obj, ((obj = v) == null) ? ("value for key: " + k) : null);
                }
                if (skipNulls && (k == null || v == null)) {
                    return Collections.emptyMap();
                }
                return Collections.singletonMap(k, v);
            }
            default: {
                final Map<K, V> linkedMap = new LinkedHashMap<K, V>(map.size() * 4 / 3 + 1);
                if (skipNulls || checkNulls) {
                    for (final Map.Entry<? extends K, ? extends V> e2 : map.entrySet()) {
                        final K i = (K)e2.getKey();
                        final V v2 = (V)e2.getValue();
                        if (skipNulls) {
                            if (i == null) {
                                continue;
                            }
                            if (v2 == null) {
                                continue;
                            }
                        }
                        else if (checkNulls) {
                            Objects.requireNonNull(i, "key");
                            final V obj2;
                            Objects.requireNonNull(obj2, ((obj2 = v2) == null) ? ("value for key: " + i) : null);
                        }
                        linkedMap.put(i, v2);
                    }
                }
                else {
                    linkedMap.putAll(map);
                }
                return Collections.unmodifiableMap((Map<? extends K, ? extends V>)linkedMap);
            }
        }
    }
    
    @Generated(from = "MinecraftHelp", generator = "Immutables")
    private final class InitShim
    {
        private byte helpHandlerBuildStage;
        private HelpHandler<C> helpHandler;
        private byte commandFilterBuildStage;
        private CommandPredicate<C> commandFilter;
        private byte descriptionDecoratorBuildStage;
        private DescriptionDecorator<C> descriptionDecorator;
        private byte messageProviderBuildStage;
        private MessageProvider<C> messageProvider;
        private byte colorsBuildStage;
        private HelpColors colors;
        private byte headerFooterLengthBuildStage;
        private int headerFooterLength;
        private byte maxResultsPerPageBuildStage;
        private int maxResultsPerPage;
        
        private InitShim() {
            this.helpHandlerBuildStage = 0;
            this.commandFilterBuildStage = 0;
            this.descriptionDecoratorBuildStage = 0;
            this.messageProviderBuildStage = 0;
            this.colorsBuildStage = 0;
            this.headerFooterLengthBuildStage = 0;
            this.maxResultsPerPageBuildStage = 0;
        }
        
        HelpHandler<C> helpHandler() {
            if (this.helpHandlerBuildStage == -1) {
                throw new IllegalStateException(this.formatInitCycleMessage());
            }
            if (this.helpHandlerBuildStage == 0) {
                this.helpHandlerBuildStage = -1;
                this.helpHandler = Objects.requireNonNull(MinecraftHelp.this.helpHandler(), "helpHandler");
                this.helpHandlerBuildStage = 1;
            }
            return this.helpHandler;
        }
        
        CommandPredicate<C> commandFilter() {
            if (this.commandFilterBuildStage == -1) {
                throw new IllegalStateException(this.formatInitCycleMessage());
            }
            if (this.commandFilterBuildStage == 0) {
                this.commandFilterBuildStage = -1;
                this.commandFilter = Objects.requireNonNull(MinecraftHelp.this.commandFilter(), "commandFilter");
                this.commandFilterBuildStage = 1;
            }
            return this.commandFilter;
        }
        
        void commandFilter(final CommandPredicate<C> commandFilter) {
            this.commandFilter = commandFilter;
            this.commandFilterBuildStage = 1;
        }
        
        DescriptionDecorator<C> descriptionDecorator() {
            if (this.descriptionDecoratorBuildStage == -1) {
                throw new IllegalStateException(this.formatInitCycleMessage());
            }
            if (this.descriptionDecoratorBuildStage == 0) {
                this.descriptionDecoratorBuildStage = -1;
                this.descriptionDecorator = Objects.requireNonNull(MinecraftHelp.this.descriptionDecorator(), "descriptionDecorator");
                this.descriptionDecoratorBuildStage = 1;
            }
            return this.descriptionDecorator;
        }
        
        void descriptionDecorator(final DescriptionDecorator<C> descriptionDecorator) {
            this.descriptionDecorator = descriptionDecorator;
            this.descriptionDecoratorBuildStage = 1;
        }
        
        MessageProvider<C> messageProvider() {
            if (this.messageProviderBuildStage == -1) {
                throw new IllegalStateException(this.formatInitCycleMessage());
            }
            if (this.messageProviderBuildStage == 0) {
                this.messageProviderBuildStage = -1;
                this.messageProvider = Objects.requireNonNull(MinecraftHelp.this.messageProvider(), "messageProvider");
                this.messageProviderBuildStage = 1;
            }
            return this.messageProvider;
        }
        
        void messageProvider(final MessageProvider<C> messageProvider) {
            this.messageProvider = messageProvider;
            this.messageProviderBuildStage = 1;
        }
        
        HelpColors colors() {
            if (this.colorsBuildStage == -1) {
                throw new IllegalStateException(this.formatInitCycleMessage());
            }
            if (this.colorsBuildStage == 0) {
                this.colorsBuildStage = -1;
                this.colors = Objects.requireNonNull(MinecraftHelp.this.colors(), "colors");
                this.colorsBuildStage = 1;
            }
            return this.colors;
        }
        
        void colors(final HelpColors colors) {
            this.colors = colors;
            this.colorsBuildStage = 1;
        }
        
        int headerFooterLength() {
            if (this.headerFooterLengthBuildStage == -1) {
                throw new IllegalStateException(this.formatInitCycleMessage());
            }
            if (this.headerFooterLengthBuildStage == 0) {
                this.headerFooterLengthBuildStage = -1;
                this.headerFooterLength = MinecraftHelp.this.headerFooterLength();
                this.headerFooterLengthBuildStage = 1;
            }
            return this.headerFooterLength;
        }
        
        void headerFooterLength(final int headerFooterLength) {
            this.headerFooterLength = headerFooterLength;
            this.headerFooterLengthBuildStage = 1;
        }
        
        int maxResultsPerPage() {
            if (this.maxResultsPerPageBuildStage == -1) {
                throw new IllegalStateException(this.formatInitCycleMessage());
            }
            if (this.maxResultsPerPageBuildStage == 0) {
                this.maxResultsPerPageBuildStage = -1;
                this.maxResultsPerPage = MinecraftHelp.this.maxResultsPerPage();
                this.maxResultsPerPageBuildStage = 1;
            }
            return this.maxResultsPerPage;
        }
        
        void maxResultsPerPage(final int maxResultsPerPage) {
            this.maxResultsPerPage = maxResultsPerPage;
            this.maxResultsPerPageBuildStage = 1;
        }
        
        private String formatInitCycleMessage() {
            final List<String> attributes = new ArrayList<String>();
            if (this.helpHandlerBuildStage == -1) {
                attributes.add("helpHandler");
            }
            if (this.commandFilterBuildStage == -1) {
                attributes.add("commandFilter");
            }
            if (this.descriptionDecoratorBuildStage == -1) {
                attributes.add("descriptionDecorator");
            }
            if (this.messageProviderBuildStage == -1) {
                attributes.add("messageProvider");
            }
            if (this.colorsBuildStage == -1) {
                attributes.add("colors");
            }
            if (this.headerFooterLengthBuildStage == -1) {
                attributes.add("headerFooterLength");
            }
            if (this.maxResultsPerPageBuildStage == -1) {
                attributes.add("maxResultsPerPage");
            }
            return "Cannot build MinecraftHelp, attribute initializers form cycle " + attributes;
        }
    }
    
    @Generated(from = "MinecraftHelp", generator = "Immutables")
    public static final class Builder<C> implements CommandManagerBuildStage<C>, AudienceProviderBuildStage<C>, CommandPrefixBuildStage<C>, BuildFinal<C>
    {
        private static final long INIT_BIT_COMMAND_MANAGER = 1L;
        private static final long INIT_BIT_AUDIENCE_PROVIDER = 2L;
        private static final long INIT_BIT_COMMAND_PREFIX = 4L;
        private static final long OPT_BIT_COMMAND_FILTER = 1L;
        private static final long OPT_BIT_DESCRIPTION_DECORATOR = 2L;
        private static final long OPT_BIT_MESSAGE_PROVIDER = 4L;
        private static final long OPT_BIT_COLORS = 8L;
        private static final long OPT_BIT_HEADER_FOOTER_LENGTH = 16L;
        private static final long OPT_BIT_MAX_RESULTS_PER_PAGE = 32L;
        private long initBits;
        private long optBits;
        private CommandManager<C> commandManager;
        private AudienceProvider<C> audienceProvider;
        private String commandPrefix;
        private CommandPredicate<C> commandFilter;
        private DescriptionDecorator<C> descriptionDecorator;
        private final Map<String, String> messages;
        private MessageProvider<C> messageProvider;
        private HelpColors colors;
        private int headerFooterLength;
        private int maxResultsPerPage;
        
        private Builder() {
            this.initBits = 7L;
            this.messages = new LinkedHashMap<String, String>();
        }
        
        @Override
        public final Builder<C> commandManager(final CommandManager<C> commandManager) {
            checkNotIsSet(this.commandManagerIsSet(), "commandManager");
            this.commandManager = Objects.requireNonNull(commandManager, "commandManager");
            this.initBits &= 0xFFFFFFFFFFFFFFFEL;
            return this;
        }
        
        @Override
        public final Builder<C> audienceProvider(final AudienceProvider<C> audienceProvider) {
            checkNotIsSet(this.audienceProviderIsSet(), "audienceProvider");
            this.audienceProvider = Objects.requireNonNull(audienceProvider, "audienceProvider");
            this.initBits &= 0xFFFFFFFFFFFFFFFDL;
            return this;
        }
        
        @Override
        public final Builder<C> commandPrefix(final String commandPrefix) {
            checkNotIsSet(this.commandPrefixIsSet(), "commandPrefix");
            this.commandPrefix = Objects.requireNonNull(commandPrefix, "commandPrefix");
            this.initBits &= 0xFFFFFFFFFFFFFFFBL;
            return this;
        }
        
        @Override
        public final Builder<C> commandFilter(final CommandPredicate<C> commandFilter) {
            checkNotIsSet(this.commandFilterIsSet(), "commandFilter");
            this.commandFilter = Objects.requireNonNull(commandFilter, "commandFilter");
            this.optBits |= 0x1L;
            return this;
        }
        
        @Override
        public final Builder<C> descriptionDecorator(final DescriptionDecorator<C> descriptionDecorator) {
            checkNotIsSet(this.descriptionDecoratorIsSet(), "descriptionDecorator");
            this.descriptionDecorator = Objects.requireNonNull(descriptionDecorator, "descriptionDecorator");
            this.optBits |= 0x2L;
            return this;
        }
        
        @Override
        public final Builder<C> messages(final String key, final String value) {
            this.messages.put(Objects.requireNonNull(key, "messages key"), Objects.requireNonNull(value, (value == null) ? ("messages value for key: " + key) : null));
            return this;
        }
        
        @Override
        public final Builder<C> messages(final Map.Entry<String, ? extends String> entry) {
            final String k = entry.getKey();
            final String v = (String)entry.getValue();
            this.messages.put(Objects.requireNonNull(k, "messages key"), Objects.requireNonNull(v, (v == null) ? ("messages value for key: " + k) : null));
            return this;
        }
        
        @Override
        public final Builder<C> messages(final Map<String, ? extends String> entries) {
            for (final Map.Entry<String, ? extends String> e : entries.entrySet()) {
                final String k = e.getKey();
                final String v = (String)e.getValue();
                final String obj;
                this.messages.put(Objects.requireNonNull(k, "messages key"), Objects.requireNonNull(obj, ((obj = v) == null) ? ("messages value for key: " + k) : null));
            }
            return this;
        }
        
        @Override
        public final Builder<C> messageProvider(final MessageProvider<C> messageProvider) {
            checkNotIsSet(this.messageProviderIsSet(), "messageProvider");
            this.messageProvider = Objects.requireNonNull(messageProvider, "messageProvider");
            this.optBits |= 0x4L;
            return this;
        }
        
        @Override
        public final Builder<C> colors(final HelpColors colors) {
            checkNotIsSet(this.colorsIsSet(), "colors");
            this.colors = Objects.requireNonNull(colors, "colors");
            this.optBits |= 0x8L;
            return this;
        }
        
        @Override
        public final Builder<C> headerFooterLength(final int headerFooterLength) {
            checkNotIsSet(this.headerFooterLengthIsSet(), "headerFooterLength");
            this.headerFooterLength = headerFooterLength;
            this.optBits |= 0x10L;
            return this;
        }
        
        @Override
        public final Builder<C> maxResultsPerPage(final int maxResultsPerPage) {
            checkNotIsSet(this.maxResultsPerPageIsSet(), "maxResultsPerPage");
            this.maxResultsPerPage = maxResultsPerPage;
            this.optBits |= 0x20L;
            return this;
        }
        
        @Override
        public ImmutableMinecraftHelp<C> build() {
            this.checkRequiredAttributes();
            return new ImmutableMinecraftHelp<C>(this, null);
        }
        
        private boolean commandFilterIsSet() {
            return (this.optBits & 0x1L) != 0x0L;
        }
        
        private boolean descriptionDecoratorIsSet() {
            return (this.optBits & 0x2L) != 0x0L;
        }
        
        private boolean messageProviderIsSet() {
            return (this.optBits & 0x4L) != 0x0L;
        }
        
        private boolean colorsIsSet() {
            return (this.optBits & 0x8L) != 0x0L;
        }
        
        private boolean headerFooterLengthIsSet() {
            return (this.optBits & 0x10L) != 0x0L;
        }
        
        private boolean maxResultsPerPageIsSet() {
            return (this.optBits & 0x20L) != 0x0L;
        }
        
        private boolean commandManagerIsSet() {
            return (this.initBits & 0x1L) == 0x0L;
        }
        
        private boolean audienceProviderIsSet() {
            return (this.initBits & 0x2L) == 0x0L;
        }
        
        private boolean commandPrefixIsSet() {
            return (this.initBits & 0x4L) == 0x0L;
        }
        
        private static void checkNotIsSet(final boolean isSet, final String name) {
            if (isSet) {
                throw new IllegalStateException("Builder of MinecraftHelp is strict, attribute is already set: ".concat(name));
            }
        }
        
        private void checkRequiredAttributes() {
            if (this.initBits != 0L) {
                throw new IllegalStateException(this.formatRequiredAttributesMessage());
            }
        }
        
        private String formatRequiredAttributesMessage() {
            final List<String> attributes = new ArrayList<String>();
            if (!this.commandManagerIsSet()) {
                attributes.add("commandManager");
            }
            if (!this.audienceProviderIsSet()) {
                attributes.add("audienceProvider");
            }
            if (!this.commandPrefixIsSet()) {
                attributes.add("commandPrefix");
            }
            return "Cannot build MinecraftHelp, some of required attributes are not set " + attributes;
        }
    }
    
    @Generated(from = "MinecraftHelp", generator = "Immutables")
    public interface AudienceProviderBuildStage<C>
    {
        CommandPrefixBuildStage<C> audienceProvider(final AudienceProvider<C> audienceProvider);
    }
    
    @Generated(from = "MinecraftHelp", generator = "Immutables")
    public interface CommandPrefixBuildStage<C>
    {
        BuildFinal<C> commandPrefix(final String commandPrefix);
    }
    
    @Generated(from = "MinecraftHelp", generator = "Immutables")
    public interface BuildFinal<C>
    {
        BuildFinal<C> commandFilter(final CommandPredicate<C> commandFilter);
        
        BuildFinal<C> descriptionDecorator(final DescriptionDecorator<C> descriptionDecorator);
        
        BuildFinal<C> messages(final String key, final String value);
        
        BuildFinal<C> messages(final Map.Entry<String, ? extends String> entry);
        
        BuildFinal<C> messages(final Map<String, ? extends String> entries);
        
        BuildFinal<C> messageProvider(final MessageProvider<C> messageProvider);
        
        BuildFinal<C> colors(final HelpColors colors);
        
        BuildFinal<C> headerFooterLength(final int headerFooterLength);
        
        BuildFinal<C> maxResultsPerPage(final int maxResultsPerPage);
        
        ImmutableMinecraftHelp<C> build();
    }
    
    @Generated(from = "MinecraftHelp", generator = "Immutables")
    public interface CommandManagerBuildStage<C>
    {
        AudienceProviderBuildStage<C> commandManager(final CommandManager<C> commandManager);
    }
}
