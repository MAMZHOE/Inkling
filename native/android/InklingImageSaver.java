package com.mamzhoe.inkling;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.JavascriptInterface;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

public final class InklingImageSaver {
    private static final String ERROR_PREFIX = "error:";
    private final Context context;

    InklingImageSaver(Context context) {
        this.context = context.getApplicationContext();
    }

    @JavascriptInterface
    public String savePng(String dataUrl, String requestedName) {
        if (dataUrl == null || !dataUrl.startsWith("data:image/png;base64,")) {
            return ERROR_PREFIX + "Invalid PNG image.";
        }
        if (dataUrl.length() > 64 * 1024 * 1024) {
            return ERROR_PREFIX + "The image is too large to save.";
        }

        @JavascriptInterface
        public String openDiscordInvite() {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://discord.gg/Hq3E3SrQCC"));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
                return "opened";
            } catch (Exception error) {
                String message = error.getMessage();
                return ERROR_PREFIX + (message == null ? "No browser is available." : message);
            }
        }

        Uri imageUri = null;
        try {
            String name = sanitizeName(requestedName);
            byte[] imageBytes = Base64.decode(dataUrl.substring(dataUrl.indexOf(',') + 1), Base64.DEFAULT);
            if (imageBytes.length < 8
                    || imageBytes[0] != (byte) 0x89
                    || imageBytes[1] != 0x50
                    || imageBytes[2] != 0x4e
                    || imageBytes[3] != 0x47) {
                return ERROR_PREFIX + "The image is not a valid PNG.";
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentValues values = new ContentValues();
                values.put(MediaStore.Images.Media.DISPLAY_NAME, name);
                values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
                values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/Inkling");
                values.put(MediaStore.Images.Media.IS_PENDING, 1);

                imageUri = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                if (imageUri == null) throw new IllegalStateException("Could not create image in Photos.");
                try (OutputStream output = context.getContentResolver().openOutputStream(imageUri)) {
                    if (output == null) throw new IllegalStateException("Could not open saved image.");
                    output.write(imageBytes);
                }
                values.clear();
                values.put(MediaStore.Images.Media.IS_PENDING, 0);
                if (context.getContentResolver().update(imageUri, values, null, null) != 1) {
                    throw new IllegalStateException("Could not finish saving the image.");
                }
                return "saved:Pictures/Inkling/" + name;
            }

            File pictures = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            if (pictures == null) throw new IllegalStateException("Device storage is unavailable.");
            File inklingFolder = new File(pictures, "Inkling");
            if (!inklingFolder.exists() && !inklingFolder.mkdirs()) {
                throw new IllegalStateException("Could not create the Inkling folder.");
            }
            File imageFile = new File(inklingFolder, name);
            try (FileOutputStream output = new FileOutputStream(imageFile)) {
                output.write(imageBytes);
            }
            return "saved:App Pictures/Inkling/" + name;
        } catch (Exception error) {
            if (imageUri != null) context.getContentResolver().delete(imageUri, null, null);
            String message = error.getMessage();
            return ERROR_PREFIX + (message == null ? "Device storage is unavailable." : message);
        }
    }

    private String sanitizeName(String requestedName) {
        String name = requestedName == null ? "inkling-artwork.png" : requestedName.replaceAll("[^A-Za-z0-9._-]", "_");
        if (!name.toLowerCase().endsWith(".png")) name += ".png";
        return name;
    }
}
