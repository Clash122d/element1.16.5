// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentBuilder;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import java.util.regex.MatchResult;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import java.util.stream.Collector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption.ComponentCaptionFormatter;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionRegistry;
import java.util.LinkedHashMap;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextDecoration;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import java.util.List;
import java.util.function.Consumer;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.CommandEntry;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.ClickEvent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEventSource;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.LinearComponents;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentBuilderApplicable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.VerboseCommandResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.MultipleCommandResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.IndexCommandResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result.HelpQueryResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpQuery;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.StringUtils;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.CommandPredicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpHandler;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import java.util.function.Function;
import java.util.stream.Collectors;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionProvider;
import java.util.Map;
import java.util.regex.Pattern;
import org.immutables.value.Value;

@Value.Immutable
public abstract class MinecraftHelp<C>
{
    public static final int DEFAULT_HEADER_FOOTER_LENGTH = 46;
    public static final int DEFAULT_MAX_RESULTS_PER_PAGE = 6;
    public static final HelpColors DEFAULT_HELP_COLORS;
    public static final String MESSAGE_HELP_TITLE = "help";
    public static final String MESSAGE_COMMAND = "command";
    public static final String MESSAGE_DESCRIPTION = "description";
    public static final String MESSAGE_NO_DESCRIPTION = "no_description";
    public static final String MESSAGE_ARGUMENTS = "arguments";
    public static final String MESSAGE_OPTIONAL = "optional";
    public static final String MESSAGE_SHOWING_RESULTS_FOR_QUERY = "showing_results_for_query";
    public static final String MESSAGE_NO_RESULTS_FOR_QUERY = "no_results_for_query";
    public static final String MESSAGE_AVAILABLE_COMMANDS = "available_commands";
    public static final String MESSAGE_CLICK_TO_SHOW_HELP = "click_to_show_help";
    public static final String MESSAGE_PAGE_OUT_OF_RANGE = "page_out_of_range";
    public static final String MESSAGE_CLICK_FOR_NEXT_PAGE = "click_for_next_page";
    public static final String MESSAGE_CLICK_FOR_PREVIOUS_PAGE = "click_for_previous_page";
    private static final Pattern STRING_PLACEHOLDER_PATTERN;
    private static final Map<String, String> DEFAULT_MESSAGES;
    
    public static <C> CaptionProvider<C> defaultCaptionsProvider() {
        return (CaptionProvider<C>)CaptionProvider.constantProvider().putAllCaptions(MinecraftHelp.DEFAULT_MESSAGES.entrySet().stream().map(e -> Pair.of(Caption.of("help.minecraft." + e.getKey()), (Object)e.getValue())).collect(Collectors.toMap((Function<? super Object, ? extends Caption>)Pair::first, (Function<? super Object, ? extends String>)Pair::second))).build();
    }
    
