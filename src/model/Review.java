package model;

public class Review {
    private String comment;
    private int rating; // must be 1–5

    public Review(String comment, int rating) {
        setComment(comment);
        setRating(rating);
    }

    // Setter with validation
    public void setRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        this.rating = rating;
    }

    public void setComment(String comment) {
        if (comment == null || comment.trim().isEmpty()) {
            this.comment = "No comment";
        } else {
            this.comment = comment;
        }
    }

    public String getComment() {
        return comment;
    }

    public int getRating() {
        return rating;
    }

    // Useful for printing (report/video demo)
    @Override
    public String toString() {
        return "Rating: " + rating + " | Review: " + comment;
    }
}