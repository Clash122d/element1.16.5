// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.tool;

import java.net.URISyntaxException;
import java.net.URI;
import org.apache.xmlbeans.impl.xb.xsdschema.IncludeDocument;
import java.util.Iterator;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedAttributeGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelAttribute;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelElement;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelSimpleType;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelComplexType;
import java.util.Map;
import java.util.Set;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.xb.xsdschema.FormChoice;
import java.io.IOException;
import org.apache.xmlbeans.XmlException;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import java.util.HashMap;
import java.io.File;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;

public class FactorImports
{
    public static void printUsage() {
        System.out.println("Refactors a directory of XSD files to remove name conflicts.");
        System.out.println("Usage: sfactor [-import common.xsd] [-out outputdir] inputdir");
        System.out.println("    -import common.xsd - The XSD file to contain redundant ");
        System.out.println("                         definitions for importing.");
        System.out.println("    -out outputdir - The directory into which to place XSD ");
        System.out.println("                     files resulting from refactoring, ");
        System.out.println("                     plus a commonly imported common.xsd.");
        System.out.println("    inputdir - The directory containing the XSD files with");
        System.out.println("               redundant definitions.");
        System.out.println("    -license - Print license information.");
        System.out.println();
    }
    
    public static void main(String[] args) throws Exception {
        final Set<String> flags = new HashSet<String>();
        flags.add("h");
        flags.add("help");
        flags.add("usage");
        flags.add("license");
        flags.add("version");
        final CommandLine cl = new CommandLine(args, flags, Arrays.asList("import", "out"));
        if (cl.getOpt("h") != null || cl.getOpt("help") != null || cl.getOpt("usage") != null || args.length < 1) {
            printUsage();
            System.exit(0);
            return;
        }
        final String[] badopts = cl.getBadOpts();
        if (badopts.length > 0) {
            for (final String badopt : badopts) {
                System.out.println("Unrecognized option: " + badopt);
            }
            printUsage();
            System.exit(0);
            return;
        }
        if (cl.getOpt("license") != null) {
            CommandLine.printLicense();
            System.exit(0);
            return;
        }
        if (cl.getOpt("version") != null) {
            CommandLine.printVersion();
            System.exit(0);
            return;
        }
        args = cl.args();
        if (args.length != 1) {
            System.exit(0);
            return;
        }
        String commonName = cl.getOpt("import");
        if (commonName == null) {
            commonName = "common.xsd";
        }
        String out = cl.getOpt("out");
        if (out == null) {
            System.out.println("Using output directory 'out'");
            out = "out";
        }
        final File outdir = new File(out);
        final File basedir = new File(args[0]);
        final File[] files = cl.getFiles();
        final Map<SchemaDocument, File> schemaDocs = new HashMap<SchemaDocument, File>();
        final Set<QName> elementNames = new HashSet<QName>();
        final Set<QName> attributeNames = new HashSet<QName>();
        final Set<QName> typeNames = new HashSet<QName>();
        final Set<QName> modelGroupNames = new HashSet<QName>();
        final Set<QName> attrGroupNames = new HashSet<QName>();
        final Set<QName> dupeElementNames = new HashSet<QName>();
        final Set<QName> dupeAttributeNames = new HashSet<QName>();
        final Set<QName> dupeTypeNames = new HashSet<QName>();
        final Set<QName> dupeModelGroupNames = new HashSet<QName>();
        final Set<QName> dupeAttrGroupNames = new HashSet<QName>();
        final Set<String> dupeNamespaces = new HashSet<String>();
        for (final File file : files) {
            try {
                final SchemaDocument doc = SchemaDocument.Factory.parse(file);
                schemaDocs.put(doc, file);
                if (doc.getSchema().sizeOfImportArray() > 0 || doc.getSchema().sizeOfIncludeArray() > 0) {
                    System.out.println("warning: " + file + " contains imports or includes that are being ignored.");
                }
                String targetNamespace = doc.getSchema().getTargetNamespace();
                if (targetNamespace == null) {
                    targetNamespace = "";
                }
                final TopLevelComplexType[] complexTypeArray;
                final TopLevelComplexType[] ct = complexTypeArray = doc.getSchema().getComplexTypeArray();
                for (final TopLevelComplexType topLevelComplexType : complexTypeArray) {
                    noteName(topLevelComplexType.getName(), targetNamespace, typeNames, dupeTypeNames, dupeNamespaces);
                }
                final TopLevelSimpleType[] simpleTypeArray;
                final TopLevelSimpleType[] st = simpleTypeArray = doc.getSchema().getSimpleTypeArray();
                for (final TopLevelSimpleType topLevelSimpleType : simpleTypeArray) {
                    noteName(topLevelSimpleType.getName(), targetNamespace, typeNames, dupeTypeNames, dupeNamespaces);
                }
                final TopLevelElement[] elementArray;
                final TopLevelElement[] el = elementArray = doc.getSchema().getElementArray();
                for (final TopLevelElement topLevelElement : elementArray) {
                    noteName(topLevelElement.getName(), targetNamespace, elementNames, dupeElementNames, dupeNamespaces);
                }
                final TopLevelAttribute[] attributeArray;
                final TopLevelAttribute[] at = attributeArray = doc.getSchema().getAttributeArray();
                for (final TopLevelAttribute topLevelAttribute : attributeArray) {
                    noteName(topLevelAttribute.getName(), targetNamespace, attributeNames, dupeAttributeNames, dupeNamespaces);
                }
                final NamedGroup[] groupArray;
                final NamedGroup[] gr = groupArray = doc.getSchema().getGroupArray();
                for (final NamedGroup namedGroup : groupArray) {
                    noteName(namedGroup.getName(), targetNamespace, modelGroupNames, dupeModelGroupNames, dupeNamespaces);
                }
                final NamedAttributeGroup[] attributeGroupArray;
                final NamedAttributeGroup[] ag = attributeGroupArray = doc.getSchema().getAttributeGroupArray();
                for (final NamedAttributeGroup namedAttributeGroup : attributeGroupArray) {
                    noteName(namedAttributeGroup.getName(), targetNamespace, attrGroupNames, dupeAttrGroupNames, dupeNamespaces);
                }
            }
            catch (final XmlException e) {
                System.out.println("warning: " + file + " is not a schema file - " + e.getError().toString());
            }
            catch (final IOException e2) {
                System.err.println("Unable to load " + file + " - " + e2.getMessage());
                System.exit(1);
                return;
            }
        }
        if (schemaDocs.size() == 0) {
            System.out.println("No schema files found.");
            System.exit(0);
            return;
        }
        if (dupeTypeNames.size() + dupeElementNames.size() + dupeAttributeNames.size() + dupeModelGroupNames.size() + dupeAttrGroupNames.size() == 0) {
            System.out.println("No duplicate names found.");
            System.exit(0);
            return;
        }
        final Map<String, SchemaDocument> commonDocs = new HashMap<String, SchemaDocument>();
        final Map<SchemaDocument, File> commonFiles = new HashMap<SchemaDocument, File>();
        int count = (dupeNamespaces.size() != 1) ? 1 : 0;
        for (final String namespace : dupeNamespaces) {
            final SchemaDocument commonDoc = SchemaDocument.Factory.parse("<xs:schema xmlns:xs='http://www.w3.org/2001/XMLSchema'/>");
            if (namespace.length() > 0) {
                commonDoc.getSchema().setTargetNamespace(namespace);
            }
            commonDoc.getSchema().setElementFormDefault(FormChoice.QUALIFIED);
            commonDocs.put(namespace, commonDoc);
            commonFiles.put(commonDoc, commonFileFor(commonName, namespace, count++, outdir));
        }
        final Iterator<SchemaDocument> iterator2 = schemaDocs.keySet().iterator();
        while (iterator2.hasNext()) {
            final SchemaDocument doc = iterator2.next();
            String targetNamespace = doc.getSchema().getTargetNamespace();
            if (targetNamespace == null) {
                targetNamespace = "";
            }
            final SchemaDocument commonDoc2 = commonDocs.get(targetNamespace);
            boolean needImport = false;
            final TopLevelComplexType[] ct2 = doc.getSchema().getComplexTypeArray();
            for (int j = ct2.length - 1; j >= 0; --j) {
                if (isDuplicate(ct2[j].getName(), targetNamespace, dupeTypeNames)) {
                    if (isFirstDuplicate(ct2[j].getName(), targetNamespace, typeNames, dupeTypeNames)) {
                        commonDoc2.getSchema().addNewComplexType().set(ct2[j]);
                    }
                    needImport = true;
                    doc.getSchema().removeComplexType(j);
                }
            }
            final TopLevelSimpleType[] st2 = doc.getSchema().getSimpleTypeArray();
            for (int i = 0; i < st2.length; ++i) {
                if (isDuplicate(st2[i].getName(), targetNamespace, dupeTypeNames)) {
                    if (isFirstDuplicate(st2[i].getName(), targetNamespace, typeNames, dupeTypeNames)) {
                        commonDoc2.getSchema().addNewSimpleType().set(st2[i]);
                    }
                    needImport = true;
                    doc.getSchema().removeSimpleType(i);
                }
            }
            final TopLevelElement[] el2 = doc.getSchema().getElementArray();
            for (int k = 0; k < el2.length; ++k) {
                if (isDuplicate(el2[k].getName(), targetNamespace, dupeElementNames)) {
                    if (isFirstDuplicate(el2[k].getName(), targetNamespace, elementNames, dupeElementNames)) {
                        commonDoc2.getSchema().addNewElement().set(el2[k]);
                    }
                    needImport = true;
                    doc.getSchema().removeElement(k);
                }
            }
            final TopLevelAttribute[] at2 = doc.getSchema().getAttributeArray();
            for (int l = 0; l < at2.length; ++l) {
                if (isDuplicate(at2[l].getName(), targetNamespace, dupeAttributeNames)) {
                    if (isFirstDuplicate(at2[l].getName(), targetNamespace, attributeNames, dupeAttributeNames)) {
                        commonDoc2.getSchema().addNewElement().set(at2[l]);
                    }
                    needImport = true;
                    doc.getSchema().removeElement(l);
                }
            }
            final NamedGroup[] gr2 = doc.getSchema().getGroupArray();
            for (int m = 0; m < gr2.length; ++m) {
                if (isDuplicate(gr2[m].getName(), targetNamespace, dupeModelGroupNames)) {
                    if (isFirstDuplicate(gr2[m].getName(), targetNamespace, modelGroupNames, dupeModelGroupNames)) {
                        commonDoc2.getSchema().addNewElement().set(gr2[m]);
                    }
                    needImport = true;
                    doc.getSchema().removeElement(m);
                }
            }
            final NamedAttributeGroup[] ag2 = doc.getSchema().getAttributeGroupArray();
            for (int j2 = 0; j2 < ag2.length; ++j2) {
                if (isDuplicate(ag2[j2].getName(), targetNamespace, dupeAttrGroupNames)) {
                    if (isFirstDuplicate(ag2[j2].getName(), targetNamespace, attrGroupNames, dupeAttrGroupNames)) {
                        commonDoc2.getSchema().addNewElement().set(ag2[j2]);
                    }
                    needImport = true;
                    doc.getSchema().removeElement(j2);
                }
            }
            if (needImport) {
                final IncludeDocument.Include newInclude = doc.getSchema().addNewInclude();
                final File inputFile = schemaDocs.get(doc);
                final File outputFile = outputFileFor(inputFile, basedir, outdir);
                final File commonFile = commonFiles.get(commonDoc2);
                if (targetNamespace == null) {
                    continue;
                }
                newInclude.setSchemaLocation(relativeURIFor(outputFile, commonFile));
            }
        }
        if (!outdir.isDirectory() && !outdir.mkdirs()) {
            System.err.println("Unable to makedir " + outdir);
            System.exit(1);
            return;
        }
        final Iterator<SchemaDocument> iterator3 = schemaDocs.keySet().iterator();
        while (iterator3.hasNext()) {
            final SchemaDocument doc = iterator3.next();
            final File inputFile2 = schemaDocs.get(doc);
            final File outputFile2 = outputFileFor(inputFile2, basedir, outdir);
            if (outputFile2 == null) {
                System.out.println("Cannot copy " + inputFile2);
            }
            else {
                doc.save(outputFile2, new XmlOptions().setSavePrettyPrint().setSaveAggressiveNamespaces());
            }
        }
        final Iterator<SchemaDocument> iterator4 = commonFiles.keySet().iterator();
        while (iterator4.hasNext()) {
            final SchemaDocument doc = iterator4.next();
            final File outputFile3 = commonFiles.get(doc);
            doc.save(outputFile3, new XmlOptions().setSavePrettyPrint().setSaveAggressiveNamespaces());
        }
    }
    
