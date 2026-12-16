// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Iterator;
import java.io.IOException;
import java.io.File;
import org.apache.tools.ant.BuildException;
import java.util.ArrayList;
import org.apache.tools.ant.types.FileSet;
import java.util.List;
import org.apache.tools.ant.Task;

public class JandexAntTask extends Task
{
    private final List<FileSet> filesets;
    private boolean modify;
    private boolean newJar;
    private boolean verbose;
    private boolean run;
    
    public JandexAntTask() {
        this.filesets = new ArrayList<FileSet>();
        this.modify = false;
        this.newJar = false;
        this.verbose = false;
        this.run = true;
    }
    
    public void execute() throws BuildException {
        if (!this.run) {
            return;
        }
        if (this.modify && this.newJar) {
            throw new BuildException("Specifying both modify and newJar does not make sense.");
        }
        final Indexer indexer = new Indexer();
        for (final FileSet fileset : this.filesets) {
            final String[] includedFiles;
            final String[] files = includedFiles = fileset.getDirectoryScanner(this.getProject()).getIncludedFiles();
            for (final String file : includedFiles) {
                if (file.endsWith(".jar")) {
                    try {
                        JarIndexer.createJarIndex(new File(fileset.getDir().getAbsolutePath() + "/" + file), indexer, this.modify, this.newJar, this.verbose);
                    }
                    catch (final IOException e) {
                        throw new BuildException((Throwable)e);
                    }
                }
            }
        }
    }
    
    public void addFileset(final FileSet fileset) {
        this.filesets.add(fileset);
    }
    
    public boolean isModify() {
        return this.modify;
    }
    
    public void setModify(final boolean modify) {
        this.modify = modify;
    }
    
    public boolean isVerbose() {
        return this.verbose;
    }
    
    public void setVerbose(final boolean verbose) {
        this.verbose = verbose;
    }
    
    public boolean isRun() {
        return this.run;
    }
    
    public void setRun(final boolean run) {
        this.run = run;
    }
    
    public boolean isNewJar() {
        return this.newJar;
    }
    
    public void setNewJar(final boolean newJar) {
        this.newJar = newJar;
    }
}
