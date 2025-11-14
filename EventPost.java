
/**
 * Write a description of class EventPost here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class EventPost extends Post
{
    // instance variables - replace the example below with your own
    private String event;  // the name of the image file
    private String caption;   // a one line image caption


    public EventPost(String organizer, String event, String caption)
    {
        super(organizer);
        this.event = event;
        this.caption = caption;
    }
    
      public void printShortSummary(){
      System.out.println("Organiser of event :  " + getUserName());   
    }
        /**
     * Return the file name of the image in this post.
     * 
     * @return The post's image file name.
     */
    public String getEvent()
    {
        return event;
    }
        /**
     * Return the caption of the image of this post.
     * 
     * @return The image's caption.
     */
    public String getCaption()
    {
        return caption;
    }
}
