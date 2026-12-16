// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.section;

import ru.elementcraft.commons.__libraries__.litecommands.meta.Meta;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ArgumentExecutor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.FindResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.SuggestionMerger;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ExecuteResult;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.litecommands.meta.MetaHolder;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggester;

public interface CommandSection<SENDER> extends Suggester, MetaHolder
{
    String getName();
    
    Set<String> getAliases();
    
    boolean isSimilar(final String p0);
    
    ExecuteResult execute(final Invocation<SENDER> p0);
    
    SuggestionMerger findSuggestion(final Invocation<SENDER> p0, final int p1);
    
    FindResult<SENDER> find(final LiteInvocation p0, final int p1, final FindResult<SENDER> p2);
    
    void childSection(final CommandSection<SENDER> p0);
    
    void mergeSection(final CommandSection<SENDER> p0);
    
    List<CommandSection<SENDER>> childrenSection();
    
    void executor(final ArgumentExecutor<SENDER> p0);
    
    List<ArgumentExecutor<SENDER>> executors();
    
    CommandMeta meta();
}
