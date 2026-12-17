// SocialMedia
// __________________________
// - posts : ArrayList<String>
// _______________________________________
// + SocialMedia(filename : String) 1pts
// + postsWithLength(minLength : int) : int 2pt
// + postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
// + main(args : String[]) : void 5pts

import  java.util.*;

public class SocialMedia{
    
    private ArrayList<String> posts;

    public SocialMedia(String fileName){
        posts = FileOperator.getStringData(fileName);
    }

    public int postsWithLength(int minLength){
        int count = 0;
        // for(int i = 0; i < posts.size(); i++){
        //     String post = posts.get(i);
        //     if (post.length() >= minLength) {
        //         count++;
        //     }
        // }
        for(String post : posts){
            if(post.length() >= minLength){
                count++;
            }
        }
        return count;
    }
    public ArrayList<String> postsWithHashtag(String hashtag){
        ArrayList<String> list = new ArrayList<>();
        for(String post: posts){
            if(post.indexOf("#") != -1){
                list.add(post);
            }
        }
        return list;

    }
    public static void main(String[] args) {
        SocialMedia s1 = new SocialMedia("sample1.txt");
        SocialMedia s2 = new SocialMedia("sample2.txt");
        // Test with sample1.txt (programming posts)
        System.out.println("=== TESTING SAMPLE1.TXT ===");
        System.out.println(s1.postsWithLength(70));
        System.out.println(s1.postsWithHashtag("#Java"));
        // Test postsWithLength 50  then 70 
        // / Test postsWithHashtag Java
        
        // Test with sample1.txt (programming posts)
        System.out.println("=== TESTING SAMPLE2.TXT ===");
        System.out.println(s2.postsWithLength(80));
        System.out.println(s2.postsWithHashtag("#EndgameHype"));
    // Test postsWithLength 80 
    // / Test postsWithHashtag Marvel/ Test postsWithHashtag EndgameHype
    }

}

