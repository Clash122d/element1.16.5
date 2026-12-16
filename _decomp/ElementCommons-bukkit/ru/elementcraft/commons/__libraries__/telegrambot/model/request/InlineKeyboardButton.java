// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmOverloads;
import ru.elementcraft.commons.__libraries__.telegrambot.model.WebAppInfo;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003¢\u0006\u0002\u0010\"J\u0092\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00c6\u0001¢\u0006\u0002\u0010<J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0013\u0010=\u001a\u00020\u000f2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010?\u001a\u00020@H\u00d6\u0001J\u0006\u0010A\u001a\u00020\u000fJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u0000J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003J\t\u0010B\u001a\u00020\u0003H\u00d6\u0001J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\f\u001a\u0004\u0018\u00010\r8\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00038\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0015\"\u0004\b&\u0010\u0017R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010'\"\u0004\b(\u0010)R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00038\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0015\"\u0004\b*\u0010\u0017R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0015\"\u0004\b+\u0010\u0017R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0015\"\u0004\b,\u0010\u0017R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010-\"\u0004\b.\u0010/¨\u0006C" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/model/request/InlineKeyboardButton;", "", "text", "", "url", "loginUrl", "Lru/elementcraft/commons/__libraries__/telegrambot/model/request/LoginUrl;", "callbackData", "switchInlineQuery", "switchInlineQueryCurrentChat", "switchInlineQueryChosenChat", "Lru/elementcraft/commons/__libraries__/telegrambot/model/request/SwitchInlineQueryChosenChat;", "callbackGame", "Lru/elementcraft/commons/__libraries__/telegrambot/model/request/CallbackGame;", "pay", "", "webApp", "Lru/elementcraft/commons/__libraries__/telegrambot/model/WebAppInfo;", "copyText", "Lru/elementcraft/commons/__libraries__/telegrambot/model/request/CopyTextButton;", "(Ljava/lang/String;Ljava/lang/String;Lcom/pengrad/telegrambot/model/request/LoginUrl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/pengrad/telegrambot/model/request/SwitchInlineQueryChosenChat;Lcom/pengrad/telegrambot/model/request/CallbackGame;Ljava/lang/Boolean;Lcom/pengrad/telegrambot/model/WebAppInfo;Lcom/pengrad/telegrambot/model/request/CopyTextButton;)V", "()Ljava/lang/String;", "setCallbackData", "(Ljava/lang/String;)V", "()Lcom/pengrad/telegrambot/model/request/CallbackGame;", "setCallbackGame", "(Lcom/pengrad/telegrambot/model/request/CallbackGame;)V", "()Lcom/pengrad/telegrambot/model/request/CopyTextButton;", "setCopyText", "(Lcom/pengrad/telegrambot/model/request/CopyTextButton;)V", "()Lcom/pengrad/telegrambot/model/request/LoginUrl;", "setLoginUrl", "(Lcom/pengrad/telegrambot/model/request/LoginUrl;)V", "getPay", "()Ljava/lang/Boolean;", "setPay", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setSwitchInlineQuery", "()Lcom/pengrad/telegrambot/model/request/SwitchInlineQueryChosenChat;", "setSwitchInlineQueryChosenChat", "(Lcom/pengrad/telegrambot/model/request/SwitchInlineQueryChosenChat;)V", "setSwitchInlineQueryCurrentChat", "setText", "setUrl", "()Lcom/pengrad/telegrambot/model/WebAppInfo;", "setWebApp", "(Lcom/pengrad/telegrambot/model/WebAppInfo;)V", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/pengrad/telegrambot/model/request/LoginUrl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/pengrad/telegrambot/model/request/SwitchInlineQueryChosenChat;Lcom/pengrad/telegrambot/model/request/CallbackGame;Ljava/lang/Boolean;Lcom/pengrad/telegrambot/model/WebAppInfo;Lcom/pengrad/telegrambot/model/request/CopyTextButton;)Lcom/pengrad/telegrambot/model/request/InlineKeyboardButton;", "equals", "other", "hashCode", "", "isPay", "toString", "library" })
public final class InlineKeyboardButton
{
    @Nullable
    private String text;
    @Nullable
    private String url;
    @Nullable
    private LoginUrl loginUrl;
    @Nullable
    private String callbackData;
    @Nullable
    private String switchInlineQuery;
    @Nullable
    private String switchInlineQueryCurrentChat;
    @Nullable
    private SwitchInlineQueryChosenChat switchInlineQueryChosenChat;
    @Nullable
    private CallbackGame callbackGame;
    @Nullable
    private Boolean pay;
    @Nullable
    private WebAppInfo webApp;
    @Nullable
    private CopyTextButton copyText;
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData, @Nullable final String switchInlineQuery, @Nullable final String switchInlineQueryCurrentChat, @Nullable final SwitchInlineQueryChosenChat switchInlineQueryChosenChat, @Nullable final CallbackGame callbackGame, @Nullable final Boolean pay, @Nullable final WebAppInfo webApp, @Nullable final CopyTextButton copyText) {
        this.text = text;
        this.url = url;
        this.loginUrl = loginUrl;
        this.callbackData = callbackData;
        this.switchInlineQuery = switchInlineQuery;
        this.switchInlineQueryCurrentChat = switchInlineQueryCurrentChat;
        this.switchInlineQueryChosenChat = switchInlineQueryChosenChat;
        this.callbackGame = callbackGame;
        this.pay = pay;
        this.webApp = webApp;
        this.copyText = copyText;
    }
    
    @JvmName(name = "text")
    @Nullable
    public final String text() {
        return this.text;
    }
    
    public final void setText(@Nullable final String <set-?>) {
        this.text = <set-?>;
    }
    
    @JvmName(name = "url")
    @Nullable
    public final String url() {
        return this.url;
    }
    
    public final void setUrl(@Nullable final String <set-?>) {
        this.url = <set-?>;
    }
    
    @JvmName(name = "loginUrl")
    @Nullable
    public final LoginUrl loginUrl() {
        return this.loginUrl;
    }
    
    public final void setLoginUrl(@Nullable final LoginUrl <set-?>) {
        this.loginUrl = <set-?>;
    }
    
    @JvmName(name = "callbackData")
    @Nullable
    public final String callbackData() {
        return this.callbackData;
    }
    
    public final void setCallbackData(@Nullable final String <set-?>) {
        this.callbackData = <set-?>;
    }
    
    @JvmName(name = "switchInlineQuery")
    @Nullable
    public final String switchInlineQuery() {
        return this.switchInlineQuery;
    }
    
    public final void setSwitchInlineQuery(@Nullable final String <set-?>) {
        this.switchInlineQuery = <set-?>;
    }
    
    @JvmName(name = "switchInlineQueryCurrentChat")
    @Nullable
    public final String switchInlineQueryCurrentChat() {
        return this.switchInlineQueryCurrentChat;
    }
    
    public final void setSwitchInlineQueryCurrentChat(@Nullable final String <set-?>) {
        this.switchInlineQueryCurrentChat = <set-?>;
    }
    
    @JvmName(name = "switchInlineQueryChosenChat")
    @Nullable
    public final SwitchInlineQueryChosenChat switchInlineQueryChosenChat() {
        return this.switchInlineQueryChosenChat;
    }
    
    public final void setSwitchInlineQueryChosenChat(@Nullable final SwitchInlineQueryChosenChat <set-?>) {
        this.switchInlineQueryChosenChat = <set-?>;
    }
    
    @JvmName(name = "callbackGame")
    @Nullable
    public final CallbackGame callbackGame() {
        return this.callbackGame;
    }
    
    public final void setCallbackGame(@Nullable final CallbackGame <set-?>) {
        this.callbackGame = <set-?>;
    }
    
    @Nullable
    public final Boolean getPay() {
        return this.pay;
    }
    
    public final void setPay(@Nullable final Boolean <set-?>) {
        this.pay = <set-?>;
    }
    
    @JvmName(name = "webApp")
    @Nullable
    public final WebAppInfo webApp() {
        return this.webApp;
    }
    
    public final void setWebApp(@Nullable final WebAppInfo <set-?>) {
        this.webApp = <set-?>;
    }
    
    @JvmName(name = "copyText")
    @Nullable
    public final CopyTextButton copyText() {
        return this.copyText;
    }
    
    public final void setCopyText(@Nullable final CopyTextButton <set-?>) {
        this.copyText = <set-?>;
    }
    
    @NotNull
    public final InlineKeyboardButton url(@NotNull final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton loginUrl(@NotNull final LoginUrl loginUrl) {
        Intrinsics.checkNotNullParameter(loginUrl, "loginUrl");
        this.loginUrl = loginUrl;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton callbackData(@NotNull final String callbackData) {
        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
        this.callbackData = callbackData;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton switchInlineQuery(@NotNull final String switchInlineQuery) {
        Intrinsics.checkNotNullParameter(switchInlineQuery, "switchInlineQuery");
        this.switchInlineQuery = switchInlineQuery;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton switchInlineQueryCurrentChat(@NotNull final String switchInlineQueryCurrentChat) {
        Intrinsics.checkNotNullParameter(switchInlineQueryCurrentChat, "switchInlineQueryCurrentChat");
        this.switchInlineQueryCurrentChat = switchInlineQueryCurrentChat;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton switchInlineQueryChosenChat(@NotNull final SwitchInlineQueryChosenChat switchInlineQueryChosenChat) {
        Intrinsics.checkNotNullParameter(switchInlineQueryChosenChat, "switchInlineQueryChosenChat");
        this.switchInlineQueryChosenChat = switchInlineQueryChosenChat;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton callbackGame(@NotNull final String callbackGame) {
        Intrinsics.checkNotNullParameter(callbackGame, "callbackGame");
        this.callbackGame = CallbackGame.INSTANCE;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton pay() {
        this.pay = true;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton webApp(@NotNull final WebAppInfo webApp) {
        Intrinsics.checkNotNullParameter(webApp, "webApp");
        this.webApp = webApp;
        return this;
    }
    
    @NotNull
    public final InlineKeyboardButton copyText(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.copyText(new CopyTextButton(text));
    }
    
    @NotNull
    public final InlineKeyboardButton copyText(@NotNull final CopyTextButton copyText) {
        Intrinsics.checkNotNullParameter(copyText, "copyText");
        this.copyText = copyText;
        return this;
    }
    
    public final boolean isPay() {
        final Boolean pay = this.pay;
        return pay != null && pay;
    }
    
    @Nullable
    public final String component1() {
        return this.text;
    }
    
    @Nullable
    public final String component2() {
        return this.url;
    }
    
    @Nullable
    public final LoginUrl component3() {
        return this.loginUrl;
    }
    
    @Nullable
    public final String component4() {
        return this.callbackData;
    }
    
    @Nullable
    public final String component5() {
        return this.switchInlineQuery;
    }
    
    @Nullable
    public final String component6() {
        return this.switchInlineQueryCurrentChat;
    }
    
    @Nullable
    public final SwitchInlineQueryChosenChat component7() {
        return this.switchInlineQueryChosenChat;
    }
    
    @Nullable
    public final CallbackGame component8() {
        return this.callbackGame;
    }
    
    @Nullable
    public final Boolean component9() {
        return this.pay;
    }
    
    @Nullable
    public final WebAppInfo component10() {
        return this.webApp;
    }
    
    @Nullable
    public final CopyTextButton component11() {
        return this.copyText;
    }
    
    @NotNull
    public final InlineKeyboardButton copy(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData, @Nullable final String switchInlineQuery, @Nullable final String switchInlineQueryCurrentChat, @Nullable final SwitchInlineQueryChosenChat switchInlineQueryChosenChat, @Nullable final CallbackGame callbackGame, @Nullable final Boolean pay, @Nullable final WebAppInfo webApp, @Nullable final CopyTextButton copyText) {
        return new InlineKeyboardButton(text, url, loginUrl, callbackData, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, callbackGame, pay, webApp, copyText);
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("InlineKeyboardButton(text=").append(this.text).append(", url=").append(this.url).append(", loginUrl=").append(this.loginUrl).append(", callbackData=").append(this.callbackData).append(", switchInlineQuery=").append(this.switchInlineQuery).append(", switchInlineQueryCurrentChat=").append(this.switchInlineQueryCurrentChat).append(", switchInlineQueryChosenChat=").append(this.switchInlineQueryChosenChat).append(", callbackGame=").append(this.callbackGame).append(", pay=").append(this.pay).append(", webApp=").append(this.webApp).append(", copyText=").append(this.copyText).append(')');
        return sb.toString();
    }
    
    @Override
    public int hashCode() {
        int result = (this.text == null) ? 0 : this.text.hashCode();
        result = result * 31 + ((this.url == null) ? 0 : this.url.hashCode());
        result = result * 31 + ((this.loginUrl == null) ? 0 : this.loginUrl.hashCode());
        result = result * 31 + ((this.callbackData == null) ? 0 : this.callbackData.hashCode());
        result = result * 31 + ((this.switchInlineQuery == null) ? 0 : this.switchInlineQuery.hashCode());
        result = result * 31 + ((this.switchInlineQueryCurrentChat == null) ? 0 : this.switchInlineQueryCurrentChat.hashCode());
        result = result * 31 + ((this.switchInlineQueryChosenChat == null) ? 0 : this.switchInlineQueryChosenChat.hashCode());
        result = result * 31 + ((this.callbackGame == null) ? 0 : this.callbackGame.hashCode());
        result = result * 31 + ((this.pay == null) ? 0 : this.pay.hashCode());
        result = result * 31 + ((this.webApp == null) ? 0 : this.webApp.hashCode());
        result = result * 31 + ((this.copyText == null) ? 0 : this.copyText.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InlineKeyboardButton)) {
            return false;
        }
        final InlineKeyboardButton inlineKeyboardButton = (InlineKeyboardButton)other;
        return Intrinsics.areEqual(this.text, inlineKeyboardButton.text) && Intrinsics.areEqual(this.url, inlineKeyboardButton.url) && Intrinsics.areEqual(this.loginUrl, inlineKeyboardButton.loginUrl) && Intrinsics.areEqual(this.callbackData, inlineKeyboardButton.callbackData) && Intrinsics.areEqual(this.switchInlineQuery, inlineKeyboardButton.switchInlineQuery) && Intrinsics.areEqual(this.switchInlineQueryCurrentChat, inlineKeyboardButton.switchInlineQueryCurrentChat) && Intrinsics.areEqual(this.switchInlineQueryChosenChat, inlineKeyboardButton.switchInlineQueryChosenChat) && Intrinsics.areEqual(this.callbackGame, inlineKeyboardButton.callbackGame) && Intrinsics.areEqual(this.pay, inlineKeyboardButton.pay) && Intrinsics.areEqual(this.webApp, inlineKeyboardButton.webApp) && Intrinsics.areEqual(this.copyText, inlineKeyboardButton.copyText);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData, @Nullable final String switchInlineQuery, @Nullable final String switchInlineQueryCurrentChat, @Nullable final SwitchInlineQueryChosenChat switchInlineQueryChosenChat, @Nullable final CallbackGame callbackGame, @Nullable final Boolean pay, @Nullable final WebAppInfo webApp) {
        this(text, url, loginUrl, callbackData, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, callbackGame, pay, webApp, null, 1024, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData, @Nullable final String switchInlineQuery, @Nullable final String switchInlineQueryCurrentChat, @Nullable final SwitchInlineQueryChosenChat switchInlineQueryChosenChat, @Nullable final CallbackGame callbackGame, @Nullable final Boolean pay) {
        this(text, url, loginUrl, callbackData, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, callbackGame, pay, null, null, 1536, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData, @Nullable final String switchInlineQuery, @Nullable final String switchInlineQueryCurrentChat, @Nullable final SwitchInlineQueryChosenChat switchInlineQueryChosenChat, @Nullable final CallbackGame callbackGame) {
        this(text, url, loginUrl, callbackData, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, callbackGame, null, null, null, 1792, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData, @Nullable final String switchInlineQuery, @Nullable final String switchInlineQueryCurrentChat, @Nullable final SwitchInlineQueryChosenChat switchInlineQueryChosenChat) {
        this(text, url, loginUrl, callbackData, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, null, null, null, null, 1920, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData, @Nullable final String switchInlineQuery, @Nullable final String switchInlineQueryCurrentChat) {
        this(text, url, loginUrl, callbackData, switchInlineQuery, switchInlineQueryCurrentChat, null, null, null, null, null, 1984, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData, @Nullable final String switchInlineQuery) {
        this(text, url, loginUrl, callbackData, switchInlineQuery, null, null, null, null, null, null, 2016, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl, @Nullable final String callbackData) {
        this(text, url, loginUrl, callbackData, null, null, null, null, null, null, null, 2032, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url, @Nullable final LoginUrl loginUrl) {
        this(text, url, loginUrl, null, null, null, null, null, null, null, null, 2040, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text, @Nullable final String url) {
        this(text, url, null, null, null, null, null, null, null, null, null, 2044, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton(@Nullable final String text) {
        this(text, null, null, null, null, null, null, null, null, null, null, 2046, null);
    }
    
    @JvmOverloads
    public InlineKeyboardButton() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }
}
