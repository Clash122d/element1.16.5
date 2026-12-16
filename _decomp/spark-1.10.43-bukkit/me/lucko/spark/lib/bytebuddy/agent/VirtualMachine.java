// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.bytebuddy.agent;

import com.sun.jna.platform.win32.Advapi32;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.io.FileOutputStream;
import java.net.ServerSocket;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.io.RandomAccessFile;
import java.net.Socket;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.platform.win32.Win32Exception;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.Kernel32;
import java.security.SecureRandom;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import java.util.Arrays;
import java.util.List;
import java.io.UnsupportedEncodingException;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import com.sun.jna.Structure;
import com.sun.jna.LastErrorException;
import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import java.nio.ByteBuffer;
import java.io.File;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Map;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.TimeUnit;
import com.sun.jna.Platform;
import java.util.Locale;
import java.security.PrivilegedAction;
import java.io.IOException;
import java.util.Properties;

public interface VirtualMachine
{
    Properties getSystemProperties() throws IOException;
    
    Properties getAgentProperties() throws IOException;
    
    void loadAgent(final String p0) throws IOException;
    
    void loadAgent(final String p0, final String p1) throws IOException;
    
    void loadAgentPath(final String p0) throws IOException;
    
    void loadAgentPath(final String p0, final String p1) throws IOException;
    
    void loadAgentLibrary(final String p0) throws IOException;
    
    void loadAgentLibrary(final String p0, final String p1) throws IOException;
    
    void startManagementAgent(final Properties p0) throws IOException;
    
    String startLocalManagementAgent() throws IOException;
    
    void detach() throws IOException;
    
    public enum Resolver implements PrivilegedAction<Class<? extends VirtualMachine>>
    {
        INSTANCE;
        
        public Class<? extends VirtualMachine> run() {
            try {
                Class.forName("com.sun.jna.Platform");
            }
            catch (final ClassNotFoundException exception) {
                throw new IllegalStateException("Optional JNA dependency is not available", exception);
            }
            return (Class<? extends VirtualMachine>)(System.getProperty("java.vm.name", "").toUpperCase(Locale.US).contains("J9") ? ForOpenJ9.class : ForHotSpot.class);
        }
    }
    
    public abstract static class AbstractBase implements VirtualMachine
    {
        public void loadAgent(final String jarFile) throws IOException {
            this.loadAgent(jarFile, null);
        }
        
        public void loadAgentPath(final String path) throws IOException {
            this.loadAgentPath(path, null);
        }
        
        public void loadAgentLibrary(final String library) throws IOException {
            this.loadAgentLibrary(library, null);
        }
    }
    
    public static class ForHotSpot extends AbstractBase
    {
        private static final String PROTOCOL_VERSION = "1";
        private static final String LOAD_COMMAND = "load";
        private static final String INSTRUMENT_COMMAND = "instrument";
        private static final String ARGUMENT_DELIMITER = "=";
        private final Connection connection;
        
        protected ForHotSpot(final Connection connection) {
            this.connection = connection;
        }
        
        public static VirtualMachine attach(final String processId) throws IOException {
            if (Platform.isWindows()) {
                return attach(processId, new Connection.ForJnaWindowsNamedPipe.Factory());
            }
            if (Platform.isSolaris()) {
                return attach(processId, new Connection.ForJnaSolarisDoor.Factory(15, 100L, TimeUnit.MILLISECONDS));
            }
            return attach(processId, Connection.ForJnaPosixSocket.Factory.withDefaultTemporaryFolder(15, 100L, TimeUnit.MILLISECONDS));
        }
        
        public static VirtualMachine attach(final String processId, final Connection.Factory connectionFactory) throws IOException {
            return new ForHotSpot(connectionFactory.connect(processId));
        }
        
        private static void checkHeader(final Connection.Response response) throws IOException {
            byte[] buffer = { 0 };
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            int length;
            while ((length = response.read(buffer)) != -1) {
                if (length > 0) {
                    if (buffer[0] == 10) {
                        break;
                    }
                    outputStream.write(buffer[0]);
                }
            }
            switch (Integer.parseInt(outputStream.toString("UTF-8"))) {
                case 0: {
                    return;
                }
                case 101: {
                    throw new IOException("Protocol mismatch with target VM");
                }
                default: {
                    buffer = new byte[1024];
                    outputStream = new ByteArrayOutputStream();
                    while ((length = response.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, length);
                    }
                    throw new IllegalStateException(outputStream.toString("UTF-8"));
                }
            }
        }
        
        public Properties getSystemProperties() throws IOException {
            return this.getProperties("properties");
        }
        
        public Properties getAgentProperties() throws IOException {
            return this.getProperties("agentProperties");
        }
        
        private Properties getProperties(final String command) throws IOException {
            final Connection.Response response = this.connection.execute("1", command, null, null, null);
            try {
                checkHeader(response);
                final byte[] buffer = new byte[1024];
                final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                int length;
                while ((length = response.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, length);
                }
                final Properties properties = new Properties();
                properties.load(new ByteArrayInputStream(outputStream.toByteArray()));
                return properties;
            }
            finally {
                response.close();
            }
        }
        
        public void loadAgent(final String jarFile, final String argument) throws IOException {
            this.load(jarFile, false, argument);
        }
        
        public void loadAgentPath(final String path, final String argument) throws IOException {
            this.load(path, true, argument);
        }
        
        public void loadAgentLibrary(final String library, final String argument) throws IOException {
            this.load(library, false, argument);
        }
        
        protected void load(final String file, final boolean absolute, final String argument) throws IOException {
            final Connection.Response response = this.connection.execute("1", "load", "instrument", Boolean.toString(absolute), (argument == null) ? file : (file + "=" + argument));
            try {
                checkHeader(response);
            }
            finally {
                response.close();
            }
        }
        
        public void startManagementAgent(final Properties properties) throws IOException {
            final StringBuilder stringBuilder = new StringBuilder("ManagementAgent.start ");
            boolean first = true;
            for (final Map.Entry<Object, Object> entry : properties.entrySet()) {
                if (!(entry.getKey() instanceof String) || !entry.getKey().startsWith("com.sun.management.")) {
                    throw new IllegalArgumentException("Illegal property name: " + entry.getKey());
                }
                if (first) {
                    first = false;
                }
                else {
                    stringBuilder.append(' ');
                }
                stringBuilder.append(entry.getKey().substring("com.sun.management.".length())).append('=');
                final String value = entry.getValue().toString();
                if (value.contains(" ")) {
                    stringBuilder.append('\'').append(value).append('\'');
                }
                else {
                    stringBuilder.append(value);
                }
            }
            final Connection.Response response = this.connection.execute("1", "jcmd", stringBuilder.toString(), null, null);
            try {
                checkHeader(response);
            }
            finally {
                response.close();
            }
        }
        
