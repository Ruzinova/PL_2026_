package bookreview;

public record Review(User user, Book book, int rating, String text)
{
    public Review
    {
        if(rating > 5)
        {
            rating = 5;
        }
        else if(rating < 1)
        {
            rating = 1;
        }
        if (text == null)
        {
            text = "";
        }
    }
}
