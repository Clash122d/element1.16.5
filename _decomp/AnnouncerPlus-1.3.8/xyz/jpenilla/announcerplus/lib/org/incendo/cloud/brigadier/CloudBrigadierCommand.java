// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier;

import com.mojang.brigadier.context.ParsedCommandNode;
import java.lang.reflect.Method;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Map;
import com.mojang.brigadier.tree.CommandNode;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;
import com.mojang.brigadier.Command;

@API(status = API.Status.INTERNAL)
public final class CloudBrigadierCommand<C, S> implements Command<S>
{
    private final CommandManager<C> commandManager;
    private final CloudBrigadierManager<C, S> brigadierManager;
    private final Function<String, String> inputMapper;
    
    public CloudBrigadierCommand(final CommandManager<C> commandManager, final CloudBrigadierManager<C, S> brigadierManager) {
        this.commandManager = commandManager;
        this.brigadierManager = brigadierManager;
        this.inputMapper = Function.identity();
    }
    
    public CloudBrigadierCommand(final CommandManager<C> commandManager, final CloudBrigadierManager<C, S> brigadierManager, final Function<String, String> inputMapper) {
        this.commandManager = commandManager;
        this.brigadierManager = brigadierManager;
        this.inputMapper = inputMapper;
    }
    
    public int run(final CommandContext<S> ctx) {
        final S source = (S)ctx.getSource();
        final String input = this.inputMapper.apply(ctx.getInput().substring(((StringRange)parsedNodes((com.mojang.brigadier.context.CommandContext<Object>)ctx.getLastChild()).get(0).second()).getStart()));
        final C sender = this.brigadierManager.senderMapper().map(source);
        this.commandManager.commandExecutor().executeCommand(sender, input, cloudContext -> cloudContext.store("_cloud_brigadier_native_sender", source));
        return 1;
    }
    
    public static <S> List<Pair<CommandNode<S>, StringRange>> parsedNodes(final CommandContext<S> commandContext) {
        try {
            final Method getNodesMethod = commandContext.getClass().getDeclaredMethod("getNodes", (Class<?>[])new Class[0]);
            final Object nodes = getNodesMethod.invoke(commandContext, new Object[0]);
            if (nodes instanceof List) {
                return (List<Pair<CommandNode<S>, StringRange>>)toPairList((List)nodes);
            }
            if (nodes instanceof Map) {
                return (List)((Map)nodes).entrySet().stream().map(entry -> Pair.of((Object)entry.getKey(), (Object)entry.getValue())).collect(Collectors.toList());
            }
            throw new IllegalStateException();
        }
        catch (final ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    private static final class ParsedCommandNodeHandler
    {
        private static <S> List<Pair<CommandNode<S>, StringRange>> toPairList(final List<?> nodes) {
            return nodes.stream().map(n -> Pair.of(n.getNode(), n.getRange())).collect((Collector<? super Object, ?, List<Pair<CommandNode<S>, StringRange>>>)Collectors.toList());
        }
    }
}
