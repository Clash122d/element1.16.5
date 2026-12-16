// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import org.bukkit.util.Vector;
import io.github.gonalez.znpcs.configuration.ConfigurationValue;
import io.github.gonalez.znpcs.configuration.Configuration;
import org.bukkit.Location;
import io.github.gonalez.znpcs.ServersNPC;
import java.util.Iterator;
import org.bukkit.scheduler.BukkitTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import io.github.gonalez.znpcs.user.ZUser;
import java.util.logging.Level;
import java.util.ArrayList;
import io.github.gonalez.znpcs.utility.location.ZLocation;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.DataInputStream;

public interface NPCPath
{
    void initialize(final DataInputStream p0) throws IOException;
    
    void write(final DataOutputStream p0) throws IOException;
    
    void start();
    
    PathInitializer getPath(final NPC p0);
    
    public static class ZNPCPathDelegator
    {
        private final File file;
        
        protected ZNPCPathDelegator(final File file) {
            this.file = file;
        }
        
        public DataOutputStream getOutputStream() throws IOException {
            return new DataOutputStream(new FileOutputStream(this.file));
        }
        
        public DataInputStream getInputStream() throws IOException {
            return new DataInputStream(new FileInputStream(this.file));
        }
        
        public static ZNPCPathDelegator forFile(final File file) {
            return new ZNPCPathDelegator(file);
        }
        
        public static ZNPCPathDelegator forPath(final AbstractTypeWriter pathAbstract) {
            return new ZNPCPathDelegator(pathAbstract.getFile());
        }
    }
    
    public abstract static class AbstractTypeWriter implements NPCPath
    {
        private static final Logger LOGGER;
        private static final ConcurrentMap<String, AbstractTypeWriter> PATH_TYPES;
        private static final int PATH_DELAY = 1;
        private final TypeWriter typeWriter;
        private final File file;
        private final List<ZLocation> locationList;
        
        public AbstractTypeWriter(final TypeWriter typeWriter, final File file) {
            this.typeWriter = typeWriter;
            this.file = file;
            this.locationList = new ArrayList<ZLocation>();
        }
        
        public void load() {
            try (final DataInputStream reader = ZNPCPathDelegator.forFile(this.file).getInputStream()) {
                this.initialize(reader);
                register(this);
            }
            catch (final IOException e) {
                AbstractTypeWriter.LOGGER.log(Level.WARNING, String.format("The path %s could not be loaded", this.file.getName()));
            }
        }
        
        public void write() {
            try (final DataOutputStream writer = ZNPCPathDelegator.forFile(this.getFile()).getOutputStream()) {
                this.write(writer);
            }
            catch (final IOException e) {
                AbstractTypeWriter.LOGGER.log(Level.WARNING, String.format("Path %s could not be created", this.getName()), e);
            }
        }
        
        public static AbstractTypeWriter forCreation(final File file, final ZUser user, final TypeWriter typeWriter) {
            if (typeWriter == TypeWriter.MOVEMENT) {
                return new TypeMovement(file, user);
            }
            throw new IllegalStateException("can't find type writer for: " + typeWriter.name());
        }
        
        public static AbstractTypeWriter forFile(final File file, final TypeWriter typeWriter) {
            if (typeWriter == TypeWriter.MOVEMENT) {
                return new TypeMovement(file);
            }
            throw new IllegalStateException("can't find type writer for: " + typeWriter.name());
        }
        
        public File getFile() {
            return this.file;
        }
        
        public List<ZLocation> getLocationList() {
            return this.locationList;
        }
        
        public String getName() {
            return this.file.getName().substring(0, this.file.getName().lastIndexOf(46));
        }
        
        public static void register(final AbstractTypeWriter abstractZNPCPath) {
            AbstractTypeWriter.PATH_TYPES.put(abstractZNPCPath.getName(), abstractZNPCPath);
        }
        
        public static AbstractTypeWriter find(final String name) {
            return AbstractTypeWriter.PATH_TYPES.get(name);
        }
        
        public static Collection<AbstractTypeWriter> getPaths() {
            return AbstractTypeWriter.PATH_TYPES.values();
        }
        
        static {
            LOGGER = Logger.getLogger(AbstractTypeWriter.class.getName());
            PATH_TYPES = new ConcurrentHashMap<String, AbstractTypeWriter>();
        }
        
        public enum TypeWriter
        {
            MOVEMENT;
        }
        
        private static class TypeMovement extends AbstractTypeWriter
        {
            private static final int MAX_LOCATIONS;
            private ZUser npcUser;
            private BukkitTask bukkitTask;
            
            public TypeMovement(final File file) {
                super(TypeWriter.MOVEMENT, file);
            }
            
            public TypeMovement(final File file, final ZUser npcUser) {
                super(TypeWriter.MOVEMENT, file);
                this.npcUser = npcUser;
                this.start();
            }
            
