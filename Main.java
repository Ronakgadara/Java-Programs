import java.time.LocalDateTime;
import java.util.*;

class BlogPost 
{
    private String title;
    private String content;
    private LocalDateTime createdAt;

    BlogPost(String title, String content) 
    {
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    public String getTitle() 
    {
        return title;
    }

    public String getContent() 
    {
        return content;
    }

    public LocalDateTime getCreatedAt() 
    {
        return createdAt;
    }

    public String toString() 
    {
        return "Title: " + title + "\n" +
                "Content: " + content + "\n" +
                "Created At: " + createdAt + "\n";
    }
}

class Blog
{
    private ArrayList<String> posts = new ArrayList<String>();

    public void addPost(BlogPost post) 
    {
        posts.add(post.toString());
    }

    public void deletePost(int index) 
    {
        if (index >= 0 && index < posts.size()) 
        {
            posts.remove(index);
            System.out.println("Post deleted successfully!");
        } 
        
        else 
        {
            System.out.println("Invalid index.");
        }
    }

    public void viewPosts() 
    {
        if (posts.size() == 0) 
        {
            System.out.println("No blog posts available.");
            return;
        }

        for (int i = 0; i < posts.size(); i++) 
        {
            System.out.println("Post " + (i + 1) + ":");
            System.out.println(posts.get(i));
        }
    }
}

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Blog blog = new Blog();
        int choice;
        do 
        {
            System.out.println("-------------------------------");
            System.out.println("Welcome to the Blog Platform!");
            System.out.println("-------------------------------");
            System.out.println("1. Create a new post");
            System.out.println("2. View all posts");
            System.out.println("3. Delete a post");
            System.out.println("4. Exit");
            System.out.println("-------------------------------");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) 
            {
                case 1:
                    System.out.print("Enter post title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter post content: ");
                    String content = scanner.nextLine();
                    BlogPost post = new BlogPost(title, content);
                    blog.addPost(post);
                    System.out.println("Post created successfully!");
                    break;
                case 2:
                    blog.viewPosts();
                    break;
                case 3:
                    System.out.print("Enter the post number to delete: ");
                    int index = scanner.nextInt() - 1;
                    blog.deletePost(index);
                    break;
                case 4:
                    System.out.println("Exiting the blog platform. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
        scanner.close();
    }
}