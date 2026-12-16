// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class RefundStarPayment extends BaseRequest<RefundStarPayment, BaseResponse>
{
    public RefundStarPayment(final Long userId, final String telegramPaymentChargeId) {
        super(BaseResponse.class);
        ((BaseRequest<RefundStarPayment, R>)this).add("user_id", userId).add("telegram_payment_charge_id", telegramPaymentChargeId);
    }
}