            @Override
            public void initialize(final DataInputStream dataInputStream) throws IOException {
                while (dataInputStream.available() > 0) {
                    final String worldName = dataInputStream.readUTF();
                    final double x = dataInputStream.readDouble();
                    final double y = dataInputStream.readDouble();
                    final double z = dataInputStream.readDouble();
                    final float yaw = dataInputStream.readFloat();
                    final float pitch = dataInputStream.readFloat();
                    this.getLocationList().add(new ZLocation(worldName, x, y, z, yaw, pitch));
                }
            }
            
            @Override
            public void write(final DataOutputStream dataOutputStream) throws IOException {
                if (this.getLocationList().isEmpty()) {
                    return;
                }
                final Iterator<ZLocation> locationIterator = this.getLocationList().iterator();
                while (locationIterator.hasNext()) {
                    final ZLocation location = locationIterator.next();
                    dataOutputStream.writeUTF(location.getWorldName());
                    dataOutputStream.writeDouble(location.getX());
                    dataOutputStream.writeDouble(location.getY());
                    dataOutputStream.writeDouble(location.getZ());
                    dataOutputStream.writeFloat(location.getYaw());
                    dataOutputStream.writeFloat(location.getPitch());
                    if (!locationIterator.hasNext()) {
                        AbstractTypeWriter.register(this);
                    }
                }
            }
            
            @Override
            public void start() {
                this.npcUser.setHasPath(true);
                this.bukkitTask = ServersNPC.SCHEDULER.runTaskTimerAsynchronously(() -> {
                    if (this.npcUser.toPlayer() != null && this.npcUser.isHasPath() && TypeMovement.MAX_LOCATIONS > this.getLocationList().size()) {
                        final Location location = this.npcUser.toPlayer().getLocation();
                        if (this.isValid(location)) {
                            this.getLocationList().add(new ZLocation(location));
                        }
                    }
                    else {
                        this.bukkitTask.cancel();
                        this.npcUser.setHasPath(false);
                        this.write();
                    }
                }, 1, 1);
            }
            
            @Override
            public MovementPath getPath(final NPC npc) {
                return new MovementPath(npc, this);
            }
            
            protected boolean isValid(final Location location) {
                if (this.getLocationList().isEmpty()) {
                    return true;
                }
                final ZLocation last = this.getLocationList().get(this.getLocationList().size() - 1);
                final double xDiff = Math.abs(last.getX() - location.getX());
                final double yDiff = Math.abs(last.getY() - location.getY());
                final double zDiff = Math.abs(last.getZ() - location.getZ());
                return xDiff + yDiff + zDiff > 0.01;
            }
            
            static {
                MAX_LOCATIONS = Configuration.CONFIGURATION.getValue(ConfigurationValue.MAX_PATH_LOCATIONS);
            }
            
            protected static class MovementPath extends AbstractPath
            {
                private int currentEntryPath;
                private boolean pathReverse;
                
                public MovementPath(final NPC npc, final TypeMovement path) {
                    super(npc, path);
                    this.currentEntryPath = 0;
                    this.pathReverse = false;
                }
                
                @Override
                public void handle() {
                    final List<ZLocation> locationList = this.getPath().getLocationList();
                    final int nextLocation = this.getNextLocation();
                    this.currentEntryPath = nextLocation;
                    this.updatePathLocation(locationList.get(nextLocation));
                    final int nextIndex = this.getNextLocation();
                    if (nextIndex < 1) {
                        this.pathReverse = false;
                    }
                    else if (nextIndex >= this.getPath().getLocationList().size() - 1) {
                        this.pathReverse = true;
                    }
                }
                
                private int getNextLocation() {
                    return this.pathReverse ? (this.currentEntryPath - 1) : (this.currentEntryPath + 1);
                }
                
                protected void updatePathLocation(final ZLocation location) {
                    this.setLocation(location);
                    final ZLocation next = this.getPath().getLocationList().get(this.getNextLocation());
                    final Vector vector = next.toVector().add(new Vector(0.0, location.getY() - next.getY(), 0.0));
                    final Location direction = next.bukkitLocation().clone().setDirection(location.toVector().subtract(vector).multiply(new Vector(-1, 0, -1)));
                    this.getNpc().setLocation(direction, false);
                    this.getNpc().lookAt(null, direction, true);
                }
            }
        }
    }
    
    public interface PathInitializer
    {
        void handle();
        
        ZLocation getLocation();
        
        public abstract static class AbstractPath implements PathInitializer
        {
            private final NPC npc;
            private final AbstractTypeWriter typeWriter;
            private ZLocation location;
            
            public AbstractPath(final NPC npc, final AbstractTypeWriter typeWriter) {
                this.npc = npc;
                this.typeWriter = typeWriter;
            }
            
            public NPC getNpc() {
                return this.npc;
            }
            
            public AbstractTypeWriter getPath() {
                return this.typeWriter;
            }
            
            public void setLocation(final ZLocation location) {
                this.location = location;
            }
            
            @Override
            public ZLocation getLocation() {
                return this.location;
            }
        }
    }
}