        public String startLocalManagementAgent() throws IOException {
            final Connection.Response response = this.connection.execute("1", "jcmd", "ManagementAgent.start_local", null, null);
            try {
                checkHeader(response);
                return this.getAgentProperties().getProperty("com.sun.management.jmxremote.localConnectorAddress");
            }
            finally {
                response.close();
            }
        }
        
        public void detach() throws IOException {
            this.connection.close();
        }
        
        public interface Connection extends Closeable
        {
            Response execute(final String p0, final String... p1) throws IOException;
            
            public abstract static class OnPersistentByteChannel<T> implements Connection
            {
                private static final byte[] BLANK;
                
                public Connection.Response execute(final String protocol, final String... argument) throws IOException {
                    final T connection = this.connect();
                    try {
                        this.write(connection, protocol.getBytes("UTF-8"));
                        this.write(connection, OnPersistentByteChannel.BLANK);
                        for (final String anArgument : argument) {
                            if (anArgument != null) {
                                this.write(connection, anArgument.getBytes("UTF-8"));
                            }
                            this.write(connection, OnPersistentByteChannel.BLANK);
                        }
                        return new Response((Object)connection);
                    }
                    catch (final Throwable throwable) {
                        this.close(connection);
                        if (throwable instanceof RuntimeException) {
                            throw (RuntimeException)throwable;
                        }
                        if (throwable instanceof IOException) {
                            throw (IOException)throwable;
                        }
                        throw new IllegalStateException(throwable);
                    }
                }
                
                protected abstract T connect() throws IOException;
                
                protected abstract void close(final T p0) throws IOException;
                
                protected abstract void write(final T p0, final byte[] p1) throws IOException;
                
                protected abstract int read(final T p0, final byte[] p1) throws IOException;
                
                static {
                    BLANK = new byte[] { 0 };
                }
                
                private class Response implements Connection.Response
                {
                    private final T connection;
                    
                    private Response(final T connection) {
                        this.connection = connection;
                    }
                    
                    public int read(final byte[] buffer) throws IOException {
                        return OnPersistentByteChannel.this.read(this.connection, buffer);
                    }
                    
                    public void close() throws IOException {
                        OnPersistentByteChannel.this.close(this.connection);
                    }
                }
            }
            
            public static class ForJnaPosixSocket extends OnPersistentByteChannel<Integer>
            {
                private final PosixLibrary library;
                private final File socket;
                
                protected ForJnaPosixSocket(final PosixLibrary library, final File socket) {
                    this.library = library;
                    this.socket = socket;
                }
                
                @Override
                protected Integer connect() {
                    final int handle = this.library.socket(1, 1, 0);
                    try {
                        PosixLibrary.SocketAddress address = new PosixLibrary.SocketAddress();
                        try {
                            address.setPath(this.socket.getAbsolutePath());
                            this.library.connect(handle, address, address.size());
                            return handle;
                        }
                        finally {
                            address = null;
                        }
                    }
                    catch (final RuntimeException exception) {
                        this.library.close(handle);
                        throw exception;
                    }
                }
                
                @Override
                protected int read(final Integer handle, final byte[] buffer) {
                    final int read = this.library.read(handle, ByteBuffer.wrap(buffer), buffer.length);
                    return (read == 0) ? -1 : read;
                }
                
                @Override
                protected void write(final Integer handle, final byte[] buffer) {
                    this.library.write(handle, ByteBuffer.wrap(buffer), buffer.length);
                }
                
                @Override
                protected void close(final Integer handle) {
                    this.library.close(handle);
                }
                
                public void close() {
                }
                
                public static class Factory extends ForSocketFile
                {
                    private final PosixLibrary library;
                    
                    public Factory(final String temporaryDirectory, final int attempts, final long pause, final TimeUnit timeUnit) {
                        super(temporaryDirectory, attempts, pause, timeUnit);
                        this.library = (PosixLibrary)Native.loadLibrary("c", (Class)PosixLibrary.class);
                    }
                    
                    public static Connection.Factory withDefaultTemporaryFolder(final int attempts, final long pause, final TimeUnit timeUnit) {
                        String temporaryDirectory;
                        if (Platform.isMac()) {
                            final MacLibrary library = (MacLibrary)Native.loadLibrary("c", (Class)MacLibrary.class);
                            Memory memory = new Memory(4096L);
                            try {
                                final long length = library.confstr(65537, (Pointer)memory, memory.size());
                                if (length == 0L || length > 4096L) {
                                    temporaryDirectory = "/tmp";
                                }
                                else {
                                    temporaryDirectory = memory.getString(0L);
                                }
                            }
                            finally {
                                memory = null;
                            }
                        }
                        else {
                            temporaryDirectory = "/tmp";
                        }
                        return new Factory(temporaryDirectory, attempts, pause, timeUnit);
                    }
                    
                    @Override
                    protected void kill(final String processId, final int signal) {
                        this.library.kill(Integer.parseInt(processId), signal);
                    }
                    
                    public Connection doConnect(final File socket) {
                        return new ForJnaPosixSocket(this.library, socket);
                    }
                    
                    public interface MacLibrary extends Library
                    {
                        public static final int CS_DARWIN_USER_TEMP_DIR = 65537;
                        
                        long confstr(final int p0, final Pointer p1, final long p2);
                    }
                }
                
                protected interface PosixLibrary extends Library
                {
                    int kill(final int p0, final int p1) throws LastErrorException;
                    
                    int socket(final int p0, final int p1, final int p2) throws LastErrorException;
                    
                    int connect(final int p0, final SocketAddress p1, final int p2) throws LastErrorException;
                    
                    int read(final int p0, final ByteBuffer p1, final int p2) throws LastErrorException;
                    
                    int write(final int p0, final ByteBuffer p1, final int p2) throws LastErrorException;
                    
                    int close(final int p0) throws LastErrorException;
                    
                    public static class SocketAddress extends Structure
                    {
                        @SuppressFBWarnings(value = { "URF_UNREAD_PUBLIC_OR_PROTECTED_FIELD" }, justification = "Field required by native implementation.")
                        public short family;
                        public byte[] path;
                        
                        public SocketAddress() {
                            this.family = 1;
                            this.path = new byte[100];
                        }
                        
                        protected void setPath(final String path) {
                            try {
                                System.arraycopy(path.getBytes("UTF-8"), 0, this.path, 0, path.length());
                                System.arraycopy(new byte[] { 0 }, 0, this.path, path.length(), 1);
                            }
                            catch (final UnsupportedEncodingException exception) {
                                throw new IllegalStateException(exception);
                            }
                        }
                        
