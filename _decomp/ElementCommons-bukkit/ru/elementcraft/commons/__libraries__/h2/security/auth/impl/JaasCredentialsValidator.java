// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth.impl;

import javax.security.auth.callback.UnsupportedCallbackException;
import java.io.IOException;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.login.LoginContext;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationInfo;
import ru.elementcraft.commons.__libraries__.h2.security.auth.ConfigProperties;
import ru.elementcraft.commons.__libraries__.h2.api.CredentialsValidator;

public class JaasCredentialsValidator implements CredentialsValidator
{
    public static final String DEFAULT_APPNAME = "h2";
    private String appName;
    
    public JaasCredentialsValidator() {
        this("h2");
    }
    
    public JaasCredentialsValidator(final String appName) {
        this.appName = appName;
    }
    
    @Override
    public void configure(final ConfigProperties configProperties) {
        this.appName = configProperties.getStringValue("appName", this.appName);
    }
    
    @Override
    public boolean validateCredentials(final AuthenticationInfo authenticationInfo) throws Exception {
        final LoginContext loginContext = new LoginContext(this.appName, new AuthenticationInfoCallbackHandler(authenticationInfo));
        loginContext.login();
        authenticationInfo.setNestedIdentity(loginContext.getSubject());
        return true;
    }
    
    static class AuthenticationInfoCallbackHandler implements CallbackHandler
    {
        AuthenticationInfo authenticationInfo;
        
        AuthenticationInfoCallbackHandler(final AuthenticationInfo authenticationInfo) {
            this.authenticationInfo = authenticationInfo;
        }
        
        @Override
        public void handle(final Callback[] array) throws IOException, UnsupportedCallbackException {
            for (int i = 0; i < array.length; ++i) {
                if (array[i] instanceof NameCallback) {
                    ((NameCallback)array[i]).setName(this.authenticationInfo.getUserName());
                }
                else if (array[i] instanceof PasswordCallback) {
                    ((PasswordCallback)array[i]).setPassword(this.authenticationInfo.getPassword().toCharArray());
                }
            }
        }
    }
}
