// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import org.bukkit.event.EventHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.node.LiteralBrigadierNodeFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.permission.BrigadierPermissionChecker;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandTree;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.Command;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierCommand;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.PluginHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitHelper;
import java.util.regex.Pattern;
import org.bukkit.command.PluginIdentifiableCommand;
import com.destroystokyo.paper.event.brigadier.CommandRegisteredEvent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitBrigadierMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitBackwardsBrigadierSenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import com.destroystokyo.paper.brigadier.BukkitBrigadierCommandSource;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.BrigadierManagerHolder;
import org.bukkit.event.Listener;

class LegacyPaperBrigadier<C> implements Listener, BrigadierManagerHolder<C, BukkitBrigadierCommandSource>
{
    private final CloudBrigadierManager<C, BukkitBrigadierCommandSource> brigadierManager;
    private final LegacyPaperCommandManager<C> paperCommandManager;
    
    LegacyPaperBrigadier(final LegacyPaperCommandManager<C> paperCommandManager) {
        this.paperCommandManager = paperCommandManager;
        this.brigadierManager = new CloudBrigadierManager<C, BukkitBrigadierCommandSource>(this.paperCommandManager, SenderMapper.create(sender -> this.paperCommandManager.senderMapper().map(sender.getBukkitSender()), (Function<C, BukkitBrigadierCommandSource>)new BukkitBackwardsBrigadierSenderMapper<C, BukkitBrigadierCommandSource>(this.paperCommandManager.senderMapper())));
        final BukkitBrigadierMapper<C> mapper = new BukkitBrigadierMapper<C>(this.paperCommandManager.owningPlugin().getLogger(), this.brigadierManager);
        mapper.registerBuiltInMappings();
        PaperBrigadierMappings.register(mapper);
    }
    
    public final boolean hasBrigadierManager() {
        return true;
    }
    
    public final CloudBrigadierManager<C, BukkitBrigadierCommandSource> brigadierManager() {
        return this.brigadierManager;
    }
    
    @EventHandler
    public void onCommandRegister(final CommandRegisteredEvent<BukkitBrigadierCommandSource> event) {
        if (!(event.getCommand() instanceof PluginIdentifiableCommand)) {
            return;
        }
        if (!((PluginIdentifiableCommand)event.getCommand()).getPlugin().equals((Object)this.paperCommandManager.owningPlugin())) {
            return;
        }
        final CommandTree<C> commandTree = this.paperCommandManager.commandTree();
        String label;
        if (event.getCommandLabel().contains(":")) {
            label = event.getCommandLabel().split(Pattern.quote(":"))[1];
        }
        else {
            label = event.getCommandLabel();
        }
        final CommandNode<C> node = commandTree.getNamedNode(label);
        if (node == null) {
            return;
        }
        final BrigadierPermissionChecker<C> permissionChecker = (sender, permission) -> commandTree.getNamedNode(label) != null && this.paperCommandManager.testPermission((C)sender, permission).allowed();
        final LiteralBrigadierNodeFactory<C, BukkitBrigadierCommandSource> literalFactory = this.brigadierManager.literalBrigadierNodeFactory();
        event.setLiteral((LiteralCommandNode)literalFactory.createNode(event.getLiteral().getLiteral(), node, (com.mojang.brigadier.Command<BukkitBrigadierCommandSource>)new CloudBrigadierCommand((CommandManager<Object>)this.paperCommandManager, (CloudBrigadierManager<Object, Object>)this.brigadierManager, command -> BukkitHelper.stripNamespace(this.paperCommandManager, command)), permissionChecker));
    }
}