                        protected List<String> getFieldOrder() {
                            return Arrays.asList("family", "path");
                        }
                    }
                }
            }
            
            public static class ForJnaWindowsNamedPipe implements Connection
            {
                private static final int MEM_RELEASE = 32768;
                private final WindowsLibrary library;
                private final WindowsAttachLibrary attachLibrary;
                private final WinNT.HANDLE process;
                private final WinDef.LPVOID code;
                private final SecureRandom random;
                
                protected ForJnaWindowsNamedPipe(final WindowsLibrary library, final WindowsAttachLibrary attachLibrary, final WinNT.HANDLE process, final WinDef.LPVOID code) {
                    this.library = library;
                    this.attachLibrary = attachLibrary;
                    this.process = process;
                    this.code = code;
                    this.random = new SecureRandom();
                }
                
                public Response execute(final String protocol, final String... argument) {
                    if (!"1".equals(protocol)) {
                        throw new IllegalArgumentException("Unknown protocol version: " + protocol);
                    }
                    if (argument.length > 4) {
                        throw new IllegalArgumentException("Cannot supply more then four arguments to Windows attach mechanism: " + Arrays.asList(argument));
                    }
                    final String name = "\\\\.\\pipe\\javatool" + Math.abs(this.random.nextInt() + 1);
                    final WinNT.HANDLE pipe = Kernel32.INSTANCE.CreateNamedPipe(name, 1, 0, 1, 4096, 8192, 0, (WinBase.SECURITY_ATTRIBUTES)null);
                    if (pipe == null) {
                        throw new Win32Exception(Native.getLastError());
                    }
                    try {
                        final WinDef.LPVOID data = this.attachLibrary.allocate_remote_argument(this.process, name, (argument.length < 1) ? null : argument[0], (argument.length < 2) ? null : argument[1], (argument.length < 3) ? null : argument[2], (argument.length < 4) ? null : argument[3]);
                        if (data == null) {
                            throw new Win32Exception(Native.getLastError());
                        }
                        try {
                            final WinNT.HANDLE thread = this.library.CreateRemoteThread(this.process, null, 0, this.code.getPointer(), data.getPointer(), null, null);
                            if (thread == null) {
                                throw new Win32Exception(Native.getLastError());
                            }
                            try {
                                final int result = Kernel32.INSTANCE.WaitForSingleObject(thread, -1);
                                if (result != 0) {
                                    throw new Win32Exception(result);
                                }
                                final IntByReference exitCode = new IntByReference();
                                if (!this.library.GetExitCodeThread(thread, exitCode)) {
                                    throw new Win32Exception(Native.getLastError());
                                }
                                if (exitCode.getValue() != 0) {
                                    throw new IllegalStateException("Target VM could not dispatch command successfully: " + exitCode.getValue());
                                }
                                if (!Kernel32.INSTANCE.ConnectNamedPipe(pipe, (WinBase.OVERLAPPED)null)) {
                                    final int code = Native.getLastError();
                                    if (code != 535) {
                                        throw new Win32Exception(code);
                                    }
                                }
                                return new NamedPipeResponse(pipe);
                            }
                            finally {
                                if (!Kernel32.INSTANCE.CloseHandle(thread)) {
                                    throw new Win32Exception(Native.getLastError());
                                }
                            }
                        }
                        finally {
                            if (!this.library.VirtualFreeEx(this.process, data.getPointer(), 0, 32768)) {
                                throw new Win32Exception(Native.getLastError());
                            }
                        }
                    }
                    catch (final Throwable throwable) {
                        if (!Kernel32.INSTANCE.CloseHandle(pipe)) {
                            throw new Win32Exception(Native.getLastError());
                        }
                        if (throwable instanceof RuntimeException) {
                            throw (RuntimeException)throwable;
                        }
                        throw new IllegalStateException(throwable);
                    }
                }
                
                public void close() {
                    try {
                        if (!this.library.VirtualFreeEx(this.process, this.code.getPointer(), 0, 32768)) {
                            throw new Win32Exception(Native.getLastError());
                        }
                    }
                    finally {
                        if (!Kernel32.INSTANCE.CloseHandle(this.process)) {
                            throw new Win32Exception(Native.getLastError());
                        }
                    }
                }
                
                protected static class NamedPipeResponse implements Response
                {
                    private final WinNT.HANDLE pipe;
                    
                    protected NamedPipeResponse(final WinNT.HANDLE pipe) {
                        this.pipe = pipe;
                    }
                    
                    public int read(final byte[] buffer) {
                        final IntByReference read = new IntByReference();
                        if (Kernel32.INSTANCE.ReadFile(this.pipe, buffer, buffer.length, read, (WinBase.OVERLAPPED)null)) {
                            return read.getValue();
                        }
                        final int code = Native.getLastError();
                        if (code == 109) {
                            return -1;
                        }
                        throw new Win32Exception(code);
                    }
                    
                    public void close() {
                        try {
                            if (!Kernel32.INSTANCE.DisconnectNamedPipe(this.pipe)) {
                                throw new Win32Exception(Native.getLastError());
                            }
                        }
                        finally {
                            if (!Kernel32.INSTANCE.CloseHandle(this.pipe)) {
                                throw new Win32Exception(Native.getLastError());
                            }
                        }
                    }
                }
                
                public static class Factory implements Connection.Factory
                {
                    public static final String LIBRARY_NAME = "me.lucko.spark.lib.bytebuddy.library.name";
                    private final WindowsLibrary library;
                    private final WindowsAttachLibrary attachLibrary;
                    
                    public Factory() {
                        this.library = (WindowsLibrary)Native.loadLibrary("kernel32", (Class)WindowsLibrary.class, W32APIOptions.DEFAULT_OPTIONS);
                        this.attachLibrary = (WindowsAttachLibrary)Native.loadLibrary(System.getProperty("me.lucko.spark.lib.bytebuddy.library.name", "attach_hotspot_windows"), (Class)WindowsAttachLibrary.class);
                    }
                    
                    public Connection connect(final String processId) {
                        final WinNT.HANDLE process = Kernel32.INSTANCE.OpenProcess(2039803, false, Integer.parseInt(processId));
                        if (process == null) {
                            throw new Win32Exception(Native.getLastError());
                        }
                        try {
                            final WinDef.LPVOID code = this.attachLibrary.allocate_remote_code(process);
                            if (code == null) {
                                throw new Win32Exception(Native.getLastError());
                            }
                            return new ForJnaWindowsNamedPipe(this.library, this.attachLibrary, process, code);
                        }
                        catch (final Throwable throwable) {
                            if (!Kernel32.INSTANCE.CloseHandle(process)) {
                                throw new Win32Exception(Native.getLastError());
                            }
                            if (throwable instanceof RuntimeException) {
                                throw (RuntimeException)throwable;
                            }
                            throw new IllegalStateException(throwable);
                        }
                    }
                }
                
