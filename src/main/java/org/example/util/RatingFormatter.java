package org.example.util;

import org.springframework.stereotype.Component;

@Component
public class RatingFormatter {

    public String format(double rating) {
        StringBuilder sb = new StringBuilder();

        int fullStars = (int) rating;
        boolean halfStar = (rating - fullStars) >= 0.5;

        for (int i = 0; i < fullStars; i++) {
            sb.append("<i class='fa-solid fa-star' style='color:#FFD700;'></i>");
        }

        if (halfStar) {
            sb.append("<i class='fa-solid fa-star-half-stroke' style='color:#FFD700;'></i>");
        }

        for (int i = fullStars + (halfStar ? 1 : 0); i < 5; i++) {
            sb.append("<i class='fa-regular fa-star' style='color:#aaa;'></i>");
        }

        sb.append(String.format("<span>(%.1f)</span>", rating));

        return sb.toString();
    }
}