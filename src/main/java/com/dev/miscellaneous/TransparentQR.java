package com.dev.miscellaneous;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class TransparentQR {

    public static void main(String[] args) throws WriterException, IOException {

        String link = "https://maps.app.goo.gl/i8Y2RXh2WnRbkM678";
        int size = 300;

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(
                link,
                BarcodeFormat.QR_CODE,
                size,
                size
        );

        // Create transparent image
        BufferedImage image = new BufferedImage(
                size, size, BufferedImage.TYPE_INT_ARGB
        );

        Color qrColor = Color.decode("#ebdc98"); // Custom color

        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (bitMatrix.get(x, y)) {
                    image.setRGB(x, y, qrColor.getRGB());
                } else {
                    image.setRGB(x, y, new Color(0, 0, 0, 0).getRGB()); // transparent
                }
            }
        }

        ImageIO.write(image, "PNG", new File("E:/breakfast.png"));
        System.out.println("QR Code generated successfully!");
    }
}