                protected interface WindowsLibrary extends StdCallLibrary
                {
                    Pointer VirtualAllocEx(final WinNT.HANDLE p0, final Pointer p1, final int p2, final int p3, final int p4);
                    
                    boolean VirtualFreeEx(final WinNT.HANDLE p0, final Pointer p1, final int p2, final int p3);
                    
                    WinNT.HANDLE CreateRemoteThread(final WinNT.HANDLE p0, final WinBase.SECURITY_ATTRIBUTES p1, final int p2, final Pointer p3, final Pointer p4, final WinDef.DWORD p5, final Pointer p6);
                    
                    boolean GetExitCodeThread(final WinNT.HANDLE p0, final IntByReference p1);
                }
                
                protected interface WindowsAttachLibrary extends StdCallLibrary
                {
                    WinDef.LPVOID allocate_remote_code(final WinNT.HANDLE p0);
                    
                    WinDef.LPVOID allocate_remote_argument(final WinNT.HANDLE p0, final String p1, final String p2, final String p3, final String p4, final String p5);
                }
            }
            
            public static class ForJnaSolarisDoor implements Connection
            {
                private final SolarisLibrary library;
                private final File socket;
                
                protected ForJnaSolarisDoor(final SolarisLibrary library, final File socket) {
                    this.library = library;
                    this.socket = socket;
                }
                
                @SuppressFBWarnings(value = { "UWF_UNWRITTEN_PUBLIC_OR_PROTECTED_FIELD", "URF_UNREAD_PUBLIC_OR_PROTECTED_FIELD" }, justification = "This pattern is required for use of JNA.")
                public Connection.Response execute(final String protocol, final String... argument) throws IOException {
                    final int handle = this.library.open(this.socket.getAbsolutePath(), 2);
                    try {
                        SolarisLibrary.DoorArgument door = new SolarisLibrary.DoorArgument();
                        try {
                            final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                            outputStream.write(protocol.getBytes("UTF-8"));
                            outputStream.write(0);
                            for (final String anArgument : argument) {
                                if (anArgument != null) {
                                    outputStream.write(anArgument.getBytes("UTF-8"));
                                }
                                outputStream.write(0);
                            }
                            door.dataSize = outputStream.size();
                            Memory dataPointer = new Memory((long)outputStream.size());
                            try {
                                dataPointer.write(0L, outputStream.toByteArray(), 0, outputStream.size());
                                door.dataPointer = (Pointer)dataPointer;
                                Memory result = new Memory(128L);
                                try {
                                    door.resultPointer = (Pointer)result;
                                    door.resultSize = (int)result.size();
                                    if (this.library.door_call(handle, door) != 0) {
                                        throw new IllegalStateException("Door call to target VM failed");
                                    }
                                    if (door.resultSize < 4 || door.resultPointer.getInt(0L) != 0) {
                                        throw new IllegalStateException("Target VM could not execute door call");
                                    }
                                    if (door.descriptorCount != 1 || door.descriptorPointer == null) {
                                        throw new IllegalStateException("Did not receive communication descriptor from target VM");
                                    }
                                    return new Response(this.library, door.descriptorPointer.getInt(4L));
                                }
                                finally {
                                    result = null;
                                }
                            }
                            finally {
                                dataPointer = null;
                            }
                        }
                        finally {
                            door = null;
                        }
                    }
                    finally {
                        this.library.close(handle);
                    }
                }
                
                public void close() {
                }
                
                protected static class Response implements Connection.Response
                {
                    private final SolarisLibrary library;
                    private final int handle;
                    
                    protected Response(final SolarisLibrary library, final int handle) {
                        this.library = library;
                        this.handle = handle;
                    }
                    
                    public int read(final byte[] buffer) {
                        final int read = this.library.read(this.handle, ByteBuffer.wrap(buffer), buffer.length);
                        return (read == 0) ? -1 : read;
                    }
                    
                    public void close() {
                        this.library.close(this.handle);
                    }
                }
                
                public static class Factory extends ForSocketFile
                {
                    private final SolarisLibrary library;
                    
                    public Factory(final int attempts, final long pause, final TimeUnit timeUnit) {
                        super("/tmp", attempts, pause, timeUnit);
                        this.library = (SolarisLibrary)Native.loadLibrary("c", (Class)SolarisLibrary.class);
                    }
                    
                    @Override
                    protected void kill(final String processId, final int signal) {
                        this.library.kill(Integer.parseInt(processId), signal);
                    }
                    
                    @Override
                    protected Connection doConnect(final File socket) {
                        return new ForJnaSolarisDoor(this.library, socket);
                    }
                }
                
                protected interface SolarisLibrary extends Library
                {
                    int kill(final int p0, final int p1) throws LastErrorException;
                    
                    int open(final String p0, final int p1) throws LastErrorException;
                    
                    int read(final int p0, final ByteBuffer p1, final int p2) throws LastErrorException;
                    
                    int close(final int p0) throws LastErrorException;
                    
                    int door_call(final int p0, final DoorArgument p1) throws LastErrorException;
                    
                    public static class DoorArgument extends Structure
                    {
                        public Pointer dataPointer;
                        public int dataSize;
                        public Pointer descriptorPointer;
                        public int descriptorCount;
                        public Pointer resultPointer;
                        public int resultSize;
                        
                        protected List<String> getFieldOrder() {
                            return Arrays.asList("dataPointer", "dataSize", "descriptorPointer", "descriptorCount", "resultPointer", "resultSize");
                        }
                    }
                }
            }
            
            public interface Factory
            {
                Connection connect(final String p0) throws IOException;
                
                public abstract static class ForSocketFile implements Factory
                {
                    private static final String SOCKET_FILE_PREFIX = ".java_pid";
                    private static final String ATTACH_FILE_PREFIX = ".attach_pid";
                    private final String temporaryDirectory;
                    private final int attempts;
                    private final long pause;
                    private final TimeUnit timeUnit;
                    
                    protected ForSocketFile(final String temporaryDirectory, final int attempts, final long pause, final TimeUnit timeUnit) {
                        this.temporaryDirectory = temporaryDirectory;
                        this.attempts = attempts;
                        this.pause = pause;
                        this.timeUnit = timeUnit;
                    }
                    
