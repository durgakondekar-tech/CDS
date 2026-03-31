package com.Cyberbullying_Detection_System.CDS.Service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class BullyingDetectionService {

    private final List<String> bullyingWords = Arrays.asList(
            "stupid", "idiot", "ugly", "hate", "loser", "fool", "dumb",
            "pagal", "bewakoof", "nalayak", "gadha", "chutiya", "kutta",
            "harami", "faltu", "nikamma", "bakwas", "murkh",
            "वेडा", "मूर्ख", "नालायक", "गाढव", "बेवकूफ"
    );

    public boolean isBullying(String comment) {
        if (comment == null || comment.trim().isEmpty()) {
            return false;
        }

        String lowerComment = comment.toLowerCase();

        for (String word : bullyingWords) {
            if (lowerComment.contains(word.toLowerCase())) {
                return true;
            }
        }

        return false;
    }
}