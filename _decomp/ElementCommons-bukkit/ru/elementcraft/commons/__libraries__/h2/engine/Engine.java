// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.util.ThreadDeadlockDetector;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.api.DatabaseEventListener;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationException;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.util.Map;

public final class Engine
{
    private static final Map<String, DatabaseHolder> DATABASES;
    private static volatile long WRONG_PASSWORD_DELAY;
    private static boolean JMX;
    
    private static SessionLocal openSession(final ConnectionInfo connectionInfo, final boolean b, final boolean b2, final String s) {
        final String name = connectionInfo.getName();
        connectionInfo.removeProperty("NO_UPGRADE", false);
        final boolean property = connectionInfo.getProperty("OPEN_NEW", false);
        boolean b3 = false;
        User masterUser = null;
        DatabaseHolder databaseHolder;
        if (!connectionInfo.isUnnamedInMemory()) {
            synchronized (Engine.DATABASES) {
                databaseHolder = Engine.DATABASES.computeIfAbsent(name, p0 -> new DatabaseHolder());
            }
        }
        else {
            databaseHolder = new DatabaseHolder();
        }
        Database database;
        synchronized (databaseHolder) {
            database = databaseHolder.database;
            if (database == null || property) {
                if (connectionInfo.isPersistent()) {
                    String s2;
                    if (connectionInfo.getProperty("MV_STORE") == null) {
                        s2 = name + ".mv.db";
                        if (!FileUtils.exists(s2)) {
                            throwNotFound(b, b2, name);
                            final String string = name + ".data.db";
                            if (FileUtils.exists(string)) {
                                throw DbException.getFileVersionError(string);
                            }
                            s2 = null;
                        }
                    }
                    else {
                        s2 = name + ".mv.db";
                        if (!FileUtils.exists(s2)) {
                            throwNotFound(b, b2, name);
                            s2 = null;
                        }
                    }
                    if (s2 != null && !FileUtils.canWrite(s2)) {
                        connectionInfo.setProperty("ACCESS_MODE_DATA", "r");
                    }
                }
                else {
                    throwNotFound(b, b2, name);
                }
                database = new Database(connectionInfo, s);
                b3 = true;
                boolean b4 = false;
                final Iterator<RightOwner> iterator = database.getAllUsersAndRoles().iterator();
                while (iterator.hasNext()) {
                    if (iterator.next() instanceof User) {
                        b4 = true;
                        break;
                    }
                }
                if (!b4) {
                    masterUser = new User(database, database.allocateObjectId(), connectionInfo.getUserName(), false);
                    masterUser.setAdmin(true);
                    masterUser.setUserPasswordHash(connectionInfo.getUserPasswordHash());
                    database.setMasterUser(masterUser);
                }
                databaseHolder.database = database;
            }
        }
        if (b3) {
            database.opened();
        }
        if (database.isClosing()) {
            return null;
        }
        if (masterUser == null) {
            if (database.validateFilePasswordHash(s, connectionInfo.getFilePasswordHash())) {
                if (connectionInfo.getProperty("AUTHREALM") == null) {
                    masterUser = database.findUser(connectionInfo.getUserName());
                    if (masterUser != null && !masterUser.validateUserPasswordHash(connectionInfo.getUserPasswordHash())) {
                        masterUser = null;
                    }
                }
                else {
                    if (database.getAuthenticator() == null) {
                        throw DbException.get(90144, name);
                    }
                    try {
                        masterUser = database.getAuthenticator().authenticate(new AuthenticationInfo(connectionInfo), database);
                    }
                    catch (final AuthenticationException ex) {
                        database.getTrace(2).error(ex, "an error occurred during authentication; user: \"" + connectionInfo.getUserName() + "\"");
                    }
                }
            }
            if (b3 && (masterUser == null || !masterUser.isAdmin())) {
                database.setEventListener(null);
            }
        }
        if (masterUser == null) {
            final DbException value = DbException.get(28000);
            database.getTrace(2).error(value, "wrong user or password; user: \"" + connectionInfo.getUserName() + "\"");
            database.removeSession(null);
            throw value;
        }
        connectionInfo.cleanAuthenticationInfo();
        checkClustering(connectionInfo, database);
        final SessionLocal session = database.createSession(masterUser, connectionInfo.getNetworkConnectionInfo());
        if (session == null) {
            return null;
        }
        if (connectionInfo.getProperty("OLD_INFORMATION_SCHEMA", false)) {
            session.setOldInformationSchema(true);
        }
        if (connectionInfo.getProperty("JMX", false)) {
            try {
                Utils.callStaticMethod("ru.elementcraft.commons.__libraries__.h2.jmx.DatabaseInfo.registerMBean", connectionInfo, database);
            }
            catch (final Exception ex2) {
                database.removeSession(session);
                throw DbException.get(50100, ex2, "JMX");
            }
            Engine.JMX = true;
        }
        return session;
    }
    