                    @SuppressFBWarnings(value = { "DMI_HARDCODED_ABSOLUTE_FILENAME" }, justification = "File name convention is specified.")
                    public Connection connect(final String processId) throws IOException {
                        final File socket = new File(this.temporaryDirectory, ".java_pid" + processId);
                        if (!socket.exists()) {
                            final String target = ".attach_pid" + processId;
                            final String path = "/proc/" + processId + "/cwd/" + target;
                            File attachFile = new File(path);
                            try {
                                if (!attachFile.createNewFile() && !attachFile.isFile()) {
                                    throw new IllegalStateException("Could not create attach file: " + attachFile);
                                }
                            }
                            catch (final IOException ignored) {
                                attachFile = new File(this.temporaryDirectory, target);
                                if (!attachFile.createNewFile() && !attachFile.isFile()) {
                                    throw new IllegalStateException("Could not create attach file: " + attachFile);
                                }
                            }
                            try {
                                this.kill(processId, 3);
                                int attempts = this.attempts;
                                while (!socket.exists() && attempts-- > 0) {
                                    this.timeUnit.sleep(this.pause);
                                }
                                if (!socket.exists()) {
                                    throw new IllegalStateException("Target VM did not respond: " + processId);
                                }
                            }
                            catch (final InterruptedException exception) {
                                Thread.currentThread().interrupt();
                                throw new IllegalStateException(exception);
                            }
                            finally {
                                if (!attachFile.delete()) {
                                    attachFile.deleteOnExit();
                                }
                            }
                        }
                        return this.doConnect(socket);
                    }
                    
                    protected abstract void kill(final String p0, final int p1);
                    
                    protected abstract Connection doConnect(final File p0) throws IOException;
                }
            }
            
            public interface Response extends Closeable
            {
                int read(final byte[] p0) throws IOException;
            }
        }
    }
    
    public static class ForOpenJ9 extends AbstractBase
    {
        private static final String IBM_TEMPORARY_FOLDER = "com.ibm.tools.attach.directory";
        private final Socket socket;
        
        protected ForOpenJ9(final Socket socket) {
            this.socket = socket;
        }
        
        public static VirtualMachine attach(final String processId) throws IOException {
            return attach(processId, 5000, Platform.isWindows() ? new Dispatcher.ForJnaWindowsEnvironment() : new Dispatcher.ForJnaPosixEnvironment(15, 100L, TimeUnit.MILLISECONDS));
        }
        
