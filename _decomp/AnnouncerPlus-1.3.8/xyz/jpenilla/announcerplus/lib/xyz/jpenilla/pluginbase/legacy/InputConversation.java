// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import org.bukkit.conversations.BooleanPrompt;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.StringPrompt;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.Conversable;
import org.bukkit.conversations.ConversationFactory;
import com.google.common.base.Preconditions;
import org.bukkit.conversations.ConversationAbandonedListener;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.BiPredicate;
import org.bukkit.entity.Player;
import java.util.function.BiConsumer;
import org.bukkit.plugin.Plugin;

public class InputConversation
{
    private final Plugin plugin;
    private BiConsumer<Player, String> acceptedListener;
    private BiConsumer<Player, String> deniedListener;
    private BiPredicate<Player, String> inputValidator;
    private Function<Player, String> promptHandler;
    private BiFunction<Player, String, String> confirmText;
    private ConversationAbandonedListener abandonListener;
    private boolean localEcho;
    
    private InputConversation(final Plugin plugin) {
        this.localEcho = false;
        this.plugin = plugin;
    }
    
    public InputConversation onAccepted(final BiConsumer<Player, String> acceptedListener) {
        this.acceptedListener = acceptedListener;
        return this;
    }
    
    public InputConversation onDenied(final BiConsumer<Player, String> deniedListener) {
        this.deniedListener = deniedListener;
        return this;
    }
    
    public InputConversation onValidateInput(final BiPredicate<Player, String> inputValidator) {
        this.inputValidator = inputValidator;
        return this;
    }
    
    public InputConversation onPromptText(final Function<Player, String> promptHandler) {
        this.promptHandler = promptHandler;
        return this;
    }
    
    public InputConversation onConfirmText(final BiFunction<Player, String, String> confirmTextHandler) {
        this.confirmText = confirmTextHandler;
        return this;
    }
    
    public InputConversation localEcho(final boolean localEcho) {
        this.localEcho = localEcho;
        return this;
    }
    
    public InputConversation abandonListener(final ConversationAbandonedListener conversationAbandonedListener) {
        this.abandonListener = conversationAbandonedListener;
        return this;
    }
    
    public void start(final Player player) {
        Preconditions.checkArgument(this.promptHandler != null, (Object)"Must set onPromptText");
        Preconditions.checkArgument(this.inputValidator != null, (Object)"Must set onValidateInput");
        if (this.acceptedListener != null || this.deniedListener != null) {
            Preconditions.checkArgument(this.confirmText != null, (Object)"Must set onConfirmText if onAccepted/onDenied is set");
        }
        final ConversationFactory factory = new ConversationFactory(this.plugin).withFirstPrompt(this.createFirstPrompt()).withLocalEcho(this.localEcho);
        if (this.abandonListener != null) {
            factory.addConversationAbandonedListener(this.abandonListener);
        }
        factory.buildConversation((Conversable)player).begin();
    }
    
    private Prompt createFirstPrompt() {
        return (Prompt)new StringPrompt() {
            public String getPromptText(final ConversationContext conversationContext) {
                return InputConversation.this.promptHandler.apply(conversationContext.getForWhom());
            }
            
            public Prompt acceptInput(final ConversationContext conversationContext, final String s) {
                if (!InputConversation.this.inputValidator.test(conversationContext.getForWhom(), s)) {
                    return (Prompt)this;
                }
                if (InputConversation.this.acceptedListener != null || InputConversation.this.deniedListener != null) {
                    return (Prompt)InputConversation.this.createSecondPrompt(s);
                }
                return InputConversation$1.END_OF_CONVERSATION;
            }
        };
    }
    
    private BooleanPrompt createSecondPrompt(final String s) {
        return new BooleanPrompt() {
            protected Prompt acceptValidatedInput(final ConversationContext conversationContext, final boolean b) {
                if (b && InputConversation.this.acceptedListener != null) {
                    InputConversation.this.acceptedListener.accept(conversationContext.getForWhom(), s);
                }
                else if (InputConversation.this.deniedListener != null) {
                    InputConversation.this.deniedListener.accept(conversationContext.getForWhom(), s);
                }
                return InputConversation$2.END_OF_CONVERSATION;
            }
            
            public String getPromptText(final ConversationContext conversationContext) {
                return InputConversation.this.confirmText.apply(conversationContext.getForWhom(), s);
            }
        };
    }
    
    public static InputConversation create(final Plugin plugin) {
        return new InputConversation(plugin);
    }
    
    public static InputConversation create() {
        return create((Plugin)PluginBase.instance());
    }
}
