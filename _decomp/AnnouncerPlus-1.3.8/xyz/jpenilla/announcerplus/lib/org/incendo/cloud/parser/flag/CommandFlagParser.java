// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag;

import java.util.concurrent.CompletionStage;
import java.util.Locale;
import java.util.HashSet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.List;
import java.util.LinkedList;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import java.util.Optional;
import java.util.concurrent.Executor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Collections;
import java.util.Collection;
import java.util.regex.Pattern;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class CommandFlagParser<C> implements ArgumentParser.FutureArgumentParser<C, Object>, SuggestionProvider<C>
{
    public static final Object FLAG_PARSE_RESULT_OBJECT;
    public static final CloudKey<String> FLAG_META_KEY;
    public static final CloudKey<Integer> FLAG_CURSOR_KEY;
    public static final CloudKey<Set<CommandFlag<?>>> PARSED_FLAGS;
    private static final Pattern FLAG_PRIMARY_PATTERN;
    private static final Pattern FLAG_ALIAS_PATTERN;
    private final Collection<CommandFlag<?>> flags;
    
    public CommandFlagParser(final Collection<CommandFlag<?>> flags) {
        this.flags = flags;
    }
    
    @API(status = API.Status.STABLE)
    public Collection<CommandFlag<?>> flags() {
        return Collections.unmodifiableCollection((Collection<? extends CommandFlag<?>>)this.flags);
    }
    
    @Override
    public CompletableFuture<ArgumentParseResult<Object>> parseFuture(final CommandContext<C> commandContext, final CommandInput commandInput) {
        return new FlagParser().parse(commandContext, commandInput);
    }
    
    @API(status = API.Status.STABLE)
    public CompletableFuture<Optional<String>> parseCurrentFlag(final CommandContext<C> commandContext, final CommandInput commandInput, final Executor completionExecutor) {
        if (commandInput.isEmpty()) {
            return CompletableFuture.completedFuture(Optional.empty());
        }
        final String lastInputValue = commandInput.lastRemainingToken();
        final FlagParser parser = new FlagParser();
        final CompletableFuture<ArgumentParseResult<Object>> result = parser.parse(commandContext, commandInput);
        return result.thenApplyAsync(parseResult -> {
            if (commandContext.contains(CommandFlagParser.FLAG_CURSOR_KEY)) {
                commandInput.cursor((int)commandContext.get(CommandFlagParser.FLAG_CURSOR_KEY));
            }
            else if (parser.lastParsedFlag() == null && commandInput.isEmpty()) {
                final int count = lastInputValue.length();
                commandInput.moveCursor(-count);
            }
            return Optional.ofNullable(parser.lastParsedFlag());
        }, completionExecutor);
    }
    
    @Override
    public CompletableFuture<Iterable<Suggestion>> suggestionsFuture(final CommandContext<C> commandContext, final CommandInput input) {
        final String lastArg = Objects.requireNonNull((String)commandContext.getOrDefault((CloudKey<T>)CommandFlagParser.FLAG_META_KEY, (T)""));
        if (!lastArg.startsWith("-")) {
            final String readInput = input.readInput();
            final List<CommandFlag<?>> usedFlags = new LinkedList<CommandFlag<?>>();
            final Matcher primaryMatcher = CommandFlagParser.FLAG_PRIMARY_PATTERN.matcher(readInput);
            while (primaryMatcher.find()) {
                final String name = primaryMatcher.group("name");
                for (final CommandFlag<?> flag : this.flags) {
                    if (flag.name().equalsIgnoreCase(name)) {
                        usedFlags.add(flag);
                        break;
                    }
                }
            }
            final Matcher aliasMatcher = CommandFlagParser.FLAG_ALIAS_PATTERN.matcher(readInput);
            while (aliasMatcher.find()) {
                final String name2 = aliasMatcher.group("name");
                for (final CommandFlag<?> flag2 : this.flags) {
                    for (final String alias : flag2.aliases()) {
                        if (name2.contains(alias)) {
                            usedFlags.add(flag2);
                            break;
                        }
                    }
                }
            }
            final String nextToken = input.peekString();
            String currentFlag;
            if (nextToken.length() > 1) {
                currentFlag = nextToken.substring(1);
            }
            else {
                currentFlag = "";
            }
            final List<Suggestion> suggestions = new LinkedList<Suggestion>();
            for (final CommandFlag<?> flag3 : this.flags) {
                if (usedFlags.contains(flag3) && flag3.mode() != CommandFlag.FlagMode.REPEATABLE) {
                    continue;
                }
                if (!commandContext.hasPermission(flag3.permission())) {
                    continue;
                }
                suggestions.add(Suggestion.suggestion(String.format("--%s", flag3.name())));
            }
            final boolean suggestCombined = nextToken.length() > 1 && nextToken.startsWith("-") && !nextToken.startsWith("--");
            for (final CommandFlag<?> flag4 : this.flags) {
                if (usedFlags.contains(flag4) && flag4.mode() != CommandFlag.FlagMode.REPEATABLE) {
                    continue;
                }
                if (!commandContext.hasPermission(flag4.permission())) {
                    continue;
                }
                for (final String alias2 : flag4.aliases()) {
                    if (alias2.equalsIgnoreCase(currentFlag)) {
                        continue;
                    }
                    if (suggestCombined && flag4.commandComponent() == null) {
                        suggestions.add(Suggestion.suggestion(String.format("%s%s", input.peekString(), alias2)));
                    }
                    else {
                        suggestions.add(Suggestion.suggestion(String.format("-%s", alias2)));
                    }
                }
            }
            if (suggestCombined) {
                suggestions.add(Suggestion.suggestion(input.peekString()));
            }
            return (CompletableFuture<Iterable<Suggestion>>)CompletableFuture.completedFuture(suggestions);
        }
        CommandFlag<?> currentFlag2 = null;
        Label_0855: {
            if (lastArg.startsWith("--")) {
                final String flagName = lastArg.substring(2);
                for (final CommandFlag<?> flag5 : this.flags) {
                    if (flagName.equalsIgnoreCase(flag5.name())) {
                        currentFlag2 = flag5;
                        break;
                    }
                }
            }
            else {
                final String flagName = lastArg.substring(1);
                for (final CommandFlag<?> flag5 : this.flags) {
                    for (final String alias3 : flag5.aliases()) {
                        if (alias3.equalsIgnoreCase(flagName)) {
                            currentFlag2 = flag5;
                            break Label_0855;
                        }
                    }
                }
            }
        }
        if (currentFlag2 != null && commandContext.hasPermission(currentFlag2.permission()) && currentFlag2.commandComponent() != null) {
            final SuggestionProvider suggestionProvider = currentFlag2.commandComponent().suggestionProvider();
            return (CompletableFuture<Iterable<Suggestion>>)suggestionProvider.suggestionsFuture(commandContext, input);
        }
        commandContext.store(CommandFlagParser.FLAG_META_KEY, "");
        return this.suggestionsFuture(commandContext, input);
    }
    
    static {
        FLAG_PARSE_RESULT_OBJECT = new Object();
        FLAG_META_KEY = CloudKey.of("__last_flag__", (TypeToken<String>)TypeToken.get((Class<T>)String.class));
        FLAG_CURSOR_KEY = CloudKey.of("__flag_cursor__", (TypeToken<Integer>)TypeToken.get((Class<T>)Integer.class));
        PARSED_FLAGS = CloudKey.of("__parsed_flags__", (TypeToken<Set<CommandFlag<?>>>)new TypeToken<Set<CommandFlag<?>>>() {});
        FLAG_PRIMARY_PATTERN = Pattern.compile(" --(?<name>([A-Za-z]+))");
        FLAG_ALIAS_PATTERN = Pattern.compile(" -(?<name>([A-Za-z]+))");
    }
    
    @API(status = API.Status.STABLE)
    public enum FailureReason
    {
        UNKNOWN_FLAG(StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_FLAG_UNKNOWN_FLAG), 
        DUPLICATE_FLAG(StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_FLAG_DUPLICATE_FLAG), 
        NO_FLAG_STARTED(StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_FLAG_NO_FLAG_STARTED), 
        MISSING_ARGUMENT(StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_FLAG_MISSING_ARGUMENT), 
        NO_PERMISSION(StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_FLAG_NO_PERMISSION);
        
        private final Caption caption;
        
        private FailureReason(final Caption caption) {
            this.caption = caption;
        }
        
        public Caption caption() {
            return this.caption;
        }
    }
    
    @API(status = API.Status.STABLE)
    public static final class FlagParseException extends ParserException
    {
        private final String input;
        private final FailureReason failureReason;
        
        public FlagParseException(final String input, final FailureReason failureReason, final CommandContext<?> context) {
            super(CommandFlagParser.class, context, failureReason.caption(), new CaptionVariable[] { CaptionVariable.of("input", input), CaptionVariable.of("flag", input) });
            this.input = input;
            this.failureReason = failureReason;
        }
        
        public String input() {
            return this.input;
        }
        
        @API(status = API.Status.STABLE)
        public FailureReason failureReason() {
            return this.failureReason;
        }
    }
    
    private final class FlagParser
    {
        private String lastParsedFlag;
        
        private CompletableFuture<ArgumentParseResult<Object>> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
            CompletableFuture<ArgumentParseResult<Object>> result = CompletableFuture.completedFuture((ArgumentParseResult<Object>)null);
            final Set<CommandFlag<?>> parsedFlags = commandContext.computeIfAbsent(CommandFlagParser.PARSED_FLAGS, k -> new HashSet());
            for (int remainingTokens = commandInput.remainingTokens(), i = 0; i <= remainingTokens; ++i) {
                result = result.thenCompose(parseResult -> {
                    commandInput.skipWhitespace();
                    if (parseResult != null || commandInput.isEmpty()) {
                        return CompletableFuture.completedFuture(parseResult);
                    }
                    else {
                        final String string = commandInput.peekString();
                        if (!string.startsWith("-")) {
                            return (CompletableFuture<ArgumentParseResult>)CompletableFuture.completedFuture(ArgumentParseResult.success(CommandFlagParser.FLAG_PARSE_RESULT_OBJECT));
                        }
                        else {
                            this.lastParsedFlag = null;
                            if (string.startsWith("--")) {
                                commandInput.moveCursor(2);
                            }
                            else {
                                commandInput.moveCursor(1);
                            }
                            final String flagName = commandInput.readStringSkipWhitespace();
                            CommandFlag<?> flag = null;
                            Label_0502_2: {
                                if (string.startsWith("--")) {
                                    CommandFlagParser.this.flags.iterator();
                                    final Iterator iterator;
                                    while (iterator.hasNext()) {
                                        final CommandFlag<?> flagCandidate = iterator.next();
                                        if (flagName.equalsIgnoreCase(flagCandidate.name())) {
                                            flag = flagCandidate;
                                            break;
                                        }
                                    }
                                }
                                else if (flagName.length() == 1) {
                                    CommandFlagParser.this.flags.iterator();
                                    final Iterator iterator2;
                                    while (iterator2.hasNext()) {
                                        final CommandFlag<?> flagCandidate2 = iterator2.next();
                                        flagCandidate2.aliases().iterator();
                                        final Iterator iterator3;
                                        while (iterator3.hasNext()) {
                                            final String alias = iterator3.next();
                                            if (alias.equalsIgnoreCase(flagName)) {
                                                flag = flagCandidate2;
                                                break Label_0502_2;
                                            }
                                        }
                                    }
                                }
                                else {
                                    boolean flagFound = false;
                                    for (int j = 0; j < flagName.length(); ++j) {
                                        final String parsedFlag = Character.toString(flagName.charAt(j)).toLowerCase(Locale.ENGLISH);
                                        CommandFlagParser.this.flags.iterator();
                                        final Iterator iterator4;
                                        while (iterator4.hasNext()) {
                                            final CommandFlag<?> candidateFlag = iterator4.next();
                                            if (candidateFlag.commandComponent() != null) {
                                                continue;
                                            }
                                            else if (!candidateFlag.aliases().contains(parsedFlag)) {
                                                continue;
                                            }
                                            else if (parsedFlags.contains(candidateFlag) && candidateFlag.mode() != CommandFlag.FlagMode.REPEATABLE) {
                                                return (CompletableFuture<ArgumentParseResult>)this.fail(new FlagParseException(string, FailureReason.DUPLICATE_FLAG, commandContext));
                                            }
                                            else if (!commandContext.hasPermission(candidateFlag.permission())) {
                                                return (CompletableFuture<ArgumentParseResult>)this.fail(new FlagParseException(string, FailureReason.NO_PERMISSION, commandContext));
                                            }
                                            else {
                                                commandContext.flags().addPresenceFlag(candidateFlag);
                                                parsedFlags.add(candidateFlag);
                                                flagFound = true;
                                            }
                                        }
                                    }
                                    if (!flagFound) {
                                        return (CompletableFuture<ArgumentParseResult>)this.fail(new FlagParseException(string, FailureReason.NO_FLAG_STARTED, commandContext));
                                    }
                                    else {
                                        return CompletableFuture.completedFuture((ArgumentParseResult)null);
                                    }
                                }
                            }
                            if (flag == null) {
                                return (CompletableFuture<ArgumentParseResult>)this.fail(new FlagParseException(string, FailureReason.UNKNOWN_FLAG, commandContext));
                            }
                            else if (parsedFlags.contains(flag) && flag.mode() != CommandFlag.FlagMode.REPEATABLE) {
                                return (CompletableFuture<ArgumentParseResult>)this.fail(new FlagParseException(string, FailureReason.DUPLICATE_FLAG, commandContext));
                            }
                            else if (!commandContext.hasPermission(flag.permission())) {
                                return (CompletableFuture<ArgumentParseResult>)this.fail(new FlagParseException(string, FailureReason.NO_PERMISSION, commandContext));
                            }
                            else if (flag.commandComponent() == null) {
                                commandContext.remove(CommandFlagParser.FLAG_CURSOR_KEY);
                                commandContext.flags().addPresenceFlag(flag);
                                parsedFlags.add(flag);
                                return CompletableFuture.completedFuture((ArgumentParseResult)null);
                            }
                            else {
                                if (commandInput.hasRemainingInput() && commandInput.peek() == ' ') {
                                    this.lastParsedFlag = string;
                                }
                                if (commandInput.isEmpty(true)) {
                                    return (CompletableFuture<ArgumentParseResult>)this.fail(new FlagParseException(flag.name(), FailureReason.MISSING_ARGUMENT, commandContext));
                                }
                                else {
                                    this.lastParsedFlag = string;
                                    final CommandFlag parsingFlag = flag;
                                    final CommandInput commandInputCopy = commandInput.copy();
                                    return flag.commandComponent().parser().parseFuture(commandContext, commandInput).thenApply(parsedValue -> {
                                        if (parsedValue.failure().isPresent() || commandInput.isEmpty() || commandInput.peek() != ' ') {
                                            commandContext.store(CommandFlagParser.FLAG_CURSOR_KEY, commandInputCopy.cursor());
                                        }
                                        if (parsedValue.failure().isPresent()) {
                                            return parsedValue;
                                        }
                                        else {
                                            commandContext.flags().addValueFlag(parsingFlag, (Object)parsedValue.parsedValue().get());
                                            parsedFlags.add(parsingFlag);
                                            if (!commandInput.isEmpty(false) && commandInput.peek() == ' ') {
                                                this.lastParsedFlag = null;
                                            }
                                            return null;
                                        }
                                    });
                                }
                            }
                        }
                    }
                });
            }
            return result.thenApply(r -> (r == null) ? ArgumentParseResult.success(CommandFlagParser.FLAG_PARSE_RESULT_OBJECT) : r);
        }
        
        private String lastParsedFlag() {
            return this.lastParsedFlag;
        }
        
        private CompletableFuture<ArgumentParseResult<Object>> fail(final Throwable exception) {
            return ArgumentParseResult.failureFuture(exception);
        }
    }
}
