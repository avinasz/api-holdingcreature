package com.holdingcreature.api.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Component
public class MiscUtil {

	@Autowired
	private SequenceGenerator sequenceGenerator;

	@Value("${path.image}")
	private String imageUploadPath;

	public String writeImage(MultipartFile image) throws IOException {
		if (image.getSize() != 0) {
			String imagePath = imageUploadPath + image.getOriginalFilename();
			try (InputStream inputStream = image.getInputStream()) {
				Files.copy(inputStream, Paths.get(imagePath), StandardCopyOption.REPLACE_EXISTING);
			}
			return imagePath;
		}
		return "";
	}

	public byte[] readImage(String imagePath) throws IOException {
		FileSystemResource image = new FileSystemResource(imagePath);
		return StreamUtils.copyToByteArray(image.getInputStream());
	}

	public String generateId() {
		return String.valueOf(sequenceGenerator.nextId());
	}

	public double calculateDistance(double lat1, double long1, double lat2, double long2) {
		final int R = 6371;

		double dLat = Math.toRadians(lat2 - lat1);
		double dLon = Math.toRadians(long2 - long1);

		double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) + Math.cos(Math.toRadians(lat1))
				* Math.cos(Math.toRadians(lat2)) * Math.sin(dLon / 2) * Math.sin(dLon / 2);

		double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
		// Distance in kilometers
		return R * c;
	}

}