    @API(status = API.Status.STABLE, since = "1.5.0")
    public static <C extends Audience> MinecraftHelp<C> createNative(final String commandPrefix, final CommandManager<C> commandManager) {
        return ImmutableMinecraftHelp.builder().commandManager(commandManager).audienceProvider(AudienceProvider.nativeAudience()).commandPrefix(commandPrefix).build();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> MinecraftHelp<C> create(final String commandPrefix, final CommandManager<C> commandManager, final AudienceProvider<C> audienceProvider) {
        return ImmutableMinecraftHelp.builder().commandManager(commandManager).audienceProvider(audienceProvider).commandPrefix(commandPrefix).build();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ImmutableMinecraftHelp.CommandManagerBuildStage<C> builder() {
        return ImmutableMinecraftHelp.builder();
    }
    
    MinecraftHelp() {
    }
    
    public abstract CommandManager<C> commandManager();
    
    public abstract AudienceProvider<C> audienceProvider();
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public abstract String commandPrefix();
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Value.Derived
    public HelpHandler<C> helpHandler() {
        return this.commandManager().createHelpHandler(this.commandFilter());
    }
    
    public Audience audience(final C sender) {
        return this.audienceProvider().apply(sender);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Value.Default
    public CommandPredicate<C> commandFilter() {
        return CommandPredicate.acceptAll();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Value.Default
    public DescriptionDecorator<C> descriptionDecorator() {
        return DescriptionDecorator.text();
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public abstract Map<String, String> messages();
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Value.Default
    public MessageProvider<C> messageProvider() {
        return (sender, key, args) -> {
            final String message = this.messageOrDefault(key);
            if (args.isEmpty()) {
                return Component.text(message);
            }
            else {
                return Component.text(StringUtils.replaceAll(message, MinecraftHelp.STRING_PLACEHOLDER_PATTERN, matchResult -> args.get(matchResult.group(1))));
            }
        };
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Value.Default
    public HelpColors colors() {
        return MinecraftHelp.DEFAULT_HELP_COLORS;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Value.Default
    public int headerFooterLength() {
        return 46;
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @Value.Default
    public int maxResultsPerPage() {
        return 6;
    }
    
    protected final String messageOrDefault(final String key) {
        return this.messages().getOrDefault(key, MinecraftHelp.DEFAULT_MESSAGES.get(key));
    }
    
    public void queryCommands(final String rawQuery, final C recipient) {
        final String[] splitQuery = rawQuery.split(" ");
        int page;
        String query;
        try {
            final String pageText = splitQuery[splitQuery.length - 1];
            page = Integer.parseInt(pageText);
            query = rawQuery.substring(0, Math.max(rawQuery.lastIndexOf(pageText) - 1, 0));
        }
        catch (final NumberFormatException e) {
            page = 1;
            query = rawQuery;
        }
        final Audience audience = this.audience(recipient);
        this.printTopic(recipient, query, page, this.helpHandler().query(HelpQuery.of(recipient, query)));
    }
    
    private void printTopic(final C sender, final String query, final int page, final HelpQueryResult<C> helpTopic) {
        if (helpTopic instanceof IndexCommandResult) {
            this.printIndexHelpTopic(sender, query, page, (IndexCommandResult)helpTopic);
        }
        else if (helpTopic instanceof MultipleCommandResult) {
            this.printMultiHelpTopic(sender, query, page, (MultipleCommandResult)helpTopic);
        }
        else {
            if (!(helpTopic instanceof VerboseCommandResult)) {
                throw new IllegalArgumentException("Unknown help topic type");
            }
            this.printVerboseHelpTopic(sender, query, (VerboseCommandResult)helpTopic);
        }
    }
    
    private void printNoResults(final C sender, final String query) {
        final Audience audience = this.audience(sender);
        audience.sendMessage(this.basicHeader(sender));
        audience.sendMessage(LinearComponents.linear(this.messageProvider().provide(sender, "no_results_for_query").color(this.colors().text()), Component.text(": \"", this.colors().text()), this.highlight(Component.text("/" + query, this.colors().highlight())), Component.text("\"", this.colors().text())));
        audience.sendMessage(this.footer(sender));
    }
    
    private void printIndexHelpTopic(final C sender, final String query, final int page, final IndexCommandResult<C> helpTopic) {
        if (helpTopic.isEmpty()) {
            this.printNoResults(sender, query);
            return;
        }
        final Audience audience = this.audience(sender);
        final List<Component> render = new Pagination<CommandEntry<C>>((currentPage, maxPages) -> {
            final List<Component> header = new ArrayList<Component>();
            header.add(this.paginatedHeader(sender, currentPage, maxPages));
            header.add(this.showingResults(sender, query));
            header.add(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(this.lastBranch())).append(Component.space())).append(this.messageProvider().provide((C)sender, "available_commands").color(this.colors().text()))).append(Component.text(":", this.colors().text()))).build());
            return header;
        }, (helpEntry, isLastOfPage) -> {
            final CommandDescription commandDescription = helpEntry.command().commandDescription();
            Component description;
            if (commandDescription.description() instanceof RichDescription) {
                description = ((RichDescription)commandDescription.description()).contents();
            }
            else if (commandDescription.isEmpty()) {
                description = this.messageProvider().provide((C)sender, "click_to_show_help");
            }
            else {
                description = this.descriptionDecorator().decorate((C)sender, commandDescription.description().textDescription());
            }
            final boolean lastBranch = isLastOfPage || helpTopic.entries().indexOf(helpEntry) == helpTopic.entries().size() - 1;
            return ((ComponentBuilder<Object, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("   "))).append(lastBranch ? this.lastBranch() : this.branch())).append(this.highlight(Component.text(String.format(" /%s", helpEntry.syntax()), this.colors().highlight())).hoverEvent((HoverEventSource<?>)description.color(this.colors().text())).clickEvent(ClickEvent.runCommand(this.commandPrefix() + " " + helpEntry.syntax())))).build();
        }, (currentPage, maxPages) -> this.paginatedFooter(sender, currentPage, maxPages, query), (attemptedPage, maxPages) -> this.pageOutOfRange(sender, attemptedPage, maxPages)).render(helpTopic.entries(), page, this.maxResultsPerPage());
        final Audience obj = audience;
        Objects.requireNonNull(obj);
        render.forEach(obj::sendMessage);
    }
    
    private void printMultiHelpTopic(final C sender, final String query, final int page, final MultipleCommandResult<C> helpTopic) {
        if (helpTopic.childSuggestions().isEmpty()) {
            this.printNoResults(sender, query);
            return;
        }
        final Audience audience = this.audience(sender);
        final int headerIndentation = helpTopic.longestPath().length();
        final List<Component> render = new Pagination<String>((currentPage, maxPages) -> {
            final List<Component> header = new ArrayList<Component>();
            header.add(this.paginatedHeader(sender, currentPage, maxPages));
            header.add(this.showingResults(sender, query));
            header.add(this.lastBranch().append(this.highlight(Component.text(" /" + helpTopic.longestPath(), this.colors().highlight()))));
            return header;
        }, (suggestion, isLastOfPage) -> {
            final boolean lastBranch = isLastOfPage || helpTopic.childSuggestions().indexOf(suggestion) == helpTopic.childSuggestions().size() - 1;
            return ComponentHelper.repeat(Component.space(), headerIndentation).append(lastBranch ? this.lastBranch() : this.branch()).append(this.highlight(Component.text(" /" + suggestion, this.colors().highlight())).hoverEvent((HoverEventSource<?>)this.messageProvider().provide((C)sender, "click_to_show_help").color(this.colors().text())).clickEvent(ClickEvent.runCommand(this.commandPrefix() + " " + suggestion)));
        }, (currentPage, maxPages) -> this.paginatedFooter(sender, currentPage, maxPages, query), (attemptedPage, maxPages) -> this.pageOutOfRange(sender, attemptedPage, maxPages)).render(helpTopic.childSuggestions(), page, this.maxResultsPerPage());
        final Audience obj = audience;
        Objects.requireNonNull(obj);
        render.forEach(obj::sendMessage);
    }
    
    private void printVerboseHelpTopic(final C sender, final String query, final VerboseCommandResult<C> helpTopic) {
        final Audience audience = this.audience(sender);
        audience.sendMessage(this.basicHeader(sender));
        audience.sendMessage(this.showingResults(sender, query));
        final String command = this.commandManager().commandSyntaxFormatter().apply(sender, helpTopic.entry().command().components(), null);
        audience.sendMessage(((ComponentBuilder<C, ComponentLike>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(this.lastBranch())).append(Component.space())).append(this.messageProvider().provide(sender, "command").color(this.colors().primary()))).append(Component.text(": ", this.colors().primary()))).append(this.highlight(Component.text("/" + command, this.colors().highlight()))));
        final Description commandDescription = helpTopic.entry().command().commandDescription().verboseDescription();
        Component topicDescription;
        if (commandDescription instanceof RichDescription) {
            topicDescription = ((RichDescription)commandDescription).contents();
        }
        else if (commandDescription.isEmpty()) {
            topicDescription = this.messageProvider().provide(sender, "no_description");
        }
        else {
            topicDescription = this.descriptionDecorator().decorate(sender, commandDescription.textDescription());
        }
        final boolean hasArguments = helpTopic.entry().command().components().size() > 1;
        audience.sendMessage(((ComponentBuilder<C, ComponentLike>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("   "))).append(hasArguments ? this.branch() : this.lastBranch())).append(Component.space())).append(this.messageProvider().provide(sender, "description").color(this.colors().primary()))).append(Component.text(": ", this.colors().primary()))).append(topicDescription.color(this.colors().text())));
        if (hasArguments) {
            audience.sendMessage(((ComponentBuilder<C, ComponentLike>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("   "))).append(this.lastBranch())).append(Component.space())).append(this.messageProvider().provide(sender, "arguments").color(this.colors().primary()))).append(Component.text(":", this.colors().primary())));
            final Iterator<CommandComponent<C>> iterator = helpTopic.entry().command().components().iterator();
            iterator.next();
            while (iterator.hasNext()) {
                final CommandComponent<C> component = iterator.next();
                final String syntax = this.commandManager().commandSyntaxFormatter().apply(sender, Collections.singletonList(component), null);
                final TextComponent.Builder textComponent = ((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("       "))).append(iterator.hasNext() ? this.branch() : this.lastBranch())).append(this.highlight(Component.text(" " + syntax, this.colors().highlight())));
                if (component.optional()) {
                    textComponent.append(Component.text(" (", this.colors().alternateHighlight()));
                    textComponent.append(this.messageProvider().provide(sender, "optional").color(this.colors().alternateHighlight()));
                    textComponent.append(Component.text(")", this.colors().alternateHighlight()));
                }
                final Description description = component.description();
                if (!description.isEmpty()) {
                    textComponent.append(Component.text(" - ", this.colors().accent()));
                    textComponent.append(this.formatDescription(sender, description).colorIfAbsent(this.colors().text()));
                }
                audience.sendMessage(textComponent);
            }
        }
        audience.sendMessage(this.footer(sender));
    }
    
    private Component formatDescription(final C sender, final Description description) {
        if (description instanceof RichDescription) {
            return ((RichDescription)description).contents();
        }
        return this.descriptionDecorator().decorate(sender, description.textDescription());
    }
    
    private Component showingResults(final C sender, final String query) {
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(this.messageProvider().provide(sender, "showing_results_for_query").color(this.colors().text()))).append(Component.text(": \"", this.colors().text()))).append(this.highlight(Component.text("/" + query, this.colors().highlight())))).append(Component.text("\"", this.colors().text()))).build();
    }
    
    private Component button(final char icon, final String command, final Component hoverText) {
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.space())).append(Component.text('[', this.colors().accent()))).append(Component.text(icon, this.colors().alternateHighlight()))).append(Component.text(']', this.colors().accent()))).append(Component.space())).clickEvent(ClickEvent.runCommand(command))).hoverEvent((HoverEventSource<?>)hoverText)).build();
    }
    
    private Component footer(final C sender) {
        return this.paginatedFooter(sender, 1, 1, "");
    }
    
    private Component paginatedFooter(final C sender, final int currentPage, final int maxPages, final String query) {
        final boolean firstPage = currentPage == 1;
        final boolean lastPage = currentPage == maxPages;
        if (firstPage && lastPage) {
            return this.line(this.headerFooterLength());
        }
        final Component nextPageButton = this.button('\u2192', this.pageCommand(query, currentPage + 1), this.messageProvider().provide(sender, "click_for_next_page").color(this.colors().text()));
        if (firstPage) {
            return this.header(sender, nextPageButton);
        }
        final Component previousPageButton = this.button('\u2190', this.pageCommand(query, currentPage - 1), this.messageProvider().provide(sender, "click_for_previous_page").color(this.colors().text()));
        if (lastPage) {
            return this.header(sender, previousPageButton);
        }
        final Component buttons = ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(previousPageButton)).append(this.line(3))).append(nextPageButton)).build();
        return this.header(sender, buttons);
    }
    
    private String pageCommand(final String query, final int page) {
        if (query.isEmpty()) {
            return String.format("%s %s", this.commandPrefix(), page);
        }
        return String.format("%s %s %s", this.commandPrefix(), query, page);
    }
    
    private Component header(final C sender, final Component title) {
        final int sideLength = (this.headerFooterLength() - ComponentHelper.length(title)) / 2;
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(this.line(sideLength))).append(title)).append(this.line(sideLength))).build();
    }
    
    private Component basicHeader(final C sender) {
        return this.header(sender, LinearComponents.linear(Component.space(), this.messageProvider().provide(sender, "help").color(this.colors().highlight()), Component.space()));
    }
    
    private Component paginatedHeader(final C sender, final int currentPage, final int pages) {
        return this.header(sender, ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.space())).append(this.messageProvider().provide(sender, "help").color(this.colors().highlight()))).append(Component.space())).append(Component.text("(", this.colors().alternateHighlight()))).append(Component.text(currentPage, this.colors().text()))).append(Component.text("/", this.colors().alternateHighlight()))).append(Component.text(pages, this.colors().text()))).append(Component.text(")", this.colors().alternateHighlight()))).append(Component.space())).build());
    }
    
    private Component line(final int length) {
        return ComponentHelper.repeat(Component.text("-", this.colors().primary(), TextDecoration.STRIKETHROUGH), length);
    }
    
    private Component branch() {
        return Component.text("\u251c\u2500", this.colors().accent());
    }
    
    private Component lastBranch() {
        return Component.text("\u2514\u2500", this.colors().accent());
    }
    
    private Component highlight(final Component component) {
        return ComponentHelper.highlight(component, this.colors().alternateHighlight());
    }
    
    private Component pageOutOfRange(final C sender, final int attemptedPage, final int maxPages) {
        final Map<String, String> args = new LinkedHashMap<String, String>();
        args.put("page", String.valueOf(attemptedPage));
        args.put("max_pages", String.valueOf(maxPages));
        return this.highlight(this.messageProvider().provide(sender, "page_out_of_range", args).color(this.colors().text()));
    }
    
    public static <C> MessageProvider<C> captionMessageProvider(final CaptionRegistry<C> registry, final ComponentCaptionFormatter<C> formatter) {
        return (sender, key, args) -> {
            final Caption caption = Caption.of("help.minecraft." + key);
            final String resolved = registry.caption(caption, sender);
            return (Component)formatter.formatCaption(caption, sender, resolved, (List)args.entrySet().stream().map(e -> CaptionVariable.of(e.getKey(), e.getValue())).collect(Collectors.toList()));
        };
    }
    
    public static HelpColors helpColors(final TextColor primary, final TextColor highlight, final TextColor alternateHighlight, final TextColor text, final TextColor accent) {
        return HelpColorsImpl.of(primary, highlight, alternateHighlight, text, accent);
    }
    
    static {
        DEFAULT_HELP_COLORS = helpColors(NamedTextColor.GOLD, NamedTextColor.GREEN, NamedTextColor.YELLOW, NamedTextColor.GRAY, NamedTextColor.DARK_GRAY);
        STRING_PLACEHOLDER_PATTERN = Pattern.compile("<([a-z_]+)>");
        (DEFAULT_MESSAGES = new HashMap<String, String>()).put("help", "Help");
        MinecraftHelp.DEFAULT_MESSAGES.put("command", "Command");
        MinecraftHelp.DEFAULT_MESSAGES.put("description", "Description");
        MinecraftHelp.DEFAULT_MESSAGES.put("no_description", "No description");
        MinecraftHelp.DEFAULT_MESSAGES.put("arguments", "Arguments");
        MinecraftHelp.DEFAULT_MESSAGES.put("optional", "Optional");
        MinecraftHelp.DEFAULT_MESSAGES.put("showing_results_for_query", "Showing search results for query");
        MinecraftHelp.DEFAULT_MESSAGES.put("no_results_for_query", "No results for query");
        MinecraftHelp.DEFAULT_MESSAGES.put("available_commands", "Available Commands");
        MinecraftHelp.DEFAULT_MESSAGES.put("click_to_show_help", "Click to show help for this command");
        MinecraftHelp.DEFAULT_MESSAGES.put("page_out_of_range", "Error: Page <page> is not in range. Must be in range [1, <max_pages>]");
        MinecraftHelp.DEFAULT_MESSAGES.put("click_for_next_page", "Click for next page");
        MinecraftHelp.DEFAULT_MESSAGES.put("click_for_previous_page", "Click for previous page");
    }
    
    @FunctionalInterface
    @API(status = API.Status.STABLE, since = "2.0.0")
    public interface MessageProvider<C>
    {
        Component provide(final C sender, final String key, final Map<String, String> args);
        
        default Component provide(final C sender, final String key) {
            return this.provide(sender, key, Collections.emptyMap());
        }
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    @FunctionalInterface
    public interface DescriptionDecorator<C>
    {
        default <C> DescriptionDecorator<C> wrap(final Function<String, Component> function) {
            return (sender, description) -> function.apply(description);
        }
        
        default <C> DescriptionDecorator<C> text() {
            return (sender, description) -> Component.text(description);
        }
        
        Component decorate(final C sender, final String description);
    }
    
    @Value.Immutable
    public interface HelpColors
    {
        TextColor primary();
        
        TextColor highlight();
        
        TextColor alternateHighlight();
        
        TextColor text();
        
        TextColor accent();
    }
}