        public static VirtualMachine attach(final String processId, final int timeout, final Dispatcher dispatcher) throws IOException {
            final File directory = new File(System.getProperty("com.ibm.tools.attach.directory", dispatcher.getTemporaryFolder()), ".com_ibm_tools_attach");
            final RandomAccessFile attachLock = new RandomAccessFile(new File(directory, "_attachlock"), "rw");
            try {
                final FileLock attachLockLock = attachLock.getChannel().lock();
                try {
                    final RandomAccessFile master = new RandomAccessFile(new File(directory, "_master"), "rw");
                    List<Properties> virtualMachines;
                    try {
                        final FileLock masterLock = master.getChannel().lock();
                        try {
                            final File[] vmFolder = directory.listFiles();
                            if (vmFolder == null) {
                                throw new IllegalStateException("No descriptor files found in " + directory);
                            }
                            final long userId = dispatcher.userId();
                            virtualMachines = new ArrayList<Properties>();
                            for (final File aVmFolder : vmFolder) {
                                if (aVmFolder.isDirectory() && dispatcher.getOwnerIdOf(aVmFolder) == userId) {
                                    final File attachInfo = new File(aVmFolder, "attachInfo");
                                    if (attachInfo.isFile()) {
                                        final Properties virtualMachine = new Properties();
                                        final FileInputStream inputStream = new FileInputStream(attachInfo);
                                        try {
                                            virtualMachine.load(inputStream);
                                        }
                                        finally {
                                            inputStream.close();
                                        }
                                        final int targetProcessId = Integer.parseInt(virtualMachine.getProperty("processId"));
                                        long targetUserId;
                                        try {
                                            targetUserId = Long.parseLong(virtualMachine.getProperty("userUid"));
                                        }
                                        catch (final NumberFormatException ignored) {
                                            targetUserId = 0L;
                                        }
                                        if (userId != 0L && targetUserId == 0L) {
                                            targetUserId = dispatcher.getOwnerIdOf(attachInfo);
                                        }
                                        if (targetProcessId == 0L || dispatcher.isExistingProcess(targetProcessId)) {
                                            virtualMachines.add(virtualMachine);
                                        }
                                        else if (userId == 0L || targetUserId == userId) {
                                            final File[] vmFile = aVmFolder.listFiles();
                                            if (vmFile != null) {
                                                for (final File aVmFile : vmFile) {
                                                    if (!aVmFile.delete()) {
                                                        aVmFile.deleteOnExit();
                                                    }
                                                }
                                            }
                                            if (!aVmFolder.delete()) {
                                                aVmFolder.deleteOnExit();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        finally {
                            masterLock.release();
                        }
                    }
                    finally {
                        master.close();
                    }
                    Properties target = null;
                    for (final Properties virtualMachine2 : virtualMachines) {
                        if (virtualMachine2.getProperty("processId").equalsIgnoreCase(processId)) {
                            target = virtualMachine2;
                            break;
                        }
                    }
                    if (target == null) {
                        throw new IllegalStateException("Could not locate target process info in " + directory);
                    }
                    final ServerSocket serverSocket = new ServerSocket(0);
                    try {
                        serverSocket.setSoTimeout(timeout);
                        final File receiver = new File(directory, target.getProperty("vmId"));
                        final String key = Long.toHexString(new SecureRandom().nextLong());
                        final File reply = new File(receiver, "replyInfo");
                        try {
                            if (reply.createNewFile()) {
                                dispatcher.setPermissions(reply, 384);
                            }
                            final FileOutputStream outputStream = new FileOutputStream(reply);
                            try {
                                outputStream.write(key.getBytes("UTF-8"));
                                outputStream.write("\n".getBytes("UTF-8"));
                                outputStream.write(Long.toString(serverSocket.getLocalPort()).getBytes("UTF-8"));
                                outputStream.write("\n".getBytes("UTF-8"));
                            }
                            finally {
                                outputStream.close();
                            }
                            final Map<RandomAccessFile, FileLock> locks = new HashMap<RandomAccessFile, FileLock>();
                            try {
                                final String pid = Long.toString(dispatcher.pid());
                                for (final Properties virtualMachine : virtualMachines) {
                                    if (!virtualMachine.getProperty("processId").equalsIgnoreCase(pid)) {
                                        final String attachNotificationSync = virtualMachine.getProperty("attachNotificationSync");
                                        final RandomAccessFile syncFile = new RandomAccessFile((attachNotificationSync == null) ? new File(directory, "attachNotificationSync") : new File(attachNotificationSync), "rw");
                                        try {
                                            locks.put(syncFile, syncFile.getChannel().lock());
                                        }
                                        catch (final IOException ignored2) {}
                                    }
                                }
                                int notifications = 0;
                                final File[] item = directory.listFiles();
                                if (item != null) {
                                    for (final File anItem : item) {
                                        final String name = anItem.getName();
                                        if (!name.startsWith(".trash_") && !name.equalsIgnoreCase("_attachlock") && !name.equalsIgnoreCase("_master") && !name.equalsIgnoreCase("_notifier")) {
                                            ++notifications;
                                        }
                                    }
                                }
                                final boolean global = Boolean.parseBoolean(target.getProperty("globalSemaphore"));
                                dispatcher.incrementSemaphore(directory, "_notifier", global, notifications);
                                try {
                                    final Socket socket = serverSocket.accept();
                                    final String answer = new String(read(socket), "UTF-8");
                                    if (answer.contains(' ' + key + ' ')) {
                                        return new ForOpenJ9(socket);
                                    }
                                    socket.close();
                                    throw new IllegalStateException("Unexpected answered to attachment: " + answer);
                                }
                                finally {
                                    dispatcher.decrementSemaphore(directory, "_notifier", global, notifications);
                                }
                            }
                            finally {
                                for (final Map.Entry<RandomAccessFile, FileLock> entry : locks.entrySet()) {
                                    try {
                                        try {
                                            entry.getValue().release();
                                        }
                                        finally {
                                            entry.getKey().close();
                                        }
                                    }
                                    catch (final Throwable t) {}
                                }
                            }
                        }
                        finally {
                            if (!reply.delete()) {
                                reply.deleteOnExit();
                            }
                        }
                    }
                    finally {
                        serverSocket.close();
                    }
                }
                finally {
                    attachLockLock.release();
                }
            }
            finally {
                attachLock.close();
            }
        }
        
        public Properties getSystemProperties() throws IOException {
            write(this.socket, "ATTACH_GETSYSTEMPROPERTIES".getBytes("UTF-8"));
            final Properties properties = new Properties();
            properties.load(new ByteArrayInputStream(read(this.socket)));
            return properties;
        }
        
        public Properties getAgentProperties() throws IOException {
            write(this.socket, "ATTACH_GETAGENTPROPERTIES".getBytes("UTF-8"));
            final Properties properties = new Properties();
            properties.load(new ByteArrayInputStream(read(this.socket)));
            return properties;
        }
        
        public void loadAgent(final String jarFile, final String argument) throws IOException {
            write(this.socket, ("ATTACH_LOADAGENT(instrument," + jarFile + '=' + ((argument == null) ? "" : argument) + ')').getBytes("UTF-8"));
            final String answer = new String(read(this.socket), "UTF-8");
            if (answer.startsWith("ATTACH_ERR")) {
                throw new IllegalStateException("Target VM failed loading agent: " + answer);
            }
            if (!answer.startsWith("ATTACH_ACK") && !answer.startsWith("ATTACH_RESULT=")) {
                throw new IllegalStateException("Unexpected response: " + answer);
            }
        }
        
        public void loadAgentPath(final String path, final String argument) throws IOException {
            write(this.socket, ("ATTACH_LOADAGENTPATH(" + path + ((argument == null) ? "" : (',' + argument)) + ')').getBytes("UTF-8"));
            final String answer = new String(read(this.socket), "UTF-8");
            if (answer.startsWith("ATTACH_ERR")) {
                throw new IllegalStateException("Target VM failed loading native agent: " + answer);
            }
            if (!answer.startsWith("ATTACH_ACK") && !answer.startsWith("ATTACH_RESULT=")) {
                throw new IllegalStateException("Unexpected response: " + answer);
            }
        }
        
        public void loadAgentLibrary(final String library, final String argument) throws IOException {
            write(this.socket, ("ATTACH_LOADAGENTLIBRARY(" + library + ((argument == null) ? "" : (',' + argument)) + ')').getBytes("UTF-8"));
            final String answer = new String(read(this.socket), "UTF-8");
            if (answer.startsWith("ATTACH_ERR")) {
                throw new IllegalStateException("Target VM failed loading native library: " + answer);
            }
            if (!answer.startsWith("ATTACH_ACK") && !answer.startsWith("ATTACH_RESULT=")) {
                throw new IllegalStateException("Unexpected response: " + answer);
            }
        }
        
        public void startManagementAgent(final Properties properties) throws IOException {
            final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            properties.store(outputStream, null);
            write(this.socket, "ATTACH_START_MANAGEMENT_AGENT".getBytes("UTF-8"));
            write(this.socket, outputStream.toByteArray());
            final String answer = new String(read(this.socket), "UTF-8");
            if (answer.startsWith("ATTACH_ERR")) {
                throw new IllegalStateException("Target VM could not start management agent: " + answer);
            }
            if (!answer.startsWith("ATTACH_ACK") && !answer.startsWith("ATTACH_RESULT=")) {
                throw new IllegalStateException("Unexpected response: " + answer);
            }
        }
        
        public String startLocalManagementAgent() throws IOException {
            write(this.socket, "ATTACH_START_LOCAL_MANAGEMENT_AGENT".getBytes("UTF-8"));
            final String answer = new String(read(this.socket), "UTF-8");
            if (answer.startsWith("ATTACH_ERR")) {
                throw new IllegalStateException("Target VM could not start management agent: " + answer);
            }
            if (answer.startsWith("ATTACH_ACK")) {
                return answer.substring("ATTACH_ACK".length());
            }
            if (answer.startsWith("ATTACH_RESULT=")) {
                return answer.substring("ATTACH_RESULT=".length());
            }
            throw new IllegalStateException("Unexpected response: " + answer);
        }
        
        public void detach() throws IOException {
            try {
                write(this.socket, "ATTACH_DETACH".getBytes("UTF-8"));
                read(this.socket);
            }
            finally {
                this.socket.close();
            }
        }
        
        private static void write(final Socket socket, final byte[] value) throws IOException {
            socket.getOutputStream().write(value);
            socket.getOutputStream().write(0);
            socket.getOutputStream().flush();
        }
        
        private static byte[] read(final Socket socket) throws IOException {
            final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            final byte[] buffer = new byte[1024];
            int length;
            while ((length = socket.getInputStream().read(buffer)) != -1) {
                if (length > 0 && buffer[length - 1] == 0) {
                    outputStream.write(buffer, 0, length - 1);
                    break;
                }
                outputStream.write(buffer, 0, length);
            }
            return outputStream.toByteArray();
        }
        
        public interface Dispatcher
        {
            String getTemporaryFolder();
            
            int pid();
            
            int userId();
            
            boolean isExistingProcess(final int p0);
            
            int getOwnerIdOf(final File p0);
            
            void setPermissions(final File p0, final int p1);
            
            void incrementSemaphore(final File p0, final String p1, final boolean p2, final int p3);
            
            void decrementSemaphore(final File p0, final String p1, final boolean p2, final int p3);
            
            public static class ForJnaPosixEnvironment implements Dispatcher
            {
                private final PosixLibrary library;
                private final int attempts;
                private final long pause;
                private final TimeUnit timeUnit;
                
                public ForJnaPosixEnvironment(final int attempts, final long pause, final TimeUnit timeUnit) {
                    this.attempts = attempts;
                    this.pause = pause;
                    this.timeUnit = timeUnit;
                    this.library = (PosixLibrary)Native.loadLibrary("c", (Class)PosixLibrary.class);
                }
                
                public String getTemporaryFolder() {
                    final String temporaryFolder = System.getenv("TMPDIR");
                    return (temporaryFolder == null) ? "/tmp" : temporaryFolder;
                }
                
                public int pid() {
                    return this.library.getpid();
                }
                
                public int userId() {
                    return this.library.getuid();
                }
                
                public boolean isExistingProcess(final int processId) {
                    return this.library.kill(processId, 0) != 3;
                }
                
                @SuppressFBWarnings(value = { "OS_OPEN_STREAM" }, justification = "The stream life-cycle is bound to its process.")
                public int getOwnerIdOf(final File file) {
                    try {
                        final String statUserSwitch = Platform.isMac() ? "-f" : "-c";
                        final Process process = Runtime.getRuntime().exec("stat " + statUserSwitch + " %u " + file.getAbsolutePath());
                        int attempts = this.attempts;
                        boolean exited = false;
                        final String line = new BufferedReader(new InputStreamReader(process.getInputStream(), "UTF-8")).readLine();
                        while (true) {
                            try {
                                if (process.exitValue() != 0) {
                                    throw new IllegalStateException("Error while executing stat");
                                }
                                exited = true;
                            }
                            catch (final IllegalThreadStateException ignored) {
                                try {
                                    Thread.sleep(this.timeUnit.toMillis(this.pause));
                                }
                                catch (final InterruptedException exception) {
                                    Thread.currentThread().interrupt();
                                    throw new IllegalStateException(exception);
                                }
                                if (--attempts > 0) {
                                    continue;
                                }
                            }
                            break;
                        }
                        if (!exited) {
                            process.destroy();
                            throw new IllegalStateException("Command for stat did not exit in time");
                        }
                        return Integer.parseInt(line);
                    }
                    catch (final IOException exception2) {
                        throw new IllegalStateException("Unable to execute stat command", exception2);
                    }
                }
                
                public void setPermissions(final File file, final int permissions) {
                    this.library.chmod(file.getAbsolutePath(), permissions);
                }
                
                public void incrementSemaphore(final File directory, final String name, final boolean global, final int count) {
                    this.notifySemaphore(directory, name, count, (short)1, (short)0, false);
                }
                
                public void decrementSemaphore(final File directory, final String name, final boolean global, final int count) {
                    this.notifySemaphore(directory, name, count, (short)(-1), (short)6144, true);
                }
                
                @SuppressFBWarnings(value = { "URF_UNREAD_PUBLIC_OR_PROTECTED_FIELD", "UUF_UNUSED_PUBLIC_OR_PROTECTED_FIELD" }, justification = "Modifier is required by JNA.")
                private void notifySemaphore(final File directory, final String name, int count, final short operation, final short flags, final boolean acceptUnavailable) {
                    final int semaphore = this.library.semget(this.library.ftok(new File(directory, name).getAbsolutePath(), 161), 2, 438);
                    PosixLibrary.SemaphoreOperation target = new PosixLibrary.SemaphoreOperation();
                    target.operation = operation;
                    target.flags = flags;
                    try {
                        while (count-- > 0) {
                            try {
                                this.library.semop(semaphore, target, 1);
                                continue;
                            }
                            catch (final LastErrorException exception) {
                                if (!acceptUnavailable || (Native.getLastError() != 11 && Native.getLastError() != 35)) {
                                    throw exception;
                                }
                            }
                            break;
                        }
                    }
                    finally {
                        target = null;
                    }
                }
                
                protected interface PosixLibrary extends Library
                {
                    public static final int NULL_SIGNAL = 0;
                    public static final int ESRCH = 3;
                    public static final int EAGAIN = 11;
                    public static final int EDEADLK = 35;
                    public static final short SEM_UNDO = 4096;
                    public static final short IPC_NOWAIT = 2048;
                    
                    int getpid() throws LastErrorException;
                    
                    int getuid() throws LastErrorException;
                    
                    int kill(final int p0, final int p1) throws LastErrorException;
                    
                    int chmod(final String p0, final int p1) throws LastErrorException;
                    
                    int ftok(final String p0, final int p1) throws LastErrorException;
                    
                    int semget(final int p0, final int p1, final int p2) throws LastErrorException;
                    
                    int semop(final int p0, final SemaphoreOperation p1, final int p2) throws LastErrorException;
                    
                    public static class SemaphoreOperation extends Structure
                    {
                        public short number;
                        public short operation;
                        public short flags;
                        
                        protected List<String> getFieldOrder() {
                            return Arrays.asList("number", "operation", "flags");
                        }
                    }
                }
            }
            
            public static class ForJnaWindowsEnvironment implements Dispatcher
            {
                private static final int NO_USER_ID = 0;
                private static final String CREATION_MUTEX_NAME = "j9shsemcreationMutex";
                private final WindowsLibrary library;
                
                public ForJnaWindowsEnvironment() {
                    this.library = (WindowsLibrary)Native.loadLibrary("kernel32", (Class)WindowsLibrary.class, W32APIOptions.DEFAULT_OPTIONS);
                }
                
                public String getTemporaryFolder() {
                    final WinDef.DWORD length = new WinDef.DWORD(260L);
                    final char[] path = new char[length.intValue()];
                    if (Kernel32.INSTANCE.GetTempPath(length, path).intValue() == 0) {
                        throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                    }
                    return Native.toString(path);
                }
                
                public int pid() {
                    return Kernel32.INSTANCE.GetCurrentProcessId();
                }
                
                public int userId() {
                    return 0;
                }
                
                public boolean isExistingProcess(final int processId) {
                    final WinNT.HANDLE handle = Kernel32.INSTANCE.OpenProcess(1024, false, processId);
                    if (handle == null) {
                        throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                    }
                    final IntByReference exists = new IntByReference();
                    if (!Kernel32.INSTANCE.GetExitCodeProcess(handle, exists)) {
                        throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                    }
                    return exists.getValue() == 259;
                }
                
                public int getOwnerIdOf(final File file) {
                    return 0;
                }
                
                public void setPermissions(final File file, final int permissions) {
                }
                
                public void incrementSemaphore(final File directory, final String name, final boolean global, int count) {
                    final AttachmentHandle handle = this.openSemaphore(directory, name, global);
                    try {
                        while (count-- > 0) {
                            if (!this.library.ReleaseSemaphore(handle.getHandle(), 1L, null)) {
                                throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                            }
                        }
                    }
                    finally {
                        handle.close();
                    }
                }
                
                public void decrementSemaphore(final File directory, final String name, final boolean global, int count) {
                    final AttachmentHandle handle = this.openSemaphore(directory, name, global);
                    try {
                        while (count-- > 0) {
                            final int result = Kernel32.INSTANCE.WaitForSingleObject(handle.getHandle(), 0);
                            switch (result) {
                                case 0:
                                case 128: {
                                    continue;
                                }
                                case 258: {
                                    return;
                                }
                                default: {
                                    throw new Win32Exception(result);
                                }
                            }
                        }
                    }
                    finally {
                        handle.close();
                    }
                }
                
                private AttachmentHandle openSemaphore(final File directory, final String name, final boolean global) {
                    WinNT.SECURITY_DESCRIPTOR securityDescriptor = new WinNT.SECURITY_DESCRIPTOR(65536);
                    try {
                        if (!Advapi32.INSTANCE.InitializeSecurityDescriptor(securityDescriptor, 1)) {
                            throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                        }
                        if (!Advapi32.INSTANCE.SetSecurityDescriptorDacl(securityDescriptor, true, (WinNT.ACL)null, true)) {
                            throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                        }
                        WindowsLibrary.SecurityAttributes securityAttributes = new WindowsLibrary.SecurityAttributes();
                        try {
                            securityAttributes.length = new WinDef.DWORD((long)securityAttributes.size());
                            securityAttributes.securityDescriptor = securityDescriptor.getPointer();
                            WinNT.HANDLE mutex = this.library.CreateMutex(securityAttributes, false, "j9shsemcreationMutex");
                            if (mutex == null) {
                                final int lastError = Kernel32.INSTANCE.GetLastError();
                                if (lastError != 183) {
                                    throw new Win32Exception(lastError);
                                }
                                mutex = this.library.OpenMutex(2031617, false, "j9shsemcreationMutex");
                                if (mutex == null) {
                                    throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                                }
                            }
                            final int result = Kernel32.INSTANCE.WaitForSingleObject(mutex, 2000);
                            switch (result) {
                                case -1:
                                case 258: {
                                    throw new Win32Exception(result);
                                }
                                default: {
                                    try {
                                        final String target = (global ? "Global\\" : "") + (directory.getAbsolutePath() + '_' + name).replaceAll("[^a-zA-Z0-9_]", "") + "_semaphore";
                                        WinNT.HANDLE parent = this.library.OpenSemaphoreW(2031619, false, target);
                                        if (parent == null) {
                                            parent = this.library.CreateSemaphoreW(null, 0L, 2147483647L, target);
                                            if (parent == null) {
                                                throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                                            }
                                            final WinNT.HANDLE child = this.library.CreateSemaphoreW(null, 0L, 2147483647L, target + "_set0");
                                            if (child == null) {
                                                throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                                            }
                                            return new AttachmentHandle(parent, child);
                                        }
                                        else {
                                            final WinNT.HANDLE child = this.library.OpenSemaphoreW(2031619, false, target + "_set0");
                                            if (child == null) {
                                                throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                                            }
                                            return new AttachmentHandle(parent, child);
                                        }
                                    }
                                    finally {
                                        if (!this.library.ReleaseMutex(mutex)) {
                                            throw new Win32Exception(Native.getLastError());
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                        finally {
                            securityAttributes = null;
                        }
                    }
                    finally {
                        securityDescriptor = null;
                    }
                }
                
                protected static class AttachmentHandle implements Closeable
                {
                    private final WinNT.HANDLE parent;
                    private final WinNT.HANDLE child;
                    
                    protected AttachmentHandle(final WinNT.HANDLE parent, final WinNT.HANDLE child) {
                        this.parent = parent;
                        this.child = child;
                    }
                    
                    protected WinNT.HANDLE getHandle() {
                        return this.child;
                    }
                    
                    public void close() {
                        boolean closed;
                        try {
                            if (!Kernel32.INSTANCE.CloseHandle(this.child)) {
                                throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                            }
                        }
                        finally {
                            closed = Kernel32.INSTANCE.CloseHandle(this.parent);
                        }
                        if (!closed) {
                            throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                        }
                    }
                }
                
                protected interface WindowsLibrary extends StdCallLibrary
                {
                    public static final int SEMAPHORE_ALL_ACCESS = 2031619;
                    
                    WinNT.HANDLE OpenSemaphoreW(final int p0, final boolean p1, final String p2);
                    
                    WinNT.HANDLE CreateSemaphoreW(final WinBase.SECURITY_ATTRIBUTES p0, final long p1, final long p2, final String p3);
                    
                    boolean ReleaseSemaphore(final WinNT.HANDLE p0, final long p1, final Long p2);
                    
                    WinNT.HANDLE CreateMutex(final SecurityAttributes p0, final boolean p1, final String p2);
                    
                    WinNT.HANDLE OpenMutex(final int p0, final boolean p1, final String p2);
                    
                    boolean ReleaseMutex(final WinNT.HANDLE p0);
                    
                    @SuppressFBWarnings(value = { "URF_UNREAD_PUBLIC_OR_PROTECTED_FIELD", "UUF_UNUSED_PUBLIC_OR_PROTECTED_FIELD" }, justification = "Field required by native implementation.")
                    public static class SecurityAttributes extends Structure
                    {
                        public WinDef.DWORD length;
                        public Pointer securityDescriptor;
                        public boolean inherit;
                        
                        protected List<String> getFieldOrder() {
                            return Arrays.asList("length", "securityDescriptor", "inherit");
                        }
                    }
                }
            }
        }
    }
}
