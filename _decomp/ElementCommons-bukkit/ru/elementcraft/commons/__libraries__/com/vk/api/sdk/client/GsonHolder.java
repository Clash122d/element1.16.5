// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.AnswerOneOf;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.CommentsItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.SubscriptionsItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.PrettyCardOrError;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.NewsfeedItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.prettycards.ButtonOneOf;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support.UnblockScreenItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.KeyboardButtonPropertyAction;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LinkProductCategory;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;
import java.util.HashMap;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import java.util.Map;

public class GsonHolder
{
    private static final Map TYPE_ADAPTERS;
    private GsonBuilder gsonBuilder;
    private Gson gson;
    
    public GsonHolder() {
        this.gsonBuilder = new GsonBuilder();
        GsonHolder.TYPE_ADAPTERS.keySet().forEach(subtype -> this.gsonBuilder.registerTypeAdapter((Type)subtype, GsonHolder.TYPE_ADAPTERS.get(subtype)));
        this.gson = this.gsonBuilder.create();
    }
    
    public GsonBuilder getGsonBuilder() {
        return this.gsonBuilder;
    }
    
    public Gson getGson() {
        return this.gson;
    }
    
    static {
        TYPE_ADAPTERS = new HashMap<Class, JsonDeserializer>() {
            {
                ((HashMap<Class<LinkProductCategory>, LinkProductCategory.Deserializer>)this).put(LinkProductCategory.class, new LinkProductCategory.Deserializer());
                ((HashMap<Class<KeyboardButtonPropertyAction>, KeyboardButtonPropertyAction.Deserializer>)this).put(KeyboardButtonPropertyAction.class, new KeyboardButtonPropertyAction.Deserializer());
                ((HashMap<Class<UnblockScreenItem>, UnblockScreenItem.Deserializer>)this).put(UnblockScreenItem.class, new UnblockScreenItem.Deserializer());
                ((HashMap<Class<ButtonOneOf>, ButtonOneOf.Deserializer>)this).put(ButtonOneOf.class, new ButtonOneOf.Deserializer());
                ((HashMap<Class<NewsfeedItem>, NewsfeedItem.Deserializer>)this).put(NewsfeedItem.class, new NewsfeedItem.Deserializer());
                ((HashMap<Class<PrettyCardOrError>, PrettyCardOrError.Deserializer>)this).put(PrettyCardOrError.class, new PrettyCardOrError.Deserializer());
                ((HashMap<Class<SubscriptionsItem>, SubscriptionsItem.Deserializer>)this).put(SubscriptionsItem.class, new SubscriptionsItem.Deserializer());
                ((HashMap<Class<CommentsItem>, CommentsItem.Deserializer>)this).put(CommentsItem.class, new CommentsItem.Deserializer());
                ((HashMap<Class<AnswerOneOf>, AnswerOneOf.Deserializer>)this).put(AnswerOneOf.class, new AnswerOneOf.Deserializer());
                ((HashMap<Class<CallbackEvent>, CallbackEvent.Deserializer>)this).put(CallbackEvent.class, new CallbackEvent.Deserializer());
            }
        };
    }
}