    private static File outputFileFor(final File file, final File baseDir, final File outdir) {
        final URI base = baseDir.getAbsoluteFile().toURI();
        final URI abs = file.getAbsoluteFile().toURI();
        final URI rel = base.relativize(abs);
        if (rel.isAbsolute()) {
            System.out.println("Cannot relativize " + file);
            return null;
        }
        final URI outbase = outdir.toURI();
        final URI out = CodeGenUtil.resolve(outbase, rel);
        return new File(out);
    }
    
    private static URI commonAncestor(final URI first, final URI second) {
        final String firstStr = first.toString();
        final String secondStr = second.toString();
        int len = firstStr.length();
        if (secondStr.length() < len) {
            len = secondStr.length();
        }
        int i;
        for (i = 0; i < len && firstStr.charAt(i) == secondStr.charAt(i); ++i) {}
        if (--i >= 0) {
            i = firstStr.lastIndexOf(47, i);
        }
        if (i < 0) {
            return null;
        }
        try {
            return new URI(firstStr.substring(0, i));
        }
        catch (final URISyntaxException e) {
            return null;
        }
    }
    
    private static String relativeURIFor(final File source, final File target) {
        final URI base = source.getAbsoluteFile().toURI();
        final URI abs = target.getAbsoluteFile().toURI();
        final URI commonBase = commonAncestor(base, abs);
        if (commonBase == null) {
            return abs.toString();
        }
        final URI baserel = commonBase.relativize(base);
        final URI targetrel = commonBase.relativize(abs);
        if (baserel.isAbsolute() || targetrel.isAbsolute()) {
            return abs.toString();
        }
        String prefix = "";
        final String sourceRel = baserel.toString();
        for (int i = 0; i < sourceRel.length(); ++i) {
            i = sourceRel.indexOf(47, i);
            if (i < 0) {
                break;
            }
            prefix += "../";
        }
        return prefix + targetrel.toString();
    }
    
