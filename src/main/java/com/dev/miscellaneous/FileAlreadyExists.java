package com.dev.miscellaneous;

public class FileAlreadyExists extends RuntimeException {

    public FileAlreadyExists(String message) {
        super(message);
    }
}