    private static void throwNotFound(final boolean b, final boolean b2, final String s) {
        if (b) {
            throw DbException.get(90146, s);
        }
        if (b2) {
            throw DbException.get(90149, s);
        }
    }
    
    public static SessionLocal createSession(final ConnectionInfo connectionInfo) {
        try {
            final SessionLocal openSession = openSession(connectionInfo);
            validateUserAndPassword(true);
            return openSession;
        }
        catch (final DbException ex) {
            if (ex.getErrorCode() == 28000) {
                validateUserAndPassword(false);
            }
            throw ex;
        }
    }
    
    private static SessionLocal openSession(final ConnectionInfo connectionInfo) {
        final boolean removeProperty = connectionInfo.removeProperty("IFEXISTS", false);
        final boolean removeProperty2 = connectionInfo.removeProperty("FORBID_CREATION", false);
        final boolean removeProperty3 = connectionInfo.removeProperty("IGNORE_UNKNOWN_SETTINGS", false);
        final String removeProperty4 = connectionInfo.removeProperty("CIPHER", null);
        final String removeProperty5 = connectionInfo.removeProperty("INIT", null);
        final long nanoTime = System.nanoTime();
        SessionLocal openSession;
        while (true) {
            openSession = openSession(connectionInfo, removeProperty, removeProperty2, removeProperty4);
            if (openSession != null) {
                break;
            }
            if (System.nanoTime() - nanoTime > 60000000000L) {
                throw DbException.get(90020, "Waited for database closing longer than 1 minute");
            }
            try {
                Thread.sleep(1L);
                continue;
            }
            catch (final InterruptedException ex) {
                throw DbException.get(90121);
            }
            break;
        }
        synchronized (openSession) {
            openSession.setAllowLiterals(true);
            final DbSettings default1 = DbSettings.DEFAULT;
            for (final String str : connectionInfo.getKeys()) {
                if (!default1.containsKey(str)) {
                    final String property = connectionInfo.getProperty(str);
                    final StringBuilder append = new StringBuilder("SET ").append(str).append(' ');
                    if (!ParserUtil.isSimpleIdentifier(str, false, false)) {
                        if (!str.equalsIgnoreCase("TIME ZONE")) {
                            throw DbException.get(90113, str);
                        }
                        StringUtils.quoteStringSQL(append, property);
                    }
                    else {
                        append.append(property);
                    }
                    try {
                        openSession.prepareLocal(append.toString()).executeUpdate(null);
                    }
                    catch (final DbException ex2) {
                        if (ex2.getErrorCode() == 90040) {
                            openSession.getTrace().error(ex2, "admin rights required; user: \"" + connectionInfo.getUserName() + "\"");
                        }
                        else {
                            openSession.getTrace().error(ex2, "");
                        }
                        if (!removeProperty3) {
                            openSession.close();
                            throw ex2;
                        }
                    }
                }
            }
            final TimeZoneProvider timeZone = connectionInfo.getTimeZone();
            if (timeZone != null) {
                openSession.setTimeZone(timeZone);
            }
            if (removeProperty5 != null) {
                try {
                    openSession.prepareLocal(removeProperty5).executeUpdate(null);
                }
                catch (final DbException ex3) {
                    if (!removeProperty3) {
                        openSession.close();
                        throw ex3;
                    }
                }
            }
            openSession.setAllowLiterals(false);
            openSession.commit(true);
        }
        return openSession;
    }
    
