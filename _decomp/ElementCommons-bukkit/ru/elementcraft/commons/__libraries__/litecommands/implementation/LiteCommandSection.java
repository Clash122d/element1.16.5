// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import ru.elementcraft.commons.__libraries__.litecommands.meta.Meta;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggester;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.SuggesterResult;
import ru.elementcraft.commons.__libraries__.litecommands.platform.LiteSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.SuggestionStack;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.SuggestionMerger;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.litecommands.command.FindResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ExecuteResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.UniformSuggestionStack;
import ru.elementcraft.commons.__libraries__.litecommands.shared.Validation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ArgumentExecutor;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;

class LiteCommandSection<SENDER> implements CommandSection<SENDER>
{
    private final String name;
    private final Set<String> aliases;
    private final List<CommandSection<SENDER>> childSections;
    private final List<ArgumentExecutor<SENDER>> argumentExecutors;
    private final CommandMeta meta;
    
    LiteCommandSection(final String name, final Collection<String> aliases) {
        this.aliases = new HashSet<String>();
        this.childSections = new ArrayList<CommandSection<SENDER>>();
        this.argumentExecutors = new ArrayList<ArgumentExecutor<SENDER>>();
        this.meta = CommandMeta.create();
        Validation.isNotNull(name, "name");
        Validation.isNotNull(aliases, "aliases");
        this.name = name;
        this.aliases.addAll(aliases);
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Set<String> getAliases() {
        return this.aliases;
    }
    
    @Override
    public UniformSuggestionStack suggestion() {
        final Set<String> suggestions = new HashSet<String>(this.aliases);
        suggestions.add(this.name);
        return UniformSuggestionStack.of(Suggestion.of(suggestions));
    }
    
    @Override
    public boolean isSimilar(final String name) {
        if (this.name.equalsIgnoreCase(name)) {
            return true;
        }
        for (final String alias : this.aliases) {
            if (alias.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public ExecuteResult execute(final Invocation<SENDER> invocation) {
        final FindResult<SENDER> findResult = this.find(invocation.toLite(), 0, FindResult.none(invocation));
        final Optional<ArgumentExecutor<SENDER>> executor = findResult.getExecutor();
        if (executor.isPresent()) {
            final ArgumentExecutor<SENDER> argumentExecutor = executor.get();
            return argumentExecutor.execute(invocation, findResult);
        }
        if (findResult.isInvalid()) {
            final Option<Object> result = findResult.getResult();
            return result.map(o -> ExecuteResult.invalid(findResult, o)).orElseGet(() -> ExecuteResult.failure(findResult));
        }
        return ExecuteResult.failure(findResult);
    }
    
    @Override
    public SuggestionMerger findSuggestion(final Invocation<SENDER> invocation, final int route) {
        final SuggestionMerger suggestionMerger = SuggestionMerger.empty(invocation);
        final LiteSender sender = invocation.sender();
        for (final String permission : this.meta.getPermissions()) {
            if (!sender.hasPermission(permission)) {
                return suggestionMerger;
            }
        }
        if (!this.hasPermissionToAnyExecutor(invocation.sender())) {
            return suggestionMerger;
        }
        if (invocation.arguments().length == route) {
            return suggestionMerger.appendRoot(this.suggestion());
        }
        final int routeAbove = route + 1;
        for (final CommandSection<SENDER> section : this.childSections) {
            final SuggesterResult result = section.extractSuggestions(route, invocation.toLite());
            if (result.isFailure()) {
                continue;
            }
            suggestionMerger.appendRoot(section.findSuggestion(invocation, routeAbove).merge());
        }
        final LiteInvocation lite = invocation.toLite();
        for (final ArgumentExecutor<SENDER> argumentExecutor : this.argumentExecutors) {
            final RequiredPermissions requiredPermissions = RequiredPermissions.of(argumentExecutor.meta(), lite.sender());
            if (!requiredPermissions.isEmpty()) {
                continue;
            }
            final List<AnnotatedParameter<SENDER, ?>> parameters = argumentExecutor.annotatedParameters();
            suggestionMerger.appendRoot(this.suggestionParameters(lite, 0, routeAbove, 0, parameters));
        }
        return suggestionMerger;
    }
    
    private boolean hasPermissionToAnyExecutor(final LiteSender liteSender) {
        if (this.executors().isEmpty()) {
            return true;
        }
        for (final ArgumentExecutor<SENDER> executor : this.argumentExecutors) {
            final Collection<String> permissions = executor.meta().getPermissions();
            if (permissions.isEmpty()) {
                return true;
            }
            for (final String permission : permissions) {
                if (liteSender.hasPermission(permission)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private SuggestionStack suggestionParameters(final LiteInvocation lite, final int margin, final int routeAbove, final int parameterIndex, final List<AnnotatedParameter<SENDER, ?>> parameters) {
        final List<AnnotatedParameter<SENDER, ?>> list = parameters.subList(parameterIndex, parameters.size());
        final int routeReal = routeAbove + parameterIndex;
        if (list.isEmpty() || routeReal > lite.arguments().length) {
            return SuggestionStack.empty();
        }
        final AnnotatedParameter<SENDER, ?> parameter = list.get(0);
        final Suggester suggester = parameter.toSuggester(lite, routeAbove);
        final SuggesterResult result = suggester.extractSuggestions(routeReal - 1 + margin, lite);
        if (result.isFailure()) {
            return SuggestionStack.empty();
        }
        final SuggestionMerger merger = SuggestionMerger.empty(lite);
        final UniformSuggestionStack suggest = result.getSuggestions();
        final int nextMargin = margin + suggest.lengthMultilevel() - 1;
        if (!suggest.isEmpty()) {
            merger.append(routeReal + margin, suggest);
        }
        final SuggestionStack stack = this.suggestionParameters(lite, nextMargin, routeAbove, parameterIndex + 1, parameters);
        merger.appendRoot(stack);
        if (parameter.argument().isOptional()) {
            final SuggestionStack optionalSuggestions = this.suggestionParameters(lite, nextMargin, routeAbove - 1, parameterIndex + 1, parameters);
            merger.append(routeReal, optionalSuggestions);
        }
        return merger.merge();
    }
    
    @Override
    public FindResult<SENDER> find(final LiteInvocation invocation, final int route, final FindResult<SENDER> lastResult) {
        final Optional<String> optional = invocation.argument(route);
        FindResult<SENDER> last = null;
        if (optional.isPresent()) {
            final String argument = optional.get();
            for (final CommandSection<SENDER> commandSection : this.childSections) {
                if (!commandSection.isSimilar(argument)) {
                    continue;
                }
                final FindResult<SENDER> findResult = commandSection.find(invocation, route + 1, lastResult.withSection(this));
                if (findResult.isFound()) {
                    return findResult;
                }
                if (last != null && !findResult.isLongerThan(last)) {
                    continue;
                }
                last = findResult;
            }
        }
        if (last != null && last.getResult().is(RequiredPermissions.class).isPresent()) {
            return last;
        }
        final RequiredPermissions missingSection = RequiredPermissions.of(this.meta, invocation.sender());
        for (final ArgumentExecutor<SENDER> argumentExecutor : this.argumentExecutors) {
            final FindResult<SENDER> findResult = argumentExecutor.find(invocation, route + 1, lastResult.withSection(this));
            final RequiredPermissions missingExecutor = RequiredPermissions.of(argumentExecutor.meta(), invocation.sender());
            if (findResult.isFound()) {
                if (!missingSection.isEmpty() || !missingExecutor.isEmpty()) {
                    final RequiredPermissions all = missingSection.with(missingExecutor);
                    return lastResult.withSection(this).invalid(all);
                }
                return findResult;
            }
            else if (!missingSection.isEmpty() || !missingExecutor.isEmpty()) {
                final RequiredPermissions all = missingSection.with(missingExecutor);
                last = this.resolveCurrentAndLast(lastResult.withSection(this).invalid(all), last);
            }
            else {
                last = this.resolveCurrentAndLast(findResult, last);
            }
        }
        if (!missingSection.isEmpty()) {
            return lastResult.withSection(this).invalid(missingSection);
        }
        return (last != null) ? last : lastResult.withSection(this);
    }
    
    private FindResult<SENDER> resolveCurrentAndLast(final FindResult<SENDER> current, final FindResult<SENDER> last) {
        if (last == null) {
            return current;
        }
        if (!current.isLongerThan(last)) {
            return last;
        }
        final Option<RequiredPermissions> optionCurrent = current.getResult().is(RequiredPermissions.class);
        final Option<RequiredPermissions> optionLast = last.getResult().is(RequiredPermissions.class);
        if (optionCurrent.isPresent() && optionLast.isEmpty()) {
            final RequiredPermissions currentPermission = optionCurrent.get();
            final RequiredPermissions lastPermissions = optionLast.get();
            return current.withResult(currentPermission.with(lastPermissions));
        }
        if (optionLast.isEmpty()) {
            return current;
        }
        return last;
    }
    
    @Override
    public void childSection(final CommandSection<SENDER> section) {
        for (final CommandSection<SENDER> commandSection : new ArrayList(this.childSections)) {
            if (commandSection.isSimilar(section.getName())) {
                commandSection.mergeSection(section);
                return;
            }
            for (final String alias : section.getAliases()) {
                if (commandSection.isSimilar(alias)) {
                    throw new IllegalArgumentException("Command section with alias " + alias + " already exists.");
                }
            }
        }
        this.childSections.add(section);
    }
    
    @Override
    public void mergeSection(final CommandSection<SENDER> section) {
        if (!section.getName().equalsIgnoreCase(this.name)) {
            throw new IllegalArgumentException("Cannot merge sections with different names.");
        }
        for (final CommandSection<SENDER> child : section.childrenSection()) {
            this.childSection(child);
        }
        for (final ArgumentExecutor<SENDER> argumentExecutor : section.executors()) {
            this.executor(argumentExecutor);
        }
        this.meta().applyCommandMeta(section.meta());
        this.aliases.addAll(section.getAliases());
    }
    
    @Override
    public void executor(final ArgumentExecutor<SENDER> argumentExecutor) {
        this.argumentExecutors.add(argumentExecutor);
    }
    
    @Override
    public List<CommandSection<SENDER>> childrenSection() {
        return Collections.unmodifiableList((List<? extends CommandSection<SENDER>>)this.childSections);
    }
    
    @Override
    public List<ArgumentExecutor<SENDER>> executors() {
        return Collections.unmodifiableList((List<? extends ArgumentExecutor<SENDER>>)this.argumentExecutors);
    }
    
    @Override
    public CommandMeta meta() {
        return this.meta;
    }
}
