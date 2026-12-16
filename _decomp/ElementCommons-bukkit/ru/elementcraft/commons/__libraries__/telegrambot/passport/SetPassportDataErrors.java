// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.request.BaseRequest;

public class SetPassportDataErrors extends BaseRequest<SetPassportDataErrors, BaseResponse>
{
    public SetPassportDataErrors(final long userId, final PassportElementError... errors) {
        super(BaseResponse.class);
        ((BaseRequest<SetPassportDataErrors, R>)this).add("user_id", userId).add("errors", errors);
    }
}
