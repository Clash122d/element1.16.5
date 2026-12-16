// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility;

import ru.elementcraft.commons.__libraries__.com.google.gson.FieldNamingPolicy;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.PaidMediaTypeAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMedia;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.TransactionPartnerTypeAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner.TransactionPartner;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.RevenueWithdrawalStateTypeAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal.RevenueWithdrawalState;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.BackgroundFillAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundFill;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.BackgroundTypeAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground.BackgroundType;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.MaybeInaccessibleMessageTypeAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.MaybeInaccessibleMessage;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.ChatBoostSourceTypeAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source.ChatBoostSource;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.MessageOriginTypeAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.message.origin.MessageOrigin;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.gson.ReactionTypeAdapter;
import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionType;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Update;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;

public class BotUtils
{
    public static final Gson GSON;
    
    private BotUtils() {
    }
    
    public static Update parseUpdate(final String update) {
        return BotUtils.GSON.fromJson(update, Update.class);
    }
    
    public static Update parseUpdate(final Reader reader) {
        return BotUtils.GSON.fromJson(reader, Update.class);
    }
    
    public static byte[] getBytesFromInputStream(final InputStream is) throws IOException {
        final ByteArrayOutputStream os = new ByteArrayOutputStream();
        final byte[] buffer = new byte[65535];
        for (int len = is.read(buffer); len != -1; len = is.read(buffer)) {
            os.write(buffer, 0, len);
        }
        return os.toByteArray();
    }
    
    public static <R> R fromJson(final String jsonString, final Class<R> resClass) {
        return BotUtils.GSON.fromJson(jsonString, resClass);
    }
    
    public static String toJson(final Object obj) {
        return BotUtils.GSON.toJson(obj);
    }
    
    static {
        GSON = new GsonBuilder().registerTypeAdapter(ReactionType.class, new ReactionTypeAdapter()).registerTypeAdapter(MessageOrigin.class, new MessageOriginTypeAdapter()).registerTypeAdapter(ChatBoostSource.class, new ChatBoostSourceTypeAdapter()).registerTypeAdapter(MaybeInaccessibleMessage.class, new MaybeInaccessibleMessageTypeAdapter()).registerTypeAdapter(BackgroundType.class, new BackgroundTypeAdapter()).registerTypeAdapter(BackgroundFill.class, new BackgroundFillAdapter()).registerTypeAdapter(RevenueWithdrawalState.class, new RevenueWithdrawalStateTypeAdapter()).registerTypeAdapter(TransactionPartner.class, TransactionPartnerTypeAdapter.INSTANCE).registerTypeAdapter(PaidMedia.class, new PaidMediaTypeAdapter()).setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).create();
    }
}
