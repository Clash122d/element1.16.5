// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

import ru.elementcraft.commons.__libraries__.h2.engine.UserBuilder;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Role;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import java.util.Iterator;
import java.util.Collection;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.h2.security.auth.impl.AssignRealmNameRole;
import ru.elementcraft.commons.__libraries__.h2.security.auth.impl.JaasCredentialsValidator;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.api.UserToRolesMapper;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.api.CredentialsValidator;
import java.util.Map;

public class DefaultAuthenticator implements Authenticator
{
    public static final String DEFAULT_REALMNAME = "H2";
    private Map<String, CredentialsValidator> realms;
    private List<UserToRolesMapper> userToRolesMappers;
    private boolean allowUserRegistration;
    private boolean persistUsers;
    private boolean createMissingRoles;
    private boolean skipDefaultInitialization;
    private boolean initialized;
    private static DefaultAuthenticator instance;
    
    protected static final DefaultAuthenticator getInstance() {
        if (DefaultAuthenticator.instance == null) {
            DefaultAuthenticator.instance = new DefaultAuthenticator();
        }
        return DefaultAuthenticator.instance;
    }
    
    public DefaultAuthenticator() {
        this.realms = new HashMap<String, CredentialsValidator>();
        this.userToRolesMappers = new ArrayList<UserToRolesMapper>();
    }
    
    public DefaultAuthenticator(final boolean skipDefaultInitialization) {
        this.realms = new HashMap<String, CredentialsValidator>();
        this.userToRolesMappers = new ArrayList<UserToRolesMapper>();
        this.skipDefaultInitialization = skipDefaultInitialization;
    }
    
    public boolean isPersistUsers() {
        return this.persistUsers;
    }
    
    public void setPersistUsers(final boolean persistUsers) {
        this.persistUsers = persistUsers;
    }
    
    public boolean isAllowUserRegistration() {
        return this.allowUserRegistration;
    }
    
    public void setAllowUserRegistration(final boolean allowUserRegistration) {
        this.allowUserRegistration = allowUserRegistration;
    }
    
    public boolean isCreateMissingRoles() {
        return this.createMissingRoles;
    }
    
    public void setCreateMissingRoles(final boolean createMissingRoles) {
        this.createMissingRoles = createMissingRoles;
    }
    
    public void addRealm(final String s, final CredentialsValidator credentialsValidator) {
        this.realms.put(StringUtils.toUpperEnglish(s), credentialsValidator);
    }
    
    public List<UserToRolesMapper> getUserToRolesMappers() {
        return this.userToRolesMappers;
    }
    
    public void setUserToRolesMappers(final UserToRolesMapper... array) {
        final ArrayList userToRolesMappers = new ArrayList();
        for (int length = array.length, i = 0; i < length; ++i) {
            userToRolesMappers.add(array[i]);
        }
        this.userToRolesMappers = userToRolesMappers;
    }
    
    @Override
    public void init(final Database database) throws AuthConfigException {
        if (this.skipDefaultInitialization) {
            return;
        }
        if (this.initialized) {
            return;
        }
        synchronized (this) {
            if (this.initialized) {
                return;
            }
            final Trace trace = database.getTrace(2);
            URL obj = null;
            try {
                final String auth_CONFIG_FILE = SysProperties.AUTH_CONFIG_FILE;
                if (auth_CONFIG_FILE != null) {
                    if (trace.isDebugEnabled()) {
                        trace.debug("DefaultAuthenticator.config: configuration read from system property h2auth.configurationfile={0}", auth_CONFIG_FILE);
                    }
                    obj = new URL(auth_CONFIG_FILE);
                }
                if (obj == null) {
                    if (trace.isDebugEnabled()) {
                        trace.debug("DefaultAuthenticator.config: default configuration");
                    }
                    this.defaultConfiguration();
                }
                else {
                    this.configureFromUrl(obj);
                }
            }
            catch (final Exception ex) {
                trace.error(ex, "DefaultAuthenticator.config: an error occurred during configuration from {0} ", obj);
                throw new AuthConfigException("Failed to configure authentication from " + obj, ex);
            }
            this.initialized = true;
        }
    }
    
    private void defaultConfiguration() {
        this.createMissingRoles = false;
        this.allowUserRegistration = true;
        this.realms = new HashMap<String, CredentialsValidator>();
        final JaasCredentialsValidator jaasCredentialsValidator = new JaasCredentialsValidator();
        jaasCredentialsValidator.configure(new ConfigProperties());
        this.realms.put("H2", jaasCredentialsValidator);
        final AssignRealmNameRole assignRealmNameRole = new AssignRealmNameRole();
        assignRealmNameRole.configure(new ConfigProperties());
        this.userToRolesMappers.add(assignRealmNameRole);
    }
    
