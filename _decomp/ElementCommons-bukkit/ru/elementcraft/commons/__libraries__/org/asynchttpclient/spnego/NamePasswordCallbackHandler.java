// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego;

import java.lang.reflect.Method;
import java.io.IOException;
import javax.security.auth.callback.UnsupportedCallbackException;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.Callback;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import javax.security.auth.callback.CallbackHandler;

public class NamePasswordCallbackHandler implements CallbackHandler
{
    private final Logger log;
    private static final String PASSWORD_CALLBACK_NAME = "setObject";
    private static final Class<?>[] PASSWORD_CALLBACK_TYPES;
    private String username;
    private String password;
    private String passwordCallbackName;
    
    public NamePasswordCallbackHandler(final String username, final String password) {
        this(username, password, null);
    }
    
    public NamePasswordCallbackHandler(final String username, final String password, final String passwordCallbackName) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.username = username;
        this.password = password;
        this.passwordCallbackName = passwordCallbackName;
    }
    
    @Override
    public void handle(final Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (int i = 0; i < callbacks.length; ++i) {
            final Callback callback = callbacks[i];
            if (!this.handleCallback(callback)) {
                if (callback instanceof NameCallback) {
                    ((NameCallback)callback).setName(this.username);
                }
                else if (callback instanceof PasswordCallback) {
                    final PasswordCallback pwCallback = (PasswordCallback)callback;
                    pwCallback.setPassword(this.password.toCharArray());
                }
                else if (!this.invokePasswordCallback(callback)) {
                    final String errorMsg = "Unsupported callback type " + callbacks[i].getClass().getName();
                    this.log.info(errorMsg);
                    throw new UnsupportedCallbackException(callbacks[i], errorMsg);
                }
            }
        }
    }
    
    protected boolean handleCallback(final Callback callback) {
        return false;
    }
    
    private boolean invokePasswordCallback(final Callback callback) {
        final String cbname = (this.passwordCallbackName == null) ? "setObject" : this.passwordCallbackName;
        final Class<?>[] password_CALLBACK_TYPES = NamePasswordCallbackHandler.PASSWORD_CALLBACK_TYPES;
        final int length = password_CALLBACK_TYPES.length;
        int i = 0;
        while (i < length) {
            final Class<?> arg = password_CALLBACK_TYPES[i];
            try {
                final Method method = callback.getClass().getMethod(cbname, arg);
                final Object[] args = { (arg == String.class) ? this.password : this.password.toCharArray() };
                method.invoke(callback, args);
                return true;
            }
            catch (final Exception e) {
                this.log.debug(e.toString());
                ++i;
                continue;
            }
            break;
        }
        return false;
    }
    
    static {
        PASSWORD_CALLBACK_TYPES = new Class[] { Object.class, char[].class, String.class };
    }
}
