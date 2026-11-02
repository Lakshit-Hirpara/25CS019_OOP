package practical14;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;

public class PackageJarDemo {
    private static final class SavedState implements Serializable {
        private static final long serialVersionUID = 1L;
        private final String message;
        private final int count;

        SavedState(String message, int count) {
            this.message = message;
            this.count = count;
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof SavedState state
                    && count == state.count
                    && message.equals(state.message);
        }
    }

    private static void addClass(JarOutputStream jar, String className) throws Exception {
        String entryName = "practical14/" + className;
        try (var input = PackageJarDemo.class.getResourceAsStream("/" + entryName)) {
            if (input == null) {
                throw new IllegalStateException("Compiled class not found: " + entryName);
            }
            jar.putNextEntry(new JarEntry(entryName));
            input.transferTo(jar);
            jar.closeEntry();
        }
    }

    private static Path createRunnableJar() throws Exception {
        Manifest manifest = new Manifest();
        manifest.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
        manifest.getMainAttributes().put(Attributes.Name.MAIN_CLASS, "practical14.PackageJarDemo");
        Path jarPath = Files.createTempFile("layered-app-", ".jar");
        try (JarOutputStream jar = new JarOutputStream(Files.newOutputStream(jarPath), manifest)) {
            addClass(jar, "PackageJarDemo.class");
            addClass(jar, "PackageJarDemo$SavedState.class");
        }
        return jarPath;
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 1 && args[0].equals("--jar-check")) {
            System.out.println("Runnable JAR launch passed.");
            return;
        }
        Path data = Files.createTempFile("layered-app-state-", ".dat");
        Path jar = null;
        try {
            SavedState original = new SavedState("MiniBank", 3);
            try (ObjectOutputStream output = new ObjectOutputStream(Files.newOutputStream(data))) {
                output.writeObject(original);
            }
            SavedState restored;
            try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(data))) {
                restored = (SavedState) input.readObject();
            }
            if (!original.equals(restored)) {
                throw new AssertionError("Saved state did not survive reload.");
            }
            jar = createRunnableJar();
            try (JarFile builtJar = new JarFile(jar.toFile())) {
                if (builtJar.getEntry("practical14/PackageJarDemo.class") == null
                        || builtJar.getEntry("practical14/PackageJarDemo$SavedState.class") == null) {
                    throw new IllegalStateException("Runnable JAR is missing application classes.");
                }
            }
            Process process = new ProcessBuilder(
                    Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                    "-jar", jar.toString(), "--jar-check")
                    .redirectErrorStream(true)
                    .start();
            String launchOutput = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
            if (process.waitFor() != 0) {
                throw new IllegalStateException("Runnable JAR failed to launch: " + launchOutput);
            }
            System.out.println("Persistence check passed.");
            System.out.println("Runnable JAR created: " + jar);
            System.out.println(launchOutput);
        } finally {
            Files.deleteIfExists(data);
            if (jar != null) {
                jar.toFile().deleteOnExit();
            }
        }
    }
}