    public void configureFromUrl(final URL url) throws AuthenticationException, SAXException, IOException, ParserConfigurationException {
        this.configureFrom(H2AuthConfigXml.parseFrom(url));
    }
    
    private void configureFrom(final H2AuthConfig h2AuthConfig) throws AuthenticationException {
        this.allowUserRegistration = h2AuthConfig.isAllowUserRegistration();
        this.createMissingRoles = h2AuthConfig.isCreateMissingRoles();
        final HashMap realms = new HashMap();
        for (final RealmConfig realmConfig : h2AuthConfig.getRealms()) {
            final String name = realmConfig.getName();
            if (name == null) {
                throw new AuthenticationException("Missing realm name");
            }
            final String upperCase = name.toUpperCase();
            CredentialsValidator value;
            try {
                value = (CredentialsValidator)Class.forName(realmConfig.getValidatorClass()).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final Exception ex) {
                throw new AuthenticationException("invalid validator class fo realm " + upperCase, ex);
            }
            value.configure(new ConfigProperties(realmConfig.getProperties()));
            if (realms.putIfAbsent(realmConfig.getName().toUpperCase(), value) != null) {
                throw new AuthenticationException("Duplicate realm " + realmConfig.getName());
            }
        }
        this.realms = realms;
        final ArrayList userToRolesMappers = new ArrayList();
        for (final UserToRolesMapperConfig userToRolesMapperConfig : h2AuthConfig.getUserToRolesMappers()) {
            UserToRolesMapper userToRolesMapper;
            try {
                userToRolesMapper = (UserToRolesMapper)Class.forName(userToRolesMapperConfig.getClassName()).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final Exception ex2) {
                throw new AuthenticationException("Invalid class in UserToRolesMapperConfig", ex2);
            }
            userToRolesMapper.configure(new ConfigProperties(userToRolesMapperConfig.getProperties()));
            userToRolesMappers.add(userToRolesMapper);
        }
        this.userToRolesMappers = userToRolesMappers;
    }
    
    private boolean updateRoles(final AuthenticationInfo authenticationInfo, final User user, final Database database) throws AuthenticationException {
        boolean b = false;
        final HashSet set = new HashSet();
        final Iterator<UserToRolesMapper> iterator = this.userToRolesMappers.iterator();
        while (iterator.hasNext()) {
            final Collection<String> mapUserToRoles = iterator.next().mapUserToRoles(authenticationInfo);
            if (mapUserToRoles != null && !mapUserToRoles.isEmpty()) {
                set.addAll(mapUserToRoles);
            }
        }
        for (final String s : set) {
            if (s != null) {
                if (s.isEmpty()) {
                    continue;
                }
                Role role = database.findRole(s);
                if (role == null && this.isCreateMissingRoles()) {
                    synchronized (database.getSystemSession()) {
                        role = new Role(database, database.allocateObjectId(), s, false);
                        database.addDatabaseObject(database.getSystemSession(), role);
                        database.getSystemSession().commit(false);
                        b = true;
                    }
                }
                if (role == null) {
                    continue;
                }
                if (user.getRightForRole(role) != null) {
                    continue;
                }
                final Right right = new Right(database, -1, user, role);
                right.setTemporary(true);
                user.grantRole(role, right);
            }
        }
        return b;
    }
    
    @Override
    public final User authenticate(final AuthenticationInfo authenticationInfo, final Database database) throws AuthenticationException {
        final String fullyQualifiedName = authenticationInfo.getFullyQualifiedName();
        User user = database.findUser(fullyQualifiedName);
        if (user == null && !this.isAllowUserRegistration()) {
            throw new AuthenticationException("User " + fullyQualifiedName + " not found in db");
        }
        final CredentialsValidator credentialsValidator = this.realms.get(authenticationInfo.getRealm());
        if (credentialsValidator == null) {
            throw new AuthenticationException("realm " + authenticationInfo.getRealm() + " not configured");
        }
        try {
            if (!credentialsValidator.validateCredentials(authenticationInfo)) {
                return null;
            }
        }
        catch (final Exception ex) {
            throw new AuthenticationException(ex);
        }
        if (user == null) {
            synchronized (database.getSystemSession()) {
                user = UserBuilder.buildUser(authenticationInfo, database, this.isPersistUsers());
                database.addDatabaseObject(database.getSystemSession(), user);
                database.getSystemSession().commit(false);
            }
        }
        user.revokeTemporaryRightsOnRoles();
        this.updateRoles(authenticationInfo, user, database);
        return user;
    }
}
