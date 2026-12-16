// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.modules;

import me.lucko.helper.messaging.conversation.ConversationChannelAgent;
import me.lucko.helper.command.CommandInterruptException;
import me.lucko.helper.messaging.conversation.ConversationChannel;
import java.util.concurrent.TimeUnit;
import java.util.List;
import me.lucko.helper.command.context.CommandContext;
import me.lucko.helper.messaging.conversation.ConversationReplyListener;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import me.lucko.helper.Commands;
import me.lucko.helper.messaging.conversation.ConversationMessage;
import me.lucko.helper.promise.Promise;
import org.bukkit.command.CommandException;
import me.lucko.helper.Helper;
import me.lucko.helper.Schedulers;
import me.lucko.helper.messaging.conversation.ConversationReply;
import org.bukkit.command.CommandSender;
import me.lucko.helper.utils.Players;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.messaging.InstanceData;
import me.lucko.helper.messaging.Messenger;
import me.lucko.helper.terminable.module.TerminableModule;

public class DispatchModule implements TerminableModule
{
    private final Messenger messenger;
    private final InstanceData instanceData;
    private final String[] commandAliases;
    
    public DispatchModule(final Messenger messenger, final InstanceData instanceData) {
        this(messenger, instanceData, new String[] { "dispatch" });
    }
    
    public DispatchModule(final Messenger messenger, final InstanceData instanceData, final String[] commandAliases) {
        this.messenger = messenger;
        this.instanceData = instanceData;
        this.commandAliases = commandAliases;
    }
    
    @Override
    public void setup(@Nonnull final TerminableConsumer consumer) {
        final ConversationChannel<DispatchMessage, DispatchReply> dispatchChannel = this.messenger.getConversationChannel("hlp-dispatch", DispatchMessage.class, DispatchReply.class);
        dispatchChannel.newAgent((agent, message) -> {
            Players.stream().filter(p -> p.hasPermission("helper.dispatchalert")).filter(p -> !p.getUniqueId().equals(message.senderUuid)).forEach(p -> Players.msg((CommandSender)p, "&7[&anetwork&7] &2" + message.senderName + "&7 on &2" + message.senderLocation + "&7 dispatched command '&f" + message.command + "&7' to '&2" + message.target + "&7'."));
            if (!message.target.equals("all") && !this.instanceData.getGroups().contains(message.target) && !this.instanceData.getId().equals(message.target)) {
                return (ConversationReply<DispatchReply>)ConversationReply.noReply();
            }
            else {
                return (ConversationReply<DispatchReply>)ConversationReply.ofPromise((Promise<ConversationMessage>)Schedulers.sync().supply(() -> {
                    boolean success = false;
                    try {
                        success = Helper.server().dispatchCommand((CommandSender)Helper.console(), message.command);
                    }
                    catch (final CommandException ex) {}
                    final DispatchReply reply = new DispatchReply();
                    reply.convoId = message.convoId;
                    reply.server = this.instanceData.getId();
                    reply.success = success;
                    return reply;
                }));
            }
        }).bindWith(consumer);
        Commands.create().assertPermission("helper.dispatch").assertUsage("<target> <command>").handler(c -> {
            final String target = c.arg(0).parseOrFail(String.class).toLowerCase();
            final String command = (String)c.args().stream().skip(1L).collect(Collectors.joining(" "));
            final DispatchMessage dispatch = new DispatchMessage();
            dispatch.convoId = UUID.randomUUID();
            dispatch.command = command;
            dispatch.target = target;
            if (c.sender() instanceof Player) {
                dispatch.senderUuid = c.sender().getUniqueId();
            }
            dispatch.senderName = c.sender().getName();
            dispatch.senderLocation = this.instanceData.getId();
            dispatchChannel.sendMessage(dispatch, new ConversationReplyListener<DispatchReply>() {
                final /* synthetic */ CommandContext val$c;
                final /* synthetic */ String val$command;
                
                @Nonnull
                @Override
                public RegistrationAction onReply(@Nonnull final DispatchReply reply) {
                    if (reply.success) {
                        Players.msg(this.val$c.sender(), "&7[&anetwork&7] Dispatched command '&f" + this.val$command + "&7' was &asuccessfully executed&7 on &2" + reply.server + "&7.");
                    }
                    else {
                        Players.msg(this.val$c.sender(), "&7[&anetwork&7] Dispatched command '&f" + this.val$command + "&7' could &cnot be successfully executed&7 on &2" + reply.server + "&7.");
                    }
                    return RegistrationAction.CONTINUE_LISTENING;
                }
                
                @Override
                public void onTimeout(@Nonnull final List<DispatchReply> replies) {
                    if (replies.isEmpty()) {
                        Players.msg(this.val$c.sender(), "&7[&anetwork&7] Dispatched command '&f" + this.val$command + "&7' was not acknowledged by any servers.");
                    }
                }
            }, 3L, TimeUnit.SECONDS);
            Players.msg(c.sender(), "&7[&anetwork&7] Dispatched command '&f" + command + "&7' to '&2" + target + "&7'.");
        }).registerAndBind(consumer, this.commandAliases);
    }
    
    private static final class DispatchMessage implements ConversationMessage
    {
        private UUID convoId;
        private String command;
        private String target;
        private UUID senderUuid;
        private String senderName;
        private String senderLocation;
        
        @Nonnull
        @Override
        public UUID getConversationId() {
            return this.convoId;
        }
    }
    
    private static final class DispatchReply implements ConversationMessage
    {
        private UUID convoId;
        private String server;
        private boolean success;
        
        @Nonnull
        @Override
        public UUID getConversationId() {
            return this.convoId;
        }
    }
}
