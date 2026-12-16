// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner.TransactionPartnerOther;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner.TransactionPartnerTelegramApi;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner.TransactionPartnerTelegramAds;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner.TransactionPartnerFragment;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Reflection;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner.TransactionPartnerUser;
import kotlin.Pair;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import kotlin.reflect.KClass;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.partner.TransactionPartner;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/utility/gson/TransactionPartnerTypeAdapter;", "Lru/elementcraft/commons/__libraries__/com/google/gson/JsonDeserializer;", "Lru/elementcraft/commons/__libraries__/telegrambot/model/stars/partner/TransactionPartner;", "()V", "typeMapping", "", "", "Lkotlin/reflect/KClass;", "deserialize", "element", "Lru/elementcraft/commons/__libraries__/com/google/gson/JsonElement;", "type", "Ljava/lang/reflect/Type;", "context", "Lru/elementcraft/commons/__libraries__/com/google/gson/JsonDeserializationContext;", "library" })
public final class TransactionPartnerTypeAdapter implements JsonDeserializer<TransactionPartner>
{
    @NotNull
    public static final TransactionPartnerTypeAdapter INSTANCE;
    @NotNull
    private static final Map<String, KClass<? extends TransactionPartner>> typeMapping;
    
    private TransactionPartnerTypeAdapter() {
    }
    
    @NotNull
    @Override
    public TransactionPartner deserialize(@NotNull final JsonElement element, @NotNull final Type type, @NotNull final JsonDeserializationContext context) throws JsonParseException {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        final JsonObject obj = element.getAsJsonObject();
        final JsonPrimitive asJsonPrimitive = obj.getAsJsonPrimitive("type");
        String s = (asJsonPrimitive != null) ? asJsonPrimitive.getAsString() : null;
        if (s == null) {
            s = "unknown";
        }
        final String discriminator = s;
        final KClass kClass = TransactionPartnerTypeAdapter.typeMapping.get(discriminator);
        TransactionPartner transactionPartner;
        if (kClass != null) {
            final KClass it = kClass;
            final int n = 0;
            transactionPartner = context.deserialize(obj, JvmClassMappingKt.getJavaClass((KClass<Object>)it));
        }
        else {
            transactionPartner = null;
        }
        final TransactionPartner transactionPartner2 = transactionPartner;
        return (transactionPartner2 == null) ? new TransactionPartner(discriminator) : transactionPartner2;
    }
    
    static {
        INSTANCE = new TransactionPartnerTypeAdapter();
        typeMapping = MapsKt__MapsKt.mapOf(TuplesKt.to("user", Reflection.getOrCreateKotlinClass(TransactionPartnerUser.class)), TuplesKt.to("fragment", Reflection.getOrCreateKotlinClass(TransactionPartnerFragment.class)), TuplesKt.to("telegram_ads", Reflection.getOrCreateKotlinClass(TransactionPartnerTelegramAds.class)), TuplesKt.to("telegram_api", Reflection.getOrCreateKotlinClass(TransactionPartnerTelegramApi.class)), TuplesKt.to("other", Reflection.getOrCreateKotlinClass(TransactionPartnerOther.class)));
    }
}
