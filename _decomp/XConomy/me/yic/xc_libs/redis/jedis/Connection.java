// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisDataException;
import java.util.ArrayList;
import java.util.List;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.util.IOUtils;
import java.io.IOException;
import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import java.net.SocketException;
import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import me.yic.xc_libs.redis.jedis.util.RedisInputStream;
import me.yic.xc_libs.redis.jedis.util.RedisOutputStream;
import java.net.Socket;
import java.io.Closeable;

public class Connection implements Closeable
{
    private ConnectionPool memberOf;
    private final JedisSocketFactory socketFactory;
    private Socket socket;
    private RedisOutputStream outputStream;
    private RedisInputStream inputStream;
    private int soTimeout;
    private int infiniteSoTimeout;
    private boolean broken;
    
    public Connection() {
        this("127.0.0.1", 6379);
    }
    
    public Connection(final String host, final int port) {
        this(new HostAndPort(host, port));
    }
    
    public Connection(final HostAndPort hostAndPort) {
        this(new DefaultJedisSocketFactory(hostAndPort));
    }
    
    public Connection(final HostAndPort hostAndPort, final JedisClientConfig clientConfig) {
        this(new DefaultJedisSocketFactory(hostAndPort, clientConfig));
        this.infiniteSoTimeout = clientConfig.getBlockingSocketTimeoutMillis();
        this.initializeFromClientConfig(clientConfig);
    }
    
    public Connection(final JedisSocketFactory socketFactory, final JedisClientConfig clientConfig) {
        this.soTimeout = 0;
        this.infiniteSoTimeout = 0;
        this.broken = false;
        this.socketFactory = socketFactory;
        this.soTimeout = clientConfig.getSocketTimeoutMillis();
        this.infiniteSoTimeout = clientConfig.getBlockingSocketTimeoutMillis();
        this.initializeFromClientConfig(clientConfig);
    }
    
    public Connection(final JedisSocketFactory socketFactory) {
        this.soTimeout = 0;
        this.infiniteSoTimeout = 0;
        this.broken = false;
        this.socketFactory = socketFactory;
    }
    
    @Override
    public String toString() {
        return "Connection{" + this.socketFactory + "}";
    }
    
    public final void setHandlingPool(final ConnectionPool pool) {
        this.memberOf = pool;
    }
    
    final HostAndPort getHostAndPort() {
        return ((DefaultJedisSocketFactory)this.socketFactory).getHostAndPort();
    }
    
    public int getSoTimeout() {
        return this.soTimeout;
    }
    
    public void setSoTimeout(final int soTimeout) {
        this.soTimeout = soTimeout;
        if (this.socket != null) {
            try {
                this.socket.setSoTimeout(soTimeout);
            }
            catch (final SocketException ex) {
                this.broken = true;
                throw new JedisConnectionException(ex);
            }
        }
    }
    
    public void setTimeoutInfinite() {
        try {
            if (!this.isConnected()) {
                this.connect();
            }
            this.socket.setSoTimeout(this.infiniteSoTimeout);
        }
        catch (final SocketException ex) {
            this.broken = true;
            throw new JedisConnectionException(ex);
        }
    }
    
    public void rollbackTimeout() {
        try {
            this.socket.setSoTimeout(this.soTimeout);
        }
        catch (final SocketException ex) {
            this.broken = true;
            throw new JedisConnectionException(ex);
        }
    }
    
    public Object executeCommand(final ProtocolCommand cmd) {
        return this.executeCommand(new CommandArguments(cmd));
    }
    
    public Object executeCommand(final CommandArguments args) {
        this.sendCommand(args);
        return this.getOne();
    }
    
    public <T> T executeCommand(final CommandObject<T> commandObject) {
        final CommandArguments args = commandObject.getArguments();
        this.sendCommand(args);
        if (!args.isBlocking()) {
            return commandObject.getBuilder().build(this.getOne());
        }
        try {
            this.setTimeoutInfinite();
            return commandObject.getBuilder().build(this.getOne());
        }
        finally {
            this.rollbackTimeout();
        }
    }
    
    public void sendCommand(final ProtocolCommand cmd) {
        this.sendCommand(new CommandArguments(cmd));
    }
    
    public void sendCommand(final ProtocolCommand cmd, final Rawable keyword) {
        this.sendCommand(new CommandArguments(cmd).add(keyword));
    }
    
    public void sendCommand(final ProtocolCommand cmd, final String... args) {
        this.sendCommand(new CommandArguments(cmd).addObjects((Object[])args));
    }
    
    public void sendCommand(final ProtocolCommand cmd, final byte[]... args) {
        this.sendCommand(new CommandArguments(cmd).addObjects((Object[])args));
    }
    
    public void sendCommand(final CommandArguments args) {
        try {
            this.connect();
            Protocol.sendCommand(this.outputStream, args);
        }
        catch (final JedisConnectionException ex) {
            try {
                final String errorMessage = Protocol.readErrorLineIfPossible(this.inputStream);
                if (errorMessage != null && errorMessage.length() > 0) {
                    ex = new JedisConnectionException(errorMessage, ex.getCause());
                }
            }
            catch (final Exception ex2) {}
            this.broken = true;
            throw ex;
        }
    }
    
    public void connect() throws JedisConnectionException {
        if (!this.isConnected()) {
            try {
                this.socket = this.socketFactory.createSocket();
                this.soTimeout = this.socket.getSoTimeout();
                this.outputStream = new RedisOutputStream(this.socket.getOutputStream());
                this.inputStream = new RedisInputStream(this.socket.getInputStream());
            }
            catch (final JedisConnectionException jce) {
                this.broken = true;
                throw jce;
            }
            catch (final IOException ioe) {
                this.broken = true;
                throw new JedisConnectionException("Failed to create input/output stream", ioe);
            }
            finally {
                if (this.broken) {
                    IOUtils.closeQuietly(this.socket);
                }
            }
        }
    }
    