    private static void checkClustering(final ConnectionInfo connectionInfo, final Database database) {
        final String property = connectionInfo.getProperty(12, null);
        if ("''".equals(property)) {
            return;
        }
        final String cluster = database.getCluster();
        if ("''".equals(cluster) || "TRUE".equals(property) || Objects.equals(property, cluster)) {
            return;
        }
        if (cluster.equals("''")) {
            throw DbException.get(90093);
        }
        throw DbException.get(90094, cluster);
    }
    
    static void close(final String s) {
        if (Engine.JMX) {
            try {
                Utils.callStaticMethod("ru.elementcraft.commons.__libraries__.h2.jmx.DatabaseInfo.unregisterMBean", s);
            }
            catch (final Exception ex) {
                throw DbException.get(50100, ex, "JMX");
            }
        }
        synchronized (Engine.DATABASES) {
            Engine.DATABASES.remove(s);
        }
    }
    
    private static void validateUserAndPassword(final boolean b) {
        final int delay_WRONG_PASSWORD_MIN = SysProperties.DELAY_WRONG_PASSWORD_MIN;
        if (b) {
            final long wrong_PASSWORD_DELAY = Engine.WRONG_PASSWORD_DELAY;
            if (wrong_PASSWORD_DELAY > delay_WRONG_PASSWORD_MIN && wrong_PASSWORD_DELAY > 0L) {
                synchronized (Engine.class) {
                    final long millis = MathUtils.secureRandomInt((int)wrong_PASSWORD_DELAY);
                    try {
                        Thread.sleep(millis);
                    }
                    catch (final InterruptedException ex) {}
                    Engine.WRONG_PASSWORD_DELAY = delay_WRONG_PASSWORD_MIN;
                }
            }
        }
        else {
            synchronized (Engine.class) {
                final long wrong_PASSWORD_DELAY2 = Engine.WRONG_PASSWORD_DELAY;
                int delay_WRONG_PASSWORD_MAX = SysProperties.DELAY_WRONG_PASSWORD_MAX;
                if (delay_WRONG_PASSWORD_MAX <= 0) {
                    delay_WRONG_PASSWORD_MAX = Integer.MAX_VALUE;
                }
                Engine.WRONG_PASSWORD_DELAY += Engine.WRONG_PASSWORD_DELAY;
                if (Engine.WRONG_PASSWORD_DELAY > delay_WRONG_PASSWORD_MAX || Engine.WRONG_PASSWORD_DELAY < 0L) {
                    Engine.WRONG_PASSWORD_DELAY = delay_WRONG_PASSWORD_MAX;
                }
                if (delay_WRONG_PASSWORD_MIN > 0) {
                    final long millis2 = wrong_PASSWORD_DELAY2 + Math.abs(MathUtils.secureRandomLong() % 100L);
                    try {
                        Thread.sleep(millis2);
                    }
                    catch (final InterruptedException ex2) {}
                }
                throw DbException.get(28000);
            }
        }
    }
    
    private Engine() {
    }
    
    static {
        DATABASES = new HashMap<String, DatabaseHolder>();
        Engine.WRONG_PASSWORD_DELAY = SysProperties.DELAY_WRONG_PASSWORD_MIN;
        if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
            ThreadDeadlockDetector.init();
        }
    }
    
    private static final class DatabaseHolder
    {
        volatile Database database;
        
        DatabaseHolder() {
        }
    }
}
