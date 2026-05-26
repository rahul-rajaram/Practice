package com.dev.miscellaneous;

import java.io.*;
import java.nio.file.*;
import java.util.zip.*;

public class BulkUnzipper {

    public static void main(String[] args) {
        String sourceDir = "F:\\Rahul & Deepika\\Photos\\zipped files";     // Folder containing zip files
        String targetDir = "F:\\Rahul & Deepika\\Photos";  // Destination folder

        try {
            Files.createDirectories(Paths.get(targetDir));

            DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get(sourceDir), "*.zip");

            for (Path zipPath : stream) {
                System.out.println("Extracting: " + zipPath.getFileName());

                String zipFileName = zipPath.getFileName().toString().replace(".zip", "");
                Path outputPath = Paths.get(targetDir, zipFileName);

                unzip(zipPath.toFile(), outputPath.toFile());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void unzip(File zipFile, File destDir) throws IOException {
        byte[] buffer = new byte[1024];

        if (!destDir.exists()) {
            destDir.mkdirs();
        }

        ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile));
        ZipEntry zipEntry = zis.getNextEntry();

        while (zipEntry != null) {
            File newFile = newFile(destDir, zipEntry);

            if (zipEntry.isDirectory()) {
                newFile.mkdirs();
            } else {
                // Create parent directories if needed
                new File(newFile.getParent()).mkdirs();

                FileOutputStream fos = new FileOutputStream(newFile);
                int len;
                while ((len = zis.read(buffer)) > 0) {
                    fos.write(buffer, 0, len);
                }
                fos.close();
            }

            zis.closeEntry();
            zipEntry = zis.getNextEntry();
        }

        zis.close();
    }

    // Protects against Zip Slip vulnerability
    private static File newFile(File destinationDir, ZipEntry zipEntry) throws IOException {
        File destFile = new File(destinationDir, zipEntry.getName());

        String destDirPath = destinationDir.getCanonicalPath();
        String destFilePath = destFile.getCanonicalPath();

        if (!destFilePath.startsWith(destDirPath + File.separator)) {
            throw new IOException("Entry is outside target dir: " + zipEntry.getName());
        }

        return destFile;
    }
}