    private static File commonFileFor(final String commonName, final String namespace, final int i, final File outdir) {
        String name = commonName;
        if (i > 0) {
            int index = commonName.lastIndexOf(46);
            if (index < 0) {
                index = commonName.length();
            }
            name = commonName.substring(0, index) + i + commonName.substring(index);
        }
        return new File(outdir, name);
    }
    
    private static void noteName(final String name, final String targetNamespace, final Set<QName> seen, final Set<QName> dupes, final Set<String> dupeNamespaces) {
        if (name == null) {
            return;
        }
        final QName qName = new QName(targetNamespace, name);
        if (seen.contains(qName)) {
            dupes.add(qName);
            dupeNamespaces.add(targetNamespace);
        }
        else {
            seen.add(qName);
        }
    }
    
    private static boolean isFirstDuplicate(final String name, final String targetNamespace, final Set<QName> notseen, final Set<QName> dupes) {
        if (name == null) {
            return false;
        }
        final QName qName = new QName(targetNamespace, name);
        if (dupes.contains(qName) && notseen.contains(qName)) {
            notseen.remove(qName);
            return true;
        }
        return false;
    }
    
    private static boolean isDuplicate(final String name, final String targetNamespace, final Set<QName> dupes) {
        if (name == null) {
            return false;
        }
        final QName qName = new QName(targetNamespace, name);
        return dupes.contains(qName);
    }
}
