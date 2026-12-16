// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.data;

import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import xuan.cat.fartherviewdistance.code.data.PlayerChunkView;

public final class PlayerView
{
    private final PlayerChunkView chunkView;
    
    public PlayerView(final PlayerChunkView chunkView) {
        this.chunkView = chunkView;
    }
    
    public boolean isChunkSend(final Location location) {
        return this.isChunkSend(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }
    
    public boolean isChunkSend(final int chunkX, final int chunkZ) {
        return this.chunkView.getMap().isSendPosition(chunkX, chunkZ);
    }
    
    public boolean isChunkWait(final Location location) {
        return this.isChunkWait(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }
    
    public boolean isChunkWait(final int chunkX, final int chunkZ) {
        return this.chunkView.getMap().isWaitPosition(chunkX, chunkZ);
    }
    
    public boolean inChunk(final Location location) {
        return this.inChunk(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }
    
    public boolean inChunk(final int chunkX, final int chunkZ) {
        return this.chunkView.getMap().inPosition(chunkX, chunkZ);
    }
    
    public void setChunkSend(final Location location) {
        this.setChunkSend(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }
    
    public void setChunkSend(final int chunkX, final int chunkZ) {
        this.chunkView.getMap().markSendPosition(chunkX, chunkZ);
    }
    
    public void setChunkWait(final Location location) {
        this.setChunkWait(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }
    
    public void setChunkWait(final int chunkX, final int chunkZ) {
        this.chunkView.getMap().markWaitPosition(chunkX, chunkZ);
    }
    
    public int getNowExtendViewDistance() {
        return this.chunkView.getMap().extendDistance;
    }
    
    public int getNowServerViewDistance() {
        return this.chunkView.getMap().serverDistance;
    }
    
    public int getMaxExtendViewDistance() {
        return this.chunkView.max();
    }
    
    public void setCenter(final Location location) {
        this.setCenter(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }
    
    public void setCenter(final int chunkX, final int chunkZ) {
        this.chunkView.getMap().setCenter(chunkX, chunkZ);
    }
    
    public Location getCenter() {
        return new Location(this.chunkView.getLastWorld(), (double)(this.chunkView.getMap().getCenterX() << 4), 0.0, (double)(this.chunkView.getMap().getCenterZ() << 4));
    }
    
    public void clear() {
        this.chunkView.getMap().clear();
    }
    
    public void unload() {
        this.chunkView.unload();
    }
    
    public void install() {
        this.chunkView.install();
    }
    
    public void recalculate() {
        this.chunkView.recalculate();
    }
    
    public void setDelay(final int delayTime) {
        this.chunkView.delay(delayTime);
    }
    
    public long getDelay() {
        return this.chunkView.getDelayTime();
    }
    
    public Player getPlayer() {
        return this.chunkView.getPlayer();
    }
    
    public World getWorld() {
        return this.chunkView.getLastWorld();
    }
    
    public void setForciblySendSecondMaxBytes(final Integer value) {
        this.chunkView.forciblySendSecondMaxBytes = value;
    }
    
    public Integer getForciblySendSecondMaxBytes() {
        return this.chunkView.forciblySendSecondMaxBytes;
    }
    
    public void setForciblyMaxDistance(final Integer value) {
        this.chunkView.forciblyMaxDistance = value;
    }
    
    public Integer getForciblyMaxDistance() {
        return this.chunkView.forciblyMaxDistance;
    }
    
    public int getNetworkSpeedAVG() {
        return this.chunkView.networkSpeed.avg();
    }
    
    public int getNetworkReportLoadFast5s() {
        return this.chunkView.cumulativeReport.reportLoadFast5s();
    }
    
    public int getNetworkReportLoadFast1m() {
        return this.chunkView.cumulativeReport.reportLoadFast1m();
    }
    
    public int getNetworkReportLoadFast5m() {
        return this.chunkView.cumulativeReport.reportLoadFast5m();
    }
    
    public int getNetworkReportLoadSlow5s() {
        return this.chunkView.cumulativeReport.reportLoadSlow5s();
    }
    
    public int getNetworkReportLoadSlow1m() {
        return this.chunkView.cumulativeReport.reportLoadSlow1m();
    }
    
    public int getNetworkReportLoadSlow5m() {
        return this.chunkView.cumulativeReport.reportLoadSlow5m();
    }
    
    public long getNetworkReportConsume5s() {
        return this.chunkView.cumulativeReport.reportConsume5s();
    }
    
    public long getNetworkReportConsume1m() {
        return this.chunkView.cumulativeReport.reportConsume1m();
    }
    
    public long getNetworkReportConsume5m() {
        return this.chunkView.cumulativeReport.reportConsume5m();
    }
}
