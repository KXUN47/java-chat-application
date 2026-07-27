package com.matlasystems.chat.common.util;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;

import com.matlasystems.chat.common.constants.FileConstants;
import com.matlasystems.chat.common.exceptions.FileStorageException;

/**
 * Utility methods for file validation and filesystem operations.
 */
public final class FileUtil {

    /**
     * Prevent instantiation.
     */
    private FileUtil() {
        throw new UnsupportedOperationException(
                "Utility class");
    }

    /**
     * Returns the file extension in lowercase.
     *
     * @param filename filename to inspect
     * @return lowercase extension
     * @throws FileStorageException if filename is invalid
     */
    public static String getExtension(final String filename) {

        validateFilename(filename);

        final int index = filename.lastIndexOf('.');

        if (index < 0 || index == filename.length() - 1) {
            throw new FileStorageException(
                    "File has no extension.");
        }

        return filename.substring(index + 1)
                .toLowerCase(Locale.ROOT);
    }

    /**
     * Returns filename without extension.
     *
     * @param filename filename
     * @return base filename
     */
    public static String getBaseName(final String filename) {

        validateFilename(filename);

        final int index = filename.lastIndexOf('.');

        return index < 0
                ? filename
                : filename.substring(0, index);
    }

    /**
     * Returns whether the file extension is allowed.
     *
     * @param filename filename
     * @param allowedExtensions allowed extensions
     * @return true if allowed
     */
    public static boolean hasAllowedExtension(
            final String filename,
            final Set<String> allowedExtensions) {

        return allowedExtensions.contains(
                getExtension(filename));
    }

    /**
     * Validates an image upload.
     */
    public static void validateImage(
            final String filename,
            final long fileSize) {

        validateUpload(
                filename,
                fileSize,
                FileConstants.MAX_IMAGE_SIZE,
                FileConstants.IMAGE_EXTENSIONS,
                "Unsupported image format.");
    }

    /**
     * Validates a document upload.
     */
    public static void validateDocument(
            final String filename,
            final long fileSize) {

        validateUpload(
                filename,
                fileSize,
                FileConstants.MAX_DOCUMENT_SIZE,
                FileConstants.DOCUMENT_EXTENSIONS,
                "Unsupported document format.");
    }

    /**
     * Validates an audio upload.
     */
    public static void validateAudio(
            final String filename,
            final long fileSize) {

        validateUpload(
                filename,
                fileSize,
                FileConstants.MAX_AUDIO_SIZE,
                FileConstants.AUDIO_EXTENSIONS,
                "Unsupported audio format.");
    }

    /**
     * Validates a video upload.
     */
    public static void validateVideo(
            final String filename,
            final long fileSize) {

        validateUpload(
                filename,
                fileSize,
                FileConstants.MAX_VIDEO_SIZE,
                FileConstants.VIDEO_EXTENSIONS,
                "Unsupported video format.");
    }

    /**
     * Validates generic file size.
     *
     * @param fileSize uploaded size
     * @param maxSize allowed maximum
     */
    public static void validateFileSize(
            final long fileSize,
            final long maxSize) {

        if (fileSize <= 0) {
            throw new FileStorageException(
                    "File is empty.");
        }

        if (fileSize > maxSize) {
            throw new FileStorageException(
                    "File exceeds maximum allowed size.");
        }
    }

    /**
     * Returns whether a path exists.
     *
     * @param path filesystem path
     * @return true if exists
     */
    public static boolean exists(final String path) {

        return !StringUtil.isNullOrBlank(path)
                && Files.exists(Path.of(path));
    }

    /**
     * Returns whether a path is a directory.
     *
     * @param path filesystem path
     * @return true if directory
     */
    public static boolean isDirectory(final String path) {

        return !StringUtil.isNullOrBlank(path)
                && Files.isDirectory(Path.of(path));
    }

    /**
     * Returns file size.
     *
     * @param path filesystem path
     * @return file size
     */
    public static long size(final String path) {

        if (!exists(path)) {
            throw new FileStorageException(
                    "File does not exist.");
        }

        try {
            return Files.size(Path.of(path));
        } catch (Exception ex) {
            throw new FileStorageException(
                    "Unable to determine file size.",
                    ex);
        }
    }

    /**
     * Validates filename.
     */
    private static void validateFilename(
            final String filename) {

        if (StringUtil.isNullOrBlank(filename)) {
            throw new FileStorageException(
                    "Filename cannot be null or empty.");
        }
    }

    /**
     * Shared upload validation.
     */
    private static void validateUpload(
            final String filename,
            final long fileSize,
            final long maxSize,
            final Set<String> allowedExtensions,
            final String invalidExtensionMessage) {

        validateFileSize(fileSize, maxSize);

        if (!hasAllowedExtension(
                filename,
                allowedExtensions)) {

            throw new FileStorageException(
                    invalidExtensionMessage);
        }
    }
}