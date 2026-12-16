// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.utility.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal.RevenueWithdrawalStateFailed;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal.RevenueWithdrawalStateSucceeded;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal.RevenueWithdrawalStatePending;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal.RevenueWithdrawalState;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;

public class RevenueWithdrawalStateTypeAdapter implements JsonDeserializer<RevenueWithdrawalState>
{
    @Override
    public RevenueWithdrawalState deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final JsonPrimitive primitive = object.getAsJsonPrimitive("type");
        final String discriminator = (primitive != null) ? primitive.getAsString() : "unknown";
        if ("pending".equals(discriminator)) {
            return context.deserialize(object, RevenueWithdrawalStatePending.class);
        }
        if ("succeeded".equals(discriminator)) {
            return context.deserialize(object, RevenueWithdrawalStateSucceeded.class);
        }
        if ("failed".equals(discriminator)) {
            return context.deserialize(object, RevenueWithdrawalStateFailed.class);
        }
        return new RevenueWithdrawalState(discriminator);
    }
}
