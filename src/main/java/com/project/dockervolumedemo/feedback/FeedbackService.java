package com.project.dockervolumedemo.feedback;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Locale;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {
	private static final Set<String> VALID_MONTHS = Set.of(
			"january", "february", "march", "april", "may", "june",
			"july", "august", "september", "october", "november", "december"
	);

	@Value("${feedback.storage.path:./feedbacks}")
	private String feedbackStoragePath;

	public boolean saveFeedback(String month, String feedback) throws IOException {
		String normalizedMonth = normalizeMonth(month);
		Path feedbackDir = Path.of(feedbackStoragePath);
		Files.createDirectories(feedbackDir);

		Path targetFile = feedbackDir.resolve(normalizedMonth);
		if (Files.exists(targetFile)) {
			return false;
		}

		Files.writeString(
				targetFile,
				feedback == null ? "" : feedback,
				StandardCharsets.UTF_8,
				StandardOpenOption.CREATE_NEW
		);
		return true;
	}

	public String getFeedback(String month) throws IOException {
		String normalizedMonth = normalizeMonth(month);
		Path feedbackDir = Path.of(feedbackStoragePath);
		Path targetFile = feedbackDir.resolve(normalizedMonth);

		if (!Files.exists(targetFile)) {
			throw new IllegalArgumentException("No feedback found for month: " + month);
		}

		return Files.readString(targetFile, StandardCharsets.UTF_8);
	}

	private String normalizeMonth(String month) {
		if (month == null) {
			throw new IllegalArgumentException("Month is required.");
		}
		String normalized = month.trim().toLowerCase(Locale.ENGLISH);
		if (!VALID_MONTHS.contains(normalized)) {
			throw new IllegalArgumentException("Invalid month: " + month);
		}
		return normalized;
	}

}





