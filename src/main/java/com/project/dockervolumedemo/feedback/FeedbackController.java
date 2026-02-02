package com.project.dockervolumedemo.feedback;

import java.io.IOException;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {
	private static final List<String> MONTHS = List.of(
			"January", "February", "March", "April", "May", "June",
			"July", "August", "September", "October", "November", "December"
	);

	private final FeedbackService feedbackService;

	public FeedbackController(FeedbackService feedbackService) {
		this.feedbackService = feedbackService;
	}

	@GetMapping
	public String showFeedbackForm(Model model) {
		model.addAttribute("form", new FeedbackForm());
		model.addAttribute("months", MONTHS);
		return "feedback";
	}

	@PostMapping
	public String submitFeedback(@ModelAttribute("form") FeedbackForm form, Model model) {
		model.addAttribute("months", MONTHS);
		try {
			boolean saved = feedbackService.saveFeedback(form.getMonth(), form.getFeedback());
			if (saved) {
				model.addAttribute("successMessage", "Feedback saved successfully.");
				model.addAttribute("form", new FeedbackForm());
			} else {
				model.addAttribute("errorMessage", "There is already feedback for that month.");
			}
		} catch (IllegalArgumentException | IOException ex) {
			model.addAttribute("errorMessage", ex.getMessage());
		}
		return "feedback";
	}

	@GetMapping(value = "/{month}", produces = MediaType.TEXT_PLAIN_VALUE)
	public ResponseEntity<String> getFeedback(@PathVariable String month) {
		try {
			String feedback = feedbackService.getFeedback(month);
			return ResponseEntity.ok(feedback);
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.notFound().build();
		} catch (IOException ex) {
			return ResponseEntity.internalServerError().body("Error reading feedback: " + ex.getMessage());
		}
	}
}