    @Override
    public void close() {
        if (this.memberOf != null) {
            final ConnectionPool pool = this.memberOf;
            this.memberOf = null;
            if (this.isBroken()) {
                pool.returnBrokenResource(this);
            }
            else {
                pool.returnResource(this);
            }
        }
        else {
            this.disconnect();
        }
    }
    
    public void disconnect() {
        if (this.isConnected()) {
            try {
                this.outputStream.flush();
                this.socket.close();
            }
            catch (final IOException ex) {
                this.broken = true;
                throw new JedisConnectionException(ex);
            }
            finally {
                IOUtils.closeQuietly(this.socket);
            }
        }
    }
    
    public boolean isConnected() {
        return this.socket != null && this.socket.isBound() && !this.socket.isClosed() && this.socket.isConnected() && !this.socket.isInputShutdown() && !this.socket.isOutputShutdown();
    }
    
    public boolean isBroken() {
        return this.broken;
    }
    
    public void setBroken() {
        this.broken = true;
    }
    
    public String getStatusCodeReply() {
        this.flush();
        final byte[] resp = (byte[])this.readProtocolWithCheckingBroken();
        if (null == resp) {
            return null;
        }
        return SafeEncoder.encode(resp);
    }
    
    public String getBulkReply() {
        final byte[] result = this.getBinaryBulkReply();
        if (null != result) {
            return SafeEncoder.encode(result);
        }
        return null;
    }
    
    public byte[] getBinaryBulkReply() {
        this.flush();
        return (byte[])this.readProtocolWithCheckingBroken();
    }
    
    public Long getIntegerReply() {
        this.flush();
        return (Long)this.readProtocolWithCheckingBroken();
    }
    
    public List<String> getMultiBulkReply() {
        return BuilderFactory.STRING_LIST.build(this.getBinaryMultiBulkReply());
    }
    
    public List<byte[]> getBinaryMultiBulkReply() {
        this.flush();
        return (List)this.readProtocolWithCheckingBroken();
    }
    
    public List<Object> getUnflushedObjectMultiBulkReply() {
        return (List)this.readProtocolWithCheckingBroken();
    }
    
    public List<Object> getObjectMultiBulkReply() {
        this.flush();
        return this.getUnflushedObjectMultiBulkReply();
    }
    
    public List<Long> getIntegerMultiBulkReply() {
        this.flush();
        return (List)this.readProtocolWithCheckingBroken();
    }
    
    public Object getOne() {
        this.flush();
        return this.readProtocolWithCheckingBroken();
    }
    
    protected void flush() {
        try {
            this.outputStream.flush();
        }
        catch (final IOException ex) {
            this.broken = true;
            throw new JedisConnectionException(ex);
        }
    }
    
    protected Object readProtocolWithCheckingBroken() {
        if (this.broken) {
            throw new JedisConnectionException("Attempting to read from a broken connection");
        }
        try {
            return Protocol.read(this.inputStream);
        }
        catch (final JedisConnectionException exc) {
            this.broken = true;
            throw exc;
        }
    }
    
    public List<Object> getMany(final int count) {
        this.flush();
        final List<Object> responses = new ArrayList<Object>(count);
        for (int i = 0; i < count; ++i) {
            try {
                responses.add(this.readProtocolWithCheckingBroken());
            }
            catch (final JedisDataException e) {
                responses.add(e);
            }
        }
        return responses;
    }
    
    private void initializeFromClientConfig(final JedisClientConfig config) {
        try {
            this.connect();
            final String password = config.getPassword();
            if (password != null) {
                final String user = config.getUser();
                if (user != null) {
                    this.auth(user, password);
                }
                else {
                    this.auth(password);
                }
            }
            final int dbIndex = config.getDatabase();
            if (dbIndex > 0) {
                this.select(dbIndex);
            }
            final String clientName = config.getClientName();
            if (clientName != null) {
                this.clientSetname(clientName);
            }
        }
        catch (final JedisException je) {
            try {
                if (this.isConnected()) {
                    this.quit();
                }
                this.disconnect();
            }
            catch (final Exception ex) {}
            throw je;
        }
    }
    
    private String auth(final String password) {
        this.sendCommand(Protocol.Command.AUTH, password);
        return this.getStatusCodeReply();
    }
    
    private String auth(final String user, final String password) {
        this.sendCommand(Protocol.Command.AUTH, user, password);
        return this.getStatusCodeReply();
    }
    
    public String select(final int index) {
        this.sendCommand(Protocol.Command.SELECT, new byte[][] { Protocol.toByteArray(index) });
        return this.getStatusCodeReply();
    }
    
    private String clientSetname(final String name) {
        this.sendCommand(Protocol.Command.CLIENT, Protocol.Keyword.SETNAME.name(), name);
        return this.getStatusCodeReply();
    }
    
    public String quit() {
        this.sendCommand(Protocol.Command.QUIT);
        final String quitReturn = this.getStatusCodeReply();
        this.disconnect();
        this.setBroken();
        return quitReturn;
    }
    
    public boolean ping() {
        this.sendCommand(Protocol.Command.PING);
        final String status = this.getStatusCodeReply();
        if (!"PONG".equals(status)) {
            throw new JedisException(status);
        }
        return true;
    }
}
